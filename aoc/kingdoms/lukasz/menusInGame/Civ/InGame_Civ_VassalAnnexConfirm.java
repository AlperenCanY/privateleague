package aoc.kingdoms.lukasz.menusInGame.Civ;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Annex;
import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetControlsMenu;
import aoc.kingdoms.lukasz.league.puppet.LeagueVassalManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_Civ_VassalAnnexConfirm extends Menu {
  public static long lTime = 0L;

  public InGame_Civ_VassalAnnexConfirm() {
    List<MenuElement> menuElements = new ArrayList<>();
    int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
    int menuX = aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2.getOtherMenuPosX_2();
    int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
    int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
    int buttonY = CFG.PADDING;
    int buttonW = menuWidth - buttonX * 2;
    int buttonH = CFG.BUTTON_HEIGHT3;

    if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
      InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
    }

    final Civilization puppet = Game.getCiv(InGame_Civ.iActiveCivID);

    menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Vasal Ilhaki", puppet.getCivName(), Images.vassal, buttonX, buttonY, buttonW, buttonH, ImageManager.getImage(Images.vassal).getWidth() + CFG.PADDING * 2)
        {
          public Color getColorBonus() {
            return Colors.HOVER_GOLD;
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Son Uyari", "Tum iller senin ulkene gececek", Images.provinces, buttonX, buttonY, buttonW, buttonH, ImageManager.getImage(Images.provinces).getWidth() + CFG.PADDING * 2)
        {
          public Color getColorBonus() {
            return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Onayla", "Vasali Ilhak Et", Images.vassal, buttonX, buttonY, buttonW, buttonH, ImageManager.getImage(Images.vassal).getWidth() + CFG.PADDING * 2)
        {
          public void actionElement() {
            if (!LeagueVassalManager.isPlayersPuppet(InGame_Civ.iActiveCivID)) {
              Game.menuManager.addToast_Error("Bu ulke senin puppetin degil.");
              LeaguePuppetControlsMenu.open();
              return;
            }
            if (M_Vassal_Annex.applyAnnex(Game.player.iCivID, InGame_Civ.iActiveCivID, false)) {
              Game.menuManager.rebuildInGame_Civ();
            } else {
              Game.menuManager.addToast_Error("Vasal ilhak edilemedi.");
            }
          }

          public Color getColorBonus() {
            return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Iptal", "Puppet Kontrollerine Don", Images.diplomacy, buttonX, buttonY, buttonW, buttonH, ImageManager.getImage(Images.diplomacy).getWidth() + CFG.PADDING * 2)
        {
          public void actionElement() {
            LeaguePuppetControlsMenu.open();
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, CFG.BUTTON_HEIGHT * 6)));
    initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(puppet.getCivName(), "Vasal Ilhaki", false, false, Images.title500)
        {
          public int getFlagCivID() {
            return InGame_Civ.iActiveCivID;
          }
        }, menuX, menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3), menuElements, true, false);
  }

  public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
    if (lTime + 60L >= CFG.currentTimeMillis) {
      iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
    }
    oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.82F));
    Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
    oSB.setColor(Color.WHITE);
    super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
  }
}
