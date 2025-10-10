package com.yellowy.userdata.state;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.PersistentState;

public class Data extends PersistentState {
  public static Data fromNbt(NbtCompound nbt) {
    return null;
  }

  @Override
  public NbtCompound writeNbt(NbtCompound nbt) {
    return null;
  }

  @Override
  public boolean isDirty() { return true; }
}
