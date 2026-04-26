/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioWastelandOptions
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioWastelandOptions() {
/*  24 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  26 */     int paddingLeft = CFG.PADDING * 2;
/*  27 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  29 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/*  30 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/*  31 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 5;
/*     */     
/*  33 */     int buttonYPadding = CFG.PADDING * 2;
/*  34 */     int buttonY = buttonYPadding;
/*     */     
/*  36 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  39 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  44 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  49 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*  52 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  54 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  57 */             setText(Game.lang.get("Wasteland"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  62 */             ScenarioWasteland.bSetWasteland_AvailableProvinces = !ScenarioWasteland.bSetWasteland_AvailableProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  67 */             return ScenarioWasteland.bSetWasteland_AvailableProvinces;
/*     */           }
/*     */         });
/*  70 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  72 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  75 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/*  80 */             return (ScenarioWasteland.lUndo.size() > 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  85 */             ScenarioWasteland.popUndo();
/*     */           }
/*     */         });
/*  88 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  90 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  93 */             setText(Game.lang.get("ColonizationofWasteland"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  98 */             Game_Calendar.ENABLE_COLONIZATION_OF_WASTELAND = !Game_Calendar.ENABLE_COLONIZATION_OF_WASTELAND;
/*     */             
/* 100 */             if (Game_Calendar.ENABLE_COLONIZATION_OF_WASTELAND) {
/* 101 */               Game.menuManager.addToast(new Toast(Game.lang.get("Colonization") + " - " + Game.lang.get("Enabled"), Colors.HOVER_POSITIVE));
/*     */             } else {
/* 103 */               Game.menuManager.addToast(new Toast(Game.lang.get("Colonization") + " - " + Game.lang.get("Disabled"), Colors.HOVER_NEGATIVE));
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 109 */             return Game_Calendar.ENABLE_COLONIZATION_OF_WASTELAND;
/*     */           }
/*     */         });
/* 112 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 114 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 117 */             setText(Game.lang.get("Reverse"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 122 */             Dialog.setDialogType(Dialog.DialogType.REVERSE_WASTELAND);
/*     */           }
/*     */         });
/* 125 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 128 */     initMenu(new MenuTitle(Game.lang.get("Editor"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 133 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 134 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 135 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 140 */     super.updateLanguage();
/*     */     
/* 142 */     getTitle().setText(Game.lang.get("Editor"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Wasteland\ScenarioWastelandOptions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */