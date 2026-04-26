/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGeneralsPool;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventOutcome_AddGeneral
/*    */   extends EventOutcome
/*    */ {
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 17 */       Game.getCiv(iCivID).addGeneral(CivilizationGeneralsPool.getGeneral_Random(iCivID));
/* 18 */     } catch (Exception ex) {
/* 19 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 25 */     return Game.lang.get("RecruitGeneral");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 30 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 35 */     return Images.general;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddGeneral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */