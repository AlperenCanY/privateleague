package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleEntryButton;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleInfoButton;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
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
import java.util.Arrays;
import java.util.List;

public class InGame_VassalSaleOffer extends Menu {
  public static long lTime = 0L;
  public static int iBuyerCivID = 0;
  private static final int SAFE_SCROLL_BOTTOM_PADDING = CFG.BUTTON_HEIGHT3 + CFG.PADDING * 3;
  private final int seamCoverX;
  private final int seamCoverW;

  public InGame_VassalSaleOffer(int buyerCivID) {
    List<MenuElement> menuElements = new ArrayList<MenuElement>();
    iBuyerCivID = buyerCivID;

    int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth() + CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2;
    int menuHeightLimit = CFG.GAME_HEIGHT - ImageManager.getImage(Images.title600).getHeight() * 2;
    int menuX = CFG.GAME_WIDTH / 2 - menuWidth / 2;
    int menuY = Math.min((int)(CFG.GAME_HEIGHT * 0.15F), CFG.GAME_HEIGHT / 2 - ImageManager.getImage(Images.title600).getHeight());
    int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
    int buttonY = CFG.PADDING;
    int buttonW = menuWidth - buttonX * 2;
    int middleGap = CFG.PADDING * 2;
    int halfButtonW = (buttonW - middleGap) / 2;
    int rightControlW = (halfButtonW - CFG.PADDING * 2) / 3;
    int iconWidth = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
    int leftColumnX = buttonX;
    int rightColumnX = buttonX + halfButtonW + middleGap;
    int leftColumnY;
    int rightColumnY;
    this.seamCoverX = rightColumnX - CFG.PADDING;
    this.seamCoverW = CFG.PADDING * 2;

    final VassalSaleOffer headerOffer = DiplomacyOfferManager.buildCurrentOffer();
    String buyerName = Game.getCiv(buyerCivID).getCivName();
    List<Integer> vassals = VassalSaleService.getActiveVassals(Game.player.iCivID);

    menuElements.add(new VassalSaleInfoButton("Alici", buyerName, Images.diplomacy, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return Colors.HOVER_GOLD;
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new VassalSaleInfoButton("Durum", VassalSaleService.getBuyerStatusText(Game.player.iCivID, buyerCivID), Images.message, buttonX, buttonY, buttonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return VassalSaleService.canOpenSaleMenu(buyerCivID) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    leftColumnY = buttonY;
    rightColumnY = buttonY;

    menuElements.add(new VassalSaleInfoButton("Vasallarim", vassals.size() + " adet", Images.vassal, leftColumnX, leftColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
          }
        });
    leftColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING / 2;

    menuElements.add(new VassalSaleInfoButton("Ozet", headerOffer != null ? VassalSaleService.getOfferVassalSummary(headerOffer.vassalCivIDs) : "Secim bekleniyor", Images.message, rightColumnX, rightColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return headerOffer != null ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
          }
        });
    rightColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING / 2;

    for (int i = 0; i < vassals.size(); i++) {
      final int vassalCivID = ((Integer)vassals.get(i)).intValue();
      final boolean selected = DiplomacyOfferManager.isSelected(vassalCivID);
      VassalSaleOffer singleOffer = VassalSaleService.createOffer(Game.player.iCivID, buyerCivID, Arrays.asList(Integer.valueOf(vassalCivID)), 0.0F);
      final String valueText = singleOffer != null ? ("Deger " + CFG.getPrecision2(singleOffer.suggestedPrice, 100)) : "Hazir degil";

      menuElements.add(new VassalSaleEntryButton(vassalCivID, selected, Game.getCiv(vassalCivID).getCivName(), valueText, leftColumnX, leftColumnY, halfButtonW, CFG.BUTTON_HEIGHT3 + CFG.PADDING / 2)
          {
            public void actionElement() {
              DiplomacyOfferManager.toggleVassal(vassalCivID);
              DiplomacyOfferManager.reopenCurrentOffer();
            }
          });
      leftColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING / 2;
    }
    leftColumnY += SAFE_SCROLL_BOTTOM_PADDING;

    final VassalSaleOffer currentOffer = DiplomacyOfferManager.buildCurrentOffer();
    menuElements.add(new VassalSaleInfoButton("Secilen", currentOffer != null ? VassalSaleService.getOfferVassalSummary(currentOffer.vassalCivIDs) : "Vasal secilmedi", Images.vassal, rightColumnX, rightColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return currentOffer != null ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
          }
        });
    rightColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING / 2;

    menuElements.add(new VassalSaleInfoButton("Kabul", currentOffer != null ? (currentOffer.acceptancePercent + "%") : "0%", Images.message, rightColumnX, rightColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            if (currentOffer == null) {
              return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
            }
            return currentOffer.isHighChance() ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : (currentOffer.isMediumChance() ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
          }
        });
    rightColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING / 2;

    menuElements.add(new VassalSaleInfoButton("Oneri", currentOffer != null ? CFG.getPrecision2(currentOffer.suggestedPrice, 100) : "0", Images.gold, rightColumnX, rightColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return Colors.HOVER_GOLD;
          }
        });
    rightColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING / 2;

