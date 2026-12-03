package com.example.pethead;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

/** Calcula, con suavizado, cómo reacciona la mascota al salto, la caída y el movimiento. */
final class PetAnimator {
    static final PetAnimator INSTANCE = new PetAnimator();

    float lift;    // píxeles que se levanta sobre el casco
    float squash;  // >0 aplastado al caer, <0 estirado al subir
    float air;     // 0 en el suelo, 1 en el aire
    float wag;     // movimiento lateral de la cola

    private float wagPhase;
    private boolean wasInAir;
    private long last = System.nanoTime();

    void update(LocalPlayer player, float reaction) {
        long now = System.nanoTime();
        float dt = Math.min((now - last) / 1.0e9f, 0.05f);
        last = now;
        if (dt <= 0f) return;

        Vec3 v = player.getDeltaMovement();
        boolean ground = player.onGround();
        double vy = v.y;
        float horizontal = (float) Math.sqrt(v.x * v.x + v.z * v.z);

        float targetLift = 0f;
        float targetSquash = 0f;
        if (!ground) {
            if (vy > 0.05) { targetLift = 3.0f; targetSquash = -0.6f; }   // subiendo
            else          { targetLift = 1.5f; targetSquash = -0.2f; }    // cayendo
        } else if (player.isCrouching()) {
            targetLift = -1.0f;
        }
        if (wasInAir && ground) squash = 1.0f; // impacto al aterrizar
        wasInAir = !ground;

        float follow = 1f - (float) Math.exp(-dt * 16f);
        lift += (targetLift * reaction - lift) * follow;
        squash += (targetSquash * reaction - squash) * (1f - (float) Math.exp(-dt * 9f));
        air += ((ground ? 0f : 1f) * reaction - air) * follow;

        wagPhase += dt * (2.5f + horizontal * 40f);
        wag = (float) Math.sin(wagPhase) * (0.08f + Math.min(horizontal, 0.3f) * 0.8f);
    }
}
