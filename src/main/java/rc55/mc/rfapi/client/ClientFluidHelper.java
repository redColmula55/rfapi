package rc55.mc.rfapi.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.jetbrains.annotations.Nullable;
import rc55.mc.rfapi.fluid.FluidTags;

@Environment(EnvType.CLIENT)
public class ClientFluidHelper {
    public static int getRenderColor(FluidState state, @Nullable BlockRenderView world, @Nullable BlockPos pos) {
        return getFluidRenderHandler(state.getFluid()).getFluidColor(world, pos, state);
    }

    public static FluidRenderHandler getFluidRenderHandler(Fluid fluid) {
        FluidRenderHandler handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
        if (handler == null) {
            handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid.isIn(FluidTags.LAVA) ? Fluids.LAVA : Fluids.WATER);
        }

        return handler;
    }
}
