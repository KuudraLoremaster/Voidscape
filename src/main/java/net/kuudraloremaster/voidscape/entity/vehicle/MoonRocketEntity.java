package net.kuudraloremaster.voidscape.entity.vehicle;

import com.google.common.collect.UnmodifiableIterator;
import net.kuudraloremaster.voidscape.Voidscape;
import net.kuudraloremaster.voidscape.event.VoidscapeEvents;
import net.kuudraloremaster.voidscape.item.ModItems;
import net.kuudraloremaster.voidscape.util.VoidscapeUtil;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

import java.util.Iterator;

import static net.kuudraloremaster.voidscape.event.VoidscapeEvents.alreadyLaunched;

public class MoonRocketEntity extends VehicleEntity {
    private static final double TARGET_HEIGHT = 450.0;
    private static final double THRUST_INCREASE = 0.0005;
    double verticalVelocity = 0;

    private double currentThrust = 0.0;
    private int launchTicks = 0;


    public  Entity passengera;
    ResourceKey<Level> MOON_DIMENSION = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(Voidscape.MODID, "moon"));
    public MoonRocketEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
        addAdditionalSaveData(this.getPersistentData());
        this.refreshDimensions();
        alreadyLaunched = false;
    }


    @Override
    protected void positionRider(Entity passenger, MoveFunction callback) {
        if (this.hasPassenger(passenger)) {
            Vec3 worldPos = new Vec3(this.position().x, Mth.lerp(currentThrust, this.position().y, TARGET_HEIGHT), this.position().z);
            callback.accept(passenger, worldPos.x, worldPos.y, worldPos.z);
        }
    }


    @Override
    protected void removePassenger(Entity passenger) {
        if (passenger instanceof Player) {
            if (this.getPersistentData().getBoolean("launching")) {
                return;
            }
            else {
                super.removePassenger(passenger);
            }
        }
        else {
            super.removePassenger(passenger);
        }
    }

    public double getLaunchProgress() {
        if (!this.getPersistentData().getBoolean("launching")) {
            return 0.0;
        }
        return Math.min(1.0, this.launchTicks / 200.0);
    }
    public void initiateLaunch() {
        if (!this.getPersistentData().getBoolean("launching")) {
            this.getPersistentData().putBoolean("launching", true);
            this.currentThrust = 0.0;
            verticalVelocity = 0.1;
            this.launchTicks = 0;
            this.setNoGravity(true);
        }
    }

    @Override
    public boolean isNoGravity() {
        return this.getPersistentData().getBoolean("launched") || super.isNoGravity();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            return;
        }
        if (this.getPersistentData().getBoolean("launching")) {
            Vec3 currentPos = this.position();
            if (launchTicks % 20 == 0) {
                System.out.println("ROCKET: Launching! Ticks: " + launchTicks + ", Height: " + this.position().y);
            }
            if (currentPos.y >= (TARGET_HEIGHT - 40)) {
                this.getPersistentData().putBoolean("launching", false);
                this.getPersistentData().putBoolean("falling", true);
                this.currentThrust = 0.0;
                this.launchTicks = 0;
                alreadyLaunched = false;
                Vec3 currentVel = this.getDeltaMovement();
                this.setDeltaMovement(currentVel.multiply(0, 0.95, 0));
                if (this.level().dimension() == Level.OVERWORLD) {
                    VoidscapeUtil.teleportEntityWithPassengers(this.getServer().getLevel(MOON_DIMENSION),this, this.getX(), this.getY(), this.getZ(), this.yRotO, this.xRotO);
                } else if (this.level().dimension() == MOON_DIMENSION) {
                    VoidscapeUtil.teleportEntityWithPassengers(this.getServer().getLevel(Level.OVERWORLD),this, this.getX(), this.getY(), this.getZ(), this.yRotO, this.xRotO);
                }
                return;
            }
            launchTicks++;
            currentThrust += THRUST_INCREASE;
            this.setDeltaMovement(this.getDeltaMovement().x, Mth.lerp(Minecraft.getInstance().getTimer().getGameTimeDeltaTicks(), this.position().y, TARGET_HEIGHT), this.getDeltaMovement().z);
            this.moveTo(this.position().x, Mth.lerp(currentThrust, this.position().y, TARGET_HEIGHT), this.position().z);
            this.positionRider(getFirstPassenger());
            this.hasImpulse = true;
            if (this.level().isClientSide && launchTicks % 5 == 0) {
                 this.level().addParticle(ParticleTypes.SMOKE, this.position().x, this.position().y, this.position().z,this.position().scale(1.0).x,
                         this.position().scale(1.0).y, this.position().scale(1.0).z);
            }
        }
        if (this.getPersistentData().getBoolean("falling")) {
            this.getPersistentData().putBoolean("launching", false);
            BlockPos nearestBlock = VoidscapeUtil.findNearestSolidBlockUnderEntity(this, 500);
//            this.setDeltaMovement(this.getDeltaMovement().x, -Mth.lerp(Minecraft.getInstance().getTimer().getGameTimeDeltaTicks(), this.position().y, nearestBlock.getY()), this.getDeltaMovement().z);
            this.moveTo(this.position().x, Mth.lerp(currentThrust, nearestBlock.getY(), this.getY()), this.position().z);
            Voidscape.LOGGER.info(currentThrust + "thrusting it while falling");
            Voidscape.LOGGER.info(nearestBlock + "nereastblock under entity while falling");
            Voidscape.LOGGER.info(this.getY() + "ntity y value while falling");
            this.hasImpulse = true;
            if (this.getY() + 1 == nearestBlock.getY() + 1) {
                this.getPersistentData().putBoolean("falling", false);
                this.setDeltaMovement(Vec3.ZERO);
                this.setNoGravity(false);
            }
        }
        if (!this.getPersistentData().getBoolean("falling") && !this.getPersistentData().getBoolean("launching")) {
            if (currentThrust > 0 || launchTicks > 0) {
                currentThrust = 0.0;
                launchTicks = 0;
                this.setNoGravity(false);
            }
        }
    }

    protected void positionRiderA(Entity passenger, MoveFunction callback) {
        Vec3 vec3 = this.getPassengerRidingPosition(passenger);
        Vec3 vec31 = passenger.getVehicleAttachmentPoint(this);
        callback.accept(passenger, vec3.x - vec31.x, vec3.y - vec31.y, vec3.z - vec31.z);
    }
    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity entity, EntityDimensions dimensions, float partialTick) {
        return new Vec3(0.0d, 0.3d, 0.0d);
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.getPassengers().isEmpty();
    }

    @Override
    protected void addPassenger(Entity passenger) {
        passengera = passenger;
        super.addPassenger(passenger);
    }

    @Override
    protected boolean canRide(Entity vehicle) {
        return true;
    }

    @Override
    public boolean canRiderInteract() {
        return false;
    }

    @Override
    public boolean shouldRiderSit() {
        return true;
    }

        @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public PushReaction getPistonPushReaction() {
        return PushReaction.IGNORE;
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    protected Item getDropItem() {
        return ModItems.MOON_ROCKET_ITEM.get();
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
        compoundTag.putInt("fuel", 0);
        compoundTag.putBoolean("launching", false);
        compoundTag.putBoolean("falling", false);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return EntityDimensions.scalable(2.5f,3.5f);
    }
}
