package aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeReligion;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_ChangeReligion2 extends Menu {
   protected static final int ANIMATION_TIME = 60;
   public static long lTime = 0L;
   public static int toReligionID = 0;

   public InGame_ChangeReligion2() {
      ArrayList var1 = new ArrayList();
      int var2 = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
      int var3 = ImageManager.getImage(Images.title500).getHeight();
      int var4 = ImageManager.getImage(Images.title500).getWidth();
      int var5 = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
      int var6 = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
      int var7 = CFG.PADDING;
      int var9 = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
      int var8 = var2 + Button_Capital.getButtonHeight() + CFG.PADDING;
      var7 += CFG.PADDING;
      int var10 = var7 - CFG.PADDING;
      List var11 = Game.religionManager.getMenuElements(toReligionID, var8, var7, var4 - var2 - var8, var9);
      int var12;
      if (var11.isEmpty()) {
         var1.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var8, var7, var4 - var2 - var8, Button_Capital.getButtonHeight() * 3 / 5));
      } else if (var11.size() == 1) {
         ((MenuElement)var11.get(0)).setHeight(Button_Capital.getButtonHeight() * 3 / 5);
         var1.add((MenuElement)var11.get(0));
      } else {
         for(var12 = 0; var12 < var11.size(); ++var12) {
            if (var12 > 2) {
               ((MenuElement)var11.get(var12)).setPosX(var2);
               ((MenuElement)var11.get(var12)).setWidth(var4 - var2 * 2);
            }

            var1.add((MenuElement)var11.get(var12));
         }
      }

      var1.add(new ButtonReligion2(toReligionID, var2, var7, Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight() * 3 / 5) {
         public void buildElementHover() {
            this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, Game.player.iCivID);
         }
      });
      var7 = 0;
      var12 = 0;

      int var13;
      for(var13 = var1.size(); var12 < var13; ++var12) {
         var7 = Math.max(var7, ((MenuElement)var1.get(var12)).getPosY() + ((MenuElement)var1.get(var12)).getHeight());
      }

      var7 += CFG.PADDING;
      var1.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, var10, var4 - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, var7 - var10));
      var7 += CFG.PADDING;
      var12 = (int)Math.ceil((double)((float)ImageManager.getImage(Images.gold).getWidth() * 1.5F));
      var13 = (var4 - var2 * 2 - CFG.PADDING) / 2;
      var1.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST, 10), Images.gold, var2, var7, var13, CFG.TEXT_HEIGHT + CFG.PADDING * 6, var12));
      var1.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST_LEGACY, 10), Images.legacy, var2 + var13 + CFG.PADDING, var7, var13, CFG.TEXT_HEIGHT + CFG.PADDING * 6, var12));
      var7 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + CFG.PADDING * 2;
      var1.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, var2, var7, (var4 - var2 * 2 - CFG.PADDING) / 2, true) {
         public void actionElement() {
            Game.menuManager.setVisibleInGame_PopUp(false);
         }
      });
      var1.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, var2 + (var4 - var2 * 2 - CFG.PADDING) / 2 + CFG.PADDING, var7, (var4 - var2 * 2 - CFG.PADDING) / 2, true) {
         public void actionElement() {
            InGame_ChangeReligion2.confirm();
         }

         public void buildElementHover() {
            this.menuElementHover = Game.religionManager.getHoverReligion(InGame_ChangeReligion2.toReligionID, Game.player.iCivID);
         }
      });
      int var10000 = var7 + ((MenuElement)var1.get(var1.size() - 1)).getHeight() + CFG.PADDING;
      var7 = 0;
      int var14 = 0;

      for(int var15 = var1.size(); var14 < var15; ++var14) {
         if (var7 < ((MenuElement)var1.get(var14)).getPosY() + ((MenuElement)var1.get(var14)).getHeight() + CFG.PADDING * 2) {
            var7 = ((MenuElement)var1.get(var14)).getPosY() + ((MenuElement)var1.get(var14)).getHeight() + CFG.PADDING * 2;
         }
      }

      var6 = CFG.GAME_HEIGHT / 8;
      var14 = Math.min(var7, CFG.GAME_HEIGHT - var6 * 2);
      var1.add(new Empty(0, 0, var4, Math.max(var7, var14)));
      this.initMenu(new MenuTitleIMG_FlagCenter2(Game.getCiv(Game.player.iCivID).getCivName() + ": " + Game.religionManager.getReligion(toReligionID).Name, true, false, Images.title500) {
         public long getTime() {
            return InGame_ChangeReligion2.lTime;
         }

         public int getFlagCivID() {
            return Game.player.iCivID;
         }
      }, CFG.GAME_WIDTH / 2 - var4 / 2, var6, var4, var14, var1, false, true);
      this.drawScrollPositionAlways = false;
   }

   public void draw(SpriteBatch var1, int var2, int var3, boolean var4, Status var5) {
      if (lTime + 60L >= CFG.currentTimeMillis) {
         var3 = var3 - CFG.BUTTON_HEIGHT + (int)((float)CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
      }

      Renderer.drawBoxCorner(var1, this.getPosX() + var2, this.getPosY() - this.getTitle().getHeight() + var3, this.getWidth(), this.getHeight() + this.getTitle().getHeight() + CFG.PADDING);
      Renderer.drawMenusBox(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), this.getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
      ImageManager.getImage(Images.civInfoOver).draw2(var1, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + var2, this.getPosY() + var3, this.getWidth(), Math.min(this.getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
      super.draw(var1, var2, var3, var4, var5);
   }

   public void setVisible(boolean var1) {
      super.setVisible(var1);
      lTime = CFG.currentTimeMillis;
   }

   public static void confirm() {
      if (Game.getCiv(Game.player.iCivID).getReligionID() == toReligionID) {
         Game.menuManager.addToast_Error(Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID()).Name + " == " + Game.religionManager.getReligion(toReligionID).Name);
      } else if (Game.getCiv(Game.player.iCivID).fGold < GameValues.religion.CHANGE_RELIGION_COST) {
         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST, 10), Images.gold);
      } else if (Game.getCiv(Game.player.iCivID).fLegacy < GameValues.religion.CHANGE_RELIGION_COST_LEGACY) {
         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST_LEGACY, 10), Images.legacy);
      } else if (M_ChangeReligion.changeReligion(Game.player.iCivID, toReligionID, false)) {
         if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
            Game.menuManager.rebuildInGame_Government();
            Game.menuManager.setVisibleInGame_Court(true);
            InGame_Court.lTime = 0L;
         }

         InGame_Info.iCivID = Game.player.iCivID;
         InGame_Info.iCivID2 = Game.player.iCivID;
         Game.menuManager.rebuildInGame_Info(Game.lang.get("Religion"), Game.religionManager.getReligion(toReligionID).Name);
         InGame_Info.imgID = Images.infoCrown;
         Game.menuManager.setVisibleInGame_PopUp(false);
      }

   }
}
