package aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageVassalSaleOffer;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_Message;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_MessageVassalSaleOffer extends Menu {
  public static long lTime = 0L;
  public static String key;

  public InGame_MessageVassalSaleOffer(String nKey) {
    key = nKey;
    List<MenuElement> menuElements = new ArrayList<MenuElement>();
    int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth() + CFG.BUTTON_WIDTH / 2;
    int menuX = CFG.GAME_WIDTH / 2 - menuWidth / 2;
    int menuY = Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - ImageManager.getImage(Images.title600).getHeight());
    int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
    int buttonY = CFG.PADDING;
    int buttonW = menuWidth - buttonX * 2;
    int smallButtonW = (buttonW - CFG.PADDING) / 2;
    int iconWidth = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;

    PMessage pMessage = Game.player.getMessage(key);
    if (pMessage instanceof PMessageVassalSaleOffer) {
      final PMessageVassalSaleOffer saleMessage = (PMessageVassalSaleOffer)pMessage;

      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Satici", Game.getCiv(saleMessage.fromCivID).getCivName(), Images.diplomacy, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT3, iconWidth));
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Vasal Paketi", saleMessage.vassalCivIDs.length + " ulke", Images.vassal, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT3, iconWidth));
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();

      for (int i = 0; i < saleMessage.vassalCivIDs.length; i++) {
        menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Secilen Vasal", Game.getCiv(saleMessage.vassalCivIDs[i]).getCivName(), Images.vassal, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT2, iconWidth)
            {
              public Color getColorBonus() {
                return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
              }
            });
        buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
      }

      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Teklif Fiyati", CFG.getPrecision2(saleMessage.askedPrice, 100), Images.gold, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT2, iconWidth));
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Onerilen Fiyat", CFG.getPrecision2(saleMessage.suggestedPrice, 100), Images.gold, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT2, iconWidth)
          {
            public Color getColorBonus() {
              return Colors.HOVER_GOLD;
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Kabul Ihtimali", saleMessage.acceptancePercent + "%", Images.message, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT2, iconWidth)
          {
            public Color getColorBonus() {
              return saleMessage.acceptanceScore >= 70.0F ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : (saleMessage.acceptanceScore >= 40.0F ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

      menuElements.add(new ButtonGame("Reddet", CFG.FONT_REGULAR, -1, buttonX, buttonY, smallButtonW, true)
          {
            public void actionElement() {
              VassalSaleService.respondToOffer(saleMessage.key, false);
              Game.menuManager.setVisibleInGame_PopUp(false);
              Game.player.removeMessage(saleMessage.key);
            }
          });
      menuElements.add(new ButtonGame("Kabul Et", CFG.FONT_REGULAR, -1, buttonX + smallButtonW + CFG.PADDING, buttonY, smallButtonW, Game.getCiv(Game.player.iCivID).fGold >= saleMessage.askedPrice)
          {
            public void actionElement() {
              if (VassalSaleService.respondToOffer(saleMessage.key, true)) {
                Game.menuManager.setVisibleInGame_PopUp(false);
                Game.player.removeMessage(saleMessage.key);
              }
            }
          });
      buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;
    }

    menuElements.add(new Empty(0, 0, menuWidth, buttonY));
    initMenu((MenuTitle)new MenuTitleIMG_Message("Vasal Satisi", true, false, Images.title600)
        {
          public long getTime() {
            return InGame_MessageVassalSaleOffer.lTime;
          }
        }, menuX, menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2), menuElements, pMessage != null, true);
    lTime = CFG.currentTimeMillis;
  }

  public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
    if (lTime + 60L >= CFG.currentTimeMillis) {
      iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
    }
    Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
    Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
    oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
    Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
    oSB.setColor(Color.WHITE);
    super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
  }
}
