/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MessageWar;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonFlag_DiplomacyWar
/*    */   extends ButtonFlag_Diplomacy
/*    */ {
/*    */   public String warKey;
/*    */   public Color textColor;
/*    */   
/*    */   public ButtonFlag_DiplomacyWar(int iCivID, int iPosX, int iPosY, boolean isClickable, String warScore, Color textColor, String warKey) {
/* 22 */     super(iCivID, iPosX, iPosY, isClickable);
/*    */     
/* 24 */     this.textColor = textColor;
/* 25 */     this.warKey = warKey;
/*    */     
/* 27 */     setHeight(getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2);
/*    */     
/* 29 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*    */     
/* 31 */     setText(warScore);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 37 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 38 */     Images.gradientFull.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + CFG.PADDING / 2 + iTranslateY, getWidth() - CFG.PADDING * 2, this.iTextHeight + CFG.PADDING);
/* 39 */     oSB.setColor(Color.WHITE);
/*    */     
/* 41 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + CFG.PADDING + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 46 */     if (getIsHovered()) {
/* 47 */       return Colors.getColorTopStats3(isActive, getIsHovered());
/*    */     }
/*    */     
/* 50 */     return this.textColor;
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionElement() {
/* 55 */     if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(this.warKey)) {
/* 56 */       Game.menuManager.setVisibleInGame_War(false);
/*    */     } else {
/*    */       
/* 59 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 60 */       Game.setActiveProvinceID(-1);
/*    */       
/* 62 */       Game.clearActiveArmy();
/*    */       
/* 64 */       Game.menuManager.showInGame_Battle_HideMenus();
/*    */       
/* 66 */       InGame_War.key = this.warKey;
/* 67 */       Game.menuManager.rebuildInGame_War();
/*    */       
/* 69 */       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_WAR_VIEW) {
/* 70 */         Game.mapModes.setActiveViewID(Game.mapModes.MODE_WAR_VIEW);
/*    */       } else {
/* 72 */         Game.mapModes.updateWarView(InGame_War.key);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 79 */     this.menuElementHover = MessageWar.getHoverWar(this.warKey, this.iCivID);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_DiplomacyWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */