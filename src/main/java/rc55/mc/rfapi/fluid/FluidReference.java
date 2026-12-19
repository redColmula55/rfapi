package rc55.mc.rfapi.fluid;

import com.google.common.collect.Interner;
import com.google.common.collect.Interners;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.fluid.*;
import net.minecraft.registry.Registries;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.text.MutableText;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rc55.mc.rfapi.data.ITranslatable;

import java.util.function.Function;

/**
 * Reference of a specific type of fluid
 * This will hold it's still, flowing, block factor
 * @param <T> Class type of the fluid
 */
public class FluidReference<T extends FlowableFluid> implements ITranslatable, IFluidConvertible {
    private static final Interner<FluidReference<?>> INTERNER = Interners.newWeakInterner();

    private final Identifier stillId, flowId, blockId;
    private T still, flowing;
    private Block block;
    private final FluidSettings settings;

    @ApiStatus.Internal
    public FluidReference(Identifier stillId, Identifier flowId, Identifier blockId, Function<FluidReference<T>, FluidSettings.Builder> settingsProvider) {
        this.stillId = stillId;
        this.flowId = flowId;
        this.blockId = blockId;
        this.settings = settingsProvider.apply(this).block(this::getBlock).build();
    }

    @ApiStatus.Internal
    @SuppressWarnings("unchecked")
    protected FluidReference(@NotNull T fluid) {
        this.still = (T) fluid.getStill();
        this.stillId = FluidRegistry.getId(this.still);
        this.flowing = (T) fluid.getFlowing();
        this.flowId = FluidRegistry.getId(this.flowing);
        this.block = fluid.getDefaultState().getBlockState().getBlock();
        this.blockId = Registries.BLOCK.getId(this.block);
        this.settings = FluidSettings.get(fluid);
    }

    /**
     * Create a reference for an existing fluid
     * @param fluid Fluid instance, can be either still or flow
     */
    @SuppressWarnings("unchecked")
    public static <T extends FlowableFluid> FluidReference<T> of(T fluid) {
        return (FluidReference<T>) INTERNER.intern(new FluidReference<>(fluid));
    }

    /**
     * Reference for {@linkplain Fluids#WATER vanilla water}
     */
    public static final FluidReference<WaterFluid> VANILLA_WATER = of((WaterFluid) Fluids.WATER);

    /**
     * Reference for {@linkplain Fluids#LAVA vanilla lava}
     */
    public static final FluidReference<LavaFluid> VANILLA_LAVA = of((LavaFluid) Fluids.LAVA);

    void onRegister(T still, T flowing, Block block) {
        this.still = still;
        this.flowing = flowing;
        this.block = block;
        INTERNER.intern(this);
    }

    @Override
    public Fluid asFluid() {
        return this.getStill();
    }

    @SuppressWarnings("unchecked")
    public T getStill() {
        return this.still == null ? (this.still = (T) FluidRegistry.get(this.stillId)) : this.still;
    }

    public Identifier getStillId() {
        return this.stillId;
    }

    @SuppressWarnings("unchecked")
    public T getFlowing() {
        return this.flowing == null ? (this.flowing = (T) FluidRegistry.get(this.flowId)) : this.flowing;
    }

    public Identifier getFlowingId() {
        return this.flowId;
    }

    public Block getBlock() {
        return this.block == null ? (this.block = Registries.BLOCK.get(this.blockId)) : this.block;
    }

    public Identifier getBlockId() {
        return blockId;
    }

    /**
     * Gets the translation key for fluid this reference held
     * @return Translation key, as block form
     * @apiNote May not be accurate for non vanilla/RFAPI fluids. Consider {@link #getName()} or {@link FluidHelper#getTranslationKey(Fluid)} for these.
     */
    @Override
    public String getTranslationKey() {
        return this.getBlock().getTranslationKey();
    }

    /**
     * Gets the localized name from Fabric API, more compatible
     */
    @Override
    public MutableText getName() {
        return this.getSettings().getName(FluidVariant.of(this.getFlowing())).copy();
    }

    public FluidSettings getSettings() {
        return settings;
    }

    @ApiStatus.Internal
    AbstractBlock.Settings createBlockSettings() {
        AbstractBlock.Settings settings = AbstractBlock.Settings.create()
                .replaceable()
                .noCollision()
                .strength(100.0F)
                .pistonBehavior(PistonBehavior.DESTROY)
                .dropsNothing()
                .liquid()
                .sounds(BlockSoundGroup.INTENTIONALLY_EMPTY)
                .luminance(this.settings::getLight)
                .mapColor(this.settings.getMapColor());
        if (this.settings.hasRandomTick()) {
            settings.ticksRandomly();
        }
        return settings;
    }

    public boolean isOf(@Nullable Fluid fluid) {
        return fluid != null && (fluid == this.getStill() || fluid == this.getFlowing());
    }

    public boolean isOf(@Nullable FluidReference<?> fluid) {
        return fluid != null && fluid.getStillId().equals(this.getStillId()) && fluid.getFlowingId().equals(this.getFlowingId());
    }

    /**
     * Checks if the given fluid is of this type and is still
     */
    public boolean matchesAndStill(@Nullable Fluid fluid) {
        return fluid != null && this.isOf(fluid) && fluid == FluidHelper.trim(fluid);
    }

    private int rawId = -1;
    @Override
    public int hashCode() {
        return rawId == -1 ? (rawId = FluidRegistry.getRawId(this.getStill())) : rawId;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        } else if (obj instanceof FluidReference<?>) {
            return this.isOf((FluidReference<?>) obj);
        } else {
            return false;
        }
    }
}
