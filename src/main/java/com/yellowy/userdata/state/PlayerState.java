package com.yellowy.userdata.state;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.PersistentState;

public class PlayerState extends PersistentState {
  public static PlayerState fromNbt(NbtCompound nbt) {
    return null;
  }

  @Override
  public NbtCompound writeNbt(NbtCompound nbt) {
    return null;
  }

  @Override
  public boolean isDirty() { return true; }
}
