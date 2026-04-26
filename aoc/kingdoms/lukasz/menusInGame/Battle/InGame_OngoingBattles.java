/*    */ package aoc.kingdoms.lukasz.menusInGame.Battle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class InGame_OngoingBattles
/*    */ {
/*    */   public static void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 17 */     if (GameValues.battle.DRAW_BATTLE_NOT_IN_VIEW)
/* 18 */       for (int i = 0, iSize = (Game.getCiv(Game.player.iCivID)).inBattles.size(); i < iSize; i++) {
/* 19 */         Battle battle = Game.battleManager.getBattle((Game.getCiv(Game.player.iCivID)).inBattles.get(i));
/*    */         
/* 21 */         if (battle != null && 
/* 22 */           !Game.getProvince(battle.provinceID).getDrawProvince()) {
/* 23 */           int posX = Math.max(0, Math.min(CFG.GAME_WIDTH - CFG.BUTTON_HEIGHT4, (Game.getProvince(battle.provinceID)).iCenterShiftX + Game.mapCoords.getPosX()));
/* 24 */           int posY = Math.max(0, Math.min(CFG.GAME_HEIGHT - CFG.PADDING * 2, (Game.getProvince(battle.provinceID)).iCenterShiftY + Game.mapCoords.getPosY()));
/*    */           
/* 26 */           oSB.setColor(DiplomacyManager.COLOR_BATTLE);
/*    */           
/* 28 */           if (posY == 0) {
/* 29 */             Images.gradientXY.draw(oSB, iTranslateX + posX, iTranslateY + posY, CFG.BUTTON_HEIGHT4, CFG.PADDING * 2, false, true);
/*    */ 
/*    */ 
/*    */           
/*    */           }
/* 34 */           else if (posY == CFG.GAME_HEIGHT - CFG.PADDING * 2) {
/* 35 */             Images.gradientXY.draw(oSB, iTranslateX + posX, iTranslateY + posY, CFG.BUTTON_HEIGHT4, CFG.PADDING * 2, false, false);
/*    */ 
/*    */ 
/*    */           
/*    */           }
/* 40 */           else if (posX == 0) {
/* 41 */             ImageManager.getImage(Images.gradientXYVertical).draw(oSB, iTranslateX + posX, iTranslateY + posY, CFG.PADDING * 2, CFG.BUTTON_HEIGHT4, false, false);
/*    */           
/*    */           }
/*    */           else {
/*    */ 
/*    */             
/* 47 */             ImageManager.getImage(Images.gradientXYVertical).draw(oSB, iTranslateX + CFG.GAME_WIDTH - CFG.PADDING * 2, iTranslateY + posY, CFG.PADDING * 2, CFG.BUTTON_HEIGHT4, true, false);
/*    */           } 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 53 */           oSB.setColor(Color.WHITE);
/*    */         } 
/*    */       }  
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_OngoingBattles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */