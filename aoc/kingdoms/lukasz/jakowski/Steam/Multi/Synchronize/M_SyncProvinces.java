/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_SyncProvinces
/*    */ {
/*    */   public static void serializeProvinces() {
/*    */     try {
/* 17 */       int nonSeaProvincesCount = 0;
/*    */       
/* 19 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 20 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 21 */           nonSeaProvincesCount++;
/*    */         }
/*    */       } 
/*    */       
/* 25 */       int provinceDataSize = 24;
/* 26 */       int maxProvincesPerChunk = (M_ReadPacket.BUFFER_SIZE_LARGE - 8) / provinceDataSize;
/* 27 */       int bufferSize = 4 + nonSeaProvincesCount * provinceDataSize;
/*    */       
/* 29 */       int provinceAdded = 0;
/*    */       
/* 31 */       ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);
/* 32 */       buffer.putInt(M_MessageType.SYNC_PROVINCES.ordinal());
/*    */       
/* 34 */       for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 35 */         if (!Game.getProvince(j).getSeaProvince()) {
/* 36 */           Province province = Game.getProvince(j);
/*    */           
/* 38 */           buffer.putInt(j);
/* 39 */           buffer.putFloat(province.getTaxEfficiency());
/* 40 */           buffer.putFloat(province.getEconomy());
/* 41 */           buffer.putFloat(province.getManpower());
/* 42 */           buffer.putInt(province.getInfrastructure());
/* 43 */           buffer.putInt(province.getReligion());
/*    */ 
/*    */           
/* 46 */           provinceAdded++;
/*    */           
/* 48 */           if (provinceAdded >= maxProvincesPerChunk) {
/* 49 */             provinceAdded = 0;
/*    */             
/* 51 */             buffer.flip();
/* 52 */             SteamMultiManager.sendDataToPlayers_Large(buffer);
/*    */             
/* 54 */             buffer.clear();
/* 55 */             buffer.putInt(M_MessageType.SYNC_PROVINCES.ordinal());
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 60 */       if (provinceAdded > 0) {
/* 61 */         buffer.flip();
/* 62 */         SteamMultiManager.sendDataToPlayers_Large(buffer);
/*    */       } 
/* 64 */     } catch (Exception ex) {
/* 65 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readData(ByteBuffer buffer) {
/*    */     try {
/* 71 */       while (buffer.hasRemaining()) {
/* 72 */         int provinceID = buffer.getInt();
/*    */         
/* 74 */         Game.getProvince(provinceID).setTaxEfficiency(buffer.getFloat());
/* 75 */         Game.getProvince(provinceID).setEconomy(buffer.getFloat());
/* 76 */         Game.getProvince(provinceID).setManpower(buffer.getFloat());
/* 77 */         Game.getProvince(provinceID).setInfrastructure(buffer.getInt());
/* 78 */         Game.getProvince(provinceID).setReligion(buffer.getInt());
/*    */       }
/*    */     
/*    */     }
/* 82 */     catch (Exception ex) {
/* 83 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */