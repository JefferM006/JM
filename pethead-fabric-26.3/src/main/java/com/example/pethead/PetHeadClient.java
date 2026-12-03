package com.example.pethead;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class PetHeadClient implements ClientModInitializer {
    private static KeyMapping toggleKey;
    private static KeyMapping cycleKey;

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void onInitializeClient() {
        PetConfig.load();

        toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.pethead.toggle",
                InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, KeyMapping.Category.MISC));
        cycleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.pethead.cycle",
                InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J, KeyMapping.Category.MISC));

        for (PetCreature c : PetCreature.values()) {
            ModelLayerRegistry.registerModelLayer(c.layer, c::createLayerDefinition);
        }

        LivingEntityRenderLayerRegistrationCallback.EVENT.register((entityType, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer avatarRenderer) {
                helper.register(new PetLayer(avatarRenderer, context.getModelSet()));
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (toggleKey.consumeClick()) {
                PetConfig cfg = PetConfig.get();
                cfg.enabled = !cfg.enabled;
                PetConfig.save();
                say(mc, Component.translatable(cfg.enabled ? "pethead.msg.on" : "pethead.msg.off"));
            }
            while (cycleKey.consumeClick()) {
                PetConfig.get().cycleCreature();
                PetConfig.get().enabled = true;
                say(mc, Component.translatable(PetConfig.get().creature().langKey));
            }
        });
    }

    private static void say(Minecraft mc, Component msg) {
        if (mc.player != null) mc.player.displayClientMessage(msg, true);
    }
}
