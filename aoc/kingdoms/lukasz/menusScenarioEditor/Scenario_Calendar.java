/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class Scenario_Calendar
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  28 */   public static long lTime = 0L;
/*     */   
/*  30 */   public static String sYear = "";
/*     */   
/*     */   public Scenario_Calendar(boolean visible) {
/*  33 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  35 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  36 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  38 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  40 */     int menuX = CFG.PADDING * 2;
/*  41 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  43 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  45 */     int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  46 */     int buttonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     
/*  48 */     sYear = "" + Game_Calendar.currentYear;
/*     */     
/*  50 */     menuElements.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  53 */             Game.menuManager.setVisibleScenario_Calendar(false);
/*  54 */             Game.keyboard.hideKeyboard();
/*     */           }
/*     */         });
/*  57 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/*  59 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Year") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/*  62 */             return Scenario_Calendar.sYear + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  67 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_YEAR, Scenario_Calendar.sYear);
/*     */           }
/*     */         });
/*  70 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */     
/*  74 */     menuElements.add(new Text_StaticBG("-", CFG.FONT_REGULAR, -1, buttonX, buttonY, CFG.BUTTON_HEIGHT3, CFG.BUTTON_HEIGHT3)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             Game_Calendar.currentMonth--;
/*     */             
/*  79 */             if (Game_Calendar.currentMonth < 0) {
/*  80 */               Game_Calendar.currentMonth = 11;
/*     */             }
/*     */             
/*  83 */             Game.menuManager.rebuildScenario_Calendar();
/*     */           }
/*     */         });
/*  86 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  88 */     menuElements.add(new Text_StaticBG("" + Game_Calendar.getMonthName(Game_Calendar.currentMonth), CFG.FONT_REGULAR, -1, buttonX, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT3 * 2, CFG.BUTTON_HEIGHT3));
/*  89 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  91 */     menuElements.add(new Text_StaticBG("+", CFG.FONT_REGULAR, -1, buttonX, buttonY, CFG.BUTTON_HEIGHT3, CFG.BUTTON_HEIGHT3)
/*     */         {
/*     */           public void actionElement() {
/*  94 */             Game_Calendar.currentMonth++;
/*     */             
/*  96 */             if (Game_Calendar.currentMonth > 11) {
/*  97 */               Game_Calendar.currentMonth = 0;
/*     */             }
/*     */             
/* 100 */             Game.menuManager.rebuildScenario_Calendar();
/*     */           }
/*     */         });
/* 103 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 107 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 110 */     int tDayW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 6) / 7;
/*     */     int i, tX;
/* 112 */     for (i = 0, tX = paddingLeft; i < Game_Calendar.getNumOfDaysInMonth(Game_Calendar.currentMonth); i++) {
/* 113 */       menuElements.add(new Text_StaticBG_ID("" + (i + 1), CFG.FONT_REGULAR_SMALL, -1, tX, buttonY, tDayW, CFG.BUTTON_HEIGHT3, i + 1)
/*     */           {
/*     */             public void actionElement() {
/* 116 */               Game_Calendar.currentDay = getCurrent();
/*     */             }
/*     */           });
/*     */       
/* 120 */       tX += tDayW + CFG.PADDING;
/*     */       
/* 122 */       if ((i + 1) % 7 == 0) {
/* 123 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 124 */         tX = paddingLeft;
/*     */       } 
/*     */     } 
/*     */     
/* 128 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 131 */     buttonY = 0;
/*     */     int iSize;
/* 133 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 134 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 135 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 139 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 141 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 143 */     menuElements.add(new Empty(0, 0, menuWidth, menuHeight));
/*     */ 
/*     */     
/* 146 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("DateAndAgeOfScenario"), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 149 */             return Scenario_Calendar.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH - CFG.GAME_WIDTH / 10 - menuWidth, menuY, menuWidth, menuHeight, menuElements, visible, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 156 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 157 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 160 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 161 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 162 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 164 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 169 */     super.setVisible(visible);
/* 170 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 175 */     super.actionCloseMenu();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Scenario_Calendar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */