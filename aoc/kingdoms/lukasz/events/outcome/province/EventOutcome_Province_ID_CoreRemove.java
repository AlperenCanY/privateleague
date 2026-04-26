/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_ID_CoreRemove
/*    */   extends EventOutcome {
/*    */   public int provID;
/*    */   public String civA;
/*    */   
/*    */   public EventOutcome_Province_ID_CoreRemove(int provID, String civA) {
/* 14 */     this.provID = provID;
/* 15 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 21 */       int idA = Game.getCivID(this.civA);
/*    */       
/* 23 */       if (idA > 0) {
/* 24 */         Game.getProvince(this.provID).removeCore(idA);
/*    */       }
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 33 */     return Game.lang.get("Remove") + ", " + Game.lang.get("Core") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 38 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 40 */     if (idA > 0) {
/* 41 */       return Game.getCiv(idA).getCivName();
/*    */     }
/*    */     
/* 44 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 50 */       return Game.getProvince(this.provID).getProvinceName();
/* 51 */     } catch (Exception ex) {
/* 52 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 55 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 60 */     return Images.core;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_ID_CoreRemove.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */