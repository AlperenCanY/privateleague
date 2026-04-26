/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.map.Continents;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivCapital_ContinentIsNot extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivCapital_ContinentIsNot(int value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 18 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/* 19 */         return (Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getContinent() != this.value);
/*    */       }
/* 21 */     } catch (Exception ex) {
/* 22 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 25 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 30 */     return Game.lang.get("Capital") + ", " + Game.lang.get("Continent") + " " + Game.lang.get("NOT") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 35 */     return "" + ((Continents.Continent)Game.continents.lContinents.get(this.value)).sName;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 40 */     return " [" + Game.lang.get("Currently") + ": " + ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getContinent())).sName + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 45 */     return Images.world;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivCapital_ContinentIsNot.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */