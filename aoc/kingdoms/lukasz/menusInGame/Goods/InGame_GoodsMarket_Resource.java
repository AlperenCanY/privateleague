package aoc.kingdoms.lukasz.menusInGame.Goods;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketAssets;
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_GoodsMarket_Resource extends Menu {
  public static long lTime = 0L;
  public static long lTime2 = 0L;
  public static int iActiveCivID = -1;
  public static int iResourceID = -1;
  public static int draftQuantity = 1;
  public static int draftOil = 1;
  public static int draftGold = 5;

  public InGame_GoodsMarket_Resource() {
    List<MenuElement> menuElements = new ArrayList<>();
    int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
    int titleHeight = ImageManager.getImage(Images.title600).getHeight();
    int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
    int menuX = CFG.GAME_WIDTH / 2 - menuWidth / 2;
    int menuY =
        Math.min(
            (int) (CFG.GAME_HEIGHT * 0.2F),
            CFG.GAME_HEIGHT / 2
                - (ImageManager.getImage(Images.insideTop600).getHeight() + titleHeight) / 2);
    int buttonX = paddingLeft;
    int buttonY = CFG.PADDING;
    int rowH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
    int smallW = Math.max(CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 2);
    int valueW = menuWidth - paddingLeft * 2 - smallW * 2 - CFG.PADDING * 2;
    int iconW =
        ImageManager.getImage(LeagueResourceMarketAssets.getMarketButtonImage()).getWidth()
            + CFG.PADDING * 3;

    LeagueResourceMarketManager.Offer currentOffer =
        LeagueResourceMarketManager.getOffer(Game.player.iCivID);
    if (currentOffer != null) {
      draftQuantity = currentOffer.quantity;
      draftOil = currentOffer.oilPerMonth;
      draftGold = currentOffer.goldPerMonth;
    }

    menuElements.add(
        new Text_StaticBG(
            "Aylik Kaynak Teklifi",
            CFG.FONT_BOLD,
            buttonX,
            buttonY,
            menuWidth - paddingLeft * 2,
            rowH));
    buttonY += rowH + CFG.PADDING;

    menuElements.add(
        new ButtonStatsRectIMG_Bonuses(
            "Satis Adedi: ",
            "x" + draftQuantity,
            LeagueResourceMarketAssets.getMarketButtonImage(),
            buttonX,
            buttonY,
            valueW,
            rowH,
            iconW) {
          public String getTextToDraw() {
            setText2("x" + InGame_GoodsMarket_Resource.draftQuantity);
            return this.sText;
          }
        });
    menuElements.add(
        new ButtonStatsRect_Active(
            "-", buttonX + valueW + CFG.PADDING, buttonY, smallW, rowH, CFG.FONT_BOLD) {
          public void actionElement() {
            InGame_GoodsMarket_Resource.draftQuantity =
                Math.max(1, InGame_GoodsMarket_Resource.draftQuantity - InGame_GoodsMarket_Resource.getStep(1));
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    menuElements.add(
        new ButtonStatsRect_Active(
            "+",
            buttonX + valueW + CFG.PADDING + smallW + CFG.PADDING,
            buttonY,
            smallW,
            rowH,
            CFG.FONT_BOLD) {
          public void actionElement() {
            InGame_GoodsMarket_Resource.draftQuantity += InGame_GoodsMarket_Resource.getStep(1);
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    buttonY += rowH + CFG.PADDING;

    menuElements.add(
        new ButtonStatsRectIMG_Bonuses(
            "Petrol / Ay: ",
            "+" + draftOil,
            LeagueResourceMarketAssets.getMarketButtonImage(),
            buttonX,
            buttonY,
            valueW,
            rowH,
            iconW) {
          public String getTextToDraw() {
            setText2("+" + InGame_GoodsMarket_Resource.draftOil);
            return this.sText;
          }
        });
    menuElements.add(
        new ButtonStatsRect_Active(
            "-", buttonX + valueW + CFG.PADDING, buttonY, smallW, rowH, CFG.FONT_BOLD) {
          public void actionElement() {
            InGame_GoodsMarket_Resource.draftOil =
                Math.max(1, InGame_GoodsMarket_Resource.draftOil - InGame_GoodsMarket_Resource.getStep(1));
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    menuElements.add(
        new ButtonStatsRect_Active(
            "+",
            buttonX + valueW + CFG.PADDING + smallW + CFG.PADDING,
            buttonY,
            smallW,
            rowH,
            CFG.FONT_BOLD) {
          public void actionElement() {
            InGame_GoodsMarket_Resource.draftOil += InGame_GoodsMarket_Resource.getStep(1);
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    buttonY += rowH + CFG.PADDING;

    menuElements.add(
        new ButtonStatsRectIMG_Bonuses(
            "Gelir / Ay: ",
            "+" + draftGold,
            Images.gold,
            buttonX,
            buttonY,
            valueW,
            rowH,
            ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 3) {
          public String getTextToDraw() {
            setText2("+" + InGame_GoodsMarket_Resource.draftGold);
            return this.sText;
          }
        });
    menuElements.add(
        new ButtonStatsRect_Active(
            "-", buttonX + valueW + CFG.PADDING, buttonY, smallW, rowH, CFG.FONT_BOLD) {
          public void actionElement() {
            InGame_GoodsMarket_Resource.draftGold =
                Math.max(5, InGame_GoodsMarket_Resource.draftGold - InGame_GoodsMarket_Resource.getStep(5));
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    menuElements.add(
        new ButtonStatsRect_Active(
            "+",
            buttonX + valueW + CFG.PADDING + smallW + CFG.PADDING,
            buttonY,
            smallW,
            rowH,
            CFG.FONT_BOLD) {
          public void actionElement() {
            InGame_GoodsMarket_Resource.draftGold += InGame_GoodsMarket_Resource.getStep(5);
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    buttonY += rowH + CFG.PADDING;

    int actionW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
    menuElements.add(
        new ButtonGame(
            "Teklifi Guncelle",
            CFG.FONT_BOLD,
            -1,
            buttonX,
            buttonY,
            actionW,
            CFG.BUTTON_HEIGHT2,
            true) {
          public void actionElement() {
            if (LeagueResourceMarketManager.publishOfferLocal(
                Game.player.iCivID,
                InGame_GoodsMarket_Resource.draftQuantity,
                InGame_GoodsMarket_Resource.draftOil,
                InGame_GoodsMarket_Resource.draftGold)) {
              Game.menuManager.rebuildInGame_GoodsMarketResource();
            } else {
              Game.menuManager.addToast_Error(
                  "Aylik petrol geliri bu teklifi karsilamiyor",
                  LeagueResourceMarketAssets.getMarketButtonImage());
            }
          }
        });
    menuElements.add(
        new ButtonGame(
            "Teklifi Kaldir",
            CFG.FONT_BOLD,
            -1,
            buttonX + actionW + CFG.PADDING,
            buttonY,
            actionW,
            CFG.BUTTON_HEIGHT2,
            true) {
          public void actionElement() {
            LeagueResourceMarketManager.withdrawOfferLocal(Game.player.iCivID);
            InGame_GoodsMarket_Resource.draftQuantity = 1;
            InGame_GoodsMarket_Resource.draftOil = 1;
            InGame_GoodsMarket_Resource.draftGold = 5;
            Game.menuManager.rebuildInGame_GoodsMarketResource();
          }
        });
    buttonY += CFG.BUTTON_HEIGHT2 + CFG.PADDING * 2;

    menuElements.add(
        new Text_StaticBG(
            "Diger Oyuncu Teklifleri",
            CFG.FONT_BOLD,
            buttonX,
            buttonY,
            menuWidth - paddingLeft * 2,
            rowH));
    buttonY += rowH + CFG.PADDING;

    List<LeagueResourceMarketManager.Offer> offers = LeagueResourceMarketManager.getOffers();
    boolean hasAnyOffer = false;
    for (int i = 0; i < offers.size(); i++) {
      final LeagueResourceMarketManager.Offer offer = offers.get(i);
      if (offer.sellerCivID == Game.player.iCivID) {
        continue;
      }
      hasAnyOffer = true;
      int buyW = CFG.BUTTON_WIDTH + CFG.PADDING * 2;
      int offerW = menuWidth - paddingLeft * 2 - CFG.PADDING - buyW;
      String sellerName = Game.getCiv(offer.sellerCivID).getCivName();
      menuElements.add(
          new ButtonStatsRectIMG_Bonuses(
              sellerName + ": ",
              "x" + offer.quantity + " / +" + offer.oilPerMonth + " petrol / +" + offer.goldPerMonth + " gelir",
              LeagueResourceMarketAssets.getMarketButtonImage(),
              buttonX,
              buttonY,
              offerW,
              rowH,
              iconW));
      menuElements.add(
          new ButtonGame(
              "Al",
              CFG.FONT_BOLD,
              -1,
              buttonX + offerW + CFG.PADDING,
              buttonY,
              buyW,
              rowH,
              true) {
            public void actionElement() {
              if (LeagueResourceMarketManager.buyOfferLocal(
                  Game.player.iCivID, offer.sellerCivID)) {
                Game.menuManager.rebuildInGame_GoodsMarketResource();
              } else {
                Game.menuManager.addToast_Error(
                    "Aylik gelir satin alimi karsilamiyor", LeagueResourceMarketAssets.getMarketButtonImage());
              }
            }
          });
      buttonY += rowH + CFG.PADDING;
    }

    menuElements.add(
        new Text_StaticBG(
            "Aktif Satin Alimlar",
            CFG.FONT_BOLD,
            buttonX,
            buttonY,
            menuWidth - paddingLeft * 2,
            rowH));
    buttonY += rowH + CFG.PADDING;

    List<LeagueResourceMarketManager.Contract> myContracts =
        LeagueResourceMarketManager.getContractsForBuyer(Game.player.iCivID);
    if (myContracts.isEmpty()) {
      menuElements.add(
          new Text_StaticBG(
              "Aktif satin alim yok",
              CFG.FONT_REGULAR,
              buttonX,
              buttonY,
              menuWidth - paddingLeft * 2,
              rowH));
      buttonY += rowH + CFG.PADDING;
    } else {
      for (int i = 0; i < myContracts.size(); i++) {
        final LeagueResourceMarketManager.Contract contract = myContracts.get(i);
        int stopW = CFG.BUTTON_WIDTH + CFG.PADDING * 2;
        int contractW = menuWidth - paddingLeft * 2 - CFG.PADDING - stopW;
        menuElements.add(
            new ButtonStatsRectIMG_Bonuses(
                Game.getCiv(contract.sellerCivID).getCivName() + ": ",
                "+" + contract.oilPerMonth + " petrol / -" + contract.goldPerMonth + " gelir",
                LeagueResourceMarketAssets.getMarketButtonImage(),
                buttonX,
                buttonY,
                contractW,
                rowH,
                iconW));
        menuElements.add(
            new ButtonGame(
                "Durdur",
                CFG.FONT_BOLD,
                -1,
                buttonX + contractW + CFG.PADDING,
                buttonY,
                stopW,
                rowH,
                true) {
              public void actionElement() {
                if (LeagueResourceMarketManager.stopPurchaseLocal(
                    Game.player.iCivID, contract.sellerCivID)) {
                  Game.menuManager.rebuildInGame_GoodsMarketResource();
                }
              }
            });
        buttonY += rowH + CFG.PADDING;
      }
    }

    if (!hasAnyOffer) {
      menuElements.add(
          new Text_StaticBG(
              "Aktif teklif yok",
              CFG.FONT_REGULAR,
              buttonX,
              buttonY,
              menuWidth - paddingLeft * 2,
              rowH));
      buttonY += rowH + CFG.PADDING;
    }

    int menuHeight = Math.min(buttonY + CFG.PADDING, CFG.GAME_HEIGHT - titleHeight - menuY);
    menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));

    initMenu(
        (MenuTitle)
            new MenuTitleIMG("Kaynak Pazari", true, false, Images.title600) {
              public long getTime() {
                return InGame_GoodsMarket_Resource.lTime;
              }
            },
        menuX,
        menuY,
        menuWidth,
        menuHeight,
        menuElements,
        false,
        true);
  }

  public void draw(
      SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
    Renderer.drawBoxCorner(
        oSB,
        getPosX() + iTranslateX,
        getPosY() - getTitle().getHeight() + iTranslateY,
        getWidth(),
        getHeight() + getTitle().getHeight() + CFG.PADDING);
    Renderer.drawMenusBox(
        oSB,
        getPosX() + iTranslateX,
        getPosY() + iTranslateY,
        getWidth(),
        getHeight() + CFG.PADDING,
        false,
        Images.insideTop600,
        Images.insideBot600);
    super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
  }

  public void setVisible(boolean visible) {
    super.setVisible(visible);
    lTime = CFG.currentTimeMillis;
    lTime2 = lTime;
  }

  private static int getStep(int baseStep) {
    return AA_KeyManager.SHIFT_HOLD ? (baseStep * 10) : baseStep;
  }
}
