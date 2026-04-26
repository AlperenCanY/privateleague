/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventOutcome_Resource_PriceChangeGroupDown
/*    */   extends EventOutcome
/*    */ {
/*    */   public int iGroupID;
/*    */   public int changePrice;
/*    */   public int timeInMonths;
/*    */   public int changePrice_Min;
/*    */   public int changePrice_Random;
/*    */   public int timeInMonths_Min;
/*    */   public int timeInMonths_Random;
/*    */   
/*    */   public EventOutcome_Resource_PriceChangeGroupDown(int iGroupID, int changePrice_Min, int changePrice_Random, int timeInMonths_Min, int timeInMonths_Random) {
/* 24 */     this.iGroupID = Math.max(0, Math.min(ResourcesManager.iResourcesSize - 1, iGroupID));
/* 25 */     this.changePrice_Min = changePrice_Min;
/* 26 */     this.changePrice_Random = changePrice_Random;
/* 27 */     this.timeInMonths_Min = Math.max(1, timeInMonths_Min);
/* 28 */     this.timeInMonths_Random = Math.max(0, timeInMonths_Random);
/*    */     
/* 30 */     this.changePrice = Math.abs(changePrice_Min + ((changePrice_Random > 0) ? Game.oR.nextInt(changePrice_Random + 1) : 0)) * -1;
/* 31 */     this.timeInMonths = timeInMonths_Min + ((timeInMonths_Random > 0) ? Game.oR.nextInt(timeInMonths_Random + 1) : 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/*    */     try {
/* 37 */       this.changePrice = Math.abs(this.changePrice_Min + ((this.changePrice_Random > 0) ? Game.oR.nextInt(this.changePrice_Random + 1) : 0)) * -1;
/* 38 */       this.timeInMonths = this.timeInMonths_Min + ((this.timeInMonths_Random > 0) ? Game.oR.nextInt(this.timeInMonths_Random + 1) : 0);
/*    */       
/* 40 */       int addNotification = 0;
/*    */       
/* 42 */       for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 43 */         if (((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).GroupID == this.iGroupID && (
/* 44 */           ((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).RequiredTechID < 0 || Game.getCiv(Game.player.iCivID).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).RequiredTechID))) {
/* 45 */           ResourcesManager.setPriceChangePerc(i, this.changePrice / 100.0F, Game_Calendar.TURN_ID + 31 * this.timeInMonths);
/*    */           
/* 47 */           addNotification++;
/*    */         } 
/*    */       } 
/*    */ 
/*    */       
/* 52 */       if (addNotification > 0) {
/* 53 */         Game.player.addNotification(new Notification(Notification.Notification_Type.PRICE_CHANGE_GROUP, ResourcesManager.getResourceGroupName(this.iGroupID) + ": " + ((this.changePrice > 0) ? "+" : "") + CFG.getPrecision2(this.changePrice, 100) + "%, " + Game.lang.get("Resources") + ": " + addNotification, Images.goods, Game_Calendar.TURN_ID, 
/* 54 */               (this.changePrice > 0) ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED));
/*    */       }
/* 56 */     } catch (Exception ex) {
/* 57 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 63 */     return ResourcesManager.getResourceGroupName(this.iGroupID) + ": " + Game.lang.get("PriceChange") + ": " + ((this.changePrice > 0) ? "+" : "") + CFG.getPrecision2(this.changePrice, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 68 */     return " " + Game.lang.get("APriceModifierIsAppliedUntilX", Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + 31 * this.timeInMonths));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 73 */     return Images.goods;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getValue1() {
/* 78 */     return this.iGroupID;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getValue2() {
/* 83 */     return this.changePrice;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_Resource_PriceChangeGroupDown.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */