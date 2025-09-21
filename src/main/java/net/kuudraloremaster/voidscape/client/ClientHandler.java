package net.kuudraloremaster.voidscape.client;

import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.entity.client.custom.CyborgWolfArmorLayer;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.kuudraloremaster.voidscape.network.payload.LaunchRocketPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import static net.kuudraloremaster.voidscape.event.VoidscapeEvents.alreadyLaunched;

@OnlyIn(Dist.CLIENT)
public class ClientHandler {

    public static void onEntityRenderers(EntityRenderersEvent.AddLayers event) {
        WolfRenderer wolfRenderer = (WolfRenderer) event.getRenderer(EntityType.WOLF);
        if (wolfRenderer != null) {
            Voidscape.LOGGER.info("HIII");
            wolfRenderer.addLayer(new CyborgWolfArmorLayer(wolfRenderer));
        }
    }

}