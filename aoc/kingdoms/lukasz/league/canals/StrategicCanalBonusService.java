package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import java.util.ArrayList;
import java.util.List;

public final class StrategicCanalBonusService {
  private StrategicCanalBonusService() {}

  public static void applyBonuses(Civilization country, StrategicCanal canal) {
    try {
      if (country == null || canal == null || !canal.isControlled()) {
        return;
      }
      float gold = getAdjustedMonthlyGold(canal);
      if (gold != 0.0F) {
        country.addGold(gold);
        canal.activeModifiers.put("monthly_gold", Float.valueOf(gold));
      }
      if (canal.monthlyPrestigeBonus != 0.0F) {
        country.addLegacy(getAdjustedPrestige(canal));
        canal.activeModifiers.put("monthly_prestige", Float.valueOf(getAdjustedPrestige(canal)));
      }
      if (canal.diplomacyPowerBonus != 0.0F) {
        float diplomacyGain = getAdjustedDiplomacy(canal);
        country.fDiplomacy = Math.min(country.fDiplomacyMax, country.fDiplomacy + diplomacyGain);
        canal.activeModifiers.put("diplomacy_points", Float.valueOf(diplomacyGain));
      }
      if (canal.oilTransportBonus > 0.0F) {
        int extraOil = Math.max(0, Math.round(LeagueOilManager.getMonthlyOilTotal(country.getCivID()) * canal.oilTransportBonus));
        if (extraOil > 0) {
          LeagueOilManager.addOil(country.getCivID(), extraOil);
          canal.activeModifiers.put("oil_bonus", Float.valueOf(extraOil));
        }
      }
      if (canal.navalCapacityBonus > 0.0F) {
        canal.activeModifiers.put("naval_capacity", Float.valueOf(canal.navalCapacityBonus));
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void removeBonuses(Civilization country, StrategicCanal canal) {
    if (canal != null) {
      canal.activeModifiers.clear();
    }
  }

  public static float getAdjustedMonthlyGold(StrategicCanal canal) {
    float base = canal.monthlyGoldBonus * canal.transitFeeMultiplier;
    switch (canal.status) {
      case ClosedToEnemies:
        return base * 0.85F;
      case FullyClosed:
        return base * 0.35F;
      case Damaged:
        return base * 0.5F;
      case Contested:
        return 0.0F;
      default:
        return base;
    }
  }

  public static float getAdjustedPrestige(StrategicCanal canal) {
    return (canal.status == CanalStatus.Damaged) ? (canal.monthlyPrestigeBonus * 0.5F) : ((canal.status == CanalStatus.Contested) ? 0.0F : canal.monthlyPrestigeBonus);
  }

  public static float getAdjustedDiplomacy(StrategicCanal canal) {
    float out = canal.diplomacyPowerBonus;
    if (canal.status == CanalStatus.ClosedToEnemies) {
      out += 1.0F;
    } else if (canal.status == CanalStatus.Damaged) {
      out *= 0.5F;
    } else if (canal.status == CanalStatus.Contested) {
      out = 0.0F;
    }
    return out;
  }

  public static List<String> buildBonusLines(StrategicCanal canal) {
    List<String> out = new ArrayList<String>();
    if (canal == null) {
      return out;
    }
    if (canal.monthlyGoldBonus != 0.0F) {
      out.add("Aylik Gelir +" + CFG.getPrecision2(getAdjustedMonthlyGold(canal), 10));
    }
    if (canal.monthlyPrestigeBonus != 0.0F) {
      out.add("Prestij +" + CFG.getPrecision2(getAdjustedPrestige(canal), 10));
    }
    if (canal.diplomacyPowerBonus != 0.0F) {
      out.add("Diplomatik Baski +" + CFG.getPrecision2(getAdjustedDiplomacy(canal), 10));
    }
    if (canal.oilTransportBonus != 0.0F) {
      out.add("Petrol Verimi +%" + Math.round(canal.oilTransportBonus * 100.0F));
    }
    if (canal.navalCapacityBonus != 0.0F) {
      out.add("Deniz Kapasitesi +%" + Math.round(canal.navalCapacityBonus * 100.0F));
    }
    return out;
  }
}
