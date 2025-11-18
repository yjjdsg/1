package com.yanjunjie.gatagen;

import com.yanjunjie.block.modBlocks;
import com.yanjunjie.item.yjjitems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.ShapelessRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.function.Consumer;

public class modrecipepro extends FabricRecipeProvider {
    public modrecipepro(FabricDataOutput output) {
        super(output);
    }

    private  static final List<ItemConvertible> ICE_ORE_LIST=List.of(modBlocks.ice_ore);

    @Override
    public void generate(Consumer<RecipeJsonProvider> consumer) {
        offerReversibleCompactingRecipes(consumer, RecipeCategory.MISC, yjjitems.ice,
                RecipeCategory.BUILDING_BLOCKS, modBlocks.ice_block);
        offerSmelting(consumer,ICE_ORE_LIST,RecipeCategory.MISC,yjjitems.ice,0.7f,200,"ice_ore");
        offerBlasting(consumer,ICE_ORE_LIST,RecipeCategory.MISC,yjjitems.ice,0.7f,100,"ice_ore");
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.SUGAR,3)
                .pattern("###")
                .input('#',Items.BEETROOT)
                .criterion(hasItem(Items.BEETROOT),conditionsFromItem(Items.BEETROOT))
                .offerTo(consumer,new Identifier("yjj-mod","sugar_from_beetroot"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,modBlocks.drying_Machine,1)
                .pattern("   ")
                .pattern("# #")
                .pattern("###")
                .input('#', Items.STONE)
                .criterion(hasItem(Items.STONE),conditionsFromItem(Items.STONE))
                .offerTo(consumer,new Identifier("yjj-mod","drying_machine_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.prospector,1)
                .pattern("###")
                .input('#', yjjitems.ice)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","prospector_recipe"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_cake,9)
                .input(yjjitems.ice)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_cake_recipe"));
//        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_axe,1)
//                .pattern(" ##")
//                .pattern(" .#")
//                .pattern(" . ")
//                .input('#', yjjitems.ice)
//                .input('.',Items.STICK)
//                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
//                .offerTo(consumer,new Identifier("yjj-mod","ice_axe_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_hoe,1)
                .pattern(" ##")
                .pattern(" . ")
                .pattern(" . ")
                .input('#', yjjitems.ice)
                .input('.',Items.STICK)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_hoe_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_pickaxe,1)
                .pattern("###")
                .pattern(" . ")
                .pattern(" . ")
                .input('#', yjjitems.ice)
                .input('.',Items.STICK)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_pickaxe_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_shovel,1)
                .pattern(" # ")
                .pattern(" . ")
                .pattern(" . ")
                .input('#', yjjitems.ice)
                .input('.',Items.STICK)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_shovel_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_boots,1)
                .pattern("# #")
                .pattern("# #")
                .input('#', yjjitems.ice)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_boots_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_chestplate,1)
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .input('#', yjjitems.ice)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_chestplate_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_head,1)
                .pattern("###")
                .pattern("# #")
                .input('#', yjjitems.ice)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_head_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_sword,1)
                .pattern(" # ")
                .pattern(" # ")
                .pattern(" . ")
                .input('#', yjjitems.ice)
                .input('.',Items.STICK)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_sword_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.ice_leggings,1)
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .input('#', yjjitems.ice)
                .criterion(hasItem(yjjitems.ice),conditionsFromItem(yjjitems.ice))
                .offerTo(consumer,new Identifier("yjj-mod","ice_leggings_recipe"));


        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_axe,1)
                .pattern(" ##")
                .pattern(" .#")
                .pattern(" . ")
                .input('#', Items.COPPER_INGOT)
                .input('.',Items.STICK)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_axe_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_hoe,1)
                .pattern(" ##")
                .pattern(" . ")
                .pattern(" . ")
                .input('#', Items.COPPER_INGOT)
                .input('.',Items.STICK)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_hoe_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_pickaxe,1)
                .pattern("###")
                .pattern(" . ")
                .pattern(" . ")
                .input('#', Items.COPPER_INGOT)
                .input('.',Items.STICK)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_pickaxe_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_shovel,1)
                .pattern(" # ")
                .pattern(" . ")
                .pattern(" . ")
                .input('#', Items.COPPER_INGOT)
                .input('.',Items.STICK)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_shovel_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_boots,1)
                .pattern("# #")
                .pattern("# #")
                .input('#', Items.COPPER_INGOT)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_boots_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_chestplate,1)
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .input('#', Items.COPPER_INGOT)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_chestplate_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_head,1)
                .pattern("###")
                .pattern("# #")
                .input('#', Items.COPPER_INGOT)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_head_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_sword,1)
                .pattern(" # ")
                .pattern(" # ")
                .pattern(" . ")
                .input('#',Items.COPPER_INGOT)
                .input('.',Items.STICK)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_sword_recipe"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC,yjjitems.copper_leggings,1)
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .input('#', Items.COPPER_INGOT)
                .criterion(hasItem(Items.COPPER_INGOT),conditionsFromItem(Items.COPPER_INGOT))
                .offerTo(consumer,new Identifier("yjj-mod","copper_leggings_recipe"));
    }
}
