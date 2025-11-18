package com.yanjunjie.item;

import com.yanjunjie.YjjMod;
import com.yanjunjie.item.custom.modArmorItem;
import com.yanjunjie.item.custom.prospector;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class yjjitems {
    public  static Item ice=registeritems("ice",new Item(new Item.Settings()));
    public static Item ice_cake=registeritems("ice_cake",new Item(new FabricItemSettings().food(modFoodComponents.ice_cake)));
    public static Item flammable_ice=registeritems("flammable_ice",new Item(new FabricItemSettings()));
    public static Item prospector=registeritems("prospector",new prospector(new  FabricItemSettings().maxDamage(64)));
    public  static Item ice_pickaxe=registeritems("ice_pickaxe",
            new PickaxeItem(modToolmaterial.ice,0,0,new FabricItemSettings()));
    public  static Item ice_axe=registeritems("ice_axe",
            new AxeItem(modToolmaterial.ice,7,-4,new FabricItemSettings()));
    public  static Item ice_shovel=registeritems("ice_shovel",
            new ShovelItem(modToolmaterial.ice,0,0,new FabricItemSettings()));
    public  static Item ice_sword=registeritems("ice_sword",
            new SwordItem(modToolmaterial.ice,5,2,new FabricItemSettings()));
    public  static Item ice_hoe=registeritems("ice_hoe",
            new HoeItem(modToolmaterial.ice,0,0,new FabricItemSettings()));

    public  static Item copper_pickaxe=registeritems("copper_pickaxe",
            new PickaxeItem(modToolmaterial.copper,0,-1,new FabricItemSettings()));
    public  static Item copper_axe=registeritems("copper_axe",
            new AxeItem(modToolmaterial.copper,4,-4,new FabricItemSettings()));
    public  static Item copper_shovel=registeritems("copper_shovel",
            new ShovelItem(modToolmaterial.copper,0,-1,new FabricItemSettings()));
    public  static Item copper_sword=registeritems("copper_sword",
            new SwordItem(modToolmaterial.copper,2,2,new FabricItemSettings()));
    public  static Item copper_hoe=registeritems("copper_hoe",
            new HoeItem(modToolmaterial.copper,0,-1,new FabricItemSettings()));


    public static ArmorItem ice_head=(ArmorItem) registeritems("ice_head",
            new modArmorItem(modArmormaterial.icer,ArmorItem.Type.HELMET,new  FabricItemSettings()));
    public static ArmorItem ice_chestplate=(ArmorItem)registeritems("ice_chestplate",
            new ArmorItem(modArmormaterial.icer,ArmorItem.Type.CHESTPLATE,new  FabricItemSettings()));
    public static ArmorItem ice_leggings=(ArmorItem)registeritems("ice_leggings",
            new ArmorItem(modArmormaterial.icer,ArmorItem.Type.LEGGINGS,new  FabricItemSettings()));
    public static ArmorItem ice_boots=(ArmorItem)registeritems("ice_boots",
            new ArmorItem(modArmormaterial.icer,ArmorItem.Type.BOOTS,new  FabricItemSettings()));

    public static ArmorItem copper_head=(ArmorItem) registeritems("copper_head",
            new modArmorItem(modArmormaterial.coppers,ArmorItem.Type.HELMET,new  FabricItemSettings()));
    public static ArmorItem copper_chestplate=(ArmorItem)registeritems("copper_chestplate",
            new ArmorItem(modArmormaterial.coppers,ArmorItem.Type.CHESTPLATE,new  FabricItemSettings()));
    public static ArmorItem copper_leggings=(ArmorItem)registeritems("copper_leggings",
            new ArmorItem(modArmormaterial.coppers,ArmorItem.Type.LEGGINGS,new  FabricItemSettings()));
    public static ArmorItem copper_boots=(ArmorItem)registeritems("copper_boots",
            new ArmorItem(modArmormaterial.coppers,ArmorItem.Type.BOOTS,new  FabricItemSettings()));

    public static Item corn=registeritems("corn",new Item(new FabricItemSettings().food(modFoodComponents.corn)));


    private static Item registeritems(String name, Item item){
        return Registry.register(Registries.ITEM,new Identifier(YjjMod.MOD_ID,name),item);
    }
    public static void registerModitems(){

        YjjMod.LOGGER.info("successfully register mod");

    }
}
