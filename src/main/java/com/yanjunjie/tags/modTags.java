package com.yanjunjie.tags;

import com.yanjunjie.YjjMod;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class modTags {
    public static class block{
        public static final TagKey <Block> prospector=createTag("prospector");


        private static TagKey<Block> createTag(String name){
            return TagKey.of(RegistryKeys.BLOCK,new Identifier(YjjMod.MOD_ID,name));
        }


    }
    public static class item{

    }
}
