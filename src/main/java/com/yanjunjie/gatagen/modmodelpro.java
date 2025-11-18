package com.yanjunjie.gatagen;

import com.yanjunjie.block.modBlocks;
import com.yanjunjie.item.yjjitems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;

import static com.yanjunjie.item.yjjitems.ice_head;

public class modmodelpro extends FabricModelProvider {
    public modmodelpro(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        BlockStateModelGenerator.BlockTexturePool ice_block_pool=blockStateModelGenerator.registerCubeAllModelTexturePool(modBlocks.ice_block);


        blockStateModelGenerator.registerSimpleCubeAll(modBlocks.ice_user_block);
        blockStateModelGenerator.registerSimpleCubeAll(modBlocks.ice_ore);



        ice_block_pool.slab(modBlocks.ice_block_slab);
        ice_block_pool.button(modBlocks.ice_block_button);
        ice_block_pool.fence(modBlocks.ice_block_fence);
        ice_block_pool.pressurePlate(modBlocks.ice_block_pressure_plate);
        ice_block_pool.wall(modBlocks.ice_block_wall);
        ice_block_pool.stairs(modBlocks.ice_block_stair);
        ice_block_pool.fenceGate(modBlocks.ice_block_fence_gate);

        blockStateModelGenerator.registerDoor(modBlocks.ice_block_door);
        blockStateModelGenerator.registerTrapdoor(modBlocks.ice_block_trapdoor);

        //blockStateModelGenerator.registerSimpleCubeAll(modBlocks.drying_Machine);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(yjjitems.ice, Models.GENERATED);
        itemModelGenerator.register(yjjitems.flammable_ice, Models.GENERATED);
        itemModelGenerator.register(yjjitems.ice_cake, Models.GENERATED);
        itemModelGenerator.register(yjjitems.prospector, Models.GENERATED);

        itemModelGenerator.register(yjjitems.ice_hoe,Models.HANDHELD);
        itemModelGenerator.register(yjjitems.ice_pickaxe, Models.HANDHELD);
        itemModelGenerator.register(yjjitems.ice_axe, Models.HANDHELD);
        itemModelGenerator.register(yjjitems.ice_shovel, Models.HANDHELD);
        itemModelGenerator.register(yjjitems.ice_sword, Models.HANDHELD);

        itemModelGenerator.register(yjjitems.copper_hoe,Models.HANDHELD);
        itemModelGenerator.register(yjjitems.copper_pickaxe, Models.HANDHELD);
        itemModelGenerator.register(yjjitems.copper_axe, Models.HANDHELD);
        itemModelGenerator.register(yjjitems.copper_shovel, Models.HANDHELD);
        itemModelGenerator.register(yjjitems.copper_sword, Models.HANDHELD);

        itemModelGenerator.registerArmor((ArmorItem) yjjitems.ice_head);
        itemModelGenerator.registerArmor((ArmorItem) yjjitems.ice_chestplate);
        itemModelGenerator.registerArmor((ArmorItem) yjjitems.ice_leggings);
        itemModelGenerator.registerArmor((ArmorItem) yjjitems.ice_boots);

        itemModelGenerator.registerArmor((ArmorItem) yjjitems.copper_head);
        itemModelGenerator.registerArmor((ArmorItem) yjjitems.copper_chestplate);
        itemModelGenerator.registerArmor((ArmorItem) yjjitems.copper_leggings);
        itemModelGenerator.registerArmor((ArmorItem) yjjitems.copper_boots);
    }
}
