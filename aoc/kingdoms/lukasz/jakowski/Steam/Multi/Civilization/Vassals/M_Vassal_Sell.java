/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.CooldownManager;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleAI;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
/*     */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ public class M_Vassal_Sell {
/*     */   public static void requestPlayerOffer(VassalSaleOffer paramVassalSaleOffer) {
/*  17 */     M_Vassal_Sell_PlayerOffer.requestHost(paramVassalSaleOffer);
/*     */   }
/*     */   
/*     */   public static void requestCommand(int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat) {
/*     */     try {
/*  22 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(24 + paramArrayOfint.length * 4);
/*  23 */       byteBuffer.putInt(M_MessageType.VASSAL_SELL_REQUEST.ordinal());
/*  24 */       byteBuffer.putInt(paramInt1);
/*  25 */       byteBuffer.putInt(paramInt2);
/*  26 */       byteBuffer.putInt(paramArrayOfint.length);
/*  27 */       for (byte b = 0; b < paramArrayOfint.length; b++) {
/*  28 */         byteBuffer.putInt(paramArrayOfint[b]);
/*     */       }
/*  30 */       byteBuffer.putFloat(paramFloat);
/*  31 */       byteBuffer.flip();
/*  32 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  33 */     } catch (Exception exception) {
/*  34 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void requestCommand(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*  39 */     requestCommand(paramInt1, new int[] { paramInt2 }, paramInt3, paramFloat);
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  44 */       int i = paramByteBuffer.getInt();
/*  45 */       int j = paramByteBuffer.getInt();
/*  46 */       int k = paramByteBuffer.getInt();
/*  47 */       int[] arrayOfInt = new int[k];
/*  48 */       for (byte b = 0; b < k; b++) {
/*  49 */         arrayOfInt[b] = paramByteBuffer.getInt();
/*     */       }
/*  51 */       float f = paramByteBuffer.getFloat();
/*  52 */       applySell(i, arrayOfInt, j, f, false);
/*  53 */     } catch (Exception exception) {
/*  54 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat) {
/*     */     try {
/*  60 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(24 + paramArrayOfint.length * 4);
/*  61 */       byteBuffer.putInt(M_MessageType.VASSAL_SELL_COMMAND.ordinal());
/*  62 */       byteBuffer.putInt(paramInt1);
/*  63 */       byteBuffer.putInt(paramInt2);
/*  64 */       byteBuffer.putInt(paramArrayOfint.length);
/*  65 */       for (byte b = 0; b < paramArrayOfint.length; b++) {
/*  66 */         byteBuffer.putInt(paramArrayOfint[b]);
/*     */       }
/*  68 */       byteBuffer.putFloat(paramFloat);
/*  69 */       byteBuffer.flip();
/*  70 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*  71 */     } catch (Exception exception) {
/*  72 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*  77 */     serializeCommand(paramInt1, new int[] { paramInt2 }, paramInt3, paramFloat);
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  82 */       int i = paramByteBuffer.getInt();
/*  83 */       int j = paramByteBuffer.getInt();
/*  84 */       int k = paramByteBuffer.getInt();
/*  85 */       int[] arrayOfInt = new int[k];
/*  86 */       for (byte b = 0; b < k; b++) {
/*  87 */         arrayOfInt[b] = paramByteBuffer.getInt();
/*     */       }
/*  89 */       float f = paramByteBuffer.getFloat();
/*  90 */       VassalSaleService.executeSale(i, arrayOfInt, j, f);
/*  91 */     } catch (Exception exception) {
/*  92 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean applySell(int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat, boolean paramBoolean) {
/*     */     try {
/*  98 */       if (!paramBoolean) {
/*  99 */         if (SteamMultiManager.isHost()) {
/* 100 */           ArrayList<Integer> arrayList = new ArrayList();
/* 101 */           for (byte b = 0; b < paramArrayOfint.length; b++) {
/* 102 */             arrayList.add(Integer.valueOf(paramArrayOfint[b]));
/*     */           }
/* 104 */           VassalSaleOffer vassalSaleOffer = VassalSaleService.createOffer(paramInt1, paramInt2, arrayList, paramFloat);
/* 105 */           if (vassalSaleOffer == null) {
/* 106 */             return false;
/*     */           }
/* 108 */           if (M_Players.isPlayer(paramInt2)) {
/* 109 */             DiplomacyOfferManager.registerPendingOffer(vassalSaleOffer);
/* 110 */             VassalSaleService.sendOfferToPlayer(vassalSaleOffer);
/* 111 */             return true;
/*     */           } 
/* 113 */           if (!VassalSaleAI.shouldAccept(paramInt1, paramInt2, paramArrayOfint, paramFloat)) {
/* 114 */             for (byte b1 = 0; b1 < paramArrayOfint.length; b1++) {
/* 115 */               CooldownManager.startCooldown(paramInt1, paramInt2, paramArrayOfint[b1]);
/*     */             }
/* 117 */             return false;
/*     */           } 
/* 119 */           serializeCommand(paramInt1, paramArrayOfint, paramInt2, paramFloat);
/*     */         } else {
/* 121 */           requestCommand(paramInt1, paramArrayOfint, paramInt2, paramFloat);
/* 122 */           return true;
/*     */         } 
/*     */       }
/* 125 */       return VassalSaleService.executeSale(paramInt1, paramArrayOfint, paramInt2, paramFloat);
/* 126 */     } catch (Exception exception) {
/* 127 */       CFG.exceptionStack(exception);
/* 128 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean applySell(int paramInt1, int paramInt2, int paramInt3, float paramFloat, boolean paramBoolean) {
/* 133 */     return applySell(paramInt1, new int[] { paramInt2 }, paramInt3, paramFloat, paramBoolean);
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_Sell.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */