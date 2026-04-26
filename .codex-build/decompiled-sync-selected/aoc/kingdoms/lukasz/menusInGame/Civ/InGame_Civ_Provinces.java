package aoc.kingdoms.lukasz.menusInGame.Civ;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsReligion;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_Civ_Provinces extends Menu {
   protected static final int ANIMATION_TIME = 60;
   public static long lTime = 0L;
   public static long lTime2 = 0L;
   public static int iSortID = 2;

   public InGame_Civ_Provinces() {
      List<MenuElement> menuElements = new ArrayList();
      int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
      int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
      int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
      int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
      int buttonYPadding = CFG.PADDING * 2;
      int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
      int buttonY = buttonYPadding;
      int buttonH = CFG.BUTTON_HEIGHT3;
      if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
         InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
      } else if (InGame_Civ.iActiveCivID <= 0) {
         InGame_Civ.iActiveCivID = Game.player.iCivID;
      }

      int r0W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
      int r1W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
      int c0W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 2.0F);
      List<Integer> tReligionID = new ArrayList();
      List<Long> tPopulation = new ArrayList();

      int i;
      for(i = 0; i < Game.religionManager.getReligionsSize(); ++i) {
         tReligionID.add(i);
         tPopulation.add(0L);
      }

      for(i = 0; i < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); ++i) {
         tPopulation.set(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getReligion(), (Long)tPopulation.get(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getReligion()) + (long)Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getPopulationTotal());
      }

      PieChart_Data nPieChartData = new PieChart_Data() {
         public float getPieChartValue_ColorR(int i) {
            return Game.religionManager.getReligion(this.getPieChartValue(i).getDataID()).Color[0];
         }

         public float getPieChartValue_ColorG(int i) {
            return Game.religionManager.getReligion(this.getPieChartValue(i).getDataID()).Color[1];
         }

         public float getPieChartValue_ColorB(int i) {
            return Game.religionManager.getReligion(this.getPieChartValue(i).getDataID()).Color[2];
         }
      };

      int i;
      for(i = tReligionID.size() - 1; i >= 0; --i) {
         if ((float)(Long)tPopulation.get(i) > 0.001F) {
            nPieChartData.addPieChartValues(new PieChart_Value((Integer)tReligionID.get(i), (float)(Long)tPopulation.get(i)));
         }
      }

      i = CFG.BUTTON_HEIGHT3 * 2 + CFG.PADDING;
      menuElements.add(new PieChart_WithStatsReligion(buttonX, buttonY + CFG.PADDING, i - CFG.PADDING * 2, i - CFG.PADDING * 2, nPieChartData, (MenuElement_Hover)null) {
         protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
            oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
            Renderer.drawBox(oSB, Images.statsRectBG, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth() + CFG.PADDING * 2, this.getHeight() + CFG.PADDING * 2, 1.0F);
            oSB.setColor(Color.WHITE);
            super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
         }

         protected float animationPerc() {
            return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": ", Colors.HOVER_LEFT));
            nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Religion"), Colors.HOVER_GOLD));
            nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();

            for(int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; ++i) {
               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion(Game.religionManager.getReligion(this.pieChartData.getCivID(i)).Name + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            }

            this.menuElementHover = new MenuElement_Hover(nElements);
         }

         public void actionElement() {
         }
      });
      int nY = buttonY;
      int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
      int nW = menuWidth - paddingLeft - nX;
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces()), Images.provinces, nX, nY, nW, buttonH, ImageManager.getImage(Images.battleWidth).getWidth()) {
         public void actionElement() {
            Game.menuManager.rebuildInGame_Civ();
         }

         public Color getColorBonus() {
            return Colors.HOVER_GOLD;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
            nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      float fGold = Game.getCiv(InGame_Civ.iActiveCivID).getTotalLoot();
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang.get("TotalLoot") + ": ", "" + CFG.getPrecision2(fGold, fGold < 10.0F ? 100 : (fGold < 100.0F ? 10 : 1)), Images.loot, nX, nY, nW, buttonH, ImageManager.getImage(Images.battleWidth).getWidth()) {
         public void actionElement() {
            Game.menuManager.rebuildInGame_Civ();
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
            nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TotalLoot") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getTotalLoot(), 100), Images.loot, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonX = Images.boxTitleBORDERWIDTH;
      menuElements.add(new Text_TitleBlueSort(iSortID == 0 || iSortID == 1, iSortID == 1, Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Provinces.iSortID == 0) {
               InGame_Civ_Provinces.iSortID = 1;
            } else {
               InGame_Civ_Provinces.iSortID = 0;
            }

            Game.menuManager.rebuildInGame_Civ_Provinces();
            InGame_Civ_Provinces.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
      menuElements.add(new Text_TitleBlueSort(iSortID == 2 || iSortID == 3, iSortID == 3, Game.lang.get("Income"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Provinces.iSortID == 2) {
               InGame_Civ_Provinces.iSortID = 3;
            } else {
               InGame_Civ_Provinces.iSortID = 2;
            }

            Game.menuManager.rebuildInGame_Civ_Provinces();
            InGame_Civ_Provinces.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
      menuElements.add(new Text_TitleBlueSort(iSortID == 4 || iSortID == 5, iSortID == 5, Game.lang.get("Loot"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Provinces.iSortID == 4) {
               InGame_Civ_Provinces.iSortID = 5;
            } else {
               InGame_Civ_Provinces.iSortID = 4;
            }

            Game.menuManager.rebuildInGame_Civ_Provinces();
            InGame_Civ_Provinces.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Loot"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
      menuElements.add(new Text_TitleBlueSort(iSortID == 6 || iSortID == 7, iSortID == 7, Game.lang.get("Religion"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Provinces.iSortID == 6) {
               InGame_Civ_Provinces.iSortID = 7;
            } else {
               InGame_Civ_Provinces.iSortID = 6;
            }

            Game.menuManager.rebuildInGame_Civ_Provinces();
            InGame_Civ_Provinces.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      r0W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.25F);
      r1W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.25F);
      List<Integer> tProvinces = new ArrayList();

      int toAddID;
      for(toAddID = 0; toAddID < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); ++toAddID) {
         if (!Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(toAddID)).isOccupied()) {
            tProvinces.add(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(toAddID));
         }
      }

      while(tProvinces.size() > 0) {
         toAddID = 0;
         int o;
         if (iSortID == 0) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (CFG.compareAlphabetic_TwoString(Game.getProvince((Integer)tProvinces.get(toAddID)).getProvinceName(), Game.getProvince((Integer)tProvinces.get(o)).getProvinceName())) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 1) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (CFG.compareAlphabetic_TwoString(Game.getProvince((Integer)tProvinces.get(o)).getProvinceName(), Game.getProvince((Integer)tProvinces.get(toAddID)).getProvinceName())) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 2) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getProvince((Integer)tProvinces.get(toAddID)).getProvinceIncome() - Game.getProvince((Integer)tProvinces.get(toAddID)).fProvinceMaintenance < Game.getProvince((Integer)tProvinces.get(o)).getProvinceIncome() - Game.getProvince((Integer)tProvinces.get(o)).fProvinceMaintenance) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 3) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getProvince((Integer)tProvinces.get(toAddID)).getProvinceIncome() - Game.getProvince((Integer)tProvinces.get(toAddID)).fProvinceMaintenance > Game.getProvince((Integer)tProvinces.get(o)).getProvinceIncome() - Game.getProvince((Integer)tProvinces.get(o)).fProvinceMaintenance) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 4) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getLootValue((Integer)tProvinces.get(toAddID)) < Game.getLootValue((Integer)tProvinces.get(o))) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 5) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getLootValue((Integer)tProvinces.get(toAddID)) > Game.getLootValue((Integer)tProvinces.get(o))) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 6) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (CFG.compareAlphabetic_TwoString(Game.religionManager.getReligion(Game.getProvince((Integer)tProvinces.get(toAddID)).getReligion()).Name, Game.religionManager.getReligion(Game.getProvince((Integer)tProvinces.get(o)).getReligion()).Name)) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 7) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (CFG.compareAlphabetic_TwoString(Game.religionManager.getReligion(Game.getProvince((Integer)tProvinces.get(o)).getReligion()).Name, Game.religionManager.getReligion(Game.getProvince((Integer)tProvinces.get(toAddID)).getReligion()).Name)) {
                  toAddID = o;
               }
            }
         }

         buttonX = paddingLeft;
         menuElements.add(new Text_StaticBG_ID(Game.getProvince((Integer)tProvinces.get(toAddID)).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void actionElement() {
               if (Game.iActiveProvince == this.getCurrent()) {
                  Game.menuManager.hideCourtCiv();
                  Game.menuManager.setVisibleInGame_Civ(false);
                  Game.setActiveProvinceID(this.getCurrent());
                  Game.menuManager.rebuildInGame_ProvinceInfo(true);
                  ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
               } else {
                  Game.mapCoords.centerToProvinceID(this.getCurrent());
                  Game.setActiveProvinceID(this.getCurrent());
                  ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
               }

            }

            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
            }
         });
         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
         fGold = Game.getProvince((Integer)tProvinces.get(toAddID)).getProvinceIncome() - Game.getProvince((Integer)tProvinces.get(toAddID)).fProvinceMaintenance;
         menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(fGold, fGold < 10.0F ? 100 : (fGold < 100.0F ? 10 : 1)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.getCurrent(), false);
            }
         });
         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
         menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.getLootValue((Integer)tProvinces.get(toAddID)), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverLoot(this.getCurrent(), false);
            }
         });
         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
         menuElements.add(new Text_StaticBG_ID("" + Game.religionManager.getReligion(Game.getProvince((Integer)tProvinces.get(toAddID)).getReligion()).Name, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverReligion(this.getCurrent(), false, false);
            }
         });
         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
         tProvinces.remove(toAddID);
      }

      toAddID = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
      menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, toAddID)));
      this.initMenu(new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Provinces"), false, false, Images.title500) {
         public int getFlagCivID() {
            return InGame_Civ.iActiveCivID;
         }

         public long getTime() {
            return InGame_Civ_Provinces.lTime2;
         }
      }, menuX, menuY, menuWidth, toAddID, menuElements, false, true);
   }

   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
      if (lTime + 60L >= CFG.currentTimeMillis) {
         iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((float)CFG.BUTTON_WIDTH * ((float)(CFG.currentTimeMillis - lTime) / 60.0F));
      }

      Renderer.drawBoxCorner(oSB, this.getPosX() + iTranslateX, this.getPosY() - this.getTitle().getHeight() + iTranslateY, this.getWidth(), this.getHeight() + this.getTitle().getHeight() + CFG.PADDING);
      Renderer.drawMenusBox(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), this.getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
      ImageManager.getImage(Images.civInfoOver).draw2(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), Math.min(this.getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
      super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
   }

   public void setVisible(boolean visible) {
      super.setVisible(visible);
      lTime = CFG.currentTimeMillis;
      lTime2 = lTime;
   }

   public void actionCloseMenu() {
      super.actionCloseMenu();
      InGame_Civ.actionOnClose();
   }
}
