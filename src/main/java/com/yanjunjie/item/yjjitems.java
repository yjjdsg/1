package com.yanjunjie.item;

import com.yanjunjie.YjjMod;
import com.yanjunjie.item.custom.prospector;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class yjjitems {
    public  static Item ICE=registeritems("ice",new Item(new Item.Settings()));
    public static Item ice_cake=registeritems("ice_cake",new Item(new FabricItemSettings().food(modFoodComponents.ice_cake)));
    public static Item flammable_ice=registeritems("flammable_ice",new Item(new FabricItemSettings()));
    public static Item prospector=registeritems("prospector",new prospector(new  FabricItemSettings().maxDamage(64)));





    private static Item registeritems(String name,Item item){
        return Registry.register(Registries.ITEM,new Identifier(YjjMod.MOD_ID,name),item);
    }
    public static void registerModitems(){

        YjjMod.LOGGER.info("successfully register mod");

    }
}
