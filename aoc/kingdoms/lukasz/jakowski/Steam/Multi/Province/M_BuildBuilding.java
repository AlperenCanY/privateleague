/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ public class M_BuildBuilding
/*     */ {
/*     */   public static class BuildBuildingData
/*     */   {
/*     */     public int provinceID;
/*     */     public int building;
/*     */     public int buildingID;
/*     */     
/*     */     public BuildBuildingData(int provinceID, int building, int buildingID) {
/*  22 */       this.provinceID = provinceID;
/*  23 */       this.building = building;
/*  24 */       this.buildingID = buildingID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void requestCommand(int provinceID, int building, int buildingID) {
/*     */     try {
/*  30 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*     */       
/*  32 */       buffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_REQUEST.ordinal());
/*     */       
/*  34 */       buffer.putInt(provinceID);
/*  35 */       buffer.putInt(building);
/*  36 */       buffer.putInt(buildingID);
/*     */       
/*  38 */       buffer.flip();
/*     */       
/*  40 */       SteamMultiManager.sendDataToHost_Command(buffer);
/*  41 */     } catch (Exception ex) {
/*  42 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  48 */       int provinceID = buffer.getInt();
/*  49 */       int building = buffer.getInt();
/*  50 */       int buildingID = buffer.getInt();
/*     */       
/*  52 */       int[] normalized = normalizeBuildingData(provinceID, building, buildingID);
/*  53 */       if (normalized != null) {
/*  54 */         Game.getProvince(provinceID).addBuildingConstruction(normalized[0], normalized[1], false);
/*     */       }
/*  53 */     } catch (Exception ex) {
/*  54 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  60 */   public static List<BuildBuildingData> provinceBuild = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommand_All() {
/*     */     try {
/*  64 */       if (!provinceBuild.isEmpty()) {
/*  65 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*     */         
/*  67 */         buffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_COMMANDS.ordinal());
/*     */         
/*  69 */         int entrySize = 12;
/*  70 */         for (int i = provinceBuild.size() - 1; i >= 0; i--) {
/*  71 */           if (buffer.remaining() < entrySize) {
/*  72 */             buffer.flip();
/*     */             
/*  74 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */             
/*  76 */             buffer.clear();
/*  77 */             buffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_COMMANDS.ordinal());
/*     */           } 
/*  79 */           buffer.putInt(((BuildBuildingData)provinceBuild.get(i)).provinceID);
/*  80 */           buffer.putInt(((BuildBuildingData)provinceBuild.get(i)).building);
/*  81 */           buffer.putInt(((BuildBuildingData)provinceBuild.get(i)).buildingID);
/*     */           
/*  83 */           provinceBuild.remove(i);
/*     */         } 
/*     */ 
/*     */         
/*  87 */         if (buffer.position() > 4) {
/*  88 */           buffer.flip();
/*  89 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */         } 
/*     */       } 
/*  92 */     } catch (Exception ex) {
/*  93 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer buffer) {
/*     */     try {
/*  99 */       while (buffer.remaining() >= 12) {
/* 100 */         int provinceID = buffer.getInt();
/* 101 */         int building = buffer.getInt();
/* 102 */         int buildingID = buffer.getInt();
/*     */         
/* 104 */         int[] normalized = normalizeBuildingData(provinceID, building, buildingID);
/* 105 */         if (normalized != null) {
/* 106 */           Game.getProvince(provinceID).addBuildingConstruction(normalized[0], normalized[1], true);
/*     */         }
/*     */       } 
/* 106 */     } catch (Exception ex) {
/* 107 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   public static int[] normalizeBuildingData(int provinceID, int building, int buildingID) {
/*     */     try {
/*     */       if (provinceID < 0 || provinceID >= Game.getProvincesSize()) {
/*     */         return null;
/*     */       }
/*     */       if (isValidBuildingLevel(building, buildingID)) {
/*     */         return new int[] { building, buildingID };
/*     */       }
/*     */       if (isValidBuildingLevel(buildingID, building)) {
/*     */         return new int[] { buildingID, building };
/*     */       }
/*     */       if (isValidBuilding(building)) {
/*     */         int levels = getBuildingLevels(building);
/*     */         if (levels > 0) {
/*     */           return new int[] { building, Math.max(0, Math.min(buildingID, levels - 1)) };
/*     */         }
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     return null;
/*     */   }
/*     */   
/*     */   private static boolean isValidBuildingLevel(int building, int buildingID) {
/*     */     return (isValidBuilding(building) && buildingID >= 0 && buildingID < getBuildingLevels(building));
/*     */   }
/*     */   
/*     */   private static boolean isValidBuilding(int building) {
/*     */     return (building >= 0 && building < BuildingsManager.buildings.size());
/*     */   }
/*     */   
/*     */   private static int getBuildingLevels(int building) {
/*     */     BuildingsManager.Buildings data = (BuildingsManager.Buildings)BuildingsManager.buildings.get(building);
/*     */     if (data.ConstructionTime != null && data.ConstructionTime.length > 0) return data.ConstructionTime.length;
/*     */     if (data.Name != null && data.Name.length > 0) return data.Name.length;
/*     */     if (BuildingsManager.buildingSize != null && building < BuildingsManager.buildingSize.size()) return ((Integer)BuildingsManager.buildingSize.get(building)).intValue();
/*     */     return 0;
/*     */   }/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_BuildBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */