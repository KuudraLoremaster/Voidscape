package net.kuudraloremaster.voidscape.item.custom;

import com.google.common.base.Suppliers;
import net.kuudraloremaster.voidscape.item.ModArmorMaterials;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class CyborgWolfArmorItem extends AnimalArmorItem {
    private final int protection;

    public CyborgWolfArmorItem(Holder<ArmorMaterial> material, int protection, Properties properties) {
        super(material, AnimalArmorItem.BodyType.CANINE, false, properties);
        this.protection = protection;
    }



    @Override
    public boolean isValidRepairItem(ItemStack armor, ItemStack repairItem) {
        return this.getMaterial().value().repairIngredient().get().test(repairItem);
    }

    public int getProtection() {
        return this.protection;
    }
}