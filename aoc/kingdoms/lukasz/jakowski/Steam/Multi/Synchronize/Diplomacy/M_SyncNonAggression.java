/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ public class M_SyncNonAggression
/*     */ {
/*     */   public static void serializeCommandClear() {
/*     */     try {
/*  17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(4);
/*     */       
/*  19 */       buffer.putInt(M_MessageType.SYNC_DIPLOMACY_NON_AGGRESSION_CLEAR.ordinal());
/*     */       
/*  21 */       buffer.flip();
/*     */       
/*  23 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*  24 */     } catch (Exception ex) {
/*  25 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommandClear() {
/*     */     try {
/*  31 */       for (int i = 0; i < Game.getCivsSize(); i++) {
/*  32 */         (Game.getCiv(i)).diplomacy.nonAggressionPact.clear();
/*     */       }
/*  34 */     } catch (Exception ex) {
/*  35 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeData_All() {
/*  42 */     serializeCommandClear();
/*     */     
/*  44 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */     
/*  46 */     buffer.putInt(M_MessageType.SYNC_DIPLOMACY_NON_AGGRESSION.ordinal());
/*     */     
/*  48 */     int objCount = 0;
/*     */     
/*  50 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*     */       
/*  52 */       ByteBuffer objBuffer = serializeObj(i);
/*     */       
/*  54 */       if (objBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  59 */         if (buffer.position() + objBuffer.limit() >= buffer.capacity()) {
/*     */           
/*  61 */           buffer.flip();
/*  62 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */           
/*  65 */           objCount = 0;
/*  66 */           buffer.clear();
/*  67 */           buffer.putInt(M_MessageType.SYNC_DIPLOMACY_NON_AGGRESSION.ordinal());
/*     */         } 
/*     */         
/*  70 */         buffer.put(objBuffer);
/*  71 */         objCount++;
/*     */       } 
/*     */     } 
/*     */     
/*  75 */     if (objCount > 0 && buffer.position() > 0) {
/*  76 */       buffer.flip();
/*  77 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeObj(int civID) {
/*     */     try {
/*  83 */       if ((Game.getCiv(civID)).diplomacy.nonAggressionPact.isEmpty()) {
/*  84 */         return null;
/*     */       }
/*     */ 
/*     */       
/*  88 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/*  90 */       buffer.putInt(civID);
/*  91 */       buffer.putInt((Game.getCiv(civID)).diplomacy.nonAggressionPact.size());
/*     */       
/*  93 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Iterable<Map.Entry<Integer, Diplomacy.DiplomacyData>>)(Game.getCiv(civID)).diplomacy.nonAggressionPact.entrySet()) {
/*  94 */         buffer.putInt(((Integer)entry.getKey()).intValue());
/*  95 */         buffer.putInt(((Diplomacy.DiplomacyData)entry.getValue()).iCivID);
/*  96 */         buffer.putInt(((Diplomacy.DiplomacyData)entry.getValue()).iTurnID);
/*     */       } 
/*     */       
/*  99 */       buffer.limit(buffer.position());
/* 100 */       buffer.position(0);
/*     */       
/* 102 */       return buffer;
/* 103 */     } catch (Exception ex) {
/* 104 */       CFG.exceptionStack(ex);
/* 105 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readObjData(ByteBuffer buffer) {
/*     */     try {
/* 114 */       while (buffer.hasRemaining()) {
/* 115 */         int civID = buffer.getInt();
/* 116 */         int iSize = buffer.getInt();
/*     */         
/* 118 */         (Game.getCiv(civID)).diplomacy.nonAggressionPact.clear();
/*     */         
/* 120 */         for (int i = 0; i < iSize; i++) {
/* 121 */           int nID = buffer.getInt();
/* 122 */           int withCivID = buffer.getInt();
/* 123 */           int turnID = buffer.getInt();
/*     */           
/* 125 */           (Game.getCiv(civID)).diplomacy.nonAggressionPact.put(Integer.valueOf(nID), new Diplomacy.DiplomacyData(withCivID, turnID));
/*     */         } 
/*     */       } 
/* 128 */     } catch (Exception ex) {
/* 129 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\Diplomacy\M_SyncNonAggression.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */