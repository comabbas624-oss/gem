package com.example.fivegems;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FiveGemsMod implements ModInitializer {
    public static final String MOD_ID = "fivegems";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerItems();

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                GemType active = GemType.getActiveGem(player);
                if (active != null) {
                    active.applyHeldEffect(player);
                }
            }
        });

        LOGGER.info("Five Gems Mod initialized.");
    }
}
