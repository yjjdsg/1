package com.yanjunjie;

import com.yanjunjie.block.modBlocks;
import com.yanjunjie.item.moditemgroup;
import com.yanjunjie.item.yjjitems;
import net.fabricmc.api.ClientModInitializer;

public class YjjModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        yjjitems.registerModitems();
        moditemgroup.registerModGroup();
        modBlocks.registerModBlocks();

    }
}
