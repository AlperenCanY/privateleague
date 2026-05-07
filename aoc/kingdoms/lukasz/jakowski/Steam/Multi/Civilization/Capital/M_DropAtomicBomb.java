package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.RendererGame;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_DropAtomicBomb {
  public static void requestCommand(int civID, int provinceID) {
    try {
      if (civID < 0 || civID >= Game.getCivsSize() || provinceID < 0 || provinceID >= Game.getProvincesSize()) {
        return;
      }
      if (Game.getCiv(civID).getNukes() <= 0) {
        return;
      }
      if (SteamMultiManager.isHost) {
        ByteBuffer hostBuffer = ByteBuffer.allocateDirect(8);
        hostBuffer.putInt(civID);
        hostBuffer.putInt(provinceID);
        hostBuffer.flip();
        readRequestHost(hostBuffer);
        return;
      }
      ByteBuffer buffer = ByteBuffer.allocateDirect(12);
      buffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_REQUEST.ordinal());
      buffer.putInt(civID);
      buffer.putInt(provinceID);
      buffer.flip();
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      int civID = buffer.getInt();
      int provinceID = buffer.getInt();
      if (civID < 0 || civID >= Game.getCivsSize() || provinceID < 0 || provinceID >= Game.getProvincesSize()) {
        return;
      }
      if (Game.getCiv(civID).getNukes() <= 0) {
        return;
      }
      if (Game.dropAtomicBomb(civID, provinceID) == 1) {
        serializeCommand(civID, provinceID, Game.getCiv(civID).getNukes());
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int civID, int provinceID, int nukesLeft) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(16);
      buffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_COMMAND.ordinal());
      buffer.putInt(civID);
      buffer.putInt(provinceID);
      buffer.putInt(nukesLeft);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      int civID = buffer.getInt();
      int provinceID = buffer.getInt();
      int nukesLeft = buffer.getInt();
      applyAtomicBomb(civID, provinceID, nukesLeft);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void applyAtomicBomb(int civID, int provinceID, int nukesLeft) {
    Game.getCiv(civID).setNukes(Math.max(0, nukesLeft));

    int casualties = Game.getProvince(provinceID).atomicBombDropped();

    if (civID == Game.player.iCivID || Game.getProvince(provinceID).getCivID() == Game.player.iCivID) {
      InGame_Info.iCivID = civID;
      InGame_Info.iCivID2 = Game.getProvince(provinceID).getCivID();
      Game.menuManager.rebuildInGame_Info(
          Game.lang.get("AtomicBombing") + ": " + Game.getProvince(provinceID).getProvinceName(),
          Game.lang.get("Casualties") + ": " + CFG.getNumberWithSpaces("" + CFG.getPrecision2(casualties, 1)));
      InGame_Info.imgID = Images.infoAtomic;

      if (civID == Game.player.iCivID) {
        SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.DROP_NUKE);
      }
    }

    RendererGame.addNuke(provinceID);
  }
}
