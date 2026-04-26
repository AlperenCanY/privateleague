/*    */ package aoc.kingdoms.lukasz.map.army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArmyRecruit
/*    */ {
/*    */   public int provinceID;
/*    */   public int unitID;
/*    */   public int armyID;
/*    */   public int timeLeft;
/*    */   public int cost;
/* 17 */   public String toArmyKey = null;
/*    */   
/* 19 */   public String armyKey = "";
/*    */   
/*    */   public ArmyRecruit() {}
/*    */   
/*    */   public ArmyRecruit(int iProvinceID, int iUnitID, int iArmyID, String assignToArmyKey) {
/* 24 */     this.provinceID = iProvinceID;
/* 25 */     this.unitID = iUnitID;
/* 26 */     this.armyID = iArmyID;
/*    */     
/* 28 */     this.toArmyKey = assignToArmyKey;
/*    */     
/* 30 */     this.armyKey = CFG.extraRandomTag();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */