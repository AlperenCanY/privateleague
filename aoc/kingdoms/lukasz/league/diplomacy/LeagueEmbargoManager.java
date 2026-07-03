package aoc.kingdoms.lukasz.league.diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeagueEmbargoManager {
  private static final float EMBARGO_ECONOMY_LOSS = 0.05F;
  private static final int COOLDOWN_YEARS = 5;
  private static final int TOP_RANK_LIMIT = 10;
  private static final Map<String, Integer> cooldownUntilYear = new HashMap<>();
  private static final Map<Integer, List<Integer>> embargoesSent = new HashMap<>();
  private static final Map<Integer, List<Integer>> embargoesReceived = new HashMap<>();

  public static boolean sendEmbargo(int fromCivID, int toCivID) {
    try {
      if (fromCivID <= 0 || toCivID <= 0 || fromCivID == toCivID) {
        return false;
      }
      Civilization fromCiv = Game.getCiv(fromCivID);
      Civilization toCiv = Game.getCiv(toCivID);
      if (fromCiv.iCivRankPosition <= 0 || fromCiv.iCivRankPosition > TOP_RANK_LIMIT) {
        Game.menuManager.addToast_Error("G\u00fcc\u00fcn\u00fcz yeterli de\u011fil", Images.x);
        return false;
      }
      String key = fromCivID + ":" + toCivID;
      Integer untilYear = cooldownUntilYear.get(key);
      if (untilYear != null && untilYear.intValue() > Game_Calendar.currentYear) {
        Game.menuManager.addToast_Error("Bu \u00fclkeye ambargo zaten uygulan\u0131yor", Images.x);
        return false;
      }
      float totalEconomy = getTotalEconomy(toCiv);
      if (totalEconomy <= 0.0F) {
        Game.menuManager.addToast_Error("Ambargo uygulanamad\u0131", Images.x);
        return false;
      }
      applyEconomyLoss(toCiv);
      cooldownUntilYear.put(key, Integer.valueOf(Game_Calendar.currentYear + COOLDOWN_YEARS));
      rememberEmbargo(fromCivID, toCivID);
      toCiv.updateTotalIncomePerMonth();
      Game.menuManager.addToastGold("Ambargo g\u00f6nderildi: " + toCiv.getCivName(), LeagueDiplomacyAssets.getEmbargoImage());
      return true;
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      Game.menuManager.addToast_Error("Ambargo uygulanamad\u0131", Images.x);
      return false;
    }
  }

  public static List<Integer> getEmbargoesSent(int civID) {
    return getCopy(embargoesSent.get(Integer.valueOf(civID)));
  }

  public static List<Integer> getEmbargoesReceived(int civID) {
    return getCopy(embargoesReceived.get(Integer.valueOf(civID)));
  }

  private static List<Integer> getCopy(List<Integer> list) {
    if (list == null) {
      return new ArrayList<>();
    }
    return new ArrayList<>(list);
  }

  private static void rememberEmbargo(int fromCivID, int toCivID) {
    addUnique(embargoesSent, fromCivID, toCivID);
    addUnique(embargoesReceived, toCivID, fromCivID);
  }

  private static void addUnique(Map<Integer, List<Integer>> map, int key, int value) {
    Integer boxedKey = Integer.valueOf(key);
    List<Integer> list = map.get(boxedKey);
    if (list == null) {
      list = new ArrayList<>();
      map.put(boxedKey, list);
    }
    Integer boxedValue = Integer.valueOf(value);
    if (!list.contains(boxedValue)) {
      list.add(boxedValue);
    }
  }

  private static float getTotalEconomy(Civilization civ) {
    float total = 0.0F;
    for (int i = 0; i < civ.getNumOfProvinces(); i++) {
      total += Game.getProvince(civ.getProvinceID(i)).getEconomy();
    }
    return total;
  }

  private static void applyEconomyLoss(Civilization civ) {
    for (int i = 0; i < civ.getNumOfProvinces(); i++) {
      Province province = Game.getProvince(civ.getProvinceID(i));
      float currentEconomy = province.getEconomy();
      float newEconomy = Math.max(1.0F, currentEconomy - currentEconomy * EMBARGO_ECONOMY_LOSS);
      if (newEconomy < currentEconomy) {
        province.setEconomy(newEconomy);
        province.updateAfterEconomyChange();
      }
    }
  }
}