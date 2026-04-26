/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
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
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCivilizations;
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
/*     */ public class EditorMap_CivSelect
/*     */   extends Menu
/*     */ {
/*  45 */   public static SelectMode selectMode = SelectMode.FORMABLE_CIV;
/*     */   
/*     */   public enum SelectMode {
/*  48 */     FORMABLE_CIV,
/*  49 */     FORMABLE_CLAIMANT;
/*     */   }
/*     */   
/*     */   public final void back() {
/*  53 */     switch (selectMode) { case FORMABLE_CIV:
/*     */       case FORMABLE_CLAIMANT:
/*  55 */         Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_FORMABLE_CIV);
/*     */         return; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*  61 */   private String sCivsTag = "";
/*  62 */   private List<String> lCivsTags = null;
/*     */   
/*  64 */   private List<Image> lFlags = new ArrayList<>();
/*  65 */   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();
/*     */   
/*     */   public EditorMap_CivSelect() {
/*  68 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  70 */     int paddingLeft = CFG.PADDING * 2;
/*  71 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  73 */     int menuX = CFG.GAME_WIDTH - CFG.LEFT_MENU_WIDTH - CFG.PADDING * 4;
/*  74 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 6;
/*     */     
/*  76 */     int buttonYPadding = CFG.PADDING * 2;
/*  77 */     int buttonY = buttonYPadding;
/*     */     
/*  79 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  81 */     this.lCivsTags = new ArrayList<>();
/*     */ 
/*     */ 
/*     */     
/*  85 */     ScenarioCivilizations.listOfAllCivs = true;
/*     */     
/*  87 */     if (Keyboard.keyboardMode) {
/*  88 */       menuElements.add(new ButtonMainReverse("", 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  91 */               if (GameCivs.sSearch.length() > 0) {
/*  92 */                 setText(Game.lang.get("Search") + ": " + GameCivs.sSearch);
/*     */               } else {
/*     */                 
/*  95 */                 setText(Game.lang.get("Search"));
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 101 */               return super.getTextToDraw() + Keyboard.getKeyboardVerticalLine();
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 106 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_CIV_SELECT, GameCivs.sSearch);
/* 107 */               Game.menuManager.rebuildEditorCivSelect();
/*     */             }
/*     */           });
/*     */     } else {
/*     */       
/* 112 */       menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/* 115 */               if (GameCivs.sSearch.length() > 0) {
/* 116 */                 setText(Game.lang.get("Search") + ": " + GameCivs.sSearch);
/*     */               } else {
/*     */                 
/* 119 */                 setText(Game.lang.get("Search"));
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 125 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_CIV_SELECT, GameCivs.sSearch);
/* 126 */               Game.menuManager.rebuildEditorCivSelect();
/*     */             }
/*     */           });
/*     */     } 
/* 130 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 132 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 135 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 140 */             EditorMap_CivSelect.this.back();
/*     */           }
/*     */         });
/* 143 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 145 */     List<String> tCivsTags = new ArrayList<>();
/* 146 */     String[] tagsSPLITED = null;
/*     */     
/* 148 */     FileHandle tempFileT = FileManager.loadFile("game/Civilizations.txt");
/* 149 */     String tempT = tempFileT.readString();
/* 150 */     tagsSPLITED = tempT.split(";");
/*     */     
/* 152 */     for (int i = 0; i < tagsSPLITED.length; i++) {
/* 153 */       tCivsTags.add(tagsSPLITED[i]);
/*     */     }
/*     */     
/* 156 */     List<String> lTempNames = new ArrayList<>();
/* 157 */     List<String> lTempTags = new ArrayList<>();
/*     */     
/* 159 */     if (CFG.isDesktop()) {
/*     */       int j;
/* 161 */       for (j = 0; j < SteamManager.modsFoldersSize; j++) {
/* 162 */         FileHandle[] files; if (FileManager.IS_MAC) {
/* 163 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(j) + "game/" + "civilizations/").list();
/*     */         } else {
/* 165 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(j) + "game/" + "civilizations/").list();
/*     */         } 
/*     */         
/* 168 */         for (FileHandle file : files) {
/* 169 */           tCivsTags.add(file.name().replace(".json", ""));
/*     */         }
/*     */       } 
/*     */       
/* 173 */       for (j = 0; j < SteamManager.itemsInstalledSize; j++) {
/* 174 */         FileHandle[] files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(j)).getFolder() + "/" + "game/" + "civilizations/").list();
/*     */         
/* 176 */         for (FileHandle file : files) {
/* 177 */           tCivsTags.add(file.name().replace(".json", ""));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 182 */     if (GameCivs.sSearch.length() > 0) {
/* 183 */       for (int j = 0, iSize = tCivsTags.size(); j < iSize; j++) {
/* 184 */         if (Game.lang.getCiv(tCivsTags.get(j)).toLowerCase().indexOf(GameCivs.sSearch.toLowerCase()) >= 0) {
/* 185 */           lTempNames.add(Game.lang.getCiv(tCivsTags.get(j)));
/* 186 */           lTempTags.add(tCivsTags.get(j));
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 191 */       for (int j = 0, iSize = tCivsTags.size(); j < iSize; j++) {
/* 192 */         lTempNames.add(Game.lang.getCiv(tCivsTags.get(j)));
/* 193 */         lTempTags.add(tCivsTags.get(j));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 198 */     while (lTempNames.size() > 0) {
/* 199 */       int toAddID = 0;
/*     */       
/* 201 */       for (int j = 1; j < lTempNames.size(); j++) {
/* 202 */         if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(j))) {
/* 203 */           toAddID = j;
/*     */         }
/*     */       } 
/*     */       
/* 207 */       menuElements.add(new ButtonMain(Game.lang.getCiv(lTempTags.get(toAddID)) + " [" + (String)lTempTags.get(toAddID) + "]", 1, CFG.PADDING * 6 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */           {
/*     */             public void buildElementHover() {
/*     */               try {
/* 211 */                 String tTag = getText().substring(getText().indexOf("[") + 1, getText().indexOf("]"));
/*     */                 
/* 213 */                 Game.LoadCivilizationData nCivs = Game.loadCivilization(tTag);
/*     */                 
/* 215 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 216 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 218 */                 nData.add(new MenuElement_HoverElement_Type_ColorTitle(new Color(nCivs.iR / 255.0F, nCivs.iG / 255.0F, nCivs.iB / 255.0F, 1.0F), CFG.FONT_BOLD_SMALL, CFG.PADDING));
/* 219 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.getCiv(nCivs.Tag), Colors.HOVER_TITLE));
/* 220 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 221 */                 nData.clear();
/*     */                 
/* 223 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 224 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 225 */                 nData.clear();
/*     */                 
/* 227 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 228 */                 nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(nCivs.ReligionID)).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 229 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 230 */                 nData.clear();
/*     */                 
/* 232 */                 nData.add(new MenuElement_HoverElement_Type_Text("Wiki: ", CFG.FONT_REGULAR_SMALL));
/* 233 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.getCiv(nCivs.Wiki), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 234 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 235 */                 nData.clear();
/*     */                 
/* 237 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */ 
/*     */                 
/*     */                 return;
/* 241 */               } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */ 
/*     */ 
/*     */                 
/* 245 */                 super.buildElementHover();
/*     */                 return;
/*     */               }  }
/*     */           });
/* 249 */       menuElements.add(new ButtonMain("", 1, CFG.PADDING * 2, paddingLeft + CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, buttonY, CFG.BUTTON_HEIGHT, true)
/*     */           {
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 252 */               ImageManager.getImage(Images.wiki).draw(oSB, iTranslateX + getPosX() + getWidth() / 2 - ImageManager.getImage(Images.wiki).getWidth() / 2, iTranslateY + getPosY() + getHeight() / 2 - ImageManager.getImage(Images.wiki).getHeight() / 2);
/*     */             }
/*     */           });
/*     */       
/* 256 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 258 */       this.lCivsTags.add(lTempTags.get(toAddID));
/*     */       
/* 260 */       lTempNames.remove(toAddID);
/* 261 */       lTempTags.remove(toAddID);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 267 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, false), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - titleHeight - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - CFG.TEXT_HEIGHT - CFG.PADDING * 7), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 273 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 274 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 279 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 280 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 281 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 284 */       for (int i = 2; i < getMenuElementsSize(); i += 2) {
/* 285 */         if (getMenuElement(i).getIsInView()) {
/* 286 */           ((Image)this.lFlags.get(getFlagID((i - 2) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 287 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 290 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 292 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 296 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 303 */     super.updateLanguage();
/*     */     
/* 305 */     getTitle().setText(Game.lang.get("SelectCivilization") + " [" + this.lCivsTags.size() + "]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 310 */     if (nMenuElementID < 2) {
/*     */ 
/*     */       
/* 313 */       super.actionElement(nMenuElementID);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 318 */     else if (nMenuElementID % 2 == 0) {
/*     */ 
/*     */       
/* 321 */       switch (selectMode) {
/*     */         case FORMABLE_CIV:
/* 323 */           FormableCivManager.activeFormableCiv.FormableCivTag = this.lCivsTags.get((nMenuElementID - 1) / 2);
/*     */           break;
/*     */         
/*     */         case FORMABLE_CLAIMANT:
/* 327 */           FormableCivManager.activeFormableCiv.addClaimant(this.lCivsTags.get((nMenuElementID - 1) / 2));
/*     */           break;
/*     */       } 
/*     */ 
/*     */       
/* 332 */       back();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 350 */       String tempCivTag = this.lCivsTags.get((nMenuElementID - 2) / 2);
/*     */       
/*     */       try {
/* 353 */         Game.LoadCivilizationData nCiv = Game.loadCivilization(tempCivTag);
/*     */         
/* 355 */         Dialog.GO_TO_LINK = "https://en.wikipedia.org/wiki/" + nCiv.Wiki;
/* 356 */         Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/* 357 */       } catch (GdxRuntimeException ex) {
/* 358 */         Game.menuManager.addToast_Error(Game.lang.get("NoData"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 368 */     super.updateMenuElements_IsInView();
/*     */     
/* 370 */     if (ScenarioCivilizations.listOfAllCivs) {
/* 371 */       int tempRandomButton = 2;
/*     */ 
/*     */       
/* 374 */       for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 375 */         int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */         
/* 377 */         if (getMenuElement(i).getIsInView()) {
/* 378 */           if (tempTagID < 0) {
/* 379 */             loadFlag((i - tempRandomButton) / 2);
/*     */           
/*     */           }
/*     */         }
/* 383 */         else if (tempTagID >= 0) {
/* 384 */           ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 385 */           this.lFlags.set(tempTagID, null);
/* 386 */           this.lFlags.remove(tempTagID);
/* 387 */           this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 395 */       for (int i = 0; i < getMenuElementsSize(); i++) {
/* 396 */         int tempTagID = getIsLoaded(this.lCivsTags.get(i));
/*     */         
/* 398 */         if (getMenuElement(i).getIsInView()) {
/* 399 */           if (tempTagID < 0) {
/* 400 */             loadFlag(i);
/*     */           
/*     */           }
/*     */         }
/* 404 */         else if (tempTagID >= 0) {
/* 405 */           ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 406 */           this.lFlags.set(tempTagID, null);
/* 407 */           this.lFlags.remove(tempTagID);
/* 408 */           this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 416 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 417 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 418 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 422 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 426 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 427 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 428 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 432 */     return 0;
/*     */   }
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/*     */       try {
/* 438 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 439 */       } catch (GdxRuntimeException e) {
/* 440 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */       } 
/* 442 */     } catch (GdxRuntimeException e) {
/* 443 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/* 445 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 451 */     super.setVisible(visible);
/*     */     
/* 453 */     if (!visible) {
/* 454 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 459 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 460 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 463 */     this.lFlags.clear();
/* 464 */     this.lLoadedFlags_TagsIDs.clear();
/* 465 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_CivSelect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */