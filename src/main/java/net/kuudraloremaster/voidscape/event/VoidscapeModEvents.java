package net.kuudraloremaster.voidscape.event;


import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.client.ModKeyMappings;
import net.kuudraloremaster.voidscape.entity.ModEntities;
import net.kuudraloremaster.voidscape.entity.client.ModModelLayers;
import net.kuudraloremaster.voidscape.entity.client.render.MoonRocketModel;
import net.kuudraloremaster.voidscape.entity.client.render.MoonRocketRenderer;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.kuudraloremaster.voidscape.network.payload.LaunchRocketPacket;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handlers.ServerPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import static net.kuudraloremaster.voidscape.event.VoidscapeEvents.alreadyLaunched;

@EventBusSubscriber(modid = Voidscape.MODID, bus = EventBusSubscriber.Bus.MOD)
public class VoidscapeModEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.MOON_ROCKET_MODEL, MoonRocketModel::createBodyLayer);
    }
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.MOON_ROCKET.get(), MoonRocketRenderer::new);
    }
    @SubscribeEvent
    public static void registerPayloadHandlers(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(Voidscape.MODID);
        registrar.playBidirectional(
                LaunchRocketPacket.TYPE,
                LaunchRocketPacket.STREAM_CODEC,
                LaunchRocketPacket::handleRocketLaunch
                );
    }
    @SubscribeEvent
    public static void registerKeymappings(RegisterKeyMappingsEvent event) {
        ModKeyMappings.register();
        event.register(ModKeyMappings.rocketLaunch);
    }


}
