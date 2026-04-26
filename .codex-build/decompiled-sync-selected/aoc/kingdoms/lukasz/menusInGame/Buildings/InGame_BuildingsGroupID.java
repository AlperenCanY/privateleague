package aoc.kingdoms.lukasz.menusInGame.Buildings;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.ResourcesManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.Toast;
import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding2;
import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding2_NotAvailable;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title;
import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

public class InGame_BuildingsGroupID extends Menu {
   public int groupID;

   public InGame_BuildingsGroupID(int var1) {
      ArrayList var2 = new ArrayList();
      this.groupID = var1;
      int var3 = CFG.PADDING * 2;
      int var4 = CFG.PADDING * 2;
      int var5 = (ImageManager.getImage(Images.title928).getWidth() - Images.boxTitleBORDERWIDTH * 2) / 4;
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      boolean var8 = false;
      int var9;
      if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID() >= 0 && ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).GroupID == var1) {
         if (var1 == 2) {
            var2.add(new Text_Title(Game.lang.get("Resources"), -1, 0, var4, var5, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_REGULAR_SMALL) {
               protected Color getColor(boolean var1) {
                  return Colors.getColorTopStats3(var1, this.getIsHovered());
               }

               public void drawLines(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5) {
               }
            });
            var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
            var8 = true;
         }

         for(var9 = 0; var9 < (Integer)BuildingsManager.buildingSize.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID); ++var9) {
            boolean var10 = true;
            if (!Game.getCiv(Game.player.iCivID).isBuildingResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, var9)) {
               var10 = false;
               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).ShowUpgrades) {
                  var7.add(new Point_XY(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, var9));
               }
            } else if (var9 > 0 && !Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, var9 - 1)) {
               var10 = false;
               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).ShowUpgrades) {
                  var6.add(new Point_XY(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, var9));
               }
            } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).SeaAccessRequired && Game.getProvince(InGame_BuildingsGroup.iProvinceID).getLevelOfPort() < 0) {
               var10 = false;
            } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredGovernmentID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getIdeologyID()) {
               var10 = false;
            } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID)).RequiredReligionID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getReligionID()) {
               var10 = false;
            }

            if (var10) {
               var2.add(new ButtonBuilding2(InGame_BuildingsGroup.iProvinceID, Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, var9), ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getResourceID())).uniqueBuildingID, var9, var3, var4, var5 - var3 * 2, true) {
                  public void actionElement() {
                     if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID() == Game.player.iCivID) {
                        if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(this.getValue1(), this.getValue2())) {
                           InGame_Destroy.iProvinceID = InGame_BuildingsGroup.iProvinceID;
                           InGame_Destroy.building = this.getValue1();
                           InGame_Destroy.buildingID = this.getValue2();
                           Game.menuManager.rebuildInGame_Destroy();
                        } else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() >= Game.getProvince(InGame_BuildingsGroup.iProvinceID).iBuildingsLimit) {
                           ArrayList var1 = new ArrayList();
                           ArrayList var2 = new ArrayList();
                           var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
                           var2.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() + " / " + Game.getProvince(InGame_BuildingsGroup.iProvinceID).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
                           var2.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
                           var1.add(new MenuElement_HoverElement(var2));
                           var2.clear();
                           var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
                           var2.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
                           var1.add(new MenuElement_HoverElement(var2));
                           var2.clear();
                           Game.menuManager.addToast(new Toast(var1, 0, 6000));
                        } else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isOccupied()) {
                           Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
                        } else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isUnderConstruction(this.getValue1(), this.getValue2())) {
                           Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
                        } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredReligionID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getReligionID()) {
                           Game.menuManager.addToastGold(Game.lang.get("Religion") + ": " + Game.religionManager.getReligion(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredReligionID).Name, Images.religion);
                        } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredGovernmentID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getIdeologyID()) {
                           Game.menuManager.addToastGold(Game.lang.get("Government") + ": " + Game.ideologiesManager.getIdeology(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredGovernmentID).Name, Images.government);
                        } else if (!Game.getProvince(InGame_BuildingsGroup.iProvinceID).addBuildingConstruction(this.getValue1(), this.getValue2())) {
                           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2((float)Game.getBuildingConstructionCost(Game.player.iCivID, InGame_BuildingsGroup.iProvinceID, this.getValue1(), this.getValue2()), 100), Images.gold);
                        } else if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
                           Game.menuManager.rebuildInGame_ProvinceInfo(false);
                           Game.menuManager.setOrderInGame_Buildings();
                           if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
                              Game.menuManager.rebuildInGame_ProvinceBonuses();
                              Game.menuManager.setVisibleInGame_ProvinceBonuses(true, false);
                              InGame_ProvinceBonuses.lTime = 0L;
                           }
                        }
                     }

                  }
               });
               var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
            }
         }
      }

      int var12;
      for(var9 = 0; var9 < BuildingsManager.buildingsSize; ++var9) {
         if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).GroupID == var1) {
            for(var12 = 0; var12 < (Integer)BuildingsManager.buildingSize.get(var9); ++var12) {
               boolean var11 = true;
               if (!Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(var9, var12)) {
                  if (!Game.getCiv(Game.player.iCivID).isBuildingResearched(var9, var12)) {
                     var11 = false;
                     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).ShowUpgrades) {
                        var7.add(new Point_XY(var9, var12));
                     }
                  } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).SeaAccessRequired && Game.getProvince(InGame_BuildingsGroup.iProvinceID).getLevelOfPort() < 0) {
                     var11 = false;
                  } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).RequiredGovernmentID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getIdeologyID()) {
                     var11 = false;
                  } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var9)).RequiredReligionID != Game.getCiv(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID()).getReligionID()) {
                     var11 = false;
                  }
               }

               if (var11) {
                  var2.add(new ButtonBuilding2(InGame_BuildingsGroup.iProvinceID, Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(var9, var12), var9, var12, var3, var4, var5 - var3 * 2, true) {
                     public void actionElement() {
                        if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getCivID() == Game.player.iCivID) {
                           if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(this.getValue1(), this.getValue2())) {
                              InGame_Destroy.iProvinceID = InGame_BuildingsGroup.iProvinceID;
                              InGame_Destroy.building = this.getValue1();
                              InGame_Destroy.buildingID = this.getValue2();
                              Game.menuManager.rebuildInGame_Destroy();
                           } else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() >= Game.getProvince(InGame_BuildingsGroup.iProvinceID).iBuildingsLimit) {
                              ArrayList var1 = new ArrayList();
                              ArrayList var2 = new ArrayList();
                              var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
                              var2.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(InGame_BuildingsGroup.iProvinceID).getUsedBuildingsSlots() + " / " + Game.getProvince(InGame_BuildingsGroup.iProvinceID).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
                              var2.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
                              var1.add(new MenuElement_HoverElement(var2));
                              var2.clear();
                              var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
                              var2.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
                              var1.add(new MenuElement_HoverElement(var2));
                              var2.clear();
                              Game.menuManager.addToast(new Toast(var1, 0, 6000));
                           } else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isOccupied()) {
                              Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.war);
                           } else if (Game.getProvince(InGame_BuildingsGroup.iProvinceID).isUnderConstruction(this.getValue1(), this.getValue2())) {
                              Game.menuManager.addToastGold(Game.lang.get("UnderConstruction"), Images.build);
                           } else if (!Game.getProvince(InGame_BuildingsGroup.iProvinceID).addBuildingConstruction(this.getValue1(), this.getValue2())) {
                              Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2((float)Game.getBuildingConstructionCost(Game.player.iCivID, InGame_BuildingsGroup.iProvinceID, this.getValue1(), this.getValue2()), 100), Images.gold);
                           } else if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
                              Game.menuManager.rebuildInGame_ProvinceInfo(false);
                              Game.menuManager.setOrderInGame_Buildings();
                              if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
                                 Game.menuManager.rebuildInGame_ProvinceBonuses();
                                 Game.menuManager.setVisibleInGame_ProvinceBonuses(true, false);
                                 InGame_ProvinceBonuses.lTime = 0L;
                              }
                           }
                        }

                     }
                  });
                  var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
               }
            }
         }
      }

      if (var6.size() > 0) {
         var2.add(new Text_Title(Game.lang.get("NotAvailable"), -1, 0, var4, var5, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_REGULAR_SMALL) {
            protected Color getColor(boolean var1) {
               return Colors.getColorTopStats3(var1, this.getIsHovered());
            }

            public void drawLines(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5) {
            }
         });
         var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
         var9 = 0;

         for(var12 = var6.size(); var9 < var12; ++var9) {
            var2.add(new ButtonBuilding2_NotAvailable(InGame_BuildingsGroup.iProvinceID, false, ((Point_XY)var6.get(var9)).getPosX(), ((Point_XY)var6.get(var9)).getPosY(), var3, var4, var5 - var3 * 2, true, false, false, false));
            var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
         }
      }

      if (GameValues.inGame.SHOW_TO_BE_RESEARCHED_BUILDINGS && var7.size() > 0) {
         var2.add(new Text_Title(Game.lang.get("ToBeResearched"), -1, 0, var4, var5, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_REGULAR_SMALL) {
            protected Color getColor(boolean var1) {
               return Colors.getColorTopStats3(var1, this.getIsHovered());
            }

            public void drawLines(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5) {
            }
         });
         var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
         var9 = 0;

         for(var12 = var7.size(); var9 < var12; ++var9) {
            var2.add(new ButtonBuilding2_NotAvailable(InGame_BuildingsGroup.iProvinceID, false, ((Point_XY)var7.get(var9)).getPosX(), ((Point_XY)var7.get(var9)).getPosY(), var3, var4, var5 - var3 * 2, true, true, false, false) {
               public void actionElement() {
                  if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
                     Game.menuManager.setVisibleInGame_TechnologyTree(false);
                  } else {
                     Game.menuManager.setVisibleInGame_TechnologyChoose(false);
                     InGame_TechnologyTree.centerToTechID = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.getValue1())).RequiredTechID[this.getValue2()];
                     Game.menuManager.rebuildInGame_TechnologyTree(false, true);
                  }

               }
            });
            var4 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING * 2;
         }
      }

      var2.add(new Empty(0, 0, var5, Math.max(var4, InGame_BuildingsGroup.menuHeight)));
      this.initMenu((MenuTitle)null, InGame_BuildingsGroup.menuX + var5 * var1, InGame_BuildingsGroup.menuY, var5, InGame_BuildingsGroup.menuHeight, var2, false, false);
      this.drawScrollPositionAlways2 = false;
   }

   public void draw(SpriteBatch var1, int var2, int var3, boolean var4, Status var5) {
      var2 = InGame_BuildingsGroup.mTranslateX;
      if (this.groupID % 2 == 1) {
         var1.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
         Images.pix.draw(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), this.getHeight());
         var1.setColor(Color.WHITE);
      }

      var1.setColor(new Color(0.0F, 0.0F, 0.0F, 0.325F));
      ImageManager.getImage(Images.gradientHorizontal).draw(var1, this.getPosX() + var2, this.getPosY() + var3, CFG.PADDING * 2, this.getHeight());
      ImageManager.getImage(Images.gradientHorizontal).draw(var1, this.getPosX() + this.getWidth() - CFG.PADDING * 2 + var2, this.getPosY() + var3, CFG.PADDING * 2, this.getHeight(), true, false);
      var1.setColor(Color.WHITE);
      super.draw(var1, var2, var3, var4, var5);
   }

   public void onHovered() {
      super.onHovered();
      Game.menuManager.setOrderOfMenu_InGameBuildings();
   }
}
