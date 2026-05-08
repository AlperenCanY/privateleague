package aoc.kingdoms.lukasz.league.vassal;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SellVassal;
import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
import aoc.kingdoms.lukasz.textures.Images;

public class LeagueVassalSale {
  private static int selectedIndex = 0;

  public static int getSelectedVassalCivID(int lordCivID) {
    try {
      int size = Game.getCiv(lordCivID).diplomacy.iVassalsSize;
      if (size <= 0) {
        return -1;
      }
      if (selectedIndex < 0) {
        selectedIndex = 0;
      }
      selectedIndex %= size;
      return ((Vassal)Game.getCiv(lordCivID).diplomacy.lVassals.get(selectedIndex)).c;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return -1;
    }
  }

  public static String getSelectedVassalName(int lordCivID) {
    int civID = getSelectedVassalCivID(lordCivID);
    return civID > 0 ? Game.getCiv(civID).getCivName() : "-";
  }

  public static void nextVassal(int lordCivID) {
    try {
      int size = Game.getCiv(lordCivID).diplomacy.iVassalsSize;
      if (size > 0) {
        selectedIndex = (selectedIndex + 1) % size;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static boolean requestSellSelectedVassal(int lordCivID, int buyerCivID) {
    int vassalCivID = getSelectedVassalCivID(lordCivID);
    if (vassalCivID <= 0) {
      Game.menuManager.addToast_Error("Vasal yok", Images.vassal);
      return false;
    }
    return M_SellVassal.applySellVassal(lordCivID, buyerCivID, vassalCivID, false);
  }
}
