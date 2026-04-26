/*     */ package aoc.kingdoms.lukasz.menusEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ColorTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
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
/*     */ public class GameCivs
/*     */   extends Menu
/*     */ {
/*  40 */   private List<String> lCivsTags = null;
/*     */   
/*  42 */   private List<Image> lFlags = new ArrayList<>();
/*  43 */   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();
/*     */   
/*  45 */   public static String chosen_AlphabetCharachter = "";
/*  46 */   public static String sSearch = "";
/*     */   
/*     */   public GameCivs() {
/*  49 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  51 */     int paddingLeft = CFG.PADDING * 2;
/*  52 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  54 */     int menuX = CFG.GAME_WIDTH / 10;
/*  55 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING * 2;
/*  58 */     int buttonY = buttonYPadding;
/*     */     
/*  60 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  62 */     this.lCivsTags = new ArrayList<>();
/*     */     
/*  64 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  67 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  72 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */         });
/*  75 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  77 */     String[] tagsSPLITED = null;
/*     */     
/*  79 */     FileHandle tempFileT = FileManager.loadFile("game/Civilizations.txt");
/*  80 */     String tempT = tempFileT.readString();
/*  81 */     tagsSPLITED = tempT.split(";");
/*     */     
/*  83 */     List<String> lTempNames = new ArrayList<>();
/*  84 */     List<String> lTempTags = new ArrayList<>();
/*     */     
/*  86 */     List<String> tCivsTags = new ArrayList<>();
/*     */     int i;
/*  88 */     for (i = 0; i < tagsSPLITED.length; i++) {
/*  89 */       tCivsTags.add(tagsSPLITED[i]);
/*     */     }
/*     */     
/*  92 */     if (CFG.isDesktop()) {
/*     */       int j;
/*  94 */       for (j = 0; j < SteamManager.modsFoldersSize; j++) {
/*  95 */         FileHandle[] files; if (FileManager.IS_MAC) {
/*  96 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(j) + "game/" + "civilizations/").list();
/*     */         } else {
/*  98 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(j) + "game/" + "civilizations/").list();
/*     */         } 
/*     */         
/* 101 */         for (FileHandle file : files) {
/* 102 */           tCivsTags.add(file.name().replace(".json", ""));
/*     */         }
/*     */       } 
/*     */       
/* 106 */       for (j = 0; j < SteamManager.itemsInstalledSize; j++) {
/* 107 */         FileHandle[] files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(j)).getFolder() + "/" + "game/" + "civilizations/").list();
/*     */         
/* 109 */         for (FileHandle file : files) {
/* 110 */           tCivsTags.add(file.name().replace(".json", ""));
/*     */         }
/*     */       } 
/*     */     } 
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
/* 126 */     if (sSearch.length() > 0) {
/* 127 */       int iSize; for (i = 0, iSize = tCivsTags.size(); i < iSize; i++) {
/* 128 */         if (Game.lang.getCiv(tCivsTags.get(i)).toLowerCase().indexOf(sSearch.toLowerCase()) >= 0) {
/* 129 */           lTempNames.add(Game.lang.getCiv(tCivsTags.get(i)));
/* 130 */           lTempTags.add(tCivsTags.get(i));
/*     */         }
/*     */       
/*     */       } 
/* 134 */     } else if (chosen_AlphabetCharachter.length() > 0) {
/* 135 */       int iSize; for (i = 0, iSize = tCivsTags.size(); i < iSize; i++) {
/* 136 */         if (Game.lang.getCiv(tCivsTags.get(i)).charAt(0) == chosen_AlphabetCharachter.charAt(0)) {
/* 137 */           lTempNames.add(Game.lang.getCiv(tCivsTags.get(i)));
/* 138 */           lTempTags.add(tCivsTags.get(i));
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       int iSize;
/* 143 */       for (i = 0, iSize = tCivsTags.size(); i < iSize; i++) {
/* 144 */         lTempNames.add(Game.lang.getCiv(tCivsTags.get(i)));
/* 145 */         lTempTags.add(tCivsTags.get(i));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 150 */     while (lTempNames.size() > 0) {
/* 151 */       int toAddID = 0;
/*     */       
/* 153 */       for (int j = 1; j < lTempNames.size(); j++) {
/* 154 */         if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(j))) {
/* 155 */           toAddID = j;
/*     */         }
/*     */       } 
/*     */       
/* 159 */       menuElements.add(new ButtonMain(Game.lang.getCiv(lTempTags.get(toAddID)) + " [" + (String)lTempTags.get(toAddID) + "]", 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */           {
/*     */             public void buildElementHover() {
/*     */               try {
/* 163 */                 String tTag = getText().substring(getText().indexOf("[") + 1, getText().indexOf("]"));
/*     */                 
/* 165 */                 Game.LoadCivilizationData nCivs = Game.loadCivilization(tTag);
/*     */                 
/* 167 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 168 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 170 */                 nData.add(new MenuElement_HoverElement_Type_ColorTitle(new Color(nCivs.iR / 255.0F, nCivs.iG / 255.0F, nCivs.iB / 255.0F, 1.0F), CFG.FONT_BOLD_SMALL, CFG.PADDING));
/* 171 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.getCiv(nCivs.Tag), Colors.HOVER_TITLE));
/* 172 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 173 */                 nData.clear();
/*     */                 
/* 175 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 176 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 177 */                 nData.clear();
/*     */                 
/* 179 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 180 */                 nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(nCivs.ReligionID)).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 181 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 182 */                 nData.clear();
/*     */                 
/* 184 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Group") + ": ", CFG.FONT_REGULAR_SMALL));
/* 185 */                 nData.add(new MenuElement_HoverElement_Type_Text(RulersManager.groups.get(nCivs.GroupID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 186 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 187 */                 nData.clear();
/*     */                 
/* 189 */                 nData.add(new MenuElement_HoverElement_Type_Text("Wiki: ", CFG.FONT_REGULAR_SMALL));
/* 190 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.getCiv(nCivs.Wiki), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 191 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 192 */                 nData.clear();
/*     */                 
/* 194 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */ 
/*     */                 
/*     */                 return;
/* 198 */               } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */ 
/*     */ 
/*     */                 
/* 202 */                 super.buildElementHover();
/*     */                 return;
/*     */               }  }
/*     */           });
/* 206 */       menuElements.add(new ButtonMain("", 1, CFG.PADDING * 2, paddingLeft + CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, buttonY, CFG.BUTTON_HEIGHT, true)
/*     */           {
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 209 */               ImageManager.getImage(Images.wiki).draw(oSB, iTranslateX + getPosX() + getWidth() / 2 - ImageManager.getImage(Images.wiki).getWidth() / 2, iTranslateY + getPosY() + getHeight() / 2 - ImageManager.getImage(Images.wiki).getHeight() / 2);
/*     */             }
/*     */           });
/*     */       
/* 213 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 215 */       this.lCivsTags.add(lTempTags.get(toAddID));
/*     */       
/* 217 */       lTempNames.remove(toAddID);
/* 218 */       lTempTags.remove(toAddID);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 224 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2, menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 230 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 231 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 236 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 237 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 238 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 241 */       for (int i = 1; i < getMenuElementsSize(); i += 2) {
/* 242 */         if (getMenuElement(i).getIsInView()) {
/* 243 */           ((Image)this.lFlags.get(getFlagID((i - 1) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 244 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + getMenuElement(i).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 247 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 249 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 253 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 260 */     super.updateLanguage();
/*     */     
/* 262 */     FileHandle tempFileT = FileManager.loadFile("game/Civilizations.txt");
/* 263 */     String tempT = tempFileT.readString();
/* 264 */     String[] tagsSPLITED = tempT.split(";");
/*     */     
/* 266 */     getTitle().setText(Game.lang.get("GameCivilizations") + " [" + this.lCivsTags.size() + "]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 271 */     if (nMenuElementID == 0) {
/* 272 */       super.actionElement(nMenuElementID);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 277 */     else if (nMenuElementID % 2 == 1) {
/* 278 */       String tempCivTag = this.lCivsTags.get((nMenuElementID - 1) / 2);
/*     */       
/* 280 */       GameCivsEdit.nCiv = Game.loadCivilization(tempCivTag);
/*     */       
/* 282 */       GameCivsEdit.goBackTo = View.EDITOR_GAMECIVS;
/* 283 */       Game.menuManager.setViewID(View.EDITOR_GAMECIVS_EDIT);
/*     */     } else {
/*     */       
/* 286 */       String tempCivTag = this.lCivsTags.get((nMenuElementID - 1) / 2);
/*     */       
/*     */       try {
/* 289 */         Game.LoadCivilizationData nCiv = Game.loadCivilization(tempCivTag);
/*     */         
/* 291 */         Dialog.GO_TO_LINK = "https://en.wikipedia.org/wiki/" + nCiv.Wiki;
/* 292 */         Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/* 293 */       } catch (GdxRuntimeException ex) {
/* 294 */         Game.menuManager.addToast_Error(Game.lang.get("NoData"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 304 */     super.updateMenuElements_IsInView();
/*     */     
/* 306 */     int tempRandomButton = 1;
/*     */ 
/*     */     
/* 309 */     for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 310 */       int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */       
/* 312 */       if (getMenuElement(i).getIsInView()) {
/* 313 */         if (tempTagID < 0) {
/* 314 */           loadFlag((i - tempRandomButton) / 2);
/*     */         
/*     */         }
/*     */       }
/* 318 */       else if (tempTagID >= 0) {
/* 319 */         ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 320 */         this.lFlags.set(tempTagID, null);
/* 321 */         this.lFlags.remove(tempTagID);
/* 322 */         this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 329 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 330 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 331 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 335 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 339 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 340 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 341 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 345 */     return 0;
/*     */   }
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/*     */       try {
/*     */         try {
/* 352 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 353 */         } catch (GdxRuntimeException e) {
/* 354 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/* 356 */       } catch (GdxRuntimeException ex) {
/*     */         try {
/* 358 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 359 */         } catch (GdxRuntimeException e) {
/* 360 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/*     */       } 
/* 363 */     } catch (GdxRuntimeException e) {
/* 364 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/* 366 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 372 */     super.setVisible(visible);
/*     */     
/* 374 */     if (!visible) {
/* 375 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 380 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 381 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 384 */     this.lFlags.clear();
/* 385 */     this.lLoadedFlags_TagsIDs.clear();
/* 386 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\GameCivs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */