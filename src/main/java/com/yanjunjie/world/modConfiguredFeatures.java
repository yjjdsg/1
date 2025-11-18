package com.yanjunjie.world;

import com.yanjunjie.YjjMod;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;

import java.util.List;

public class modConfiguredFeatures {

    public static final RegistryKey<PlacedFeature> ice_ore_placed_key=registerKey("ice_ore_placed_key");
    public static final RegistryKey<PlacedFeature> nether_ice_ore_placed_key=registerKey("nether_ice_ore_placed_key");
    public static final RegistryKey<PlacedFeature> end_ice_ore_placed_key=registerKey("end_ice_ore_placed_key");

    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatureRegistryEntryLookup = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
        register(context, ice_ore_placed_key, configuredFeatureRegistryEntryLookup.getOrThrow(modPlacedFeature.ice_ore_key),
                modOrePlacement.modifiersWithCount(10,
                HeightRangePlacementModifier.trapezoid(YOffset.fixed(-50), YOffset.fixed(80))));
        register(context, nether_ice_ore_placed_key, configuredFeatureRegistryEntryLookup.getOrThrow(modPlacedFeature.nether_ice_ore_key),
                modOrePlacement.modifiersWithCount(10,
                        HeightRangePlacementModifier.trapezoid(YOffset.fixed(-50), YOffset.fixed(80))));
        register(context, end_ice_ore_placed_key, configuredFeatureRegistryEntryLookup.getOrThrow(modPlacedFeature.end_ice_ore_key),
                modOrePlacement.modifiersWithCount(10,
                        HeightRangePlacementModifier.trapezoid(YOffset.fixed(-50), YOffset.fixed(80))));
    }

// 3 个用法  新


    public static RegistryKey<PlacedFeature> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(YjjMod.MOD_ID, name));
    }

// 0 个用法  新

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
