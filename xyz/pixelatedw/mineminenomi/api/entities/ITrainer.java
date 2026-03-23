package xyz.pixelatedw.mineminenomi.api.entities;

import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import xyz.pixelatedw.mineminenomi.api.quests.QuestId;

public interface ITrainer {
  List<QuestId> getAvailableQuests(PlayerEntity paramPlayerEntity);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */