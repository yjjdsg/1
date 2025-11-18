package com.yanjunjie.item;

import com.yanjunjie.YjjMod;
import com.yanjunjie.block.modBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class moditemgroup {
    public static final ItemGroup yjjItemGroup= Registry.register(Registries.ITEM_GROUP,
            new Identifier(YjjMod.MOD_ID,"yjj_group"),
            FabricItemGroup.builder().displayName(Text.translatable("itemGroup.yjj_group"))
                    .icon(()->new ItemStack(yjjitems.ice)).entries((displayContext, entries) ->{
                        entries.add(yjjitems.ice);
                        entries.add(Items.BOOK);
                        entries.add(modBlocks.ice_block);
                        entries.add(modBlocks.ice_ore);
                        entries.add(yjjitems.ice_cake);
                        entries.add(yjjitems.flammable_ice);
                        entries.add(yjjitems.prospector);
                        entries.add(modBlocks.ice_user_block);


                        entries.add(modBlocks.ice_block_door);
                        entries.add(modBlocks.ice_block_button);
                        entries.add(modBlocks.ice_block_fence);
                        entries.add(modBlocks.ice_block_fence_gate);
                        entries.add(modBlocks.ice_block_slab);
                        entries.add(modBlocks.ice_block_pressure_plate);
                        entries.add(modBlocks.ice_block_stair);
                        entries.add(modBlocks.ice_block_trapdoor);
                        entries.add(modBlocks.ice_block_wall);

                        entries.add(yjjitems.ice_pickaxe);
                        entries.add(yjjitems.ice_axe);
                        entries.add(yjjitems.ice_shovel);
                        entries.add(yjjitems.ice_sword);
                        entries.add(yjjitems.ice_hoe);

                        entries.add(yjjitems.copper_pickaxe);
                        entries.add(yjjitems.copper_axe);
                        entries.add(yjjitems.copper_shovel);
                        entries.add(yjjitems.copper_sword);
                        entries.add(yjjitems.copper_hoe);

                        entries.add(yjjitems.ice_head);
                        entries.add(yjjitems.ice_boots);
                        entries.add(yjjitems.ice_leggings);
                        entries.add(yjjitems.ice_chestplate);

                        entries.add(yjjitems.copper_head);
                        entries.add(yjjitems.copper_boots);
                        entries.add(yjjitems.copper_leggings);
                        entries.add(yjjitems.copper_chestplate);

                        entries.add(modBlocks.drying_Machine);
                    }).build());

    public static void registerModGroup(){

    }
}
