/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetBuildManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ public class M_PuppetBuildBuilding {
/*    */   public static class BuildBuildingData {
/*    */     public int provinceID;
/*    */     public int building;
/*    */     public int buildingID;
/*    */     
/*    */     public BuildBuildingData(int param1Int1, int param1Int2, int param1Int3) {
/* 20 */       this.provinceID = param1Int1;
/* 21 */       this.building = param1Int2;
/* 22 */       this.buildingID = param1Int3;
/*    */     }
/*    */   }
/*    */   
/*    */   public static void requestCommand(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/*    */     try {
/* 28 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(20);
/* 29 */       byteBuffer.putInt(M_MessageType.PROVINCE_PUPPET_BUILD_BUILDING_REQUEST.ordinal());
/* 30 */       byteBuffer.putInt(paramInt1);
/* 31 */       byteBuffer.putInt(paramInt2);
/* 32 */       byteBuffer.putInt(paramInt3);
/* 33 */       byteBuffer.putInt(paramInt4);
/* 34 */       byteBuffer.flip();
/* 35 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 36 */     } catch (Exception exception) {
/* 37 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 43 */       int i = paramByteBuffer.getInt();
/* 44 */       int j = paramByteBuffer.getInt();
/* 45 */       int k = paramByteBuffer.getInt();
/* 46 */       int m = paramByteBuffer.getInt();
/* 47 */       LeaguePuppetBuildManager.queuePuppetBuilding(i, j, k, m, false);
/* 48 */     } catch (Exception exception) {
/* 49 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/* 53 */   public static List<BuildBuildingData> provinceBuild = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 57 */       if (!provinceBuild.isEmpty()) {
/* 58 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/* 59 */         byteBuffer.putInt(M_MessageType.PROVINCE_PUPPET_BUILD_BUILDING_COMMANDS.ordinal());
/*    */         
/* 61 */         byte b = 12;
/* 62 */         for (int i = provinceBuild.size() - 1; i >= 0; i--) {
/* 63 */           if (byteBuffer.remaining() < b) {
/* 64 */             byteBuffer.flip();
/* 65 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/* 66 */             byteBuffer.clear();
/* 67 */             byteBuffer.putInt(M_MessageType.PROVINCE_PUPPET_BUILD_BUILDING_COMMANDS.ordinal());
/*    */           } 
/*    */           
/* 70 */           byteBuffer.putInt(((BuildBuildingData)provinceBuild.get(i)).provinceID);
/* 71 */           byteBuffer.putInt(((BuildBuildingData)provinceBuild.get(i)).building);
/* 72 */           byteBuffer.putInt(((BuildBuildingData)provinceBuild.get(i)).buildingID);
/* 73 */           provinceBuild.remove(i);
/*    */         } 
/*    */         
/* 76 */         if (byteBuffer.position() > 4) {
/* 77 */           byteBuffer.flip();
/* 78 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*    */         } 
/*    */       } 
/* 81 */     } catch (Exception exception) {
/* 82 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 88 */       while (paramByteBuffer.remaining() >= 12) {
/* 89 */         int i = paramByteBuffer.getInt();
/* 90 */         int j = paramByteBuffer.getInt();
/* 91 */         int k = paramByteBuffer.getInt();
/* 92 */         LeaguePuppetBuildManager.queuePuppetBuilding(i, j, k, -1, true);
/*    */       } 
/* 94 */     } catch (Exception exception) {
/* 95 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_PuppetBuildBuilding.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */