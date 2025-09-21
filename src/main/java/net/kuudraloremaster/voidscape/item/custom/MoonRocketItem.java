package net.kuudraloremaster.voidscape.item.custom;

import net.kuudraloremaster.voidscape.entity.ModEntities;
import net.kuudraloremaster.voidscape.entity.vehicle.MoonRocketEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class MoonRocketItem extends Item {
    public MoonRocketItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        MoonRocketEntity entity = new MoonRocketEntity(ModEntities.MOON_ROCKET.get(), level);
        level.addFreshEntity(entity);
        entity.teleportTo(context.getClickedPos().getX(), context.getClickedPos().getY() + 1, context.getClickedPos().getZ());
        context.getItemInHand().shrink(1);
        return super.useOn(context);
    }
}
