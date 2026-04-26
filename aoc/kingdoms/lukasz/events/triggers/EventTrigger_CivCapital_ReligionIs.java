/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivCapital_ReligionIs
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivCapital_ReligionIs(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 19 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/* 20 */         return (Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getReligion() == this.value);
/*    */       }
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 26 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 31 */     return Game.lang.get("Capital") + ", " + Game.lang.get("Religion") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     return "" + (Game.religionManager.getReligion(this.value)).Name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 41 */     return " [" + Game.lang.get("Currently") + ": " + Game.religionManager.getReligion(Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getReligion()) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 46 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_ReligionIs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */