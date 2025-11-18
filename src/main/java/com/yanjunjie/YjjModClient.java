package com.yanjunjie;

import com.yanjunjie.block.modBlocks;
import com.yanjunjie.item.custom.modArmorItem;
import com.yanjunjie.item.moditemgroup;
import com.yanjunjie.item.yjjitems;
import com.yanjunjie.screen.dryingMachineScreen;
import com.yanjunjie.screen.modScreenHanders;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.ArmorItem;

public class YjjModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        yjjitems.registerModitems();
        moditemgroup.registerModGroup();
        modBlocks.registerModBlocks();
        BlockRenderLayerMap.INSTANCE.putBlock(modBlocks.ice_block_door, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(modBlocks.ice_block_trapdoor,RenderLayer.getCutout());

        HandledScreens.register(modScreenHanders.DRYING_MACHINE_SCREEN_HANDLER, dryingMachineScreen::new);
        modArmorItem.register();
    }
}
