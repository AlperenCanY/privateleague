/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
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
/*     */ 
/*     */ public class ScenarioTrucesList
/*     */   extends Menu
/*     */ {
/*  28 */   public static int activeCivID = 0;
/*  29 */   public static int activeCivID2 = 0;
/*     */   
/*     */   public ScenarioTrucesList() {
/*  32 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  34 */     int paddingLeft = CFG.PADDING * 2;
/*  35 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  37 */     int menuX = CFG.PADDING * 4;
/*  38 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  40 */     int buttonYPadding = CFG.PADDING * 2;
/*  41 */     int buttonY = 0;
/*     */     
/*  43 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  46 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("TruceWith"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  47 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  50 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((activeCivID == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(activeCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID)
/*     */         {
/*     */           public void actionElement() {
/*  53 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  54 */               ScenarioTrucesList.activeCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  56 */               Game.menuManager.rebuildInGame_ScenarioEditorTruces();
/*     */             } 
/*     */           }
/*     */         });
/*  60 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  62 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((activeCivID2 == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(activeCivID2).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, activeCivID2)
/*     */         {
/*     */           public void actionElement() {
/*  65 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  66 */               ScenarioTrucesList.activeCivID2 = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */               
/*  68 */               Game.menuManager.rebuildInGame_ScenarioEditorTruces();
/*     */             } 
/*     */           }
/*     */         });
/*  72 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  75 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/*  78 */             if (ScenarioTrucesList.activeCivID > 0 && ScenarioTrucesList.activeCivID2 > 0 && ScenarioTrucesList.activeCivID != ScenarioTrucesList.activeCivID2) {
/*  79 */               if (ScenarioDiplomacy.goBackTo == View.IN_GAME && 
/*  80 */                 DiplomacyManager.isAtWar(ScenarioTrucesList.activeCivID, ScenarioTrucesList.activeCivID2)) {
/*  81 */                 String warKey = WarManager.getWarKey(ScenarioTrucesList.activeCivID, ScenarioTrucesList.activeCivID2);
/*     */                 
/*  83 */                 if (warKey != null && 
/*  84 */                   DiplomacyManager.whitePeace(warKey)) {
/*  85 */                   Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*     */                       {
/*     */                         public void update() {
/*  88 */                           Game.menuManager.rebuildInGame_Wars();
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/*  96 */               DiplomacyManager.addTruce(ScenarioTrucesList.activeCivID, ScenarioTrucesList.activeCivID2);
/*     */               
/*  98 */               ScenarioTrucesList.activeCivID2 = 0;
/*     */               
/* 100 */               Game.menuManager.rebuildInGame_ScenarioEditorTruces();
/*     */               
/* 102 */               Game.menuManager.addToastGold(Game.lang.get("Added"), Images.v);
/*     */             } else {
/*     */               
/* 105 */               Game.menuManager.addToast_Error(Game.lang.get("SelectCivilization"));
/*     */             } 
/*     */           }
/*     */         });
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 113 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Truces") + ": " + Game.getCiv(activeCivID).getCivName(), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 114 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 117 */     if ((Game.getCiv(activeCivID)).diplomacy.truce.size() == 0) {
/* 118 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 119 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 122 */       menuElements.add(new Text_StaticBG(Game.lang.get("Remove"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3));
/* 123 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 125 */       for (Diplomacy.DiplomacyData nData : (Game.getCiv(activeCivID)).diplomacy.truce.values()) {
/* 126 */         menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(nData.iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, nData.iCivID)
/*     */             {
/*     */               public void actionElement() {
/* 129 */                 DiplomacyManager.removeTruce(ScenarioTrucesList.activeCivID, getCurrent());
/*     */                 
/* 131 */                 Game.menuManager.rebuildInGame_ScenarioEditorTruces();
/*     */                 
/* 133 */                 Game.menuManager.addToastGold(Game.lang.get("Removed"), Images.v);
/*     */               }
/*     */             });
/* 136 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 140 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 146 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 147 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 152 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 153 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 154 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 155 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 162 */     super.updateLanguage();
/* 163 */     getTitle().setText(Game.lang.get("Truces"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Diplomacy\ScenarioTrucesList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */