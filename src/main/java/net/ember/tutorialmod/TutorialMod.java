package net.ember.tutorialmod;

import net.ember.tutorialmod.blocks.ModBlocks;
import net.ember.tutorialmod.creativemodetab.ModCreativeModeTabs;
import net.ember.tutorialmod.data.ModDataComponents;
import net.ember.tutorialmod.item.ModItems;
import net.ember.tutorialmod.registries.ModFuels;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TutorialMod implements ModInitializer {
	public static final String MOD_ID = "tutorialmod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModCreativeModeTabs.registerModCreativeTabs();


		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModFuels.registerFuels();
		ModDataComponents.registerDataComponents();
	}


}
