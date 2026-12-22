package link.e4mc.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.io.InputStream;
import java.util.List;
import java.util.Set;

public class E4mcMixinPlugin implements IMixinConfigPlugin {
    private static final Set<String> LEGACY_LOGIN_CRYPTO_MIXINS = Set.of(
            "link.e4mc.mixin.ClientHandshakePacketListenerImplMixin",
            "link.e4mc.mixin.ServerLoginPacketListenerImplMixin",
            "link.e4mc.mixin.ServerboundKeyPacketMixin"
    );

    private boolean hasLegacyCrypt;

    @Override
    public void onLoad(String mixinPackage) {
        this.hasLegacyCrypt = classExists("net/minecraft/util/Crypt")
                || classExists("net/minecraft/class_3515");
    }

    private static boolean classExists(String internalName) {
        String path = internalName + ".class";
        try (InputStream stream = MixinService.getService().getResourceAsStream(path)) {
            if (stream != null) {
                return true;
            }
        } catch (Throwable ignored) {
        }
        return E4mcMixinPlugin.class.getClassLoader().getResource(path) != null;
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (LEGACY_LOGIN_CRYPTO_MIXINS.contains(mixinClassName)) {
            return hasLegacyCrypt;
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
