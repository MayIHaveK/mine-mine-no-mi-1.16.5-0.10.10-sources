/*    */ package xyz.pixelatedw.mineminenomi.config;
/*    */ 
/*    */ import xyz.pixelatedw.mineminenomi.config.options.BooleanOption;
/*    */ import xyz.pixelatedw.mineminenomi.config.options.IntegerOption;
/*    */ 
/*    */ public class FactionsConfig {
/*  9 */   public static final IntegerOption TIME_BETWEEN_PACKAGE_DROPS = new IntegerOption(15, 0, 60, "Time Between Package Drops", "Time (in minutes) it takes for another package to drop\n0 means no package will spawn\nDefault: 15 (minutes)");
/*    */   
/* 11 */   public static final IntegerOption CREW_BOUNTY_REQUIREMENT = new IntegerOption(0, 0, 100000, "Bounty Requirement", "Bounty Requirement for creating a crew; 0 means no requirement\nDefault: 0");
/*    */   
/* 12 */   public static final BooleanOption WORLD_MESSAGE_ON_CREW_CREATE = new BooleanOption(false, "World Message on Crew creations", "Sends a message to all players when a new crew gets formed\nDefault: false");
/*    */   
/* 14 */   public static final BooleanOption DISABLE_FRIENDLY_FIRE = new BooleanOption(true, "Disable Friendly Damage", "Disabled the friendly damage between crewmates\nDefault: true");
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */