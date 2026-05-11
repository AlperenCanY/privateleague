package aoc.kingdoms.lukasz.league.navy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Update;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.army.ArmyDivision;
import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class LeagueNavalTransportManager {
  private static final Map<String, TransportState> transportStates = new HashMap<>();

  private LeagueNavalTransportManager() {}

  public static boolean isTransportMerged(int provinceID, String armyKey) {
    if (provinceID < 0 || armyKey == null || armyKey.length() == 0) {
      return false;
    }
    TransportState state = getTransportState(armyKey);
    if (state == null) {
      return false;
    }
    if (Game.getProvince(provinceID).getArmy(armyKey) != null) {
      state.provinceID = provinceID;
    }
    return true;
  }

  public static boolean hasSelectedTransportArmy(int provinceID) {
    for (int i = 0; i < Game.activeArmySize; i++) {
      Game.HoveredArmy hoveredArmy = (Game.HoveredArmy)Game.activeArmy.get(i);
      if (hoveredArmy.iProvinceID == provinceID && isTransportMerged(provinceID, hoveredArmy.key)) {
        return true;
      }
    }
    return false;
  }

  public static String[] findSelectedTransportPair(int provinceID, int civID) {
    String navalKey = null;
    String landKey = null;
    for (int i = 0; i < Game.activeArmySize; i++) {
      Game.HoveredArmy hoveredArmy = (Game.HoveredArmy)Game.activeArmy.get(i);
      if (hoveredArmy.iProvinceID != provinceID || hoveredArmy.iCivID != civID) {
        continue;
      }
      if (isTransportMerged(provinceID, hoveredArmy.key)) {
        return null;
      }
      if (NavalArmyManager.isNavalArmyDivision(provinceID, hoveredArmy.key)) {
        if (navalKey == null) {
          navalKey = hoveredArmy.key;
        }
      } else if (landKey == null) {
        landKey = hoveredArmy.key;
      }
    }
    if (navalKey == null || landKey == null || navalKey.equals(landKey)) {
      return null;
    }
    return new String[] { navalKey, landKey };
  }

  public static String attachTransport(int provinceID, String navalKey, String landKey) {
    try {
      if (navalKey == null || landKey == null || navalKey.equals(landKey)) {
        return null;
      }
      ArmyDivision navalArmy = Game.getProvince(provinceID).getArmy(navalKey);
      ArmyDivision landArmy = Game.getProvince(provinceID).getArmy(landKey);
      if (navalArmy == null || landArmy == null) {
        return null;
      }
      if (navalArmy.civID != landArmy.civID || !NavalArmyManager.isNavalArmyDivision(provinceID, navalKey) || NavalArmyManager.isNavalArmyDivision(provinceID, landKey)) {
        return null;
      }

      TransportState state = new TransportState();
      state.provinceID = provinceID;
      state.civID = navalArmy.civID;
      state.mergedArmyKey = navalArmy.key;
      state.navalArmyKey = navalArmy.key;
      state.landArmyKey = landArmy.key;
      state.navalGeneral = navalArmy.armyGeneral;
      state.landGeneral = landArmy.armyGeneral;

      List<ArmyRegiment> mergedRegiments = new ArrayList<>();
      for (int i = 0; i < navalArmy.iArmyRegimentSize; i++) {
        ArmyRegiment regiment = (ArmyRegiment)navalArmy.lArmyRegiment.get(i);
        state.navalRegimentKeys.add(regiment.key);
        mergedRegiments.add(regiment);
      }
      for (int j = 0; j < landArmy.iArmyRegimentSize; j++) {
        ArmyRegiment regiment = (ArmyRegiment)landArmy.lArmyRegiment.get(j);
        state.landRegimentKeys.add(regiment.key);
        mergedRegiments.add(regiment);
      }

      navalArmy.updateRegiment(mergedRegiments);
      if (state.navalGeneral != null) {
        navalArmy.setArmyGeneral(state.navalGeneral);
      } else if (state.landGeneral != null) {
        navalArmy.setArmyGeneral(state.landGeneral);
      }

      Game.getProvince(provinceID).removeArmy(landKey);
      transportStates.remove(landKey);
      transportStates.put(navalArmy.key, state);
      return navalArmy.key;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return null;
    }
  }

  public static String detachTransport(int provinceID, String mergedArmyKey) {
    try {
      TransportState state = getTransportState(mergedArmyKey);
      if (state == null) {
        return null;
      }
      int resolvedProvinceID = provinceID;
      if (Game.getProvince(resolvedProvinceID).getArmy(mergedArmyKey) == null && state.provinceID >= 0 && state.provinceID < Game.getProvincesSize()) {
        resolvedProvinceID = state.provinceID;
      } else {
        state.provinceID = resolvedProvinceID;
      }
      if (Game.getProvince(resolvedProvinceID).getSeaProvince()) {
        Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
        return null;
      }

      ArmyDivision mergedArmy = Game.getProvince(resolvedProvinceID).getArmy(mergedArmyKey);
      if (mergedArmy == null) {
        transportStates.remove(mergedArmyKey);
        return null;
      }

      List<ArmyRegiment> navalRegiments = new ArrayList<>();
      List<ArmyRegiment> landRegiments = new ArrayList<>();
      for (int i = 0; i < mergedArmy.iArmyRegimentSize; i++) {
        ArmyRegiment regiment = (ArmyRegiment)mergedArmy.lArmyRegiment.get(i);
        if (state.navalRegimentKeys.contains(regiment.key)) {
          navalRegiments.add(regiment);
        } else if (state.landRegimentKeys.contains(regiment.key)) {
          landRegiments.add(regiment);
        } else if (NavalArmyManager.isMappedNavalUnitType(regiment.uID)) {
          navalRegiments.add(regiment);
        } else {
          landRegiments.add(regiment);
        }
      }

      int mergedArmyID = Game.getProvince(resolvedProvinceID).getArmyKeyID(mergedArmyKey);
      if (mergedArmyID < 0 || navalRegiments.isEmpty()) {
        return null;
      }

      Game.getProvince(resolvedProvinceID).updateRegiment(mergedArmyID, navalRegiments, true);
      ArmyDivision restoredNavalArmy = Game.getProvince(resolvedProvinceID).getArmy(mergedArmyKey);
      if (restoredNavalArmy != null) {
        restoredNavalArmy.setArmyGeneral(state.navalGeneral);
        resetDetachedArmyState(restoredNavalArmy, resolvedProvinceID);
      }

      String activeArmyKey = mergedArmyKey;
      ArmyDivision restoredLandArmy = null;
      if (!landRegiments.isEmpty()) {
        restoredLandArmy = new ArmyDivision(state.civID, resolvedProvinceID, landRegiments);
        String generatedKey = restoredLandArmy.key;
        restoredLandArmy.key = state.landArmyKey;
        if (state.landGeneral != null) {
          Game.getCiv(state.civID).armiesWithoutGenerals.removeArmyKey(generatedKey);
          restoredLandArmy.setArmyGeneral(state.landGeneral);
        } else {
          Game.getCiv(state.civID).armiesWithoutGenerals.removeArmyKey(generatedKey);
          Game.getCiv(state.civID).armiesWithoutGenerals.addArmyKey(restoredLandArmy.key);
        }
        Game.getProvince(resolvedProvinceID).addArmy(restoredLandArmy);
        resetDetachedArmyState(restoredLandArmy, resolvedProvinceID);
        activeArmyKey = restoredLandArmy.key;
        if (Game.player != null && state.civID == Game.player.iCivID && Game.player.playerData != null && Game.player.playerData.invasion != null) {
          if (!Game.player.playerData.invasion.transferInvasion(mergedArmyKey, restoredLandArmy.key)) {
            Game.player.playerData.invasion.removeInvasion(mergedArmyKey);
          }
        }
      }

      clearMoveState(state.civID, mergedArmyKey);
      refreshDetachedProvince(resolvedProvinceID);
      syncDetachedArmy(restoredNavalArmy);
      syncDetachedArmy(restoredLandArmy);
      transportStates.remove(mergedArmyKey);
      return activeArmyKey;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return null;
    }
  }

  private static void resetDetachedArmyState(ArmyDivision army, int provinceID) {
    try {
      if (army == null) {
        return;
      }
      army.provinceID = provinceID;
      army.iArmyOfProvinceID = provinceID;
      army.setInMovement(false);
      army.inBattle = false;
      army.addedToBattle = false;
      army.inRetreat = false;
      army.iShiftX = army.defaultShiftX();
      army.iShiftY = army.defaultShiftY();
      army.iShiftX_Scaled = 0;
      army.iShiftY_Scaled = 0;
      army.updateMorale();
      army.updateSpeed();
      army.updateArmy(true);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void clearMoveState(int civID, String armyKey) {
    try {
      if (civID >= 0 && civID < Game.getCivsSize() && armyKey != null) {
        Game.getCiv(civID).removeMove(armyKey);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void refreshDetachedProvince(int provinceID) {
    try {
      Game.getProvince(provinceID).updateDrawArmy();
      Game.getProvince(provinceID).updateArmyPosY();
      Game.getProvince(provinceID).checkForBattle();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void syncDetachedArmy(ArmyDivision army) {
    try {
      if (army != null && SteamMultiManager.isHost()) {
        M_Army_Update.serializeArmy(army);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static TransportState getTransportState(String armyKey) {
    TransportState state = transportStates.get(armyKey);
    if (state == null) {
      return null;
    }
    if (state.provinceID >= 0 && state.provinceID < Game.getProvincesSize() && Game.getProvince(state.provinceID).getArmy(armyKey) != null) {
      return state;
    }
    for (int i = 0; i < Game.getProvincesSize(); i++) {
      if (Game.getProvince(i).getArmy(armyKey) != null) {
        state.provinceID = i;
        return state;
      }
    }
    transportStates.remove(armyKey);
    return null;
  }

  private static final class TransportState {
    private int provinceID;
    private int civID;
    private String mergedArmyKey;
    private String navalArmyKey;
    private String landArmyKey;
    private ArmyGeneral navalGeneral;
    private ArmyGeneral landGeneral;
    private final Set<String> navalRegimentKeys = new HashSet<>();
    private final Set<String> landRegimentKeys = new HashSet<>();
  }
}
