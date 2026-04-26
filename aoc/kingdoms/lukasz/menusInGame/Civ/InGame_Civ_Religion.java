/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_MapModes;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Civ_Religion
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*  41 */   public static long lTime2 = 0L;
/*     */   
/*  43 */   public static int iSortID = 2;
/*     */   
/*  45 */   public static int iReligionID = -1;
/*     */   
/*     */   public InGame_Civ_Religion() {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  52 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  54 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING * 2;
/*  58 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  59 */     int buttonY = buttonYPadding;
/*     */     
/*  61 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  63 */     int p0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.6F);
/*  64 */     int p1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/*     */     
/*  66 */     int p0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 3) * 0.6F);
/*  67 */     int p1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 3) * 0.4F);
/*     */     
/*  69 */     int religionH = CFG.BUTTON_HEIGHT;
/*     */     
/*  71 */     buttonY = CFG.PADDING;
/*  72 */     buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  74 */     menuElements.add(new ButtonReligion2(iReligionID, buttonX, buttonY, menuWidth - buttonX * 2, religionH)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElementPPM() {
/*  82 */             InGame_MapModes.actionReligion();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  87 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  88 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  90 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/*  91 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/*  92 */             nElements.add(new MenuElement_HoverElement(nData));
/*  93 */             nData.clear();
/*     */             
/*  95 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*  98 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 102 */     Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.RELIGION_CIVS, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT * 3, true)
/*     */       {
/*     */       
/*     */       };
/*     */ 
/*     */ 
/*     */     
/* 109 */     menuElements.add(graphVertical);
/* 110 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 112 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 114 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, p0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 120 */             if (InGame_Civ_Religion.iSortID == 0) {
/* 121 */               InGame_Civ_Religion.iSortID = 1;
/*     */             } else {
/* 123 */               InGame_Civ_Religion.iSortID = 0;
/*     */             } 
/*     */             
/* 126 */             Game.menuManager.rebuildInGame_Civ_Religion();
/* 127 */             InGame_Civ_Religion.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 132 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 133 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 135 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 136 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 137 */             nElements.add(new MenuElement_HoverElement(nData));
/* 138 */             nData.clear();
/*     */             
/* 140 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 143 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 144 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, p1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 150 */             if (InGame_Civ_Religion.iSortID == 2) {
/* 151 */               InGame_Civ_Religion.iSortID = 3;
/*     */             } else {
/* 153 */               InGame_Civ_Religion.iSortID = 2;
/*     */             } 
/*     */             
/* 156 */             Game.menuManager.rebuildInGame_Civ_Religion();
/* 157 */             InGame_Civ_Religion.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 162 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 163 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 166 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 167 */             nElements.add(new MenuElement_HoverElement(nData));
/* 168 */             nData.clear();
/*     */             
/* 170 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 173 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 175 */     List<Integer> tCivsID = new ArrayList<>();
/* 176 */     List<Long> tPop = new ArrayList<>();
/*     */     int i;
/* 178 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 179 */       tCivsID.add(Integer.valueOf(i));
/* 180 */       tPop.add(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 183 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 184 */       if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getReligion() == iReligionID) {
/* 185 */         tPop.set(Game.getProvince(i).getCivID(), Long.valueOf(((Long)tPop.get(Game.getProvince(i).getCivID())).longValue() + Game.getProvince(i).getPopulationTotal()));
/*     */       }
/*     */     } 
/*     */     
/* 189 */     for (i = tCivsID.size() - 1; i >= 0; i--) {
/* 190 */       if (((Long)tPop.get(i)).longValue() <= 0L) {
/* 191 */         tCivsID.remove(i);
/* 192 */         tPop.remove(i);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 197 */     if (tCivsID.size() > 0) {
/* 198 */       while (tCivsID.size() > 0) {
/* 199 */         int toAddID = 0;
/*     */         
/* 201 */         if (iSortID == 0) {
/* 202 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 203 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName())) {
/* 204 */               toAddID = o;
/*     */             }
/*     */           } 
/* 207 */         } else if (iSortID == 1) {
/* 208 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 209 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName())) {
/* 210 */               toAddID = o;
/*     */             }
/*     */           } 
/* 213 */         } else if (iSortID == 2) {
/* 214 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 215 */             if (((Long)tPop.get(toAddID)).longValue() < ((Long)tPop.get(o)).longValue()) {
/* 216 */               toAddID = o;
/*     */             }
/*     */           } 
/* 219 */         } else if (iSortID == 3) {
/* 220 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 221 */             if (((Long)tPop.get(toAddID)).longValue() > ((Long)tPop.get(o)).longValue()) {
/* 222 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 227 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */         
/* 230 */         menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, p0W2, buttonH, ((Integer)tCivsID.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 233 */                 if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 234 */                   if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 235 */                     Game.menuManager.rebuildInGame_Civ();
/*     */                   } else {
/*     */                     
/* 238 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                     
/* 240 */                     Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 241 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     
/* 243 */                     if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 244 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 252 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 253 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 255 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), (Game.religionManager.getReligion(Game.getCiv(getCurrent()).getReligionID())).Name));
/* 256 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 257 */                 nData.clear();
/*     */                 
/* 259 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 260 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 261 */                 nData.clear();
/*     */                 
/* 263 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 266 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 268 */         menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPop.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, p1W2, buttonH)
/*     */             {
/*     */               public void buildElementHover() {
/* 271 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 272 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 274 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 275 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 276 */                 nData.clear();
/*     */                 
/* 278 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 281 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */         
/* 284 */         tCivsID.remove(toAddID);
/* 285 */         tPop.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 289 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH + CFG.PADDING * 2, CFG.BUTTON_HEIGHT2));
/* 290 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 296 */     buttonY = 0;
/*     */     int iSize;
/* 298 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 299 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 300 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 304 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 306 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 308 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Religion"), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 311 */             return InGame_Civ.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 316 */             return InGame_Civ_Religion.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 323 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 324 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 327 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 328 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 329 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 331 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 336 */     super.setVisible(visible);
/* 337 */     lTime = CFG.currentTimeMillis;
/* 338 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 343 */     super.actionCloseMenu();
/* 344 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_Religion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */