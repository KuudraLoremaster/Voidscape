package net.kuudraloremaster.voidscape.entity;

import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Voidscape.MODID);

    public static DeferredHolder<EntityType<?>, EntityType<MoonRocketEntity>> MOON_ROCKET = ENTITY_TYPES.register("moon_rocket", () ->
            EntityType.Builder.of(MoonRocketEntity::new, MobCategory.MISC).sized(2.5f, 3.5f).build("moon_rocket"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
