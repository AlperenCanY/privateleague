/*     */ package aoc.kingdoms.lukasz.menusEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc_Simple;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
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
/*     */ public class Editor
/*     */   extends Menu
/*     */ {
/*     */   public Editor() {
/*  37 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  39 */     int paddingLeft = CFG.PADDING * 2;
/*  40 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  42 */     int menuX = CFG.GAME_WIDTH / 10;
/*  43 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  45 */     int buttonYPadding = CFG.PADDING * 2;
/*  46 */     int buttonY = buttonYPadding;
/*     */     
/*  48 */     int textPosX = CFG.PADDING * 4;
/*     */ 
/*     */     
/*  51 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, CFG.PADDING, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  54 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  59 */             Renderer.drawArmyInProvince = true;
/*  60 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */         });
/*  63 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  65 */     menuElements.add(new ButtonMain(Game.lang.get("GameCivilizations"), 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  68 */             MainMenu.canContinue = false;
/*  69 */             Game.reloadScenario = true;
/*     */             
/*  71 */             Game.menuManager.setViewID(View.EDITOR_GAMECIVS);
/*     */           }
/*     */         });
/*  74 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  76 */     menuElements.add(new ButtonMain(Game.lang.get("CreateaCivilization"), 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  79 */             MainMenu.canContinue = false;
/*  80 */             Game.reloadScenario = true;
/*     */             
/*  82 */             CreateCiv.saveFlag = false;
/*  83 */             CreateCiv.goBackTo = View.EDITOR;
/*  84 */             Game.menuManager.setViewID(View.CREATE_CIV);
/*     */           }
/*     */         });
/*  87 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */     
/*  91 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  94 */             setText(Game.lang.get("CreateaScenario"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  99 */             MainMenu.canContinue = false;
/* 100 */             Game.reloadScenario = true;
/*     */             
/* 102 */             Game.menuManager.setViewID(View.EDITOR_SCENARIOS_LIST);
/*     */           }
/*     */         });
/* 105 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 107 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 110 */             setText(Game.lang.get("MapEditor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 115 */             MainMenu.canContinue = false;
/* 116 */             Game.reloadScenario = true;
/*     */             
/* 118 */             CFG.selectMode = true;
/* 119 */             MenuManager.mapEditorDrawProvinces = true;
/* 120 */             Game.menuManager.setViewID(View.EDITOR_MAPS);
/*     */           }
/*     */         });
/* 123 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 3;
/*     */     
/* 125 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 128 */             setText(Game.lang.get("ManageMods"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 133 */             Game.menuManager.setViewID(View.MANAGE_MODS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 138 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 139 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 141 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ManageMods"), "", Images.technology2, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 142 */             nElements.add(new MenuElement_HoverElement(nData));
/* 143 */             nData.clear();
/*     */             
/* 145 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 148 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 150 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 153 */             setText(Game.lang.get("SteamWorkshop"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 158 */             Game.menuManager.setViewID(View.WORKSHOP);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 163 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 164 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 166 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SubmitYourModsToTheSteamWorkshop"), "", Images.technology2, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 167 */             nElements.add(new MenuElement_HoverElement(nData));
/* 168 */             nData.clear();
/*     */             
/* 170 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 173 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 175 */     menuElements.add(new Text_Desc_Simple("All modifications, custom content, and user-generated assets created within or for the game are the sole property of Łukasz Jakowski Games. By creating or uploading any mods, you agree that Łukasz Jakowski Games retains full ownership and rights to use, modify, distribute, or remove the content at its discretion. Mod creators waive any claim to ownership or compensation for their creations.", paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2)
/*     */         {
/*     */           public void actionElement() {
/* 178 */             Game.menuManager.addToastGold("Terms of Use", Images.technology2);
/*     */           }
/*     */         });
/* 181 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 183 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 186 */             setText(Game.lang.get("SelectProvinces"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 191 */             CFG.selectMode = true;
/* 192 */             MenuManager.mapEditorDrawProvinces = true;
/* 193 */             EditorSelectProvinces.selectedProvinces.clear();
/* 194 */             Game.menuManager.setViewID(View.EDITOR_SELECT_PROVINCES);
/*     */           }
/*     */         });
/* 197 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 199 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 202 */             setText("www.LukaszJakowski.pl");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 207 */             Dialog.GO_TO_LINK = "https://lukaszjakowski.pl/";
/* 208 */             Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/*     */           }
/*     */         });
/* 211 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 214 */     buttonY += ((MenuElement)menuElements.get(0)).getHeight() + buttonYPadding * 2;
/*     */     
/* 216 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2), menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 221 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 222 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 223 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 228 */     super.updateLanguage();
/*     */     
/* 230 */     getTitle().setText(Game.lang.get("GameEditor"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\Editor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */