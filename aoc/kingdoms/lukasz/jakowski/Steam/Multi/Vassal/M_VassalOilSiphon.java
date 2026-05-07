package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import java.nio.ByteBuffer;

public class M_VassalOilSiphon {
  public static void requestCommand(int lordCivID, int vassalCivID) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(12);
      buffer.putInt(M_MessageType.LEAGUE_VASSAL_OIL_SIPHON_REQUEST.ordinal());
      buffer.putInt(lordCivID);
      buffer.putInt(vassalCivID);
      buffer.flip();
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      int lordCivID = buffer.getInt();
      int vassalCivID = buffer.getInt();
      boolean active = LeagueOilManager.toggleOilSiphon(lordCivID, vassalCivID);
      serializeCommand(lordCivID, vassalCivID, active);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static void serializeCommand(int lordCivID, int vassalCivID, boolean active) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(16);
      buffer.putInt(M_MessageType.LEAGUE_VASSAL_OIL_SIPHON_COMMAND.ordinal());
      buffer.putInt(lordCivID);
      buffer.putInt(vassalCivID);
      buffer.putInt(active ? 1 : 0);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      int lordCivID = buffer.getInt();
      int vassalCivID = buffer.getInt();
      boolean active = (buffer.getInt() == 1);
      LeagueOilManager.setOilSiphonActive(lordCivID, vassalCivID, active);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }
}