    menuElements.add(new VassalSaleInfoButton("Adet", currentOffer != null ? (currentOffer.getVassalCount() + "") : "0", Images.diplomacy, rightColumnX, rightColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return currentOffer != null ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
          }
        });
    rightColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new VassalSaleInfoButton("Fiyat", CFG.getPrecision2(DiplomacyOfferManager.enteredPrice > 0.0F ? DiplomacyOfferManager.enteredPrice : DiplomacyOfferManager.DEFAULT_ENTERED_PRICE, 100), Images.gold, rightColumnX, rightColumnY, halfButtonW, CFG.BUTTON_HEIGHT3, iconWidth)
        {
          public Color getColorBonus() {
            return Colors.HOVER_GOLD;
          }
        });
    rightColumnY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

    menuElements.add(new ButtonGame("-1000", CFG.FONT_REGULAR, -1, rightColumnX, rightColumnY, rightControlW, true)
        {
          public void actionElement() {
            DiplomacyOfferManager.changeEnteredPrice(-1000.0F);
            DiplomacyOfferManager.reopenCurrentOffer();
          }
        });
    menuElements.add(new ButtonGame("-100", CFG.FONT_REGULAR, -1, rightColumnX + rightControlW + CFG.PADDING, rightColumnY, rightControlW, true)
        {
          public void actionElement() {
            DiplomacyOfferManager.changeEnteredPrice(-100.0F);
            DiplomacyOfferManager.reopenCurrentOffer();
          }
        });
    menuElements.add(new ButtonGame("+100", CFG.FONT_REGULAR, -1, rightColumnX + (rightControlW + CFG.PADDING) * 2, rightColumnY, rightControlW, true)
        {
          public void actionElement() {
            DiplomacyOfferManager.changeEnteredPrice(100.0F);
            DiplomacyOfferManager.reopenCurrentOffer();
          }
        });
    rightColumnY += CFG.BUTTON_HEIGHT2 + CFG.PADDING / 2;

    menuElements.add(new ButtonGame("+1000", CFG.FONT_REGULAR, -1, rightColumnX, rightColumnY, rightControlW, true)
        {
          public void actionElement() {
            DiplomacyOfferManager.changeEnteredPrice(1000.0F);
            DiplomacyOfferManager.reopenCurrentOffer();
          }
        });
    menuElements.add(new ButtonGame("1000", CFG.FONT_REGULAR, -1, rightColumnX + rightControlW + CFG.PADDING, rightColumnY, rightControlW, true)
        {
          public void actionElement() {
            DiplomacyOfferManager.resetEnteredPriceToDefault();
            DiplomacyOfferManager.reopenCurrentOffer();
          }
        });
    menuElements.add(new ButtonGame("Maks", CFG.FONT_REGULAR, -1, rightColumnX + (rightControlW + CFG.PADDING) * 2, rightColumnY, rightControlW, true)
        {
          public void actionElement() {
            if (currentOffer != null) {
              DiplomacyOfferManager.setEnteredPrice(currentOffer.suggestedPrice * 2.0F);
              DiplomacyOfferManager.reopenCurrentOffer();
            }
          }
        });
    rightColumnY += CFG.BUTTON_HEIGHT2 + CFG.PADDING;

    menuElements.add(new ButtonGame("Iptal", CFG.FONT_REGULAR, -1, rightColumnX, rightColumnY, (halfButtonW - CFG.PADDING) / 2, true)
        {
          public void actionElement() {
            Game.menuManager.setVisibleInGame_PopUp(false);
          }
        });
    final VassalSaleOffer submitOffer = DiplomacyOfferManager.buildCurrentOffer();
    menuElements.add(new ButtonGame("Gonder !", CFG.FONT_REGULAR, -1, rightColumnX + (halfButtonW - CFG.PADDING) / 2 + CFG.PADDING, rightColumnY, (halfButtonW - CFG.PADDING) / 2, submitOffer != null && VassalSaleService.canOpenSaleMenu(buyerCivID))
        {
          public void actionElement() {
            VassalSaleService.submitCurrentOffer();
          }
        });
    rightColumnY += CFG.BUTTON_HEIGHT2 + SAFE_SCROLL_BOTTOM_PADDING;
    buttonY = Math.max(leftColumnY, rightColumnY);

    menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeightLimit + SAFE_SCROLL_BOTTOM_PADDING)));
    initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(buyerName, "Vasal Satisi", false, false, Images.title600)
        {
          public int getFlagCivID() {
            return InGame_VassalSaleOffer.iBuyerCivID;
          }
        }, menuX, menuY, menuWidth, Math.min(buttonY, menuHeightLimit), menuElements, false, true);
    lTime = CFG.currentTimeMillis;
  }

  public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
    if (lTime + 60L >= CFG.currentTimeMillis) {
      iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
    }
    Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
    Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
    oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
    Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
    oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.92F));
    Images.pix.draw(oSB, getPosX() + this.seamCoverX + iTranslateX, getPosY() + iTranslateY, this.seamCoverW, getHeight());
    oSB.setColor(Color.WHITE);
    super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
  }
}
