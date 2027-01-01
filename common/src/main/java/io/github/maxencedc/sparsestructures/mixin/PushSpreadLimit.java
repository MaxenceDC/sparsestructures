package io.github.maxencedc.sparsestructures.mixin;

import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(RandomSpreadStructurePlacement.class)
public class PushSpreadLimit {

    // The name of the lambda depends on the loader: lambda$static$0 when not obfuscated (or in a dev env),
    // m_204995_ for Forge 1.20.1, method_40170 for Fabric before 26.1
    @ModifyConstant(method = {"lambda$static$0", "m_204995_", "method_40170"}, constant = @Constant(intValue = 4096))
    private static int pushSpreadLimit(int original) {
        return Integer.MAX_VALUE;
    }
}
