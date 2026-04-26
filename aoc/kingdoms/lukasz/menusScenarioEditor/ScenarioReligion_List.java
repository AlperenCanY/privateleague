/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDiplomacy;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioReligion_List
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioReligion_List() {
/*  31 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  33 */     int paddingLeft = CFG.PADDING * 2;
/*  34 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  36 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/*  37 */     int menuX = CFG.PADDING * 4;
/*  38 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 5;
/*     */     
/*  40 */     int buttonYPadding = CFG.PADDING * 2;
/*  41 */     int buttonY = buttonYPadding;
/*     */     
/*  43 */     menuElements.add(new ButtonMain(Game.lang.get("Default"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true) {
/*  44 */           int id = 0;
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  48 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  49 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  51 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion") + ": " + getText(), Colors.HOVER_GOLD));
/*  52 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/*  53 */             nElements.add(new MenuElement_HoverElement(nData));
/*  54 */             nData.clear();
/*     */             
/*  56 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void setCurrent(int nCurrent) {
/*  61 */             this.id = nCurrent;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  66 */             if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/*  67 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  68 */                 Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).setReligion(this.id);
/*  69 */                 ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioReligion(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue());
/*     */                 
/*  71 */                 Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).updateProvinceIncome();
/*  72 */                 Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getCivID());
/*     */               } 
/*     */             } else {
/*     */               
/*  76 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  77 */                 Game.mapScenarios.editorProvinceReligion.set(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue(), Integer.valueOf(this.id));
/*  78 */                 ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioReligion(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue());
/*     */               } 
/*     */             } 
/*     */             
/*  82 */             Game.menuManager.addToastPositive(Game.lang.get("Done"), "", Images.v);
/*     */           }
/*     */         });
/*  85 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(-1);
/*  86 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  88 */     for (int i = 0; i < Game.religionManager.getReligionsSize(); i++) {
/*  89 */       menuElements.add(new ButtonMain((Game.religionManager.getReligion(i)).Name, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true) {
/*  90 */             int id = 0;
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  94 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  95 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  97 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion") + ": " + getText(), Colors.HOVER_GOLD));
/*  98 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/*  99 */               nElements.add(new MenuElement_HoverElement(nData));
/* 100 */               nData.clear();
/*     */               
/* 102 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 107 */               this.id = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 112 */               if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/* 113 */                 for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/* 114 */                   Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).setReligion(this.id);
/* 115 */                   ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioReligion(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue());
/*     */                   
/* 117 */                   Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).updateProvinceIncome();
/* 118 */                   Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getCivID());
/*     */                 } 
/*     */               } else {
/*     */                 
/* 122 */                 for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/* 123 */                   Game.mapScenarios.editorProvinceReligion.set(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue(), Integer.valueOf(this.id));
/* 124 */                   ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioReligion(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue());
/*     */                 } 
/*     */               } 
/*     */               
/* 128 */               Game.menuManager.addToastPositive(Game.lang.get("Done"), "", Images.v);
/*     */             }
/*     */           });
/* 131 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 132 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 135 */     initMenu(new MenuTitle(Game.lang.get("Religion"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, (menuElements.size() > 0), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 140 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 141 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 142 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioReligion_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */