package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.map.province.Province;

public final class StrategicCanalControllerService {
  private StrategicCanalControllerService() {}

  public static int resolveController(StrategicCanal canal) {
    try {
      if (canal == null || canal.requiredProvinceIds == null || canal.requiredProvinceIds.isEmpty()) {
        return -1;
      }
      int owner = -1;
      boolean foundOwnedProvince = false;
      for (int i = 0; i < canal.requiredProvinceIds.size(); i++) {
        int provinceId = ((Integer)canal.requiredProvinceIds.get(i)).intValue();
        if (provinceId < 0 || provinceId >= Game.getProvincesSize()) {
          return -1;
        }
        Province province = Game.getProvince(provinceId);
        if (province == null) {
          return -1;
        }
        if (province.getCivID() <= 0) {
          continue;
        }
        foundOwnedProvince = true;
        if (owner < 0) {
          owner = province.getCivID();
        } else if (owner != province.getCivID()) {
          return -1;
        }
      }
      return foundOwnedProvince ? owner : -1;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return -1;
    }
  }

  public static boolean isContested(StrategicCanal canal) {
    return resolveController(canal) < 0;
  }
}
