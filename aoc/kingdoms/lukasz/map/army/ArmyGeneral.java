/*    */ package aoc.kingdoms.lukasz.map.army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArmyGeneral
/*    */ {
/*    */   public String key;
/*    */   public int c;
/* 15 */   public String n = "";
/*    */ 
/*    */   
/* 18 */   public int y = 0;
/*    */   
/* 20 */   public int m = 0;
/*    */   
/* 22 */   public int d = 0;
/*    */ 
/*    */   
/* 25 */   public int g = 0;
/*    */ 
/*    */   
/* 28 */   public String sI = null;
/*    */ 
/*    */   
/* 31 */   public int at = 0;
/*    */ 
/*    */   
/* 34 */   public int df = 0;
/*    */   
/*    */   public int e;
/*    */ 
/*    */   
/*    */   public ArmyGeneral() {}
/*    */   
/*    */   public ArmyGeneral(String sName, int imageID, int iAttack, int iDefense, int iYearOfBirth, int iCivID, String sIMG) {
/* 42 */     this.n = sName;
/* 43 */     this.g = imageID;
/* 44 */     this.sI = sIMG;
/* 45 */     this.at = iAttack;
/* 46 */     this.df = iDefense;
/* 47 */     this.y = iYearOfBirth;
/*    */     
/* 49 */     this.c = iCivID;
/*    */     
/* 51 */     this.m = 1 + Game.oR.nextInt(12);
/* 52 */     this.d = 1 + Game.oR.nextInt(Game_Calendar.getNumOfDaysInMonth(this.m));
/*    */     
/* 54 */     this.e = GameValues.generals.COMBAT_EXPERIENCE_NEW_GENERAL_MIN + Game.oR.nextInt(GameValues.generals.COMBAT_EXPERIENCE_NEW_GENERAL_RANDOM);
/*    */     
/* 56 */     this.key = CFG.extraRandomTag();
/*    */   }
/*    */   
/*    */   public int getAttack() {
/* 60 */     return this.at + (Game.getCiv(this.c)).civBonuses.GeneralAttack;
/*    */   }
/*    */   
/*    */   public int getDefense() {
/* 64 */     return this.df + (Game.getCiv(this.c)).civBonuses.GeneralDefense;
/*    */   }
/*    */   
/*    */   public int getCombatExperience() {
/* 68 */     return this.e;
/*    */   }
/*    */   
/*    */   public void addCombatExperience(int value) {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyGeneral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */