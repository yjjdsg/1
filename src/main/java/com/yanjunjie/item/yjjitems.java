package com.yanjunjie.item;

import com.yanjunjie.YjjMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class yjjitems {
    public  static Item ICE=registeritems("ice",new Item(new Item.Settings()));

    public static void additemstogroup(FabricItemGroupEntries fabricItemGroupEntries){
        fabricItemGroupEntries.add(ICE);

    }
    private static Item registeritems(String name,Item item){
        return Registry.register(Registries.ITEM,new Identifier(YjjMod.MOD_ID,name),item);
    }
    public static void registerModitems(){

        YjjMod.LOGGER.info("successfully register mod");
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(yjjitems::additemstogroup);
    }
}
