package net.mobilelize.revert_toggle_sneak.client.mixin;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.ToggleKeyMapping;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;
import java.util.function.BooleanSupplier;

@Mixin(KeyMapping.class)
public class KeyBindingMixin {

    @Shadow @Final
    private static Map<String, KeyMapping> ALL;

    @Inject(method = "releaseAll", at = @At("HEAD"), cancellable = true)
    private static void unpressAll(CallbackInfo ci) {

        for (KeyMapping keyBinding : ALL.values()) {
            if (keyBinding.getName().equals("key.sneak")) {
                if (keyBinding instanceof ToggleKeyMapping stickyKeyBinding) {
                    BooleanSupplier needsToggle = ((StickyKeyBindingAccessor) stickyKeyBinding).getNeedsToggle();
                    if (needsToggle.getAsBoolean()) continue;
                }
            }
            keyBinding.release();
        }
        ci.cancel();
    }
}
