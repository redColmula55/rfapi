package rc55.mc.rfapi.mixin;

import net.fabricmc.loader.impl.FabricLoaderImpl;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import rc55.mc.rfapi.RFApiMain;
import rc55.mc.rfapi.compat.CompatUtil;
import rc55.mc.rfapi.mixin.compat.client.FluidRendererMixin;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;

public final class RFApiMixinPlugin implements IMixinConfigPlugin {
    public static final String MIXIN_PACKAGE_PREFIX = "rc55.mc.rfapi.mixin.";
    private final Properties properties = new Properties();

    @Override
    public void onLoad(String mixinPackage) {
        // Resolves path of the properties file
        Path path = FabricLoaderImpl.INSTANCE.getConfigDir().resolve("rfapi-mixins.properties");
        if (Files.notExists(path)) {
            try {
                Files.copy(Objects.requireNonNull(RFApiMain.class.getResourceAsStream("/rfapi-mixins.properties"), "Missing file in mod jar"), path);
            } catch (IOException e) {
                RFApiMain.LOGGER.error("Failed to create mixin properties file: ", e);
                RFApiMain.LOGGER.error("Custom mixin properties will not be applied due to an internal error.");
                return;
            }
        }
        // Load the mixin properties
        try (InputStream is = Files.newInputStream(path)) {
            properties.load(is);
        } catch (IOException e) {
            RFApiMain.LOGGER.error("Failed to load mixin properties: ", e);
            RFApiMain.LOGGER.error("Custom mixin properties will not be applied due to an internal error.");
        }
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.startsWith(MIXIN_PACKAGE_PREFIX) && "false".equals(properties.getProperty(mixinClassName.substring(MIXIN_PACKAGE_PREFIX.length())))) {
            return false;
        }
        if (mixinClassName.equals(FluidRendererMixin.class.getName())) {
            return CompatUtil.hasSodium();
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
