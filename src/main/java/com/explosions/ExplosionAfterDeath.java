package com.explosions;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Level.ExplosionInteraction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ExplosionAfterDeath implements ModInitializer {
	public static final String MOD_ID = "explosion-after-death";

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

		ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
			String[] classNameSplit;
			String fullClassName = entity.getClass().getName().toString();
			String className;
			Level level = entity.level();

			// Okay. I found a class name.
			classNameSplit = fullClassName.split("\\.");
			className = classNameSplit[classNameSplit.length - 1];

			if (className.equals("ServerPlayer")) {
				// I want to explode player. More explosions!
				LOGGER.info("Boom!");
				level.explode(entity, entity.getX(), entity.getY(), entity.getZ(), 8.0F, ExplosionInteraction.TNT);
			}
		});
		
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
