package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilBuild;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilSiphon;
import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.ResourcesManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class LeagueOilManager {
  public static final int OIL_RIG_MONTHLY_LITRES = 2;
  public static final int OIL_REFINERY_MONTHLY_LITRES = 3;
  public static final int OIL_RESOURCE_ID = 26;

  private static final Set<String> siphonLinks = new HashSet<>();

  private LeagueOilManager() {}

  public static int getOil(int civID) {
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
      return Math.max(0, Game.getCiv(civID).civData4.o);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    }
  }

  public static void setOil(int civID, int litres) {
    setStoredOil(civID, litres);
  }

  public static void setStoredOil(int civID, int litres) {
    try {
      if (!isValidCiv(civID)) {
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
    if (litres > 0) {
      int receiverCivID = getOilOwnerForIncome(civID);
      setStoredOil(receiverCivID, getStoredOil(receiverCivID) + litres);
      return;
    }
    consumeOil(civID, -litres);
  }

  public static int getMonthlyOilFromBuildings(int civID) {
    try {
      if (!isValidCiv(civID)) {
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
          if (constructedBuilding != null) {
            out += getBuildingOilOutput(constructedBuilding);
          }
        }
      }
      return out;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0;
    }
  }

  public static int getMonthlyOilTotal(int civID) {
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
  }

  public static void applyMonthlyProduction() {
    try {
      for (int civID = 0; civID < Game.getCivsSize(); civID++) {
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
        Game.menuManager.addToast_Error("Petrol: Uygun vasal eyaleti yok", LeagueOilAssets.getOilBarImage());
        return false;
      }
      int uniqueBuildingID = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
      if (uniqueBuildingID < 0) {
        Game.menuManager.addToast_Error("Petrol: Petrol binasi bulunamadi", LeagueOilAssets.getOilBarImage());
        return false;
      }
      if (!Game.getCiv(vassalCivID).isBuildingResearched(uniqueBuildingID, 0)) {
        Game.menuManager.addToast_Error("Petrol: Vasal bina arastirmasina sahip degil", LeagueOilAssets.getOilBarImage());
        return false;
      }
      if (SteamMultiManager.lobbyData.gameStarted && !SteamMultiManager.isHost()) {
        M_VassalOilBuild.requestCommand(lordCivID, vassalCivID);
        return true;
      }
      return buildOilBuildingForVassalHost(lordCivID, vassalCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  public static boolean buildOilBuildingForVassalHost(int lordCivID, int vassalCivID) {
    try {
      if (!isValidCiv(lordCivID) || !isValidCiv(vassalCivID) || Game.getCiv(vassalCivID).getPuppetOfCivID() != lordCivID) {
        return false;
      }
      Province province = findRandomOilProvinceForBuild(vassalCivID);
      if (province == null) {
        Game.menuManager.addToast_Error("Petrol: Uygun vasal eyaleti yok", LeagueOilAssets.getOilBarImage());
        return false;
      }
      int uniqueBuildingID = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
      if (uniqueBuildingID < 0) {
        Game.menuManager.addToast_Error("Petrol: Petrol binasi bulunamadi", LeagueOilAssets.getOilBarImage());
        return false;
      }
      return buildOilBuildingForVassalHost(lordCivID, vassalCivID, province.getProvinceID(), uniqueBuildingID, 0, SteamMultiManager.lobbyData.gameStarted);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  public static boolean applyOilBuildingForVassalCommand(int lordCivID, int vassalCivID, int provinceID, int building, int buildingID, float lordGold, float vassalGold) {
    try {
      if (!isValidCiv(lordCivID) || !isValidCiv(vassalCivID)) {
        return false;
      }
      Province province = Game.getProvince(provinceID);
      if (province == null) {
        return false;
      }
      if (!province.addBuildingConstruction(building, buildingID, true) && !province.isUnderConstruction(building, buildingID)) {
        return false;
      }
      Game.getCiv(lordCivID).fGold = lordGold;
      Game.getCiv(vassalCivID).fGold = vassalGold;
      if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
        Game.menuManager.rebuildInGame_ProvinceInfo(true);
      }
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
      int used = Math.min(ownOil, remaining);
      if (used > 0) {
        setStoredOil(civID, ownOil - used);
        remaining -= used;
      }
      if (remaining <= 0) {
        return;
      }
      for (int otherCivID = 0; otherCivID < Game.getCivsSize() && remaining > 0; otherCivID++) {
        if (!isOilSiphonActive(civID, otherCivID)) {
          continue;
        }
        int stored = getStoredOil(otherCivID);
        if (stored <= 0) {
          continue;
        }
        int siphoned = Math.min(stored, remaining);
        setStoredOil(otherCivID, stored - siphoned);
        remaining -= siphoned;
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
      int size = 0;
      for (int i = 0; i < civ.getNumOfProvinces(); i++) {
        Province province = Game.getProvince(civ.getProvinceID(i));
        if (province == null || province.getResourceID() != OIL_RESOURCE_ID) {
          continue;
        }
        int uniqueBuildingID = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
        if (uniqueBuildingID < 0 || province.buildingBuilt(uniqueBuildingID, 0) || province.isUnderConstruction(uniqueBuildingID, 0)) {
          continue;
        }
        provinceIDs[size++] = province.getProvinceID();
      }
      if (size <= 0) {
        return null;
      }
      return Game.getProvince(provinceIDs[Game.oR.nextInt(size)]);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return null;
    }
  }

  private static boolean buildOilBuildingForVassalHost(int lordCivID, int vassalCivID, int provinceID, int building, int buildingID, boolean broadcast) {
    try {
      Province province = Game.getProvince(provinceID);
      if (province == null || province.getCivID() != vassalCivID) {
        return false;
      }
      int cost = Game.getBuildingConstructionCost(lordCivID, provinceID, building, buildingID);
      if (Game.getCiv(lordCivID).fGold < cost) {
        Game.menuManager.addToastInsufficient("Petrol:", CFG.getPrecision2(cost, 100), LeagueOilAssets.getOilBarImage());
        return false;
      }
      float lordGold = Game.getCiv(lordCivID).fGold;
      float vassalGold = Game.getCiv(vassalCivID).fGold;
      if (!province.addBuildingConstruction(building, buildingID, true)) {
        Game.menuManager.addToastInsufficient("Petrol:", province.getProvinceName(), LeagueOilAssets.getOilBarImage());
        return false;
      }
      Game.getCiv(vassalCivID).fGold = vassalGold;
      Game.getCiv(lordCivID).fGold = lordGold - cost;
      if (broadcast) {
        M_VassalOilBuild.serializeCommand(lordCivID, vassalCivID, provinceID, building, buildingID, Game.getCiv(lordCivID).fGold, Game.getCiv(vassalCivID).fGold);
      }
      if (Game.player != null && Game.player.iCivID == lordCivID) {
        Game.menuManager.addToastPositive("Petrol Binasi:", province.getProvinceName(), LeagueOilAssets.getOilBarImage());
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static boolean isValidCiv(int civID) {
    return civID >= 0 && civID < Game.getCivsSize();
  }

  private static String getSiphonKey(int lordCivID, int vassalCivID) {
    return lordCivID + ":" + vassalCivID;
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
    if (building.RequiredResource == OIL_RESOURCE_ID && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 45) {
      return true;
    }
    return "oilrig".equals(buildingName) || "oil rig".equals(buildingName) || buildingName.contains("sondaj");
  }

  private static boolean isOilRefinery(BuildingsManager.Buildings building, int buildingID, String buildingName) {
    if (building.RequiredResource == OIL_RESOURCE_ID && building.ImageID != null && buildingID >= 0 && buildingID < building.ImageID.length && building.ImageID[buildingID] == 163) {
      return true;
    }
    return "oilrefinery".equals(buildingName) || "oil refinery".equals(buildingName) || buildingName.contains("refinery");
  }

  private static String normalize(String value) {
    if (value == null) {
      return "";
    }
    String out = value.toLowerCase(Locale.ROOT);
    out = out.replace("\u0131", "i");
    out = out.replace("\u011f", "g");
    out = out.replace("\u015f", "s");
    out = out.replace("\u00e7", "c");
    out = out.replace("\u00f6", "o");
    out = out.replace("\u00fc", "u");
    return out.trim();
  }
}
