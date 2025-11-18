package com.yanjunjie.gatagen;

import com.yanjunjie.block.modBlocks;
import com.yanjunjie.tags.modTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class modblocktagpro extends FabricTagProvider.BlockTagProvider {
    public modblocktagpro(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup arg) {
        getOrCreateTagBuilder(modTags.block.prospector)
                .add(modBlocks.ice_ore)
                .forceAddTag(BlockTags.COAL_ORES)
                .forceAddTag(BlockTags.IRON_ORES)
                .forceAddTag(BlockTags.GOLD_ORES)
                .forceAddTag(BlockTags.LAPIS_ORES)
                .forceAddTag(BlockTags.DIAMOND_ORES)
                .forceAddTag(BlockTags.REDSTONE_ORES)
                .forceAddTag(BlockTags.EMERALD_ORES)
                .forceAddTag(BlockTags.COPPER_ORES);

        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(modBlocks.ice_block)
                .add(modBlocks.ice_ore)
                .add(modBlocks.ice_user_block);

        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(modBlocks.ice_ore)
                .add(modBlocks.ice_block);


        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(modBlocks.ice_user_block)
                ;

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL);


        getOrCreateTagBuilder(TagKey.of(RegistryKeys.BLOCK, new Identifier("fabric", "needs_tool_level_4")));

        getOrCreateTagBuilder(BlockTags.FENCES).add(modBlocks.ice_block_fence);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES).add(modBlocks.ice_block_fence_gate);
        getOrCreateTagBuilder(BlockTags.WALLS).add(modBlocks.ice_block_wall);

    }
}
