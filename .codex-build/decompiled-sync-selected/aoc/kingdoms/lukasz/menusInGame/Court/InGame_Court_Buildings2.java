package aoc.kingdoms.lukasz.menusInGame.Court;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding;
import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding_Special;
import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_Court_Buildings2 extends Menu {
   public static Point_XY oBuildingID = null;
   public static int savePos_X = 0;
   public static int savePos_Y = 0;
   public static int saveMenuPos_X = 0;
   public static int saveMenuPos_Y = 0;
   public static boolean SHOW_BONUSES = true;
   public static int modeID = -1;

   public InGame_Court_Buildings2() {
      ArrayList var1 = new ArrayList();
      int var2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
      int var3 = ImageManager.getImage(Images.insideTop500).getWidth();
      int var4 = InGame_CourtOptions2.getOtherMenuPosX();
      int var5 = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
      int var6 = CFG.PADDING;
      int var7 = Images.boxTitleBORDERWIDTH;
      int var8 = 0;
      int var9 = (int)((float)(var3 - var2 * 2 - CFG.PADDING) * 0.8F);
      int var10 = (int)((float)(var3 - var2 * 2 - CFG.PADDING) * 0.2F);
      oBuildingID = null;
      boolean var11 = false;
      int var12 = (var3 - var2 * 2 - CFG.PADDING) / 2;
      Civilization var13 = Game.getCiv(Game.player.iCivID);
      int var14 = 0;

      int var15;
      for(var15 = 0; var15 < var13.getNumOfProvinces(); ++var15) {
         var14 += Game.getProvince(var13.getProvinceID(var15)).iBuildingsSize;
      }

      var15 = (var3 - Images.boxTitleBORDERWIDTH * 2) / 5;
      var1.add(new Text_Title_Diplomacy(this, Game.lang.get("All"), Images.boxTitleBORDERWIDTH, var8, var15, CFG.BUTTON_HEIGHT4, modeID == -1) {
         public void actionElement() {
            if (InGame_Court_Buildings2.modeID != -1) {
               InGame_Court_Buildings2.modeID = -1;
               Game.menuManager.rebuildInGame_Buildings2SavePos();
               Game.menuManager.setVisibleInGame_Court(true);
               InGame_Court.lTime = 0L;
            }

         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }

         public int getSFX() {
            return Game.soundsManager.getTab();
         }
      });
      var1.add(new Text_Title_Diplomacy(this, Game.lang.get("Administration"), Images.boxTitleBORDERWIDTH + var15, var8, var15, CFG.BUTTON_HEIGHT4, modeID == 0) {
         public void actionElement() {
            if (InGame_Court_Buildings2.modeID != 0) {
               InGame_Court_Buildings2.modeID = 0;
               Game.menuManager.rebuildInGame_Buildings2SavePos();
               Game.menuManager.setVisibleInGame_Court(true);
               InGame_Court.lTime = 0L;
            }

         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }

         public int getSFX() {
            return Game.soundsManager.getTab();
         }
      });
      var1.add(new Text_Title_Diplomacy(this, Game.lang.get("Military"), Images.boxTitleBORDERWIDTH + var15 * 2, var8, var15, CFG.BUTTON_HEIGHT4, modeID == 1) {
         public void actionElement() {
            if (InGame_Court_Buildings2.modeID != 1) {
               InGame_Court_Buildings2.modeID = 1;
               Game.menuManager.rebuildInGame_Buildings2SavePos();
               Game.menuManager.setVisibleInGame_Court(true);
               InGame_Court.lTime = 0L;
            }

         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }

         public int getSFX() {
            return Game.soundsManager.getTab();
         }
      });
      var1.add(new Text_Title_Diplomacy(this, Game.lang.get("Economy"), Images.boxTitleBORDERWIDTH + var15 * 3, var8, var15, CFG.BUTTON_HEIGHT4, modeID == 2) {
         public void actionElement() {
            if (InGame_Court_Buildings2.modeID != 2) {
               InGame_Court_Buildings2.modeID = 2;
               Game.menuManager.rebuildInGame_Buildings2SavePos();
               Game.menuManager.setVisibleInGame_Court(true);
               InGame_Court.lTime = 0L;
            }

         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }

         public int getSFX() {
            return Game.soundsManager.getTab();
         }
      });
      var1.add(new Text_Title_Diplomacy(this, Game.lang.get("Resources"), Images.boxTitleBORDERWIDTH + var15 * 4, var8, var15, CFG.BUTTON_HEIGHT4, modeID == 3) {
         public void actionElement() {
            if (InGame_Court_Buildings2.modeID != 3) {
               InGame_Court_Buildings2.modeID = 3;
               Game.menuManager.rebuildInGame_Buildings2SavePos();
               Game.menuManager.setVisibleInGame_Court(true);
               InGame_Court.lTime = 0L;
            }

         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }

         public int getSFX() {
            return Game.soundsManager.getTab();
         }
      });
      var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
      String var10004 = CFG.getNumberWithSpaces("" + var14);
      var1.add(new ButtonCurrentSituation(this, "" + var10004, Images.buildings, var2, var8, var12, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true) {
         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingsConstructed") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
            var2.add(new MenuElement_HoverElement_Type_Text(this.getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_Image(Images.buildings, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1);
         }
      });
      var1.add(new ButtonCurrentSituation(this, Game.lang.get("Bonuses"), SHOW_BONUSES ? Images.v : Images.x, var2 + CFG.PADDING + var12, var8, var12, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true) {
         public void actionElement() {
            InGame_Court_Buildings2.SHOW_BONUSES = !InGame_Court_Buildings2.SHOW_BONUSES;
            Game.menuManager.rebuildInGame_Buildings2SavePos();
            Game.menuManager.setVisibleInGame_Court(true);
            InGame_Court.lTime = 0L;
         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Bonuses"), Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.information, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }

         public int getSFX() {
            return SoundsManager.getClickSound_CivOptions();
         }
      });
      var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + CFG.PADDING;

      int var16;
      int var17;
      int var18;
      int var19;
      int var20;
      int var21;
      List var22;
      int var23;
      int var25;
      for(var16 = modeID == -1 ? 0 : modeID; var16 < (modeID == -1 ? 3 : Math.min(modeID + 1, 3)); ++var16) {
         var1.add(new Text_Title_v2Center(var16 == 0 ? Game.lang.get("Administration") : (var16 == 1 ? Game.lang.get("Military") : Game.lang.get("Economy")), -1, Images.boxTitleBORDERWIDTH, var8, var3 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
         var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
         var25 = 0;

         for(var17 = 0; var17 < BuildingsManager.buildingsSize; ++var17) {
            for(var18 = 0; var18 < (Integer)BuildingsManager.buildingSize.get(var17); ++var18) {
               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).GroupID == var16 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).UniqueCapitalBuilding && var13.isBuildingResearched(var17, var18) && (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredGovernmentID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredGovernmentID == var13.getIdeologyID()) && (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredReligionID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredReligionID == var13.getReligionID())) {
                  ++var25;
                  var19 = 0;
                  var20 = 0;

                  for(var21 = 0; var21 < var13.getNumOfProvinces(); ++var21) {
                     if (!((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).SeaAccessRequired || Game.getProvince(var13.getProvinceID(var21)).getLevelOfPort() >= 0) {
                        if (Game.getProvince(var13.getProvinceID(var21)).buildingBuilt(var17, var18) || Game.getProvince(var13.getProvinceID(var21)).isUnderConstruction(var17, var18)) {
                           ++var19;
                        }

                        ++var20;
                     }
                  }

                  var21 = var8;
                  var1.add(new ButtonBuilding_Special(this, true, var17, var18, var2, var8, var3 - var2 * 2, true, true, "" + var19 + " / " + var20, var19 > 0 && var19 == var20) {
                     public void actionElement() {
                        Game.gameActiveProvince.resetLastActiveProvince();
                        Game.setActiveProvinceID(-1);
                        Game.menuManager.setVisibleInGame_ProvinceInfo(false);
                        InGame_Court_Buildings2.oBuildingID = new Point_XY(this.getValue1(), this.getValue2());
                        Game.mapModes.setActiveViewID(Game.mapModes.MODE_BUILDING);
                        Game.menuManager.savePosInGame_Buildings2();
                        Game.menuManager.rebuildInGame_Build();
                        Game.menuManager.setVisibleInGame_Court(true);
                        InGame_Court.lTime = 0L;
                     }

                     public void actionElementPPM() {
                        try {
                           int var1 = 0;

                           for(int var2 = 0; var2 < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); ++var2) {
                              if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(var2)).addBuildingConstruction(this.getValue1(), this.getValue2())) {
                                 ++var1;
                              }
                           }

                           if (var1 > 0) {
                              Game.menuManager.addToastGold(Game.lang.get("UnderConstruction") + ": " + var1, Images.build);
                           } else {
                              Game.menuManager.addToast_Error(Game.lang.get("UnderConstruction") + ": " + var1, Images.build);
                           }
                        } catch (Exception var3) {
                           CFG.exceptionStack(var3);
                        }

                     }
                  });
                  var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                  if (SHOW_BONUSES) {
                     var22 = ButtonBuilding.getBuildingBonuses(var17, var18, var2 + CFG.PADDING, var3);
                     if (!var22.isEmpty()) {
                        for(var23 = 0; var23 < var22.size(); ++var23) {
                           ((MenuElement)var22.get(var23)).setPosY(var8);
                           var1.add((MenuElement)var22.get(var23));
                           var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                        }

                        var21 = var8 - var21;
                        var1.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(var2, var8 - var21, var3 - var2 * 2, var21));
                        var8 += CFG.PADDING;
                     }
                  }
               }
            }
         }

         if (var25 == 0) {
            var1.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var2, var8, var3 - var2 * 2, CFG.BUTTON_HEIGHT2));
            var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
         }
      }

      if (modeID == -1 || modeID == 3) {
         var1.add(new Text_Title_v2Center(Game.lang.get("Resources"), -1, Images.boxTitleBORDERWIDTH, var8, var3 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
         var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
         var25 = 0;

         for(var17 = BuildingsManager.buildingsResourceStartID; var17 < BuildingsManager.buildingsResourceSize; ++var17) {
            for(var18 = 0; var18 < (Integer)BuildingsManager.buildingSize.get(var17); ++var18) {
               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).UniqueCapitalBuilding && var13.isBuildingResearched(var17, var18) && (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredGovernmentID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredGovernmentID == var13.getIdeologyID()) && (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredReligionID < 0 || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredReligionID == var13.getReligionID())) {
                  var19 = 0;
                  var20 = 0;

                  for(var21 = 0; var21 < var13.getNumOfProvinces(); ++var21) {
                     if (Game.getProvince(var13.getProvinceID(var21)).buildingBuilt(var17, var18) || Game.getProvince(var13.getProvinceID(var21)).isUnderConstruction(var17, var18)) {
                        ++var19;
                     }

                     if (Game.getProvince(var13.getProvinceID(var21)).getResourceID() == ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredResource) {
                        ++var20;
                     }
                  }

                  if (var20 > 0) {
                     ++var25;
                     var21 = var8;
                     var1.add(new ButtonBuilding_Special(this, true, var17, var18, var2, var8, var3 - var2 * 2, true, true, "" + var19 + " / " + var20, var19 > 0 && var19 == var20) {
                        public void actionElement() {
                           Game.gameActiveProvince.resetLastActiveProvince();
                           Game.setActiveProvinceID(-1);
                           Game.menuManager.setVisibleInGame_ProvinceInfo(false);
                           InGame_Court_Buildings2.oBuildingID = new Point_XY(this.getValue1(), this.getValue2());
                           Game.mapModes.setActiveViewID(Game.mapModes.MODE_BUILDING);
                           Game.menuManager.savePosInGame_Buildings2();
                           Game.menuManager.rebuildInGame_Build();
                           Game.menuManager.setVisibleInGame_Court(true);
                           InGame_Court.lTime = 0L;
                        }

                        public void actionElementPPM() {
                           try {
                              int var1 = 0;

                              for(int var2 = 0; var2 < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); ++var2) {
                                 if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(var2)).addBuildingConstruction(this.getValue1(), this.getValue2())) {
                                    ++var1;
                                 }
                              }

                              if (var1 > 0) {
                                 Game.menuManager.addToastGold(Game.lang.get("UnderConstruction") + ": " + var1, Images.build);
                              } else {
                                 Game.menuManager.addToast_Error(Game.lang.get("UnderConstruction") + ": " + var1, Images.build);
                              }
                           } catch (Exception var3) {
                              CFG.exceptionStack(var3);
                           }

                        }
                     });
                     var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                     if (SHOW_BONUSES) {
                        var22 = ButtonBuilding.getBuildingBonuses(var17, var18, var2 + CFG.PADDING, var3);
                        if (!var22.isEmpty()) {
                           for(var23 = 0; var23 < var22.size(); ++var23) {
                              ((MenuElement)var22.get(var23)).setPosY(var8);
                              var1.add((MenuElement)var22.get(var23));
                              var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                           }

                           var21 = var8 - var21;
                           var1.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(var2, var8 - var21, var3 - var2 * 2, var21));
                           var8 += CFG.PADDING;
                        }
                     }
                  }
               }
            }
         }

         if (GameValues.inGame.SHOW_BUILDINGS_NO_PROVINCES_SIDEBAR) {
            if (modeID == -1 || modeID == 3) {
               boolean var26 = false;

               for(var18 = BuildingsManager.buildingsResourceStartID; var18 < BuildingsManager.buildingsResourceSize; ++var18) {
                  for(var19 = 0; var19 < (Integer)BuildingsManager.buildingSize.get(var18); ++var19) {
                     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var18)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(var18)).UniqueCapitalBuilding && var13.isBuildingResearched(var18, var19)) {
                        var20 = 0;
                        var21 = 0;

                        int var27;
                        for(var27 = 0; var27 < var13.getNumOfProvinces(); ++var27) {
                           if (Game.getProvince(var13.getProvinceID(var27)).buildingBuilt(var18, var19) || Game.getProvince(var13.getProvinceID(var27)).isUnderConstruction(var18, var19)) {
                              ++var20;
                           }

                           if (Game.getProvince(var13.getProvinceID(var27)).getResourceID() == ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var18)).RequiredResource) {
                              ++var21;
                           }
                        }

                        if (var21 == 0) {
                           if (!var26) {
                              var1.add(new Text_Title(this, Game.lang.get("Provinces") + ": 0", -1, Images.boxTitleBORDERWIDTH, var8, var3 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
                                 public void drawLines(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5) {
                                 }
                              });
                              var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                              var26 = true;
                           }

                           ++var25;
                           var27 = var8;
                           var1.add(new ButtonBuilding_Special(this, true, var18, var19, var2, var8, var3 - var2 * 2, true, true, "" + var20 + " / " + var21, var20 > 0 && var20 == var21) {
                              public void actionElement() {
                                 Game.gameActiveProvince.resetLastActiveProvince();
                                 Game.setActiveProvinceID(-1);
                                 Game.menuManager.setVisibleInGame_ProvinceInfo(false);
                                 InGame_Court_Buildings2.oBuildingID = new Point_XY(this.getValue1(), this.getValue2());
                                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_BUILDING);
                                 Game.menuManager.savePosInGame_Buildings2();
                                 Game.menuManager.rebuildInGame_Build();
                                 Game.menuManager.setVisibleInGame_Court(true);
                                 InGame_Court.lTime = 0L;
                              }

                              public void actionElementPPM() {
                                 try {
                                    int var1 = 0;

                                    for(int var2 = 0; var2 < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); ++var2) {
                                       if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(var2)).addBuildingConstruction(this.getValue1(), this.getValue2())) {
                                          ++var1;
                                       }
                                    }

                                    if (var1 > 0) {
                                       Game.menuManager.addToastGold(Game.lang.get("UnderConstruction") + ": " + var1, Images.build);
                                    } else {
                                       Game.menuManager.addToast_Error(Game.lang.get("UnderConstruction") + ": " + var1, Images.build);
                                    }
                                 } catch (Exception var3) {
                                    CFG.exceptionStack(var3);
                                 }

                              }
                           });
                           var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                           if (SHOW_BONUSES) {
                              List var28 = ButtonBuilding.getBuildingBonuses(var18, var19, var2 + CFG.PADDING, var3);
                              if (!var28.isEmpty()) {
                                 for(int var24 = 0; var24 < var28.size(); ++var24) {
                                    ((MenuElement)var28.get(var24)).setPosY(var8);
                                    var1.add((MenuElement)var28.get(var24));
                                    var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                                 }

                                 var27 = var8 - var27;
                                 var1.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(var2, var8 - var27, var3 - var2 * 2, var27));
                                 var8 += CFG.PADDING;
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (var25 == 0) {
               var1.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var2, var8, var3 - var2 * 2, CFG.BUTTON_HEIGHT2));
               var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
            }
         }
      }

      if (GameValues.inGame.SHOW_TO_BE_RESEARCHED_BUILDINGS_SIDEBAR && modeID == -1) {
         var1.add(new Text_Title(this, Game.lang.get("ToBeResearched"), -1, Images.boxTitleBORDERWIDTH, var8, var3 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
            public void drawLines(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5) {
            }
         });
         var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
         var25 = 0;

         for(var16 = 0; var16 < 3; ++var16) {
            for(var17 = 0; var17 < BuildingsManager.buildingsSize; ++var17) {
               for(var18 = 0; var18 < (Integer)BuildingsManager.buildingSize.get(var17); ++var18) {
                  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).GroupID == var16 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).UniqueCapitalBuilding && !var13.isBuildingResearched(var17, var18)) {
                     ++var25;
                     var19 = 0;
                     var20 = 0;

                     for(var21 = 0; var21 < var13.getNumOfProvinces(); ++var21) {
                        if (Game.getProvince(var13.getProvinceID(var21)).buildingBuilt(var17, var18) || Game.getProvince(var13.getProvinceID(var21)).isUnderConstruction(var17, var18)) {
                           ++var19;
                        }

                        ++var20;
                     }

                     var1.add(new ButtonBuilding_Special(this, true, var17, var18, var2, var8, var3 - var2 * 2, true, false, "" + var19 + " / " + var20, var19 > 0 && var19 == var20) {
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
                     var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
                  }
               }
            }
         }

         if (var25 == 0) {
            var1.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var2, var8, var3 - var2 * 2, CFG.BUTTON_HEIGHT2));
            var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
         }

         var25 = 0;
         var1.add(new Text_Title(this, Game.lang.get("ToBeResearched") + ": " + Game.lang.get("Resources"), -1, Images.boxTitleBORDERWIDTH, var8, var3 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
            public void drawLines(SpriteBatch var1, int var2, int var3, boolean var4, boolean var5) {
            }
         });
         var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;

         for(var17 = BuildingsManager.buildingsResourceStartID; var17 < BuildingsManager.buildingsResourceSize; ++var17) {
            for(var18 = 0; var18 < (Integer)BuildingsManager.buildingSize.get(var17); ++var18) {
               if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).UniqueCapitalBuilding && !var13.isBuildingResearched(var17, var18)) {
                  ++var25;
                  var19 = 0;
                  var20 = 0;

                  for(var21 = 0; var21 < var13.getNumOfProvinces(); ++var21) {
                     if (Game.getProvince(var13.getProvinceID(var21)).buildingBuilt(var17, var18) || Game.getProvince(var13.getProvinceID(var21)).isUnderConstruction(var17, var18)) {
                        ++var19;
                     }

                     if (Game.getProvince(var13.getProvinceID(var21)).getResourceID() == ((BuildingsManager.Buildings)BuildingsManager.buildings.get(var17)).RequiredResource) {
                        ++var20;
                     }
                  }

                  var1.add(new ButtonBuilding_Special(this, true, var17, var18, var2, var8, var3 - var2 * 2, true, false, "" + var19 + " / " + var20, var19 > 0 && var19 == var20) {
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
                  var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
               }
            }
         }

         if (var25 == 0) {
            var1.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var2, var8, var3 - var2 * 2, CFG.BUTTON_HEIGHT2));
            var8 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + var6;
         }
      }

      var5 += InGame_CourtOptions.menuH;
      var17 = Math.min(var8, CFG.GAME_HEIGHT - var5 - CFG.PADDING * 3);
      var1.add(new Empty(0, 0, var3, Math.max(var8, var17)));
      this.initMenu((MenuTitle)null, var4, var5, var3, var17, var1, false, false);
      this.drawScrollPositionAlways = false;
      Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Buildings"));
   }

   public void draw(SpriteBatch var1, int var2, int var3, boolean var4, Status var5) {
      if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
         var2 = var2 - CFG.BUTTON_WIDTH + (int)((float)CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
      }

      Renderer.drawBoxCorner(var1, this.getPosX() + var2, this.getPosY() - InGame_CourtOptions.menuH + var3, this.getWidth(), this.getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
      Renderer.drawMenusBox(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), this.getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
      ImageManager.getImage(Images.civOptionsOver).draw2(var1, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + var2, this.getPosY() + var3, this.getWidth(), Math.min(this.getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
      super.draw(var1, var2, var3, var4, var5);
   }

   public void setVisible(boolean var1) {
      super.setVisible(var1);
      InGame_Court.lTime = CFG.currentTimeMillis;
      InGame_Court.lTime2 = CFG.currentTimeMillis;
   }

   public void onHovered() {
      super.onHovered();
      Game.menuManager.setOrderOfMenu_InGameCourt();
   }
}
