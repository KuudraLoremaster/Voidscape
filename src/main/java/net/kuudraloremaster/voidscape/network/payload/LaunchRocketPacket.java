package net.kuudraloremaster.voidscape.network.payload;

import io.netty.buffer.ByteBuf;
import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.kuudraloremaster.voidscape.util.VoidscapeUtil;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record LaunchRocketPacket(String name, UUID entity) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<LaunchRocketPacket> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Voidscape.MODID, "rocket_launch"));
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
    public static final StreamCodec<RegistryFriendlyByteBuf, LaunchRocketPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            LaunchRocketPacket::name,
            UUIDUtil.STREAM_CODEC,
            LaunchRocketPacket::entity,
            LaunchRocketPacket::new
    );

    public static void handleRocketLaunch(LaunchRocketPacket payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer sp)
                VoidscapeUtil.handleRocketLaunch(sp, payload.entity());
        }).exceptionally(e -> {
            context.disconnect(Component.literal("Action Failed:  " + e.getMessage()));
            return null;
        });

    }
}
