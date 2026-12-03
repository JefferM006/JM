package com.example.pethead;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Modelos de los animalitos. Origen (0,0,0) = encima del casco; Y negativo = hacia arriba;
 * Z negativo = hacia adelante. Cada modelo tiene: body, head, ear_l, ear_r, tail.
 */
final class PetModels {
    private PetModels() {}

    static LayerDefinition fox() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-3, -4, -4, 6, 4, 8), PartPose.ZERO);
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16)
                .addBox(-2.5f, -4, -4, 5, 4, 4), PartPose.offset(0, 0, -4));
        head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(30, 22)
                .addBox(-1.5f, -2, -2, 3, 2, 2), PartPose.offset(0, 0, -4));
        root.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(30, 16)
                .addBox(-1, -2, -0.5f, 2, 2, 1), PartPose.offset(-1.5f, -4, -5.5f));
        root.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(30, 16)
                .addBox(-1, -2, -0.5f, 2, 2, 1), PartPose.offset(1.5f, -4, -5.5f));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26)
                .addBox(-1.5f, -1.5f, 0, 3, 3, 6), PartPose.offsetAndRotation(0, -2.5f, 4, -0.15f, 0.5f, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }

    static LayerDefinition wolf() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-3, -5, -4.5f, 6, 5, 9), PartPose.ZERO);
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16)
                .addBox(-3, -5, -5, 6, 5, 5), PartPose.offset(0, 0, -4.5f));
        head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(32, 16)
                .addBox(-1.5f, -2, -3, 3, 2, 3), PartPose.offset(0, 0, -5));
        root.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(24, 16)
                .addBox(-1, -2, -0.5f, 2, 2, 1), PartPose.offset(-2, -5, -6.5f));
        root.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(24, 16)
                .addBox(-1, -2, -0.5f, 2, 2, 1), PartPose.offset(2, -5, -6.5f));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 28)
                .addBox(-1, -1, 0, 2, 2, 7), PartPose.offsetAndRotation(0, -3.5f, 4.5f, 0.3f, 0, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }

    static LayerDefinition chicken() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.5f, -5, -3, 5, 5, 6), PartPose.ZERO);
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 14)
                .addBox(-1.5f, -3, -2.5f, 3, 3, 3), PartPose.offset(0, -5, -3));
        head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(24, 18)
                .addBox(-0.5f, -0.5f, -1, 1, 1, 1), PartPose.offset(0, -1.5f, -2.5f));
        root.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(24, 0)
                .addBox(-1, 0, 0, 1, 3, 4), PartPose.offset(-2.5f, -4.5f, -2));
        root.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(24, 0)
                .addBox(0, 0, 0, 1, 3, 4), PartPose.offset(2.5f, -4.5f, -2));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(24, 10)
                .addBox(-1.5f, -3, 0, 3, 3, 2), PartPose.offsetAndRotation(0, -3, 3, -0.5f, 0, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }
}
