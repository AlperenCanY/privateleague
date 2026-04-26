/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_ID_CoreAdd
/*    */   extends EventOutcome
/*    */ {
/*    */   public int provID;
/*    */   public String civA;
/*    */   
/*    */   public EventOutcome_Province_ID_CoreAdd(int provID, String civA) {
/* 15 */     this.provID = provID;
/* 16 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 22 */       int idA = Game.getCivID(this.civA);
/*    */       
/* 24 */       if (idA > 0) {
/* 25 */         Game.getProvince(this.provID).addCore(idA);
/*    */       }
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 34 */     return Game.lang.get("Core") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 39 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 41 */     if (idA > 0) {
/* 42 */       return Game.getCiv(idA).getCivName();
/*    */     }
/*    */     
/* 45 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 51 */       return Game.getProvince(this.provID).getProvinceName();
/* 52 */     } catch (Exception ex) {
/* 53 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 56 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 61 */     return Images.core;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_ID_CoreAdd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */