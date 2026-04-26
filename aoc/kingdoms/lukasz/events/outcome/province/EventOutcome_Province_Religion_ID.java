/*    */ package aoc.kingdoms.lukasz.events.outcome.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Province_Religion_ID
/*    */   extends EventOutcome {
/*    */   public int provID;
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_Province_Religion_ID(int provID, int value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateProvince(int iProvinceID) {
/*    */     try {
/* 21 */       Game.getProvince(this.provID).setReligion(this.value);
/* 22 */       Game.getProvince(this.provID).updateAfterReligionConversion();
/* 23 */     } catch (Exception ex) {
/* 24 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 30 */     return Game.lang.get("Religion") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/*    */     try {
/* 36 */       return (Game.religionManager.getReligion(this.value)).Name;
/* 37 */     } catch (Exception ex) {
/* 38 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 41 */       return "";
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/*    */     try {
/* 47 */       return Game.getProvince(this.provID).getProvinceName();
/* 48 */     } catch (Exception ex) {
/* 49 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 52 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getImage() {
/* 57 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\province\EventOutcome_Province_Religion_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */