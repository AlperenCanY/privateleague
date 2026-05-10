/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSavedGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_LoadGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_LoadGameMode;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_LoadGameX;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Menu_LoadGames_List
/*     */   extends Menu
/*     */ {
/*  37 */   public static List<Image> lFlags = new ArrayList<>();
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*     */   
/*  42 */   public static List<SaveGameManager.SaveDetails> savedGames = new ArrayList<>();
/*  43 */   public static List<String> savedGamesKey = new ArrayList<>();
/*  44 */   public static int multiplayerChoiceSaveID = -1;
/*     */   
/*     */   public Menu_LoadGames_List() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  49 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  51 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  53 */     int menuX = CFG.PADDING * 2;
/*  54 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  56 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  58 */     menuElements.add(new ButtonGame(Game.lang.get("Back"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  60 */             Menu_LoadGames_List.multiplayerChoiceSaveID = -1;
/*  61 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */         });
/*  64 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     try {
/*     */       FileHandle file;
/*  67 */       disposeData();
/*     */ 
/*     */ 
/*     */       
/*  71 */       if (FileManager.IS_MAC) {
/*  72 */         file = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*     */       }
/*  74 */       else if (CFG.readLocalFiles()) {
/*  75 */         file = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*     */       } else {
/*     */         
/*  78 */         file = Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*     */       } 
/*     */       
/*  81 */       if (file.exists()) {
/*  82 */         String[] tempTags = file.readString().split(";");
/*     */         
/*  84 */         List<SaveGameManager.SaveDetails> tempSaveDetails = new ArrayList<>();
/*  85 */         List<String> tempSaveKey = new ArrayList<>();
/*     */         
/*     */         int j;
/*  88 */         for (j = 0; j < tempTags.length; j++) {
/*  89 */           SaveGameManager.SaveDetails readSD = LoadSavedGameManager.loadSave_Details(tempTags[j]);
/*     */           
/*  91 */           if (readSD != null) {
/*  92 */             tempSaveDetails.add(readSD);
/*  93 */             tempSaveKey.add(tempTags[j]);
/*     */           } 
/*     */         } 
/*     */         
/*  97 */         while (tempSaveDetails.size() > 0) {
/*  98 */           int bestID = 0;
/*     */           
/* 100 */           for (int m = tempSaveDetails.size() - 1; m > 0; m--) {
/* 101 */             if (((SaveGameManager.SaveDetails)tempSaveDetails.get(m)).time > ((SaveGameManager.SaveDetails)tempSaveDetails.get(bestID)).time) {
/* 102 */               bestID = m;
/*     */             }
/*     */           } 
/*     */           
/* 106 */           savedGames.add(tempSaveDetails.get(bestID));
/* 107 */           savedGamesKey.add(tempSaveKey.get(bestID));
/* 108 */           tempSaveDetails.remove(bestID);
/* 109 */           tempSaveKey.remove(bestID);
/*     */         } 
/*     */         int k;
/* 112 */         for (j = 0, k = savedGames.size(); j < k; j++) {
/* 113 */           loadFlag(((SaveGameManager.SaveDetails)savedGames.get(j)).sCivTag);
/*     */         }
/*     */ 
/*     */         
/* 117 */         for (j = 0, k = savedGames.size(); j < k; j++)
/*     */         {
/* 119 */           int saveButtonWidth = menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_WIDTH;
/* 120 */           int actionButtonX = paddingLeft + saveButtonWidth + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 125 */           menuElements.add(new Button_LoadGame(Game.lang.getCiv(((SaveGameManager.SaveDetails)savedGames.get(j)).sCivTag), "" + ((SaveGameManager.SaveDetails)savedGames
/* 126 */                 .get(j)).iDay + " " + Game_Calendar.getMonthName(((SaveGameManager.SaveDetails)savedGames.get(j)).iMonth) + " " + Game.gameAges.getYear(((SaveGameManager.SaveDetails)savedGames.get(j)).iYear), paddingLeft, buttonY, saveButtonWidth, j)
/*     */               {
/*     */                 public void actionElement()
/*     */                 {
/* 130 */                   Menu_LoadGames_List.multiplayerChoiceSaveID = (Menu_LoadGames_List.multiplayerChoiceSaveID == getCurrent()) ? -1 : getCurrent();
/* 131 */                   Game.menuManager.setViewIDWithoutAnimation(View.LOAD_GAMES_LIST);
/*     */                 }
/*     */               });
/*     */           
/* 145 */           int rowHeight = ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 146 */           menuElements.add(new Button_LoadGameX("X", actionButtonX, buttonY, CFG.BUTTON_WIDTH, rowHeight, j)
/*     */               {
/*     */                 public void actionElement() {
/* 148 */                   SaveGameManager.deleteSavedGameKey = Menu_LoadGames_List.savedGamesKey.get(getCurrent());
/* 149 */                   Menu_LoadGames_List.multiplayerChoiceSaveID = -1;
/*     */                   
/* 150 */                   Dialog.setDialogType(Dialog.DialogType.DELETE_SAVE);
/*     */                 }
/*     */               });
/*     */           
/* 153 */           if (Menu_LoadGames_List.multiplayerChoiceSaveID == j) {
/* 154 */             final int selectedSaveID = j;
/* 154 */             buttonY += rowHeight + CFG.PADDING;
/* 155 */             int choiceX = paddingLeft + CFG.PADDING;
/* 156 */             int choiceW = menuWidth - paddingLeft * 2 - CFG.PADDING * 2;
/* 157 */             menuElements.add(new ButtonGame("Kaydettiğin oyunun lobisini aç", CFG.FONT_REGULAR, -1, choiceX, buttonY, choiceW, true)
/*     */                 {
/*     */                   public void actionElement() {
/* 160 */                     Menu_LoadGames_List.multiplayerChoiceSaveID = -1;
/* 161 */                     LoadSaveFlow.beginMultiplayerHost(Menu_LoadGames_List.savedGamesKey.get(selectedSaveID));
/* 162 */                     Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVED_GAME);
/*     */                   }
/*     */                 });
/* 165 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 166 */             menuElements.add(new ButtonGame("Kaydettiğin oyunun lobisine katıl", CFG.FONT_REGULAR, -1, choiceX, buttonY, choiceW, true)
/*     */                 {
/*     */                   public void actionElement() {
/* 169 */                     Menu_LoadGames_List.multiplayerChoiceSaveID = -1;
/* 170 */                     LoadSaveFlow.beginMultiplayerJoin(Menu_LoadGames_List.savedGamesKey.get(selectedSaveID));
/* 171 */                     Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVED_GAME);
/*     */                   }
/*     */                 });
/*     */           }
/*     */           
/* 154 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         }
/*     */       
/*     */       } 
/* 149 */     } catch (Exception ex) {
/* 150 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 159 */     buttonY = 0;
/*     */     
/* 161 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 162 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 163 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 167 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 169 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 171 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */ 
/*     */     
/* 174 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("LoadGame"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 177 */             return Menu_LoadGames_List.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 10, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 186 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F));
/* 187 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 188 */     oSB.setColor(Color.WHITE);
/*     */     
/* 190 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 192 */     InitGame.background.getTexture().bind(1);
/* 193 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 195 */     ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 197 */     oSB.flush();
/* 198 */     oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */     
/* 201 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 202 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 205 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 206 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 207 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 209 */     oSB.setColor(Color.WHITE);
/*     */     
/* 211 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 217 */     super.setVisible(visible);
/* 218 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 220 */     if (!visible) {
/* 221 */       disposeData();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadFlag(String sCivTag) {
/* 228 */     if (FileManager.loadFile("gfx/flagsXH/" + sCivTag + ".png").exists()) {
/* 229 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + sCivTag + ".png")), Texture.TextureFilter.Linear));
/*     */     }
/* 231 */     else if (FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png").exists()) {
/* 232 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png")), Texture.TextureFilter.Linear));
/*     */     }
/* 234 */     else if (FileManager.loadFile("gfx/flagsH/" + sCivTag + ".png").exists()) {
/* 235 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + sCivTag + ".png")), Texture.TextureFilter.Linear));
/*     */     }
/* 237 */     else if (FileManager.loadFile("gfx/flagsH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png").exists()) {
/* 238 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png")), Texture.TextureFilter.Linear));
/*     */     }
/* 240 */     else if (FileManager.loadFile("gfx/flags/" + sCivTag + ".png").exists()) {
/* 241 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + sCivTag + ".png")), Texture.TextureFilter.Nearest));
/*     */     }
/* 243 */     else if (FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png").exists()) {
/* 244 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png")), Texture.TextureFilter.Nearest));
/*     */     } else {
/*     */       
/* 247 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void disposeData() {
/* 252 */     savedGames.clear();
/* 253 */     savedGamesKey.clear();
/*     */     
/* 255 */     for (int i = 0; i < lFlags.size(); i++) {
/* 256 */       ((Image)lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 259 */     lFlags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Menu_LoadGames_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
