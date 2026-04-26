/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_SyncProvincesPopulation
/*    */ {
/*    */   public static void serializeData() {
/* 14 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*    */ 
/*    */     
/* 17 */     buffer.putInt(M_MessageType.SYNC_PROVINCES_POPULATION.ordinal());
/*    */     
/* 19 */     int count = 0;
/*    */     
/* 21 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 22 */       if (!Game.getProvince(i).getSeaProvince()) {
/*    */         
/* 24 */         ByteBuffer dataBuffer = serializeData(i);
/*    */         
/* 26 */         if (dataBuffer != null) {
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 31 */           if (buffer.position() + dataBuffer.limit() >= buffer.capacity()) {
/*    */             
/* 33 */             buffer.flip();
/* 34 */             SteamMultiManager.sendDataToPlayers_Large(buffer);
/*    */ 
/*    */             
/* 37 */             count = 0;
/* 38 */             buffer.clear();
/* 39 */             buffer.putInt(M_MessageType.SYNC_PROVINCES_POPULATION.ordinal());
/*    */           } 
/*    */           
/* 42 */           buffer.put(dataBuffer);
/* 43 */           count++;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 48 */     if (count > 0 && buffer.position() > 0) {
/* 49 */       buffer.flip();
/* 50 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static ByteBuffer serializeData(int id) {
/*    */     try {
/* 57 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*    */       
/* 59 */       buffer.putInt(id);
/* 60 */       buffer.putInt(Game.getProvince(id).getPopulationSize());
/*    */       
/* 62 */       for (int i = 0; i < Game.getProvince(id).getPopulationSize(); i++) {
/* 63 */         buffer.putInt(Game.getProvince(id).getPopulationCivID(i));
/* 64 */         buffer.putInt(Game.getProvince(id).getPopulationID(i));
/*    */       } 
/*    */       
/* 67 */       buffer.limit(buffer.position());
/* 68 */       buffer.position(0);
/*    */       
/* 70 */       return buffer;
/* 71 */     } catch (Exception ex) {
/* 72 */       CFG.exceptionStack(ex);
/* 73 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void readData(ByteBuffer buffer) {
/* 81 */     while (buffer.hasRemaining()) {
/* 82 */       int provinceID = buffer.getInt();
/* 83 */       int populationSize = buffer.getInt();
/*    */       
/* 85 */       Game.getProvince(provinceID).clearPopulationData();
/*    */       
/* 87 */       for (int i = 0; i < populationSize; i++) {
/* 88 */         int popCivID = buffer.getInt();
/* 89 */         int population = buffer.getInt();
/*    */         
/* 91 */         Game.getProvince(provinceID).setPopulationOfCivID(popCivID, population);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncProvincesPopulation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */