package org.AdrianDoesCoding.CopyComponent;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

public class Client implements ModInitializer {

  @Override
  public void onInitialize() {
    Commons.setKeybind(KeyBindingHelper.registerKeyBinding(Constants.COPY_KEYMAPPING));
  }
}
