package com.yellowy.userdata.state;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentStateManager;

import java.lang.reflect.InvocationTargetException;

public class PlayerManager {
  public static <T extends Data> T getOrCreate(ServerPlayerEntity player, Class<T> clazz, String prefix) {
    String uuid = player.getUuidAsString();
    PersistentStateManager manager = player.getServerWorld().getPersistentStateManager();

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

  public static <T extends Data> void save(ServerPlayerEntity player, Class<T> clazz, String prefix) {
    T state = getOrCreate(player, clazz, prefix);
    String uuid = player.getUuidAsString();
    player.getServerWorld().getPersistentStateManager().set(prefix + uuid, state);
  }
}
