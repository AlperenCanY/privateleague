/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceCivHasCore
/*    */   extends EventTrigger_Value {
/*    */   public int provID;
/*    */   public String civA;
/*    */   
/*    */   public EventTrigger_ProvinceCivHasCore(int provID, String civA) {
/* 12 */     this.provID = provID;
/* 13 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 18 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 20 */     if (idA > 0) {
/* 21 */       return Game.getProvince(this.provID).haveACore(idA);
/*    */     }
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 31 */     if (idA > 0) {
/* 32 */       return Game.getCiv(idA).getCivName() + ", " + Game.lang.get("HaveACore") + ": ";
/*    */     }
/*    */     
/* 35 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 40 */     return Game.getProvince(this.provID).getProvinceName();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 45 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 47 */     if (idA > 0) {
/* 48 */       return " [" + Game.lang.get("Currently") + ": " + Game.getProvince(this.provID).haveACore(idA) + "]";
/*    */     }
/*    */     
/* 51 */     return " --";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 56 */     return Images.core;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceCivHasCore.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */