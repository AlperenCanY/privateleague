/*     */ package aoc.kingdoms.lukasz.menus.Settings;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsDesktop;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Settings_Resolution
/*     */   extends Menu
/*     */ {
/*     */   public Settings_Resolution() {
/*  39 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  41 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  42 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  44 */     int menuWidth = ImageManager.getImage(Images.title600).getWidth();
/*     */     
/*  46 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  47 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  49 */     int buttonYPadding = CFG.PADDING;
/*     */     
/*  51 */     int buttonY = buttonYPadding * 2;
/*  52 */     int buttonX = paddingLeft;
/*     */ 
/*     */     
/*  55 */     menuElements.add(new ButtonGame2(Game.lang.get("Back"), 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void actionElement() {
/*  58 */             Renderer.drawArmyInProvince = true;
/*  59 */             Game.menuManager.setViewID(View.SETTINGS);
/*     */           }
/*     */         });
/*  62 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */     
/*  64 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Resolution"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  65 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  67 */     menuElements.add(new ButtonGame2(Game.lang.get("Max"), 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void actionElement() {
/*  70 */             SettingsDesktop.iWidth = -1;
/*  71 */             SettingsDesktop.iHeight = -1;
/*     */             
/*  73 */             SettingsDesktop.saveConfig();
/*     */             
/*  75 */             Game.menuManager.setViewID(View.SETTINGS);
/*  76 */             Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */           }
/*     */         });
/*  79 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     int i;
/*  81 */     for (i = 0; i < 26; i++) {
/*  82 */       menuElements.add(new ButtonGame2("" + getResolution(i).getPosX() + " x " + getResolution(i).getPosY(), 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2)
/*     */           {
/*     */             int id;
/*     */             
/*     */             public void actionElement() {
/*  87 */               SettingsDesktop.iWidth = Settings_Resolution.this.getResolution(this.id).getPosX();
/*  88 */               SettingsDesktop.iHeight = Settings_Resolution.this.getResolution(this.id).getPosY();
/*     */               
/*  90 */               SettingsDesktop.saveConfig();
/*     */               
/*  92 */               Game.menuManager.setViewID(View.SETTINGS);
/*  93 */               Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */             }
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/*  98 */               this.id = nCurrent;
/*     */             }
/*     */           });
/* 101 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 102 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 105 */     buttonY = 0;
/*     */     int iSize;
/* 107 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 108 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 109 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 113 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2 - CFG.PADDING * 2);
/*     */     
/* 115 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 117 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Resolution"), false, false, Images.title600), CFG.GAME_WIDTH / 10, CFG.GAME_HEIGHT / 8, menuWidth, tMenuHeight, menuElements, true, false);
/*     */     
/* 119 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 124 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 125 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 126 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 128 */     oSB.setColor(Color.WHITE);
/*     */     
/* 130 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public Point_XY getResolution(int id) {
/* 134 */     switch (id) {
/*     */       case 0:
/* 136 */         return new Point_XY(7680, 4320);
/*     */       case 1:
/* 138 */         return new Point_XY(5120, 2880);
/*     */       case 2:
/* 140 */         return new Point_XY(5120, 2160);
/*     */       case 3:
/* 142 */         return new Point_XY(4096, 2160);
/*     */       case 4:
/* 144 */         return new Point_XY(3840, 2160);
/*     */       case 5:
/* 146 */         return new Point_XY(3440, 1440);
/*     */       case 6:
/* 148 */         return new Point_XY(2560, 2048);
/*     */       case 7:
/* 150 */         return new Point_XY(2560, 1920);
/*     */       case 8:
/* 152 */         return new Point_XY(2560, 1600);
/*     */       case 9:
/* 154 */         return new Point_XY(2560, 1440);
/*     */       case 10:
/* 156 */         return new Point_XY(2560, 1080);
/*     */       case 11:
/* 158 */         return new Point_XY(2048, 1536);
/*     */       case 12:
/* 160 */         return new Point_XY(1920, 1440);
/*     */       case 13:
/* 162 */         return new Point_XY(1920, 1080);
/*     */       case 14:
/* 164 */         return new Point_XY(1856, 1392);
/*     */       case 15:
/* 166 */         return new Point_XY(1792, 1344);
/*     */       case 16:
/* 168 */         return new Point_XY(1680, 1050);
/*     */       case 17:
/* 170 */         return new Point_XY(1600, 1200);
/*     */       case 18:
/* 172 */         return new Point_XY(1600, 900);
/*     */       case 19:
/* 174 */         return new Point_XY(1440, 1050);
/*     */       case 20:
/* 176 */         return new Point_XY(1440, 900);
/*     */       case 21:
/* 178 */         return new Point_XY(1366, 768);
/*     */       case 22:
/* 180 */         return new Point_XY(1280, 1024);
/*     */       case 23:
/* 182 */         return new Point_XY(1280, 960);
/*     */       case 24:
/* 184 */         return new Point_XY(1024, 768);
/*     */       case 25:
/* 186 */         return new Point_XY(800, 600);
/*     */     } 
/*     */     
/* 189 */     return new Point_XY(1920, 1080);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Settings\Settings_Resolution.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */