/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Canals;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.canals.CanalDecision;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanal;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalDecisionService;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_StrategicCanal {
/*     */   public static final int OP_EXECUTE_DECISION = 0;
/*     */   public static final int OP_ADJUST_FEE = 1;
/*     */   public static final int OP_SET_BLOCKED_COUNTRY = 2;
/*     */   public static final int OP_CLEAR_BLOCKED_COUNTRIES = 3;
/*     */   public static final int OP_BLOCK_ENEMY_COUNTRIES = 4;
/*     */   
/*     */   public static boolean executeDecision(int paramInt, String paramString, CanalDecision paramCanalDecision) {
/*  23 */     return applyOperation(paramInt, paramString, 0, 0.0F, -1, false, paramCanalDecision, false);
/*     */   }
/*     */   
/*     */   public static boolean adjustTransitFee(int paramInt, String paramString, float paramFloat) {
/*  27 */     return applyOperation(paramInt, paramString, 1, paramFloat, -1, false, null, false);
/*     */   }
/*     */   
/*     */   public static boolean setBlockedCountry(int paramInt1, String paramString, int paramInt2, boolean paramBoolean) {
/*  31 */     return applyOperation(paramInt1, paramString, 2, 0.0F, paramInt2, paramBoolean, null, false);
/*     */   }
/*     */   
/*     */   public static boolean clearBlockedCountries(int paramInt, String paramString) {
/*  35 */     return applyOperation(paramInt, paramString, 3, 0.0F, -1, false, null, false);
/*     */   }
/*     */   
/*     */   public static boolean blockEnemyCountries(int paramInt, String paramString) {
/*  39 */     return applyOperation(paramInt, paramString, 4, 0.0F, -1, false, null, false);
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  44 */       PacketData packetData = readPacket(paramByteBuffer);
/*  45 */       applyOperation(packetData.actorCountryId, packetData.canalId, packetData.operation, packetData.delta, packetData.targetCountryId, packetData.blocked, packetData.decision, false);
/*  46 */     } catch (Exception exception) {
/*  47 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  53 */       PacketData packetData = readPacket(paramByteBuffer);
/*  54 */       applyOperation(packetData.actorCountryId, packetData.canalId, packetData.operation, packetData.delta, packetData.targetCountryId, packetData.blocked, packetData.decision, true);
/*  55 */     } catch (Exception exception) {
/*  56 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean applyOperation(int paramInt1, String paramString, int paramInt2, float paramFloat, int paramInt3, boolean paramBoolean1, CanalDecision paramCanalDecision, boolean paramBoolean2) {
/*     */     try {
/*  62 */       StrategicCanalManager.ensureLoaded();
/*  63 */       StrategicCanal strategicCanal = StrategicCanalManager.getCanal(paramString);
/*  64 */       if (strategicCanal == null) {
/*  65 */         return false;
/*     */       }
/*  67 */       if (!paramBoolean2 && isMultiplayerActive()) {
/*  68 */         if (SteamMultiManager.isHost()) {
/*  69 */           boolean bool1 = applyLocal(paramInt1, strategicCanal, paramInt2, paramFloat, paramInt3, paramBoolean1, paramCanalDecision);
/*  70 */           if (bool1) {
/*  71 */             serializeCommand(paramInt1, paramString, paramInt2, paramFloat, paramInt3, paramBoolean1, paramCanalDecision);
/*     */           }
/*  73 */           return bool1;
/*     */         } 
/*  75 */         sendRequest(paramInt1, paramString, paramInt2, paramFloat, paramInt3, paramBoolean1, paramCanalDecision);
/*  76 */         return true;
/*     */       } 
/*  78 */       boolean bool = applyLocal(paramInt1, strategicCanal, paramInt2, paramFloat, paramInt3, paramBoolean1, paramCanalDecision);
/*  79 */       if (bool) {
/*  80 */         StrategicCanalPopup.refreshCurrent();
/*     */       }
/*  82 */       return bool;
/*  83 */     } catch (Exception exception) {
/*  84 */       CFG.exceptionStack(exception);
/*  85 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean applyLocal(int paramInt1, StrategicCanal paramStrategicCanal, int paramInt2, float paramFloat, int paramInt3, boolean paramBoolean, CanalDecision paramCanalDecision) {
/*  90 */     switch (paramInt2) {
/*     */       case 0:
/*  92 */         return StrategicCanalDecisionService.executeDecision(paramInt1, paramStrategicCanal, paramCanalDecision);
/*     */       case 1:
/*  94 */         return StrategicCanalDecisionService.adjustTransitFee(paramInt1, paramStrategicCanal, paramFloat);
/*     */       case 2:
/*  96 */         return StrategicCanalDecisionService.setCountryBlocked(paramInt1, paramStrategicCanal, paramInt3, paramBoolean);
/*     */       case 3:
/*  98 */         return StrategicCanalDecisionService.clearBlockedCountries(paramInt1, paramStrategicCanal);
/*     */       case 4:
/* 100 */         return StrategicCanalDecisionService.blockEnemyCountries(paramInt1, paramStrategicCanal);
/*     */     } 
/* 102 */     return false;
/*     */   }
/*     */   
/*     */   private static void sendRequest(int paramInt1, String paramString, int paramInt2, float paramFloat, int paramInt3, boolean paramBoolean, CanalDecision paramCanalDecision) {
/*     */     try {
/* 107 */       ByteBuffer byteBuffer = buildBuffer(M_MessageType.STRATEGIC_CANAL_REQUEST, paramInt1, paramString, paramInt2, paramFloat, paramInt3, paramBoolean, paramCanalDecision);
/* 108 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 109 */     } catch (Exception exception) {
/* 110 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void serializeCommand(int paramInt1, String paramString, int paramInt2, float paramFloat, int paramInt3, boolean paramBoolean, CanalDecision paramCanalDecision) {
/*     */     try {
/* 116 */       ByteBuffer byteBuffer = buildBuffer(M_MessageType.STRATEGIC_CANAL_COMMAND, paramInt1, paramString, paramInt2, paramFloat, paramInt3, paramBoolean, paramCanalDecision);
/* 117 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 118 */     } catch (Exception exception) {
/* 119 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static ByteBuffer buildBuffer(M_MessageType paramM_MessageType, int paramInt1, String paramString, int paramInt2, float paramFloat, int paramInt3, boolean paramBoolean, CanalDecision paramCanalDecision) {
/* 124 */     int i = M_Helper.calculateStringSize(paramString);
/* 125 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(32 + i);
/* 126 */     byteBuffer.putInt(paramM_MessageType.ordinal());
/* 127 */     byteBuffer.putInt(paramInt1);
/* 128 */     M_Helper.writeStringToBuffer(byteBuffer, paramString);
/* 129 */     byteBuffer.putInt(paramInt2);
/* 130 */     byteBuffer.putFloat(paramFloat);
/* 131 */     byteBuffer.putInt(paramInt3);
/* 132 */     M_Helper.putBoolean(byteBuffer, paramBoolean);
/* 133 */     byteBuffer.putInt((paramCanalDecision == null) ? -1 : paramCanalDecision.ordinal());
/* 134 */     byteBuffer.flip();
/* 135 */     return byteBuffer;
/*     */   }
/*     */   
/*     */   private static PacketData readPacket(ByteBuffer paramByteBuffer) {
/* 139 */     PacketData packetData = new PacketData();
/* 140 */     packetData.actorCountryId = paramByteBuffer.getInt();
/* 141 */     packetData.canalId = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 142 */     packetData.operation = paramByteBuffer.getInt();
/* 143 */     packetData.delta = paramByteBuffer.getFloat();
/* 144 */     packetData.targetCountryId = paramByteBuffer.getInt();
/* 145 */     packetData.blocked = M_Helper.readBoolean(paramByteBuffer);
/* 146 */     int i = paramByteBuffer.getInt();
/* 147 */     packetData.decision = (i >= 0 && i < (CanalDecision.values()).length) ? CanalDecision.values()[i] : null;
/* 148 */     return packetData;
/*     */   }
/*     */   
/*     */   private static boolean isMultiplayerActive() {
/* 152 */     return (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null && Game.player.iCivID > 0);
/*     */   }
/*     */   
/*     */   private static class PacketData {
/*     */     int actorCountryId;
/*     */     String canalId;
/*     */     int operation;
/*     */     float delta;
/*     */     int targetCountryId;
/*     */     boolean blocked;
/*     */     CanalDecision decision;
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Canals\M_StrategicCanal.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */