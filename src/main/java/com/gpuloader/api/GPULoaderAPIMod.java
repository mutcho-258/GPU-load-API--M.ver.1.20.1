package com.gpuloader.api;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod("gpuloader_api")
public class GPULoaderAPIMod {
    private static final Logger LOGGER = LogUtils.getLogger();

    public GPULoaderAPIMod() {
        LOGGER.info("GPU-load API Mod Initialized");
    }
}
