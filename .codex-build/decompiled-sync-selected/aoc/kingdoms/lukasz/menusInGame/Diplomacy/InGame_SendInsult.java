package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_MeetingRequest;
import aoc.kingdoms.lukasz.league.LeagueAssets;
import aoc.kingdoms.lukasz.map.RulersManager;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
import aoc.kingdoms.lukasz.textures.Image;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

public class InGame_SendInsult extends Menu {
   public static final int ANIMATION_TIME = 60;
   public static long lTime = 0L;
   public static int iCivID = 0;
   public static int selectedMessageID = 0;

   public InGame_SendInsult(int var1) {
      ArrayList var2 = new ArrayList();
      int var3 = CFG.PADDING + Images.boxTitleBORDERWIDTH;
      int var4 = ImageManager.getImage(Images.title600).getHeight();
      int var5 = ImageManager.getImage(Images.insideTop600).getWidth();
      int var6 = CFG.PADDING;
      iCivID = var1;
      selectedMessageID = Math.max(0, Math.min(selectedMessageID, LeagueAssets.getMeetingMessagesSize() - 1));
      int var9 = ImageManager.getImage(LeagueAssets.getMeetingButtonImage()).getWidth() + CFG.PADDING * 4;
      var9 = Math.max(var9, ImageManager.getImage(Images.insultBig).getWidth() + CFG.PADDING * 4);
      int var10 = CFG.PADDING;
      int var11 = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + var10 * 2;
      int var12 = var5 / 2 - var3 - CFG.PADDING * 2 - var9 / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
      var2.add(new ButtonFlag_Diplomacy(Game.player.iCivID, var5 / 2 - var9 / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), var6 + var10, true));
      var2.add(new ButtonFlag_Diplomacy(iCivID, var5 / 2 + var9 / 2 + CFG.PADDING * 2, var6 + var10, true));
      var2.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, var3, var6, var12, var11));
      var2.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, var5 / 2 + var9 / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), var6, var12, var11));
      var2.add(new TextIcon_Diplomacy(this, LeagueAssets.getMeetingButtonImage(), var3, var6, var5 - var3 * 2, var11, var9) {
         public Color getColorBar() {
            return DiplomacyManager.COLOR_ALLIANCE;
         }
      });
      var6 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      int var13 = var3 + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
      int var14 = var5 / 2 - var13 - CFG.PADDING / 2;
      int var15 = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
      int var16 = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
      var2.add(new ButtonStatsRectIMG_Diplomacy("Görüş: " + CFG.getPrecision2(Game.getCiv(iCivID).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, var13, var6, var14 * 2 + CFG.PADDING / 2 * 2, var15, var16, 0));
      var2.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).iCivRankScore, Images.rank, var13, var6 + CFG.PADDING + var15, var14, var15, var16, 0));
      var2.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).iCivRankScore, Images.rank, var13 + CFG.PADDING + var14, var6 + CFG.PADDING + var15, var14, var15, var16, 0));
      var2.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, var13, var6 + (CFG.PADDING + var15) * 2, var14, var15, var16, 0));
      var2.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, var13 + CFG.PADDING + var14, var6 + (CFG.PADDING + var15) * 2, var14, var15, var16, 0));
      RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
      RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
      var2.add(new ButtonRuler_Diplomacy(Game.player.iCivID, var3 + CFG.PADDING, var6));
      var2.add(new ButtonRuler_Diplomacy(this, iCivID, var5 - var3 - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, var6) {
         public Image getRulerImage() {
            return RulersManager.rulerIMG_DiplomacyRight;
         }
      });
      var6 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;

      final int var17;
      for(var17 = 0; var17 < LeagueAssets.getMeetingMessagesSize(); ++var17) {
         var2.add(new Text_Desc(this, LeagueAssets.getMeetingMessage(var17), var3, var6, var5 - var3 * 2) {
            protected Color getColor(boolean var1) {
               return InGame_SendInsult.selectedMessageID == var17 ? Colors.HOVER_POSITIVE : Colors.getColorButtonHover2(var1, this.getIsHovered());
            }

            public void actionElement() {
               InGame_SendInsult.selectedMessageID = var17;
               Game.menuManager.rebuildInGame_SendInsult(InGame_SendInsult.iCivID);
            }

            public int getSFX() {
               return Game.soundsManager.getTab();
            }
         });
         var6 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      }

      var17 = (int)Math.ceil((double)((float)ImageManager.getImage(Images.gold).getWidth() * 1.5F));
      var2.add(new TextBonus("Miras Puanları: ", "0", Images.legacy, var3, var6, (var5 - var3 * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, var17));
      var2.add(new TextBonus("Maliyet: ", "0", Images.diplomacy, var3 + CFG.PADDING + (var5 - var3 * 2 - CFG.PADDING / 2 * 2) / 2, var6, (var5 - var3 * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, var17));
      var6 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      var3 += CFG.PADDING;
      var2.add(new ButtonGame(this, "İptal et", CFG.FONT_REGULAR, -1, var3, var6, (var5 - var3 * 2 - CFG.PADDING / 2 * 2) / 2, true) {
         public void actionElement() {
            Game.menuManager.setVisibleInGame_PopUp(false);
         }
      });
      var2.add(new ButtonGame_ImageSparks(this, LeagueAssets.getMeetingTitle(), CFG.FONT_REGULAR, -1, var3 + CFG.PADDING + (var5 - var3 * 2 - CFG.PADDING / 2 * 2) / 2, var6, (var5 - var3 * 2 - CFG.PADDING / 2 * 2) / 2, true, LeagueAssets.getMeetingButtonImage()) {
         public void actionElement() {
            InGame_SendInsult.confirm();
         }

         public int getSFX() {
            return SoundsManager.SOUND_CLICK_TOP;
         }
      });
      var6 += ((MenuElement)var2.get(var2.size() - 1)).getHeight() + CFG.PADDING;
      int var8 = Math.min(var6, CFG.GAME_HEIGHT - var4 - CFG.PADDING * 4);
      var2.add(new Empty(0, 0, var5, Math.max(var6, var6)));
      this.initMenu(new MenuTitleIMG(this, LeagueAssets.getMeetingTitle(), true, false, Images.title600) {
         public long getTime() {
            return InGame_SendInsult.lTime;
         }
      }, CFG.GAME_WIDTH / 2 - var5 / 2, Math.min((int)((float)CFG.GAME_HEIGHT * 0.08F), CFG.GAME_HEIGHT / 2 - (var8 + var4) / 2), var5, var8, var2, false, true);
   }

   public void draw(SpriteBatch var1, int var2, int var3, boolean var4, Status var5) {
      DiplomacyManager.updateInAnimation();
      if (lTime + 60L >= CFG.currentTimeMillis) {
         var3 = var3 - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((float)(CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
      }

      Renderer.drawBoxCorner(var1, this.getPosX() + var2, this.getPosY() - this.getTitle().getHeight() + var3, this.getWidth(), this.getHeight() + this.getTitle().getHeight() + CFG.PADDING);
      Renderer.drawMenusBox(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), this.getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
      ImageManager.getImage(Images.civInfoOver).draw2(var1, this.getPosX() + var2, this.getPosY() + var3, this.getWidth(), Math.min(this.getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
      super.draw(var1, var2, var3, var4, var5);
   }

   public void setVisible(boolean var1) {
      super.setVisible(var1);
      lTime = CFG.currentTimeMillis;
      DiplomacyManager.updateAnimationTime();
   }

   public static final void confirm() {
      if (M_MeetingRequest.sendMeetingRequest(Game.player.iCivID, iCivID, selectedMessageID)) {
         Game.menuManager.setVisibleInGame_PopUp(false);
      }

   }
}
