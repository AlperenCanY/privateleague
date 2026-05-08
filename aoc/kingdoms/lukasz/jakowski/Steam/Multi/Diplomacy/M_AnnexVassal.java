package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_AnnexVassal {
  public static void requestCommand(int lordCivID, int vassalCivID) {
    try {
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
      byteBuffer.putInt(M_MessageType.DIPLOMACY_ANNEX_VASSAL_REQUEST.ordinal());
      byteBuffer.putInt(lordCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.flip();
      SteamMultiManager.sendDataToHost_Command(byteBuffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer byteBuffer) {
    try {
      int lordCivID = byteBuffer.getInt();
      int vassalCivID = byteBuffer.getInt();
      applyAnnexVassal(lordCivID, vassalCivID, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int lordCivID, int vassalCivID) {
    try {
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
      byteBuffer.putInt(M_MessageType.DIPLOMACY_ANNEX_VASSAL_COMMAND.ordinal());
      byteBuffer.putInt(lordCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer byteBuffer) {
    try {
      int lordCivID = byteBuffer.getInt();
      int vassalCivID = byteBuffer.getInt();
      applyAnnexVassalCommand(lordCivID, vassalCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static boolean applyAnnexVassal(int lordCivID, int vassalCivID, boolean fromMulti) {
    try {
      if (!canAnnexVassal(lordCivID, vassalCivID)) {
        return false;
      }
      if (!fromMulti) {
        if (SteamMultiManager.isHost()) {
          serializeCommand(lordCivID, vassalCivID);
        } else {
          requestCommand(lordCivID, vassalCivID);
          return true;
        }
      }
      return applyAnnexVassalCommand(lordCivID, vassalCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static boolean canAnnexVassal(int lordCivID, int vassalCivID) {
    if (lordCivID <= 0 || vassalCivID <= 0 || lordCivID == vassalCivID) {
      return false;
    }
    if (Game.getCiv(vassalCivID).getPuppetOfCivID() != lordCivID) {
      if (lordCivID == Game.player.iCivID) {
        Game.menuManager.addToast_Error("Vasal degil", Images.vassal);
      }
      return false;
    }
    return Game.getCiv(vassalCivID).getNumOfProvinces() > 0;
  }

  private static boolean applyAnnexVassalCommand(int lordCivID, int vassalCivID) {
    try {
      if (!canAnnexVassal(lordCivID, vassalCivID)) {
        return false;
      }
      while (Game.getCiv(vassalCivID).getNumOfProvinces() > 0) {
        int provinceID = Game.getCiv(vassalCivID).getProvinceID(Game.getCiv(vassalCivID).getNumOfProvinces() - 1);
        Game.getProvince(provinceID).setCivID(lordCivID);
        Game.updateProvinceBorder(provinceID);
        if (lordCivID == Game.player.iCivID || vassalCivID == Game.player.iCivID) {
          Game.player.fog.updateFogOfWar(provinceID);
        }
      }
      Game.getCiv(vassalCivID).setPuppetOfCivID(vassalCivID);
      Game.getCiv(lordCivID).moveCapital_ToLargestProvince();
      Game.getCiv(lordCivID).updateArmyImgID();
      Game.getCiv(vassalCivID).updateArmyImgID();
      Game.getCiv(lordCivID).updateVassalsColors();
      if (lordCivID == Game.player.iCivID || vassalCivID == Game.player.iCivID) {
        Game.menuManager.addToastPositive("Annex Vasal: ", Game.getCiv(vassalCivID).getCivName(), Images.vassal);
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }
}
