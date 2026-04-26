package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SellProvince;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

public class InGame_SellProvince extends Menu {
   public static final int ANIMATION_TIME = 60;
   public static long lTime = 0L;
   public static int sellToCivID = 0;

   public InGame_SellProvince(int var1) {
      ArrayList var2 = new ArrayList();
      int var3 = CFG.PADDING + Images.boxTitleBORDERWIDTH;
      int var4 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
      int var5 = ImageManager.getImage(Images.insideTop500).getWidth();
      int var6 = InGame_CourtOptions2.getOtherMenuPosX_2();
      int var7 = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
      int var8 = CFG.PADDING * 2;
      int var9 = CFG.PADDING;
      sellToCivID = var1;
      int var11 = ImageManager.getImage(Images.gold).getWidth();
      var9 += CFG.PADDING;
      var2.add(new ButtonFlag(sellToCivID, var4, var9, true) {
         public void actionElement() {
         }

         public int getFlagCivID() {
            return InGame_SellProvince.sellToCivID;
         }
      });
      int var10 = var4 + ((MenuElement)var2.get(var2.size() - 1)).getWidth() + CFG.PADDING;
      int var12 = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
      var2.add(new Text_StaticBG_RulerTitle(Game.getCiv(sellToCivID).getCivName(), var10, var9, var5 - var10 - var4, var12) {
         public void actionElement() {
         }
      });
      var2.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Provinces") + ": ", "" + Game.getCiv(sellToCivID).getNumOfProvinces(), Images.provinces, var10, var9 + var12 + CFG.PADDING, var5 - var10 - var4, var12, var11) {
         public Color getColorBonus() {
            return Colors.HOVER_GOLD;
         }

         public String getText2() {
            return "" + Game.getCiv(InGame_SellProvince.sellToCivID).getNumOfProvinces();
         }
      });
      var10 = var3;
      var9 += ButtonFlag_Formable.getButtonHeight() + CFG.PADDING;
      var2.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(var3, var9 - ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2, var5 - var3 * 2, ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2));
      var9 += CFG.PADDING;
      var2.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, var3, var9, var5 - var3 * 2, true) {
         public void actionElement() {
            Game.menuManager.setVisibleInGame_PopUp(false);
            Game.menuManager.rebuildInGame_Civ(true);
         }
      });
      var9 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      var2.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("SellProvinces") + ": " + Game.lang.get("ChooseAProvince"), Images.provinces, var3, var9, var5 - var3 * 2, CFG.BUTTON_HEIGHT3, var11, 0, true) {
         public void actionElement() {
            if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
            } else {
               Game.gameActiveProvince.resetLastActiveProvince();
               Game.setActiveProvinceID(-1);
               Game.menuManager.setVisibleInGame_ProvinceInfo(false);
               Game.mapModes.setActiveViewID(Game.mapModes.MODE_SELL_PROVINCES);
            }

         }

         protected Color getColor(boolean var1) {
            return Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES ? Colors.HOVER_GOLD : super.getColor(var1);
         }

         public void buildElementHover() {
            ArrayList var1 = new ArrayList();
            ArrayList var2 = new ArrayList();
            var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SellProvinces") + ": " + Game.lang.get("ChooseAProvince"), Colors.HOVER_GOLD));
            var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
            var1.add(new MenuElement_HoverElement(var2));
            var2.clear();
            this.menuElementHover = new MenuElement_Hover(var1, true);
         }
      });
      var9 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      ArrayList var13 = new ArrayList();

      int var14;
      for(var14 = 0; var14 < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); ++var14) {
         if (Game.getCiv(Game.player.iCivID).getProvinceID(var14) != Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) {
            var13.add(Game.getCiv(Game.player.iCivID).getProvinceID(var14));
         }
      }

      var14 = (int)((float)(var5 - Images.boxTitleBORDERWIDTH) * 0.25F);
      int var15 = (int)((float)(var5 - var3 * 2 - CFG.PADDING) * 0.75F);
      int var16 = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
      var2.add(new Text_Title_v2Center(Game.lang.get("Provinces"), -1, Images.boxTitleBORDERWIDTH, var9, var5 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
      var9 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      int var17;
      if (var13.isEmpty()) {
         var2.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var3, var9, var5 - var3 * 2, CFG.BUTTON_HEIGHT4));
         var9 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      } else {
         while(var13.size() > 0) {
            var17 = 0;
            int var18 = 1;

            for(int var19 = var13.size(); var18 < var19; ++var18) {
               if (CFG.compareAlphabetic_TwoString(Game.getProvince((Integer)var13.get(var17)).getProvinceName(), Game.getProvince((Integer)var13.get(var18)).getProvinceName())) {
                  var17 = var18;
               }
            }

            var2.add(new Text_StaticBG_ID_Flag(Game.getProvince((Integer)var13.get(var17)).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, var10, var9, var15, var16, (Integer)var13.get(var17), false) {
               boolean confirm = false;

               public void actionElement() {
                  if (this.confirm) {
                     if (InGame_SellProvince.getSellProvince(this.getCurrent())) {
                        InGame_Info.iCivID = Game.player.iCivID;
                        InGame_Info.iCivID2 = InGame_SellProvince.sellToCivID;
                        Game.menuManager.rebuildInGame_Info(Game.lang.get("ProvinceSold"), Game.getProvince(this.getCurrent()).getProvinceName());
                        InGame_Info.imgID = Images.infoCrown;
                        Game.menuManager.rebuildInGame_SellProvince(InGame_SellProvince.sellToCivID);
                     }
                  } else {
                     this.confirm = true;
                     this.setText(Game.lang.get("Confirm") + ": " + this.getText());
                  }

               }

               public void actionElementPPM() {
                  this.confirm = false;
                  this.setText(Game.getProvince(this.getCurrent()).getProvinceName());
                  Game.mapCoords.centerToProvinceID(this.getCurrent());
               }

               public int getFlagID() {
                  return Game.getProvince(this.getCurrent()).peaceTreatyIsTaken ? Game.player.iCivID : super.getFlagID();
               }

               protected Color getColor(boolean var1) {
                  return this.confirm && Game.getProvince(this.getCurrent()).getCivID() != InGame_SellProvince.sellToCivID ? Colors.getColorNegative(var1, this.getIsHovered()) : super.getColor(var1);
               }

               public void buildElementHover() {
                  ArrayList var1 = new ArrayList();
                  ArrayList var2 = new ArrayList();
                  var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SellProvince") + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
                  var2.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(this.getCurrent()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
                  var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(this.getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(this.getCurrent()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Line());
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(InGame_SellProvince.getSellProvince_Gold(this.getCurrent()), 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  this.menuElementHover = new MenuElement_Hover(var1);
               }
            });
            var10 += ((MenuElement)var2.get(var2.size() - 1)).getWidth() + CFG.PADDING;
            var2.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(getSellProvince_Gold((Integer)var13.get(var17)), 100), Images.gold, var10, var9, var14, var16, ImageManager.getImage(Images.gold).getWidth(), (Integer)var13.get(var17)) {
               public void actionElement() {
               }

               public void buildElementHover() {
                  ArrayList var1 = new ArrayList();
                  ArrayList var2 = new ArrayList();
                  var2.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(this.getCurrent()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
                  var2.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(this.getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(this.getCurrent()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Line());
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  var2.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(InGame_SellProvince.getSellProvince_Gold(this.getCurrent()), 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
                  var1.add(new MenuElement_HoverElement(var2));
                  var2.clear();
                  this.menuElementHover = new MenuElement_Hover(var1);
               }
            });
            var10 = var3;
            var9 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
            var13.remove(var17);
         }
      }

      for(var17 = var2.size() - 1; var17 >= 0; --var17) {
         var9 = Math.max(var9, ((MenuElement)var2.get(var17)).getPosY() + ((MenuElement)var2.get(var17)).getHeight() + CFG.PADDING);
      }

      var17 = Math.min(var9, CFG.GAME_HEIGHT - var7 - CFG.PADDING * 3);
      var2.add(new Empty(0, 0, var5, Math.max(var9, var9)));
      this.initMenu(new MenuTitleIMG(Game.lang.get("SellProvince"), true, false, Images.title500) {
         public long getTime() {
            return InGame_SellProvince.lTime;
         }
      }, var6, var7, var5, var17, var2, false, true);
   }

   public void draw(SpriteBatch var1, int var2, int var3, boolean var4, Status var5) {
      DiplomacyManager.updateInAnimation();
      if (lTime + 60L >= CFG.currentTimeMillis) {
         var2 = var2 - CFG.BUTTON_WIDTH + (int)((float)CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
      }

      Renderer.drawBoxCorner(var1, this.getPosX() + var2, this.getPosY() - this.getTitle().getHeight() + var3, this.getWidth(), this.getHeight() + this.getTitle().getHeight() + CFG.PADDING);
      Renderer.drawMenusBox(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), this.getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
      ImageManager.getImage(Images.rulerOver).draw2(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), Math.min(this.getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
      super.draw(var1, var2, var3, var4, var5);
   }

   public void setVisible(boolean var1) {
      super.setVisible(var1);
      lTime = CFG.currentTimeMillis;
      DiplomacyManager.updateAnimationTime();
      if (!var1 && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
         Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
      }

   }

   public void actionCloseMenu() {
      super.actionCloseMenu();
      if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES) {
         Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
      }

   }

   public static boolean getSellProvince(int var0) {
      return sellToCivID > 0 && sellToCivID != Game.player.iCivID ? M_SellProvince.applySellProvince(Game.player.iCivID, sellToCivID, var0, false) : false;
   }

   public static float getSellProvince_Gold(int var0) {
      return Game.getProvince(var0).fProvinceValue * GameValues.diplomacy.SELL_PROVINCE_GOLD_PER_PROVINCE_VALUE;
   }
}
