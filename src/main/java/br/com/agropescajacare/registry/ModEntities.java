package br.com.agropescajacare.registry;

import br.com.agropescajacare.AgropescaJacare;
import br.com.agropescajacare.entity.JacareEntity;
import br.com.agropescajacare.entity.AguaProjectile;
import br.com.agropescajacare.entity.PingaProjectile;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
    private static final Identifier JACARE_ID = Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "jacare");
    private static final ResourceKey<EntityType<?>> JACARE_KEY = ResourceKey.create(Registries.ENTITY_TYPE, JACARE_ID);

    public static final EntityType<JacareEntity> JACARE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            JACARE_ID,
            FabricEntityType.Builder.createMob(
                    JacareEntity::new,
                    MobCategory.CREATURE,
                    builder -> builder.defaultAttributes(JacareEntity::createAttributes)
            )
                    // Spawn natural em chão firme nas áreas dos biomas aquáticos configurados.
                    .spawnPlacement(SpawnPlacementType.ON_GROUND,
                            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                            (type, level, reason, pos, random) -> true)
                    .sized(1.2F, 0.7F)
                    .build(JACARE_KEY)
    );

    private static final Identifier PINGA_PROJECTILE_ID = Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "pinga_projectile");
    private static final ResourceKey<EntityType<?>> PINGA_PROJECTILE_KEY = ResourceKey.create(Registries.ENTITY_TYPE, PINGA_PROJECTILE_ID);

    public static final EntityType<PingaProjectile> PINGA_PROJECTILE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            PINGA_PROJECTILE_ID,
            FabricEntityType.Builder.<PingaProjectile>create(PingaProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .build(PINGA_PROJECTILE_KEY)
    );

    private static final Identifier AGUA_PROJECTILE_ID = Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "agua_projectile");
    private static final ResourceKey<EntityType<?>> AGUA_PROJECTILE_KEY = ResourceKey.create(Registries.ENTITY_TYPE, AGUA_PROJECTILE_ID);

    public static final EntityType<AguaProjectile> AGUA_PROJECTILE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            AGUA_PROJECTILE_ID,
            FabricEntityType.Builder.<AguaProjectile>create(AguaProjectile::new, MobCategory.MISC)

                    .sized(0.25F, 0.25F)
                    .build(AGUA_PROJECTILE_KEY)
    );

    private ModEntities() {}

    public static void initialize() {
        // A referência à classe força o registro estático antes de o mod terminar de iniciar.
        AgropescaJacare.LOGGER.info("Entidades registradas: {}, {} e {}", BuiltInRegistries.ENTITY_TYPE.getKey(JACARE), BuiltInRegistries.ENTITY_TYPE.getKey(PINGA_PROJECTILE), BuiltInRegistries.ENTITY_TYPE.getKey(AGUA_PROJECTILE));
    }
}
