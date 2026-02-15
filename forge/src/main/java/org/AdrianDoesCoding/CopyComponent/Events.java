package org.AdrianDoesCoding.CopyComponent;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber(
    modid = Constants.MOD_ID,
    bus = EventBusSubscriber.Bus.FORGE,
    value = Dist.CLIENT
)
public class Events {
  @SubscribeEvent
  public static void registerKeys(RegisterKeyMappingsEvent event) {
    event.register(Constants.COPY_KEYMAPPING);
    Commons.setKeybind(Constants.COPY_KEYMAPPING);
  }
}