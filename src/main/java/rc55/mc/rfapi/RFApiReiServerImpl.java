package rc55.mc.rfapi;

import me.shedaniel.rei.api.common.display.DisplaySerializerRegistry;
import me.shedaniel.rei.api.common.display.basic.BasicDisplay;
import me.shedaniel.rei.api.common.plugins.REIServerPlugin;
import rc55.mc.rfapi.compat.rei.display.*;

public class RFApiReiServerImpl implements REIServerPlugin {
    @Override
    public void registerDisplaySerializer(DisplaySerializerRegistry registry) {
        registry.register(SimpleFluidReactionDisplay.ID, BasicDisplay.Serializer.ofRecipeLess(SimpleFluidReactionDisplay::of, IFluidReactionDisplay::writeChance));
        registry.register(SimpleFlowableReactionDisplay.ID, BasicDisplay.Serializer.ofRecipeLess(SimpleFlowableReactionDisplay::of, IFluidReactionDisplay::writeChance));
        registry.register(FlowIntoReactionDisplay.ID, BasicDisplay.Serializer.ofRecipeLess(FlowIntoReactionDisplay::of, IFluidReactionDisplay::writeChance));
        registry.register(SourceConversionReactionDisplay.ID, BasicDisplay.Serializer.ofRecipeLess(SourceConversionReactionDisplay::of, IFluidReactionDisplay::writeChance));
        registry.register(InfectionReactionDisplay.ID, BasicDisplay.Serializer.ofRecipeLess(InfectionReactionDisplay::of, IFluidReactionDisplay::writeChance));
    }
}
