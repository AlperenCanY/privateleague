package aoc.kingdoms.lukasz.league.diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.ArrayList;
import java.util.List;

public class LeagueCoalitionManager {
  public static boolean createCoalitionAgainst(int fromCivID, int againstCivID) {
    return createCoalitionAgainst(fromCivID, againstCivID, null);
  }

  public static boolean createCoalitionAgainst(int fromCivID, int againstCivID, List<Integer> invitedMembers) {
    try {
      if (fromCivID <= 0 || againstCivID <= 0 || fromCivID == againstCivID) {
        Game.menuManager.addToast_Error("Koalisyon kurulamad\u0131", Images.x);
        return false;
      }
      if (DiplomacyManager.isAtWar(fromCivID, againstCivID)) {
        Game.menuManager.addToast_Error("Zaten sava\u015ftas\u0131n\u0131z", Images.x);
        return false;
      }
      List<Integer> coalitionMembers = buildCoalitionMembers(fromCivID, againstCivID, invitedMembers);
      boolean declared = DiplomacyManager.declareWar(fromCivID, againstCivID, false, coalitionMembers, true);
      if (!declared) {
        DiplomacyManager.declareWar(fromCivID, againstCivID);
        declared = DiplomacyManager.isAtWar(fromCivID, againstCivID);
      }
      if (declared) {
        Game.menuManager.addToastGold("Koalisyon sava\u015f\u0131 ba\u015flad\u0131: " + Game.getCiv(againstCivID).getCivName(), LeagueDiplomacyAssets.getCoalitionImage());
        return true;
      }
      Game.menuManager.addToast_Error("Koalisyon kurulamad\u0131", Images.x);
      return false;
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      Game.menuManager.addToast_Error("Koalisyon kurulamad\u0131", Images.x);
      return false;
    }
  }

  private static List<Integer> buildCoalitionMembers(int fromCivID, int againstCivID, List<Integer> invitedMembers) {
    List<Integer> out = new ArrayList<>();
    out.add(Integer.valueOf(fromCivID));
    if (invitedMembers != null) {
      for (int i = 0; i < invitedMembers.size(); i++) {
        int civID = invitedMembers.get(i).intValue();
        if (civID > 0 && civID != fromCivID && civID != againstCivID && Game.getCiv(civID).getNumOfProvinces() > 0 && !DiplomacyManager.isAlly(againstCivID, civID) && !DiplomacyManager.isAtWar(againstCivID, civID) && !out.contains(Integer.valueOf(civID))) {
          out.add(Integer.valueOf(civID));
        }
      }
    }
    return out;
  }
}