package rc55.mc.rfapi.fluid;

import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import rc55.mc.rfapi.RFApiMain;

/**
 * Represents an object that can be a fluid
 * By default injected to {@link Fluid} {@link net.minecraft.fluid.FluidState}
 * @see net.minecraft.item.ItemConvertible Similar example from vanilla
 * @implNote This should always return the still form if the fluid is flowable.
 */
public interface IFluidConvertible {
    default Fluid asFluid() {
        RFApiMain.LOGGER.error("Detected default implementation for IFluidConvertible. You should always override this!");
        return Fluids.EMPTY;
    }
}
