/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ public class M_SyncRelations
/*     */ {
/*     */   public static void serializeCommandClear() {
/*     */     try {
/*  16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(4);
/*     */       
/*  18 */       buffer.putInt(M_MessageType.SYNC_DIPLOMACY_RELATIONS_CLEAR.ordinal());
/*     */       
/*  20 */       buffer.flip();
/*     */       
/*  22 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*  23 */     } catch (Exception ex) {
/*  24 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommandClear() {
/*     */     try {
/*  30 */       for (int i = 0; i < Game.getCivsSize(); i++) {
/*  31 */         (Game.getCiv(i)).diplomacy.relation.clear();
/*     */       }
/*  33 */     } catch (Exception ex) {
/*  34 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeData_All() {
/*  41 */     serializeCommandClear();
/*     */     
/*  43 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */     
/*  45 */     buffer.putInt(M_MessageType.SYNC_DIPLOMACY_RELATIONS.ordinal());
/*     */     
/*  47 */     int objCount = 0;
/*     */     
/*  49 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*     */       
/*  51 */       ByteBuffer objBuffer = serializeObj(i);
/*     */       
/*  53 */       if (objBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  58 */         if (buffer.position() + objBuffer.limit() >= buffer.capacity()) {
/*     */           
/*  60 */           buffer.flip();
/*  61 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */           
/*  64 */           objCount = 0;
/*  65 */           buffer.clear();
/*  66 */           buffer.putInt(M_MessageType.SYNC_DIPLOMACY_RELATIONS.ordinal());
/*     */         } 
/*     */         
/*  69 */         buffer.put(objBuffer);
/*  70 */         objCount++;
/*     */       } 
/*     */     } 
/*     */     
/*  74 */     if (objCount > 0 && buffer.position() > 0) {
/*  75 */       buffer.flip();
/*  76 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeObj(int civID) {
/*     */     try {
/*  82 */       if ((Game.getCiv(civID)).diplomacy.relation.isEmpty()) {
/*  83 */         return null;
/*     */       }
/*     */ 
/*     */       
/*  87 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/*  89 */       buffer.putInt(civID);
/*  90 */       buffer.putInt((Game.getCiv(civID)).diplomacy.relation.size());
/*     */       
/*  92 */       for (Map.Entry<Integer, Float> entry : (Iterable<Map.Entry<Integer, Float>>)(Game.getCiv(civID)).diplomacy.relation.entrySet()) {
/*  93 */         buffer.putInt(((Integer)entry.getKey()).intValue());
/*  94 */         buffer.putFloat(((Float)entry.getValue()).floatValue());
/*     */       } 
/*     */       
/*  97 */       buffer.limit(buffer.position());
/*  98 */       buffer.position(0);
/*     */       
/* 100 */       return buffer;
/* 101 */     } catch (Exception ex) {
/* 102 */       CFG.exceptionStack(ex);
/* 103 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readObjData(ByteBuffer buffer) {
/*     */     try {
/* 112 */       while (buffer.hasRemaining()) {
/* 113 */         int civID = buffer.getInt();
/* 114 */         int iSize = buffer.getInt();
/*     */         
/* 116 */         (Game.getCiv(civID)).diplomacy.relation.clear();
/*     */         
/* 118 */         for (int i = 0; i < iSize; i++) {
/* 119 */           int nID = buffer.getInt();
/* 120 */           float relation = buffer.getFloat();
/*     */           
/* 122 */           (Game.getCiv(civID)).diplomacy.relation.put(Integer.valueOf(nID), Float.valueOf(relation));
/*     */         } 
/*     */       } 
/* 125 */     } catch (Exception ex) {
/* 126 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\Diplomacy\M_SyncRelations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */