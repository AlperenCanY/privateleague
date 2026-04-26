/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_SellProvince {
/*     */   public static void requestCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  14 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*  15 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_SELL_PROVINCE_REQUEST.ordinal());
/*  16 */       byteBuffer.putInt(paramInt1);
/*  17 */       byteBuffer.putInt(paramInt2);
/*  18 */       byteBuffer.putInt(paramInt3);
/*  19 */       byteBuffer.flip();
/*  20 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  21 */     } catch (Exception exception) {
/*  22 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  28 */       int i = paramByteBuffer.getInt();
/*  29 */       int j = paramByteBuffer.getInt();
/*  30 */       int k = paramByteBuffer.getInt();
/*  31 */       applySellProvince(i, j, k, false);
/*  32 */     } catch (Exception exception) {
/*  33 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*     */     try {
/*  39 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(20);
/*  40 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_SELL_PROVINCE_COMMAND.ordinal());
/*  41 */       byteBuffer.putInt(paramInt1);
/*  42 */       byteBuffer.putInt(paramInt2);
/*  43 */       byteBuffer.putInt(paramInt3);
/*  44 */       byteBuffer.putFloat(paramFloat);
/*  45 */       byteBuffer.flip();
/*  46 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*  47 */     } catch (Exception exception) {
/*  48 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  54 */       int i = paramByteBuffer.getInt();
/*  55 */       int j = paramByteBuffer.getInt();
/*  56 */       int k = paramByteBuffer.getInt();
/*  57 */       float f = paramByteBuffer.getFloat();
/*  58 */       applySellProvinceCommand(i, j, k, f);
/*  59 */     } catch (Exception exception) {
/*  60 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean applySellProvince(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/*     */     try {
/*  66 */       if (paramInt1 <= 0 || paramInt2 <= 0 || paramInt1 == paramInt2 || paramInt3 < 0) {
/*  67 */         return false;
/*     */       }
/*  69 */       if (!paramBoolean) {
/*  70 */         if (Game.getProvince(paramInt3).getCivID() != paramInt1) {
/*  71 */           return false;
/*     */         }
/*  73 */         if (paramInt3 == Game.getCiv(paramInt1).getCapitalProvinceID()) {
/*  74 */           if (paramInt1 == Game.player.iCivID) {
/*  75 */             Game.menuManager.addToast_Error(Game.lang.get("CapitalCity"), Images.capital);
/*     */           }
/*  77 */           return false;
/*     */         } 
/*  79 */         float f = getSellProvinceGold(paramInt3);
/*  80 */         if ((Game.getCiv(paramInt2)).fGold < f) {
/*  81 */           if (paramInt1 == Game.player.iCivID) {
/*  82 */             Game.menuManager.addToast_Error(Game.lang.get("InsufficientGold") + ": " + CFG.getPrecision2(f, 100), Images.gold);
/*     */           }
/*  84 */           return false;
/*     */         } 
/*  86 */         if (SteamMultiManager.isHost()) {
/*  87 */           serializeCommand(paramInt1, paramInt2, paramInt3, f);
/*     */         } else {
/*  89 */           requestCommand(paramInt1, paramInt2, paramInt3);
/*  90 */           return true;
/*     */         } 
/*  92 */         return applySellProvinceCommand(paramInt1, paramInt2, paramInt3, f);
/*     */       } 
/*  94 */       return applySellProvinceCommand(paramInt1, paramInt2, paramInt3, getSellProvinceGold(paramInt3));
/*  95 */     } catch (Exception exception) {
/*  96 */       CFG.exceptionStack(exception);
/*  97 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static float getSellProvinceGold(int paramInt) {
/* 102 */     return (Game.getProvince(paramInt)).fProvinceValue * GameValues.diplomacy.SELL_PROVINCE_GOLD_PER_PROVINCE_VALUE;
/*     */   }
/*     */   
/*     */   private static boolean applySellProvinceCommand(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*     */     try {
/* 107 */       if (paramInt1 <= 0 || paramInt2 <= 0 || paramInt1 == paramInt2 || paramInt3 < 0) {
/* 108 */         return false;
/*     */       }
/* 110 */       if (Game.getProvince(paramInt3).getCivID() == paramInt2) {
/* 111 */         return true;
/*     */       }
/* 113 */       boolean bool = (Game.getCiv(paramInt2).getNumOfProvinces() == 0) ? true : false;
/* 114 */       (Game.getCiv(paramInt2)).fGold -= paramFloat;
/* 115 */       Game.getProvince(paramInt3).setCivID(paramInt2);
/*     */       try {
/* 117 */         if (bool || Game.getCiv(paramInt2).getCapitalProvinceID() == paramInt3 || Game.getCiv(paramInt2).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(paramInt2).getCapitalProvinceID()).getCivID() != paramInt2) {
/* 118 */           Game.getCiv(paramInt2).moveCapital_ToLargestProvince();
/*     */         }
/* 120 */       } catch (Exception exception) {}
/*     */       
/* 122 */       (Game.getCiv(paramInt1)).fGold += paramFloat;
/* 123 */       if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 124 */         Game.player.fog.updateFogOfWar(paramInt3);
/*     */       }
/* 126 */       return true;
/* 127 */     } catch (Exception exception) {
/* 128 */       CFG.exceptionStack(exception);
/* 129 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_SellProvince.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */