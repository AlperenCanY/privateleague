/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioAssign_InGameList
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioAssign_InGameList() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     int paddingLeft = CFG.PADDING * 2;
/*  30 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  32 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/*  33 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/*  34 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 5;
/*     */     
/*  36 */     int buttonYPadding = CFG.PADDING * 2;
/*  37 */     int buttonY = buttonYPadding;
/*     */     
/*  39 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*     */         {
/*     */           public void buildElementHover() {
/*  42 */             if (CFG.isDesktop()) {
/*  43 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  44 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  46 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("SHIFT", "", Images.council, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*  47 */               nElements.add(new MenuElement_HoverElement(nData));
/*  48 */               nData.clear();
/*     */               
/*  50 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/*  53 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  59 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  64 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  69 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*  72 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  74 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void buildElementHover() {
/*  77 */             if (CFG.isDesktop()) {
/*  78 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  79 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  81 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Q", "", Images.council, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*  82 */               nElements.add(new MenuElement_HoverElement(nData));
/*  83 */               nData.clear();
/*     */               
/*  85 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/*  88 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  94 */             setText(Game.getCiv(0).getCivName());
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  99 */             CFG.iCreateScenario_AssignProvinces_Civ = 0;
/*     */           }
/*     */         });
/* 102 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 104 */     initMenu(new MenuTitle(Game.lang.get("Editor"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 109 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 110 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 111 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 116 */     super.updateLanguage();
/*     */     
/* 118 */     getTitle().setText(Game.lang.get("Editor"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioAssign_InGameList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */