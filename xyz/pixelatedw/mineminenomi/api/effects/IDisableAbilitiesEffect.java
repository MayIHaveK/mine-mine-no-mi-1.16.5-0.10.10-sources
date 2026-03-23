package xyz.pixelatedw.mineminenomi.api.effects;

import java.util.function.Predicate;
import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;

public interface IDisableAbilitiesEffect {
  Predicate<IAbility> getDisabledAbilities();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */