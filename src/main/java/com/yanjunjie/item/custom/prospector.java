package com.yanjunjie.item.custom;

import com.yanjunjie.tags.modTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class prospector extends Item {
    public prospector(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world=context.getWorld();
        if(!world.isClient()){
            BlockPos blockPos=context.getBlockPos();
            PlayerEntity player=context.getPlayer();
            boolean foundBlock=false;
            for(int i=-64;i<=blockPos.getY()+64;i++){
                BlockState state=context.getWorld().getBlockState(blockPos.down(i));
                if(IsRightState(state))
                {
                    outputMessage(blockPos.down(i),player,state.getBlock());
                    foundBlock=true;
                    break;
                }
            }
            if(!foundBlock) player.sendMessage(Text.literal("Can't find any ore"));
        }
        context.getStack().damage(1,context.getPlayer(),playerEntity -> playerEntity.sendToolBreakStatus(playerEntity.getActiveHand()));
        return ActionResult.SUCCESS;
    }
    private void outputMessage(BlockPos down, PlayerEntity player, Block block) {
        player.sendMessage(Text.literal("Found" + block.asItem().getName().getString() + "at" + "(" + down.getX() + "," + down.getY() + "," + down.getZ() + ")"), false);
    }

    private boolean IsRightState(BlockState state) {
        return state.isIn(modTags.block.prospector);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.yjj-mod.prospector.tooltip"));
        super.appendTooltip(stack, world, tooltip, context);
    }
}
