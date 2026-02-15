package org.AdrianDoesCoding.CopyComponent;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {

  public static final String MOD_ID = "copy_component";
  public static final String MOD_NAME = "CopyComponent";
  public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);
  public static final KeyMapping COPY_KEYMAPPING = new KeyMapping(
      "copy_component.key.name",
      InputConstants.Type.KEYSYM,
      GLFW.GLFW_KEY_K,
      Category.DEBUG
  );
}