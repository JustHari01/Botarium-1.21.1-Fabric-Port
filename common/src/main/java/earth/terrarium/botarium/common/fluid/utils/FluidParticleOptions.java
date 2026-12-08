package earth.terrarium.botarium.common.fluid.utils;

import com.mojang.serialization.MapCodec;
import earth.terrarium.botarium.Botarium;
import earth.terrarium.botarium.common.fluid.base.FluidHolder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.NotNull;

public record FluidParticleOptions(FluidHolder fluid) implements ParticleOptions {

    @Override
    public @NotNull ParticleType<?> getType() {
        return Botarium.FLUID_PARTICLE.get();
    }

    public static final MapCodec<FluidParticleOptions> CODEC = FluidHolder.NEW_CODEC
        .xmap(FluidParticleOptions::new, FluidParticleOptions::fluid)
        .fieldOf("fluid");

    public static final StreamCodec<RegistryFriendlyByteBuf, FluidParticleOptions> STREAM_CODEC = StreamCodec.of(
        (buffer, options) -> options.fluid.writeToBuffer(buffer),
        buffer -> new FluidParticleOptions(FluidHolder.readFromBuffer(buffer))
    );
}
