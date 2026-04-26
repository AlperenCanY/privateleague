/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.WondersManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonWonderProvince;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RightWonders
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  36 */   public static long lTime = 0L;
/*  37 */   public static long lTime2 = 0L;
/*     */   
/*  39 */   public static int iSortID = 0;
/*     */   
/*  41 */   public static int iReligionID = -1;
/*     */   
/*     */   public InGame_RightWonders() {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     int paddingLeft = CFG.PADDING;
/*  47 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  49 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  51 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  53 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  54 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  56 */     int buttonYPadding = CFG.PADDING;
/*  57 */     int buttonY = 0;
/*  58 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  60 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  62 */     int r0W = ImageManager.getImage(Images.wonderFrame).getWidth() + CFG.PADDING * 2;
/*  63 */     int r1W = menuWidth - Images.boxTitleBORDERWIDTH - r0W;
/*     */     
/*  65 */     int r1W2 = menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 5 - ImageManager.getImage(Images.wonderFrame).getWidth();
/*     */     
/*  67 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  69 */     int popH = (ImageManager.getImage(Images.wonderFrame).getHeight() + CFG.PADDING * 4 - CFG.PADDING) / 2;
/*     */     
/*  71 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  77 */             if (InGame_RightWonders.iSortID == 0) {
/*  78 */               InGame_RightWonders.iSortID = 1;
/*     */             } else {
/*  80 */               InGame_RightWonders.iSortID = 0;
/*     */             } 
/*     */             
/*  83 */             Game.menuManager.rebuildInGame_RightWonders();
/*  84 */             InGame_RightWonders.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  89 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  90 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  92 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  93 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/*  94 */             nElements.add(new MenuElement_HoverElement(nData));
/*  95 */             nData.clear();
/*     */             
/*  97 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 100 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 101 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Province"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 107 */             if (InGame_RightWonders.iSortID == 2) {
/* 108 */               InGame_RightWonders.iSortID = 3;
/*     */             } else {
/* 110 */               InGame_RightWonders.iSortID = 2;
/*     */             } 
/*     */             
/* 113 */             Game.menuManager.rebuildInGame_RightWonders();
/* 114 */             InGame_RightWonders.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 119 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 120 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 122 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 123 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Province"), Colors.HOVER_GOLD));
/* 124 */             nElements.add(new MenuElement_HoverElement(nData));
/* 125 */             nData.clear();
/*     */             
/* 127 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 130 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 134 */     List<Integer> tWonders = new ArrayList<>();
/*     */     int i;
/* 136 */     for (i = 0; i < WondersManager.wondersSize; i++) {
/* 137 */       if (((WondersManager.Wonders)WondersManager.wonders.get(i)).ProvinceID >= 0) {
/* 138 */         tWonders.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/* 142 */     if (tWonders.size() > 0) {
/* 143 */       while (tWonders.size() > 0) {
/* 144 */         int toAddID = 0;
/*     */         
/* 146 */         if (iSortID == 0) {
/* 147 */           for (int o = 1; o < tWonders.size(); o++) {
/* 148 */             if (CFG.compareAlphabetic_TwoString(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).Name, ((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(o)).intValue())).Name)) {
/* 149 */               toAddID = o;
/*     */             }
/*     */           } 
/* 152 */         } else if (iSortID == 1) {
/* 153 */           for (int o = 1; o < tWonders.size(); o++) {
/* 154 */             if (CFG.compareAlphabetic_TwoString(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(o)).intValue())).Name, ((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).Name)) {
/* 155 */               toAddID = o;
/*     */             }
/*     */           } 
/* 158 */         } else if (iSortID == 2) {
/* 159 */           for (int o = 1; o < tWonders.size(); o++) {
/* 160 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).ProvinceID).getProvinceName(), Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(o)).intValue())).ProvinceID).getProvinceName())) {
/* 161 */               toAddID = o;
/*     */             }
/*     */           } 
/* 164 */         } else if (iSortID == 3) {
/* 165 */           for (int o = 1; o < tWonders.size(); o++) {
/* 166 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(o)).intValue())).ProvinceID).getProvinceName(), Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).ProvinceID).getProvinceName())) {
/* 167 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 172 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */         
/* 176 */         menuElements.add(new ButtonWonderProvince(buttonX, buttonY + CFG.PADDING * 2, ((Integer)tWonders.get(toAddID)).intValue(), ((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).ProvinceID)
/*     */             {
/*     */               public void buildElementHover() {
/* 179 */                 this.menuElementHover = getHoverWonder(this.iProvinceID, this.wonderID, false);
/*     */               }
/*     */ 
/*     */               
/*     */               public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 184 */                 oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 185 */                 Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 4, 1.0F);
/* 186 */                 oSB.setColor(Color.WHITE);
/*     */                 
/* 188 */                 super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 193 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 195 */                 Game.setActiveProvinceID(getCurrent());
/* 196 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 198 */                 if (Game.menuManager.getVisibleInGame_Wonder() && getCurrent() >= 0 && (Game.getProvince(getCurrent())).wonderID >= 0) {
/* 199 */                   InGame_Wonder.iProvinceID = getCurrent();
/* 200 */                   Game.menuManager.rebuildInGame_Wonder();
/* 201 */                   InGame_Wonder.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */             });
/* 205 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */         
/* 207 */         menuElements.add(new Text_StaticBG_ID(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).Name, CFG.FONT_BOLD_SMALL, CFG.PADDING * 2, buttonX, buttonY, r1W2, popH, ((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).ProvinceID)
/*     */             {
/*     */               protected Color getColor(boolean isActive) {
/* 210 */                 return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 215 */                 if (Game.iActiveProvince == getCurrent()) {
/* 216 */                   Game.menuManager.hideCourtCiv();
/* 217 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 219 */                   Game.setActiveProvinceID(getCurrent());
/* 220 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 221 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 224 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 226 */                   Game.setActiveProvinceID(getCurrent());
/* 227 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   
/* 229 */                   if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 230 */                     Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                   }
/*     */                 } 
/*     */                 
/* 234 */                 if (Game.menuManager.getVisibleInGame_Wonder() && getCurrent() >= 0 && (Game.getProvince(getCurrent())).wonderID >= 0) {
/* 235 */                   InGame_Wonder.iProvinceID = getCurrent();
/* 236 */                   Game.menuManager.rebuildInGame_Wonder();
/* 237 */                   InGame_Wonder.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */             });
/*     */ 
/*     */         
/* 243 */         menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).ProvinceID).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY + CFG.PADDING + popH, r1W2, popH, ((WondersManager.Wonders)WondersManager.wonders.get(((Integer)tWonders.get(toAddID)).intValue())).ProvinceID)
/*     */             {
/*     */               public void actionElement() {
/* 246 */                 if (Game.iActiveProvince == getCurrent()) {
/* 247 */                   Game.menuManager.hideCourtCiv();
/* 248 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 250 */                   Game.setActiveProvinceID(getCurrent());
/* 251 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 252 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 255 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 257 */                   Game.setActiveProvinceID(getCurrent());
/* 258 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   
/* 260 */                   if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 261 */                     Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                   }
/*     */                 } 
/*     */                 
/* 265 */                 if (Game.menuManager.getVisibleInGame_Wonder() && getCurrent() >= 0 && (Game.getProvince(getCurrent())).wonderID >= 0) {
/* 266 */                   InGame_Wonder.iProvinceID = getCurrent();
/* 267 */                   Game.menuManager.rebuildInGame_Wonder();
/* 268 */                   InGame_Wonder.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */             });
/*     */         
/* 273 */         buttonY += ImageManager.getImage(Images.wonderFrame).getHeight() + CFG.PADDING * 4 + CFG.PADDING;
/*     */         
/* 275 */         tWonders.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 279 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 280 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 283 */     buttonY = 0;
/*     */     int iSize;
/* 285 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 286 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 287 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 291 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 293 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 295 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("Wonders"), Game.lang.get("Total") + ": " + WondersManager.wondersSize, false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 298 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 300 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 301 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 306 */             return InGame_RightWonders.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 310 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 315 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 316 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 319 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 320 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 322 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 323 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 324 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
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
/*     */   public boolean getVisible() {
/* 340 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightWonders.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */