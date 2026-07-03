/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_SellVassal {
/*     */   public static void requestCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  13 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*  14 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_SELL_VASSAL_REQUEST.ordinal());
/*  15 */       byteBuffer.putInt(paramInt1);
/*  16 */       byteBuffer.putInt(paramInt2);
/*  17 */       byteBuffer.putInt(paramInt3);
/*  18 */       byteBuffer.flip();
/*  19 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  20 */     } catch (Exception exception) {
/*  21 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  27 */       int i = paramByteBuffer.getInt();
/*  28 */       int j = paramByteBuffer.getInt();
/*  29 */       int k = paramByteBuffer.getInt();
/*  30 */       applySellVassal(i, j, k, false);
/*  31 */     } catch (Exception exception) {
/*  32 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  38 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*  39 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_SELL_VASSAL_COMMAND.ordinal());
/*  40 */       byteBuffer.putInt(paramInt1);
/*  41 */       byteBuffer.putInt(paramInt2);
/*  42 */       byteBuffer.putInt(paramInt3);
/*  43 */       byteBuffer.flip();
/*  44 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*  45 */     } catch (Exception exception) {
/*  46 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  52 */       int i = paramByteBuffer.getInt();
/*  53 */       int j = paramByteBuffer.getInt();
/*  54 */       int k = paramByteBuffer.getInt();
/*  55 */       applySellVassalCommand(i, j, k);
/*  56 */     } catch (Exception exception) {
/*  57 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean applySellVassal(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/*     */     try {
/*  63 */       if (!canSellVassal(paramInt1, paramInt2, paramInt3)) {
/*  64 */         return false;
/*     */       }
/*  66 */       if (!paramBoolean) {
/*  67 */         if (SteamMultiManager.isHost()) {
/*  68 */           serializeCommand(paramInt1, paramInt2, paramInt3);
/*     */         } else {
/*  70 */           requestCommand(paramInt1, paramInt2, paramInt3);
/*  71 */           return true;
/*     */         } 
/*     */       }
/*  74 */       return applySellVassalCommand(paramInt1, paramInt2, paramInt3);
/*  75 */     } catch (Exception exception) {
/*  76 */       CFG.exceptionStack(exception);
/*  77 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean canSellVassal(int paramInt1, int paramInt2, int paramInt3) {
/*  82 */     if (paramInt1 <= 0 || paramInt2 <= 0 || paramInt3 <= 0) {
/*  83 */       return false;
/*     */     }
/*  85 */     if (paramInt1 == paramInt2 || paramInt1 == paramInt3 || paramInt2 == paramInt3) {
/*  86 */       return false;
/*     */     }
/*  88 */     if (Game.getCiv(paramInt3).getPuppetOfCivID() != paramInt1) {
/*  89 */       if (paramInt1 == Game.player.iCivID) {
/*  90 */         Game.menuManager.addToast_Error("Vasal degil", Images.vassal);
/*     */       }
/*  92 */       return false;
/*     */     } 
/*  94 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean applySellVassalCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  99 */       if (!canSellVassal(paramInt1, paramInt2, paramInt3)) {
/* 100 */         return false;
/*     */       }
/* 102 */       int i = (Game.getCiv(paramInt1)).diplomacy.getVassal_TributeLevel(paramInt3);
/* 103 */       int j = (Game.getCiv(paramInt1)).diplomacy.getVassal_ManpowerLevel(paramInt3);
/* 104 */       boolean bool = (Game.getCiv(paramInt1)).diplomacy.getVassal_CanDeclareWar(paramInt3);
/* 105 */       float f = (Game.getCiv(paramInt1)).diplomacy.getVassal_LibertyDesire(paramInt3);
/*     */       
/* 107 */       Game.getCiv(paramInt3).setPuppetOfCivID(paramInt2);
/* 108 */       (Game.getCiv(paramInt2)).diplomacy.setVassal_LoadData(paramInt3, i, j, bool, f);
/* 109 */       Game.getCiv(paramInt3).updateArmyImgID();
/* 110 */       Game.getCiv(paramInt1).updateVassalsColors();
/* 111 */       Game.getCiv(paramInt2).updateVassalsColors();
/* 112 */       if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID || paramInt3 == Game.player.iCivID) {
/* 113 */         Game.menuManager.addToastPositive("Vasal satildi: ", Game.getCiv(paramInt3).getCivName(), Images.vassal);
/*     */       }
/* 115 */       return true;
/* 116 */     } catch (Exception exception) {
/* 117 */       CFG.exceptionStack(exception);
/* 118 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_SellVassal.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */