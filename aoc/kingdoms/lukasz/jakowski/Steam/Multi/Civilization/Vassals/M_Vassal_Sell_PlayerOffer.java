package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageVassalSaleOffer;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_Vassal_Sell_PlayerOffer {
  public static void requestHost(VassalSaleOffer offer) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(256 + offer.vassalCivIDs.length * 4);
      writeOffer(buffer, offer, M_MessageType.VASSAL_SELL_PLAYER_OFFER);
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void sendToBuyer(VassalSaleOffer offer) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(256 + offer.vassalCivIDs.length * 4);
      writeOffer(buffer, offer, M_MessageType.VASSAL_SELL_PLAYER_OFFER);
      SteamMultiManager.sendDataToPlayers_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      VassalSaleOffer offer = readOffer(buffer);
      if (offer == null) {
        return;
      }
      DiplomacyOfferManager.registerPendingOffer(offer);
      if (SteamMultiManager.isHost()) {
        if (offer.buyerCivID == Game.player.iCivID) {
          Game.player.addMessage(new PMessageVassalSaleOffer(offer));
          Game.menuManager.addToastPositive("Vasal Satisi", Game.getCiv(offer.sellerCivID).getCivName() + " teklif gonderdi", Images.message);
        } else {
          sendToBuyer(offer);
        }
        return;
      }
      if (offer.buyerCivID == Game.player.iCivID) {
        Game.player.addMessage(new PMessageVassalSaleOffer(offer));
        Game.menuManager.addToastPositive("Vasal Satisi", Game.getCiv(offer.sellerCivID).getCivName() + " teklif gonderdi", Images.message);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void writeOffer(ByteBuffer buffer, VassalSaleOffer offer, M_MessageType messageType) {
    buffer.putInt(messageType.ordinal());
    M_Helper.writeStringToBuffer(buffer, offer.offerKey);
    buffer.putInt(offer.sellerCivID);
    buffer.putInt(offer.buyerCivID);
    buffer.putInt(offer.vassalCivIDs.length);
    for (int i = 0; i < offer.vassalCivIDs.length; i++) {
      buffer.putInt(offer.vassalCivIDs[i]);
    }
    buffer.putFloat(offer.askedPrice);
    buffer.putFloat(offer.suggestedPrice);
    buffer.putFloat(offer.vassalValue);
    buffer.putFloat(offer.economyValue);
    buffer.putFloat(offer.populationValue);
    buffer.putFloat(offer.resourceValue);
    buffer.putFloat(offer.strategicValue);
    buffer.putFloat(offer.acceptanceScore);
    buffer.putInt(offer.acceptancePercent);
    buffer.putInt(offer.createdTurnID);
    buffer.flip();
  }

  private static VassalSaleOffer readOffer(ByteBuffer buffer) {
    String offerKey = M_Helper.readStringFromBuffer(buffer);
    int sellerCivID = buffer.getInt();
    int buyerCivID = buffer.getInt();
    int size = buffer.getInt();
    int[] vassalCivIDs = new int[size];
    for (int i = 0; i < size; i++) {
      vassalCivIDs[i] = buffer.getInt();
    }
    return new VassalSaleOffer(
        offerKey,
        sellerCivID,
        buyerCivID,
        vassalCivIDs,
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getFloat(),
        buffer.getInt(),
        buffer.getInt());
  }
}
