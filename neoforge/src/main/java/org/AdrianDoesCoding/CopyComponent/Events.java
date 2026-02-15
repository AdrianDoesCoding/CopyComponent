package org.AdrianDoesCoding.CopyComponent;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class Events {
  @SubscribeEvent
  public static void registerKeys(RegisterKeyMappingsEvent event) {
    event.register(Constants.COPY_KEYMAPPING);
    Commons.setKeybind(Constants.COPY_KEYMAPPING);
  }
}