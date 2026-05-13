package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.BonusesManager;
import aoc.kingdoms.lukasz.map.BuildingsManager;
import aoc.kingdoms.lukasz.map.ResourcesManager;
import aoc.kingdoms.lukasz.map.province.Province;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructionBuilding;
import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
import java.nio.ByteBuffer;

public class M_SyncBuildings {
  private static final int PHASE_CLEAR = 0;
  private static final int PHASE_BUILT = 1;
  private static final int PHASE_CONSTRUCTION = 2;
  private static final int PHASE_FINISH = 3;

  public static void serializeData() {
    try {
      rebuildBuildingsData();
      sendPhase(PHASE_CLEAR);
      serializeBuiltBuildings();
      serializeBuildingsConstruction();
      sendPhase(PHASE_FINISH);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void sendPhase(int phase) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(8);
    buffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
    buffer.putInt(phase);
    buffer.flip();
    SteamMultiManager.sendDataToPlayers_Large(buffer);
  }

  private static void serializeBuiltBuildings() {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
      buffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
      buffer.putInt(PHASE_BUILT);

      for (int provinceID = 0; provinceID < Game.getProvincesSize(); provinceID++) {
        Province province = Game.getProvince(provinceID);
        for (int i = 0; i < province.iBuildingsSize; i++) {
          ProvinceConstructedBuilding building = province.getBuildings(i);
          if (!isValidBuilding(provinceID, building.getBuilding(), building.getBuildingID())) {
            continue;
          }
          if (buffer.remaining() < 12) {
            flushAndRestart(buffer, PHASE_BUILT);
          }
          buffer.putInt(provinceID);
          buffer.putInt(building.getBuilding());
          buffer.putInt(building.getBuildingID());
        }
      }

      if (buffer.position() > 8) {
        buffer.flip();
        SteamMultiManager.sendDataToPlayers_Large(buffer);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void serializeBuildingsConstruction() {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
      buffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
      buffer.putInt(PHASE_CONSTRUCTION);

      for (int provinceID = 0; provinceID < Game.getProvincesSize(); provinceID++) {
        Province province = Game.getProvince(provinceID);
        for (int i = 0; i < province.iBuildingsConstructionSize; i++) {
          ProvinceConstructionBuilding building = province.getBuildingsConstruction(i);
          if (!isValidBuilding(provinceID, building.getBuilding(), building.getBuildingID())) {
            continue;
          }
          if (buffer.remaining() < 20) {
            flushAndRestart(buffer, PHASE_CONSTRUCTION);
          }
          buffer.putInt(provinceID);
          buffer.putInt(building.getBuilding());
          buffer.putInt(building.getBuildingID());
          buffer.putInt(Math.max(1, building.getConstructionTime()));
          buffer.putInt(Math.max(1, Math.min(building.getConstructionTimeLeft(), Math.max(1, building.getConstructionTime()))));
        }
      }

      if (buffer.position() > 8) {
        buffer.flip();
        SteamMultiManager.sendDataToPlayers_Large(buffer);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void flushAndRestart(ByteBuffer buffer, int phase) {
    buffer.flip();
    SteamMultiManager.sendDataToPlayers_Large(buffer);
    buffer.clear();
    buffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
    buffer.putInt(phase);
  }

  public static void readData(ByteBuffer buffer) {
    try {
      if (buffer.remaining() < 4) {
        return;
      }
      int phase = buffer.getInt();
      if (phase == PHASE_CLEAR) {
        clearBuildings();
      } else if (phase == PHASE_BUILT) {
        readBuiltBuildings(buffer);
      } else if (phase == PHASE_CONSTRUCTION) {
        readBuildingsConstruction(buffer);
      } else if (phase == PHASE_FINISH) {
        rebuildBuildingsData();
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void clearBuildings() {
    try {
      if (Game.gameThreadTurns != null) {
        Game.gameThreadTurns.provincesBuildingsUnderConstruction.clear();
      }
      for (int provinceID = 0; provinceID < Game.getProvincesSize(); provinceID++) {
        Province province = Game.getProvince(provinceID);
        province.buildings.clear();
        province.iBuildingsSize = 0;
        province.buildingsConstruction.clear();
        province.iBuildingsConstructionSize = 0;
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void readBuiltBuildings(ByteBuffer buffer) {
    while (buffer.remaining() >= 12) {
      int provinceID = buffer.getInt();
      int building = buffer.getInt();
      int buildingID = buffer.getInt();
      if (isValidBuilding(provinceID, building, buildingID)) {
        Game.getProvince(provinceID).addNewBuilding(new ProvinceConstructedBuilding(building, buildingID));
      }
    }
  }

  private static void readBuildingsConstruction(ByteBuffer buffer) {
    while (buffer.remaining() >= 20) {
      int provinceID = buffer.getInt();
      int building = buffer.getInt();
      int buildingID = buffer.getInt();
      int constructionTime = Math.max(1, buffer.getInt());
      int constructionTimeLeft = Math.max(1, Math.min(buffer.getInt(), constructionTime));
      if (isValidBuilding(provinceID, building, buildingID)) {
        Game.getProvince(provinceID).addBuildingConstruction_Load(new ProvinceConstructionBuilding(building, buildingID, constructionTime, constructionTimeLeft));
      }
    }
  }

  private static boolean isValidBuilding(int provinceID, int building, int buildingID) {
    try {
      if (provinceID < 0 || provinceID >= Game.getProvincesSize()) {
        return false;
      }
      if (Game.getProvince(provinceID).getSeaProvince()) {
        return false;
      }
      if (building < 0 || building >= BuildingsManager.buildings.size()) {
        return false;
      }
      BuildingsManager.Buildings data = (BuildingsManager.Buildings)BuildingsManager.buildings.get(building);
      return data != null && data.Name != null && buildingID >= 0 && buildingID < data.Name.length;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static void rebuildBuildingsData() {
    try {
      BonusesManager.initAndBuildProvinceBonuses();
      Game.initProvinceData();
      for (int provinceID = 0; provinceID < Game.getProvincesSize(); provinceID++) {
        Game.getProvince(provinceID).updateBuildingLimit();
        Game.getProvince(provinceID).updateInfrastructureMax();
        Game.getProvince(provinceID).updateProvinceIncome();
      }
      ResourcesManager.updateWorldResourcesProduced(true);
      ResourcesManager.initUniqueCivsGoods();
      Game.mapBG.requestToDisposeMinimap = true;
      Game.menuManager.addRebuildInGame_RightQueue();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
