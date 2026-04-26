/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ButtonStatsRectIMG_ActiveBuilding
/*    */   extends ButtonStatsRectIMG_Active
/*    */ {
/*    */   public int building;
/*    */   public int buildingID;
/*    */   
/*    */   public ButtonStatsRectIMG_ActiveBuilding(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, int id, int building, int buildingID) {
/* 22 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, id);
/*    */     
/* 24 */     this.building = building;
/* 25 */     this.buildingID = buildingID;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 30 */     float tUnderConstruction = Game.getProvince(getCurrent()).underConstruction(this.building, this.buildingID);
/*    */     
/* 32 */     if (tUnderConstruction >= 0.0F) {
/* 33 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/* 34 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */       
/* 36 */       if (tUnderConstruction < 0.99F) {
/* 37 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/* 38 */         Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - tUnderConstruction)), getHeight(), 1.0F);
/*    */       } 
/*    */       
/* 41 */       oSB.setColor(Color.WHITE);
/*    */     } else {
/*    */       
/* 44 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 45 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 46 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 49 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/* 50 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/* 51 */     oSB.setColor(Color.WHITE);
/*    */     
/* 53 */     if (Game.getProvince(getCurrent()).buildingBuilt(this.building, this.buildingID)) {
/* 54 */       Game.addSimpleTask(new Game.SimpleTask("rebuildBuilding2")
/*    */           {
/*    */             public void update() {
/* 57 */               Game.menuManager.rebuildInGame_BuildSavePos();
/* 58 */               Game.menuManager.setVisibleInGame_Court(true);
/*    */               
/* 60 */               InGame_Court.lTime = 0L;
/*    */             }
/*    */           });
/*    */     }
/*    */     
/* 65 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 66 */       if (animationState == 0) {
/* 67 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 69 */         oSB.setColor(ButtonGame.getColorLine());
/* 70 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 71 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 77 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 78 */           animationState++;
/* 79 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } else {
/*    */         
/* 83 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*    */         
/* 85 */         oSB.setColor(ButtonGame.getColorLine());
/* 86 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 87 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 92 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 93 */           animationState = 0;
/* 94 */           lTimeAnimation = CFG.currentTimeMillis;
/*    */         } 
/*    */       } 
/*    */       
/* 98 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_ActiveBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */