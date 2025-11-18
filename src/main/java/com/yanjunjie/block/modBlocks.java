package com.yanjunjie.block;

import com.yanjunjie.YjjMod;
import com.yanjunjie.block.custom.dryingMachine;
import com.yanjunjie.block.custom.ice_user_block;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class modBlocks {
    public static final Block ice_block=registerBlocks("ice_block",new Block(FabricBlockSettings.copyOf(Blocks.STONE)));
    public  static final Block ice_ore=registerBlocks("ice_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.STONE).strength(5), UniformIntProvider.create(2,5)));
    public static final Block ice_user_block=registerBlocks("ice_user_block",new ice_user_block(FabricBlockSettings.copyOf(Blocks.STONE)));

    public static final Block ice_block_stair=registerBlocks("ice_block_stair",
            new StairsBlock(modBlocks.ice_block.getDefaultState(),FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block ice_block_slab=registerBlocks("ice_block_slab",
            new SlabBlock(FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block ice_block_button=registerBlocks("ice_block_button",
            new ButtonBlock(FabricBlockSettings.copyOf(Blocks.STONE),BlockSetType.STONE,20,true));
    public static final Block ice_block_pressure_plate=registerBlocks("ice_block_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING,
                    FabricBlockSettings.copyOf(Blocks.STONE),BlockSetType.STONE));
    public static final Block ice_block_fence=registerBlocks("ice_block_fence",
            new FenceBlock(FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block ice_block_fence_gate=registerBlocks("ice_block_fence_gate",
            new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.STONE),WoodType.OAK));
    public static final Block ice_block_wall=registerBlocks("ice_block_wall",
            new WallBlock(FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block ice_block_door=registerBlocks("ice_block_door",
            new DoorBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque(),BlockSetType.STONE));
    public static final Block ice_block_trapdoor=registerBlocks("ice_block_trapdoor",
            new TrapdoorBlock(FabricBlockSettings.copyOf(Blocks.STONE).nonOpaque(),BlockSetType.STONE));

    public static final Block drying_Machine=registerBlocks("drying_machine",
            new dryingMachine(FabricBlockSettings.copyOf(Blocks.STONE)));


    private static Block registerBlocks(String name,Block block){
        registerBlockItems(name,block);
        return Registry.register(Registries.BLOCK,new Identifier(YjjMod.MOD_ID,name),block);
    }
    private static Item registerBlockItems(String name, Block block){
        return Registry.register(Registries.ITEM,new Identifier(YjjMod.MOD_ID,name),
                new BlockItem(block,new FabricItemSettings()));
    }
    public static void registerModBlocks(){

    }
}
