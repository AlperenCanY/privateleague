/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainTitle;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Menu;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Escape
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 125;
/*  33 */   private long lTime = 0L;
/*     */   
/*     */   public InGame_Escape() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  39 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  43 */     int menuX = CFG.GAME_WIDTH / 10;
/*  44 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */ 
/*     */     
/*  47 */     int buttonYPadding = CFG.PADDING + CFG.PADDING / 2;
/*  48 */     int buttonY = CFG.PADDING;
/*     */     
/*  50 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  52 */     menuElements.add(new ButtonMainTitle("", 0, -1, 0, 0, menuWidth, true)
/*     */         {
/*     */           public void actionElement() {
/*  55 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Escape.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Escape.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/*  58 */                     return DiplomacyManager.COLOR_WAR;
/*     */                   }
/*     */                 });
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  65 */             this.menuElementHover = MainMenu.getHoverAbout_Short();
/*     */           }
/*     */         });
/*  68 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  70 */     menuElements.add(new ButtonGame2(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  73 */             setText(Game.lang.get("ReturnToGame"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  78 */             Game.menuManager.setVisibleInGame_SaveGame(false);
/*  79 */             Game.menuManager.setVisibleInGame_Escape(false);
/*  80 */             Game.mapBG.updateActiveMapBGShader();
/*     */           }
/*     */         });
/*  83 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  85 */     menuElements.add(new ButtonGame2(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  88 */             setText(Game.lang.get("SaveTheGame"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  93 */             if (Game.menuManager.getVisibleInGame_SaveGame()) {
/*  94 */               Game.menuManager.setVisibleInGame_SaveGame(false);
/*     */             } else {
/*     */               
/*  97 */               Game.menuManager.rebuildInGame_SaveGame();
/*     */             } 
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 109 */     menuElements.add(new ButtonGame2(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String CodexLoadGameEscape = "";
/*     */           public void updateLanguage() {
/* 109 */             setText(Game.lang.get("LoadGame"));
/*     */           }
/*     */           public void actionElement() {
/* 109 */             Game.menuManager.setVisibleInGame_SaveGame(false);
/* 109 */             Game.menuManager.setVisibleInGame_Escape(false);
/* 109 */             Game.menuManager.setViewID(View.LOAD_GAMES_LIST);
/*     */           }
/*     */         });
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding + buttonYPadding;
/*     */     
/* 110 */     menuElements.add(new ButtonGame2(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 113 */             setText(Game.lang.get("Audio"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 118 */             Game.menuManager.setVisibleInGame_SaveGame(false);
/* 119 */             Game.menuManager.setVisibleInGame_Escape(false);
/* 120 */             Game.mapBG.updateActiveMapBGShader();
/*     */             
/* 122 */             Game.menuManager.rebuildInGame_Audio();
/*     */           }
/*     */         });
/* 125 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 128 */     menuElements.add(new ButtonGame2(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 131 */             setText(Game.lang.get("GameOptions"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 136 */             Settings_Menu.goBackToMenu = View.IN_GAME;
/* 137 */             Game.menuManager.setViewID(View.SETTINGS);
/*     */           }
/*     */         });
/* 140 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     menuElements.add(new ButtonGame2(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 160 */             setText(Game.lang.get("ExitToMainMenu"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 165 */             Dialog.setDialogType(Dialog.DialogType.ESCAPE_TO_MAIN_MENU);
/*     */           }
/*     */         });
/* 168 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*     */     
/* 170 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2);
/*     */     
/* 172 */     initMenu(null, CFG.GAME_WIDTH / 10, CFG.GAME_HEIGHT / 2 - (titleHeight + menuHeight) / 2, menuWidth, menuHeight, menuElements, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*     */     try {
/*     */       float fAlpha;
/* 179 */       if (this.lTime + 125L >= CFG.currentTimeMillis) {
/* 180 */         fAlpha = (float)(CFG.currentTimeMillis - this.lTime) / 125.0F;
/*     */       } else {
/* 182 */         fAlpha = 1.0F;
/*     */       } 
/*     */       
/* 185 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.05F * fAlpha));
/* 186 */       Images.pix.draw2(oSB, iTranslateX, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/* 188 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F * fAlpha));
/* 189 */       ImageManager.getImage(Images.gradientHorizontal3).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/* 192 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * fAlpha));
/*     */       
/* 194 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 196 */       InitGame.background.getTexture().bind(1);
/* 197 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 199 */       Images.gradientFull.draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/* 201 */       ImageManager.getImage(Images.gradientHorizontal3).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/* 204 */       oSB.flush();
/* 205 */       oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */       
/* 208 */       if (Game.menuManager.getVisibleInGame_SaveGame()) {
/* 209 */         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F * fAlpha));
/* 210 */         Images.pix.draw2(oSB, iTranslateX, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       } 
/*     */       
/* 213 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.15F * fAlpha));
/* 214 */       ImageManager.getImage(Images.patt2).draw2(oSB, iTranslateX, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/* 216 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F * fAlpha));
/*     */       
/* 218 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, iTranslateX, 0, CFG.LEFT_MENU_WIDTH / 2, CFG.GAME_HEIGHT);
/* 219 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, CFG.GAME_WIDTH - CFG.LEFT_MENU_WIDTH / 2 + iTranslateX, 0, CFG.LEFT_MENU_WIDTH / 2, CFG.GAME_HEIGHT, true, false);
/*     */       
/* 221 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 0, CFG.GAME_WIDTH, CFG.LEFT_MENU_WIDTH / 2);
/* 222 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 0 + CFG.GAME_HEIGHT - CFG.LEFT_MENU_WIDTH / 2, CFG.GAME_WIDTH, CFG.LEFT_MENU_WIDTH / 2, false, true);
/*     */       
/* 224 */       oSB.setColor(MainMenu.sparksColors);
/* 225 */       MenuManager.sparksAnimation.draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight + iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight);
/* 226 */       oSB.setColor(Color.WHITE);
/*     */       
/* 228 */       if (this.lTime + 125L >= CFG.currentTimeMillis) {
/* 229 */         iTranslateY = iTranslateY - getHeight() * 4 / 5 + (int)((getHeight() * 4 / 5) * fAlpha);
/*     */       }
/*     */       
/* 232 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING);
/* 233 */       Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */       
/* 236 */       super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/* 237 */     } catch (Exception ex) {
/* 238 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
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
/*     */   public void updateLanguage() {
/* 266 */     super.updateLanguage();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 273 */     super.setVisible(visible);
/*     */     
/* 275 */     this.lTime = CFG.currentTimeMillis;
/*     */     
/* 277 */     if (!visible) {
/* 278 */       Game.menuManager.setVisibleInGame_SaveGame(false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 284 */     super.onHovered();
/* 285 */     Game.menuManager.setOrderOfMenu_InGameEscape();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Escape.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */