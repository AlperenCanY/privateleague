package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AnnexedByCivilization;
import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageVassalSaleOffer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerOffer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerResponse;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.ArrayList;
import java.util.List;

public final class VassalSaleService {
  public static final int RELATION_GAIN_ON_SALE = 6;
  public static final int MESSAGE_EXPIRE_TURNS = 8;

  private VassalSaleService() {}

  public static boolean hasSellableVassals(int sellerCivID) {
    return !getActiveVassals(sellerCivID).isEmpty();
  }

  public static List<Integer> getActiveVassals(int sellerCivID) {
    List<Integer> result = new ArrayList<Integer>();
    try {
      for (int i = 0; i < Game.getCiv(sellerCivID).diplomacy.iVassalsSize; i++) {
        int vassalCivID = Game.getCiv(sellerCivID).diplomacy.lVassals.get(i).c;
        if (isValidLordPuppetPair(sellerCivID, vassalCivID) && Game.getCiv(vassalCivID).getNumOfProvinces() > 0) {
          result.add(Integer.valueOf(vassalCivID));
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return result;
  }

  public static int getDefaultVassal(int sellerCivID) {
    List<Integer> vassals = getActiveVassals(sellerCivID);
    return vassals.isEmpty() ? -1 : ((Integer)vassals.get(0)).intValue();
  }

  public static boolean canOpenSaleMenu(int buyerCivID) {
    return hasSellableVassals(Game.player.iCivID) && isValidBuyer(Game.player.iCivID, buyerCivID);
  }

  public static boolean isValidBuyer(int sellerCivID, int buyerCivID) {
    if (buyerCivID <= 0 || buyerCivID == sellerCivID) {
      return false;
    }
    if (Game.getCiv(buyerCivID).getNumOfProvinces() <= 0) {
      return false;
    }
    if (Game.getCiv(buyerCivID).getPuppetOfCivID() != buyerCivID) {
      return false;
    }
    if (DiplomacyManager.isAtWar(sellerCivID, buyerCivID)) {
      return false;
    }
    if (CooldownManager.isBuyerOnCooldown(sellerCivID, buyerCivID)) {
      return false;
    }
    return true;
  }

  public static String getBuyerStatusText(int sellerCivID, int buyerCivID) {
    if (!hasSellableVassals(sellerCivID)) {
      return "Aktif vasalin yok";
    }
    if (buyerCivID <= 0 || buyerCivID == sellerCivID) {
      return "Gecersiz alici";
    }
    if (Game.getCiv(buyerCivID).getNumOfProvinces() <= 0) {
      return "Alici devlet dagilmis";
    }
    if (Game.getCiv(buyerCivID).getPuppetOfCivID() != buyerCivID) {
      return "Alici bagimsiz degil";
    }
    if (DiplomacyManager.isAtWar(sellerCivID, buyerCivID)) {
      return "Savas halindesiniz";
    }
    if (CooldownManager.isBuyerOnCooldown(sellerCivID, buyerCivID)) {
      return "Cooldown: " + CooldownManager.getBuyerCooldownLeft(sellerCivID, buyerCivID) + " tur";
    }
    return "Teklif gonderilebilir";
  }

  public static VassalSaleOffer createOffer(int sellerCivID, int buyerCivID, List<Integer> vassalCivIDs, float askedPrice) {
    if (vassalCivIDs == null || vassalCivIDs.isEmpty()) {
      return null;
    }
    if (!isValidBuyer(sellerCivID, buyerCivID)) {
      return null;
    }

    float economyValue = 0.0F;
    float populationValue = 0.0F;
    float resourceValue = 0.0F;
    float strategicValue = 0.0F;
    float vassalValue = 0.0F;
    int[] ids = new int[vassalCivIDs.size()];

    for (int i = 0; i < vassalCivIDs.size(); i++) {
      int vassalCivID = ((Integer)vassalCivIDs.get(i)).intValue();
      if (!isValidLordPuppetPair(sellerCivID, vassalCivID) || CooldownManager.isVassalOnCooldown(vassalCivID)) {
        return null;
      }
      ids[i] = vassalCivID;
      economyValue += VassalValueCalculator.getEconomyValue(vassalCivID);
      populationValue += VassalValueCalculator.getPopulationValue(vassalCivID);
      resourceValue += VassalValueCalculator.getResourceValue(vassalCivID);
      strategicValue += VassalValueCalculator.getStrategicValue(vassalCivID, buyerCivID);
      vassalValue += VassalValueCalculator.getTotalValue(vassalCivID, buyerCivID);
    }

    float suggestedPrice = VassalValueCalculator.getSuggestedPrice(vassalCivIDs, buyerCivID);
    float normalizedPrice = Math.max(1.0F, askedPrice <= 0.0F ? suggestedPrice : askedPrice);
    float acceptanceScore = VassalSaleAI.calculateAcceptanceScore(sellerCivID, buyerCivID, vassalCivIDs, normalizedPrice);
    int acceptancePercent = VassalSaleAI.getAcceptancePercent(acceptanceScore);
    return new VassalSaleOffer(CFG.extraRandomTag(), sellerCivID, buyerCivID, ids, normalizedPrice, suggestedPrice, vassalValue, economyValue, populationValue, resourceValue, strategicValue, acceptanceScore, acceptancePercent, Math.max(Game_Calendar.TURN_ID, Game_Calendar.TURN_ID_HOST));
  }

  public static boolean submitCurrentOffer() {
    VassalSaleOffer offer = DiplomacyOfferManager.buildCurrentOffer();
    if (offer == null) {
      Game.menuManager.addToast_Error("Vasal satis teklifi hazirlanamadi.");
      return false;
    }
    return submitOffer(offer);
  }

  public static boolean submitOffer(VassalSaleOffer offer) {
    if (offer == null) {
      return false;
    }
    if (!validateOfferVassals(offer)) {
      Game.menuManager.addToast_Error("Secilen vasallardan biri artik uygun degil.");
      return false;
    }
    if (!isValidBuyer(offer.sellerCivID, offer.buyerCivID)) {
      Game.menuManager.addToast_Error("Bu aliciya simdi teklif gonderemezsin.");
      return false;
    }

    if (M_Players.isPlayer(offer.buyerCivID)) {
      DiplomacyOfferManager.registerPendingOffer(offer);
      if (SteamMultiManager.isHost()) {
        sendOfferToPlayer(offer);
      } else {
        M_Vassal_Sell.requestPlayerOffer(offer);
      }
      Game.menuManager.addToastPositive("Vasal Satisi", "Teklif gonderildi", Images.message);
      VassalSalePopup.close();
      return true;
    }

    if (Game.getCiv(offer.buyerCivID).fGold < offer.askedPrice) {
      startCooldownForOffer(offer);
      Game.menuManager.addToast_Error("Alicinin yeterli altini yok.");
      return false;
    }

    if (!VassalSaleAI.shouldAccept(offer.sellerCivID, offer.buyerCivID, offer.vassalCivIDs, offer.askedPrice)) {
      startCooldownForOffer(offer);
      Game.menuManager.addToast_Error("Teklif reddedildi.");
      VassalSalePopup.close();
      return false;
    }

    boolean out = M_Vassal_Sell.applySell(offer.sellerCivID, offer.vassalCivIDs, offer.buyerCivID, offer.askedPrice, false);
    if (out) {
      VassalSalePopup.close();
    }
    return out;
  }

  public static void sendOfferToPlayer(VassalSaleOffer offer) {
    DiplomacyOfferManager.registerPendingOffer(offer);
    if (offer.buyerCivID == Game.player.iCivID) {
      Game.player.addMessage(new PMessageVassalSaleOffer(offer));
      Game.menuManager.addToastPositive("Vasal Satisi", Game.getCiv(offer.sellerCivID).getCivName() + " teklif gonderdi", Images.message);
    } else {
      M_Vassal_Sell_PlayerOffer.sendToBuyer(offer);
    }
  }

  public static boolean respondToOffer(String offerKey, boolean accepted) {
    VassalSaleOffer offer = DiplomacyOfferManager.getPendingOffer(offerKey);
    if (offer == null) {
      return false;
    }
    if (!SteamMultiManager.isHost()) {
      M_Vassal_Sell_PlayerResponse.requestResponse(offerKey, accepted);
      DiplomacyOfferManager.removePendingOffer(offerKey);
      return true;
    }
    return resolvePendingOfferHost(offerKey, accepted);
  }

  public static boolean resolvePendingOfferHost(String offerKey, boolean accepted) {
    VassalSaleOffer offer = DiplomacyOfferManager.getPendingOffer(offerKey);
    if (offer == null) {
      return false;
    }
    if (accepted) {
      M_Vassal_Sell.serializeCommand(offer.sellerCivID, offer.vassalCivIDs, offer.buyerCivID, offer.askedPrice);
      boolean out = executeSale(offer.sellerCivID, offer.vassalCivIDs, offer.buyerCivID, offer.askedPrice);
      if (out) {
        DiplomacyOfferManager.removePendingOffer(offerKey);
      }
      return out;
    }
    startCooldownForOffer(offer);
    DiplomacyOfferManager.removePendingOffer(offerKey);
    return true;
  }

  public static boolean executeSale(int sellerCivID, int[] vassalCivIDs, int buyerCivID, float price) {
    try {
      if (vassalCivIDs == null || vassalCivIDs.length == 0 || !isValidBuyer(sellerCivID, buyerCivID)) {
        return false;
      }
      for (int i = 0; i < vassalCivIDs.length; i++) {
        if (!isValidLordPuppetPair(sellerCivID, vassalCivIDs[i])) {
          return false;
        }
      }
      if ((Game.getCiv(buyerCivID)).fGold < price) {
        return false;
      }

      (Game.getCiv(buyerCivID)).fGold -= price;
      (Game.getCiv(sellerCivID)).fGold += price;
      for (int i = 0; i < vassalCivIDs.length; i++) {
        int vassalCivID = vassalCivIDs[i];
        clearOldOverlordHooks(vassalCivID);
        Game.getCiv(vassalCivID).setPuppetOfCivID(buyerCivID);
        Game.gameThread.addCivUpdateTotalIncomePerMonth(vassalCivID);
        postVassalStatusUpdate(sellerCivID, vassalCivID);
        postVassalStatusUpdate(buyerCivID, vassalCivID);
        CooldownManager.startCooldown(sellerCivID, buyerCivID, vassalCivID);
      }

      improveRelations(sellerCivID, buyerCivID, RELATION_GAIN_ON_SALE);
      Game.gameThread.addCivUpdateTotalIncomePerMonth(sellerCivID);
      Game.gameThread.addCivUpdateTotalIncomePerMonth(buyerCivID);

      if (sellerCivID == Game.player.iCivID) {
        Game.menuManager.addToastPositive("Vasal Satildi", getOfferVassalSummary(vassalCivIDs) + " -> " + Game.getCiv(buyerCivID).getCivName(), Images.gold);
      } else if (buyerCivID == Game.player.iCivID) {
        Game.menuManager.addToastPositive("Vasal Satin Alindi", getOfferVassalSummary(vassalCivIDs), Images.vassal);
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  public static boolean annexVassalLocal(int lordCivID, int puppetCivID) {
    try {
      if (!isValidLordPuppetPair(lordCivID, puppetCivID)) {
        return false;
      }
      reassignSubVassals(puppetCivID, lordCivID);
      clearOldOverlordHooks(puppetCivID);
      Game.getCiv(puppetCivID).setPuppetOfCivID(puppetCivID);
      (new EventOutcome_AnnexedByCivilization(Game.getCiv(lordCivID).getCivTag())).updateCiv(puppetCivID, 0);
      postVassalStatusUpdate(lordCivID, puppetCivID);
      if (lordCivID == Game.player.iCivID) {
        Game.menuManager.addToastPositive("Vasal Ilhak Edildi", Game.getCiv(puppetCivID).getCivName(), Images.vassal);
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static boolean validateOfferVassals(VassalSaleOffer offer) {
    if (offer.vassalCivIDs == null || offer.vassalCivIDs.length == 0) {
      return false;
    }
    for (int i = 0; i < offer.vassalCivIDs.length; i++) {
      int vassalCivID = offer.vassalCivIDs[i];
      if (!isValidLordPuppetPair(offer.sellerCivID, vassalCivID) || CooldownManager.isVassalOnCooldown(vassalCivID)) {
        return false;
      }
    }
    return true;
  }

  private static void startCooldownForOffer(VassalSaleOffer offer) {
    for (int i = 0; i < offer.vassalCivIDs.length; i++) {
      CooldownManager.startCooldown(offer.sellerCivID, offer.buyerCivID, offer.vassalCivIDs[i]);
    }
  }

  public static String getOfferVassalSummary(int[] vassalCivIDs) {
    if (vassalCivIDs == null || vassalCivIDs.length == 0) {
      return "-";
    }
    if (vassalCivIDs.length == 1) {
      return Game.getCiv(vassalCivIDs[0]).getCivName();
    }
    return vassalCivIDs.length + " vasal";
  }

  private static boolean isValidLordPuppetPair(int lordCivID, int puppetCivID) {
    return lordCivID > 0 && puppetCivID > 0 && lordCivID != puppetCivID && Game.getCiv(puppetCivID).getPuppetOfCivID() == lordCivID;
  }

  private static void improveRelations(int civA, int civB, float amount) {
    Game.getCiv(civA).diplomacy.updateRelation(civA, civB, amount);
    Game.getCiv(civB).diplomacy.updateRelation(civB, civA, amount);
  }

  private static void clearOldOverlordHooks(int puppetCivID) {
    int oldLordCivID = Game.getCiv(puppetCivID).getPuppetOfCivID();
    if (oldLordCivID > 0 && oldLordCivID != puppetCivID) {
      Game.getCiv(oldLordCivID).diplomacy.setVassal_TransferOil(puppetCivID, false, oldLordCivID, true);
    }
  }

  private static void reassignSubVassals(int fromLordCivID, int toLordCivID) {
    for (int civID = 1; civID < Game.getCivsSize(); civID++) {
      if (civID != toLordCivID && civID != fromLordCivID && Game.getCiv(civID).getPuppetOfCivID() == fromLordCivID) {
        Game.getCiv(civID).setPuppetOfCivID(toLordCivID);
      }
    }
  }

  private static void postVassalStatusUpdate(int lordCivID, int puppetCivID) {
    try {
      Game.getCiv(lordCivID).updateArmyImgID();
      Game.getCiv(puppetCivID).updateArmyImgID();
      Game.player.fog.updateFogOfWar_Civ(lordCivID);
      Game.player.fog.updateFogOfWar_Civ(puppetCivID);
      if (InGame_Civ.iActiveCivID == puppetCivID || InGame_Civ.iActiveCivID == lordCivID) {
        Game.menuManager.rebuildInGame_Civ();
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
