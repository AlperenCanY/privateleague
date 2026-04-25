/*     */ package aoc.kingdoms.lukasz.menusInGame.Buildings;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding2_NotAvailable;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_BuildingsGroupID
/*     */   extends Menu
/*     */ {
/*     */   public int groupID;
/*     */   
/*     */   public InGame_BuildingsGroupID(int groupID) {
/*  39 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  41 */     this.groupID = groupID;
/*     */     
/*  43 */     int paddingLeft = CFG.PADDING * 2;
/*  44 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  46 */     int menuWidth = (ImageManager.getImage(Images.title928).getWidth() - Images.boxTitleBORDERWIDTH * 2) / 4;
/*     */     
/*  48 */     List<Point_XY> notAvailable = new ArrayList<>();
/*  49 */     List<Point_XY> notAvailableTech = new ArrayList<>();
/*     */     
/*  51 */     if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID() >= 0 && 
/*  52 */       ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID >= 0 && 
/*  53 */       ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).GroupID == groupID) {
/*  54 */       for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).intValue(); j++) {
/*  55 */         boolean addBuilding = true;
/*     */         
/*  57 */         if (!Game.getCiv(Game.player.iCivID).isBuildingResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, j)) {
/*  58 */           addBuilding = false;
/*     */           
/*  60 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).ShowUpgrades) {
/*  61 */             notAvailableTech.add(new Point_XY(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, j));
/*     */           }
/*     */         }
/*  64 */         else if (j > 0 && !Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, j - 1)) {
/*  65 */           addBuilding = false;
/*     */           
/*  67 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).ShowUpgrades) {
/*  68 */             notAvailable.add(new Point_XY(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, j));
/*     */           }
/*     */         }
/*  71 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).SeaAccessRequired && Game.getProvince(InGame_BuildingsGroup.iProvinceID).getLevelOfPort() < 0) {
/*  72 */           addBuilding = false;
/*     */         }
/*  74 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredGovernmentID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getIdeologyID()) {
/*  75 */           addBuilding = false;
/*     */         }
/*  77 */         else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredReligionID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getReligionID()) {
/*  78 */           addBuilding = false;
/*     */         } 
/*     */         
/*  81 */         if (addBuilding) {
/*  82 */           menuElements.add(new ButtonBuilding2(InGame_BuildingsGroup.iProvinceID, 
/*  83 */                 Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, j), ((ResourcesManager.Resources)ResourcesManager.lResources
/*  84 */                 .get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */               {
/*     */                 
/*     */                 public void actionElement()
/*     */                 {
/*  89 */                   if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID() == Game.player.iCivID) {
/*  90 */                     if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(getValue1(), getValue2())) {
/*  91 */                       InGame_Destroy.iProvinceID = InGame_BuildingsGroup.iProvinceID;
/*  92 */                       InGame_Destroy.building = getValue1();
/*  93 */                       InGame_Destroy.buildingID = getValue2();
/*     */                       
/*  95 */                       Game.menuManager.rebuildInGame_Destroy();
/*     */                     }
/*  97 */                     else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() >= (Game.getProvince(InGame_BuildingsGroup.iProvinceID)).iBuildingsLimit) {
/*  98 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  99 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                       
/* 101 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
/* 102 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_BuildingsGroup.iProvinceID)).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 103 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 104 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 105 */                       nData.clear();
/*     */                       
/* 107 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
/* 108 */                       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 109 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 110 */                       nData.clear();
/*     */                       
/* 112 */                       Game.menuManager.addToast(new Toast(nElements, 0, 6000));
/*     */                     }
/* 114 */                     else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isOccupied()) {
/* 115 */                       Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
/*     */                     }
/* 117 */                     else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isUnderConstruction(getValue1(), getValue2())) {
/* 118 */                       Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
/*     */                     }
/* 120 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredReligionID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getReligionID()) {
/* 121 */                       Game.menuManager.addToastGold(Game.lang.get("Religion") + ": " + (Game.religionManager.getReligion(((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredReligionID)).Name, Images.religion);
/*     */                     }
/* 123 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredGovernmentID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getIdeologyID()) {
/* 124 */                       Game.menuManager.addToastGold(Game.lang.get("Government") + ": " + (Game.ideologiesManager.getIdeology(((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredGovernmentID)).Name, Images.government);
/*     */                     
/*     */                     }
/* 127 */                     else if (!Game.getProvince(InGame_BuildingsGroup.iProvinceID).addBuildingConstruction(getValue1(), getValue2())) {
/* 128 */                       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getBuildingConstructionCost(Game.player.iCivID, InGame_BuildingsGroup.iProvinceID, getValue1(), getValue2()), 100), Images.gold);
/*     */                     
/*     */                     }
/* 131 */                     else if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 132 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/* 133 */                       Game.menuManager.setOrderInGame_Buildings();
/*     */                       
/* 135 */                       if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/* 136 */                         Game.menuManager.rebuildInGame_ProvinceBonuses();
/* 137 */                         Game.menuManager.setVisibleInGame_ProvinceBonuses(true, false);
/* 138 */                         InGame_ProvinceBonuses.lTime = 0L;
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */               });
/*     */ 
/*     */           
/* 146 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     int i;
/*     */     
/* 153 */     for (i = 0; i < BuildingsManager.buildingsSize; i++) {
/* 154 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).GroupID == groupID) {
/* 155 */         for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(i)).intValue(); j++) {
/* 156 */           boolean addBuilding = true;
/*     */           
/* 158 */           if (!Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(i, j))
/*     */           {
/*     */             
/* 161 */             if (!Game.getCiv(Game.player.iCivID).isBuildingResearched(i, j)) {
/* 162 */               addBuilding = false;
/*     */               
/* 164 */               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).ShowUpgrades) {
/* 165 */                 notAvailableTech.add(new Point_XY(i, j));
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               }
/*     */ 
/*     */ 
/*     */             
/*     */             }
/* 175 */             else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).SeaAccessRequired && Game.getProvince(InGame_BuildingsGroup.iProvinceID).getLevelOfPort() < 0) {
/* 176 */               addBuilding = false;
/*     */             }
/* 178 */             else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredGovernmentID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getIdeologyID()) {
/* 179 */               addBuilding = false;
/*     */             }
/* 181 */             else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredReligionID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getReligionID()) {
/* 182 */               addBuilding = false;
/*     */             } 
/*     */           }
/* 185 */           if (addBuilding) {
/* 186 */             menuElements.add(new ButtonBuilding2(InGame_BuildingsGroup.iProvinceID, 
/* 187 */                   Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(i, j), i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */                 {
/*     */                   public void actionElement()
/*     */                   {
/* 191 */                     if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID() == Game.player.iCivID) {
/* 192 */                       if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(getValue1(), getValue2())) {
/* 193 */                         InGame_Destroy.iProvinceID = InGame_BuildingsGroup.iProvinceID;
/* 194 */                         InGame_Destroy.building = getValue1();
/* 195 */                         InGame_Destroy.buildingID = getValue2();
/*     */                         
/* 197 */                         Game.menuManager.rebuildInGame_Destroy();
/*     */                       }
/* 199 */                       else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() >= (Game.getProvince(InGame_BuildingsGroup.iProvinceID)).iBuildingsLimit) {
/* 200 */                         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 201 */                         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                         
/* 203 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
/* 204 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_BuildingsGroup.iProvinceID)).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 205 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 206 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 207 */                         nData.clear();
/*     */                         
/* 209 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
/* 210 */                         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 211 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 212 */                         nData.clear();
/*     */                         
/* 214 */                         Game.menuManager.addToast(new Toast(nElements, 0, 6000));
/*     */                       }
/* 216 */                       else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isOccupied()) {
/* 217 */                         Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
/*     */                       }
/* 219 */                       else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isUnderConstruction(getValue1(), getValue2())) {
/* 220 */                         Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
/*     */                       
/*     */                       }
/* 223 */                       else if (!Game.getProvince(InGame_BuildingsGroup.iProvinceID).addBuildingConstruction(getValue1(), getValue2())) {
/* 224 */                         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getBuildingConstructionCost(Game.player.iCivID, InGame_BuildingsGroup.iProvinceID, getValue1(), getValue2()), 100), Images.gold);
/*     */                       
/*     */                       }
/* 227 */                       else if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 228 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/* 229 */                         Game.menuManager.setOrderInGame_Buildings();
/*     */                         
/* 231 */                         if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/* 232 */                           Game.menuManager.rebuildInGame_ProvinceBonuses();
/* 233 */                           Game.menuManager.setVisibleInGame_ProvinceBonuses(true, false);
/* 234 */                           InGame_ProvinceBonuses.lTime = 0L;
/*     */                         } 
/*     */                       } 
/*     */                     }
/*     */                   }
/*     */                 });
/*     */ 
/*     */             
/* 242 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 248 */     if (notAvailable.size() > 0) {
/* 249 */       menuElements.add(new Text_Title(Game.lang.get("NotAvailable"), -1, 0, buttonY, menuWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_REGULAR_SMALL)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 252 */               return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */           });
/* 259 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       int iSize;
/* 261 */       for (i = 0, iSize = notAvailable.size(); i < iSize; i++) {
/* 262 */         menuElements.add(new ButtonBuilding2_NotAvailable(InGame_BuildingsGroup.iProvinceID, false, ((Point_XY)notAvailable.get(i)).getPosX(), ((Point_XY)notAvailable.get(i)).getPosY(), paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, false, false, false));
/* 263 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       } 
/*     */     } 
/*     */     
/* 267 */     if (GameValues.inGame.SHOW_TO_BE_RESEARCHED_BUILDINGS && 
/* 268 */       notAvailableTech.size() > 0) {
/* 269 */       menuElements.add(new Text_Title(Game.lang.get("ToBeResearched"), -1, 0, buttonY, menuWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_REGULAR_SMALL)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 272 */               return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */           });
/* 279 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       int iSize;
/* 281 */       for (i = 0, iSize = notAvailableTech.size(); i < iSize; i++) {
/* 282 */         menuElements.add(new ButtonBuilding2_NotAvailable(InGame_BuildingsGroup.iProvinceID, false, ((Point_XY)notAvailableTech.get(i)).getPosX(), ((Point_XY)notAvailableTech.get(i)).getPosY(), paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, false, false)
/*     */             {
/*     */               public void actionElement() {
/* 285 */                 if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 286 */                   Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */                 } else {
/*     */                   
/* 289 */                   Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/* 290 */                   InGame_TechnologyTree.centerToTechID = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(getValue1())).RequiredTechID[getValue2()];
/* 291 */                   Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*     */                 } 
/*     */               }
/*     */             });
/* 295 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 300 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, InGame_BuildingsGroup.menuHeight)));
/*     */     
/* 302 */     initMenu(null, InGame_BuildingsGroup.menuX + menuWidth * groupID, InGame_BuildingsGroup.menuY, menuWidth, InGame_BuildingsGroup.menuHeight, menuElements, false, false);
/*     */     
/* 304 */     this.drawScrollPositionAlways2 = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 309 */     iTranslateX = InGame_BuildingsGroup.mTranslateX;
/*     */     
/* 311 */     if (this.groupID % 2 == 1) {
/* 312 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 313 */       Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 314 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 317 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.325F));
/* 318 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight());
/* 319 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight(), true, false);
/* 320 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 323 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 328 */     super.onHovered();
/* 329 */     Game.menuManager.setOrderOfMenu_InGameBuildings();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menusInGame\Buildings\InGame_BuildingsGroupID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */