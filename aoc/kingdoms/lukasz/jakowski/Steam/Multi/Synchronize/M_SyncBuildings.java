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
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class M_SyncBuildings {
/*     */   private static final int PHASE_CLEAR = 0;
/*     */   private static final int PHASE_BUILT = 1;
/*     */   private static final int PHASE_CONSTRUCTION = 2;
/*     */   private static final int PHASE_FINISH = 3;
/*     */   private static boolean syncInProgress = false;
/*  24 */   private static int expectedBuiltBuildings = -1;
/*  25 */   private static int expectedConstructionBuildings = -1;
/*  26 */   private static final List<PendingBuiltBuilding> pendingBuiltBuildings = new ArrayList<>();
/*  27 */   private static final List<PendingConstructionBuilding> pendingConstructionBuildings = new ArrayList<>();
/*     */   
/*     */   private static class PendingBuiltBuilding {
/*     */     int provinceID;
/*     */     int building;
/*     */     int buildingID;
/*     */     
/*     */     PendingBuiltBuilding(int param1Int1, int param1Int2, int param1Int3) {
/*  35 */       this.provinceID = param1Int1;
/*  36 */       this.building = param1Int2;
/*  37 */       this.buildingID = param1Int3;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class PendingConstructionBuilding {
/*     */     int provinceID;
/*     */     int building;
/*     */     int buildingID;
/*     */     int constructionTime;
/*     */     int constructionTimeLeft;
/*     */     
/*     */     PendingConstructionBuilding(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5) {
/*  49 */       this.provinceID = param1Int1;
/*  50 */       this.building = param1Int2;
/*  51 */       this.buildingID = param1Int3;
/*  52 */       this.constructionTime = param1Int4;
/*  53 */       this.constructionTimeLeft = param1Int5;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serializeData() {
/*     */     try {
/*  59 */       rebuildBuildingsData();
/*  60 */       sendPhase(0, countBuiltBuildings(), countConstructionBuildings());
/*  61 */       serializeBuiltBuildings();
/*  62 */       serializeBuildingsConstruction();
/*  63 */       sendPhase(3);
/*  64 */     } catch (Exception exception) {
/*  65 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendPhase(int paramInt) {
/*  70 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*  71 */     byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/*  72 */     byteBuffer.putInt(paramInt);
/*  73 */     byteBuffer.flip();
/*  74 */     SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */   }
/*     */   
/*     */   private static void sendPhase(int paramInt1, int paramInt2, int paramInt3) {
/*  78 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*  79 */     byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/*  80 */     byteBuffer.putInt(paramInt1);
/*  81 */     byteBuffer.putInt(paramInt2);
/*  82 */     byteBuffer.putInt(paramInt3);
/*  83 */     byteBuffer.flip();
/*  84 */     SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */   }
/*     */   
/*     */   private static int countBuiltBuildings() {
/*  88 */     byte b = 0;
/*     */     try {
/*  90 */       for (byte b1 = 0; b1 < Game.getProvincesSize(); b1++) {
/*  91 */         Province province = Game.getProvince(b1);
/*  92 */         for (byte b2 = 0; b2 < province.iBuildingsSize; b2++) {
/*  93 */           ProvinceConstructedBuilding provinceConstructedBuilding = province.getBuildings(b2);
/*  94 */           if (isValidBuilding(b1, provinceConstructedBuilding.getBuilding(), provinceConstructedBuilding.getBuildingID())) {
/*  95 */             b++;
/*     */           }
/*     */         } 
/*     */       } 
/*  99 */     } catch (Exception exception) {
/* 100 */       CFG.exceptionStack(exception);
/*     */     } 
/* 102 */     return b;
/*     */   }
/*     */   
/*     */   private static int countConstructionBuildings() {
/* 106 */     byte b = 0;
/*     */     try {
/* 108 */       for (byte b1 = 0; b1 < Game.getProvincesSize(); b1++) {
/* 109 */         Province province = Game.getProvince(b1);
/* 110 */         for (byte b2 = 0; b2 < province.iBuildingsConstructionSize; b2++) {
/* 111 */           ProvinceConstructionBuilding provinceConstructionBuilding = province.getBuildingsConstruction(b2);
/* 112 */           if (isValidBuilding(b1, provinceConstructionBuilding.getBuilding(), provinceConstructionBuilding.getBuildingID())) {
/* 113 */             b++;
/*     */           }
/*     */         } 
/*     */       } 
/* 117 */     } catch (Exception exception) {
/* 118 */       CFG.exceptionStack(exception);
/*     */     } 
/* 120 */     return b;
/*     */   }
/*     */   
/*     */   private static void serializeBuiltBuildings() {
/*     */     try {
/* 125 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/* 126 */       byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/* 127 */       byteBuffer.putInt(1);
/*     */       
/* 129 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 130 */         Province province = Game.getProvince(b);
/* 131 */         for (byte b1 = 0; b1 < province.iBuildingsSize; b1++) {
/* 132 */           ProvinceConstructedBuilding provinceConstructedBuilding = province.getBuildings(b1);
/* 133 */           if (isValidBuilding(b, provinceConstructedBuilding.getBuilding(), provinceConstructedBuilding.getBuildingID())) {
/*     */ 
/*     */             
/* 136 */             if (byteBuffer.remaining() < 12) {
/* 137 */               flushAndRestart(byteBuffer, 1);
/*     */             }
/* 139 */             byteBuffer.putInt(b);
/* 140 */             byteBuffer.putInt(provinceConstructedBuilding.getBuilding());
/* 141 */             byteBuffer.putInt(provinceConstructedBuilding.getBuildingID());
/*     */           } 
/*     */         } 
/*     */       } 
/* 145 */       if (byteBuffer.position() > 8) {
/* 146 */         byteBuffer.flip();
/* 147 */         SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */       } 
/* 149 */     } catch (Exception exception) {
/* 150 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void serializeBuildingsConstruction() {
/*     */     try {
/* 156 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/* 157 */       byteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/* 158 */       byteBuffer.putInt(2);
/*     */       
/* 160 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 161 */         Province province = Game.getProvince(b);
/* 162 */         for (byte b1 = 0; b1 < province.iBuildingsConstructionSize; b1++) {
/* 163 */           ProvinceConstructionBuilding provinceConstructionBuilding = province.getBuildingsConstruction(b1);
/* 164 */           if (isValidBuilding(b, provinceConstructionBuilding.getBuilding(), provinceConstructionBuilding.getBuildingID())) {
/*     */ 
/*     */             
/* 167 */             if (byteBuffer.remaining() < 20) {
/* 168 */               flushAndRestart(byteBuffer, 2);
/*     */             }
/* 170 */             byteBuffer.putInt(b);
/* 171 */             byteBuffer.putInt(provinceConstructionBuilding.getBuilding());
/* 172 */             byteBuffer.putInt(provinceConstructionBuilding.getBuildingID());
/* 173 */             byteBuffer.putInt(Math.max(1, provinceConstructionBuilding.getConstructionTime()));
/* 174 */             byteBuffer.putInt(Math.max(1, Math.min(provinceConstructionBuilding.getConstructionTimeLeft(), Math.max(1, provinceConstructionBuilding.getConstructionTime()))));
/*     */           } 
/*     */         } 
/*     */       } 
/* 178 */       if (byteBuffer.position() > 8) {
/* 179 */         byteBuffer.flip();
/* 180 */         SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */       } 
/* 182 */     } catch (Exception exception) {
/* 183 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void flushAndRestart(ByteBuffer paramByteBuffer, int paramInt) {
/* 188 */     paramByteBuffer.flip();
/* 189 */     SteamMultiManager.sendDataToPlayers_Large(paramByteBuffer);
/* 190 */     paramByteBuffer.clear();
/* 191 */     paramByteBuffer.putInt(M_MessageType.SYNC_BUILDINGS.ordinal());
/* 192 */     paramByteBuffer.putInt(paramInt);
/*     */   }
/*     */   
/*     */   public static void readData(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 197 */       if (paramByteBuffer.remaining() < 4) {
/*     */         return;
/*     */       }
/* 200 */       int i = paramByteBuffer.getInt();
/* 201 */       if (i == 0) {
/* 202 */         beginPendingSync(paramByteBuffer);
/* 203 */       } else if (i == 1) {
/* 204 */         readBuiltBuildings(paramByteBuffer);
/* 205 */       } else if (i == 2) {
/* 206 */         readBuildingsConstruction(paramByteBuffer);
/* 207 */       } else if (i == 3) {
/* 208 */         finishPendingSync();
/*     */       } 
/* 210 */     } catch (Exception exception) {
/* 211 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void beginPendingSync(ByteBuffer paramByteBuffer) {
/* 216 */     syncInProgress = true;
/* 217 */     pendingBuiltBuildings.clear();
/* 218 */     pendingConstructionBuildings.clear();
/* 219 */     expectedBuiltBuildings = (paramByteBuffer.remaining() >= 4) ? paramByteBuffer.getInt() : -1;
/* 220 */     expectedConstructionBuildings = (paramByteBuffer.remaining() >= 4) ? paramByteBuffer.getInt() : -1;
/*     */   }
/*     */   
/*     */   private static void clearLiveBuildings() {
/*     */     try {
/* 225 */       if (Game.gameThreadTurns != null) {
/* 226 */         Game.gameThreadTurns.provincesBuildingsUnderConstruction.clear();
/*     */       }
/* 228 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 229 */         Province province = Game.getProvince(b);
/* 230 */         province.buildings.clear();
/* 231 */         province.iBuildingsSize = 0;
/* 232 */         province.buildingsConstruction.clear();
/* 233 */         province.iBuildingsConstructionSize = 0;
/*     */       } 
/* 235 */     } catch (Exception exception) {
/* 236 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void finishPendingSync() {
/*     */     try {
/* 242 */       if (!syncInProgress) {
/* 243 */         rebuildBuildingsData();
/*     */         return;
/*     */       } 
/* 246 */       if ((expectedBuiltBuildings >= 0 && pendingBuiltBuildings.size() != expectedBuiltBuildings) || (expectedConstructionBuildings >= 0 && pendingConstructionBuildings.size() != expectedConstructionBuildings)) {
/* 247 */         clearPendingSync();
/*     */         return;
/*     */       } 
/* 250 */       clearLiveBuildings(); byte b;
/* 251 */       for (b = 0; b < pendingBuiltBuildings.size(); b++) {
/* 252 */         PendingBuiltBuilding pendingBuiltBuilding = pendingBuiltBuildings.get(b);
/* 253 */         Game.getProvince(pendingBuiltBuilding.provinceID).addNewBuilding(new ProvinceConstructedBuilding(pendingBuiltBuilding.building, pendingBuiltBuilding.buildingID));
/*     */       } 
/* 255 */       for (b = 0; b < pendingConstructionBuildings.size(); b++) {
/* 256 */         PendingConstructionBuilding pendingConstructionBuilding = pendingConstructionBuildings.get(b);
/* 257 */         Game.getProvince(pendingConstructionBuilding.provinceID).addBuildingConstruction_Load(new ProvinceConstructionBuilding(pendingConstructionBuilding.building, pendingConstructionBuilding.buildingID, pendingConstructionBuilding.constructionTime, pendingConstructionBuilding.constructionTimeLeft));
/*     */       } 
/* 259 */       clearPendingSync();
/* 260 */       rebuildBuildingsData();
/* 261 */     } catch (Exception exception) {
/* 262 */       CFG.exceptionStack(exception);
/* 263 */       clearPendingSync();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void clearPendingSync() {
/* 268 */     syncInProgress = false;
/* 269 */     expectedBuiltBuildings = -1;
/* 270 */     expectedConstructionBuildings = -1;
/* 271 */     pendingBuiltBuildings.clear();
/* 272 */     pendingConstructionBuildings.clear();
/*     */   }
/*     */   
/*     */   private static void readBuiltBuildings(ByteBuffer paramByteBuffer) {
/* 276 */     while (paramByteBuffer.remaining() >= 12) {
/* 277 */       int i = paramByteBuffer.getInt();
/* 278 */       int j = paramByteBuffer.getInt();
/* 279 */       int k = paramByteBuffer.getInt();
/* 280 */       if (isValidBuilding(i, j, k)) {
/* 281 */         if (syncInProgress) {
/* 282 */           pendingBuiltBuildings.add(new PendingBuiltBuilding(i, j, k)); continue;
/*     */         } 
/* 284 */         Game.getProvince(i).addNewBuilding(new ProvinceConstructedBuilding(j, k));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void readBuildingsConstruction(ByteBuffer paramByteBuffer) {
/* 291 */     while (paramByteBuffer.remaining() >= 20) {
/* 292 */       int i = paramByteBuffer.getInt();
/* 293 */       int j = paramByteBuffer.getInt();
/* 294 */       int k = paramByteBuffer.getInt();
/* 295 */       int m = Math.max(1, paramByteBuffer.getInt());
/* 296 */       int n = Math.max(1, Math.min(paramByteBuffer.getInt(), m));
/* 297 */       if (isValidBuilding(i, j, k)) {
/* 298 */         if (syncInProgress) {
/* 299 */           pendingConstructionBuildings.add(new PendingConstructionBuilding(i, j, k, m, n)); continue;
/*     */         } 
/* 301 */         Game.getProvince(i).addBuildingConstruction_Load(new ProvinceConstructionBuilding(j, k, m, n));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isValidBuilding(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/* 309 */       if (paramInt1 < 0 || paramInt1 >= Game.getProvincesSize()) {
/* 310 */         return false;
/*     */       }
/* 312 */       if (Game.getProvince(paramInt1).getSeaProvince()) {
/* 313 */         return false;
/*     */       }
/* 315 */       if (paramInt2 < 0 || paramInt2 >= BuildingsManager.buildings.size()) {
/* 316 */         return false;
/*     */       }
/* 318 */       BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(paramInt2);
/* 319 */       return (buildings != null && buildings.Name != null && paramInt3 >= 0 && paramInt3 < buildings.Name.length);
/* 320 */     } catch (Exception exception) {
/* 321 */       CFG.exceptionStack(exception);
/* 322 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void rebuildBuildingsData() {
/*     */     try {
/* 328 */       BonusesManager.initAndBuildProvinceBonuses();
/* 329 */       Game.initProvinceData();
/* 330 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 331 */         Game.getProvince(b).updateBuildingLimit();
/* 332 */         Game.getProvince(b).updateInfrastructureMax();
/* 333 */         Game.getProvince(b).updateProvinceIncome();
/*     */       } 
/* 335 */       ResourcesManager.updateWorldResourcesProduced(true);
/* 336 */       ResourcesManager.initUniqueCivsGoods();
/* 337 */       Game.mapBG.requestToDisposeMinimap = true;
/* 338 */       Game.menuManager.addRebuildInGame_RightQueue();
/* 339 */     } catch (Exception exception) {
/* 340 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncBuildings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */