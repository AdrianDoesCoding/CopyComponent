package org.AdrianDoesCoding.CopyComponent.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.AdrianDoesCoding.CopyComponent.Commons;
import org.AdrianDoesCoding.CopyComponent.Constants;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(KeyboardHandler.class)
public class KeyboardHandlerAccessor {

  @Inject(method = "handleDebugKeys", at = @At("RETURN"), cancellable = true)
  private void handleDebugKeys(KeyEvent event, @NotNull CallbackInfoReturnable<Boolean> cir) {
    boolean flag = cir.getReturnValue();

    if (Commons.getKeyMapping().matches(event)) {
      try {
        Commons.copyComponents();
      } catch (Exception e) {
        Constants.LOG.error(e.toString());
        Commons.messageFail();

      }
      flag = true;
    }

    cir.setReturnValue(flag);
  }
}
