package com.yanjunjie.gatagen;

import com.yanjunjie.item.yjjitems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class moditemtagpro extends FabricTagProvider.ItemTagProvider {
    public moditemtagpro(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(yjjitems.ice_head,yjjitems.ice_boots,yjjitems.ice_leggings,yjjitems.ice_chestplate);
    }
}
