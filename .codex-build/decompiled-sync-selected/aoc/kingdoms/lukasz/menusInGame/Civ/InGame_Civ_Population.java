package aoc.kingdoms.lukasz.menusInGame.Civ;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsFlags;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
import aoc.kingdoms.lukasz.menusInGame.InGame_Ranking;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_Civ_Population extends Menu {
   protected static final int ANIMATION_TIME = 60;
   public static long lTime = 0L;
   public static long lTime2 = 0L;
   public static int iSortID = 2;
   public static boolean goBackToRank = false;

   public InGame_Civ_Population() {
      List<MenuElement> menuElements = new ArrayList();
      int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
      int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
      int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
      int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
      int buttonYPadding = CFG.PADDING * 2;
      int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
      int buttonY = buttonYPadding;
      int buttonH = CFG.BUTTON_HEIGHT3;
      if (goBackToRank) {
         if (InGame_Civ.iActiveCivID <= 0) {
            InGame_Civ.iActiveCivID = Game.player.iCivID;
         }
      } else if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
         InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
      } else if (InGame_Civ.iActiveCivID <= 0) {
         InGame_Civ.iActiveCivID = Game.player.iCivID;
      }

      int r0W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
      int r1W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
      int c0W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 3.0F);
      buttonX = paddingLeft + CFG.PADDING;
      PieChart_Data nPieChartData = new PieChart_Data();
      List<Integer> pieCivs = new ArrayList();
      List<Integer> pieData = new ArrayList();
      Civilization civ = Game.getCiv(InGame_Civ.iActiveCivID);

      int i;
      int o;
      for(i = 0; i < civ.getNumOfProvinces(); ++i) {
         for(int j = 0; j < Game.getProvince(civ.getProvinceID(i)).getPopulationSize(); ++j) {
            boolean added = false;

            for(o = pieCivs.size() - 1; o >= 0; --o) {
               if (((Integer)pieCivs.get(o)).equals(Game.getProvince(civ.getProvinceID(i)).getPopulationCivID(j))) {
                  pieData.set(o, (Integer)pieData.get(o) + Game.getProvince(civ.getProvinceID(i)).getPopulationID(j));
                  added = true;
                  break;
               }
            }

            if (!added) {
               pieCivs.add(Game.getProvince(civ.getProvinceID(i)).getPopulationCivID(j));
               pieData.add(Game.getProvince(civ.getProvinceID(i)).getPopulationID(j));
            }
         }
      }

      for(i = pieCivs.size() - 1; i >= 0; --i) {
         nPieChartData.addPieChartValues(new PieChart_Value((Integer)pieCivs.get(i), (float)(Integer)pieData.get(i)));
      }

      i = buttonH * 3 + CFG.PADDING * 2;
      menuElements.add(new PieChart_WithStatsFlags(buttonX, buttonY + CFG.PADDING, i - CFG.PADDING * 2, i - CFG.PADDING * 2, nPieChartData, (MenuElement_Hover)null) {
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
            nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Population"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();

            for(int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; ++i) {
               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.pieChartData.getCivID(i)).getCivName() + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getValue(), 1)), this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            }

            this.menuElementHover = new MenuElement_Hover(nElements);
         }

         public void actionElement() {
         }
      });
      buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
      c0W = menuWidth - paddingLeft - buttonX;
      menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getPopulationTotal()), Images.population, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0, CFG.FONT_BOLD_SMALL) {
         public void actionElement() {
            if (InGame_Civ_Population.goBackToRank) {
               InGame_Ranking.sSearch = "";
               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
            } else {
               Game.menuManager.rebuildInGame_Civ();
            }

         }

         protected Color getColor(boolean isActive) {
            return Colors.getColorPopulation(isActive, this.getIsHovered());
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            if (InGame_Civ_Population.goBackToRank) {
               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            } else {
               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            }

            nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getAverageGrowthRate(), 100) + "%", Images.populationGrowth, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0) {
         public void actionElement() {
            if (InGame_Civ_Population.goBackToRank) {
               InGame_Ranking.sSearch = "";
               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
            } else {
               Game.menuManager.rebuildInGame_Civ();
            }

         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            if (InGame_Civ_Population.goBackToRank) {
               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            } else {
               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            }

            nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getAverageGrowthRate(), 100) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth(), 0) {
         public void actionElement() {
            if (InGame_Civ_Population.goBackToRank) {
               InGame_Ranking.sSearch = "";
               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
            } else {
               Game.menuManager.rebuildInGame_Civ();
            }

         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            if (InGame_Civ_Population.goBackToRank) {
               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            } else {
               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
               nElements.add(new MenuElement_HoverElement(nData));
               nData.clear();
            }

            nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      buttonX = Images.boxTitleBORDERWIDTH;
      menuElements.add(new Text_TitleBlueSort(iSortID == 0 || iSortID == 1, iSortID == 1, Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Population.iSortID == 0) {
               InGame_Civ_Population.iSortID = 1;
            } else {
               InGame_Civ_Population.iSortID = 0;
            }

            Game.menuManager.rebuildInGame_Civ_Population();
            InGame_Civ_Population.lTime = 0L;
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
      menuElements.add(new Text_TitleBlueSort(iSortID == 2 || iSortID == 3, iSortID == 3, Game.lang.get("Population"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Population.iSortID == 2) {
               InGame_Civ_Population.iSortID = 3;
            } else {
               InGame_Civ_Population.iSortID = 2;
            }

            Game.menuManager.rebuildInGame_Civ_Population();
            InGame_Civ_Population.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
      menuElements.add(new Text_TitleBlueSort(iSortID == 4 || iSortID == 5, iSortID == 5, Game.lang.get("GrowthRate"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Population.iSortID == 4) {
               InGame_Civ_Population.iSortID = 5;
            } else {
               InGame_Civ_Population.iSortID = 4;
            }

            Game.menuManager.rebuildInGame_Civ_Population();
            InGame_Civ_Population.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GrowthRate"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
      menuElements.add(new Text_TitleBlueSort(iSortID == 6 || iSortID == 7, iSortID == 7, Game.lang.get("Manpower"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL) {
         public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
         }

         public void actionElement() {
            if (InGame_Civ_Population.iSortID == 6) {
               InGame_Civ_Population.iSortID = 7;
            } else {
               InGame_Civ_Population.iSortID = 6;
            }

            Game.menuManager.rebuildInGame_Civ_Population();
            InGame_Civ_Population.lTime = 0L;
         }

         public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList();
            List<MenuElement_HoverElement_Type> nData = new ArrayList();
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
            nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumManpower"), Colors.HOVER_GOLD));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements);
         }
      });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      r0W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
      r1W = (int)((float)(menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
      List<Integer> tProvinces = new ArrayList();

      int toAddID;
      for(toAddID = 0; toAddID < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); ++toAddID) {
         if (!Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(toAddID)).isOccupied()) {
            tProvinces.add(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(toAddID));
         }
      }

      while(tProvinces.size() > 0) {
         toAddID = 0;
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
               if (Game.getProvince((Integer)tProvinces.get(toAddID)).getPopulationTotal() < Game.getProvince((Integer)tProvinces.get(o)).getPopulationTotal()) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 3) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getProvince((Integer)tProvinces.get(toAddID)).getPopulationTotal() > Game.getProvince((Integer)tProvinces.get(o)).getPopulationTotal()) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 4) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getProvince((Integer)tProvinces.get(toAddID)).getGrowthRateWithBonuses() < Game.getProvince((Integer)tProvinces.get(o)).getGrowthRateWithBonuses()) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 5) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getProvince((Integer)tProvinces.get(toAddID)).getGrowthRateWithBonuses() > Game.getProvince((Integer)tProvinces.get(o)).getGrowthRateWithBonuses()) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 6) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getManpowerMaxFromProvinceManpowerLvl((Integer)tProvinces.get(toAddID)) < Game.getManpowerMaxFromProvinceManpowerLvl((Integer)tProvinces.get(o))) {
                  toAddID = o;
               }
            }
         } else if (iSortID == 7) {
            for(o = 1; o < tProvinces.size(); ++o) {
               if (Game.getManpowerMaxFromProvinceManpowerLvl((Integer)tProvinces.get(toAddID)) > Game.getManpowerMaxFromProvinceManpowerLvl((Integer)tProvinces.get(o))) {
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
         menuElements.add(new Text_StaticBG_ID("" + CFG.getNumberWithSpaces("" + Game.getProvince((Integer)tProvinces.get(toAddID)).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(this.getCurrent(), false);
            }
         });
         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
         menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.getProvince((Integer)tProvinces.get(toAddID)).getGrowthRateWithBonuses(), 100) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(this.getCurrent(), false, false);
            }
         });
         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
         menuElements.add(new Text_StaticBG_ID("" + Game.getManpowerMaxFromProvinceManpowerLvl((Integer)tProvinces.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, (Integer)tProvinces.get(toAddID)) {
            public void buildElementHover() {
               this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(this.getCurrent(), false, false);
            }
         });
         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
         tProvinces.remove(toAddID);
      }

      toAddID = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
      menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, toAddID)));
      this.initMenu(new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Population"), false, false, Images.title500) {
         public int getFlagCivID() {
            return InGame_Civ.iActiveCivID;
         }

         public long getTime() {
            return InGame_Civ_Population.lTime2;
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
