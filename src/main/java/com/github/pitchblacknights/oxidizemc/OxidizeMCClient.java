package com.github.pitchblacknights.oxidizemc;

import net.fabricmc.api.ClientModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OxidizeMCClient implements ClientModInitializer {
    public static final String MOD_ID = "oxidizemc-client";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		LOGGER.info("ClientModInitializer");
		OxidizeMC main = new OxidizeMC();
//		main.loadLib();
		try {
			Natives.ClientModInitializer_init();
		} catch (java.lang.UnsatisfiedLinkError e) {
			LOGGER.error("Unsatisfied Link for `ClientModInitializer_init()`");
		}
	}
}
