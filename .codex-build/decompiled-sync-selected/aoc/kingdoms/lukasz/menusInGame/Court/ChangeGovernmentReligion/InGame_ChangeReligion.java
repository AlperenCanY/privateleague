package aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_ChangeReligion extends Menu {
   protected static final int ANIMATION_TIME = 60;
   public static long lTime = 0L;

   public InGame_ChangeReligion() {
      ArrayList var1 = new ArrayList();
      int var2 = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
      int var3 = ImageManager.getImage(Images.title500).getHeight();
      int var4 = ImageManager.getImage(Images.title500).getWidth();
      int var5 = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
      int var6 = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
      int var7 = CFG.PADDING;
      int var9 = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
      int var10 = (int)Math.ceil((double)((float)ImageManager.getImage(Images.gold).getWidth() * 1.5F));
      int var11 = (var4 - var2 * 2 - CFG.PADDING) / 2;
      var1.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, var2, var7, var4 - var2 * 2, true) {
         public void actionElement() {
            Game.menuManager.setVisibleInGame_PopUp(false);
         }
      });
      var7 += ((MenuElement)var1.get(var1.size() - 1)).getHeight() + CFG.PADDING;

      int var12;
      int var13;
      for(var12 = 0; var12 < Game.religionManager.getReligionsSize(); ++var12) {
         int var8 = var2 + Button_Capital.getButtonHeight() + CFG.PADDING;
         var7 += CFG.PADDING;
         var13 = var7 - CFG.PADDING;
         List var14 = Game.religionManager.getMenuElements(var12, var8, var7, var4 - var2 - var8, var9);
         int var15;
         if (var14.isEmpty()) {
            var1.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, var8, var7, var4 - var2 - var8, Button_Capital.getButtonHeight() * 3 / 5));
         } else if (var14.size() == 1) {
            ((MenuElement)var14.get(0)).setHeight(Button_Capital.getButtonHeight() * 3 / 5);
            var1.add((MenuElement)var14.get(0));
         } else {
            for(var15 = 0; var15 < var14.size(); ++var15) {
               if (var15 > 2) {
                  ((MenuElement)var14.get(var15)).setPosX(var2);
                  ((MenuElement)var14.get(var15)).setWidth(var4 - var2 * 2);
               }

               var1.add((MenuElement)var14.get(var15));
            }
         }

         var1.add(new ButtonReligion2(var12, var2, var7, Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight() * 3 / 5) {
            public void actionElement() {
               if (this.religionID != Game.getCiv(Game.player.iCivID).getReligionID()) {
                  InGame_ChangeReligion2.toReligionID = this.religionID;
                  Game.menuManager.rebuildInGame_ChangeReligion2();
               }

            }

            public void buildElementHover() {
               this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, Game.player.iCivID);
            }
         });
         var7 = 0;
         var15 = 0;

         for(int var16 = var1.size(); var15 < var16; ++var15) {
            var7 = Math.max(var7, ((MenuElement)var1.get(var15)).getPosY() + ((MenuElement)var1.get(var15)).getHeight());
         }

         var7 += CFG.PADDING;
         var1.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, var13, var4 - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, var7 - var13));
         var7 += CFG.PADDING;
      }

      var7 = 0;
      var12 = 0;

      for(var13 = var1.size(); var12 < var13; ++var12) {
         if (var7 < ((MenuElement)var1.get(var12)).getPosY() + ((MenuElement)var1.get(var12)).getHeight() + CFG.PADDING * 2) {
            var7 = ((MenuElement)var1.get(var12)).getPosY() + ((MenuElement)var1.get(var12)).getHeight() + CFG.PADDING * 2;
         }
      }

      var6 = CFG.GAME_HEIGHT / 8;
      var12 = Math.min(var7, CFG.GAME_HEIGHT - var6 * 2);
      var1.add(new Empty(0, 0, var4, Math.max(var7, var12)));
      this.initMenu(new MenuTitleIMG_FlagCenter2(Game.getCiv(Game.player.iCivID).getCivName() + ": " + Game.lang.get("Religion"), true, false, Images.title500) {
         public long getTime() {
            return InGame_ChangeReligion.lTime;
         }

         public int getFlagCivID() {
            return Game.player.iCivID;
         }
      }, CFG.GAME_WIDTH / 2 - var4 / 2, var6, var4, var12, var1, false, true);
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
}
