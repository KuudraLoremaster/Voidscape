package net.kuudraloremaster.voidscape.datagen;

import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Voidscape.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.CYBORG_WOLF_ARMOR.get());
    }
}