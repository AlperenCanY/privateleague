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

  public static final class OilBuildingData {
    public final int building;
    public final int buildingID;
    public final int imageID;
    public final String name;

    public OilBuildingData(int building, int buildingID, int imageID, String name) {
      this.building = building;
      this.buildingID = buildingID;
      this.imageID = imageID;
      this.name = name;
    }
  }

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
          addOil(resolveOilOwnerCivID(civID), monthlyLitres);
        }
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static int resolveOilOwnerCivID(int civID) {
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return civID;
      }
      
      Civilization civ = Game.getCiv(civID);
      if (civ == null) {
        return civID;
      }
      
      int lordCivID = civ.getPuppetOfCivID();
      if (lordCivID < 0 || lordCivID >= Game.getCivsSize() || lordCivID == civID) {
        return civID;
      }
      
      if (Game.getCiv(lordCivID).diplomacy.getVassal_TransferOil(civID)) {
        return lordCivID;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
    
    return civID;
  }

  public static OilBuildingData findOilRigBuilding() {
    return findOilBuilding(false);
  }

  public static OilBuildingData findOilRefineryBuilding() {
    return findOilBuilding(true);
  }

  public static boolean isOilRigBuilding(BuildingsManager.Buildings building, int buildingID) {
    return isOilRig(building, buildingID, getNormalizedBuildingName(building, buildingID));
  }

  public static boolean isOilRefineryBuilding(BuildingsManager.Buildings building, int buildingID) {
    return isOilRefinery(building, buildingID, getNormalizedBuildingName(building, buildingID));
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

  private static OilBuildingData findOilBuilding(boolean refinery) {
    try {
      for (int building = 0; building < BuildingsManager.buildings.size(); building++) {
        BuildingsManager.Buildings data = BuildingsManager.buildings.get(building);
        if (data == null || data.Name == null || data.Name.length == 0) {
          continue;
        }

        for (int buildingID = 0; buildingID < data.Name.length; buildingID++) {
          String buildingName = normalize(data.Name[buildingID]);
          boolean matches = refinery ? isOilRefinery(data, buildingID, buildingName) : isOilRig(data, buildingID, buildingName);
          if (!matches) {
            continue;
          }

          int imageID = (data.ImageID != null && buildingID >= 0 && buildingID < data.ImageID.length) ? data.ImageID[buildingID] : -1;
          return new OilBuildingData(building, buildingID, imageID, data.Name[buildingID]);
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }

    return null;
  }

  private static String getNormalizedBuildingName(BuildingsManager.Buildings building, int buildingID) {
    try {
      if (building == null || building.Name == null || buildingID < 0 || buildingID >= building.Name.length) {
        return "";
      }

      return normalize(building.Name[buildingID]);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return "";
    }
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
