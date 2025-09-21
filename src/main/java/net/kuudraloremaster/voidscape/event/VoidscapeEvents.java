package net.kuudraloremaster.voidscape.event;


import com.mojang.blaze3d.platform.InputConstants;
import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.client.ModKeyMappings;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.kuudraloremaster.voidscape.item.custom.CyborgWolfArmorItem;
import net.kuudraloremaster.voidscape.network.payload.LaunchRocketPacket;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.event.entity.EntityMountEvent;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(modid = Voidscape.MODID, bus = EventBusSubscriber.Bus.GAME)
public class VoidscapeEvents {
    public static boolean alreadyLaunched = false;

    @SubscribeEvent
    public static void handleEntityDamage(LivingDamageEvent.Pre event) {
        ResourceKey<Level> MOON_DIMENSION =
                ResourceKey.create(Registries.DIMENSION,
                        ResourceLocation.fromNamespaceAndPath(Voidscape.MODID, "moon"));
        if (event.getSource().is(DamageTypes.FALL) && event.getEntity().level().dimension() == MOON_DIMENSION) {
            event.setNewDamage(0);
        }
    }

    @SubscribeEvent
    public static void onLivingDamageCalculate(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Wolf wolf) || !wolf.isTame()) {
            return;
        }
        ItemStack armorStack = wolf.getBodyArmorItem();
        if (armorStack.isEmpty() || !(armorStack.getItem() instanceof CyborgWolfArmorItem wolfArmor)) {
            return;
        }
        DamageSource damageSource = event.getSource();
        if (damageSource.is(DamageTypeTags.BYPASSES_ARMOR) ||
                damageSource.is(DamageTypes.STARVE) ||
                damageSource.is(DamageTypes.DROWN) ||
                damageSource.is(DamageTypes.FREEZE) ||
                damageSource.is(DamageTypes.MAGIC) ||
                damageSource.is(DamageTypes.WITHER)) {
            return;
        }

        float originalDamage = event.getAmount();


        if (originalDamage > 0.0f) {
            int currentDurability = armorStack.getMaxDamage() - armorStack.getDamageValue();
            int damageToArmor = Math.max(1, (int) Math.ceil(originalDamage));
            if (currentDurability > damageToArmor) {
                armorStack.hurtAndBreak(damageToArmor, wolf, EquipmentSlot.BODY);
                event.setAmount(0.0f);
            } else {
                float remainingDamage = originalDamage - currentDurability;
                armorStack.hurtAndBreak(currentDurability, wolf, EquipmentSlot.BODY);
                wolf.setBodyArmorItem(ItemStack.EMPTY);
                wolf.playSound(SoundEvents.ITEM_BREAK);
                event.setAmount(Math.max(0.0f, remainingDamage));
            }
        }
    }


    @SubscribeEvent
    public static void interact(PlayerInteractEvent.EntityInteract event) {
        var player = event.getEntity();
        if (event.getTarget() instanceof Wolf wolf && wolf.isTame() &&
                wolf.isOwnedBy(player)) {
            ItemStack stack = event.getItemStack();
            ItemStack armor = wolf.getBodyArmorItem();
            if (armor.isEmpty()) {
                if (stack.getItem() instanceof CyborgWolfArmorItem) {
                    if (!event.getTarget().level().isClientSide()) {
                        wolf.setBodyArmorItem(stack.copyWithCount(1));
                        stack.consume(1, player);
                    }
                    event.setCancellationResult(InteractionResult.SUCCESS);
                    event.setCanceled(true);
                }
            } else {
                int factor = 8;
                if (wolf.isInSittingPose() && armor.isDamaged() && factor > 0 &&
                        armor.getItem() instanceof CyborgWolfArmorItem wolfArmor &&
                        wolfArmor.getMaterial().value().repairIngredient().get().test(stack)) {
                    if (!event.getTarget().level().isClientSide() && !player.getAbilities().instabuild) {
                        stack.shrink(1);
                        wolf.playSound(SoundEvents.WOLF_ARMOR_REPAIR);
                        armor.setDamageValue(Math.max(0, armor.getDamageValue() - armor.getMaxDamage() / factor));
                    } else if (player.getAbilities().instabuild && !event.getTarget().level().isClientSide) {
                        wolf.playSound(SoundEvents.WOLF_ARMOR_REPAIR);
                        armor.setDamageValue(Math.max(0, armor.getDamageValue() - armor.getMaxDamage() / factor));
                    }
                    event.setCancellationResult(InteractionResult.SUCCESS);
                    event.setCanceled(true);
                }
                if (stack.is(Items.SHEARS)) {
                    wolf.setBodyArmorItem(ItemStack.EMPTY);
                    if (!player.getAbilities().instabuild) {
                        if (!player.getInventory().add(armor)) {
                            player.drop(armor, false);
                        }
                    }
                    wolf.playSound(SoundEvents.SHEEP_SHEAR);
                    event.setCancellationResult(InteractionResult.SUCCESS);
                    event.setCanceled(true);
                }
            }

        }
        if (event.getTarget() instanceof MoonRocketEntity entity) {
            Voidscape.LOGGER.info("player interacted with moon rocket");
            player = event.getEntity();
            player.startRiding(entity);
            Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_FRONT);
        }
    }

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Pre event) {
        Entity entity = event.getEntity();
        ResourceKey<Level> levelResourceKey = entity.level().dimension();
        ResourceKey<Level> MOON_DIMENSION =
                ResourceKey.create(Registries.DIMENSION,
                        ResourceLocation.fromNamespaceAndPath(Voidscape.MODID, "moon"));
        if (entity instanceof LivingEntity livingEntity) {
            AttributeInstance attributeInstance = livingEntity.getAttribute(Attributes.GRAVITY);
            if (attributeInstance != null) {
                if (levelResourceKey == MOON_DIMENSION) {
                    attributeInstance.setBaseValue(0.02);
                }
                else {
                    attributeInstance.setBaseValue(Attributes.GRAVITY.value().getDefaultValue());
                }
            }
        }
    }

    @SubscribeEvent
    public static void keyPress(InputEvent.Key event) {
        Minecraft mc = Minecraft.getInstance();
        if (event.getAction() != GLFW.GLFW_PRESS) {
            return;
        }
        if (mc.player != null && mc.player.getVehicle() instanceof MoonRocketEntity) {
            if (event.getKey() == ModKeyMappings.rocketLaunch.getKey().getValue() && !alreadyLaunched) {
                alreadyLaunched = true;
                Voidscape.LOGGER.info("And we have liftoff!! (hopefully)");
                Voidscape.LOGGER.info("already launched? {}", alreadyLaunched);
                PacketDistributor.sendToServer(new LaunchRocketPacket("launch", mc.player.getVehicle().getUUID()));
            }
        }
    }
}
