package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetBuildManager;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class M_PuppetBuildBuilding {
  public static class BuildBuildingData {
    public int provinceID;
    public int building;
    public int buildingID;

    public BuildBuildingData(int provinceID, int building, int buildingID) {
      this.provinceID = provinceID;
      this.building = building;
      this.buildingID = buildingID;
    }
  }

  public static void requestCommand(int provinceID, int building, int buildingID, int lordCivID) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(20);
      buffer.putInt(M_MessageType.PROVINCE_PUPPET_BUILD_BUILDING_REQUEST.ordinal());
      buffer.putInt(provinceID);
      buffer.putInt(building);
      buffer.putInt(buildingID);
      buffer.putInt(lordCivID);
      buffer.flip();
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      int provinceID = buffer.getInt();
      int building = buffer.getInt();
      int buildingID = buffer.getInt();
      int lordCivID = buffer.getInt();
      LeaguePuppetBuildManager.queuePuppetBuilding(provinceID, building, buildingID, lordCivID, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static List<BuildBuildingData> provinceBuild = Collections.synchronizedList(new ArrayList<>());

  public static void serializeCommand_All() {
    try {
      if (!provinceBuild.isEmpty()) {
        ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
        buffer.putInt(M_MessageType.PROVINCE_PUPPET_BUILD_BUILDING_COMMANDS.ordinal());

        int entrySize = 12;
        for (int i = provinceBuild.size() - 1; i >= 0; i--) {
          if (buffer.remaining() < entrySize) {
            buffer.flip();
            SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
            buffer.clear();
            buffer.putInt(M_MessageType.PROVINCE_PUPPET_BUILD_BUILDING_COMMANDS.ordinal());
          }

          buffer.putInt(provinceBuild.get(i).provinceID);
          buffer.putInt(provinceBuild.get(i).building);
          buffer.putInt(provinceBuild.get(i).buildingID);
          provinceBuild.remove(i);
        }

        if (buffer.position() > 4) {
          buffer.flip();
          SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      while (buffer.remaining() >= 12) {
        int provinceID = buffer.getInt();
        int building = buffer.getInt();
        int buildingID = buffer.getInt();
        LeaguePuppetBuildManager.queuePuppetBuilding(provinceID, building, buildingID, -1, true);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
