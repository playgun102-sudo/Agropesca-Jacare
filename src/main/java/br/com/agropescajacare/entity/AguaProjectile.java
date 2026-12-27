package br.com.agropescajacare.entity;

import br.com.agropescajacare.registry.ModEntities;
import br.com.agropescajacare.registry.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** Garrafa de água arremessável que desfaz a forma Agropesca. */
public final class AguaProjectile extends ThrowableItemProjectile {
    public AguaProjectile(EntityType<? extends AguaProjectile> type, Level level) {
        super(type, level);
    }

    public AguaProjectile(LivingEntity owner, Level level) {
        super(ModEntities.AGUA_PROJECTILE, owner, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.AGUA;
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (!this.level().isClientSide() && hit.getEntity() instanceof JacareEntity jacare) {
            jacare.setAgropesca(false);
        }
        if (!this.level().isClientSide()) this.discard();
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!this.level().isClientSide()) this.discard();
    }
}
