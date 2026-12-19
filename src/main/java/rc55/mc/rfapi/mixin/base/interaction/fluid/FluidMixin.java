package rc55.mc.rfapi.mixin.base.interaction.fluid;

import net.minecraft.fluid.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import rc55.mc.rfapi.fluid.IFluidConvertible;
import rc55.mc.rfapi.fluid.IFluidWithSettings;

@Mixin(Fluid.class)
public class FluidMixin implements IFluidWithSettings, IFluidConvertible {
    @Override
    public Fluid asFluid() {
        return (Fluid)(Object) this;
    }
}
