package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;

public final class LeagueOilManager {
  public static final int OIL_RIG_MONTHLY_LITRES = 2;
  public static final int OIL_REFINERY_MONTHLY_LITRES = 3;

  private LeagueOilManager() {}

  public static int getOil(int civID) {
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return 0;
      }
      
      return Math.max(0, Game.getCiv(civID).civData4.o);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    } 
  }

  public static void setOil(int civID, int litres) {
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return;
      }
      
      Game.getCiv(civID).civData4.o = Math.max(0, litres);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static void addOil(int civID, int litres) {
    if (litres == 0) {
      return;
    }
    
    setOil(civID, getOil(civID) + litres);
  }

  public static int getMonthlyOilFromBuildings(int civID) {
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return 0;
      }
      
      Civilization civ = Game.getCiv(civID);
      if (civ == null || civ.getNumOfProvinces() <= 0) {
        return 0;
      }
      
      int out = 0;
      for (int i = 0; i < civ.getNumOfProvinces(); i++) {
        Province province = Game.getProvince(civ.getProvinceID(i));
        if (province == null || province.iBuildingsSize <= 0) {
          continue;
        }
        
        for (int j = 0; j < province.iBuildingsSize; j++) {
          ProvinceConstructedBuilding constructedBuilding = province.buildings.get(j);
          if (constructedBuilding == null) {
            continue;
          }
          
          out += getBuildingOilOutput(constructedBuilding);
        } 
      } 
      
      return out;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    } 
  }

  public static int getMonthlyOilTotal(int civID) {
    return getMonthlyOilFromBuildings(civID) + LeagueResourceMarketManager.getMonthlyOilDelta(civID);
  }

  public static void applyMonthlyProduction() {
    try {
      for (int civID = 0; civID < Game.getCivsSize(); civID++) {
        if (Game.getCiv(civID).getNumOfProvinces() <= 0) {
          continue;
        }
        
        int monthlyLitres = getMonthlyOilTotal(civID);
        if (monthlyLitres != 0) {
          addOil(civID, monthlyLitres);
        }
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  private static int getBuildingOilOutput(ProvinceConstructedBuilding constructedBuilding) {
    try {
      BuildingsManager.Buildings building = BuildingsManager.buildings.get(constructedBuilding.getBuilding());
      if (building == null || building.Name == null || building.Name.length == 0) {
        return 0;
      }
      
      int buildingID = constructedBuilding.getBuildingID();
      if (buildingID < 0 || buildingID >= building.Name.length) {
        return 0;
      }
      
      String buildingName = normalize(building.Name[buildingID]);
      if (isOilRig(building, buildingID, buildingName)) {
        return OIL_RIG_MONTHLY_LITRES;
      }
      if (isOilRefinery(building, buildingID, buildingName)) {
        return OIL_REFINERY_MONTHLY_LITRES;
      }
      
      return 0;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    } 
  }

  private static boolean isOilRig(BuildingsManager.Buildings building, int buildingID, String buildingName) {
    if (building.RequiredResource == 26 && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 45) {
      return true;
    }
    return ("oilrig".equals(buildingName) || "oil rig".equals(buildingName) || buildingName.contains("sondaj"));
  }

  private static boolean isOilRefinery(BuildingsManager.Buildings building, int buildingID, String buildingName) {
    if (building.RequiredResource == 26 && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 163) {
      return true;
    }
    return ("oilrefinery".equals(buildingName) || "oil refinery".equals(buildingName) || buildingName.contains("refinery"));
  }

  private static String normalize(String value) {
    if (value == null) {
      return "";
    }
    
    String out = value.toLowerCase();
    out = out.replace('ı', 'i');
    out = out.replace('ğ', 'g');
    out = out.replace('ş', 's');
    out = out.replace('ç', 'c');
    out = out.replace('ö', 'o');
    out = out.replace('ü', 'u');
    return out.trim();
  }
}
