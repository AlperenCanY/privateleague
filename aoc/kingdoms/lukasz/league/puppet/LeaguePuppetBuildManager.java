package aoc.kingdoms.lukasz.league.puppet;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_PuppetBuildBuilding;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.oil.LeagueOilAssets;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructionBuilding;

public final class LeaguePuppetBuildManager {
  public static final String ERROR_NOT_A_PUPPET = "Bu ulke senin puppetin degil";
  public static final String ERROR_NO_BUILDING_FOUND = "Petrol binasi tanimi bulunamadi";
  public static final String ERROR_NO_VALID_PROVINCE = "Uygun petrol ili bulunamadi";
  public static final String ERROR_NOT_ENOUGH_GOLD = "Yeterli altinin yok";
  public static final String ERROR_PROVINCE_OCCUPIED = "Hedef il isgal altinda";
  public static final String ERROR_NO_BUILDING_SLOT = "Hedef ilde bina yeri yok";
  public static final String ERROR_WRONG_RESOURCE = "Bu il petrol kaynagina sahip degil";
  public static final String ERROR_SEA_ACCESS = "Bu bina deniz erisimi istiyor";
  public static final String ERROR_ALREADY_BUILT = "Bu bina zaten kurulu";
  public static final String ERROR_ALREADY_QUEUED = "Bu bina zaten sirada";
  public static final String ERROR_WRONG_GOVERNMENT = "Bu bina hukumet kosulu istiyor";
  public static final String ERROR_WRONG_RELIGION = "Bu bina din kosulu istiyor";

  public static final class BuildOption {
    public final int lordCivID;
    public final int puppetCivID;
    public final int provinceID;
    public final int building;
    public final int buildingID;
    public final int cost;
    public final int time;
    public final int imageID;
    public final String buildingName;
    public final String error;

    private BuildOption(int lordCivID, int puppetCivID, int provinceID, int building, int buildingID, int cost, int time, int imageID, String buildingName, String error) {
      this.lordCivID = lordCivID;
      this.puppetCivID = puppetCivID;
      this.provinceID = provinceID;
      this.building = building;
      this.buildingID = buildingID;
      this.cost = cost;
      this.time = time;
      this.imageID = imageID;
      this.buildingName = buildingName;
      this.error = error;
    }

    public boolean isValid() {
      return this.error == null;
    }

    public String getProvinceName() {
      try {
        return Game.getProvince(this.provinceID).getProvinceName();
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
        return "Bilinmeyen Il";
      }
    }
  }

  private LeaguePuppetBuildManager() {}

  public static BuildOption getOilRigOptionForActivePuppet() {
    return getBuildOption(Game.player.iCivID, getActivePuppetCivID(), false);
  }

  public static BuildOption getOilRefineryOptionForActivePuppet() {
    return getBuildOption(Game.player.iCivID, getActivePuppetCivID(), true);
  }

  public static boolean buildOilRigForActivePuppet() {
    return buildFromOption(getOilRigOptionForActivePuppet());
  }

  public static boolean buildOilRefineryForActivePuppet() {
    return buildFromOption(getOilRefineryOptionForActivePuppet());
  }

