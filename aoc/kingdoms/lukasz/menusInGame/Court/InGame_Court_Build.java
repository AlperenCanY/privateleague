/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_ActiveBuilding;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc3;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_BuildingSlots;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_Destroy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Court_Build
/*     */   extends Menu
/*     */ {
/*  58 */   public static int iSortID = 0;
/*     */   
/*     */   public InGame_Court_Build() {
/*  61 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  63 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  65 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  68 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  69 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  71 */     int buttonYPadding = CFG.PADDING;
/*  72 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  73 */     int buttonY = buttonYPadding;
/*     */     
/*  75 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  76 */     int tW0 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.8F);
/*  77 */     int tW1 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.2F);
/*     */     
/*  79 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.35F);
/*  80 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*  81 */     int r0W3 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*  82 */     int r0W4 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
/*     */     
/*  84 */     int r1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.35F);
/*  85 */     int r1W2 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/*  86 */     int r1W3 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/*  87 */     int r1W4 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.25F);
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
/* 100 */     int tNum = 0;
/* 101 */     int tPossible = 0;
/*     */     
/* 103 */     for (int k = 0; k < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); k++) {
/*     */       try {
/* 105 */         if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(k)).isOccupied() && (
/* 106 */           !((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired || 
/* 107 */           Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(k)).getLevelOfPort() >= 0)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 113 */           if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(k)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 114 */             tNum++;
/*     */           }
/*     */           
/* 117 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource == Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(k)).getResourceID()) {
/* 118 */             tPossible++;
/*     */           }
/*     */         } 
/* 121 */       } catch (Exception ex) {
/* 122 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/* 126 */     menuElements.add(new ButtonBuilding_Special(true, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY(), paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, "" + tNum + " / " + tPossible, (tNum > 0 && tNum == tPossible))
/*     */         {
/*     */           public void actionElement() {
/* 129 */             Game.menuManager.rebuildInGame_Buildings2_Back();
/* 130 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/* 132 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 137 */             this.menuElementHover = ButtonBuilding.getHoverBuilding(this.building, this.buildingID, true);
/*     */           }
/*     */         });
/* 140 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 142 */     if (!Game.lang.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).NameDesc[InGame_Court_Buildings2.oBuildingID.getPosY()]).equals(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).NameDesc[InGame_Court_Buildings2.oBuildingID.getPosY()])) {
/* 143 */       menuElements.add(new Text_Desc2_Special(Game.lang.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).NameDesc[InGame_Court_Buildings2.oBuildingID.getPosY()]), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*     */           {
/*     */             public void actionElement() {
/* 146 */               Game.menuManager.rebuildInGame_Buildings2_Back();
/* 147 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */               
/* 149 */               InGame_Court.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 154 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 155 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 157 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 158 */               nElements.add(new MenuElement_HoverElement(nData));
/* 159 */               nData.clear();
/*     */               
/* 161 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 164 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 168 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints != null) {
/* 169 */       int tempY = buttonY;
/* 170 */       buttonY += CFG.PADDING;
/*     */       
/* 172 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CapitalCity") + ": " + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital, paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, CFG.FONT_REGULAR_SMALL)
/*     */           {
/*     */             public void actionElement() {
/* 175 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 176 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*     */               
/*     */               }
/* 179 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 180 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 182 */                 Game.menuManager.rebuildInGame_UpgradeCapital();
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 189 */               this.menuElementHover = InGame_Court_Government.getHoverCapitalCity(true, Game.player.iCivID);
/*     */             }
/*     */           });
/* 192 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 194 */       menuElements.add(new Text_Desc3(Game.lang.get("ResearchPerMonth") + ": +" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, 100) + " / " + CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, CFG.FONT_REGULAR_SMALL)
/*     */           {
/*     */             public void actionElement() {
/* 197 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 198 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*     */               
/*     */               }
/* 201 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 202 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 204 */                 Game.menuManager.rebuildInGame_UpgradeCapital();
/*     */               } 
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 211 */               if ((Game.getCiv(Game.player.iCivID)).fResearchPerMonth >= TechnologyTree.getMaxResearch(Game.player.iCivID)) {
/* 212 */                 return Colors.HOVER_NEGATIVE;
/*     */               }
/*     */               
/* 215 */               return super.getColor(isActive);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 220 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 221 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 223 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyChange") + ": ", "+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, 100) + " / " + CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 224 */               nElements.add(new MenuElement_HoverElement(nData));
/* 225 */               nData.clear();
/*     */               
/* 227 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumResearch") + ": ", CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 228 */               nElements.add(new MenuElement_HoverElement(nData));
/* 229 */               nData.clear();
/*     */               
/* 231 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 232 */               nElements.add(new MenuElement_HoverElement(nData));
/* 233 */               nData.clear();
/*     */               
/* 235 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("MaximumResearch") + " = " + CFG.getPrecision2(GameValues.research.MAX_RESEARCH_BASE, 100) + " + " + Game.lang.get("Capital") + ", " + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.research.MAX_RESEARCH_PER_GROWTH_RATE_IN_CAPITAL, 100) + " + " + Game.lang.get("CapitalCity") + ", " + Game.lang.get("Level") + " * " + CFG.getPrecision2(GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 236 */               nElements.add(new MenuElement_HoverElement(nData));
/* 237 */               nData.clear();
/*     */               
/* 239 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 240 */               nElements.add(new MenuElement_HoverElement(nData));
/* 241 */               nData.clear();
/*     */               
/* 243 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CapitalCity") + ": ", Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 244 */               nElements.add(new MenuElement_HoverElement(nData));
/* 245 */               nData.clear();
/*     */               
/* 247 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 250 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 251 */       tempY = buttonY - tempY;
/* 252 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/* 253 */       buttonY += buttonYPadding;
/*     */     } 
/*     */ 
/*     */     
/* 257 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 263 */             if (InGame_Court_Build.iSortID == 0) {
/* 264 */               InGame_Court_Build.iSortID = 1;
/*     */             } else {
/* 266 */               InGame_Court_Build.iSortID = 0;
/*     */             } 
/*     */             
/* 269 */             Game.menuManager.rebuildInGame_Build();
/* 270 */             Game.menuManager.setVisibleInGame_Court(true);
/* 271 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 276 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 277 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 279 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 280 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 281 */             nElements.add(new MenuElement_HoverElement(nData));
/* 282 */             nData.clear();
/*     */             
/* 284 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 287 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 288 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r0W2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 294 */             if (InGame_Court_Build.iSortID == 2) {
/* 295 */               InGame_Court_Build.iSortID = 3;
/*     */             } else {
/* 297 */               InGame_Court_Build.iSortID = 2;
/*     */             } 
/*     */             
/* 300 */             Game.menuManager.rebuildInGame_Build();
/* 301 */             Game.menuManager.setVisibleInGame_Court(true);
/* 302 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 307 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 308 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 310 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 311 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 312 */             nElements.add(new MenuElement_HoverElement(nData));
/* 313 */             nData.clear();
/*     */             
/* 315 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 318 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 319 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("BuildingSlots"), -1, buttonX, buttonY, r0W3, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 325 */             if (InGame_Court_Build.iSortID == 4) {
/* 326 */               InGame_Court_Build.iSortID = 5;
/*     */             } else {
/* 328 */               InGame_Court_Build.iSortID = 4;
/*     */             } 
/*     */             
/* 331 */             Game.menuManager.rebuildInGame_Build();
/* 332 */             Game.menuManager.setVisibleInGame_Court(true);
/* 333 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 338 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 339 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 341 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 342 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BuildingSlots"), Colors.HOVER_GOLD));
/* 343 */             nElements.add(new MenuElement_HoverElement(nData));
/* 344 */             nData.clear();
/*     */             
/* 346 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 350 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 351 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r0W4, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 357 */             if (InGame_Court_Build.iSortID == 6) {
/* 358 */               InGame_Court_Build.iSortID = 7;
/*     */             } else {
/* 360 */               InGame_Court_Build.iSortID = 6;
/*     */             } 
/*     */             
/* 363 */             Game.menuManager.rebuildInGame_Build();
/* 364 */             Game.menuManager.setVisibleInGame_Court(true);
/* 365 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 370 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 371 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 373 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 374 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 375 */             nElements.add(new MenuElement_HoverElement(nData));
/* 376 */             nData.clear();
/*     */             
/* 378 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 382 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 383 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/*     */     try {
/* 386 */       for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 387 */         if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && 
/* 388 */           !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()) && (
/* 389 */           ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource == Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getResourceID()) && (
/* 390 */           !((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired || 
/* 391 */           Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getLevelOfPort() >= 0))
/*     */         {
/*     */ 
/*     */ 
/*     */           
/* 396 */           tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 402 */       if (tProvinces.size() > 0) {
/* 403 */         while (tProvinces.size() > 0) {
/* 404 */           int toAddID = 0;
/*     */           
/* 406 */           if (iSortID == 0) {
/* 407 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 408 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 409 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 413 */           } else if (iSortID == 1) {
/* 414 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 415 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 416 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 420 */           } else if (iSortID == 2) {
/* 421 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 422 */               if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 423 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 427 */           } else if (iSortID == 3) {
/* 428 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 429 */               if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()) {
/* 430 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 434 */           } else if (iSortID == 4) {
/* 435 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 436 */               if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).iBuildingsLimit > (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iBuildingsLimit) {
/* 437 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 441 */           } else if (iSortID == 5) {
/* 442 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 443 */               if ((Game.getProvince(((Integer)tProvinces.get(o)).intValue())).iBuildingsLimit < (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iBuildingsLimit) {
/* 444 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 448 */           } else if (iSortID == 6) {
/* 449 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 450 */               if (Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(o)).intValue())) {
/* 451 */                 toAddID = o;
/*     */               }
/*     */             }
/*     */           
/* 455 */           } else if (iSortID == 7) {
/* 456 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 457 */               if (Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getIncreaseTaxEfficiencyCost(((Integer)tProvinces.get(o)).intValue())) {
/* 458 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 463 */           buttonX = paddingLeft;
/*     */           
/* 465 */           menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 468 */                   if (Game.iActiveProvince == getCurrent()) {
/* 469 */                     Game.menuManager.hideCourtCiv();
/* 470 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 472 */                     Game.setActiveProvinceID(getCurrent());
/* 473 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 474 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 477 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 479 */                     Game.setActiveProvinceID(getCurrent());
/* 480 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 486 */                   this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */                 }
/*     */               });
/* 489 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */           
/* 492 */           menuElements.add(new Text_StaticBG_ID("" + CFG.getShortNumber(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 495 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 496 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 498 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 499 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 500 */                   nData.clear();
/*     */                   
/* 502 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 510 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 512 */           menuElements.add(new Text_StaticBG_BuildingSlots("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getUsedBuildingsSlots() + " / " + (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iBuildingsLimit, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W3, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 515 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 516 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 518 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlots") + ": ", "" + Game.getProvince(getCurrent()).getUsedBuildingsSlots() + " / " + (Game.getProvince(getCurrent())).iBuildingsLimit, Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 519 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 520 */                   nData.clear();
/*     */                   
/* 522 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 525 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 527 */           menuElements.add(new ButtonStatsRectIMG_ActiveBuilding("" + CFG.getPrecision2(Game.getBuildingConstructionCost(Game.player.iCivID, ((Integer)tProvinces.get(toAddID)).intValue(), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()), 10), Images.gold, buttonX, buttonY, r1W4, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue(), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())
/*     */               {
/*     */                 public void actionElement() {
/* 530 */                   if (InGame_Court_Buildings2.oBuildingID == null) return;
/* 531 */                   if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 531 */                     if (Game.getProvince(getCurrent()).getUsedBuildingsSlots() >= (Game.getProvince(getCurrent())).iBuildingsLimit) {
/* 532 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 533 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                       
/* 535 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
/* 536 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(getCurrent()).getUsedBuildingsSlots() + " / " + (Game.getProvince(getCurrent())).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 537 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 538 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 539 */                       nData.clear();
/*     */                       
/* 541 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
/* 542 */                       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 543 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 544 */                       nData.clear();
/*     */                       
/* 546 */                       Game.menuManager.addToast(new Toast(nElements, 0, 6000));
/*     */                     }
/* 548 */                     else if (Game.getProvince(getCurrent()).isOccupied()) {
/* 549 */                       Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
/*     */                     }
/* 551 */                     else if (Game.getProvince(getCurrent()).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 552 */                       Game.menuManager.addToastGold(Game.lang.get("BuildingConstructed"), Images.build);
/*     */                     }
/* 554 */                     else if (Game.getProvince(getCurrent()).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 555 */                       Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
/*     */                     }
/* 557 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID != Game.getCiv(Game.getProvince(getCurrent()).getCivID()).getReligionID()) {
/* 558 */                       Game.menuManager.addToastGold(Game.lang.get("Religion") + ": " + (Game.religionManager.getReligion(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredReligionID)).Name, Images.religion);
/*     */                     }
/* 560 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID != Game.getCiv(Game.getProvince(getCurrent()).getCivID()).getIdeologyID()) {
/* 561 */                       Game.menuManager.addToastGold(Game.lang.get("Government") + ": " + (Game.ideologiesManager.getIdeology(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredGovernmentID)).Name, Images.government);
/*     */                     
/*     */                     }
/* 564 */                     else if (!Game.getProvince(getCurrent()).addBuildingConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 565 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getBuildingConstructionCost(Game.player.iCivID, getCurrent(), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()), 100), Images.gold);
/*     */                     } else {
/*     */                       
/* 568 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Build.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Build.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 571 */                               return Colors.HOVER_GOLD;
/*     */                             }
/*     */                           });
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/*     */                 public void actionElementPPM() {
/* 581 */                   if (InGame_Court_Buildings2.oBuildingID == null) return;
/* 582 */                   if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 582 */                     Game.getProvince(getCurrent()).cancelBuildingConstruction(Game.player.iCivID, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY());
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 588 */                   if (InGame_Court_Buildings2.oBuildingID == null) {
/* 589 */                     this.menuElementHover = null;
/* 590 */                     return;
/*     */                   }
/* 591 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 589 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 591 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Build") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 592 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 593 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 594 */                   nData.clear();
/*     */                   
/* 596 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", Game.getProvince(this.id).getProvinceName(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 597 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 598 */                   nData.clear();
/*     */                   
/* 600 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 601 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 602 */                   nData.clear();
/*     */                   
/* 604 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(this.id).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 605 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 606 */                   nData.clear();
/*     */                   
/* 608 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(this.id).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 609 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 610 */                   nData.clear();
/*     */                   
/* 612 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", CFG.getPrecision2(Game.getProvince(this.id).getGrowthRateWithBonuses(), 1) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 613 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 614 */                   nData.clear();
/*     */                   
/* 616 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 619 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 621 */           tProvinces.remove(toAddID);
/*     */         } 
/*     */       } else {
/*     */         
/* 625 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 626 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/* 628 */     } catch (Exception ex) {
/* 629 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 632 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Built"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 633 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/* 636 */       for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 637 */         if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && 
/* 638 */           Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 639 */           tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 644 */       if (tProvinces.size() > 0) {
/* 645 */         while (tProvinces.size() > 0) {
/* 646 */           int toAddID = 0;
/*     */           
/* 648 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 649 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 650 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */           
/* 654 */           buttonX = paddingLeft;
/*     */           
/* 656 */           menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 659 */                   if (Game.iActiveProvince == getCurrent()) {
/* 660 */                     Game.menuManager.hideCourtCiv();
/* 661 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 663 */                     Game.setActiveProvinceID(getCurrent());
/* 664 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 665 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 668 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 670 */                     Game.setActiveProvinceID(getCurrent());
/* 671 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } 
/*     */                 }
/*     */               });
/* 675 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 677 */           menuElements.add(new Text_StaticBG_ID("" + CFG.getShortNumber(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 680 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 681 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 683 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 684 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 685 */                   nData.clear();
/*     */                   
/* 687 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 695 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 697 */           menuElements.add(new Text_StaticBG_BuildingSlots("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getUsedBuildingsSlots() + " / " + (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iBuildingsLimit, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W3, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 700 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 701 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 703 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BuildingSlots") + ": ", CFG.FONT_BOLD));
/* 704 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getProvince(getCurrent()).getUsedBuildingsSlots() + " / " + (Game.getProvince(getCurrent())).iBuildingsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 705 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.build, CFG.PADDING, 0));
/* 706 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 707 */                   nData.clear();
/*     */                   
/* 709 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 712 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 714 */           menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Destroy"), Images.x, buttonX, buttonY, r1W4, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 717 */                   if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID) {
/* 718 */                     InGame_Destroy.iProvinceID = getCurrent();
/* 719 */                     InGame_Destroy.building = InGame_Court_Buildings2.oBuildingID.getPosX();
/* 720 */                     InGame_Destroy.buildingID = InGame_Court_Buildings2.oBuildingID.getPosY();
/*     */                     
/* 722 */                     Game.menuManager.rebuildInGame_Destroy();
/*     */                   } 
/*     */                 }
/*     */               });
/* 726 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 728 */           tProvinces.remove(toAddID);
/*     */         } 
/*     */       } else {
/*     */         
/* 732 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 733 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     
/* 736 */     } catch (Exception ex) {
/* 737 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 740 */     buttonY += CFG.PADDING;
/*     */     
/* 742 */     menuY += InGame_CourtOptions.menuH;
/* 743 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 745 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 747 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 749 */     this.drawScrollPositionAlways = false;
/*     */     
/* 751 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("ConstructNewBuilding"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 756 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 757 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 760 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 761 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 762 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 764 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 769 */     super.setVisible(visible);
/* 770 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 771 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 776 */     super.onHovered();
/* 777 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Build.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */