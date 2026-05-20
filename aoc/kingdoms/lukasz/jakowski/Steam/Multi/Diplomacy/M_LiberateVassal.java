package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_LiberateVassal {
  public static final int OP_CODE = -881001;

  private static boolean isNetworkGame() {
    return (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null && SteamMultiManager.lobbyData.gameStarted);
  }

  public static void requestCommand(int lordCivID, int vassalCivID) {
    try {
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
      byteBuffer.putInt(M_MessageType.DIPLOMACY_ANNEX_VASSAL_REQUEST.ordinal());
      byteBuffer.putInt(OP_CODE);
      byteBuffer.putInt(lordCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.flip();
      SteamMultiManager.sendDataToHost_Command(byteBuffer);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void serializeCommand(int lordCivID, int vassalCivID) {
    try {
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
      byteBuffer.putInt(M_MessageType.DIPLOMACY_ANNEX_VASSAL_COMMAND.ordinal());
      byteBuffer.putInt(OP_CODE);
      byteBuffer.putInt(lordCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readRequestHostTail(ByteBuffer byteBuffer) {
    try {
      int lordCivID = byteBuffer.getInt();
      int vassalCivID = byteBuffer.getInt();
      applyLiberateVassal(lordCivID, vassalCivID, false);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readCommandTail(ByteBuffer byteBuffer) {
    try {
      int lordCivID = byteBuffer.getInt();
      int vassalCivID = byteBuffer.getInt();
      applyLiberateVassalCommand(lordCivID, vassalCivID);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static boolean applyLiberateVassal(int lordCivID, int vassalCivID, boolean fromNetwork) {
    try {
      if (!canLiberateVassal(lordCivID, vassalCivID)) {
        return false;
      }
      if (!fromNetwork && isNetworkGame()) {
        if (SteamMultiManager.isHost()) {
          serializeCommand(lordCivID, vassalCivID);
        } else {
          requestCommand(lordCivID, vassalCivID);
          return true;
        }
      }
      return applyLiberateVassalCommand(lordCivID, vassalCivID);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      return false;
    }
  }

  private static boolean canLiberateVassal(int lordCivID, int vassalCivID) {
    return (lordCivID > 0 && vassalCivID > 0 && lordCivID != vassalCivID && Game.getCiv(vassalCivID).getPuppetOfCivID() == lordCivID);
  }

  public static boolean applyLiberateVassalCommand(int lordCivID, int vassalCivID) {
    try {
      if (!canLiberateVassal(lordCivID, vassalCivID)) {
        return false;
      }
      DiplomacyManager.removeVassal(vassalCivID);
      Game.getCiv(lordCivID).updateVassalsColors();
      Game.getCiv(vassalCivID).updateArmyImgID();
      if (lordCivID == Game.player.iCivID || vassalCivID == Game.player.iCivID) {
        InGame_Info.iCivID = vassalCivID;
        InGame_Info.iCivID2 = vassalCivID;
        Game.menuManager.rebuildInGame_Info(Game.lang.get("Liberation"), Game.getCiv(vassalCivID).getCivName());
        InGame_Info.imgID = Images.infoDiplomacy;
        if (Game.getCiv(lordCivID).getCapitalProvinceID() >= 0 && Game.getCiv(vassalCivID).getCapitalProvinceID() >= 0) {
          ProvinceDraw.addDiplomacyLines(Game.getCiv(lordCivID).getCapitalProvinceID(), Game.getCiv(vassalCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_PEACE);
        }
      }
      if (Game.menuManager != null && Game.menuManager.getVisibleInGame_PopUp()) {
        Game.menuManager.setVisibleInGame_PopUp(false);
      }
      return true;
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      return false;
    }
  }
}
