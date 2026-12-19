package rc55.mc.rfapi.mixin.fixes.block;

import net.minecraft.block.CoralParentBlock;
import net.minecraft.fluid.Fluid;
import net.minecraft.registry.tag.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import rc55.mc.rfapi.fluid.FluidTags;

@Mixin(CoralParentBlock.class)
public abstract class CoralParentBlockMixin {
    @ModifyArg(
            at = @At(value = "INVOKE", target = "Lnet/minecraft/fluid/FluidState;isIn(Lnet/minecraft/registry/tag/TagKey;)Z"),
            method = "isInWater"
    )
    private static TagKey<Fluid> rfapi$checkCanSurvive(TagKey<Fluid> tag) {
        return FluidTags.CORAL_SURVIVES;
    }
}
