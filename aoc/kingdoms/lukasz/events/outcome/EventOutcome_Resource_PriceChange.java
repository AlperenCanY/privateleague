/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventOutcome_Resource_PriceChange
/*    */   extends EventOutcome
/*    */ {
/*    */   public int iResourceID;
/*    */   public int changePrice;
/*    */   public int timeInMonths;
/*    */   public int changePrice_Min;
/*    */   public int changePrice_Random;
/*    */   public int timeInMonths_Min;
/*    */   public int timeInMonths_Random;
/*    */   
/*    */   public EventOutcome_Resource_PriceChange(int iResourceID, int changePrice_Min, int changePrice_Random, int timeInMonths_Min, int timeInMonths_Random) {
/* 25 */     this.iResourceID = Math.max(0, Math.min(ResourcesManager.iResourcesSize - 1, iResourceID));
/* 26 */     this.changePrice_Min = changePrice_Min;
/* 27 */     this.changePrice_Random = changePrice_Random;
/* 28 */     this.timeInMonths_Min = Math.max(1, timeInMonths_Min);
/* 29 */     this.timeInMonths_Random = Math.max(0, timeInMonths_Random);
/*    */     
/* 31 */     this.changePrice = (changePrice_Min + ((changePrice_Random > 0) ? Game.oR.nextInt(changePrice_Random + 1) : 0)) * ((Game.oR.nextInt(100) < GameValues.events.EVENT_CHANGE_PRICE_INCREASE_CHANCE) ? 1 : -1);
/* 32 */     this.timeInMonths = timeInMonths_Min + ((timeInMonths_Random > 0) ? Game.oR.nextInt(timeInMonths_Random + 1) : 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/*    */     try {
/* 38 */       this.changePrice = (this.changePrice_Min + ((this.changePrice_Random > 0) ? Game.oR.nextInt(this.changePrice_Random + 1) : 0)) * ((Game.oR.nextInt(100) < GameValues.events.EVENT_CHANGE_PRICE_INCREASE_CHANCE) ? 1 : -1);
/* 39 */       this.timeInMonths = this.timeInMonths_Min + ((this.timeInMonths_Random > 0) ? Game.oR.nextInt(this.timeInMonths_Random + 1) : 0);
/*    */       
/* 41 */       ResourcesManager.setPriceChangePerc(this.iResourceID, this.changePrice / 100.0F, Game_Calendar.TURN_ID + 31 * this.timeInMonths);
/*    */       
/* 43 */       if (((ResourcesManager.Resources)ResourcesManager.lResources.get(this.iResourceID)).RequiredTechID < 0 || Game.getCiv(Game.player.iCivID).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.iResourceID)).RequiredTechID)) {
/* 44 */         Game.player.addNotification(new Notification(Notification.Notification_Type.PRICE_CHANGE, ((ResourcesManager.Resources)ResourcesManager.lResources.get(this.iResourceID)).Name + ": " + ((this.changePrice > 0) ? "+" : "") + CFG.getPrecision2(this.changePrice, 100) + "%", this.iResourceID, Game_Calendar.TURN_ID, 
/* 45 */               (this.changePrice > 0) ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED));
/*    */       }
/* 47 */     } catch (Exception ex) {
/* 48 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 54 */     return ((ResourcesManager.Resources)ResourcesManager.lResources.get(this.iResourceID)).Name + ": " + Game.lang.get("PriceChange") + ": " + ((this.changePrice > 0) ? "+" : "") + CFG.getPrecision2(this.changePrice, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 59 */     return " " + Game.lang.get("APriceModifierIsAppliedUntilX", Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + 31 * this.timeInMonths));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 64 */     return Images.goods;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getValue1() {
/* 69 */     return this.iResourceID;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getValue2() {
/* 74 */     return this.changePrice;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_Resource_PriceChange.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */