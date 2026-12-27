package br.com.agropescajacare.entity;

import br.com.agropescajacare.registry.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import br.com.agropescajacare.registry.ModItems;

/** Garrafa arremessável: transforma apenas o Jacaré atingido. */
public class PingaProjectile extends ThrowableItemProjectile {
    public PingaProjectile(EntityType<? extends PingaProjectile> type, Level level) {
        super(type, level);
    }

    public PingaProjectile(LivingEntity owner, Level level) {
        super(ModEntities.PINGA_PROJECTILE, owner, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.PINGA;
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (!this.level().isClientSide() && hit.getEntity() instanceof JacareEntity jacare && !jacare.isAgropesca()) {
            jacare.setAgropesca(true);
        }
        if (!this.level().isClientSide()) this.discard();
    }

    @Override
    protected void onHit(net.minecraft.world.phys.HitResult hit) {
        super.onHit(hit);
        if (!this.level().isClientSide()) this.discard();
    }

}
