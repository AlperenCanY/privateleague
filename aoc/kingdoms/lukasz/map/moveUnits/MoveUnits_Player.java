/*    */ package aoc.kingdoms.lukasz.map.moveUnits;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class MoveUnits_Player
/*    */   extends MoveUnits {
/*    */   public MoveUnits_Player(int nCivID, int iFromProvinceID, int iToProvinceID, String key, int extraArmyY, boolean inRetreat, boolean landOnly) {
/*  8 */     super(nCivID, iFromProvinceID, iToProvinceID, key, extraArmyY, inRetreat, landOnly);
/*    */   }
/*    */   
/*    */   public MoveUnits_Player(int nCivID, int iFromProvinceID, int iToProvinceID, String key, int extraArmyY, int iFromProvinceIDExtra) {
/* 12 */     super(nCivID, iFromProvinceID, iToProvinceID, key, extraArmyY, iFromProvinceIDExtra);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean getWas(int nProvinceID) {
/* 19 */     return (Game.getProvince(nProvinceID)).wasPlayer;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setWas(int nProvinceID, boolean nWas) {
/* 24 */     (Game.getProvince(nProvinceID)).wasPlayer = nWas;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\moveUnits\MoveUnits_Player.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */