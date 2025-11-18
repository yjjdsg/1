package com.yanjunjie.gatagen;

import com.yanjunjie.block.modBlocks;
import com.yanjunjie.item.yjjitems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.data.server.loottable.BlockLootTableGenerator;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;

public class modlootpro extends FabricBlockLootTableProvider {
    public modlootpro(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(modBlocks.ice_user_block);
        addDrop(modBlocks.ice_block);

        addDrop(modBlocks.ice_ore, copperOreLikeDrops(modBlocks.ice_ore, yjjitems.ice));
        addDrop(modBlocks.ice_block_door,doorDrops(modBlocks.ice_block_door));
        addDrop(modBlocks.ice_block_button);
        addDrop(modBlocks.ice_block_fence);
        addDrop(modBlocks.ice_block_fence_gate);
        addDrop(modBlocks.ice_block_pressure_plate);
        addDrop(modBlocks.ice_block_trapdoor);
        addDrop(modBlocks.ice_block_stair);
        addDrop(modBlocks.ice_block_wall);
        addDrop(modBlocks.ice_block_slab,slabDrops(modBlocks.ice_block_slab));
    }

    public LootTable.Builder copperOreLikeDrops(Block drop, Item item) {
        return BlockLootTableGenerator.dropsWithSilkTouch(drop,
                (LootPoolEntry.Builder)this.applyExplosionDecay(drop,
                        ((LeafEntry.Builder) ItemEntry.builder(item))
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 5.0f)))
                                .apply(ApplyBonusLootFunction.oreDrops(Enchantments.FORTUNE))));
    }
}
