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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology2;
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
/*     */ public class InGame_Civ_Government
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*  41 */   public static long lTime2 = 0L;
/*     */   
/*  43 */   public static int iSortID = 2;
/*     */   
/*  45 */   public static int iGovID = -1;
/*     */   
/*     */   public InGame_Civ_Government() {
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
/*  74 */     menuElements.add(new ButtonIdeology2(iGovID, buttonX, buttonY, menuWidth - buttonX * 2, religionH)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElementPPM() {
/*  82 */             InGame_MapModes.actionGovernment();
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
/* 102 */     Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.GOVERNMENTS_CIVS, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT * 3, true)
/*     */       {
/*     */       
/*     */       };
/*     */ 
/*     */     
/* 108 */     menuElements.add(graphVertical);
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 111 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 113 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, p0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 119 */             if (InGame_Civ_Government.iSortID == 0) {
/* 120 */               InGame_Civ_Government.iSortID = 1;
/*     */             } else {
/* 122 */               InGame_Civ_Government.iSortID = 0;
/*     */             } 
/*     */             
/* 125 */             Game.menuManager.rebuildInGame_Civ_Government();
/* 126 */             InGame_Civ_Government.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 131 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 132 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 134 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 135 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 136 */             nElements.add(new MenuElement_HoverElement(nData));
/* 137 */             nData.clear();
/*     */             
/* 139 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 142 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 143 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, p1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 149 */             if (InGame_Civ_Government.iSortID == 2) {
/* 150 */               InGame_Civ_Government.iSortID = 3;
/*     */             } else {
/* 152 */               InGame_Civ_Government.iSortID = 2;
/*     */             } 
/*     */             
/* 155 */             Game.menuManager.rebuildInGame_Civ_Government();
/* 156 */             InGame_Civ_Government.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 161 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 162 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 164 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 166 */             nElements.add(new MenuElement_HoverElement(nData));
/* 167 */             nData.clear();
/*     */             
/* 169 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 172 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 174 */     List<Integer> tCivsID = new ArrayList<>();
/* 175 */     List<Long> tPop = new ArrayList<>();
/*     */     int i;
/* 177 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 178 */       tCivsID.add(Integer.valueOf(i));
/*     */       
/* 180 */       if (Game.getCiv(i).getIdeologyID() == iGovID) {
/* 181 */         tPop.add(Long.valueOf(Game.getCiv(i).getPopulationTotal()));
/*     */       } else {
/*     */         
/* 184 */         tPop.add(Long.valueOf(0L));
/*     */       } 
/*     */     } 
/*     */     
/* 188 */     for (i = tCivsID.size() - 1; i >= 0; i--) {
/* 189 */       if (((Long)tPop.get(i)).longValue() <= 0L) {
/* 190 */         tCivsID.remove(i);
/* 191 */         tPop.remove(i);
/*     */       } 
/*     */     } 
/*     */     
/* 195 */     if (tCivsID.size() > 0) {
/* 196 */       while (tCivsID.size() > 0) {
/* 197 */         int toAddID = 0;
/*     */         
/* 199 */         if (iSortID == 0) {
/* 200 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 201 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName())) {
/* 202 */               toAddID = o;
/*     */             }
/*     */           } 
/* 205 */         } else if (iSortID == 1) {
/* 206 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 207 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName())) {
/* 208 */               toAddID = o;
/*     */             }
/*     */           } 
/* 211 */         } else if (iSortID == 2) {
/* 212 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 213 */             if (((Long)tPop.get(toAddID)).longValue() < ((Long)tPop.get(o)).longValue()) {
/* 214 */               toAddID = o;
/*     */             }
/*     */           } 
/* 217 */         } else if (iSortID == 3) {
/* 218 */           for (int o = 1; o < tCivsID.size(); o++) {
/* 219 */             if (((Long)tPop.get(toAddID)).longValue() > ((Long)tPop.get(o)).longValue()) {
/* 220 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 225 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */         
/* 228 */         menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, p0W2, buttonH, ((Integer)tCivsID.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 231 */                 if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 232 */                   if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 233 */                     Game.menuManager.rebuildInGame_Civ();
/*     */                   } else {
/*     */                     
/* 236 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                     
/* 238 */                     Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 239 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     
/* 241 */                     if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 242 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 250 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 251 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 253 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), (Game.ideologiesManager.getIdeology(Game.getCiv(getCurrent()).getIdeologyID())).Name));
/* 254 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 255 */                 nData.clear();
/*     */                 
/* 257 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 258 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 259 */                 nData.clear();
/*     */                 
/* 261 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 264 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 266 */         menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPop.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, p1W2, buttonH)
/*     */             {
/*     */               public void buildElementHover() {
/* 269 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 270 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 272 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 273 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 274 */                 nData.clear();
/*     */                 
/* 276 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 279 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */         
/* 282 */         tCivsID.remove(toAddID);
/* 283 */         tPop.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 287 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH + CFG.PADDING * 2, CFG.BUTTON_HEIGHT2));
/* 288 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 293 */     buttonY = 0;
/*     */     int iSize;
/* 295 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 296 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 297 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 301 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 303 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 305 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Government"), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 308 */             return InGame_Civ.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 313 */             return InGame_Civ_Government.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 320 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 321 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 324 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 325 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 326 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 328 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 333 */     super.setVisible(visible);
/* 334 */     lTime = CFG.currentTimeMillis;
/* 335 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 340 */     super.actionCloseMenu();
/* 341 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_Government.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */