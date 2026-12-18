package fuzs.partycreepers.common.init;

import fuzs.partycreepers.common.PartyCreepers;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModTags {
    public static class EntityTypes {
        public static final TagKey<EntityType<?>> EXPLOSIVE_CREEPERS_ENTITY_TYPE_TAG = register("explosive_creepers");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, PartyCreepers.id(name));
        }
    }
}
