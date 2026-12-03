package com.example.pethead;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class PetModel extends EntityModel<AvatarRenderState> {
    private final ModelPart head, earL, earR, tail;
    private final boolean wings;
    private final float headX, earLx, earRx, earLz, earRz, tailX, tailY;

    public PetModel(ModelPart root, PetCreature creature) {
        super(root);
        this.wings = creature.hasWings;
        this.head = root.getChild("head");
        this.earL = root.getChild("ear_l");
        this.earR = root.getChild("ear_r");
        this.tail = root.getChild("tail");
        headX = head.xRot;
        earLx = earL.xRot; earRx = earR.xRot;
        earLz = earL.zRot; earRz = earR.zRot;
        tailX = tail.xRot; tailY = tail.yRot;
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        PetAnimator a = PetAnimator.INSTANCE;
        float t = state.ageInTicks;

        root.yScale = 1f - 0.18f * a.squash;
        root.xScale = root.zScale = 1f + 0.08f * a.squash;

        head.xRot = headX + (float) Math.sin(t * 0.08f) * 0.03f - a.air * 0.15f; // respira y levanta la cabeza
        if (wings) {
            float flap = a.air * (0.9f + (float) Math.sin(t * 1.6f) * 0.5f);
            earL.zRot = earLz + flap;   // aletea al saltar
            earR.zRot = earRz - flap;
        } else {
            earL.xRot = earLx + a.air * 0.7f - a.squash * 0.4f; // orejas hacia atrás al saltar
            earR.xRot = earRx + a.air * 0.7f - a.squash * 0.4f;
        }
        tail.yRot = tailY + a.wag;
        tail.xRot = tailX - a.air * 0.4f;
    }
}
