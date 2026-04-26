/*    */ package aoc.kingdoms.lukasz.map.army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArmyRegiment
/*    */ {
/*    */   public String key;
/* 14 */   public int uID = 0;
/*    */ 
/*    */   
/* 17 */   public int aID = 0;
/*    */ 
/*    */   
/* 20 */   public int num = 0;
/*    */ 
/*    */   
/* 23 */   public float mo = 1.0F;
/*    */ 
/*    */   
/*    */   public ArmyRegiment() {}
/*    */ 
/*    */   
/*    */   public ArmyRegiment(int nUnitTypeID, int nArmyID) {
/* 30 */     this.uID = nUnitTypeID;
/* 31 */     this.aID = nArmyID;
/*    */     
/* 33 */     this.num = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*    */     
/* 35 */     this.key = CFG.extraRandomTag_Short();
/*    */   }
/*    */   
/*    */   public ArmyRegiment(int nUnitTypeID, int nArmyID, float morale, int num) {
/* 39 */     this.uID = nUnitTypeID;
/* 40 */     this.aID = nArmyID;
/* 41 */     this.mo = morale;
/* 42 */     this.num = num;
/*    */     
/* 44 */     this.key = CFG.extraRandomTag_Short();
/*    */   }
/*    */   
/*    */   public ArmyRegiment(SaveGameManager.Save_Provinces_ArmyRegiment armyRegiment) {
/* 48 */     this.key = armyRegiment.k;
/* 49 */     this.uID = armyRegiment.u;
/* 50 */     this.aID = armyRegiment.a;
/* 51 */     this.num = armyRegiment.n;
/* 52 */     this.mo = armyRegiment.m;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyRegiment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */