package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Canals.M_StrategicCanal;
import aoc.kingdoms.lukasz.league.canals.CanalDecision;
import aoc.kingdoms.lukasz.league.canals.CanalStatus;
import aoc.kingdoms.lukasz.league.canals.StrategicCanal;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalDecisionButton;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalDecisionService;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalInfoButton;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_StrategicCanals extends Menu {
  public static long lTime = 0L;
  public static String preferredCanalId = null;

  public InGame_StrategicCanals() {
    StrategicCanalManager.ensureLoaded();
    final StrategicCanal canal = resolveCanal();
    List<MenuElement> menuElements = new ArrayList<MenuElement>();
    int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth() + CFG.PADDING * 8;
    int menuHeight = CFG.BUTTON_HEIGHT3 * 8 + CFG.PADDING * 8;
    int menuX = CFG.GAME_WIDTH / 2 - menuWidth / 2;
    int menuY = Math.min((int)(CFG.GAME_HEIGHT * 0.15F), CFG.GAME_HEIGHT / 2 - ImageManager.getImage(Images.title600).getHeight());
    int contentX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
    int contentY = CFG.PADDING;
    int contentW = menuWidth - contentX * 2;
    int iconWidth = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
    int halfW = (contentW - CFG.PADDING) / 2;
    int quarterW = (contentW - CFG.PADDING * 3) / 4;

    if (canal == null) {
      menuElements.add(infoRow("Kanal", "Kontrol ettigin kanal yok", Images.diplomacy, contentX, contentY, contentW, iconWidth, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
      contentY += CFG.BUTTON_HEIGHT3 + CFG.PADDING;
    } else {
      menuElements.add(infoRow("Durum", StrategicCanalManager.getStatusText(canal), Images.message, contentX, contentY, halfW, iconWidth, getStatusColor(canal)));
      menuElements.add(infoRow("Sahip", StrategicCanalManager.getControllerName(canal), Images.diplomacy, contentX + halfW + CFG.PADDING, contentY, halfW, iconWidth, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
      contentY += CFG.BUTTON_HEIGHT3 + CFG.PADDING / 2;

      menuElements.add(infoRow("Ucret", getTransitFeeText(canal), Images.gold, contentX, contentY, halfW, iconWidth, Colors.HOVER_GOLD));
      menuElements.add(infoRow("Yasaklilar", getBlockedCountriesText(canal), Images.vassal, contentX + halfW + CFG.PADDING, contentY, halfW, iconWidth, canal.blockedCountries.isEmpty() ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
      contentY += CFG.BUTTON_HEIGHT3 + CFG.PADDING;

      menuElements.add(new ButtonGame("Yasakli Ulkeler", CFG.FONT_REGULAR, -1, contentX, contentY, halfW, true) {
            public void actionElement() {
              InGame_StrategicCanals.preferredCanalId = canal.id;
              StrategicCanalPopup.open(new InGame_StrategicCanalBlockedCountries(canal.id));
            }
          });
      menuElements.add(new ButtonGame("Dusmanlari Sec", CFG.FONT_REGULAR, -1, contentX + halfW + CFG.PADDING, contentY, halfW, true) {
            public void actionElement() {
              if (M_StrategicCanal.blockEnemyCountries(Game.player.iCivID, canal.id)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING / 2;

      menuElements.add(new ButtonGame("Ucreti Azalt", CFG.FONT_REGULAR, -1, contentX, contentY, quarterW, canDecreaseFee(canal)) {
            public void actionElement() {
              if (M_StrategicCanal.adjustTransitFee(Game.player.iCivID, canal.id, -0.25F)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      menuElements.add(new StrategicCanalDecisionButton("Ucreti Artir", contentX + quarterW + CFG.PADDING, contentY, quarterW, canIncreaseFee(canal) && StrategicCanalDecisionService.canExecuteDecision(Game.player.iCivID, canal, CanalDecision.IncreaseTransitFee)) {
            public void actionElement() {
              if (M_StrategicCanal.adjustTransitFee(Game.player.iCivID, canal.id, 0.25F)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      menuElements.add(new StrategicCanalDecisionButton("D.Tam Kapat", contentX + (quarterW + CFG.PADDING) * 2, contentY, quarterW, StrategicCanalDecisionService.canExecuteDecision(Game.player.iCivID, canal, CanalDecision.CloseToEnemies)) {
            public void actionElement() {
              if (M_StrategicCanal.executeDecision(Game.player.iCivID, canal.id, CanalDecision.CloseToEnemies)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      menuElements.add(new StrategicCanalDecisionButton("Kanali Ac", contentX + (quarterW + CFG.PADDING) * 3, contentY, quarterW, StrategicCanalDecisionService.canExecuteDecision(Game.player.iCivID, canal, CanalDecision.OpenCanal)) {
            public void actionElement() {
              if (M_StrategicCanal.executeDecision(Game.player.iCivID, canal.id, CanalDecision.OpenCanal)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING / 2;

      menuElements.add(new StrategicCanalDecisionButton("Kanali Tamir Et", contentX, contentY, halfW, StrategicCanalDecisionService.canExecuteDecision(Game.player.iCivID, canal, CanalDecision.RepairCanal)) {
            public void actionElement() {
              if (M_StrategicCanal.executeDecision(Game.player.iCivID, canal.id, CanalDecision.RepairCanal)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      menuElements.add(new ButtonGame("Tum Yasaklari Kaldir", CFG.FONT_REGULAR, -1, contentX + halfW + CFG.PADDING, contentY, halfW, !canal.blockedCountries.isEmpty()) {
            public void actionElement() {
              if (M_StrategicCanal.clearBlockedCountries(Game.player.iCivID, canal.id)) {
                InGame_StrategicCanals.preferredCanalId = canal.id;
                StrategicCanalPopup.open(new InGame_StrategicCanals());
              }
            }
          });
      contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
    }

    menuElements.add(new ButtonGame("Pencereyi Kapat", CFG.FONT_REGULAR, -1, contentX, contentY, contentW, true) {
          public void actionElement() {
            StrategicCanalPopup.close();
          }
        });
    contentY += CFG.BUTTON_HEIGHT2 + CFG.PADDING * 2;
    menuElements.add(new Empty(0, 0, menuWidth, Math.max(contentY, menuHeight)));

    initMenu((MenuTitle)new MenuTitleIMG((canal == null) ? "Kanal Kontrolleri" : canal.displayName, false, false, Images.title600), menuX, menuY, menuWidth, Math.max(menuHeight, contentY), menuElements, false, false);
    lTime = CFG.currentTimeMillis;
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

  private static StrategicCanalInfoButton infoRow(String title, String value, int imageId, int posX, int posY, int width, int iconWidth, final Color color) {
    return new StrategicCanalInfoButton(title, value, imageId, posX, posY, width, CFG.BUTTON_HEIGHT3, iconWidth) {
        public Color getColorBonus() {
          return color;
        }
      };
  }

  private static StrategicCanal resolveCanal() {
    if (preferredCanalId != null && preferredCanalId.length() > 0) {
      StrategicCanal preferred = StrategicCanalManager.getCanal(preferredCanalId);
      if (preferred != null) {
        return preferred;
      }
    }
    List<StrategicCanal> canals = StrategicCanalManager.getCanalsControlledBy(Game.player.iCivID);
    return canals.isEmpty() ? null : (StrategicCanal)canals.get(0);
  }

  private static String getTransitFeeText(StrategicCanal canal) {
    int fee = Math.max(100, Math.min(1000, Math.round(100.0F * canal.transitFeeMultiplier)));
    return fee + " G";
  }

  private static Color getStatusColor(StrategicCanal canal) {
    return (canal.status == CanalStatus.Open) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : ((canal.status == CanalStatus.ClosedToEnemies) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
  }

  private static boolean canIncreaseFee(StrategicCanal canal) {
    return (canal != null && canal.canChargeTransitFee && Math.round(100.0F * canal.transitFeeMultiplier) < 1000);
  }

  private static boolean canDecreaseFee(StrategicCanal canal) {
    return (canal != null && canal.canChargeTransitFee && Math.round(100.0F * canal.transitFeeMultiplier) > 100);
  }

  private static String getBlockedCountriesText(StrategicCanal canal) {
    if (canal.blockedCountries == null || canal.blockedCountries.isEmpty()) {
      return "Yok";
    }
    if (canal.blockedCountries.size() == 1) {
      int civId = ((Integer)canal.blockedCountries.get(0)).intValue();
      return (civId > 0 && civId < Game.getCivsSize()) ? Game.getCiv(civId).getCivName() : "1 Ulke";
    }
    return canal.blockedCountries.size() + " Ulke";
  }
}
