/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends Game.SimpleTask
/*    */ {
/*    */   null(String paramString) {
/* 16 */     super(paramString);
/*    */   } public void update() {
/* 18 */     Game.mapCities.updateCities();
/* 19 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 20 */       Game.mapCities.updateNameToNewTrueOwner_Civ(b, false);
/*    */     }
/* 22 */     ProvinceDraw.updateDrawProvinces();
/* 23 */     ProvinceDraw.updateDrawExtraDetails();
/* 24 */     Game.mapBG.requestToDisposeMinimap = true;
/* 25 */     Game.mapBG.updateActiveMapBGShader();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncProvincesCivs$1.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */