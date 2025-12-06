package net.mobilelize.revert_toggle_sneak.client.mixin;

import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.StickyKeyBinding;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;
import java.util.function.BooleanSupplier;

@Mixin(KeyBinding.class)
public class KeyBindingMixin {

    @Shadow @Final private static Map<String, KeyBinding> KEYS_BY_ID;

    @Inject(method = "unpressAll", at = @At("HEAD"), cancellable = true)
    private static void unpressAll(CallbackInfo ci) {
        for (KeyBinding keyBinding : KEYS_BY_ID.values()) {
            if (keyBinding.getId().equals("key.sneak")) {
                if (keyBinding instanceof StickyKeyBinding stickyKeyBinding) {
                    BooleanSupplier toggleGetter = ((StickyKeyBindingAccessor) stickyKeyBinding).getToggleGetter();
                    if (toggleGetter.getAsBoolean()) continue;
                }
            }
            keyBinding.reset();
        }
        ci.cancel();
    }
}
