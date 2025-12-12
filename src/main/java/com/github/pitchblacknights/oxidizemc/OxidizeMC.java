package com.github.pitchblacknights.oxidizemc;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.io.ByteStreams;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class OxidizeMC implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("oxidizemc");
    public boolean libLoaded = false;

    @Override
    public void onInitialize() {
        LOGGER.info("ModInitializer");
        loadLib();

        try {
            Natives.ModInitializer_init();
        } catch (java.lang.UnsatisfiedLinkError e) {
            LOGGER.error("Unsatisfied Link for `ModInitializer_init()`");
        }
    }

    public void loadLib() {
        if (!libLoaded) {
            libLoaded = true;
            // Get and extract the rust code
            URL libResource = this.getClass().getClassLoader().getResource("rust/oxidizemc_test_mod.dll");
            if (libResource == null) {
                throw new RuntimeException("Could not find resource 'rust/oxidizemc_test_mod.dll'");
            }
            Path extractPath = FabricLoader.getInstance().getConfigDir().resolve("oxidizemc/extracted").toAbsolutePath();
            //noinspection ResultOfMethodCallIgnored
            extractPath.toFile().mkdirs();
            extractPath = Paths.get(extractPath + "/oxidizemc_test_mod.dll");
            try (InputStream in = libResource.openStream(); OutputStream out = Files.newOutputStream(extractPath)) {
                ByteStreams.copy(in, out);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            // Load and run the rust code
            System.load(extractPath.toAbsolutePath().toString());
        }
    }
}
