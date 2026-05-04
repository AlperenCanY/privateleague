package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.puppet.LeagueVassalManager;
import java.nio.ByteBuffer;

public class M_Vassal_Annex {
  public static void requestCommand(int lordCivID, int puppetCivID) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(12);
      buffer.putInt(M_MessageType.VASSAL_ANNEX_REQUEST.ordinal());
      buffer.putInt(lordCivID);
      buffer.putInt(puppetCivID);
      buffer.flip();
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      int lordCivID = buffer.getInt();
      int puppetCivID = buffer.getInt();
      applyAnnex(lordCivID, puppetCivID, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int lordCivID, int puppetCivID) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(12);
      buffer.putInt(M_MessageType.VASSAL_ANNEX_COMMAND.ordinal());
      buffer.putInt(lordCivID);
      buffer.putInt(puppetCivID);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      int lordCivID = buffer.getInt();
      int puppetCivID = buffer.getInt();
      LeagueVassalManager.annexVassalLocal(lordCivID, puppetCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static boolean applyAnnex(int lordCivID, int puppetCivID, boolean fromCommand) {
    try {
      if (!fromCommand) {
        if (SteamMultiManager.isHost()) {
          serializeCommand(lordCivID, puppetCivID);
        } else {
          requestCommand(lordCivID, puppetCivID);
          return true;
        }
      }
      return LeagueVassalManager.annexVassalLocal(lordCivID, puppetCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }
}
