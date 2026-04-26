/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.LanguageManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Init_SelectLanguage
/*     */   extends Menu
/*     */ {
/*  29 */   public static List<String> languages = new ArrayList<>();
/*  30 */   public static List<String> languagesFiles = new ArrayList<>();
/*     */   
/*  32 */   public static View goBackToMenu = View.INIT_GAME_MENU;
/*     */   
/*     */   public Init_SelectLanguage() {
/*  35 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  37 */     int paddingLeft = CFG.PADDING * 2;
/*  38 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  40 */     int menuX = CFG.GAME_WIDTH / 10;
/*  41 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  43 */     int buttonYPadding = CFG.PADDING * 2;
/*  44 */     int buttonY = buttonYPadding;
/*     */     
/*  46 */     for (int i = 0; i < languages.size(); i++) {
/*  47 */       menuElements.add(new ButtonGame2(languages.get(i), 0, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true) {
/*  48 */             int id = 0;
/*     */ 
/*     */             
/*     */             public void actionElement() {
/*  52 */               Game.settingsManager.LANGUAGE_TAG = Init_SelectLanguage.languagesFiles.get(this.id);
/*     */               
/*  54 */               if (Init_SelectLanguage.goBackToMenu != View.INIT_GAME_MENU) {
/*  55 */                 Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */               } else {
/*     */                 
/*  58 */                 Game.lang = new LanguageManager(Init_SelectLanguage.languagesFiles.get(this.id));
/*     */               } 
/*     */               
/*  61 */               Game.saveSettings();
/*  62 */               Game.menuManager.setViewIDWithoutAnimation(Init_SelectLanguage.goBackToMenu);
/*     */             }
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/*  67 */               this.id = nCurrent;
/*     */             }
/*     */           });
/*  70 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*  71 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/*  74 */     initMenu(new MenuTitle(Game.lang.get("SelectLanguage"), 1.0F, titleHeight, false, false), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  79 */     oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  80 */     Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */     
/*  82 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/*  83 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/*  85 */     oSB.setColor(Color.WHITE);
/*     */     
/*  87 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  88 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  89 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  90 */     oSB.setColor(Color.WHITE);
/*     */     
/*  92 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/*  93 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/*  94 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static void loadLanguages() {
/*     */     try {
/*  99 */       FileHandle tempFileT = FileManager.loadFile("game/languages/Languages.txt");
/* 100 */       String tempT = tempFileT.readString();
/* 101 */       String[] tList = tempT.split(";");
/*     */       
/* 103 */       for (int i = 0; i < tList.length; i += 2) {
/* 104 */         languages.add(tList[i]);
/* 105 */         languagesFiles.add(tList[i + 1]);
/*     */       } 
/* 107 */     } catch (Exception ex) {
/* 108 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Init_SelectLanguage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */