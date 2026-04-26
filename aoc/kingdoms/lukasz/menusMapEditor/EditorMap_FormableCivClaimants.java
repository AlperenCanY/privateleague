/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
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
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCivilizations;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class EditorMap_FormableCivClaimants
/*     */   extends Menu
/*     */ {
/*  39 */   private String sCivsTag = "";
/*  40 */   private List<String> lCivsTags = null;
/*     */   
/*  42 */   private List<Image> lFlags = new ArrayList<>();
/*  43 */   private List<Integer> lLoadedFlags_TagsIDs = new ArrayList<>();
/*     */   
/*     */   public EditorMap_FormableCivClaimants() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = CFG.PADDING * 2;
/*  49 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  51 */     int menuX = CFG.GAME_WIDTH - CFG.LEFT_MENU_WIDTH - CFG.PADDING * 4;
/*  52 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 6;
/*     */     
/*  54 */     int buttonYPadding = CFG.PADDING * 2;
/*  55 */     int buttonY = buttonYPadding;
/*     */     
/*  57 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  59 */     this.lCivsTags = new ArrayList<>();
/*     */     
/*  61 */     ScenarioCivilizations.listOfAllCivs = true;
/*     */     
/*  63 */     menuElements.add(new ButtonMain(Game.lang.get("AddCivilization"), 1, -1, paddingLeft, buttonYPadding, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  66 */             EditorMap_CivSelect.selectMode = EditorMap_CivSelect.SelectMode.FORMABLE_CLAIMANT;
/*  67 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_CIV_SELECT);
/*     */           }
/*     */         });
/*  70 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  72 */     List<String> lTempNames = new ArrayList<>();
/*  73 */     List<String> lTempTags = new ArrayList<>();
/*     */ 
/*     */     
/*  76 */     for (int i = 0, iSize = FormableCivManager.activeFormableCiv.getClaimantsSize(); i < iSize; i++) {
/*  77 */       lTempNames.add(Game.lang.getCiv(FormableCivManager.activeFormableCiv.ClaimantsTag.get(i)));
/*  78 */       lTempTags.add(FormableCivManager.activeFormableCiv.ClaimantsTag.get(i));
/*     */     } 
/*     */     
/*     */     try {
/*  82 */       while (lTempNames.size() > 0) {
/*  83 */         int toAddID = 0;
/*     */         
/*  85 */         for (int j = 1; j < lTempNames.size(); j++) {
/*  86 */           if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(j))) {
/*  87 */             toAddID = j;
/*     */           }
/*     */         } 
/*     */         
/*  91 */         menuElements.add(new ButtonMain(Game.lang.getCiv(lTempTags.get(toAddID)) + " [" + (String)lTempTags.get(toAddID) + "]", 1, CFG.PADDING * 6 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */             {
/*     */               public void buildElementHover() {
/*     */                 try {
/*  95 */                   String tTag = getText().substring(getText().indexOf("[") + 1, getText().indexOf("]"));
/*     */                   
/*  97 */                   Game.LoadCivilizationData nCivs = Game.loadCivilization(tTag);
/*     */                   
/*  99 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 100 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 102 */                   nData.add(new MenuElement_HoverElement_Type_ColorTitle(new Color(nCivs.iR / 255.0F, nCivs.iG / 255.0F, nCivs.iB / 255.0F, 1.0F), CFG.FONT_BOLD_SMALL, CFG.PADDING));
/* 103 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.getCiv(nCivs.Tag), Colors.HOVER_TITLE));
/* 104 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 105 */                   nData.clear();
/*     */                   
/* 107 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 108 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 109 */                   nData.clear();
/*     */                   
/* 111 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RemoveCivilization"), CFG.FONT_BOLD_SMALL));
/* 112 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 113 */                   nData.clear();
/*     */                   
/* 115 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */ 
/*     */                   
/*     */                   return;
/* 119 */                 } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */ 
/*     */ 
/*     */                   
/* 123 */                   super.buildElementHover();
/*     */                   return;
/*     */                 }  } });
/* 126 */         menuElements.add(new ButtonMain("", 1, CFG.PADDING * 2, paddingLeft + CFG.LEFT_MENU_WIDTH - paddingLeft * 2 - CFG.BUTTON_HEIGHT, buttonY, CFG.BUTTON_HEIGHT, true)
/*     */             {
/*     */               protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 129 */                 ImageManager.getImage(Images.wiki).draw(oSB, iTranslateX + getPosX() + getWidth() / 2 - ImageManager.getImage(Images.wiki).getWidth() / 2, iTranslateY + getPosY() + getHeight() / 2 - ImageManager.getImage(Images.wiki).getHeight() / 2);
/*     */               }
/*     */             });
/*     */         
/* 133 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */         
/* 135 */         this.lCivsTags.add(lTempTags.get(toAddID));
/*     */         
/* 137 */         lTempNames.remove(toAddID);
/* 138 */         lTempTags.remove(toAddID);
/*     */       } 
/* 140 */     } catch (Exception ex) {
/* 141 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 146 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, false), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - titleHeight - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - CFG.TEXT_HEIGHT - CFG.PADDING * 7), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 152 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 153 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 158 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 159 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 160 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 163 */       if (ScenarioCivilizations.listOfAllCivs) {
/* 164 */         for (int i = 1; i < getMenuElementsSize(); i += 2) {
/* 165 */           if (getMenuElement(i).getIsInView()) {
/* 166 */             ((Image)this.lFlags.get(getFlagID((i - 1) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 167 */             ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 172 */         for (int i = 0; i < getMenuElementsSize(); i++) {
/* 173 */           if (getMenuElement(i).getIsInView()) {
/* 174 */             ((Image)this.lFlags.get(getFlagID(i))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 175 */             ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */           } 
/*     */         } 
/*     */       } 
/* 179 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 181 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 185 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 192 */     super.updateLanguage();
/*     */     
/* 194 */     getTitle().setText(Game.lang.get("Claimants") + " [" + this.lCivsTags.size() + "]");
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 199 */     if (nMenuElementID == 0) {
/* 200 */       super.actionElement(nMenuElementID);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 205 */     else if (nMenuElementID % 2 == 1) {
/* 206 */       FormableCivManager.activeFormableCiv.removeClaimant(this.lCivsTags.get((nMenuElementID - 1) / 2));
/* 207 */       Game.menuManager.setViewIDWithoutAnimation(View.EDITOR_MAPS_EDIT_FORMABLE_CIV);
/*     */     } else {
/*     */       
/* 210 */       String tempCivTag = this.lCivsTags.get((nMenuElementID - 1) / 2);
/*     */       
/*     */       try {
/* 213 */         Game.LoadCivilizationData nCiv = Game.loadCivilization(tempCivTag);
/*     */         
/* 215 */         Dialog.GO_TO_LINK = "https://en.wikipedia.org/wiki/" + nCiv.Wiki;
/* 216 */         Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/* 217 */       } catch (GdxRuntimeException ex) {
/* 218 */         Game.menuManager.addToast_Error(Game.lang.get("NoData"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 228 */     super.updateMenuElements_IsInView();
/*     */     
/* 230 */     if (ScenarioCivilizations.listOfAllCivs) {
/* 231 */       int tempRandomButton = 1;
/*     */ 
/*     */       
/* 234 */       for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 235 */         int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */         
/* 237 */         if (getMenuElement(i).getIsInView()) {
/* 238 */           if (tempTagID < 0) {
/* 239 */             loadFlag((i - tempRandomButton) / 2);
/*     */           
/*     */           }
/*     */         }
/* 243 */         else if (tempTagID >= 0) {
/* 244 */           ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 245 */           this.lFlags.set(tempTagID, null);
/* 246 */           this.lFlags.remove(tempTagID);
/* 247 */           this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 255 */       for (int i = 0; i < getMenuElementsSize(); i++) {
/* 256 */         int tempTagID = getIsLoaded(this.lCivsTags.get(i));
/*     */         
/* 258 */         if (getMenuElement(i).getIsInView()) {
/* 259 */           if (tempTagID < 0) {
/* 260 */             loadFlag(i);
/*     */           
/*     */           }
/*     */         }
/* 264 */         else if (tempTagID >= 0) {
/* 265 */           ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 266 */           this.lFlags.set(tempTagID, null);
/* 267 */           this.lFlags.remove(tempTagID);
/* 268 */           this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 276 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 277 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 278 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 282 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 286 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 287 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 288 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 292 */     return 0;
/*     */   }
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/*     */       try {
/*     */         try {
/* 299 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 300 */         } catch (GdxRuntimeException e) {
/* 301 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/* 303 */       } catch (GdxRuntimeException ex) {
/*     */         try {
/* 305 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 306 */         } catch (GdxRuntimeException e) {
/* 307 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/*     */       } 
/* 310 */     } catch (GdxRuntimeException e) {
/* 311 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/* 313 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 319 */     super.setVisible(visible);
/*     */     
/* 321 */     if (!visible) {
/* 322 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 327 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 328 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 331 */     this.lFlags.clear();
/* 332 */     this.lLoadedFlags_TagsIDs.clear();
/* 333 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_FormableCivClaimants.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */