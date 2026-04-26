/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class EditorMap_FormableCivs
/*     */   extends Menu
/*     */ {
/*  29 */   private List<String> lCivsTags = null;
/*     */   
/*  31 */   private List<Image> lFlags = new ArrayList<>();
/*  32 */   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();
/*     */   
/*     */   public EditorMap_FormableCivs() {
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
/*  46 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  48 */     this.lCivsTags = new ArrayList<>();
/*     */     
/*  50 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  53 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  58 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*  61 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  63 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  66 */             setText(Game.lang.get("AddNewFormableCivilization"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  71 */             FormableCivManager.activeFormableCiv = new FormableCivManager.FormableCiv();
/*     */             
/*  73 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_FORMABLE_CIV);
/*     */           }
/*     */         });
/*  76 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  78 */     String[] tagsSPLITED = null;
/*     */ 
/*     */     
/*  81 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt").exists()) {
/*  82 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt");
/*  83 */       String tempT = tempFileT.readString().replace(".txt", "");
/*  84 */       tagsSPLITED = tempT.split(";");
/*     */       
/*  86 */       List<String> lTempNames = new ArrayList<>();
/*  87 */       List<String> lTempTags = new ArrayList<>();
/*     */       
/*  89 */       for (int i = 0, iSize = tagsSPLITED.length; i < iSize; i++) {
/*  90 */         lTempNames.add(Game.lang.getCiv(tagsSPLITED[i]));
/*  91 */         lTempTags.add(tagsSPLITED[i]);
/*     */       } 
/*     */       
/*     */       try {
/*  95 */         while (lTempNames.size() > 0) {
/*  96 */           int toAddID = 0;
/*     */           
/*  98 */           for (int j = 1; j < lTempNames.size(); j++) {
/*  99 */             if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(j))) {
/* 100 */               toAddID = j;
/*     */             }
/*     */           } 
/*     */           
/* 104 */           menuElements.add(new ButtonMain(Game.lang.getCiv(lTempTags.get(toAddID)) + " [" + (String)lTempTags.get(toAddID) + "]", 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true));
/* 105 */           menuElements.add(new ButtonMain("", 1, CFG.PADDING * 2, paddingLeft + CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, buttonY, CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 108 */                   ImageManager.getImage(Images.wiki).draw(oSB, iTranslateX + getPosX() + getWidth() / 2 - ImageManager.getImage(Images.wiki).getWidth() / 2, iTranslateY + getPosY() + getHeight() / 2 - ImageManager.getImage(Images.wiki).getHeight() / 2);
/*     */                 }
/*     */               });
/*     */           
/* 112 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */           
/* 114 */           this.lCivsTags.add(lTempTags.get(toAddID));
/*     */           
/* 116 */           lTempNames.remove(toAddID);
/* 117 */           lTempTags.remove(toAddID);
/*     */         } 
/* 119 */       } catch (Exception ex) {
/* 120 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/* 124 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, CFG.GAME_HEIGHT - titleHeight - menuY * 2, menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 130 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 131 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 136 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 137 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 138 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 141 */       for (int i = 2; i < getMenuElementsSize(); i += 2) {
/* 142 */         if (getMenuElement(i).getIsInView()) {
/* 143 */           ((Image)this.lFlags.get(getFlagID((i - 1) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 144 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + getMenuElement(i).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 147 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 149 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 153 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 160 */     super.updateLanguage();
/*     */     
/* 162 */     getTitle().setText(Game.lang.get("FormableCivilizations") + " [" + this.lCivsTags.size() + "]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 167 */     if (nMenuElementID < 2) {
/* 168 */       super.actionElement(nMenuElementID);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 173 */     else if (nMenuElementID % 2 == 0) {
/* 174 */       FormableCivManager.activeFormableCiv = new FormableCivManager.FormableCiv();
/* 175 */       FormableCivManager.loadActiveFormableCivilization((String)this.lCivsTags.get((nMenuElementID - 2) / 2) + ".txt");
/*     */       
/* 177 */       if (FormableCivManager.activeFormableCiv.FormableCivTag != null) {
/* 178 */         Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_FORMABLE_CIV);
/*     */         
/* 180 */         if (FormableCivManager.activeFormableCiv.CapitalProvinceID >= 0) {
/* 181 */           Game.mapCoords.centerToProvinceID(FormableCivManager.activeFormableCiv.CapitalProvinceID);
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 186 */       String tempCivTag = this.lCivsTags.get((nMenuElementID - 2) / 2);
/*     */       
/*     */       try {
/* 189 */         Game.LoadCivilizationData nCiv = Game.loadCivilization(tempCivTag);
/*     */         
/* 191 */         Dialog.GO_TO_LINK = "https://en.wikipedia.org/wiki/" + nCiv.Wiki;
/* 192 */         Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/* 193 */       } catch (GdxRuntimeException ex) {
/* 194 */         Game.menuManager.addToast_Error(Game.lang.get("NoData"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 204 */     super.updateMenuElements_IsInView();
/*     */     
/* 206 */     int tempRandomButton = 2;
/*     */ 
/*     */     
/* 209 */     for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 210 */       int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */       
/* 212 */       if (getMenuElement(i).getIsInView()) {
/* 213 */         if (tempTagID < 0) {
/* 214 */           loadFlag((i - tempRandomButton) / 2);
/*     */         
/*     */         }
/*     */       }
/* 218 */       else if (tempTagID >= 0) {
/* 219 */         ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 220 */         this.lFlags.set(tempTagID, null);
/* 221 */         this.lFlags.remove(tempTagID);
/* 222 */         this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 229 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 230 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 231 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 235 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 239 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 240 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 241 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 245 */     return 0;
/*     */   }
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/*     */       try {
/*     */         try {
/* 252 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 253 */         } catch (GdxRuntimeException e) {
/* 254 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/* 256 */       } catch (GdxRuntimeException ex) {
/*     */         try {
/* 258 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 259 */         } catch (GdxRuntimeException e) {
/* 260 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/*     */       } 
/* 263 */     } catch (GdxRuntimeException e) {
/* 264 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/* 266 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 272 */     super.setVisible(visible);
/*     */     
/* 274 */     if (!visible) {
/* 275 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 280 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 281 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 284 */     this.lFlags.clear();
/* 285 */     this.lLoadedFlags_TagsIDs.clear();
/* 286 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_FormableCivs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */