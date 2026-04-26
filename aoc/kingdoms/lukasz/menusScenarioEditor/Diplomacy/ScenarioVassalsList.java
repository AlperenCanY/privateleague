/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenarioVassalsList
/*     */   extends Menu
/*     */ {
/*  27 */   public static int activeCivID = 0;
/*  28 */   public static int activeCivID2 = 0;
/*     */   
/*     */   public ScenarioVassalsList() {
/*  31 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  33 */     int paddingLeft = CFG.PADDING * 2;
/*  34 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  36 */     int menuX = CFG.PADDING * 4;
/*  37 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  39 */     int buttonYPadding = CFG.PADDING * 2;
/*  40 */     int buttonY = 0;
/*     */     
/*  42 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  45 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("CreateAVassal"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  46 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  49 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((activeCivID == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(activeCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID)
/*     */         {
/*     */           public void actionElement() {
/*  52 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  53 */               ScenarioVassalsList.activeCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  55 */               Game.menuManager.rebuildInGame_ScenarioEditorVassals();
/*     */             } 
/*     */           }
/*     */         });
/*  59 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  61 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((activeCivID2 == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(activeCivID2).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID2)
/*     */         {
/*     */           public void actionElement() {
/*  64 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  65 */               ScenarioVassalsList.activeCivID2 = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  67 */               Game.menuManager.rebuildInGame_ScenarioEditorVassals();
/*     */             } 
/*     */           }
/*     */         });
/*  71 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  74 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             if (ScenarioVassalsList.activeCivID > 0 && ScenarioVassalsList.activeCivID2 > 0 && ScenarioVassalsList.activeCivID != ScenarioVassalsList.activeCivID2) {
/*  78 */               DiplomacyManager.addVassal(ScenarioVassalsList.activeCivID, ScenarioVassalsList.activeCivID2);
/*     */               
/*  80 */               ScenarioVassalsList.activeCivID2 = 0;
/*     */               
/*  82 */               Game.menuManager.rebuildInGame_ScenarioEditorVassals();
/*     */               
/*  84 */               Game.menuManager.addToastGold(Game.lang.get("Added"), Images.v);
/*     */               
/*  86 */               if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/*  87 */                 Game.gameThread.addCivUpdateTotalIncomePerMonth(ScenarioVassalsList.activeCivID2);
/*  88 */                 Game.gameThread.addCivUpdateTotalIncomePerMonth(ScenarioVassalsList.activeCivID);
/*     */                 
/*  90 */                 Game.gameThreadTurns.addCivUpdateMaxManpower(ScenarioVassalsList.activeCivID2);
/*  91 */                 Game.gameThreadTurns.addCivUpdateMaxManpower(ScenarioVassalsList.activeCivID);
/*     */               } 
/*     */             } else {
/*     */               
/*  95 */               Game.menuManager.addToast_Error(Game.lang.get("SelectCivilization"));
/*     */             } 
/*     */           }
/*     */         });
/*  99 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 103 */     menuElements.add(new Text_Title_v2Center(Game.lang.get(Game_Ages.getVassals()) + ": " + Game.getCiv(activeCivID).getCivName(), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 104 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 107 */     if ((Game.getCiv(activeCivID)).diplomacy.lVassals.size() == 0) {
/* 108 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 109 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 112 */       menuElements.add(new Text_StaticBG(Game.lang.get("Remove"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3));
/* 113 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 115 */       for (int i = 0; i < (Game.getCiv(activeCivID)).diplomacy.lVassals.size(); i++) {
/* 116 */         menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Vassal)(Game.getCiv(activeCivID)).diplomacy.lVassals.get(i)).c).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ((Vassal)(Game.getCiv(activeCivID)).diplomacy.lVassals.get(i)).c)
/*     */             {
/*     */               public void actionElement() {
/* 119 */                 DiplomacyManager.removeVassal(getCurrent());
/*     */                 
/* 121 */                 Game.menuManager.rebuildInGame_ScenarioEditorVassals();
/*     */                 
/* 123 */                 Game.menuManager.addToastGold(Game.lang.get("Removed"), Images.v);
/*     */                 
/* 125 */                 if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/* 126 */                   Game.gameThread.addCivUpdateTotalIncomePerMonth(ScenarioVassalsList.activeCivID2);
/* 127 */                   Game.gameThread.addCivUpdateTotalIncomePerMonth(ScenarioVassalsList.activeCivID);
/*     */                   
/* 129 */                   Game.gameThreadTurns.addCivUpdateMaxManpower(ScenarioVassalsList.activeCivID2);
/* 130 */                   Game.gameThreadTurns.addCivUpdateMaxManpower(ScenarioVassalsList.activeCivID);
/*     */                 } 
/*     */               }
/*     */             });
/* 134 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 144 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 145 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 150 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 151 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 152 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 153 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 160 */     super.updateLanguage();
/* 161 */     getTitle().setText(Game.lang.get(Game_Ages.getVassals()));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Diplomacy\ScenarioVassalsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */