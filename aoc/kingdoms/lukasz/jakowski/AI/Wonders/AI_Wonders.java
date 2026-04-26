/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Wonders;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import aoc.kingdoms.lukasz.map.WondersManager;
/*    */ 
/*    */ public class AI_Wonders
/*    */ {
/*    */   public static void buildWonders() {
/*    */     try {
/* 14 */       buildWonder(Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_WONDERS);
/* 15 */     } catch (Exception ex) {
/* 16 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void buildWonder(int id) {
/* 21 */     if (id < WondersManager.wondersSize && 
/* 22 */       !Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(id)).ProvinceID).getWonderBuilt() && 
/* 23 */       Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(id)).ProvinceID).getCivID() > 0 && !M_Players.isPlayer(Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(id)).ProvinceID).getCivID()) && 
/* 24 */       (Game.getCiv(Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(id)).ProvinceID).getCivID())).fGold > ((WondersManager.Wonders)WondersManager.wonders.get(id)).CostGold && Game.oR.nextInt(100) < Game.aiValuesBuild.BUILD_WONDER_CHANCE)
/* 25 */       Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(id)).ProvinceID).buildWonder(); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Wonders\AI_Wonders.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */