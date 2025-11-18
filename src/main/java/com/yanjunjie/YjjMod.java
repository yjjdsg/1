package com.yanjunjie;

import com.yanjunjie.entity.custom.modTiger;
import com.yanjunjie.entity.modEntity;
import com.yanjunjie.item.yjjitems;
import com.yanjunjie.screen.modScreenHanders;
import com.yanjunjie.world.gen.modWorldGen;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class YjjMod implements ModInitializer {
	public static final String MOD_ID = "yjj-mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		FuelRegistry.INSTANCE.add(yjjitems.flammable_ice,2000);

		modEntity.registerEntities();
		FabricDefaultAttributeRegistry.register(modEntity.TIGER, modTiger.createTigerAttributes());

		modScreenHanders.register();
		modWorldGen.generateModWorldGen();
	}
}