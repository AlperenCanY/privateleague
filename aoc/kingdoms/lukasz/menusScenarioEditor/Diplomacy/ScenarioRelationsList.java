/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Slider;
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
/*     */ public class ScenarioRelationsList
/*     */   extends Menu
/*     */ {
/*  25 */   public static int activeCivID = 0;
/*  26 */   public static int activeCivID2 = 0;
/*     */   
/*     */   public ScenarioRelationsList() {
/*  29 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  31 */     int paddingLeft = CFG.PADDING * 2;
/*  32 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  34 */     int menuX = CFG.PADDING * 4;
/*  35 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  37 */     int buttonYPadding = CFG.PADDING * 2;
/*  38 */     int buttonY = buttonYPadding;
/*     */     
/*  40 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  43 */     menuElements.add(new ButtonGame(Game.lang.get("SelectCivilization"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/*  46 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  47 */               ScenarioRelationsList.activeCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  49 */               Game.menuManager.rebuildInGame_ScenarioEditorRelations();
/*     */             } 
/*     */           }
/*     */         });
/*  53 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  56 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Civilization"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  57 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  60 */     menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.lang.get("Active") + ": " + Game.getCiv(activeCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID));
/*  61 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  64 */     menuElements.add(new Slider(Game.lang.get("Opinion") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT, (int)GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, (int)GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, (int)(Game.getCiv(activeCivID)).diplomacy.getRelation(activeCivID2))
/*     */         {
/*     */           public void actionElement() {
/*  67 */             if (ScenarioRelationsList.activeCivID > 0 && ScenarioRelationsList.activeCivID2 > 0 && 
/*  68 */               ScenarioRelationsList.activeCivID != ScenarioRelationsList.activeCivID2) {
/*  69 */               (Game.getCiv(ScenarioRelationsList.activeCivID)).diplomacy.setRelation(ScenarioRelationsList.activeCivID, ScenarioRelationsList.activeCivID2, getCurrent());
/*  70 */               (Game.getCiv(ScenarioRelationsList.activeCivID2)).diplomacy.setRelation(ScenarioRelationsList.activeCivID2, ScenarioRelationsList.activeCivID, getCurrent());
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public String getDrawText() {
/*  77 */             return super.getDrawText();
/*     */           }
/*     */         });
/*  80 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  82 */     menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(activeCivID2).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID2));
/*  83 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  86 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/*  92 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/*  93 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  98 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/*  99 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 100 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 101 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 108 */     super.updateLanguage();
/* 109 */     getTitle().setText(Game.lang.get("CustomizeRelations"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Diplomacy\ScenarioRelationsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */