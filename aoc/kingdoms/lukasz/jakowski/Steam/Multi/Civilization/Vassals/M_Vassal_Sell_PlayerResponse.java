/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_Vassal_Sell_PlayerResponse {
/*    */   public static void requestResponse(String paramString, boolean paramBoolean) {
/*    */     try {
/* 17 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(128);
/* 18 */       writeResponse(byteBuffer, paramString, paramBoolean);
/* 19 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 20 */     } catch (Exception exception) {
/* 21 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 27 */       String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 28 */       boolean bool = (paramByteBuffer.get() == 1) ? true : false;
/* 29 */       if (SteamMultiManager.isHost()) {
/* 30 */         boolean bool1 = VassalSaleService.resolvePendingOfferHost(str, bool);
/* 31 */         if (bool1) {
/* 32 */           ByteBuffer byteBuffer = ByteBuffer.allocateDirect(128);
/* 33 */           writeResponse(byteBuffer, str, bool);
/* 34 */           SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*    */         } 
/*    */         return;
/*    */       } 
/* 38 */       VassalSaleOffer vassalSaleOffer = DiplomacyOfferManager.removePendingOffer(str);
/* 39 */       if (vassalSaleOffer != null && vassalSaleOffer.sellerCivID == Game.player.iCivID) {
/* 40 */         if (bool) {
/* 41 */           Game.menuManager.addToastPositive("Vasal Satisi", VassalSaleService.getOfferVassalSummary(vassalSaleOffer.vassalCivIDs) + " satildi", Images.gold);
/*    */         } else {
/* 43 */           Game.menuManager.addToast_Error("Vasal satis teklifi reddedildi.");
/*    */         } 
/*    */       }
/* 46 */     } catch (Exception exception) {
/* 47 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void writeResponse(ByteBuffer paramByteBuffer, String paramString, boolean paramBoolean) {
/* 52 */     paramByteBuffer.putInt(M_MessageType.VASSAL_SELL_PLAYER_RESPONSE.ordinal());
/* 53 */     M_Helper.writeStringToBuffer(paramByteBuffer, paramString);
/* 54 */     paramByteBuffer.put((byte)(paramBoolean ? 1 : 0));
/* 55 */     paramByteBuffer.flip();
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_Sell_PlayerResponse.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */