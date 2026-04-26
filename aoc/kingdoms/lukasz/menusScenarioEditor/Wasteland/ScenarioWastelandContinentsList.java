/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenarioWastelandContinentsList
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioWastelandContinentsList() {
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
/*  39 */     for (int i = 1, iSize = Game.continents.lContinents.size(); i < iSize; i++) {
/*  40 */       menuElements.add(new ButtonMain("" + ((Continents.Continent)Game.continents.lContinents.get(i)).sName, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*     */           {
/*     */             public void actionElement() {
/*  43 */               int numOfWastelandProvinces = 0;
/*  44 */               int numOfNormalProvinces = 0;
/*     */               
/*  46 */               int chosenContinent = getCurrent();
/*     */               int i;
/*  48 */               for (i = 0; i < Game.getProvincesSize(); i++) {
/*  49 */                 if (Game.getProvince(i).getContinent() == chosenContinent) {
/*  50 */                   if (Game.getProvince(i).getWasteland() >= 0) {
/*  51 */                     numOfWastelandProvinces++;
/*     */                   } else {
/*  53 */                     numOfNormalProvinces++;
/*     */                   } 
/*     */                 }
/*     */               } 
/*     */               
/*  58 */               setCheckboxState((numOfWastelandProvinces > numOfNormalProvinces));
/*     */               
/*  60 */               for (i = 0; i < Game.getProvincesSize(); i++) {
/*  61 */                 if (Game.getProvince(i).getContinent() == chosenContinent) {
/*  62 */                   Game.getProvince(i).setWasteland((numOfWastelandProvinces < numOfNormalProvinces) ? 0 : -1);
/*     */                 }
/*     */               } 
/*     */               
/*  66 */               Game.buildWastelandLevels();
/*     */               
/*  68 */               Game.updateProvincesInView = true;
/*     */               
/*  70 */               Game.menuManager.addToast(getText() + ": " + ((numOfWastelandProvinces < numOfNormalProvinces) ? Game.lang.get("Disabled") : Game.lang.get("Enabled")));
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  75 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  76 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  78 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(((Continents.Continent)Game.continents.lContinents.get(getCurrent())).sName, Colors.HOVER_GOLD));
/*  79 */               nElements.add(new MenuElement_HoverElement(nData));
/*  80 */               nData.clear();
/*     */               
/*  82 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  83 */               nElements.add(new MenuElement_HoverElement(nData));
/*  84 */               nData.clear();
/*     */               
/*  86 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NumberOfProvinces") + ": ", CFG.FONT_REGULAR_SMALL));
/*  87 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.countContinentProvinces(getCurrent()), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  88 */               nElements.add(new MenuElement_HoverElement(nData));
/*  89 */               nData.clear();
/*     */               
/*  91 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*  94 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*  95 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/*  98 */     initMenu(new MenuTitle(Game.lang.get("Continents"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 103 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 104 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 105 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 110 */     super.updateLanguage();
/*     */     
/* 112 */     getTitle().setText(Game.lang.get("Continents"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Wasteland\ScenarioWastelandContinentsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */