/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RightGoodsProvinces
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  38 */   public static long lTime = 0L;
/*  39 */   public static long lTime2 = 0L;
/*     */   
/*  41 */   public static int iSortID = 2;
/*     */   
/*     */   public InGame_RightGoodsProvinces() {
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
/*  62 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.5F);
/*  63 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*  64 */     int r2W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*     */     
/*  66 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.5F);
/*  67 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*  68 */     int r2W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*     */     
/*  70 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  72 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  78 */             if (InGame_RightGoodsProvinces.iSortID == 0) {
/*  79 */               InGame_RightGoodsProvinces.iSortID = 1;
/*     */             } else {
/*  81 */               InGame_RightGoodsProvinces.iSortID = 0;
/*     */             } 
/*     */             
/*  84 */             Game.menuManager.rebuildInGame_RightGoodsProvinces();
/*  85 */             InGame_RightGoodsProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  90 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  91 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  93 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  94 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/*  95 */             nElements.add(new MenuElement_HoverElement(nData));
/*  96 */             nData.clear();
/*     */             
/*  98 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 101 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 102 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Production"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 108 */             if (InGame_RightGoodsProvinces.iSortID == 2) {
/* 109 */               InGame_RightGoodsProvinces.iSortID = 3;
/*     */             } else {
/* 111 */               InGame_RightGoodsProvinces.iSortID = 2;
/*     */             } 
/*     */             
/* 114 */             Game.menuManager.rebuildInGame_RightGoodsProvinces();
/* 115 */             InGame_RightGoodsProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 120 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 121 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 123 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 124 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Production"), Colors.HOVER_GOLD));
/* 125 */             nElements.add(new MenuElement_HoverElement(nData));
/* 126 */             nData.clear();
/*     */             
/* 128 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 131 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 132 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Income"), -1, buttonX, buttonY, r2W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 138 */             if (InGame_RightGoodsProvinces.iSortID == 4) {
/* 139 */               InGame_RightGoodsProvinces.iSortID = 5;
/*     */             } else {
/* 141 */               InGame_RightGoodsProvinces.iSortID = 4;
/*     */             } 
/*     */             
/* 144 */             Game.menuManager.rebuildInGame_RightGoodsProvinces();
/* 145 */             InGame_RightGoodsProvinces.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 150 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 151 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 153 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 154 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeProduction"), Colors.HOVER_GOLD));
/* 155 */             nElements.add(new MenuElement_HoverElement(nData));
/* 156 */             nData.clear();
/*     */             
/* 158 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 161 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 163 */     int tNumOfProvinces = 0;
/*     */     
/*     */     try {
/* 166 */       List<Integer> tProvinces = new ArrayList<>();
/* 167 */       List<Float> tProduction = new ArrayList<>();
/* 168 */       List<Float> tIncome = new ArrayList<>();
/*     */       
/* 170 */       for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 171 */         if (Game.getProvince(j).getResourceID() == InGame_RightGoods.iActiveResID) {
/* 172 */           tProvinces.add(Integer.valueOf(j));
/* 173 */           tProduction.add(Float.valueOf(ResourcesManager.getProducedGoods(j)));
/* 174 */           tIncome.add(Float.valueOf(ResourcesManager.getMonthlyIncome(j)));
/* 175 */           tNumOfProvinces++;
/*     */         } 
/*     */       } 
/*     */       
/* 179 */       int tID = 1;
/*     */       
/* 181 */       while (tProvinces.size() > 0) {
/* 182 */         int toAddID = 0;
/*     */         
/* 184 */         if (iSortID == 0) {
/* 185 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 186 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 187 */               toAddID = o;
/*     */             }
/*     */           } 
/* 190 */         } else if (iSortID == 1) {
/* 191 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 192 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 193 */               toAddID = o;
/*     */             }
/*     */           } 
/* 196 */         } else if (iSortID == 2) {
/* 197 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 198 */             if (((Float)tProduction.get(toAddID)).floatValue() < ((Float)tProduction.get(o)).floatValue()) {
/* 199 */               toAddID = o;
/*     */             }
/*     */           } 
/* 202 */         } else if (iSortID == 3) {
/* 203 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 204 */             if (((Float)tProduction.get(toAddID)).floatValue() > ((Float)tProduction.get(o)).floatValue()) {
/* 205 */               toAddID = o;
/*     */             }
/*     */           } 
/* 208 */         } else if (iSortID == 4) {
/* 209 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 210 */             if (((Float)tIncome.get(toAddID)).floatValue() < ((Float)tIncome.get(o)).floatValue()) {
/* 211 */               toAddID = o;
/*     */             }
/*     */           } 
/* 214 */         } else if (iSortID == 5) {
/* 215 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 216 */             if (((Float)tIncome.get(toAddID)).floatValue() > ((Float)tIncome.get(o)).floatValue()) {
/* 217 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 222 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */         
/* 225 */         menuElements.add(new Text_StaticBG_ID_Flag("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 228 */                 if (Game.iActiveProvince == getCurrent()) {
/* 229 */                   Game.menuManager.hideCourtCiv();
/* 230 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 232 */                   Game.setActiveProvinceID(getCurrent());
/* 233 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 234 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 237 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 239 */                   Game.setActiveProvinceID(getCurrent());
/* 240 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   
/* 242 */                   if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 243 */                     Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                   }
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 250 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */               }
/*     */             });
/* 253 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 255 */         menuElements.add(new Text_StaticBG("" + CFG.getPrecision2(((Float)tProduction.get(toAddID)).floatValue(), (((Float)tProduction.get(toAddID)).floatValue() < 1.0F) ? 100 : 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH)
/*     */             {
/*     */               public void actionElement() {
/* 258 */                 Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/* 259 */                 Game.gameActiveProvince.resetLastActiveProvince();
/* 260 */                 Game.setActiveProvinceID(-1);
/*     */                 
/* 262 */                 InGame_RightGoods.iActiveResID = -1;
/* 263 */                 Game.menuManager.rebuildInGame_RightGoods();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 268 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 269 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 271 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Resources"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 272 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 273 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 274 */                 nData.clear();
/*     */                 
/* 276 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Production") + ": ", getText(), InGame_RightGoods.iActiveResID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 277 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 278 */                 nData.clear();
/*     */                 
/* 280 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 283 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 285 */         menuElements.add(new Text_StaticBG("" + CFG.getPrecision2(((Float)tIncome.get(toAddID)).floatValue(), (((Float)tIncome.get(toAddID)).floatValue() < 1.0F) ? 100 : 10), CFG.FONT_BOLD_SMALL, -1, buttonX, buttonY, r2W2, buttonH)
/*     */             {
/*     */               protected Color getColor(boolean isActive) {
/* 288 */                 if (isActive)
/* 289 */                   return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 290 */                 if (getIsHovered()) {
/* 291 */                   return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */                 }
/* 293 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 298 */                 Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/* 299 */                 Game.gameActiveProvince.resetLastActiveProvince();
/* 300 */                 Game.setActiveProvinceID(-1);
/*     */                 
/* 302 */                 InGame_RightGoods.iActiveResID = -1;
/* 303 */                 Game.menuManager.rebuildInGame_RightGoods();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 308 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 309 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 311 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Resources"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 312 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 313 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 314 */                 nData.clear();
/*     */                 
/* 316 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", getText(), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 317 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 318 */                 nData.clear();
/*     */                 
/* 320 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 323 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 325 */         tProduction.remove(toAddID);
/* 326 */         tProvinces.remove(toAddID);
/* 327 */         tIncome.remove(toAddID);
/*     */       } 
/* 329 */     } catch (Exception ex) {
/* 330 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 333 */     buttonY = 0;
/*     */     
/* 335 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 336 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 337 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 341 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 343 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 345 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(ResourcesManager.getResourceName(InGame_RightGoods.iActiveResID), Game.lang.get("Provinces") + ": " + tNumOfProvinces, false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 348 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 350 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 351 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 356 */             return InGame_RightGoodsProvinces.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 360 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 365 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 366 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 369 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 370 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 372 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 373 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 374 */     oSB.setColor(Color.WHITE);
/*     */     
/* 376 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 381 */     super.setVisible(visible);
/* 382 */     lTime = CFG.currentTimeMillis;
/* 383 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 388 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightGoodsProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */