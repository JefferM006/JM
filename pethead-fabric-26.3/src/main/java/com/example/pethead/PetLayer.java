package com.example.pethead;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

/** Dibuja la mascota sobre la cabeza del jugador, después del casco, para que quede encima. */
public class PetLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final PetModel[] models;

    public PetLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent, EntityModelSet modelSet) {
        super(parent);
        PetCreature[] all = PetCreature.values();
        models = new PetModel[all.length];
        for (int i = 0; i < all.length; i++) {
            models[i] = new PetModel(modelSet.bakeLayer(all[i].layer), all[i]);
        }
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        PetConfig cfg = PetConfig.get();
        Minecraft mc = Minecraft.getInstance();
        if (!cfg.enabled || state.isInvisible || mc.player == null) return;
        if (state.id != mc.player.getId()) return; // solo tu personaje

        PetCreature creature = cfg.creature();
        PetAnimator.INSTANCE.update(mc.player, cfg.jumpReaction);

        poseStack.pushPose();
        getParentModel().head.translateAndRotate(poseStack);
        float lift = PetAnimator.INSTANCE.lift * cfg.scale;
        poseStack.translate(0f, (-8.6f * 1f - lift) / 16f, 0f); // encima del casco + salto
        poseStack.scale(cfg.scale, cfg.scale, cfg.scale);
        collector.submitModel(models[creature.ordinal()], state, poseStack,
                RenderTypes.entityCutoutNoCull(creature.texture),
                light, OverlayTexture.NO_OVERLAY, state.outlineColor, null);
        poseStack.popPose();
    }
}
