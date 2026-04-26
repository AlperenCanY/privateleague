/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Infrastructure_ID
/*    */   extends EventOutcome {
/*    */   public int provID;
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Province_Infrastructure_ID(int provID, int value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 21 */       Game.getProvince(this.provID).setInfrastructure(Game.getProvince(this.provID).getInfrastructure() + this.value);
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 29 */     return Game.lang.get("Infrastructure") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 34 */     return ((this.value > 0) ? "+" : "") + CFG.getPrecision2(this.value, 100);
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
/* 50 */     return Images.infrastructure;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Infrastructure_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */