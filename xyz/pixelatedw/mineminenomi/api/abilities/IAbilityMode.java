package xyz.pixelatedw.mineminenomi.api.abilities;

@Deprecated
public interface IAbilityMode {
  AbilityCore[] getParents();
  
  void enableMode(Ability paramAbility);
  
  void disableMode(Ability paramAbility);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */