package net.kuudraloremaster.voidscape.util;

import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class VoidscapeUtil {


    public static void handleRocketLaunch(ServerPlayer sp, UUID uuid) {
        ServerLevel serverLevel = sp.getServer().getLevel(sp.level().dimension());
        Entity entity = serverLevel.getEntity(uuid);
        if (entity instanceof MoonRocketEntity rocketEntity) {
            if (sp.getVehicle() != null && sp.getVehicle().getUUID().equals(uuid)) {
                Voidscape.LOGGER.info("sent rocket launch request");
//                rocketEntity.getPersistentData().putBoolean("launching", true);
                rocketEntity.initiateLaunch();
                Voidscape.LOGGER.info("launching is true");
                Voidscape.LOGGER.info("Rocket entity found and launch initiated for player: {}", sp.getName().getString());
            } else {
                Voidscape.LOGGER.warn("Player {} is not riding the rocket with UUID {}", sp.getName().getString(), uuid);
            }
        } else {
            Voidscape.LOGGER.warn("Entity with UUID {} is not a MoonRocketEntity or doesn't exist", uuid);
        }
    }

    public static boolean teleportEntityWithPassengers(ServerLevel targetLevel, Entity vehicle, double x, double y, double z, float yaw, float pitch) {
        List<Entity> passengers = new ArrayList<>(vehicle.getPassengers()); // Entity#getPassengers()
        for (Entity p : passengers) {
            if (p.hasPassenger(vehicle)) continue;
            p.stopRiding();
        }
        ResourceKey<Level> currentDim = vehicle.level().dimension();
        ResourceKey<Level> targetDim = targetLevel.dimension();

        if (currentDim == targetDim) {
            vehicle.teleportTo(x, y, z);
            vehicle.setYRot(yaw);
            vehicle.setXRot(pitch);
        } else {
            if (!(vehicle instanceof ServerPlayer)) {
                DimensionTransition dimensionTransition =  new DimensionTransition(targetLevel, vehicle, DimensionTransition.DO_NOTHING);
                Entity newVehicle = vehicle.changeDimension(dimensionTransition);
                if (newVehicle == null) return false;
                vehicle = newVehicle;
                vehicle.teleportTo(x, y, z);
            } else {
                ((ServerPlayer) vehicle).teleportTo(targetLevel, x, y, z, yaw, pitch);
            }
        }
        for (Entity p : passengers) {
            if (p instanceof ServerPlayer serverPlayer) {
                serverPlayer.teleportTo(targetLevel, x, y, z, serverPlayer.getYRot(), serverPlayer.getXRot());
            } else {
                if (p.level().dimension() != targetLevel.dimension()) {
                    DimensionTransition dimensionTransition =  new DimensionTransition(targetLevel, p, DimensionTransition.DO_NOTHING);
                    Entity newP = p.changeDimension(dimensionTransition);
                    if (newP == null) continue;
                    p = newP;
                }
                p.teleportTo(x, y, z);
            }
            p.setYRot(yaw);
            p.setXRot(pitch);
        }
        Entity currentMount = vehicle;
        for (Entity p : passengers) {
            p.startRiding(currentMount, true);
            currentMount = p;
        }
        vehicle.setPos(x, y, z);
        vehicle.hurtMarked = true;
        return true;
    }
    public static BlockPos findNearestSolidBlockUnderEntity(Entity entity, int maxSearchDistance) {
        Level level = entity.level();
        BlockPos entityPos = entity.blockPosition();
        for (int i = 0; i < maxSearchDistance; i++) {
            BlockPos checkPos = entityPos.below(i);
            BlockState blockState = level.getBlockState(checkPos);
            if (blockState.isSolidRender(level, checkPos) && !blockState.isAir()) {
                return checkPos;
            }
        }
        return null;
    }
}
