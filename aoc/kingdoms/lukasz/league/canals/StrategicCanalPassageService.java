package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;

public final class StrategicCanalPassageService {
  private StrategicCanalPassageService() {}

  public static boolean canPass(int movingCivId, int fromProvinceId, int toProvinceId) {
    try {
      if (movingCivId <= 0 || fromProvinceId < 0 || toProvinceId < 0) {
        return true;
      }
      StrategicCanalManager.ensureLoaded();
      StrategicCanal canal = resolveCanalForSegment(fromProvinceId, toProvinceId);
      if (canal == null) {
        return true;
      }
      return !isBlockedForCountry(canal, movingCivId);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return true;
    } 
  }

  public static boolean isBlockedForCountry(StrategicCanal canal, int movingCivId) {
    if (canal == null || movingCivId <= 0) {
      return false;
    }
    if (canal.controllerCountryId <= 0 || movingCivId == canal.controllerCountryId) {
      return false;
    }
    if (canal.status == CanalStatus.FullyClosed) {
      return true;
    }
    if (canal.blockedCountries != null && canal.blockedCountries.contains(Integer.valueOf(movingCivId))) {
      return true;
    }
    return (canal.status == CanalStatus.ClosedToEnemies && DiplomacyManager.isAtWar(movingCivId, canal.controllerCountryId));
  }

  private static StrategicCanal resolveCanalForSegment(int fromProvinceId, int toProvinceId) {
    StrategicCanal canal = StrategicCanalManager.getCanalByProvince(fromProvinceId);
    if (canal != null) {
      return canal;
    }
    return StrategicCanalManager.getCanalByProvince(toProvinceId);
  }
}
