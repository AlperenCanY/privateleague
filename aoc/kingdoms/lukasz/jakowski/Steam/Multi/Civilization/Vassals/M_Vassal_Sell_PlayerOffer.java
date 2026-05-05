/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageVassalSaleOffer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_Vassal_Sell_PlayerOffer {
/*     */   public static void requestHost(VassalSaleOffer paramVassalSaleOffer) {
/*     */     try {
/*  17 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(256 + paramVassalSaleOffer.vassalCivIDs.length * 4);
/*  18 */       writeOffer(byteBuffer, paramVassalSaleOffer, M_MessageType.VASSAL_SELL_PLAYER_OFFER);
/*  19 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  20 */     } catch (Exception exception) {
/*  21 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendToBuyer(VassalSaleOffer paramVassalSaleOffer) {
/*     */     try {
/*  27 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(256 + paramVassalSaleOffer.vassalCivIDs.length * 4);
/*  28 */       writeOffer(byteBuffer, paramVassalSaleOffer, M_MessageType.VASSAL_SELL_PLAYER_OFFER);
/*  29 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*  30 */     } catch (Exception exception) {
/*  31 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  37 */       VassalSaleOffer vassalSaleOffer = readOffer(paramByteBuffer);
/*  38 */       if (vassalSaleOffer == null) {
/*     */         return;
/*     */       }
/*  41 */       DiplomacyOfferManager.registerPendingOffer(vassalSaleOffer);
/*  42 */       if (SteamMultiManager.isHost()) {
/*  43 */         if (vassalSaleOffer.buyerCivID == Game.player.iCivID) {
/*  44 */           Game.player.addMessage((PMessage)new PMessageVassalSaleOffer(vassalSaleOffer));
/*  45 */           Game.menuManager.addToastPositive("Vasal Satisi", Game.getCiv(vassalSaleOffer.sellerCivID).getCivName() + " teklif gonderdi", Images.message);
/*     */         } else {
/*  47 */           sendToBuyer(vassalSaleOffer);
/*     */         } 
/*     */         return;
/*     */       } 
/*  51 */       if (vassalSaleOffer.buyerCivID == Game.player.iCivID) {
/*  52 */         Game.player.addMessage((PMessage)new PMessageVassalSaleOffer(vassalSaleOffer));
/*  53 */         Game.menuManager.addToastPositive("Vasal Satisi", Game.getCiv(vassalSaleOffer.sellerCivID).getCivName() + " teklif gonderdi", Images.message);
/*     */       } 
/*  55 */     } catch (Exception exception) {
/*  56 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void writeOffer(ByteBuffer paramByteBuffer, VassalSaleOffer paramVassalSaleOffer, M_MessageType paramM_MessageType) {
/*  61 */     paramByteBuffer.putInt(paramM_MessageType.ordinal());
/*  62 */     M_Helper.writeStringToBuffer(paramByteBuffer, paramVassalSaleOffer.offerKey);
/*  63 */     paramByteBuffer.putInt(paramVassalSaleOffer.sellerCivID);
/*  64 */     paramByteBuffer.putInt(paramVassalSaleOffer.buyerCivID);
/*  65 */     paramByteBuffer.putInt(paramVassalSaleOffer.vassalCivIDs.length);
/*  66 */     for (byte b = 0; b < paramVassalSaleOffer.vassalCivIDs.length; b++) {
/*  67 */       paramByteBuffer.putInt(paramVassalSaleOffer.vassalCivIDs[b]);
/*     */     }
/*  69 */     paramByteBuffer.putFloat(paramVassalSaleOffer.askedPrice);
/*  70 */     paramByteBuffer.putFloat(paramVassalSaleOffer.suggestedPrice);
/*  71 */     paramByteBuffer.putFloat(paramVassalSaleOffer.vassalValue);
/*  72 */     paramByteBuffer.putFloat(paramVassalSaleOffer.economyValue);
/*  73 */     paramByteBuffer.putFloat(paramVassalSaleOffer.populationValue);
/*  74 */     paramByteBuffer.putFloat(paramVassalSaleOffer.resourceValue);
/*  75 */     paramByteBuffer.putFloat(paramVassalSaleOffer.strategicValue);
/*  76 */     paramByteBuffer.putFloat(paramVassalSaleOffer.acceptanceScore);
/*  77 */     paramByteBuffer.putInt(paramVassalSaleOffer.acceptancePercent);
/*  78 */     paramByteBuffer.putInt(paramVassalSaleOffer.createdTurnID);
/*  79 */     paramByteBuffer.flip();
/*     */   }
/*     */   
/*     */   private static VassalSaleOffer readOffer(ByteBuffer paramByteBuffer) {
/*  83 */     String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*  84 */     int i = paramByteBuffer.getInt();
/*  85 */     int j = paramByteBuffer.getInt();
/*  86 */     int k = paramByteBuffer.getInt();
/*  87 */     int[] arrayOfInt = new int[k];
/*  88 */     for (byte b = 0; b < k; b++) {
/*  89 */       arrayOfInt[b] = paramByteBuffer.getInt();
/*     */     }
/*  91 */     return new VassalSaleOffer(str, i, j, arrayOfInt, paramByteBuffer
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  96 */         .getFloat(), paramByteBuffer
/*  97 */         .getFloat(), paramByteBuffer
/*  98 */         .getFloat(), paramByteBuffer
/*  99 */         .getFloat(), paramByteBuffer
/* 100 */         .getFloat(), paramByteBuffer
/* 101 */         .getFloat(), paramByteBuffer
/* 102 */         .getFloat(), paramByteBuffer
/* 103 */         .getFloat(), paramByteBuffer
/* 104 */         .getInt(), paramByteBuffer
/* 105 */         .getInt());
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_Sell_PlayerOffer.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */