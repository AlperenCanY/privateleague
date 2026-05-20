/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_AnnexVassal {
/*     */   public static void requestCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  13 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*  14 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_ANNEX_VASSAL_REQUEST.ordinal());
/*  15 */       byteBuffer.putInt(paramInt1);
/*  16 */       byteBuffer.putInt(paramInt2);
/*  17 */       byteBuffer.flip();
/*  18 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  19 */     } catch (Exception exception) {
/*  20 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  26 */       int i = paramByteBuffer.getInt();
/*     */       if (i == M_LiberateVassal.OP_CODE) {
/*     */         M_LiberateVassal.readRequestHostTail(paramByteBuffer);
/*     */         return;
/*     */       }
/*     */       if (i == M_ReleaseVassal.OP_CODE) {
/*     */         M_ReleaseVassal.readRequestHostTail(paramByteBuffer);
/*     */         return;
/*     */       }
/*  27 */       int j = paramByteBuffer.getInt();
/*  28 */       applyAnnexVassal(i, j, false);
/*  29 */     } catch (Exception exception) {
/*  30 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  36 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*  37 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_ANNEX_VASSAL_COMMAND.ordinal());
/*  38 */       byteBuffer.putInt(paramInt1);
/*  39 */       byteBuffer.putInt(paramInt2);
/*  40 */       byteBuffer.flip();
/*  41 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*  42 */     } catch (Exception exception) {
/*  43 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  49 */       int i = paramByteBuffer.getInt();
/*     */       if (i == M_LiberateVassal.OP_CODE) {
/*     */         M_LiberateVassal.readCommandTail(paramByteBuffer);
/*     */         return;
/*     */       }
/*     */       if (i == M_ReleaseVassal.OP_CODE) {
/*     */         M_ReleaseVassal.readCommandTail(paramByteBuffer);
/*     */         return;
/*     */       }
/*  50 */       int j = paramByteBuffer.getInt();
/*  51 */       applyAnnexVassalCommand(i, j);
/*  52 */     } catch (Exception exception) {
/*  53 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean applyAnnexVassal(int paramInt1, int paramInt2, boolean paramBoolean) {
/*     */     try {
/*  59 */       if (!canAnnexVassal(paramInt1, paramInt2)) {
/*  60 */         return false;
/*     */       }
/*  62 */       if (!paramBoolean) {
/*  63 */         if (SteamMultiManager.isHost()) {
/*  64 */           serializeCommand(paramInt1, paramInt2);
/*     */         } else {
/*  66 */           requestCommand(paramInt1, paramInt2);
/*  67 */           return true;
/*     */         } 
/*     */       }
/*  70 */       return applyAnnexVassalCommand(paramInt1, paramInt2);
/*  71 */     } catch (Exception exception) {
/*  72 */       CFG.exceptionStack(exception);
/*  73 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean canAnnexVassal(int paramInt1, int paramInt2) {
/*  78 */     if (paramInt1 <= 0 || paramInt2 <= 0 || paramInt1 == paramInt2) {
/*  79 */       return false;
/*     */     }
/*  81 */     if (Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt1) {
/*  82 */       if (paramInt1 == Game.player.iCivID) {
/*  83 */         Game.menuManager.addToast_Error("Vasal degil", Images.vassal);
/*     */       }
/*  85 */       return false;
/*     */     } 
/*  87 */     return (Game.getCiv(paramInt2).getNumOfProvinces() > 0);
/*     */   }
/*     */   
/*     */   private static boolean applyAnnexVassalCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  92 */       if (!canAnnexVassal(paramInt1, paramInt2)) {
/*  93 */         return false;
/*     */       }
/*  95 */       while (Game.getCiv(paramInt2).getNumOfProvinces() > 0) {
/*  96 */         int i = Game.getCiv(paramInt2).getProvinceID(Game.getCiv(paramInt2).getNumOfProvinces() - 1);
/*  97 */         Game.getProvince(i).setCivID(paramInt1);
/*  98 */         Game.updateProvinceBorder(i);
/*  99 */         if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 100 */           Game.player.fog.updateFogOfWar(i);
/*     */         }
/*     */       } 
/* 103 */       Game.getCiv(paramInt2).setPuppetOfCivID(paramInt2);
/* 104 */       Game.getCiv(paramInt1).moveCapital_ToLargestProvince();
/* 105 */       Game.getCiv(paramInt1).updateArmyImgID();
/* 106 */       Game.getCiv(paramInt2).updateArmyImgID();
/* 107 */       Game.getCiv(paramInt1).updateVassalsColors();
/* 108 */       if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 109 */         Game.menuManager.addToastPositive("Annex Vasal: ", Game.getCiv(paramInt2).getCivName(), Images.vassal);
/*     */       }
/* 111 */       return true;
/* 112 */     } catch (Exception exception) {
/* 113 */       CFG.exceptionStack(exception);
/* 114 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_AnnexVassal.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */
