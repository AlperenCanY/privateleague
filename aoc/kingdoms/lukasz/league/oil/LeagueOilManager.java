package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
<<<<<<< ours
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
=======
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilSiphon;
import aoc.kingdoms.lukasz.league.LeagueAssets;
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.ResourcesManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
import java.util.HashSet;
import java.util.Set;
>>>>>>> theirs

public final class LeagueOilManager {
  public static final int OIL_RIG_MONTHLY_LITRES = 2;
  public static final int OIL_REFINERY_MONTHLY_LITRES = 3;
<<<<<<< ours
=======
  public static final int OIL_RESOURCE_ID = 26;
  private static final Set<String> siphonLinks = new HashSet<>();
>>>>>>> theirs

  private LeagueOilManager() {}

  public static int getOil(int civID) {
<<<<<<< ours
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return 0;
      }
      
=======
    int total = getStoredOil(civID);
    try {
      for (int otherCivID = 0; otherCivID < Game.getCivsSize(); otherCivID++) {
        if (isOilSiphonActive(civID, otherCivID)) {
          total += getStoredOil(otherCivID);
        }
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
    return Math.max(0, total);
  }

  public static int getStoredOil(int civID) {
    try {
      if (!isValidCiv(civID)) {
        return 0;
      }
>>>>>>> theirs
      return Math.max(0, Game.getCiv(civID).civData4.o);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    } 
  }

  public static void setOil(int civID, int litres) {
<<<<<<< ours
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return;
      }
      
=======
    setStoredOil(civID, litres);
  }

  public static void setStoredOil(int civID, int litres) {
    try {
      if (!isValidCiv(civID)) {
        return;
      }
>>>>>>> theirs
      Game.getCiv(civID).civData4.o = Math.max(0, litres);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static void addOil(int civID, int litres) {
    if (litres == 0) {
      return;
    }
<<<<<<< ours
    
    setOil(civID, getOil(civID) + litres);
=======
    if (litres > 0) {
      int receiverCivID = getOilOwnerForIncome(civID);
      setStoredOil(receiverCivID, getStoredOil(receiverCivID) + litres);
      return;
    } 
    consumeOil(civID, -litres);
>>>>>>> theirs
  }

  public static int getMonthlyOilFromBuildings(int civID) {
    try {
<<<<<<< ours
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return 0;
      }
      
=======
      if (!isValidCiv(civID)) {
        return 0;
      }
>>>>>>> theirs
      Civilization civ = Game.getCiv(civID);
      if (civ == null || civ.getNumOfProvinces() <= 0) {
        return 0;
      }
<<<<<<< ours
      
=======
>>>>>>> theirs
      int out = 0;
      for (int i = 0; i < civ.getNumOfProvinces(); i++) {
        Province province = Game.getProvince(civ.getProvinceID(i));
        if (province == null || province.iBuildingsSize <= 0) {
          continue;
        }
<<<<<<< ours
        
=======
>>>>>>> theirs
        for (int j = 0; j < province.iBuildingsSize; j++) {
          ProvinceConstructedBuilding constructedBuilding = province.buildings.get(j);
          if (constructedBuilding == null) {
            continue;
          }
<<<<<<< ours
          
          out += getBuildingOilOutput(constructedBuilding);
        } 
      } 
      
=======
          out += getBuildingOilOutput(constructedBuilding);
        } 
      } 
>>>>>>> theirs
      return out;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    } 
  }

  public static int getMonthlyOilTotal(int civID) {
<<<<<<< ours
    return getMonthlyOilFromBuildings(civID) + LeagueResourceMarketManager.getMonthlyOilDelta(civID);
=======
    if (getOilLordForCiv(civID) >= 0) {
      return 0;
    }
    int total = getOwnMonthlyOilTotal(civID);
    try {
      for (int otherCivID = 0; otherCivID < Game.getCivsSize(); otherCivID++) {
        if (isOilSiphonActive(civID, otherCivID)) {
          total += getOwnMonthlyOilTotal(otherCivID);
        }
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
    return total;
>>>>>>> theirs
  }

  public static void applyMonthlyProduction() {
    try {
      for (int civID = 0; civID < Game.getCivsSize(); civID++) {
<<<<<<< ours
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

=======
        if (Game.getCiv(civID).getNumOfProvinces() <= 0 || getOilLordForCiv(civID) >= 0) {
          continue;
        }
        int monthlyLitres = getMonthlyOilTotal(civID);
        if (monthlyLitres != 0) {
          setStoredOil(civID, getStoredOil(civID) + monthlyLitres);
        }
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static boolean isOilSiphonActive(int lordCivID, int vassalCivID) {
    try {
      if (!isValidCiv(lordCivID) || !isValidCiv(vassalCivID) || lordCivID == vassalCivID) {
        return false;
      }
      if (Game.getCiv(vassalCivID).getPuppetOfCivID() != lordCivID) {
        return false;
      }
      return siphonLinks.contains(getSiphonKey(lordCivID, vassalCivID));
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  public static void setOilSiphonActive(int lordCivID, int vassalCivID, boolean active) {
    try {
      if (!isValidCiv(lordCivID) || !isValidCiv(vassalCivID) || lordCivID == vassalCivID) {
        return;
      }
      String key = getSiphonKey(lordCivID, vassalCivID);
      if (active && Game.getCiv(vassalCivID).getPuppetOfCivID() == lordCivID) {
        siphonLinks.add(key);
      } else {
        siphonLinks.remove(key);
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static boolean toggleOilSiphon(int lordCivID, int vassalCivID) {
    boolean active = !isOilSiphonActive(lordCivID, vassalCivID);
    setOilSiphonActive(lordCivID, vassalCivID, active);
    return active;
  }

  public static boolean requestToggleOilSiphon(int lordCivID, int vassalCivID) {
    try {
      if (!isValidCiv(lordCivID) || !isValidCiv(vassalCivID)) {
        return false;
      }
      if (SteamMultiManager.lobbyData.gameStarted && !SteamMultiManager.isHost()) {
        M_VassalOilSiphon.requestCommand(lordCivID, vassalCivID);
        return true;
      }
      boolean active = toggleOilSiphon(lordCivID, vassalCivID);
      if (SteamMultiManager.lobbyData.gameStarted && SteamMultiManager.isHost()) {
        M_VassalOilSiphon.serializeCommand(lordCivID, vassalCivID, active);
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  public static boolean buildOilBuildingForVassal(int lordCivID, int vassalCivID) {
    try {
      if (!isValidCiv(lordCivID) || !isValidCiv(vassalCivID) || Game.getCiv(vassalCivID).getPuppetOfCivID() != lordCivID) {
        return false;
      }
      Province province = findRandomOilProvinceForBuild(vassalCivID);
      if (province == null) {
        Game.menuManager.addToast_Error("Petrol: ", "Uygun vasal eyaleti yok", LeagueAssets.getOilBarImage());
        return false;
      }
      int uniqueBuildingID = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
      if (uniqueBuildingID < 0) {
        Game.menuManager.addToast_Error("Petrol: ", "Petrol binasi bulunamadi", LeagueAssets.getOilBarImage());
        return false;
      }
      if (!Game.getCiv(vassalCivID).isBuildingResearched(uniqueBuildingID, 0)) {
        Game.menuManager.addToast_Error("Petrol: ", "Vasal bina arastirmasina sahip degil", LeagueAssets.getOilBarImage());
        return false;
      }
      if (!province.addBuildingConstruction(uniqueBuildingID, 0)) {
        Game.menuManager.addToastInsufficient("Petrol: ", province.getProvinceName(), LeagueAssets.getOilBarImage());
        return false;
      }
      Game.menuManager.addToastPositive("Petrol Binasi: ", province.getProvinceName(), LeagueAssets.getOilBarImage());
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  private static int getOwnMonthlyOilTotal(int civID) {
    return getMonthlyOilFromBuildings(civID) + LeagueResourceMarketManager.getMonthlyOilDelta(civID);
  }

  private static int getOilOwnerForIncome(int civID) {
    int lordCivID = getOilLordForCiv(civID);
    return (lordCivID >= 0) ? lordCivID : civID;
  }

  private static int getOilLordForCiv(int civID) {
    try {
      if (!isValidCiv(civID)) {
        return -1;
      }
      int lordCivID = Game.getCiv(civID).getPuppetOfCivID();
      if (lordCivID != civID && isOilSiphonActive(lordCivID, civID)) {
        return lordCivID;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
    return -1;
  }

  private static void consumeOil(int civID, int litres) {
    try {
      if (!isValidCiv(civID) || litres <= 0) {
        return;
      }
      int remaining = litres;
      int ownOil = getStoredOil(civID);
      int consume = Math.min(ownOil, remaining);
      if (consume > 0) {
        setStoredOil(civID, ownOil - consume);
        remaining -= consume;
      }
      if (remaining <= 0) {
        return;
      }
      for (int otherCivID = 0; otherCivID < Game.getCivsSize() && remaining > 0; otherCivID++) {
        if (!isOilSiphonActive(civID, otherCivID)) {
          continue;
        }
        int pooledOil = getStoredOil(otherCivID);
        if (pooledOil <= 0) {
          continue;
        }
        int pooledConsume = Math.min(pooledOil, remaining);
        setStoredOil(otherCivID, pooledOil - pooledConsume);
        remaining -= pooledConsume;
      } 
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  private static Province findRandomOilProvinceForBuild(int civID) {
    try {
      Civilization civ = Game.getCiv(civID);
      if (civ == null || civ.getNumOfProvinces() <= 0) {
        return null;
      }
      int[] provinceIDs = new int[civ.getNumOfProvinces()];
      int provinceCount = 0;
      for (int i = 0; i < civ.getNumOfProvinces(); i++) {
        Province province = Game.getProvince(civ.getProvinceID(i));
        if (province == null || province.getResourceID() != OIL_RESOURCE_ID) {
          continue;
        }
        int uniqueBuildingID = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
        if (uniqueBuildingID < 0 || province.buildingBuilt(uniqueBuildingID, 0) || province.isUnderConstruction(uniqueBuildingID, 0)) {
          continue;
        }
        provinceIDs[provinceCount++] = province.getProvinceID();
      } 
      if (provinceCount <= 0) {
        return null;
      }
      return Game.getProvince(provinceIDs[Game.oR.nextInt(provinceCount)]);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return null;
    } 
  }

  private static boolean isValidCiv(int civID) {
    return (civID >= 0 && civID < Game.getCivsSize());
  }

  private static String getSiphonKey(int lordCivID, int vassalCivID) {
    return lordCivID + ":" + vassalCivID;
  }

>>>>>>> theirs
  private static int getBuildingOilOutput(ProvinceConstructedBuilding constructedBuilding) {
    try {
      BuildingsManager.Buildings building = BuildingsManager.buildings.get(constructedBuilding.getBuilding());
      if (building == null || building.Name == null || building.Name.length == 0) {
        return 0;
      }
<<<<<<< ours
      
=======
>>>>>>> theirs
      int buildingID = constructedBuilding.getBuildingID();
      if (buildingID < 0 || buildingID >= building.Name.length) {
        return 0;
      }
<<<<<<< ours
      
=======
>>>>>>> theirs
      String buildingName = normalize(building.Name[buildingID]);
      if (isOilRig(building, buildingID, buildingName)) {
        return OIL_RIG_MONTHLY_LITRES;
      }
      if (isOilRefinery(building, buildingID, buildingName)) {
        return OIL_REFINERY_MONTHLY_LITRES;
      }
<<<<<<< ours
      
=======
>>>>>>> theirs
      return 0;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    } 
  }

  private static boolean isOilRig(BuildingsManager.Buildings building, int buildingID, String buildingName) {
<<<<<<< ours
    if (building.RequiredResource == 26 && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 45) {
=======
    if (building.RequiredResource == OIL_RESOURCE_ID && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 45) {
>>>>>>> theirs
      return true;
    }
    return ("oilrig".equals(buildingName) || "oil rig".equals(buildingName) || buildingName.contains("sondaj"));
  }

  private static boolean isOilRefinery(BuildingsManager.Buildings building, int buildingID, String buildingName) {
<<<<<<< ours
    if (building.RequiredResource == 26 && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 163) {
=======
    if (building.RequiredResource == OIL_RESOURCE_ID && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 163) {
>>>>>>> theirs
      return true;
    }
    return ("oilrefinery".equals(buildingName) || "oil refinery".equals(buildingName) || buildingName.contains("refinery"));
  }

  private static String normalize(String value) {
    if (value == null) {
      return "";
    }
<<<<<<< ours
    
    String out = value.toLowerCase();
    out = out.replace('ı', 'i');
    out = out.replace('ğ', 'g');
    out = out.replace('ş', 's');
    out = out.replace('ç', 'c');
    out = out.replace('ö', 'o');
    out = out.replace('ü', 'u');
=======
    String out = value.toLowerCase();
    out = out.replace('Ä±', 'i');
    out = out.replace('ÄŸ', 'g');
    out = out.replace('ÅŸ', 's');
    out = out.replace('Ã§', 'c');
    out = out.replace('Ã¶', 'o');
    out = out.replace('Ã¼', 'u');
>>>>>>> theirs
    return out.trim();
  }
}
