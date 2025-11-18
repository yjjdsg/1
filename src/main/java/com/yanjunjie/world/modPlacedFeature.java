package com.yanjunjie.world;

import com.yanjunjie.YjjMod;
import com.yanjunjie.block.modBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.BlockMatchRuleTest;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.feature.OreFeatureConfig;

import java.util.List;

public class modPlacedFeature {

    public static final RegistryKey<ConfiguredFeature<?, ?>> ice_ore_key=registerKey("ice_ore_key");
    public static final RegistryKey<ConfiguredFeature<?, ?>> nether_ice_ore_key=registerKey("nether_ice_ore_key");
    public static final RegistryKey<ConfiguredFeature<?, ?>> end_ice_ore_key=registerKey("end_ice_ore_key");


    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        RuleTest stonePlace = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslatePlace = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherPlace = new TagMatchRuleTest(BlockTags.BASE_STONE_NETHER);
        RuleTest endPlace = new BlockMatchRuleTest(Blocks.END_STONE);

        List<OreFeatureConfig.Target> overWorld =
                List.of(OreFeatureConfig.createTarget(stonePlace, modBlocks.ice_ore.getDefaultState()),
                        OreFeatureConfig.createTarget(deepslatePlace, modBlocks.ice_ore.getDefaultState()));
        List<OreFeatureConfig.Target> nether =
                List.of(OreFeatureConfig.createTarget(netherPlace, modBlocks.ice_ore.getDefaultState()));
        List<OreFeatureConfig.Target> end =
                List.of(OreFeatureConfig.createTarget(endPlace, modBlocks.ice_ore.getDefaultState()));

        register(context, ice_ore_key, Feature.ORE, new OreFeatureConfig(overWorld, 12));
        register(context, nether_ice_ore_key, Feature.ORE, new OreFeatureConfig(nether, 12));
        register(context, end_ice_ore_key, Feature.ORE, new OreFeatureConfig(end, 12));
    }


    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, new Identifier(YjjMod.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
