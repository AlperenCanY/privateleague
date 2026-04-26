/*    */ package aoc.kingdoms.lukasz.map.battles;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BattleRegiment
/*    */ {
/*    */   public ArmyRegiment aR;
/*    */   public int c;
/*    */   public String aK;
/*    */   public int rn;
/*    */   public int ca;
/*    */   public int re;
/* 26 */   public int cL = 0;
/*    */ 
/*    */   
/* 29 */   public int rL = 0;
/*    */ 
/*    */   
/* 32 */   public int d = 0;
/*    */ 
/*    */   
/* 35 */   public byte f = 0;
/*    */ 
/*    */   
/* 38 */   public byte l = 0;
/*    */   
/*    */   public BattleRegiment() {}
/*    */   
/*    */   public BattleRegiment(int iCivID, ArmyRegiment armyRegiment, String sArmyDivisionKey) {
/* 43 */     this.c = iCivID;
/* 44 */     this.aR = armyRegiment;
/* 45 */     this.aK = sArmyDivisionKey;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\battles\BattleRegiment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */