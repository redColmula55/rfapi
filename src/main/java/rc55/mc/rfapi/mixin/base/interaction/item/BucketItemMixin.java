package rc55.mc.rfapi.mixin.base.interaction.item;

import net.minecraft.fluid.Fluid;
import net.minecraft.item.BucketItem;
import net.minecraft.registry.tag.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import rc55.mc.rfapi.fluid.FluidTags;

@Mixin(BucketItem.class)
public abstract class BucketItemMixin {
    @ModifyArg(
            at = @At(value = "INVOKE", target = "Lnet/minecraft/fluid/Fluid;isIn(Lnet/minecraft/registry/tag/TagKey;)Z"),
            method = "placeFluid",
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/world/dimension/DimensionType;ultrawarm()Z"),
                    to = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/BlockPos;getX()I")
            )
    )
    public TagKey<Fluid> rfapi$hookUltrawarmPlaceableCheck(TagKey<Fluid> tag) {
        return tag == net.minecraft.registry.tag.FluidTags.WATER ? FluidTags.DISAPPEAR_IN_ULTRAWARM : tag;
    }
}
