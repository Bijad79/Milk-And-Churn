package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.platform.Services;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.function.Supplier;

public final class ModDataComponents {

//    public static final Supplier<DataComponentType<Integer>> CHARGE = Services.REGISTRY.registerDataComponent(
//            "charge",
//            builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT)
//    );

    private ModDataComponents() {}

    public static void init() {}
}
