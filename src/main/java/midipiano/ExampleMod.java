package midipiano;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "midi-piano";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("MIDI Piano mod initializing...");
		
		// Initialize blocks and items
		ModBlocks.initialize();
		ModItems.initialize();
		ModBlockEntities.initialize();
		
		// Add items to creative tab
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(content -> {
			content.add(ModItems.PIANO);
			content.add(ModItems.GRAND_PIANO);
			content.add(ModItems.ELECTRIC_PIANO);
		});
		
		LOGGER.info("MIDI Piano mod initialized successfully!");
	}
}