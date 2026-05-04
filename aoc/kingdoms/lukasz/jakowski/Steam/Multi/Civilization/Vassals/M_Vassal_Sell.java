package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.puppet.sale.CooldownManager;
import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleAI;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public class M_Vassal_Sell {
  public static void requestPlayerOffer(VassalSaleOffer offer) {
    M_Vassal_Sell_PlayerOffer.requestHost(offer);
  }

  public static void requestCommand(int sellerCivID, int[] puppetCivIDs, int buyerCivID, float price) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(24 + puppetCivIDs.length * 4);
      buffer.putInt(M_MessageType.VASSAL_SELL_REQUEST.ordinal());
      buffer.putInt(sellerCivID);
      buffer.putInt(buyerCivID);
      buffer.putInt(puppetCivIDs.length);
      for (int i = 0; i < puppetCivIDs.length; i++) {
        buffer.putInt(puppetCivIDs[i]);
      }
      buffer.putFloat(price);
      buffer.flip();
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void requestCommand(int sellerCivID, int puppetCivID, int buyerCivID, float price) {
    requestCommand(sellerCivID, new int[] { puppetCivID }, buyerCivID, price);
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      int sellerCivID = buffer.getInt();
      int buyerCivID = buffer.getInt();
      int size = buffer.getInt();
      int[] puppetCivIDs = new int[size];
      for (int i = 0; i < size; i++) {
        puppetCivIDs[i] = buffer.getInt();
      }
      float price = buffer.getFloat();
      applySell(sellerCivID, puppetCivIDs, buyerCivID, price, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int sellerCivID, int[] puppetCivIDs, int buyerCivID, float price) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(24 + puppetCivIDs.length * 4);
      buffer.putInt(M_MessageType.VASSAL_SELL_COMMAND.ordinal());
      buffer.putInt(sellerCivID);
      buffer.putInt(buyerCivID);
      buffer.putInt(puppetCivIDs.length);
      for (int i = 0; i < puppetCivIDs.length; i++) {
        buffer.putInt(puppetCivIDs[i]);
      }
      buffer.putFloat(price);
      buffer.flip();
      SteamMultiManager.sendDataToPlayers_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void serializeCommand(int sellerCivID, int puppetCivID, int buyerCivID, float price) {
    serializeCommand(sellerCivID, new int[] { puppetCivID }, buyerCivID, price);
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      int sellerCivID = buffer.getInt();
      int buyerCivID = buffer.getInt();
      int size = buffer.getInt();
      int[] puppetCivIDs = new int[size];
      for (int i = 0; i < size; i++) {
        puppetCivIDs[i] = buffer.getInt();
      }
      float price = buffer.getFloat();
      VassalSaleService.executeSale(sellerCivID, puppetCivIDs, buyerCivID, price);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static boolean applySell(int sellerCivID, int[] puppetCivIDs, int buyerCivID, float price, boolean fromCommand) {
    try {
      if (!fromCommand) {
        if (SteamMultiManager.isHost()) {
          ArrayList<Integer> vassalList = new ArrayList<Integer>();
          for (int i = 0; i < puppetCivIDs.length; i++) {
            vassalList.add(Integer.valueOf(puppetCivIDs[i]));
          }
          VassalSaleOffer offer = VassalSaleService.createOffer(sellerCivID, buyerCivID, vassalList, price);
          if (offer == null) {
            return false;
          }
          if (M_Players.isPlayer(buyerCivID)) {
            DiplomacyOfferManager.registerPendingOffer(offer);
            VassalSaleService.sendOfferToPlayer(offer);
            return true;
          }
          if (!VassalSaleAI.shouldAccept(sellerCivID, buyerCivID, puppetCivIDs, price)) {
            for (int i = 0; i < puppetCivIDs.length; i++) {
              CooldownManager.startCooldown(sellerCivID, buyerCivID, puppetCivIDs[i]);
            }
            return false;
          }
          serializeCommand(sellerCivID, puppetCivIDs, buyerCivID, price);
        } else {
          requestCommand(sellerCivID, puppetCivIDs, buyerCivID, price);
          return true;
        }
      }
      return VassalSaleService.executeSale(sellerCivID, puppetCivIDs, buyerCivID, price);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  public static boolean applySell(int sellerCivID, int puppetCivID, int buyerCivID, float price, boolean fromCommand) {
    return applySell(sellerCivID, new int[] { puppetCivID }, buyerCivID, price, fromCommand);
  }
}
