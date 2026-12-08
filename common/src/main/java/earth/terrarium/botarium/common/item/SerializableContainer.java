package earth.terrarium.botarium.common.item;

import earth.terrarium.botarium.util.Serializable;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;

public interface SerializableContainer extends Container, Serializable {

    /**
     * Loads this container using the registries needed to decode item stacks on Minecraft 1.20.5+.
     * Implementations that do not serialize registry-dependent values may keep the legacy method.
     */
    default void deserialize(CompoundTag nbt, HolderLookup.Provider registries) {
        deserialize(nbt);
    }

    /**
     * Saves this container using the registries needed to encode item stacks on Minecraft 1.20.5+.
     * Implementations that do not serialize registry-dependent values may keep the legacy method.
     */
    default CompoundTag serialize(CompoundTag nbt, HolderLookup.Provider registries) {
        return serialize(nbt);
    }
}
