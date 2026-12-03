package com.example.pethead;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public enum PetCreature {
    FOX("fox", false, PetModels::fox),
    WOLF("wolf", false, PetModels::wolf),
    CHICKEN("chicken", true, PetModels::chicken);

    public final Identifier texture;
    public final ModelLayerLocation layer;
    public final boolean hasWings; // el pollito aletea en vez de mover orejas
    public final String langKey;
    private final Supplier<LayerDefinition> definition;

    PetCreature(String id, boolean hasWings, Supplier<LayerDefinition> definition) {
        this.texture = Identifier.fromNamespaceAndPath("pethead", "textures/entity/" + id + ".png");
        this.layer = new ModelLayerLocation(Identifier.fromNamespaceAndPath("pethead", id), "main");
        this.hasWings = hasWings;
        this.langKey = "pethead.creature." + id;
        this.definition = definition;
    }

    public LayerDefinition createLayerDefinition() {
        return definition.get();
    }
}
