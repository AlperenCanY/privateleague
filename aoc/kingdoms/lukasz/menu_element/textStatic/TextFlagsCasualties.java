/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_BattleArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TextFlagsCasualties
/*     */   extends Button
/*     */ {
/*     */   public String sLeft;
/*     */   public String sCasualties;
/*     */   public int iCasualtiesWidth;
/*     */   public int iCasualtiesHeight;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int iconWidth2;
/*     */   public int iconHeight2;
/*     */   public int iconWidth3;
/*     */   public int iconHeight3;
/*     */   public boolean defenders;
/*     */   private List<BattleStatsRegiments> tRegiments;
/*     */   
/*     */   public TextFlagsCasualties(String sText, String sLeft, String sCasualties, int nPosX, int nPosY, int nWidth, int nHeight, boolean defenders) {
/* 465 */     this.tRegiments = new ArrayList<>(); init(sText, CFG.FONT_REGULAR_SMALL, -1, nPosX, nPosY, nWidth, nHeight, true, true, false, false); this.defenders = defenders; this.sLeft = sLeft; this.sCasualties = sCasualties; Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sCasualties); this.iCasualtiesWidth = (int)Renderer.glyphLayout.width; this.iCasualtiesHeight = (int)Renderer.glyphLayout.height; float iconScale = getImageScale(Images.skull); this.iconWidth = (int)(ImageManager.getImage(Images.skull).getWidth() * iconScale); this.iconHeight = (int)(ImageManager.getImage(Images.skull).getHeight() * iconScale); iconScale = getImageScale(Images.retreat); this.iconWidth3 = (int)(ImageManager.getImage(Images.retreat).getWidth() * iconScale); this.iconHeight3 = (int)(ImageManager.getImage(Images.retreat).getHeight() * iconScale);
/*     */     iconScale = getImageScale(Game_Calendar.IMG_MANPOWER);
/*     */     this.iconWidth2 = (int)(ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() * iconScale);
/* 468 */     this.iconHeight2 = (int)(ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getHeight() * iconScale); } public void addRegiment(int unitTypeID, int armyID, int numOfUnits) { for (int i = 0, iSize = this.tRegiments.size(); i < iSize; i++) {
/* 469 */       if (((BattleStatsRegiments)this.tRegiments.get(i)).unitTypeID == unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(i)).armyID == armyID) {
/* 470 */         ((BattleStatsRegiments)this.tRegiments.get(i)).numOfUnits += numOfUnits;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 475 */     this.tRegiments.add(new BattleStatsRegiments(unitTypeID, armyID, numOfUnits)); }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*     */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     oSB.setColor(Color.WHITE);
/*     */     ImageManager.getImage(Images.skull).draw(oSB, getPosX() + getWidth() - CFG.PADDING - this.iconWidth + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     ImageManager.getImage(Images.retreat).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 - this.iconWidth - this.iconWidth3 + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     ImageManager.getImage(Game_Calendar.IMG_MANPOWER).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight2 / 2 + iTranslateY, this.iconWidth2, this.iconHeight2);
/*     */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     Renderer.drawText(oSB, this.fontID, this.sCasualties, getPosX() + getWidth() - CFG.PADDING * 3 - this.iconWidth - this.iconWidth3 - this.iCasualtiesWidth + iTranslateX, getPosY() + getHeight() / 2 - this.iCasualtiesHeight / 2 + iTranslateY, getColor(isActive));
/*     */     Renderer.drawText(oSB, this.fontID, this.sLeft, getPosX() + CFG.PADDING * 2 + this.iconWidth2 + iTranslateX, getPosY() + getHeight() / 2 - this.iCasualtiesHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*     */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   private final float getImageScale() {
/*     */     return CFG.TEXT_HEIGHT / CFG.CIV_FLAG_HEIGHT;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/*     */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   public void buildElementHover() {
/*     */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*     */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NumberOfUnitsOnTheBattlefield") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */     nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*     */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*     */     nElements.add(new MenuElement_HoverElement(nData));
/*     */     nData.clear();
/*     */     if (InGame_Battle.battleID >= 0) {
/*     */       this.tRegiments.clear();
/*     */       if (this.defenders) {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k) != null)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.num); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k) != null)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.num); 
/*     */         } 
/*     */       } else {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k) != null)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.num); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k) != null)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.num); 
/*     */         } 
/*     */       } 
/*     */       List<Integer> tSorted = new ArrayList<>();
/*     */       List<Integer> tempReg = new ArrayList<>();
/*     */       for (int i = 0, iSize = this.tRegiments.size(); i < iSize; i++)
/*     */         tempReg.add(Integer.valueOf(i)); 
/*     */       while (tempReg.size() > 0) {
/*     */         int toAdd = 0;
/*     */         for (int k = 1, m = tempReg.size(); k < m; k++) {
/*     */           if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID) {
/*     */             toAdd = k;
/*     */           } else if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID == ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).armyID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).armyID) {
/*     */             toAdd = k;
/*     */           } 
/*     */         } 
/*     */         tSorted.add(tempReg.get(toAdd));
/*     */         tempReg.remove(toAdd);
/*     */       } 
/*     */       for (int j = 0; j < 3; j++) {
/*     */         for (int k = 0, m = this.tRegiments.size(); k < m; k++) {
/*     */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID)).Line == j)
/*     */             nData.add(new MenuElement_HoverElement_Type_BattleArmy("" + ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).numOfUnits, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).armyID, (k > 0) ? CFG.PADDING : 0)); 
/*     */         } 
/*     */       } 
/*     */       if (nData.size() > 0) {
/*     */         nElements.add(new MenuElement_HoverElement(nData));
/*     */         nData.clear();
/*     */         nData.add(new MenuElement_HoverElement_Type_Line());
/*     */         nElements.add(new MenuElement_HoverElement(nData));
/*     */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     if (this.defenders) {
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Casualties") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.iCasualties), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*     */       nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/*     */       nElements.add(new MenuElement_HoverElement(nData));
/*     */       nData.clear();
/*     */     } else {
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Casualties") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.iCasualties), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*     */       nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/*     */       nElements.add(new MenuElement_HoverElement(nData));
/*     */       nData.clear();
/*     */     } 
/*     */     if (InGame_Battle.battleID >= 0) {
/*     */       this.tRegiments.clear();
/*     */       if (this.defenders) {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).ca > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).ca); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).ca > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).ca); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(k)).ca); 
/*     */       } else {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).ca > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).ca); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).ca > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).ca); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(k)).ca); 
/*     */       } 
/*     */       List<Integer> tSorted = new ArrayList<>();
/*     */       List<Integer> tempReg = new ArrayList<>();
/*     */       for (int i = 0, iSize = this.tRegiments.size(); i < iSize; i++)
/*     */         tempReg.add(Integer.valueOf(i)); 
/*     */       while (tempReg.size() > 0) {
/*     */         int toAdd = 0;
/*     */         for (int k = 1, m = tempReg.size(); k < m; k++) {
/*     */           if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID) {
/*     */             toAdd = k;
/*     */           } else if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID == ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).armyID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).armyID) {
/*     */             toAdd = k;
/*     */           } 
/*     */         } 
/*     */         tSorted.add(tempReg.get(toAdd));
/*     */         tempReg.remove(toAdd);
/*     */       } 
/*     */       for (int j = 0; j < 3; j++) {
/*     */         for (int k = 0, m = this.tRegiments.size(); k < m; k++) {
/*     */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID)).Line == j)
/*     */             nData.add(new MenuElement_HoverElement_Type_BattleArmy("" + ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).numOfUnits, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).armyID, (k > 0) ? CFG.PADDING : 0)); 
/*     */         } 
/*     */       } 
/*     */       if (nData.size() > 0) {
/*     */         nElements.add(new MenuElement_HoverElement(nData));
/*     */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     if (this.defenders) {
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Retreated") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.iRetreated), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*     */       nData.add(new MenuElement_HoverElement_Type_Image(Images.retreat, CFG.PADDING, 0));
/*     */       nElements.add(new MenuElement_HoverElement(nData));
/*     */       nData.clear();
/*     */     } else {
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Retreated") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.iRetreated), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*     */       nData.add(new MenuElement_HoverElement_Type_Image(Images.retreat, CFG.PADDING, 0));
/*     */       nElements.add(new MenuElement_HoverElement(nData));
/*     */       nData.clear();
/*     */     } 
/*     */     if (InGame_Battle.battleID >= 0) {
/*     */       this.tRegiments.clear();
/*     */       if (this.defenders) {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).re > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(k)).re); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).re > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(k)).re); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(k)).re); 
/*     */       } else {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).re > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(k)).re); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.size(); k < m; k++) {
/*     */           if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k) != null && ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).re > 0)
/*     */             addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(k)).re); 
/*     */         } 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(k)).re); 
/*     */       } 
/*     */       List<Integer> tSorted = new ArrayList<>();
/*     */       List<Integer> tempReg = new ArrayList<>();
/*     */       for (int i = 0, iSize = this.tRegiments.size(); i < iSize; i++)
/*     */         tempReg.add(Integer.valueOf(i)); 
/*     */       while (tempReg.size() > 0) {
/*     */         int toAdd = 0;
/*     */         for (int k = 1, m = tempReg.size(); k < m; k++) {
/*     */           if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID) {
/*     */             toAdd = k;
/*     */           } else if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID == ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).armyID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).armyID) {
/*     */             toAdd = k;
/*     */           } 
/*     */         } 
/*     */         tSorted.add(tempReg.get(toAdd));
/*     */         tempReg.remove(toAdd);
/*     */       } 
/*     */       for (int j = 0; j < 3; j++) {
/*     */         for (int k = 0, m = this.tRegiments.size(); k < m; k++) {
/*     */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID)).Line == j)
/*     */             nData.add(new MenuElement_HoverElement_Type_BattleArmy("" + ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).numOfUnits, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).armyID, (k > 0) ? CFG.PADDING : 0)); 
/*     */         } 
/*     */       } 
/*     */       if (nData.size() > 0) {
/*     */         nElements.add(new MenuElement_HoverElement(nData));
/*     */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     nData.add(new MenuElement_HoverElement_Type_Line());
/*     */     nElements.add(new MenuElement_HoverElement(nData));
/*     */     nData.clear();
/*     */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsInReserve") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */     nData.add(new MenuElement_HoverElement_Type_Text("" + this.sLeft, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*     */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*     */     nElements.add(new MenuElement_HoverElement(nData));
/*     */     nData.clear();
/*     */     if (InGame_Battle.battleID >= 0) {
/*     */       this.tRegiments.clear();
/*     */       if (this.defenders) {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(k)).aR.num); 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(k)).aR.num); 
/*     */       } else {
/*     */         int k;
/*     */         int m;
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(k)).aR.num); 
/*     */         for (k = 0, m = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.size(); k < m; k++)
/*     */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(k)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(k)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(k)).aR.num); 
/*     */       } 
/*     */       List<Integer> tSorted = new ArrayList<>();
/*     */       List<Integer> tempReg = new ArrayList<>();
/*     */       for (int i = 0, iSize = this.tRegiments.size(); i < iSize; i++)
/*     */         tempReg.add(Integer.valueOf(i)); 
/*     */       while (tempReg.size() > 0) {
/*     */         int toAdd = 0;
/*     */         for (int k = 1, m = tempReg.size(); k < m; k++) {
/*     */           if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID) {
/*     */             toAdd = k;
/*     */           } else if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID == ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).armyID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(k)).intValue())).armyID) {
/*     */             toAdd = k;
/*     */           } 
/*     */         } 
/*     */         tSorted.add(tempReg.get(toAdd));
/*     */         tempReg.remove(toAdd);
/*     */       } 
/*     */       for (int j = 0; j < 3; j++) {
/*     */         for (int k = 0, m = this.tRegiments.size(); k < m; k++) {
/*     */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID)).Line == j)
/*     */             nData.add(new MenuElement_HoverElement_Type_BattleArmy("" + ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).numOfUnits, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).unitTypeID, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(k)).intValue())).armyID, (k > 0) ? CFG.PADDING : 0)); 
/*     */         } 
/*     */       } 
/*     */       if (nData.size() > 0) {
/*     */         nElements.add(new MenuElement_HoverElement(nData));
/*     */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("UnitsThatHaventBeenDeployedOnTheNattlefieldDueToTheCompleteOccupationOfAvailableSpace"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */     nElements.add(new MenuElement_HoverElement(nData));
/*     */     nData.clear();
/*     */     this.menuElementHover = new MenuElement_Hover(nElements) {
/*     */         public int getMinPosX() {
/*     */           return InGame_Battle.HOVER_POSX;
/*     */         }
/*     */         
/*     */         public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/*     */           nPosY = InGame_Battle.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_Battle.HOVER_POSY) / 2 - this.iHeight / 2;
/*     */           super.draw(oSB, nPosX, nPosY);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static class BattleStatsRegiments {
/*     */     public int unitTypeID;
/*     */     public int armyID;
/*     */     public int numOfUnits;
/*     */     
/*     */     public BattleStatsRegiments(int unitTypeID, int armyID, int numOfUnits) {
/*     */       this.unitTypeID = unitTypeID;
/*     */       this.armyID = armyID;
/*     */       this.numOfUnits = numOfUnits;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextFlagsCasualties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */