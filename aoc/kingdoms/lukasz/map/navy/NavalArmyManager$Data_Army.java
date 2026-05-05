/*    */ package aoc.kingdoms.lukasz.map.navy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Data_Army
/*    */ {
/*    */   public String Name;
/*    */   public int ImageID;
/*    */   public int UnitLevel;
/*    */   private int Attack;
/*    */   private int Defense;
/*    */   public float MovementSpeed;
/*    */   public int AttackRange;
/*    */   public float SiegeProgress;
/*    */   public int RequiredTechID;
/*    */   public int Cost;
/*    */   public float MaintenanceCost;
/*    */   public int RecruitmentTime;
/*    */   public boolean isSettler = false;
/*    */   public boolean SiegeUnit = false;
/*    */   
/*    */   public int getAttack() {
/* 83 */     return this.Attack;
/*    */   }
/*    */   
/*    */   public int getDefense() {
/* 87 */     return this.Defense;
/*    */   }
/*    */   
/*    */   public int getAttack(int paramInt) {
/* 91 */     return Math.max(1, this.Attack + (Game.getCiv(paramInt)).civBonuses.UnitsAttack + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(paramInt).getBattleTacticsID()]);
/*    */   }
/*    */   
/*    */   public int getDefense(int paramInt) {
/* 95 */     return Math.max(1, this.Defense + (Game.getCiv(paramInt)).civBonuses.UnitsDefense + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(paramInt).getBattleTacticsID()]);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\map\navy\NavalArmyManager$Data_Army.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */