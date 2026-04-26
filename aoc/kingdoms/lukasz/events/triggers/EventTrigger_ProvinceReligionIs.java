/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_ProvinceReligionIs
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public int provID;
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_ProvinceReligionIs(int provID, int value) {
/* 14 */     this.provID = provID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 20 */     if (this.provID >= 0) {
/* 21 */       return (Game.getProvince(this.provID).getReligion() == this.value);
/*    */     }
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     return Game.getProvince(this.provID).getProvinceName() + ", " + Game.lang.get("Religion") + " == ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 39 */     return " [" + Game.lang.get("Currently") + ": " + (Game.religionManager.getReligion(Game.getProvince(this.provID).getReligion())).Name + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_ProvinceReligionIs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */