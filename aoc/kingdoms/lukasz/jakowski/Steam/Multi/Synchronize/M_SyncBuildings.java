/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.BonusesManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructionBuilding;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_SyncBuildings {
/*     */   private static final int PHASE_CLEAR = 0;
/*     */   private static final int PHASE_BUILT = 1;
/*     */   private static final int PHASE_CONSTRUCTION = 2;
/*     */   private static final int PHASE_FINISH = 3;
/*     */   
/*     */   public static void serializeData() {
/*     */     try {
/*  24 */       rebuildBuildingsData();
/*  25 */       sendPhase(0);
/*  26 */       serializeBuiltBuildings();
/*  27 */       serializeBuildingsConstruction();
/*  28 */       sendPhase(3);
/*  29 */     } catch (Exception exception) {
/*  30 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendPhase(int paramInt) {
/*  35 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*  36 */     byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/*  37 */     byteBuffer.putInt(paramInt);
/*  38 */     byteBuffer.flip();
/*  39 */     SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */   }
/*     */   
/*     */   private static void serializeBuiltBuildings() {
/*     */     try {
/*  44 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*  45 */       byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/*  46 */       byteBuffer.putInt(1);
/*     */       
/*  48 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  49 */         Province province = Game.getProvince(b);
/*  50 */         for (byte b1 = 0; b1 < province.iBuildingsSize; b1++) {
/*  51 */           ProvinceConstructedBuilding provinceConstructedBuilding = province.getBuildings(b1);
/*  52 */           if (isValidBuilding(b, provinceConstructedBuilding.getBuilding(), provinceConstructedBuilding.getBuildingID())) {
/*     */ 
/*     */             
/*  55 */             if (byteBuffer.remaining() < 12) {
/*  56 */               flushAndRestart(byteBuffer, 1);
/*     */             }
/*  58 */             byteBuffer.putInt(b);
/*  59 */             byteBuffer.putInt(provinceConstructedBuilding.getBuilding());
/*  60 */             byteBuffer.putInt(provinceConstructedBuilding.getBuildingID());
/*     */           } 
/*     */         } 
/*     */       } 
/*  64 */       if (byteBuffer.position() > 8) {
/*  65 */         byteBuffer.flip();
/*  66 */         SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */       } 
/*  68 */     } catch (Exception exception) {
/*  69 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void serializeBuildingsConstruction() {
/*     */     try {
/*  75 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*  76 */       byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/*  77 */       byteBuffer.putInt(2);
/*     */       
/*  79 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  80 */         Province province = Game.getProvince(b);
/*  81 */         for (byte b1 = 0; b1 < province.iBuildingsConstructionSize; b1++) {
/*  82 */           ProvinceConstructionBuilding provinceConstructionBuilding = province.getBuildingsConstruction(b1);
/*  83 */           if (isValidBuilding(b, provinceConstructionBuilding.getBuilding(), provinceConstructionBuilding.getBuildingID())) {
/*     */ 
/*     */             
/*  86 */             if (byteBuffer.remaining() < 20) {
/*  87 */               flushAndRestart(byteBuffer, 2);
/*     */             }
/*  89 */             byteBuffer.putInt(b);
/*  90 */             byteBuffer.putInt(provinceConstructionBuilding.getBuilding());
/*  91 */             byteBuffer.putInt(provinceConstructionBuilding.getBuildingID());
/*  92 */             byteBuffer.putInt(Math.max(1, provinceConstructionBuilding.getConstructionTime()));
/*  93 */             byteBuffer.putInt(Math.max(1, Math.min(provinceConstructionBuilding.getConstructionTimeLeft(), Math.max(1, provinceConstructionBuilding.getConstructionTime()))));
/*     */           } 
/*     */         } 
/*     */       } 
/*  97 */       if (byteBuffer.position() > 8) {
/*  98 */         byteBuffer.flip();
/*  99 */         SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */       } 
/* 101 */     } catch (Exception exception) {
/* 102 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void flushAndRestart(ByteBuffer paramByteBuffer, int paramInt) {
/* 107 */     paramByteBuffer.flip();
/* 108 */     SteamMultiManager.sendDataToPlayers_Large(paramByteBuffer);
/* 109 */     paramByteBuffer.clear();
/* 110 */     paramByteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/* 111 */     paramByteBuffer.putInt(paramInt);
/*     */   }
/*     */   
/*     */   public static void readData(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 116 */       if (paramByteBuffer.remaining() < 4) {
/*     */         return;
/*     */       }
/* 119 */       int i = paramByteBuffer.getInt();
/* 120 */       if (i == 0) {
/* 121 */         clearBuildings();
/* 122 */       } else if (i == 1) {
/* 123 */         readBuiltBuildings(paramByteBuffer);
/* 124 */       } else if (i == 2) {
/* 125 */         readBuildingsConstruction(paramByteBuffer);
/* 126 */       } else if (i == 3) {
/* 127 */         rebuildBuildingsData();
/*     */       } 
/* 129 */     } catch (Exception exception) {
/* 130 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void clearBuildings() {
/*     */     try {
/* 136 */       if (Game.gameThreadTurns != null) {
/* 137 */         Game.gameThreadTurns.provincesBuildingsUnderConstruction.clear();
/*     */       }
/* 139 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 140 */         Province province = Game.getProvince(b);
/* 141 */         province.buildings.clear();
/* 142 */         province.iBuildingsSize = 0;
/* 143 */         province.buildingsConstruction.clear();
/* 144 */         province.iBuildingsConstructionSize = 0;
/*     */       } 
/* 146 */     } catch (Exception exception) {
/* 147 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void readBuiltBuildings(ByteBuffer paramByteBuffer) {
/* 152 */     while (paramByteBuffer.remaining() >= 12) {
/* 153 */       int i = paramByteBuffer.getInt();
/* 154 */       int j = paramByteBuffer.getInt();
/* 155 */       int k = paramByteBuffer.getInt();
/* 156 */       if (isValidBuilding(i, j, k)) {
/* 157 */         Game.getProvince(i).addNewBuilding(new ProvinceConstructedBuilding(j, k));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void readBuildingsConstruction(ByteBuffer paramByteBuffer) {
/* 163 */     while (paramByteBuffer.remaining() >= 20) {
/* 164 */       int i = paramByteBuffer.getInt();
/* 165 */       int j = paramByteBuffer.getInt();
/* 166 */       int k = paramByteBuffer.getInt();
/* 167 */       int m = Math.max(1, paramByteBuffer.getInt());
/* 168 */       int n = Math.max(1, Math.min(paramByteBuffer.getInt(), m));
/* 169 */       if (isValidBuilding(i, j, k)) {
/* 170 */         Game.getProvince(i).addBuildingConstruction_Load(new ProvinceConstructionBuilding(j, k, m, n));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isValidBuilding(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/* 177 */       if (paramInt1 < 0 || paramInt1 >= Game.getProvincesSize()) {
/* 178 */         return false;
/*     */       }
/* 180 */       if (Game.getProvince(paramInt1).getSeaProvince()) {
/* 181 */         return false;
/*     */       }
/* 183 */       if (paramInt2 < 0 || paramInt2 >= BuildingsManager.buildings.size()) {
/* 184 */         return false;
/*     */       }
/* 186 */       BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(paramInt2);
/* 187 */       return (buildings != null && buildings.Name != null && paramInt3 >= 0 && paramInt3 < buildings.Name.length);
/* 188 */     } catch (Exception exception) {
/* 189 */       CFG.exceptionStack(exception);
/* 190 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void rebuildBuildingsData() {
/*     */     try {
/* 196 */       BonusesManager.initAndBuildProvinceBonuses();
/* 197 */       Game.initProvinceData();
/* 198 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 199 */         Game.getProvince(b).updateBuildingLimit();
/* 200 */         Game.getProvince(b).updateInfrastructureMax();
/* 201 */         Game.getProvince(b).updateProvinceIncome();
/*     */       } 
/* 203 */       ResourcesManager.updateWorldResourcesProduced(true);
/* 204 */       ResourcesManager.initUniqueCivsGoods();
/* 205 */       Game.mapBG.requestToDisposeMinimap = true;
/* 206 */       Game.menuManager.addRebuildInGame_RightQueue();
/* 207 */     } catch (Exception exception) {
/* 208 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncBuildings.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */