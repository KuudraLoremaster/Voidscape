package net.kuudraloremaster.voidscape.entity.client;

import net.kuudraloremaster.voidscape.Voidscape;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    public static final ModelLayerLocation CYBORG_WOLF_ARMOR_LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(Voidscape.MODID, "cyborg_wolf_armor_layer"), "main"
    );
    public static final ModelLayerLocation MOON_ROCKET_MODEL = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Voidscape.MODID, "moon_rocket_layer"), "main");


}
