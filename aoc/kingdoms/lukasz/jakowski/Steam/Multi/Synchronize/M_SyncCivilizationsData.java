/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ public class M_SyncCivilizationsData
/*     */ {
/*     */   public static void serializeCivilizations() {
/*     */     try {
/*  16 */       int civilizations = 0;
/*     */       
/*  18 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/*  19 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  20 */           civilizations++;
/*     */         }
/*     */       } 
/*     */       
/*  24 */       int dataSize = 24;
/*  25 */       int maxDataPerChunk = (M_ReadPacket.BUFFER_SIZE_LARGE - 8) / dataSize;
/*  26 */       int bufferSize = 4 + civilizations * dataSize;
/*     */       
/*  28 */       int civsAdded = 0;
/*     */       
/*  30 */       ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);
/*  31 */       buffer.putInt(M_MessageType.SYNC_CIVILIZATIONS_DATA.ordinal());
/*     */       
/*  33 */       for (int j = 1; j < Game.getCivsSize(); j++) {
/*  34 */         if (Game.getCiv(j).getNumOfProvinces() > 0) {
/*  35 */           Civilization civ = Game.getCiv(j);
/*     */           
/*  37 */           buffer.putInt(j);
/*  38 */           buffer.putFloat(civ.fGold);
/*  39 */           buffer.putDouble(civ.fManpower);
/*  40 */           buffer.putFloat(civ.fLegacy);
/*  41 */           buffer.putFloat(civ.fDiplomacy);
/*     */           
/*  43 */           civsAdded++;
/*     */           
/*  45 */           if (civsAdded >= maxDataPerChunk) {
/*  46 */             civsAdded = 0;
/*     */             
/*  48 */             buffer.flip();
/*  49 */             SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */             
/*  51 */             buffer.clear();
/*  52 */             buffer.putInt(M_MessageType.SYNC_CIVILIZATIONS_DATA.ordinal());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/*  57 */       if (civsAdded > 0) {
/*  58 */         buffer.flip();
/*  59 */         SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */       } 
/*  61 */     } catch (Exception ex) {
/*  62 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCivilizations_All() {
/*     */     try {
/*  68 */       int civilizations = 0;
/*     */       
/*  70 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/*  71 */         civilizations++;
/*     */       }
/*     */       
/*  74 */       int dataSize = 24;
/*  75 */       int maxDataPerChunk = (M_ReadPacket.BUFFER_SIZE_LARGE - 8) / dataSize;
/*  76 */       int bufferSize = 4 + civilizations * dataSize;
/*     */       
/*  78 */       int civsAdded = 0;
/*     */       
/*  80 */       ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);
/*  81 */       buffer.putInt(M_MessageType.SYNC_CIVILIZATIONS_DATA.ordinal());
/*     */       
/*  83 */       for (int j = 1; j < Game.getCivsSize(); j++) {
/*  84 */         Civilization civ = Game.getCiv(j);
/*     */         
/*  86 */         buffer.putInt(j);
/*  87 */         buffer.putFloat(civ.fGold);
/*  88 */         buffer.putDouble(civ.fManpower);
/*  89 */         buffer.putFloat(civ.fLegacy);
/*  90 */         buffer.putFloat(civ.fDiplomacy);
/*     */         
/*  92 */         civsAdded++;
/*     */         
/*  94 */         if (civsAdded >= maxDataPerChunk) {
/*  95 */           civsAdded = 0;
/*     */           
/*  97 */           buffer.flip();
/*  98 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */           
/* 100 */           buffer.clear();
/* 101 */           buffer.putInt(M_MessageType.SYNC_CIVILIZATIONS_DATA.ordinal());
/*     */         } 
/*     */       } 
/*     */       
/* 105 */       if (civsAdded > 0) {
/* 106 */         buffer.flip();
/* 107 */         SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */       } 
/* 109 */     } catch (Exception ex) {
/* 110 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void reconstructCivilizationsData(ByteBuffer buffer) {
/*     */     try {
/* 116 */       while (buffer.hasRemaining()) {
/* 117 */         int civID = buffer.getInt();
/*     */         
/* 119 */         (Game.getCiv(civID)).fGold = buffer.getFloat();
/* 120 */         (Game.getCiv(civID)).fManpower = buffer.getDouble();
/* 121 */         (Game.getCiv(civID)).fLegacy = buffer.getFloat();
/* 122 */         (Game.getCiv(civID)).fDiplomacy = buffer.getFloat();
/*     */       } 
/* 124 */     } catch (Exception ex) {
/* 125 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncCivilizationsData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */