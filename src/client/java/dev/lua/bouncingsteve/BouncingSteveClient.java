package dev.lua.bouncingsteve;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.Locale;

public final class BouncingSteveClient implements ClientModInitializer {
    private static final String CATEGORY = "category.bouncing_steve";

    private static final KeyMapping RESYNC_KEY = new KeyMapping(
            "key.bouncing_steve.resync",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_B,
            CATEGORY
    );

    private static final KeyMapping TOGGLE_KEY = new KeyMapping(
            "key.bouncing_steve.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_V,
            CATEGORY
    );

    private static final KeyMapping BPM_DOWN_KEY = new KeyMapping(
            "key.bouncing_steve.bpm_down",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_LEFT_BRACKET,
            CATEGORY
    );

    private static final KeyMapping BPM_UP_KEY = new KeyMapping(
            "key.bouncing_steve.bpm_up",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_BRACKET,
            CATEGORY
    );

    @Override
    public void onInitializeClient() {
        KeyBindingHelper.registerKeyBinding(RESYNC_KEY);
        KeyBindingHelper.registerKeyBinding(TOGGLE_KEY);
        KeyBindingHelper.registerKeyBinding(BPM_DOWN_KEY);
        KeyBindingHelper.registerKeyBinding(BPM_UP_KEY);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (RESYNC_KEY.consumeClick()) {
                BounceController.resetToNow();
                showActionBar(client, "Bouncing Steve: beat resynced");
            }

            while (TOGGLE_KEY.consumeClick()) {
                boolean enabled = BounceController.toggle();
                showActionBar(
                        client,
                        enabled
                                ? "Bouncing Steve: effect ON"
                                : "Bouncing Steve: effect OFF"
                );
            }

            while (BPM_DOWN_KEY.consumeClick()) {
                showBpm(client, BounceController.decreaseBpm());
            }

            while (BPM_UP_KEY.consumeClick()) {
                showBpm(client, BounceController.increaseBpm());
            }
        });
    }

    private static void showBpm(Minecraft client, float bpm) {
        showActionBar(
                client,
                String.format(Locale.ROOT, "Bouncing Steve: %.0f BPM", bpm)
        );
    }

    private static void showActionBar(Minecraft client, String message) {
        if (client.player != null) {
            client.player.displayClientMessage(Component.literal(message), true);
        }
    }
}
