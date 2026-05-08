package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_SellVassal {
  public static void requestCommand(int sellerCivID, int buyerCivID, int vassalCivID) {
    try {
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
      byteBuffer.putInt(M_MessageType.DIPLOMACY_SELL_VASSAL_REQUEST.ordinal());
      byteBuffer.putInt(sellerCivID);
      byteBuffer.putInt(buyerCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.flip();
      SteamMultiManager.sendDataToHost_Command(byteBuffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer byteBuffer) {
    try {
      int sellerCivID = byteBuffer.getInt();
      int buyerCivID = byteBuffer.getInt();
      int vassalCivID = byteBuffer.getInt();
      applySellVassal(sellerCivID, buyerCivID, vassalCivID, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int sellerCivID, int buyerCivID, int vassalCivID) {
    try {
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
      byteBuffer.putInt(M_MessageType.DIPLOMACY_SELL_VASSAL_COMMAND.ordinal());
      byteBuffer.putInt(sellerCivID);
      byteBuffer.putInt(buyerCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer byteBuffer) {
    try {
      int sellerCivID = byteBuffer.getInt();
      int buyerCivID = byteBuffer.getInt();
      int vassalCivID = byteBuffer.getInt();
      applySellVassalCommand(sellerCivID, buyerCivID, vassalCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static boolean applySellVassal(int sellerCivID, int buyerCivID, int vassalCivID, boolean fromMulti) {
    try {
      if (!canSellVassal(sellerCivID, buyerCivID, vassalCivID)) {
        return false;
      }
      if (!fromMulti) {
        if (SteamMultiManager.isHost()) {
          serializeCommand(sellerCivID, buyerCivID, vassalCivID);
        } else {
          requestCommand(sellerCivID, buyerCivID, vassalCivID);
          return true;
        }
      }
      return applySellVassalCommand(sellerCivID, buyerCivID, vassalCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static boolean canSellVassal(int sellerCivID, int buyerCivID, int vassalCivID) {
    if (sellerCivID <= 0 || buyerCivID <= 0 || vassalCivID <= 0) {
      return false;
    }
    if (sellerCivID == buyerCivID || sellerCivID == vassalCivID || buyerCivID == vassalCivID) {
      return false;
    }
    if (Game.getCiv(vassalCivID).getPuppetOfCivID() != sellerCivID) {
      if (sellerCivID == Game.player.iCivID) {
        Game.menuManager.addToast_Error("Vasal degil", Images.vassal);
      }
      return false;
    }
    return true;
  }

  private static boolean applySellVassalCommand(int sellerCivID, int buyerCivID, int vassalCivID) {
    try {
      if (!canSellVassal(sellerCivID, buyerCivID, vassalCivID)) {
        return false;
      }
      int tributeLevel = Game.getCiv(sellerCivID).diplomacy.getVassal_TributeLevel(vassalCivID);
      int manpowerLevel = Game.getCiv(sellerCivID).diplomacy.getVassal_ManpowerLevel(vassalCivID);
      boolean canDeclareWar = Game.getCiv(sellerCivID).diplomacy.getVassal_CanDeclareWar(vassalCivID);
      float libertyDesire = Game.getCiv(sellerCivID).diplomacy.getVassal_LibertyDesire(vassalCivID);

      Game.getCiv(vassalCivID).setPuppetOfCivID(buyerCivID);
      Game.getCiv(buyerCivID).diplomacy.setVassal_LoadData(vassalCivID, tributeLevel, manpowerLevel, canDeclareWar, libertyDesire);
      Game.getCiv(vassalCivID).updateArmyImgID();
      Game.getCiv(sellerCivID).updateVassalsColors();
      Game.getCiv(buyerCivID).updateVassalsColors();
      if (sellerCivID == Game.player.iCivID || buyerCivID == Game.player.iCivID || vassalCivID == Game.player.iCivID) {
        Game.menuManager.addToastPositive("Vasal satildi: ", Game.getCiv(vassalCivID).getCivName(), Images.vassal);
      }
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }
}
