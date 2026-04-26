/*     */ package aoc.kingdoms.lukasz.menus.Settings;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Settings_UIScale
/*     */   extends Menu
/*     */ {
/*     */   public Settings_UIScale() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  30 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  32 */     int menuWidth = ImageManager.getImage(Images.title600).getWidth();
/*     */     
/*  34 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  35 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  37 */     int buttonYPadding = CFG.PADDING;
/*     */     
/*  39 */     int buttonY = buttonYPadding * 2;
/*  40 */     int buttonX = paddingLeft;
/*     */ 
/*     */     
/*  43 */     menuElements.add(new ButtonGame2(Game.lang.get("Back"), 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void actionElement() {
/*  46 */             Renderer.drawArmyInProvince = true;
/*  47 */             Game.menuManager.setViewID(View.SETTINGS);
/*     */           }
/*     */         });
/*  50 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */     
/*  52 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("UIScale"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  53 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  55 */     menuElements.add(new ButtonGame2("0", 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, 68, (!CFG.XHDPI && !CFG.XXHDPI))
/*     */         {
/*     */           public void actionElement() {
/*  58 */             Game.settingsManager.UI_SCALE = 0;
/*  59 */             Game.saveSettings();
/*     */             
/*  61 */             Game.menuManager.setViewID(View.SETTINGS);
/*  62 */             Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */           }
/*     */         });
/*  65 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/*  68 */     menuElements.add(new ButtonGame2("1", 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, 90, (CFG.XHDPI && !CFG.XXHDPI))
/*     */         {
/*     */           public void actionElement() {
/*  71 */             Game.settingsManager.UI_SCALE = 1;
/*  72 */             Game.saveSettings();
/*     */             
/*  74 */             Game.menuManager.setViewID(View.SETTINGS);
/*  75 */             Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */           }
/*     */         });
/*  78 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/*  81 */     menuElements.add(new ButtonGame2("2", 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, 110, CFG.XXHDPI)
/*     */         {
/*     */           public void actionElement() {
/*  84 */             Game.settingsManager.UI_SCALE = 2;
/*  85 */             Game.saveSettings();
/*     */             
/*  87 */             Game.menuManager.setViewID(View.SETTINGS);
/*  88 */             Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */           }
/*     */         });
/*  91 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */     
/*  95 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2 - CFG.PADDING * 2);
/*     */     
/*  97 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/*  99 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("UIScale"), false, false, Images.title600), CFG.GAME_WIDTH / 10, CFG.GAME_HEIGHT / 8, menuWidth, tMenuHeight, menuElements, true, false);
/*     */     
/* 101 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 106 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 107 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 108 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 110 */     oSB.setColor(Color.WHITE);
/*     */     
/* 112 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Settings\Settings_UIScale.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */