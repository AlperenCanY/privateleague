/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventOutcome_Resource_PriceChangeRandom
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
/*    */   public EventOutcome_Resource_PriceChangeRandom(int changePrice_Min, int changePrice_Random, int timeInMonths_Min, int timeInMonths_Random) {
/* 28 */     this.changePrice_Min = changePrice_Min;
/* 29 */     this.changePrice_Random = changePrice_Random;
/* 30 */     this.timeInMonths_Min = Math.max(1, timeInMonths_Min);
/* 31 */     this.timeInMonths_Random = Math.max(0, timeInMonths_Random);
/*    */     
/* 33 */     this.changePrice = (changePrice_Min + ((changePrice_Random > 0) ? Game.oR.nextInt(changePrice_Random + 1) : 0)) * ((Game.oR.nextInt(100) < GameValues.events.EVENT_CHANGE_PRICE_INCREASE_CHANCE) ? 1 : -1);
/* 34 */     this.timeInMonths = timeInMonths_Min + ((timeInMonths_Random > 0) ? Game.oR.nextInt(timeInMonths_Random + 1) : 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/*    */     try {
/* 40 */       List<Integer> possibleResources = new ArrayList<>();
/*    */       
/* 42 */       for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 43 */         if (((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).RequiredTechID < 0 || Game.getCiv(Game.player.iCivID).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).RequiredTechID)) {
/* 44 */           possibleResources.add(Integer.valueOf(i));
/*    */         }
/*    */       } 
/*    */       
/* 48 */       if (possibleResources.size() > 0) {
/* 49 */         this.iResourceID = ((Integer)possibleResources.get(Game.oR.nextInt(possibleResources.size()))).intValue();
/* 50 */         possibleResources.clear();
/*    */       } 
/*    */       
/* 53 */       this.changePrice = (this.changePrice_Min + ((this.changePrice_Random > 0) ? Game.oR.nextInt(this.changePrice_Random + 1) : 0)) * ((Game.oR.nextInt(100) < GameValues.events.EVENT_CHANGE_PRICE_INCREASE_CHANCE) ? 1 : -1);
/* 54 */       this.timeInMonths = this.timeInMonths_Min + ((this.timeInMonths_Random > 0) ? Game.oR.nextInt(this.timeInMonths_Random + 1) : 0);
/*    */       
/* 56 */       ResourcesManager.setPriceChangePerc(this.iResourceID, this.changePrice / 100.0F, Game_Calendar.TURN_ID + 31 * this.timeInMonths);
/*    */       
/* 58 */       Game.player.addNotification(new Notification(Notification.Notification_Type.PRICE_CHANGE, ((ResourcesManager.Resources)ResourcesManager.lResources.get(this.iResourceID)).Name + ": " + ((this.changePrice > 0) ? "+" : "") + CFG.getPrecision2(this.changePrice, 100) + "%", this.iResourceID, Game_Calendar.TURN_ID, 
/* 59 */             (this.changePrice > 0) ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED));
/*    */     }
/* 61 */     catch (Exception ex) {
/* 62 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 68 */     return ((ResourcesManager.Resources)ResourcesManager.lResources.get(this.iResourceID)).Name + ": " + Game.lang.get("PriceChange") + ": " + ((this.changePrice > 0) ? "+" : "") + CFG.getPrecision2(this.changePrice, 100) + "%";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 73 */     return " " + Game.lang.get("APriceModifierIsAppliedUntilX", Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + 31 * this.timeInMonths));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 78 */     return Images.goods;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getValue1() {
/* 83 */     return this.iResourceID;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getValue2() {
/* 88 */     return this.changePrice;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_Resource_PriceChangeRandom.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */