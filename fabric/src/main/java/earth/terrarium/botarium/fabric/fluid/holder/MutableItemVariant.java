package earth.terrarium.botarium.fabric.fluid.holder;

import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.Nullable;

@SuppressWarnings("UnstableApiUsage")
public class MutableItemVariant implements ItemVariant {
    private final ItemStack stack;

    public MutableItemVariant(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public boolean isBlank() {
        return stack.isEmpty();
    }

    @Override
    public Item getObject() {
        return stack.getItem();
    }

    public @Nullable CompoundTag getNbt() {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? null : data.copyTag();
    }

    @Override
    public DataComponentPatch getComponents() {
        return ItemVariant.of(stack).getComponents();
    }

    @Override
    public DataComponentMap getComponentMap() {
        return ItemVariant.of(stack).getComponentMap();
    }

    @Override
    public ItemVariant withComponentChanges(DataComponentPatch changes) {
        return ItemVariant.of(stack).withComponentChanges(changes);
    }
}
