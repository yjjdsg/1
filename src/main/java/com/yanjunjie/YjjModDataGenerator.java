package com.yanjunjie;

import com.yanjunjie.gatagen.*;
import com.yanjunjie.world.modConfiguredFeatures;
import com.yanjunjie.world.modPlacedFeature;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class YjjModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack= fabricDataGenerator.createPack();
		pack.addProvider(modblocktagpro::new);
		pack.addProvider(moditemtagpro::new);
		pack.addProvider(modlootpro::new);
		pack.addProvider(modmodelpro::new);
		pack.addProvider(modrecipepro::new);
		pack.addProvider(modWorldpro::new);
	}

	@Override
	public void buildRegistry(RegistryBuilder registryBuilder) {
		registryBuilder.addRegistry(RegistryKeys.PLACED_FEATURE, modConfiguredFeatures::bootstrap);
		registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, modPlacedFeature::bootstrap);
	}
}
