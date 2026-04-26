/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioDeclareWarList
/*     */   extends Menu
/*     */ {
/*  26 */   public static int activeCivID = 0;
/*  27 */   public static int activeCivID2 = 0;
/*     */   
/*     */   public ScenarioDeclareWarList() {
/*  30 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  32 */     int paddingLeft = CFG.PADDING * 2;
/*  33 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  35 */     int menuX = CFG.PADDING * 4;
/*  36 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  38 */     int buttonYPadding = CFG.PADDING * 2;
/*  39 */     int buttonY = 0;
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  44 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("DeclareWar"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  45 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  48 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((activeCivID == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(activeCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID)
/*     */         {
/*     */           public void actionElement() {
/*  51 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  52 */               ScenarioDeclareWarList.activeCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  54 */               Game.menuManager.rebuildInGame_ScenarioEditorDeclareWar();
/*     */             } 
/*     */           }
/*     */         });
/*  58 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  60 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((activeCivID2 == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(activeCivID2).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID2)
/*     */         {
/*     */           public void actionElement() {
/*  63 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  64 */               ScenarioDeclareWarList.activeCivID2 = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  66 */               Game.menuManager.rebuildInGame_ScenarioEditorDeclareWar();
/*     */             } 
/*     */           }
/*     */         });
/*  70 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  73 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/*  76 */             if (ScenarioDeclareWarList.activeCivID > 0 && ScenarioDeclareWarList.activeCivID2 > 0 && ScenarioDeclareWarList.activeCivID != ScenarioDeclareWarList.activeCivID2) {
/*  77 */               DiplomacyManager.declareWar(ScenarioDeclareWarList.activeCivID, ScenarioDeclareWarList.activeCivID2, true, new ArrayList());
/*     */               
/*  79 */               ScenarioDeclareWarList.activeCivID2 = 0;
/*  80 */               Game.menuManager.addToastGold(Game.lang.get("War"), Images.war);
/*     */               
/*  82 */               Game.menuManager.setViewID(ScenarioDiplomacy.goBackTo);
/*     */             } else {
/*     */               
/*  85 */               Game.menuManager.addToast_Error(Game.lang.get("SelectCivilization"));
/*     */             } 
/*     */           }
/*     */         });
/*  89 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 120 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 126 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 127 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 132 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 133 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 134 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 135 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 142 */     super.updateLanguage();
/* 143 */     getTitle().setText(Game.lang.get("War"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Diplomacy\ScenarioDeclareWarList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */