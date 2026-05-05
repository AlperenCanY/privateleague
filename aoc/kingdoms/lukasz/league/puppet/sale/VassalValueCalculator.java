package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import aoc.kingdoms.lukasz.map.province.Province;
import java.util.List;

public final class VassalValueCalculator {
  private VassalValueCalculator() {}

  public static float getEconomyValue(int vassalCivID) {
    float out = 0.0F;
    try {
      for (int i = 0; i < Game.getCiv(vassalCivID).getNumOfProvinces(); i++) {
        out += Game.getProvince(Game.getCiv(vassalCivID).getProvinceID(i)).getEconomyWithBonuses();
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return out;
  }

  public static float getPopulationValue(int vassalCivID) {
    float out = 0.0F;
    try {
      for (int i = 0; i < Game.getCiv(vassalCivID).getNumOfProvinces(); i++) {
        out += Game.getProvince(Game.getCiv(vassalCivID).getProvinceID(i)).getPopulationTotal();
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return out;
  }

  public static float getResourceValue(int vassalCivID) {
    float out = 0.0F;
    try {
      for (int i = 0; i < Game.getCiv(vassalCivID).getNumOfProvinces(); i++) {
        Province province = Game.getProvince(Game.getCiv(vassalCivID).getProvinceID(i));
        out += getProvinceResourceValue(province);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return out;
  }

  public static float getStrategicValue(int vassalCivID, int buyerCivID) {
    float out = 0.0F;
    try {
      for (int i = 0; i < Game.getCiv(vassalCivID).getNumOfProvinces(); i++) {
        Province province = Game.getProvince(Game.getCiv(vassalCivID).getProvinceID(i));
        out += province.fProvinceValue * 0.075F;
        if (isAdjacentToBuyer(province.getProvinceID(), buyerCivID)) {
          out += 8.0F;
        }
        if (province.getLevelOfPort() >= 0) {
          out += 4.0F;
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return out;
  }

  public static float getTotalValue(int vassalCivID, int buyerCivID) {
    float economy = getEconomyValue(vassalCivID);
    float population = getPopulationValue(vassalCivID);
    float resources = getResourceValue(vassalCivID);
    float strategic = getStrategicValue(vassalCivID, buyerCivID);
    return economy * 1.2F + population / 65000.0F + resources + strategic;
  }

  public static float getSuggestedPrice(int vassalCivID, int buyerCivID) {
    float base = getTotalValue(vassalCivID, buyerCivID) * 6.25F;
    float oilValue = LeagueOilManager.getMonthlyOilTotal(vassalCivID) * 22.0F;
    return Math.max(50.0F, base + oilValue);
  }

  public static float getSuggestedPrice(List<Integer> vassalCivIDs, int buyerCivID) {
    float out = 0.0F;
    for (int i = 0; i < vassalCivIDs.size(); i++) {
      out += getSuggestedPrice(((Integer)vassalCivIDs.get(i)).intValue(), buyerCivID);
    }
    return out;
  }

  public static boolean isAdjacentToBuyer(int provinceID, int buyerCivID) {
    try {
      Province province = Game.getProvince(provinceID);
      for (int i = 0; i < province.getNeighboringProvincesSize(); i++) {
        if (Game.getProvince(province.getNeighboringProvinces(i)).getCivID() == buyerCivID) {
          return true;
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return false;
  }

  public static float getProvinceResourceValue(Province province) {
    if (province == null) {
      return 0.0F;
    }
    float value = 0.0F;
    if (province.getResourceID() > 0) {
      value += 7.0F;
    }
    if (province.getResourceID() == 26) {
      value += 18.0F;
    }
    return value;
  }
}
