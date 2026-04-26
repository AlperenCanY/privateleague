/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuild;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuildingProvince;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRecruitingArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBGBot;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_VerticalBuildings;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_BuildingsGroup;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ProvinceInfoBuildings
/*     */   extends Menu
/*     */ {
/*  40 */   public static int mPosX = 0;
/*  41 */   public static int mPosY = 0;
/*  42 */   public static int mWidth = 0;
/*     */   
/*     */   public InGame_ProvinceInfoBuildings() {
/*  45 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  47 */     int buttonX = CFG.PADDING;
/*  48 */     int buttonY = CFG.PADDING;
/*     */     
/*  50 */     if (InGame_ProvinceInfo.iProvinceID >= 0) {
/*  51 */       int tempX = CFG.PADDING;
/*     */       
/*  53 */       if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() == Game.player.iCivID) {
/*  54 */         menuElements.add(new TextIcon_VerticalBuildings("" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit, Images.build, buttonX, buttonY, CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2, 
/*  55 */               ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */             {
/*     */               public void buildElementHover()
/*     */               {
/*  59 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  60 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  62 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlots") + ": ", "" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit, Images.build, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  63 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  64 */                 nData.clear();
/*     */                 
/*  66 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  67 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  68 */                 nData.clear();
/*     */                 
/*  70 */                 nData.add(new MenuElement_HoverElement_Type_Text(" = " + GameValues.buildings.BUILDINGS_LIMIT_DEFAULT + " + " + Game.lang.get("Economy") + " / " + CFG.getPrecision2(GameValues.buildings.BUILDINGS_SLOT_PER_ECONOMY, 10) + " + " + Game.lang.get("Infrastructure") + ((GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL != 1) ? (" * " + GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL) : ""), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/*  71 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  72 */                 nData.clear();
/*     */                 
/*  74 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": +" + GameValues.buildings.BUILDINGS_LIMIT_CAPITAL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/*  75 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  76 */                 nData.clear();
/*     */                 
/*  78 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*  81 */         tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/*  83 */         menuElements.add(new ButtonBuild(tempX, buttonY, true)
/*     */             {
/*     */               public void actionElement() {
/*  86 */                 if (!Game.menuManager.getVisibleInGame_Buildings() || Game.iActiveProvince != InGame_ProvinceInfo.iProvinceID) {
/*  87 */                   if (Game.iActiveProvince >= 0) {
/*  88 */                     InGame_ProvinceInfo.iProvinceID = Game.iActiveProvince;
/*  89 */                     InGame_BuildingsGroup.iProvinceID = Game.iActiveProvince;
/*  90 */                     Game.menuManager.rebuildInGame_Buildings(true);
/*     */                   } 
/*     */                 } else {
/*     */                   
/*  94 */                   Game.menuManager.setVisibleInGame_Buildings(false, false);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 100 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 101 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 103 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConstructNewBuilding") + ": ", CFG.FONT_BOLD_SMALL));
/* 104 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 105 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.build, CFG.PADDING, 0));
/* 106 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 107 */                 nData.clear();
/*     */                 
/* 109 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": ", CFG.FONT_REGULAR_SMALL));
/* 110 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 111 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 112 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 113 */                 nData.clear();
/*     */                 
/* 115 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 116 */                 nElements.add(new MenuElement_HoverElement(nData, false));
/* 117 */                 nData.clear();
/*     */                 
/* 119 */                 nData.add(new MenuElement_HoverElement_Type_Text(" = " + GameValues.buildings.BUILDINGS_LIMIT_DEFAULT + " + " + Game.lang.get("Economy") + " / " + CFG.getPrecision2(GameValues.buildings.BUILDINGS_SLOT_PER_ECONOMY, 10) + " + " + Game.lang.get("Infrastructure") + ((GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL != 1) ? (" * " + GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL) : ""), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 120 */                 nElements.add(new MenuElement_HoverElement(nData, false));
/* 121 */                 nData.clear();
/*     */                 
/* 123 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": +" + GameValues.buildings.BUILDINGS_LIMIT_CAPITAL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 124 */                 nElements.add(new MenuElement_HoverElement(nData, false));
/* 125 */                 nData.clear();
/*     */                 
/* 127 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 130 */         menuElements.add(new TextBGBot(Game.lang.get("Build"), -1, tempX, buttonY + ImageManager.getImage(Images.buildButton).getHeight(), ImageManager.getImage(Images.buildButton).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */             {
/*     */               public void actionElement() {
/* 133 */                 if (!Game.menuManager.getVisibleInGame_Buildings() || Game.iActiveProvince != InGame_ProvinceInfo.iProvinceID) {
/* 134 */                   if (Game.iActiveProvince >= 0) {
/* 135 */                     InGame_ProvinceInfo.iProvinceID = Game.iActiveProvince;
/* 136 */                     InGame_BuildingsGroup.iProvinceID = Game.iActiveProvince;
/* 137 */                     Game.menuManager.rebuildInGame_Buildings(true);
/*     */                   } 
/*     */                 } else {
/*     */                   
/* 141 */                   Game.menuManager.setVisibleInGame_Buildings(false, false);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 147 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 148 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 150 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConstructNewBuilding") + ": ", CFG.FONT_BOLD_SMALL));
/* 151 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 152 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.build, CFG.PADDING, 0));
/* 153 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 154 */                 nData.clear();
/*     */                 
/* 156 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": ", CFG.FONT_REGULAR_SMALL));
/* 157 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 158 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 159 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 160 */                 nData.clear();
/*     */                 
/* 162 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 165 */         tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       } 
/*     */       
/*     */       try {
/* 169 */         int tRecruitArmyID = Game.getCiv(Game.player.iCivID).getRecruitArmyInProvinceID(InGame_ProvinceInfo.iProvinceID);
/*     */         
/* 171 */         if (tRecruitArmyID >= 0) {
/* 172 */           menuElements.add(new ButtonRecruitingArmy(tempX, buttonY, ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).unitID, ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).armyID, Game.player.iCivID));
/*     */           
/* 174 */           menuElements.add(new TextBGBot(Game.lang.get("Army"), -1, tempX, buttonY + ImageManager.getImage(Images.buildingsFrameSmall).getHeight(), ImageManager.getImage(Images.buildingsFrameSmall).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/*     */           
/* 176 */           tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/* 178 */       } catch (Exception ex) {
/* 179 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */ 
/*     */       
/* 183 */       if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsSize > 0 || (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsConstructionSize > 0) {
/* 184 */         int i; for (i = 0; i < (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsConstructionSize; i++) {
/* 185 */           menuElements.add(new ButtonBuildingProvince(tempX, buttonY, Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildingsConstruction(i).getBuilding(), Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildingsConstruction(i).getBuildingID(), true));
/* 186 */           menuElements.add(new TextBGBot(((BuildingsManager.Buildings)BuildingsManager.buildings.get(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildingsConstruction(i).getBuilding())).Name[Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildingsConstruction(i).getBuildingID()], -1, tempX, buttonY + ImageManager.getImage(Images.buildingsFrameSmall).getHeight(), ImageManager.getImage(Images.buildingsFrameSmall).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 187 */           tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 190 */         for (i = 0; i < (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsSize; i++) {
/* 191 */           menuElements.add(new ButtonBuildingProvince(tempX, buttonY, Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildings(i).getBuilding(), Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildings(i).getBuildingID(), false)
/*     */               {
/*     */                 public void buildElementHover() {
/* 194 */                   this.menuElementHover = ButtonBuildingProvince.getHoverBuilding(this.building, this.buildingID, this.underConstruction, true);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 199 */                   if (!Game.menuManager.getVisibleInGame_Buildings() || Game.iActiveProvince != InGame_ProvinceInfo.iProvinceID) {
/* 200 */                     if (Game.iActiveProvince >= 0) {
/* 201 */                       InGame_ProvinceInfo.iProvinceID = Game.iActiveProvince;
/* 202 */                       InGame_BuildingsGroup.iProvinceID = Game.iActiveProvince;
/* 203 */                       Game.menuManager.rebuildInGame_Buildings(true);
/*     */                     } 
/*     */                   } else {
/*     */                     
/* 207 */                     Game.menuManager.setVisibleInGame_Buildings(false, false);
/*     */                   } 
/*     */                 }
/*     */               });
/* 211 */           menuElements.add(new TextBGBot(((BuildingsManager.Buildings)BuildingsManager.buildings.get(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildings(i).getBuilding())).Name[Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildings(i).getBuildingID()], -1, tempX, buttonY + ImageManager.getImage(Images.buildingsFrameSmall).getHeight(), ImageManager.getImage(Images.buildingsFrameSmall).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 212 */           tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         }
/*     */       
/*     */       }
/* 216 */       else if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() == 0) {
/* 217 */         menuElements.add(new Text_Static(Game.lang.get("NoBuildingsConstructed") + ".", CFG.FONT_REGULAR_SMALL, -1, tempX, buttonY, mWidth - tempX - CFG.PADDING, ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
/*     */               protected Color getColor(boolean isActive) {
/* 219 */                 if (isActive) {
/* 220 */                   return Colors.BUTTON_TEXT_ACTIVE;
/*     */                 }
/* 222 */                 if (getIsHovered()) {
/* 223 */                   return Colors.BUTTON_TEXT_HOVERED;
/*     */                 }
/*     */                 
/* 226 */                 return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */               }
/*     */             });
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 233 */     initMenu(null, mPosX, mPosY, mWidth, 
/*     */ 
/*     */         
/* 236 */         ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 4, menuElements, false);
/*     */     
/* 238 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 243 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 244 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 245 */     oSB.setColor(Color.WHITE);
/* 246 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 251 */     super.onHovered();
/*     */     
/* 253 */     Game.menuManager.setOrderOfMenu_InGameProvinceInfo();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 258 */     return super.getMenuPosY() + InGame_ProvinceInfo.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 263 */     return super.getPosY() + InGame_ProvinceInfo.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 268 */     return super.getPosX() + InGame_ProvinceInfo.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 273 */     return super.getMenuPosX() + InGame_ProvinceInfo.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 278 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceInfoBuildings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */