package aoc.kingdoms.lukasz.league.puppet;

import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AnnexedByCivilization;
import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.ArrayList;
import java.util.List;

public final class LeagueVassalManager {
  private static int saleCandidateIndex = 0;

  private LeagueVassalManager() {}

  public static boolean isPlayersPuppet(int civID) {
    try {
      return civID > 0 && civID != Game.player.iCivID && Game.getCiv(civID).getPuppetOfCivID() == Game.player.iCivID;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  public static int getActivePuppetCivID() {
    return InGame_Civ.iActiveCivID;
  }

  public static void resetSaleSelection() {
    saleCandidateIndex = 0;
  }

  public static List<Integer> getSaleCandidates(int puppetCivID) {
    List<Integer> result = new ArrayList<>();
    try {
      for (int civID = 1; civID < Game.getCivsSize(); civID++) {
        if (isValidSaleCandidate(Game.player.iCivID, puppetCivID, civID)) {
          result.add(Integer.valueOf(civID));
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    if (saleCandidateIndex >= result.size()) {
      saleCandidateIndex = 0;
    }
    return result;
  }

  public static void selectNextBuyer(int puppetCivID) {
    List<Integer> buyers = getSaleCandidates(puppetCivID);
    if (!buyers.isEmpty()) {
      saleCandidateIndex = (saleCandidateIndex + 1) % buyers.size();
    }
  }

  public static void selectPreviousBuyer(int puppetCivID) {
    List<Integer> buyers = getSaleCandidates(puppetCivID);
    if (!buyers.isEmpty()) {
      saleCandidateIndex--;
      if (saleCandidateIndex < 0) {
        saleCandidateIndex = buyers.size() - 1;
      }
    }
  }

  public static int getSelectedBuyerCivID(int puppetCivID) {
    List<Integer> buyers = getSaleCandidates(puppetCivID);
    if (buyers.isEmpty()) {
      return -1;
    }
    if (saleCandidateIndex < 0 || saleCandidateIndex >= buyers.size()) {
      saleCandidateIndex = 0;
    }
    return ((Integer)buyers.get(saleCandidateIndex)).intValue();
  }

  public static String getSelectedBuyerName(int puppetCivID) {
    int buyerCivID = getSelectedBuyerCivID(puppetCivID);
    return (buyerCivID > 0) ? Game.getCiv(buyerCivID).getCivName() : "Uygun Alici Yok";
  }

  public static float getSellPrice(int puppetCivID) {
    float totalValue = 0.0F;
    Civilization puppet = Game.getCiv(puppetCivID);
    for (int i = puppet.getNumOfProvinces() - 1; i >= 0; i--) {
      totalValue += (Game.getProvince(puppet.getProvinceID(i))).fProvinceValue;
    }
    return Math.max(25.0F, totalValue * GameValues.diplomacy.SELL_PROVINCE_GOLD_PER_PROVINCE_VALUE * 1.35F);
  }

  public static boolean canBuyerAfford(int puppetCivID, int buyerCivID) {
    return buyerCivID > 0 && (Game.getCiv(buyerCivID)).fGold >= getSellPrice(puppetCivID);
  }

  public static boolean annexVassalLocal(int lordCivID, int puppetCivID) {
    return VassalSaleService.annexVassalLocal(lordCivID, puppetCivID);
  }

  public static boolean sellVassalLocal(int sellerCivID, int puppetCivID, int buyerCivID, float price) {
    return VassalSaleService.executeSale(sellerCivID, puppetCivID, buyerCivID, price);
  }

  private static boolean isValidLordPuppetPair(int lordCivID, int puppetCivID) {
    return lordCivID > 0 && puppetCivID > 0 && lordCivID != puppetCivID && Game.getCiv(puppetCivID).getPuppetOfCivID() == lordCivID;
  }

  private static boolean isValidSaleCandidate(int sellerCivID, int puppetCivID, int buyerCivID) {
    if (buyerCivID <= 0 || buyerCivID == sellerCivID || buyerCivID == puppetCivID) {
      return false;
    }
    if (Game.getCiv(buyerCivID).getNumOfProvinces() <= 0 || Game.getCiv(buyerCivID).getPuppetOfCivID() != buyerCivID) {
      return false;
    }
    if (DiplomacyManager.isAtWar(sellerCivID, buyerCivID) || DiplomacyManager.isAtWar(puppetCivID, buyerCivID)) {
      return false;
    }
    return true;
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
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
