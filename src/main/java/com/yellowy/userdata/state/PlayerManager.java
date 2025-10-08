package com.yellowy.userdata.state;

import com.yellowy.userdata.Userdata;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentStateManager;
import org.apache.logging.log4j.Level;

import java.lang.reflect.InvocationTargetException;

public class PlayerManager {
  public static <T extends PlayerState> T getOrCreate(ServerPlayerEntity player, Class<T> clazz, String prefix) {
    String uuid = player.getUuidAsString();
    PersistentStateManager manager = player.getServerWorld().getPersistentStateManager();

    try {
      clazz.getMethod("fromNbt");
    } catch (NoSuchMethodException e) {
      Userdata.LOGGER.log(Level.ERROR, "{} doesn't have a function called fromNbt", clazz.getSimpleName());
      return null;
    }

    return manager.getOrCreate(
      (nbt) -> {
        try {
          return (T) clazz.getMethod("fromNbt").invoke(null, nbt);
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
          throw new RuntimeException(e);
        }
      },
      () -> {
        try {
          return clazz.getDeclaredConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
          throw new RuntimeException(e);
        }
      },
      prefix + uuid
    );
  }

  public static <T extends PlayerState> void save(ServerPlayerEntity player, Class<T> clazz, String prefix) {
    T state = getOrCreate(player, clazz, prefix);
    String uuid = player.getUuidAsString();
    player.getServerWorld().getPersistentStateManager().set(prefix + uuid, state);
  }
}
