/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivHasResource
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_CivHasResource(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 19 */       return (Game.getCiv(iCivID).getGoodsProduced(this.value) > 0.25F);
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 24 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getText() {
/* 29 */     return Game.lang.get("HasTheResource") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     if (this.value >= 0 && this.value < ResourcesManager.iResourcesSize) {
/* 35 */       return ResourcesManager.getResourceName(this.value);
/*    */     }
/*    */     
/* 38 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 43 */     float tCurrent = 0.0F;
/* 44 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 45 */       if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getResourceID() == this.value) {
/* 46 */         tCurrent += ResourcesManager.getProducedGoods(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*    */       }
/*    */     } 
/*    */     
/* 50 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(tCurrent, 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 55 */     return Images.goods;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivHasResource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */