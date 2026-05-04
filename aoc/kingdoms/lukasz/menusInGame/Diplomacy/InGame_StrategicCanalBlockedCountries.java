package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Canals.M_StrategicCanal;
import aoc.kingdoms.lukasz.league.canals.StrategicCanal;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalDecisionService;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalInfoButton;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_GreenRed;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_StrategicCanalBlockedCountries extends Menu {
  public static long lTime = 0L;

  public InGame_StrategicCanalBlockedCountries(String canalId) {
    StrategicCanalManager.ensureLoaded();
    final StrategicCanal canal = StrategicCanalManager.getCanal(canalId);
    List<MenuElement> menuElements = new ArrayList<MenuElement>();
    int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth() + CFG.BUTTON_WIDTH / 2;
    int menuHeight = CFG.GAME_HEIGHT / 2;
    int menuX = CFG.GAME_WIDTH / 2 - menuWidth / 2;
    int menuY = Math.min((int)(CFG.GAME_HEIGHT * 0.1F), CFG.GAME_HEIGHT / 2 - ImageManager.getImage(Images.title600).getHeight());
    int contentX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
    int contentY = CFG.PADDING;
    int contentW = menuWidth - contentX * 2;
    int halfW = (contentW - CFG.PADDING) / 2;
    int iconWidth = ImageManager.getImage(Images.vassal).getWidth() + CFG.PADDING * 2;

    if (canal == null) {
      menuElements.add(new Text_StaticBG("Kanal verisi bulunamadi.", CFG.FONT_REGULAR, -1, contentX, contentY, contentW, CFG.BUTTON_HEIGHT2));
      contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
    } else {
      menuElements.add(new StrategicCanalInfoButton("Sahip", StrategicCanalManager.getControllerName(canal), Images.diplomacy, contentX, contentY, halfW, CFG.BUTTON_HEIGHT3, iconWidth) {
            public Color getColorBonus() {
              return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
            }
          });
      menuElements.add(new StrategicCanalInfoButton("Yasakli", canal.blockedCountries.size() + " Ulke", Images.vassal, contentX + halfW + CFG.PADDING, contentY, halfW, CFG.BUTTON_HEIGHT3, iconWidth) {
            public Color getColorBonus() {
              return canal.blockedCountries.isEmpty() ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
            }
          });
      contentY += CFG.BUTTON_HEIGHT3 + CFG.PADDING;

      menuElements.add(new ButtonGame("Dusmanlari Sec", CFG.FONT_REGULAR, -1, contentX, contentY, halfW, true) {
            public void actionElement() {
              if (M_StrategicCanal.blockEnemyCountries(Game.player.iCivID, canal.id)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanalBlockedCountries(canal.id));
              }
            }
          });
      menuElements.add(new ButtonGame("Tumunu Temizle", CFG.FONT_REGULAR, -1, contentX + halfW + CFG.PADDING, contentY, halfW, !canal.blockedCountries.isEmpty()) {
            public void actionElement() {
              if (M_StrategicCanal.clearBlockedCountries(Game.player.iCivID, canal.id)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanalBlockedCountries(canal.id));
              }
            }
          });
      contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;

      int added = 0;
      for (int i = 1; i < Game.getCivsSize(); i++) {
        if (!isSelectableCountry(canal, i)) {
          continue;
        }
        final int targetCivId = i;
        Text_StaticBG_ID_FlagCiv_GreenRed row = new Text_StaticBG_ID_FlagCiv_GreenRed(Game.getCiv(targetCivId).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, contentX, contentY, contentW, CFG.BUTTON_HEIGHT4, targetCivId) {
            public void actionElement() {
              boolean nextState = !StrategicCanalDecisionService.isCountryBlocked(canal, targetCivId);
              if (M_StrategicCanal.setBlockedCountry(Game.player.iCivID, canal.id, targetCivId, nextState)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanalBlockedCountries(canal.id));
              }
            }
          };
        row.setCheckboxState(StrategicCanalDecisionService.isCountryBlocked(canal, targetCivId));
        menuElements.add(row);
        contentY += CFG.BUTTON_HEIGHT4 + CFG.PADDING / 2;
        added++;
      }

      if (added == 0) {
        menuElements.add(new Text_StaticBG("Secilebilecek aktif ulke yok.", CFG.FONT_REGULAR, -1, contentX, contentY, contentW, CFG.BUTTON_HEIGHT2));
        contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
      }
    }

    menuElements.add(new ButtonGame("Kanal Ekranina Don", CFG.FONT_REGULAR, -1, contentX, contentY, contentW, true) {
          public void actionElement() {
            if (canal != null) {
              InGame_StrategicCanals.preferredCanalId = canal.id;
            }
            StrategicCanalPopup.open(new InGame_StrategicCanals());
          }
        });
    contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;

    menuElements.add(new Empty(0, 0, menuWidth, Math.max(contentY, menuHeight + CFG.PADDING * 2)));
    initMenu(new MenuTitleIMG((canal == null) ? "Gecisi Yasak Ulkeler" : canal.displayName + " Yasaklilar", false, false, Images.title600), menuX, menuY, menuWidth, Math.min(Math.max(contentY, CFG.BUTTON_HEIGHT * 9), CFG.GAME_HEIGHT - menuY - CFG.PADDING * 4), menuElements, true, false);
    lTime = CFG.currentTimeMillis;
  }

  private static boolean isSelectableCountry(StrategicCanal canal, int civId) {
    return (canal != null && civId > 0 && civId < Game.getCivsSize() && civId != canal.controllerCountryId && Game.getCiv(civId).getNumOfProvinces() > 0);
  }

  public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
    if (lTime + 60L >= CFG.currentTimeMillis) {
      iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
    }
    Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
    Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
    oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.72F));
    Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
    oSB.setColor(Color.WHITE);
    super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
  }
}
