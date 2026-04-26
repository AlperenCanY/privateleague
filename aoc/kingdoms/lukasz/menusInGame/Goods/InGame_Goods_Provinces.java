/*     */ package aoc.kingdoms.lukasz.menusInGame.Goods;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Goods_Provinces
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*  39 */   public static int RESOURCE_ID = 0;
/*     */   
/*     */   public InGame_Goods_Provinces() {
/*  42 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  44 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  46 */     int menuWidth = ImageManager.getImage(Images.title928).getWidth();
/*     */     
/*  48 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  49 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  51 */     int buttonYPadding = CFG.PADDING * 2;
/*  52 */     int buttonY = 0;
/*     */     
/*  54 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  56 */     int buttonResH = ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */     
/*  58 */     int elementWidth = menuWidth - paddingLeft * 2 - CFG.PADDING * 6;
/*  59 */     int elementWidth2 = menuWidth - paddingLeft * 2;
/*     */     
/*  61 */     InGame_Goods.inGoods = false;
/*     */     
/*  63 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Name"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.3F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*  67 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  69 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Economy"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.175F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*  73 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  75 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("ProductionEfficiency"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.175F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*     */     
/*  80 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  82 */     menuElements.add(new Text_TitleBlueSort(true, false, Game.lang.get("Production"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.175F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*  86 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  88 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("MonthlyIncome"), -1, buttonX, buttonY, menuWidth - buttonX - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  95 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*  96 */     buttonX = paddingLeft;
/*     */     
/*  98 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 100 */     List<Integer> provinceID = new ArrayList<>();
/* 101 */     List<Float> production = new ArrayList<>();
/*     */     
/* 103 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 104 */       if (Game.getProvince(i).getResourceID() == RESOURCE_ID) {
/* 105 */         provinceID.add(Integer.valueOf(i));
/* 106 */         production.add(Float.valueOf(ResourcesManager.getProducedGoods(i)));
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     int tID = 1;
/*     */     
/* 112 */     while (production.size() > 0) {
/* 113 */       int toAddID = 0;
/*     */       
/* 115 */       for (int k = production.size() - 1; k > 0; k--) {
/* 116 */         if (((Float)production.get(toAddID)).floatValue() < ((Float)production.get(k)).floatValue()) {
/* 117 */           toAddID = k;
/*     */         }
/*     */       } 
/*     */       
/* 121 */       menuElements.add(new Text_StaticBG_ID_Flag("" + tID++ + ". " + Game.getProvince(((Integer)provinceID.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, (int)(elementWidth * 0.3F), buttonH, ((Integer)provinceID.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 124 */               if (Game.iActiveProvince == getCurrent()) {
/* 125 */                 Game.menuManager.setVisibleInGame_GoodsMarket(false);
/* 126 */                 Game.menuManager.setVisibleInGame_Goods(false);
/*     */                 
/* 128 */                 Game.setActiveProvinceID(getCurrent());
/* 129 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 130 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 133 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 135 */                 Game.setActiveProvinceID(getCurrent());
/* 136 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 142 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 145 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 147 */       menuElements.add(new Text_StaticBG_ID(CFG.getPrecision2(Game.getProvince(((Integer)provinceID.get(toAddID)).intValue()).getEconomyWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, (int)(elementWidth * 0.175F), buttonH, ((Integer)provinceID.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 150 */               Game.menuManager.rebuildInGame_Goods();
/* 151 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 152 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 157 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 158 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 160 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 161 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 162 */               nElements.add(new MenuElement_HoverElement(nData));
/* 163 */               nData.clear();
/*     */               
/* 165 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 168 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 170 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(ResourcesManager.getProductionEfficiency(((Integer)provinceID.get(toAddID)).intValue()) * 100.0F, 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, (int)(elementWidth * 0.175F), buttonH, ((Integer)provinceID.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 173 */               Game.menuManager.rebuildInGame_Goods();
/* 174 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 175 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 180 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 181 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 183 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 184 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 185 */               nElements.add(new MenuElement_HoverElement(nData));
/* 186 */               nData.clear();
/*     */               
/* 188 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 191 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 193 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(((Float)production.get(toAddID)).floatValue(), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, (int)(elementWidth * 0.175F), buttonH, ((Integer)provinceID.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 196 */               Game.menuManager.rebuildInGame_Goods();
/* 197 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 198 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 203 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 204 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 206 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 207 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 208 */               nElements.add(new MenuElement_HoverElement(nData));
/* 209 */               nData.clear();
/*     */               
/* 211 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 214 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 216 */       float fGold = (Game.getProvince(((Integer)provinceID.get(toAddID)).intValue())).fProvinceIncomeProduction;
/* 217 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, -1, buttonX, buttonY, (int)(elementWidth * 0.175F), buttonH, ((Integer)provinceID.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 220 */               Game.menuManager.rebuildInGame_Goods();
/* 221 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 222 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 227 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 228 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 230 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 231 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 232 */               nElements.add(new MenuElement_HoverElement(nData));
/* 233 */               nData.clear();
/*     */               
/* 235 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 240 */               if (isActive)
/* 241 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 242 */               if (getIsHovered()) {
/* 243 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */               }
/* 245 */               return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */             }
/*     */           });
/*     */       
/* 249 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 251 */       buttonX = paddingLeft;
/*     */       
/* 253 */       production.remove(toAddID);
/* 254 */       provinceID.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 258 */     buttonY = 0;
/*     */     
/* 260 */     for (int j = 0, iSize = menuElements.size(); j < iSize; j++) {
/* 261 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2) {
/* 262 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 266 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 268 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 270 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText("", Game.lang.get("Year") + ": " + Game_Calendar.currentYear, false, false, Images.title928)
/*     */         {
/*     */           public long getTime() {
/* 273 */             return InGame_Goods_Provinces.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 277 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 282 */     float fA = 1.0F;
/* 283 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.2F * fA));
/*     */     
/* 285 */     Images.pix.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 289 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.65F * fA));
/*     */     
/* 291 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 295 */     oSB.setColor(Color.WHITE);
/*     */     
/* 297 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 298 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop928, Images.insideBot928);
/*     */     
/* 300 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 301 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 302 */     oSB.setColor(Color.WHITE);
/*     */     
/* 304 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 309 */     super.updateLanguage();
/*     */     
/* 311 */     getTitle().setText(Game.lang.get("Provinces") + ": " + ((ResourcesManager.Resources)ResourcesManager.lResources.get(RESOURCE_ID)).Name);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 316 */     super.setVisible(visible);
/* 317 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 322 */     super.onHovered();
/* 323 */     Game.menuManager.setOrderOfMenu_InGameGoods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 328 */     super.actionCloseMenu();
/* 329 */     Game.menuManager.setVisibleInGame_Goods(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Goods\InGame_Goods_Provinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */