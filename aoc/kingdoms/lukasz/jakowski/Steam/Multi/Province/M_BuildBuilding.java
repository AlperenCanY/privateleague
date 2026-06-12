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
/*     */     public BuildBuildingData(int param1Int1, int param1Int2, int param1Int3) {
/*  23 */       this.provinceID = param1Int1;
/*  24 */       this.building = param1Int2;
/*  25 */       this.buildingID = param1Int3;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void requestCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  31 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*     */       
/*  33 */       byteBuffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_REQUEST.ordinal());
/*     */       
/*  35 */       byteBuffer.putInt(paramInt1);
/*  36 */       byteBuffer.putInt(paramInt2);
/*  37 */       byteBuffer.putInt(paramInt3);
/*     */       
/*  39 */       byteBuffer.flip();
/*     */       
/*  41 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  42 */     } catch (Exception exception) {
/*  43 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  49 */       if (paramByteBuffer.remaining() < 12) {
/*     */         return;
/*     */       }
/*  52 */       int i = paramByteBuffer.getInt();
/*  53 */       int j = paramByteBuffer.getInt();
/*  54 */       int k = paramByteBuffer.getInt();
/*     */       
/*  56 */       if (!isValidBuildCommand(i, j, k)) {
/*     */         return;
/*     */       }
/*  59 */       Game.getProvince(i).addBuildingConstruction(j, k, false);
/*  60 */     } catch (Exception exception) {
/*  61 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  67 */   public static List<BuildBuildingData> provinceBuild = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommand_All() {
/*     */     try {
/*  71 */       if (!provinceBuild.isEmpty()) {
/*  72 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*     */         
/*  74 */         byteBuffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_COMMANDS.ordinal());
/*     */         
/*  76 */         byte b = 12;
/*  77 */         for (int i = provinceBuild.size() - 1; i >= 0; i--) {
/*  78 */           if (byteBuffer.remaining() < b) {
/*  79 */             byteBuffer.flip();
/*     */             
/*  81 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*     */             
/*  83 */             byteBuffer.clear();
/*  84 */             byteBuffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_COMMANDS.ordinal());
/*     */           } 
/*  86 */           byteBuffer.putInt(((BuildBuildingData)provinceBuild.get(i)).provinceID);
/*  87 */           byteBuffer.putInt(((BuildBuildingData)provinceBuild.get(i)).building);
/*  88 */           byteBuffer.putInt(((BuildBuildingData)provinceBuild.get(i)).buildingID);
/*     */           
/*  90 */           provinceBuild.remove(i);
/*     */         } 
/*     */ 
/*     */         
/*  94 */         if (byteBuffer.position() > 4) {
/*  95 */           byteBuffer.flip();
/*  96 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*     */         } 
/*     */       } 
/*  99 */     } catch (Exception exception) {
/* 100 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 106 */       while (paramByteBuffer.remaining() >= 12) {
/* 107 */         int i = paramByteBuffer.getInt();
/* 108 */         int j = paramByteBuffer.getInt();
/* 109 */         int k = paramByteBuffer.getInt();
/*     */         
/* 111 */         if (!isValidBuildCommand(i, j, k)) {
/*     */           continue;
/*     */         }
/*     */         try {
/* 115 */           Game.getProvince(i).addBuildingConstruction(j, k, true);
/* 116 */         } catch (Exception exception) {
/* 117 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 120 */     } catch (Exception exception) {
/* 121 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isValidBuildCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/* 127 */       if (paramInt1 < 0 || paramInt1 >= Game.getProvincesSize()) {
/* 128 */         return false;
/*     */       }
/* 130 */       if (paramInt2 < 0 || paramInt2 >= BuildingsManager.buildings.size()) {
/* 131 */         return false;
/*     */       }
/* 133 */       BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(paramInt2);
/* 134 */       if (buildings == null || buildings.Name == null || paramInt3 < 0 || paramInt3 >= buildings.Name.length) {
/* 135 */         return false;
/*     */       }
/* 137 */       if (buildings.ImageID != null && paramInt3 >= buildings.ImageID.length) {
/* 138 */         return false;
/*     */       }
/* 140 */       return true;
/* 141 */     } catch (Exception exception) {
/* 142 */       CFG.exceptionStack(exception);
/* 143 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_BuildBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */