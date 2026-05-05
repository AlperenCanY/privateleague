package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_Vassal_Sell_PlayerResponse {
  public static void requestResponse(String offerKey, boolean accepted) {
    try {
      ByteBuffer buffer = ByteBuffer.allocateDirect(128);
      writeResponse(buffer, offerKey, accepted);
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      String offerKey = M_Helper.readStringFromBuffer(buffer);
      boolean accepted = (buffer.get() == 1);
      if (SteamMultiManager.isHost()) {
        boolean resolved = VassalSaleService.resolvePendingOfferHost(offerKey, accepted);
        if (resolved) {
          ByteBuffer syncBuffer = ByteBuffer.allocateDirect(128);
          writeResponse(syncBuffer, offerKey, accepted);
          SteamMultiManager.sendDataToPlayers_Command(syncBuffer);
        }
        return;
      }
      VassalSaleOffer offer = DiplomacyOfferManager.removePendingOffer(offerKey);
      if (offer != null && offer.sellerCivID == Game.player.iCivID) {
        if (accepted) {
          Game.menuManager.addToastPositive("Vasal Satisi", VassalSaleService.getOfferVassalSummary(offer.vassalCivIDs) + " satildi", Images.gold);
        } else {
          Game.menuManager.addToast_Error("Vasal satis teklifi reddedildi.");
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static void writeResponse(ByteBuffer buffer, String offerKey, boolean accepted) {
    buffer.putInt(M_MessageType.VASSAL_SELL_PLAYER_RESPONSE.ordinal());
    M_Helper.writeStringToBuffer(buffer, offerKey);
    buffer.put((byte)(accepted ? 1 : 0));
    buffer.flip();
  }
}
