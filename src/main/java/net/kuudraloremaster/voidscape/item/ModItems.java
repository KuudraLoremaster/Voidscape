package net.kuudraloremaster.voidscape.item;

import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.item.custom.CyborgWolfArmorItem;
import net.kuudraloremaster.voidscape.item.custom.MoonRocketItem;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static DeferredRegister.Items ITEMS = DeferredRegister.createItems(Voidscape.MODID);

    public static final DeferredItem<Item> CYBORG_WOLF_ARMOR = ITEMS.register("cyborg_wolf_armor", () -> new CyborgWolfArmorItem(ModArmorMaterials.IRON_WOLF, 15,  (new Item.Properties().durability(728).stacksTo(1))));
    public static final DeferredItem<Item> MOON_ROCKET_ITEM = ITEMS.register("moon_rocket_item", () -> new MoonRocketItem(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
