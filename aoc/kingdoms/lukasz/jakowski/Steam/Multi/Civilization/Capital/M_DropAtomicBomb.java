package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Renderer.RendererGame;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
import aoc.kingdoms.lukasz.textures.Images;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class M_DropAtomicBomb {
  private static final Set<String> locallyAppliedRequests = new HashSet<>();
  private static final Set<String> appliedCommands = new HashSet<>();

  public static void requestCommand(int civID, int provinceID) {
    try {
      log("requestCommand enter civID=" + civID + ", provinceID=" + provinceID + ", nukes=" + safeNukes(civID));
      if (civID < 0 || civID >= Game.getCivsSize() || provinceID < 0 || provinceID >= Game.getProvincesSize()) {
        log("requestCommand reject invalid ids civID=" + civID + ", provinceID=" + provinceID);
        return;
      }
      if (Game.getCiv(civID).getNukes() <= 0) {
        log("requestCommand reject no nukes civID=" + civID);
        return;
      }
      if (SteamMultiManager.isHost) {
        log("requestCommand host direct readRequestHost civID=" + civID + ", provinceID=" + provinceID);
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
      log("requestCommand nonhost sendDataToHost_Command civID=" + civID + ", provinceID=" + provinceID);
      SteamMultiManager.sendDataToHost_Command(buffer);
      applyLocalRequest(civID, provinceID);
    } catch (Exception ex) {
      log("requestCommand exception " + ex);
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      int civID = buffer.getInt();
      int provinceID = buffer.getInt();
      log("readRequestHost enter civID=" + civID + ", provinceID=" + provinceID + ", nukesBefore=" + safeNukes(civID));
      if (civID < 0 || civID >= Game.getCivsSize() || provinceID < 0 || provinceID >= Game.getProvincesSize()) {
        log("readRequestHost reject invalid ids civID=" + civID + ", provinceID=" + provinceID);
        return;
      }
      if (Game.getCiv(civID).getNukes() <= 0) {
        log("readRequestHost reject no nukes civID=" + civID);
        return;
      }
      int nukesBefore = Game.getCiv(civID).getNukes();
      Game.dropAtomicBomb(civID, provinceID);
      if (Game.getCiv(civID).getNukes() < nukesBefore) {
        log("readRequestHost drop ok civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
        serializeCommand(civID, provinceID, Game.getCiv(civID).getNukes());
      } else {
        log("readRequestHost drop failed civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
      }
    } catch (Exception ex) {
      log("readRequestHost exception " + ex);
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int civID, int provinceID, int nukesLeft) {
    try {
      log("serializeCommand send normal+large civID=" + civID + ", provinceID=" + provinceID + ", nukesLeft=" + nukesLeft);
      SteamMultiManager.sendDataToPlayers_Command(buildCommandBuffer(civID, provinceID, nukesLeft));
      SteamMultiManager.sendDataToPlayers_CommandsLarge(buildCommandBuffer(civID, provinceID, nukesLeft));
      log("serializeCommand sent civID=" + civID + ", provinceID=" + provinceID + ", nukesLeft=" + nukesLeft);
    } catch (Exception ex) {
      log("serializeCommand exception " + ex);
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      int civID = buffer.getInt();
      int provinceID = buffer.getInt();
      int nukesLeft = buffer.getInt();
      String key = getRequestKey(civID, provinceID);
      log("readCommand enter civID=" + civID + ", provinceID=" + provinceID + ", nukesLeft=" + nukesLeft + ", key=" + key + ", nukesBefore=" + safeNukes(civID));
      if (locallyAppliedRequests.remove(key)) {
        appliedCommands.add(key);
        Game.getCiv(civID).setNukes(Math.max(0, nukesLeft));
        rebuildNukesMenuIfVisible();
        log("readCommand local-confirm only civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
        return;
      }
      if (!appliedCommands.add(key)) {
        Game.getCiv(civID).setNukes(Math.max(0, nukesLeft));
        rebuildNukesMenuIfVisible();
        log("readCommand duplicate only civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
        return;
      }
      applyAtomicBomb(civID, provinceID, nukesLeft);
      log("readCommand applied civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
    } catch (Exception ex) {
      log("readCommand exception " + ex);
      CFG.exceptionStack(ex);
    }
  }

  private static void applyLocalRequest(int civID, int provinceID) {
    try {
      String key = getRequestKey(civID, provinceID);
      log("applyLocalRequest enter civID=" + civID + ", provinceID=" + provinceID + ", key=" + key + ", nukesBefore=" + safeNukes(civID));
      int nukesBefore = Game.getCiv(civID).getNukes();
      Game.dropAtomicBomb(civID, provinceID);
      if (Game.getCiv(civID).getNukes() < nukesBefore) {
        locallyAppliedRequests.add(key);
        rebuildNukesMenuIfVisible();
        log("applyLocalRequest drop ok civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
      } else {
        log("applyLocalRequest drop failed civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
      }
    } catch (Exception ex) {
      log("applyLocalRequest exception " + ex);
      CFG.exceptionStack(ex);
    }
  }

  private static void applyAtomicBomb(int civID, int provinceID, int nukesLeft) {
    log("applyAtomicBomb enter civID=" + civID + ", provinceID=" + provinceID + ", nukesLeft=" + nukesLeft + ", nukesBefore=" + safeNukes(civID));
    Game.getCiv(civID).setNukes(Math.max(0, nukesLeft));

    int casualties = Game.getProvince(provinceID).atomicBombDropped();
    log("applyAtomicBomb province atomicBombDropped casualties=" + casualties + ", provinceOwner=" + Game.getProvince(provinceID).getCivID());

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
    rebuildNukesMenuIfVisible();
    log("applyAtomicBomb done civID=" + civID + ", provinceID=" + provinceID + ", nukesAfter=" + safeNukes(civID));
  }

  private static String getRequestKey(int civID, int provinceID) {
    return civID + ":" + provinceID + ":" + Game_Calendar.TURN_ID;
  }

  private static ByteBuffer buildCommandBuffer(int civID, int provinceID, int nukesLeft) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(16);
    buffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_COMMAND.ordinal());
    buffer.putInt(civID);
    buffer.putInt(provinceID);
    buffer.putInt(nukesLeft);
    buffer.flip();
    return buffer;
  }

  private static void rebuildNukesMenuIfVisible() {
    try {
      if (Game.menuManager.getVisibleInGame_Nukes()) {
        Game.menuManager.rebuildInGame_Nukes();
        log("rebuildNukesMenuIfVisible rebuilt");
      } else {
        log("rebuildNukesMenuIfVisible skipped not visible");
      }
    } catch (Exception ex) {
      log("rebuildNukesMenuIfVisible exception " + ex);
      CFG.exceptionStack(ex);
    }
  }

  private static int safeNukes(int civID) {
    try {
      if (civID < 0 || civID >= Game.getCivsSize()) {
        return -9999;
      }
      return Game.getCiv(civID).getNukes();
    } catch (Exception ex) {
      return -9998;
    }
  }

  private static void log(String message) {
    PrintWriter out = null;
    try {
      out = new PrintWriter(new FileWriter("aoh3_multi_nuke_debug.log", true));
      out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date())
          + " [host=" + SteamMultiManager.isHost
          + ", player=" + Game.player.iCivID
          + ", turn=" + Game_Calendar.TURN_ID
          + "] " + message);
    } catch (Exception ignored) {
    } finally {
      try {
        if (out != null) {
          out.close();
        }
      } catch (Exception ignored) {
      }
    }
  }
}
