/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Devastation_ID
/*    */   extends EventOutcome {
/*    */   public int provID;
/*    */   public float value;
/*    */   
/*    */   public EventOutcome_Province_Devastation_ID(int provID, float value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 21 */       Game.getProvince(this.provID).setDevastation(Game.getProvince(this.provID).getDevastation() + this.value / 100.0F);
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 29 */     return Game.lang.get("Devastation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 34 */     return ((this.value > 0.0F) ? "+" : "") + CFG.getPrecision2(this.value, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 40 */       return Game.getProvince(this.provID).getProvinceName();
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 45 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 50 */     return Images.devastation;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Devastation_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */