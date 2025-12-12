package com.github.pitchblacknights.oxidizemc;

import net.fabricmc.api.DedicatedServerModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OxidizeMCServer implements DedicatedServerModInitializer {
    public static final String MOD_ID = "oxidizemc-server";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitializeServer() {
        LOGGER.info("DedicatedServerModInitializer");
        OxidizeMC main = new OxidizeMC();
//        main.loadLib();
        try {
            Natives.DedicatedServerModInitializer_init();
        } catch (java.lang.UnsatisfiedLinkError e) {
            LOGGER.error("Unsatisfied Link for `DedicatedServerModInitializer_init()`");
        }
    }
}
