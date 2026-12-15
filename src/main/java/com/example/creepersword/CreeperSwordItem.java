package com.example.creepersword;

import net.minecraft.entity.item.CreeperEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTier;
import net.minecraft.item.SwordItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;

public class CreeperSwordItem extends SwordItem {

    public CreeperSwordItem(Properties properties) {
        super(ItemTier.IRON, 3, -2.4F, properties);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getHeldItem(hand);

        if (!world.isRemote) {
            CreeperEntity creeper = EntityType.CREEPER.create(world);
            if (creeper != null) {
                Vector3d look = player.getLookVec();
                creeper.setPositionAndRotation(
                    player.getPosX() + look.x,
                    player.getPosYEye() - 0.2 + look.y,
                    player.getPosZ() + look.z,
                    player.rotationYaw, 0.0F);
                creeper.setMotion(look.scale(1.8));
                world.addEntity(creeper);
            }
            player.getCooldownTracker().setCooldown(this, 20);
        }

        return ActionResult.resultSuccess(stack);
    }
}
