package com.yanjunjie.item;

import com.yanjunjie.YjjMod;
import com.yanjunjie.block.modBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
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
                    .icon(()->new ItemStack(yjjitems.ICE)).entries((displayContext, entries) ->{
                        entries.add(yjjitems.ICE);
                        entries.add(Items.BOOK);
                        entries.add(modBlocks.ice_block);
                        entries.add(modBlocks.ice_ore);
                        entries.add(yjjitems.ice_cake);
                        entries.add(yjjitems.flammable_ice);
                        entries.add(yjjitems.prospector);
                    }).build());

    public static void registerModGroup(){

    }
}
