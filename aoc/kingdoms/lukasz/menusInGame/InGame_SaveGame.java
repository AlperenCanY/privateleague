/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSavedGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_LoadGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menus.Menu_LoadGames_List;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_SaveGame
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*     */   
/*  42 */   public static String sSaveName = "";
/*     */   
/*     */   public InGame_SaveGame(boolean visible) {
/*  45 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  47 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  48 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  50 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  52 */     int menuX = CFG.PADDING * 2;
/*  53 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  55 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  57 */     int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  58 */     int buttonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     
/*  60 */     sSaveName = "" + Game.getCiv(Game.player.iCivID).getCivName().replace(" ", "_").replace(":", "_").replace(";", "_").replace(",", "_").replace(".", "_") + "_" + Game_Calendar.getCurrentDate_Simple().replace(" ", "_").replace(":", "_").replace(";", "_").replace(",", "_").replace(".", "_");
/*     */ 
/*     */     
/*  63 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("SaveName") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/*  66 */             return InGame_SaveGame.sSaveName + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  71 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SAVE_NAME, InGame_SaveGame.sSaveName);
/*     */           }
/*     */         });
/*  74 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/*  76 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  79 */             Game.menuManager.setVisibleInGame_SaveGame(false);
/*     */           }
/*     */         });
/*  82 */     menuElements.add(new ButtonGame(Game.lang.get("SaveTheGame"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  85 */             Game.menuManager.setVisibleInGame_SaveGame(false);
/*     */             
/*  87 */             if (InGame_SaveGame.sSaveName.length() > 0) {
/*  88 */               SaveGameManager.saveKey = InGame_SaveGame.sSaveName;
/*     */             } else {
/*  90 */               SaveGameManager.saveKey = "" + CFG.currentTimeMillis;
/*     */             } 
/*     */             
/*  93 */             SaveGameManager.saveKey = SaveGameManager.saveKey.replace(" ", "_").replace(":", "_").replace(";", "_").replace(",", "_").replace(".", "_");
/*     */             
/*  95 */             Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SAVE_GAME);
/*     */           }
/*     */         });
/*  98 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     try {
/*     */       FileHandle file;
/* 101 */       Menu_LoadGames_List.disposeData();
/*     */ 
/*     */ 
/*     */       
/* 105 */       if (FileManager.IS_MAC) {
/* 106 */         file = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*     */       }
/* 108 */       else if (CFG.readLocalFiles()) {
/* 109 */         file = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*     */       } else {
/*     */         
/* 112 */         file = Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*     */       } 
/*     */       
/* 115 */       if (file.exists()) {
/* 116 */         String[] tempTags = file.readString().split(";");
/*     */         
/* 118 */         List<SaveGameManager.SaveDetails> tempSaveDetails = new ArrayList<>();
/* 119 */         List<String> tempSaveKey = new ArrayList<>();
/*     */         
/*     */         int j;
/* 122 */         for (j = 0; j < tempTags.length; j++) {
/* 123 */           SaveGameManager.SaveDetails readSD = LoadSavedGameManager.loadSave_Details(tempTags[j]);
/*     */           
/* 125 */           if (readSD != null) {
/* 126 */             tempSaveDetails.add(readSD);
/* 127 */             tempSaveKey.add(tempTags[j]);
/*     */           } 
/*     */         } 
/*     */         
/* 131 */         while (tempSaveDetails.size() > 0) {
/* 132 */           int bestID = 0;
/*     */           
/* 134 */           for (int m = tempSaveDetails.size() - 1; m > 0; m--) {
/* 135 */             if (((SaveGameManager.SaveDetails)tempSaveDetails.get(m)).time > ((SaveGameManager.SaveDetails)tempSaveDetails.get(bestID)).time) {
/* 136 */               bestID = m;
/*     */             }
/*     */           } 
/*     */           
/* 140 */           Menu_LoadGames_List.savedGames.add(tempSaveDetails.get(bestID));
/* 141 */           Menu_LoadGames_List.savedGamesKey.add(tempSaveKey.get(bestID));
/* 142 */           tempSaveDetails.remove(bestID);
/* 143 */           tempSaveKey.remove(bestID);
/*     */         } 
/*     */         int k;
/* 146 */         for (j = 0, k = Menu_LoadGames_List.savedGames.size(); j < k; j++) {
/* 147 */           Menu_LoadGames_List.loadFlag(((SaveGameManager.SaveDetails)Menu_LoadGames_List.savedGames.get(j)).sCivTag);
/*     */         }
/*     */ 
/*     */         
/* 151 */         for (j = 0, k = Menu_LoadGames_List.savedGames.size(); j < k; j++) {
/* 152 */           menuElements.add(new Button_LoadGame(Game.lang.getCiv(((SaveGameManager.SaveDetails)Menu_LoadGames_List.savedGames.get(j)).sCivTag), "" + ((SaveGameManager.SaveDetails)Menu_LoadGames_List.savedGames
/* 153 */                 .get(j)).iDay + " " + Game_Calendar.getMonthName(((SaveGameManager.SaveDetails)Menu_LoadGames_List.savedGames.get(j)).iMonth) + " " + ((SaveGameManager.SaveDetails)Menu_LoadGames_List.savedGames.get(j)).iYear, paddingLeft, buttonY, menuWidth - paddingLeft * 2, j)
/*     */               {
/*     */                 public void buildElementHover()
/*     */                 {
/* 157 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 158 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 160 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SaveTheGame"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 161 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.save, CFG.PADDING, 0));
/* 162 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 163 */                   nData.clear();
/*     */                   
/* 165 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 170 */                   InGame_SaveGame.sSaveName = Menu_LoadGames_List.savedGamesKey.get(getCurrent());
/*     */                 }
/*     */               });
/*     */           
/* 174 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         }
/*     */       
/*     */       } 
/* 178 */     } catch (Exception ex) {
/* 179 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 182 */     buttonY = 0;
/*     */     
/* 184 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 185 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 186 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 190 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 192 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 194 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */ 
/*     */     
/* 197 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("SaveTheGame"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 200 */             return InGame_SaveGame.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, visible, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 207 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 208 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 211 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 212 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 213 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 215 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 220 */     super.setVisible(visible);
/* 221 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 226 */     super.actionCloseMenu();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_SaveGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */