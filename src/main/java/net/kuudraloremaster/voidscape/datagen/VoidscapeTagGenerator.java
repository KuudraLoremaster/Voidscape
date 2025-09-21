package net.kuudraloremaster.voidscape.datagen;

import net.kuudraloremaster.voidscape.Voidscape;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class VoidscapeTagGenerator extends ItemTagsProvider {


    public VoidscapeTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags) {
        super(output, lookupProvider, blockTags);
    }

    private static TagKey<Item> make(String namespace, String id) {
        return ItemTags.create(
                ResourceLocation.fromNamespaceAndPath(namespace, id)
        );
    }


    @Override
    protected void addTags(HolderLookup.Provider pvd) {

    }
}