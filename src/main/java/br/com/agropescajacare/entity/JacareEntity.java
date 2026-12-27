package br.com.agropescajacare.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import br.com.agropescajacare.registry.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** Jacaré único: o estado Agropesca é sincronizado e salvo no mundo. */
public class JacareEntity extends PathfinderMob {
    private static final EntityDataAccessor<Boolean> AGROPESCA =
            SynchedEntityData.defineId(JacareEntity.class, EntityDataSerializers.BOOLEAN);

    public JacareEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setCustomName(net.minecraft.network.chat.Component.literal("Jacaré"));
        this.setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 24.0)
                .add(Attributes.MOVEMENT_SPEED, 0.22);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(AGROPESCA, false);
    }

    public boolean isAgropesca() {
        return this.entityData.get(AGROPESCA);
    }

    public void setAgropesca(boolean value) {
        this.entityData.set(AGROPESCA, value);
        this.setCustomName(net.minecraft.network.chat.Component.literal(value ? "Agropesca Jacaré" : "Jacaré"));
        this.setCustomNameVisible(true);
    }

    @Override
    public void tick() {
        super.tick();
        // Água limpa o efeito; a checagem ocorre no servidor para evitar dessincronização.
        if (!this.level().isClientSide()) {
            if (this.isAgropesca() && this.isInWaterOrBubble()) {
                this.setAgropesca(false);
            } else if (this.isAgropesca() && this.tickCount % 144 == 0) {
                // O riff dura aproximadamente 7,2 segundos; toca novamente ao terminar.
                this.level().playSound(null, this.blockPosition(), ModSounds.BANJO_RIFF,
                        SoundSource.NEUTRAL, 0.85F, 1.0F);
            }
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("AgropescaState", this.isAgropesca());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setAgropesca(tag.getBoolean("AgropescaState"));
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }
}
