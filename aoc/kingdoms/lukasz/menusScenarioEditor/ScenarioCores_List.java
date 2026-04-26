/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainReverse;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ColorTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenarioCores_List
/*     */   extends Menu
/*     */ {
/*  44 */   private String sCivsTag = "";
/*  45 */   private List<String> lCivsTags = null;
/*     */   
/*  47 */   private List<Image> lFlags = new ArrayList<>();
/*  48 */   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();
/*     */   
/*     */   public ScenarioCores_List() {
/*  51 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  53 */     int paddingLeft = CFG.PADDING * 2;
/*  54 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  56 */     int menuX = CFG.GAME_WIDTH - CFG.LEFT_MENU_WIDTH - CFG.PADDING * 4;
/*  57 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 6;
/*     */     
/*  59 */     int buttonYPadding = CFG.PADDING * 2;
/*  60 */     int buttonY = buttonYPadding;
/*     */     
/*  62 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  64 */     this.lCivsTags = new ArrayList<>();
/*     */     
/*  66 */     if (Keyboard.keyboardMode) {
/*  67 */       menuElements.add(new ButtonMainReverse("", 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  70 */               if (GameCivs.sSearch.length() > 0) {
/*  71 */                 setText(Game.lang.get("Search") + ": " + GameCivs.sSearch);
/*     */               } else {
/*  73 */                 setText(Game.lang.get("Search"));
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/*  79 */               return super.getTextToDraw() + Keyboard.getKeyboardVerticalLine();
/*     */             }
/*     */           });
/*     */     } else {
/*  83 */       menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  86 */               if (GameCivs.sSearch.length() > 0) {
/*  87 */                 setText(Game.lang.get("Search") + ": " + GameCivs.sSearch);
/*     */               } else {
/*  89 */                 setText(Game.lang.get("Search"));
/*     */               } 
/*     */             }
/*     */           });
/*     */     } 
/*  94 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  96 */     List<String> tCivsTags = new ArrayList<>();
/*     */     
/*  98 */     String[] tagsSPLITED = null;
/*     */     
/* 100 */     FileHandle tempFileT = FileManager.loadFile("game/Civilizations.txt");
/* 101 */     String tempT = tempFileT.readString();
/* 102 */     tagsSPLITED = tempT.split(";");
/*     */     
/* 104 */     for (int i = 0; i < tagsSPLITED.length; i++) {
/* 105 */       tCivsTags.add(tagsSPLITED[i]);
/*     */     }
/*     */     
/* 108 */     if (CFG.isDesktop()) {
/*     */       int j;
/* 110 */       for (j = 0; j < SteamManager.modsFoldersSize; j++) {
/* 111 */         FileHandle[] files; if (FileManager.IS_MAC) {
/* 112 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(j) + "game/" + "civilizations/").list();
/*     */         } else {
/* 114 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(j) + "game/" + "civilizations/").list();
/*     */         } 
/*     */         
/* 117 */         for (FileHandle file : files) {
/* 118 */           tCivsTags.add(file.name().replace(".json", ""));
/*     */         }
/*     */       } 
/*     */       
/* 122 */       for (j = 0; j < SteamManager.itemsInstalledSize; j++) {
/* 123 */         FileHandle[] files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(j)).getFolder() + "/" + "game/" + "civilizations/").list();
/*     */         
/* 125 */         for (FileHandle file : files) {
/* 126 */           tCivsTags.add(file.name().replace(".json", ""));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 131 */     List<String> lTempNames = new ArrayList<>();
/* 132 */     List<String> lTempTags = new ArrayList<>();
/*     */     
/* 134 */     if (GameCivs.sSearch.length() > 0) {
/* 135 */       for (int j = 0, iSize = tCivsTags.size(); j < iSize; j++) {
/* 136 */         if (Game.lang.getCiv(tCivsTags.get(j)).toLowerCase().indexOf(GameCivs.sSearch.toLowerCase()) >= 0) {
/* 137 */           lTempNames.add(Game.lang.getCiv(tCivsTags.get(j)));
/* 138 */           lTempTags.add(tCivsTags.get(j));
/*     */         } 
/*     */       } 
/*     */     } else {
/* 142 */       for (int j = 0, iSize = tCivsTags.size(); j < iSize; j++) {
/* 143 */         lTempNames.add(Game.lang.getCiv(tCivsTags.get(j)));
/* 144 */         lTempTags.add(tCivsTags.get(j));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 149 */     while (lTempNames.size() > 0) {
/* 150 */       int toAddID = 0;
/*     */       
/* 152 */       for (int j = 1; j < lTempNames.size(); j++) {
/* 153 */         if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(j))) {
/* 154 */           toAddID = j;
/*     */         }
/*     */       } 
/*     */       
/* 158 */       menuElements.add(new ButtonMain(Game.lang.getCiv(lTempTags.get(toAddID)) + " [" + (String)lTempTags.get(toAddID) + "]", 1, CFG.PADDING * 6 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */           {
/*     */             public void buildElementHover() {
/*     */               try {
/* 162 */                 String tTag = getText().substring(getText().indexOf("[") + 1, getText().indexOf("]"));
/*     */                 
/* 164 */                 Game.LoadCivilizationData nCivs = Game.loadCivilization(tTag);
/*     */                 
/* 166 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 167 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 169 */                 nData.add(new MenuElement_HoverElement_Type_ColorTitle(new Color(nCivs.iR / 255.0F, nCivs.iG / 255.0F, nCivs.iB / 255.0F, 1.0F), CFG.FONT_BOLD_SMALL, CFG.PADDING));
/* 170 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.getCiv(nCivs.Tag), Colors.HOVER_TITLE));
/* 171 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 172 */                 nData.clear();
/*     */                 
/* 174 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 175 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 176 */                 nData.clear();
/*     */                 
/* 178 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 179 */                 nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(nCivs.ReligionID)).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 180 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 181 */                 nData.clear();
/*     */                 
/* 183 */                 nData.add(new MenuElement_HoverElement_Type_Text("Wiki: ", CFG.FONT_REGULAR_SMALL));
/* 184 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.getCiv(nCivs.Wiki), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 185 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 186 */                 nData.clear();
/*     */                 
/* 188 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */ 
/*     */                 
/*     */                 return;
/* 192 */               } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */ 
/*     */ 
/*     */                 
/* 196 */                 super.buildElementHover();
/*     */                 return;
/*     */               }  }
/*     */           });
/* 200 */       menuElements.add(new ButtonMain("", 1, CFG.PADDING * 2, paddingLeft + CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, buttonY, CFG.BUTTON_HEIGHT, true)
/*     */           {
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 203 */               ImageManager.getImage(Images.wiki).draw(oSB, iTranslateX + getPosX() + getWidth() / 2 - ImageManager.getImage(Images.wiki).getWidth() / 2, iTranslateY + getPosY() + getHeight() / 2 - ImageManager.getImage(Images.wiki).getHeight() / 2);
/*     */             }
/*     */           });
/*     */       
/* 207 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 209 */       this.lCivsTags.add(lTempTags.get(toAddID));
/*     */       
/* 211 */       lTempNames.remove(toAddID);
/* 212 */       lTempTags.remove(toAddID);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 218 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, false), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - titleHeight - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - CFG.TEXT_HEIGHT - CFG.PADDING * 7), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 224 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 225 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 230 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 231 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 232 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 235 */       for (int i = 1; i < getMenuElementsSize(); i += 2) {
/* 236 */         if (getMenuElement(i).getIsInView()) {
/* 237 */           ((Image)this.lFlags.get(getFlagID((i - 1) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 238 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 241 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 243 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 247 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 254 */     super.updateLanguage();
/*     */     
/* 256 */     getTitle().setText(Game.lang.get("AddCore") + " [" + this.lCivsTags.size() + "]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 261 */     if (nMenuElementID == 0) {
/* 262 */       Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_SCENARIO_CORES_CIVS, GameCivs.sSearch);
/* 263 */       Game.menuManager.rebuildScenarioCoresList();
/*     */       
/* 265 */       super.actionElement(nMenuElementID);
/*     */ 
/*     */     
/*     */     }
/* 269 */     else if (nMenuElementID % 2 == 1) {
/* 270 */       if (EditorSelectProvinces.selectedProvinces.size() > 0) {
/* 271 */         int civID = Game.getCivID(this.lCivsTags.get((nMenuElementID - 1) / 2));
/*     */         
/* 273 */         if (civID < 0) {
/* 274 */           Game.addCivilization(this.lCivsTags.get((nMenuElementID - 1) / 2), Game.iActiveProvince, true, true, false, false, false);
/*     */           
/* 276 */           civID = Game.getCivID(this.lCivsTags.get((nMenuElementID - 1) / 2));
/*     */         } 
/*     */         
/* 279 */         if (civID > 0) {
/* 280 */           for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/* 281 */             Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).addCore(civID);
/* 282 */             ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioCores(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue());
/*     */           } 
/*     */           
/* 285 */           Game.menuManager.rebuildScenarioCoresList_InProvince();
/*     */           
/* 287 */           Game.menuManager.addToastGold(Game.lang.get("Added"), Images.v);
/*     */         } 
/*     */       } 
/*     */       
/* 291 */       Game.hoverManager.resetHoverActive_Menu();
/* 292 */       Game.menuManager.rebuildScenarioCoresList();
/*     */     } else {
/* 294 */       String tempCivTag = this.lCivsTags.get((nMenuElementID - 1) / 2);
/*     */       
/*     */       try {
/* 297 */         Game.LoadCivilizationData nCiv = Game.loadCivilization(tempCivTag);
/*     */         
/* 299 */         Dialog.GO_TO_LINK = "https://en.wikipedia.org/wiki/" + nCiv.Wiki;
/* 300 */         Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/* 301 */       } catch (GdxRuntimeException ex) {
/* 302 */         Game.menuManager.addToast_Error(Game.lang.get("NoData"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 312 */     super.updateMenuElements_IsInView();
/*     */     
/* 314 */     int tempRandomButton = 1;
/*     */ 
/*     */     
/* 317 */     for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 318 */       int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */       
/* 320 */       if (getMenuElement(i).getIsInView()) {
/* 321 */         if (tempTagID < 0) {
/* 322 */           loadFlag((i - tempRandomButton) / 2);
/*     */         }
/*     */       }
/* 325 */       else if (tempTagID >= 0) {
/* 326 */         ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 327 */         this.lFlags.set(tempTagID, null);
/* 328 */         this.lFlags.remove(tempTagID);
/* 329 */         this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 336 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 337 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 338 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 342 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 346 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 347 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 348 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 352 */     return 0;
/*     */   }
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/*     */       try {
/*     */         try {
/* 359 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 360 */         } catch (GdxRuntimeException e) {
/* 361 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/* 363 */       } catch (GdxRuntimeException ex) {
/*     */         try {
/* 365 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 366 */         } catch (GdxRuntimeException e) {
/* 367 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/*     */       } 
/* 370 */     } catch (GdxRuntimeException e) {
/* 371 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/* 373 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 379 */     super.setVisible(visible);
/*     */     
/* 381 */     if (!visible) {
/* 382 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 387 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 388 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 391 */     this.lFlags.clear();
/* 392 */     this.lLoadedFlags_TagsIDs.clear();
/* 393 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCores_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */