package org.AdrianDoesCoding.CopyComponent;

import com.mojang.serialization.JsonOps;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.AdrianDoesCoding.CopyComponent.mixin.IMixinAbstractContainerScreen;


public class Commons {

  private static final Clipboard cp;

  static {
    System.setProperty("java.awt.headless", "false");
    cp = Toolkit.getDefaultToolkit().getSystemClipboard();
  }

  private static final Minecraft client = Minecraft.getInstance();
  private static KeyMapping keyMapping;

  public static KeyMapping getKeyMapping() {
    return keyMapping;
  }

  public static void setKeybind(KeyMapping keyMapping) {
    if (Commons.keyMapping != null) {
      throw new RuntimeException("Keybind is already set");
    }
    Commons.keyMapping = keyMapping;
  }


  public static void messageSuccess(int amount) {
    assert client.player != null;
    client.player.displayClientMessage(Component.translatable(Constants.MOD_ID + ".toast.success.message", amount), false);
  }

  public static void messageFail() {
    assert client.player != null;
    client.player.displayClientMessage(Component.translatable(Constants.MOD_ID + ".toast.fail.message"), false);
  }

  public static void copyComponents() {
    if (client.screen instanceof AbstractContainerScreen<?> screen) {
      Slot slot = ((IMixinAbstractContainerScreen) screen).getHoveredSlot();

      if (slot != null && slot.hasItem()) {
        DataComponentMap components = slot.getItem().getComponents();
        String result = DataComponentMap.CODEC.encodeStart(JsonOps.INSTANCE, components)
            .getOrThrow().toString();

        cp.setContents(new StringSelection(result), null);
        messageSuccess(components.size());
      }
    }
  }
}