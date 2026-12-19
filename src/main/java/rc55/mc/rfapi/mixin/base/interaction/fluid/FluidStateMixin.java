package rc55.mc.rfapi.mixin.base.interaction.fluid;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import rc55.mc.rfapi.fluid.FluidHelper;
import rc55.mc.rfapi.fluid.IFluidConvertible;

@Mixin(FluidState.class)
public abstract class FluidStateMixin implements IFluidConvertible {
    @Shadow
    public abstract Fluid getFluid();

    @WrapMethod(method = "canBeReplacedWith")
    public boolean rfapi$hookCustomFlowIntoLogic(BlockView world, BlockPos pos, Fluid fluid, Direction direction, Operation<Boolean> original) {
        return FluidHelper.canBeReplacedWith(this.getFluid(), (FluidState)(Object) this, world, pos, fluid, direction);
    }

    @Override
    public Fluid asFluid() {
        return this.getFluid();
    }
}
