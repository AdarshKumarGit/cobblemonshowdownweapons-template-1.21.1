package org.chubby.entity;

import net.minecraft.entity.*;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;
import org.chubby.ModEntities;

public class CharizardArrowEntity extends ArrowEntity {

    // Constructor used by entity registry (EntityType, World)
    public CharizardArrowEntity(EntityType<? extends ArrowEntity> type, World world) {
        super(type, world);
        this.setOnFireFor(100); // Fire overlay while flying
    }

    // Constructor used when shooting — sets owner so damage/kills are attributed correctly
    public CharizardArrowEntity(World world, LivingEntity owner) {
        super(ModEntities.CHARIZARD_ARROW, world);
        this.setOwner(owner);
        this.setPos(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
        this.setOnFireFor(100);
    }

    /**
     * Tick: continuously emit FLAME + SMALL_FLAME particles while the arrow is in flight.
     * Combined with setOnFireFor() this gives the "arrow with fire on top and flame" look —
     * the fire entity-overlay renders on the arrow model, and the particle trail shows a
     * flickering flame streaking behind it.
     */
    @Override
    public void tick() {
        super.tick();
        if (this.getWorld() instanceof ServerWorld sw) {
            // Core flame trail — slightly behind the arrow tip
            sw.spawnParticles(ParticleTypes.FLAME,
                    getX(), getY(), getZ(),
                    4,          // count
                    0.08, 0.08, 0.08, // spread
                    0.01);      // speed
            // Smaller sparks for the "on top" flicker effect
            sw.spawnParticles(ParticleTypes.SMALL_FLAME,
                    getX(), getY() + 0.15, getZ(),
                    2,
                    0.04, 0.04, 0.04,
                    0.005);
            // Occasional smoke puff so the fire reads clearly against bright backgrounds
            if (this.age % 4 == 0) {
                sw.spawnParticles(ParticleTypes.SMOKE,
                        getX(), getY(), getZ(),
                        1,
                        0.05, 0.05, 0.05,
                        0.01);
            }
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        super.onEntityHit(hit);
        Entity target = hit.getEntity();
        World world = this.getWorld();
        if (world.isClient()) return;

        target.setOnFireFor(3);

        // Knockback
        if (target instanceof LivingEntity living) {
            double dx = this.getVelocity().x, dz = this.getVelocity().z;
            double len = Math.sqrt(dx * dx + dz * dz);
            if (len > 0) {
                living.addVelocity((dx / len) * 0.6, 0.25, (dz / len) * 0.6);
                living.velocityModified = true;
            }
        }

        // Splash fire damage to nearby entities
        world.getOtherEntities(this, this.getBoundingBox().expand(2.0),
                        e -> e instanceof LivingEntity && e != target)
                .forEach(e -> {
                    ((LivingEntity) e).damage(world.getDamageSources().explosion(
                            this, this.getOwner() instanceof LivingEntity l ? l : null), 3.0f);
                    e.setOnFireFor(2);
                });

        // Impact burst particles
        if (world instanceof ServerWorld sw) {
            sw.spawnParticles(ParticleTypes.FLAME,    getX(), getY(), getZ(), 20, 0.8, 0.8, 0.8, 0.05);
            sw.spawnParticles(ParticleTypes.EXPLOSION, getX(), getY(), getZ(),  3, 0.3, 0.3, 0.3, 0.0);
        }
    }
}