  public static boolean queuePuppetBuilding(int provinceID, int building, int buildingID, int lordCivID, boolean fromMulti) {
    try {
      Province province = Game.getProvince(provinceID);
      if (province == null || province.getCivID() <= 0) {
        return false;
      }

      int puppetCivID = province.getCivID();
      if (fromMulti) {
        if (validateProvinceRules(province, building, buildingID) != null) {
          return false;
        }
      } else {
        String error = validatePuppetBuild(lordCivID, puppetCivID, province, building, buildingID);
        if (error != null) {
          return false;
        }
      }

      if (!fromMulti) {
        if (SteamMultiManager.isHost()) {
          M_PuppetBuildBuilding.provinceBuild.add(new M_PuppetBuildBuilding.BuildBuildingData(provinceID, building, buildingID));
        } else {
          M_PuppetBuildBuilding.requestCommand(provinceID, building, buildingID, lordCivID);
          return true;
        }
      }

      int constructionTime = Game.getBuildingConstructionTime(puppetCivID, provinceID, building, buildingID);
      if (!fromMulti) {
        Game.getCiv(lordCivID).fGold -= Game.getBuildingConstructionCost(puppetCivID, provinceID, building, buildingID);
      }

      province.buildingsConstruction.add(new ProvinceConstructionBuilding(building, buildingID, constructionTime, constructionTime));
      province.iBuildingsConstructionSize = province.buildingsConstruction.size();
      Game.gameThreadTurns.addProvinceBuildingsUnderConstruction(provinceID);
      if (lordCivID == Game.player.iCivID || puppetCivID == Game.player.iCivID) {
        Game.menuManager.addRebuildInGame_RightQueue();
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static boolean buildFromOption(BuildOption option) {
    if (option == null || !option.isValid()) {
      Game.menuManager.addToastNegative("Puppet Binasi: ", getError(option), LeagueOilAssets.getOilBarImage());
      return false;
    }

    boolean built = queuePuppetBuilding(option.provinceID, option.building, option.buildingID, option.lordCivID, false);
    if (built) {
      Game.menuManager.addToastPositive(option.buildingName + ": ", option.getProvinceName(), option.imageID >= 0 ? option.imageID : LeagueOilAssets.getOilBarImage());
    } else {
      Game.menuManager.addToastNegative(option.buildingName + ": ", option.getProvinceName(), option.imageID >= 0 ? option.imageID : LeagueOilAssets.getOilBarImage());
    }
    return built;
  }

  private static BuildOption getBuildOption(int lordCivID, int puppetCivID, boolean refinery) {
    try {
      if (!isPlayersPuppet(lordCivID, puppetCivID)) {
        return invalidOption(ERROR_NOT_A_PUPPET);
      }

      LeagueOilManager.OilBuildingData oilBuilding = refinery ? LeagueOilManager.findOilRefineryBuilding() : LeagueOilManager.findOilRigBuilding();
      if (oilBuilding == null) {
        return invalidOption(ERROR_NO_BUILDING_FOUND);
      }

      Province targetProvince = findTargetProvince(puppetCivID, oilBuilding.building, oilBuilding.buildingID);
      if (targetProvince == null) {
        return invalidOption(ERROR_NO_VALID_PROVINCE);
      }

      String error = validatePuppetBuild(lordCivID, puppetCivID, targetProvince, oilBuilding.building, oilBuilding.buildingID);
      if (error != null) {
        return invalidOption(error);
      }

      int cost = Game.getBuildingConstructionCost(puppetCivID, targetProvince.getProvinceID(), oilBuilding.building, oilBuilding.buildingID);
      int time = Game.getBuildingConstructionTime(puppetCivID, targetProvince.getProvinceID(), oilBuilding.building, oilBuilding.buildingID);
      return new BuildOption(lordCivID, puppetCivID, targetProvince.getProvinceID(), oilBuilding.building, oilBuilding.buildingID, cost, time, oilBuilding.imageID, oilBuilding.name, null);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return invalidOption(ERROR_NO_VALID_PROVINCE);
    }
  }

  private static Province findTargetProvince(int puppetCivID, int building, int buildingID) {
    try {
      if (Game.iActiveProvince >= 0) {
        Province activeProvince = Game.getProvince(Game.iActiveProvince);
        if (activeProvince != null && activeProvince.getCivID() == puppetCivID && canBuildInProvince(activeProvince, building, buildingID)) {
          return activeProvince;
        }
      }

      Civilization puppet = Game.getCiv(puppetCivID);
      for (int i = 0; i < puppet.getNumOfProvinces(); i++) {
        Province province = Game.getProvince(puppet.getProvinceID(i));
        if (province != null && canBuildInProvince(province, building, buildingID)) {
          return province;
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }

    return null;
  }

  private static boolean canBuildInProvince(Province province, int building, int buildingID) {
    return validateProvinceRules(province, building, buildingID) == null;
  }

  private static String validatePuppetBuild(int lordCivID, int puppetCivID, Province province, int building, int buildingID) {
    if (!isPlayersPuppet(lordCivID, puppetCivID)) {
      return ERROR_NOT_A_PUPPET;
    }

    String provinceError = validateProvinceRules(province, building, buildingID);
    if (provinceError != null) {
      return provinceError;
    }

    int cost = Game.getBuildingConstructionCost(puppetCivID, province.getProvinceID(), building, buildingID);
    if (Game.getCiv(lordCivID).fGold < cost) {
      return ERROR_NOT_ENOUGH_GOLD;
    }

    return null;
  }

  private static String validateProvinceRules(Province province, int building, int buildingID) {
    try {
      if (province == null) {
        return ERROR_NO_VALID_PROVINCE;
      }

      if (province.isOccupied()) {
        return ERROR_PROVINCE_OCCUPIED;
      }
      if (province.getUsedBuildingsSlots() >= province.iBuildingsLimit) {
        return ERROR_NO_BUILDING_SLOT;
      }

      BuildingsManager.Buildings data = BuildingsManager.buildings.get(building);
      if (data == null) {
        return ERROR_NO_BUILDING_FOUND;
      }
      if (data.RequiredResource >= 0 && data.RequiredResource != province.getResourceID()) {
        return ERROR_WRONG_RESOURCE;
      }
      if (data.RequiredGovernmentID >= 0 && data.RequiredGovernmentID != Game.getCiv(province.getCivID()).getIdeologyID()) {
        return ERROR_WRONG_GOVERNMENT;
      }
      if (data.RequiredReligionID >= 0 && data.RequiredReligionID != Game.getCiv(province.getCivID()).getReligionID()) {
        return ERROR_WRONG_RELIGION;
      }
      if (data.SeaAccessRequired && province.getLevelOfPort() < 0) {
        return ERROR_SEA_ACCESS;
      }
      if (province.buildingBuilt(building, buildingID)) {
        return ERROR_ALREADY_BUILT;
      }
      if (province.isUnderConstruction(building, buildingID)) {
        return ERROR_ALREADY_QUEUED;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return ERROR_NO_VALID_PROVINCE;
    }

    return null;
  }

  private static boolean isPlayersPuppet(int lordCivID, int puppetCivID) {
    try {
      return (lordCivID > 0 && puppetCivID > 0 && lordCivID != puppetCivID && Game.getCiv(puppetCivID).getPuppetOfCivID() == lordCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static int getActivePuppetCivID() {
    try {
      return (aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ.iActiveCivID > 0) ? aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ.iActiveCivID : Game.player.iCivID;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return -1;
    }
  }

  private static BuildOption invalidOption(String error) {
    return new BuildOption(-1, -1, -1, -1, -1, 0, 0, LeagueOilAssets.getOilBarImage(), "Petrol Binasi", error);
  }

  private static String getError(BuildOption option) {
    return (option != null && option.error != null) ? option.error : ERROR_NO_VALID_PROVINCE;
  }
}
