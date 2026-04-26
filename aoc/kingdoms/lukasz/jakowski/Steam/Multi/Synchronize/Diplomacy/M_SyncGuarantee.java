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
/*     */ public class M_SyncGuarantee
/*     */ {
/*     */   public static void serializeCommandClear() {
/*     */     try {
/*  17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(4);
/*     */       
/*  19 */       buffer.putInt(M_MessageType.SYNC_DIPLOMACY_GUARANTEE_CLEAR.ordinal());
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
/*  32 */         (Game.getCiv(i)).diplomacy.guarantee.clear();
/*  33 */         (Game.getCiv(i)).diplomacy.guaranteeByCivID.clear();
/*     */       } 
/*  35 */     } catch (Exception ex) {
/*  36 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeData_All() {
/*  43 */     serializeCommandClear();
/*     */     
/*  45 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */     
/*  47 */     buffer.putInt(M_MessageType.SYNC_DIPLOMACY_GUARANTEE.ordinal());
/*     */     
/*  49 */     int objCount = 0;
/*     */     
/*  51 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*     */       
/*  53 */       ByteBuffer objBuffer = serializeObj(i);
/*     */       
/*  55 */       if (objBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  60 */         if (buffer.position() + objBuffer.limit() >= buffer.capacity()) {
/*     */           
/*  62 */           buffer.flip();
/*  63 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */           
/*  66 */           objCount = 0;
/*  67 */           buffer.clear();
/*  68 */           buffer.putInt(M_MessageType.SYNC_DIPLOMACY_GUARANTEE.ordinal());
/*     */         } 
/*     */         
/*  71 */         buffer.put(objBuffer);
/*  72 */         objCount++;
/*     */       } 
/*     */     } 
/*     */     
/*  76 */     if (objCount > 0 && buffer.position() > 0) {
/*  77 */       buffer.flip();
/*  78 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeObj(int civID) {
/*     */     try {
/*  84 */       if ((Game.getCiv(civID)).diplomacy.guarantee.isEmpty()) {
/*  85 */         return null;
/*     */       }
/*     */ 
/*     */       
/*  89 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/*  91 */       buffer.putInt(civID);
/*  92 */       buffer.putInt((Game.getCiv(civID)).diplomacy.guarantee.size());
/*     */       
/*  94 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Iterable<Map.Entry<Integer, Diplomacy.DiplomacyData>>)(Game.getCiv(civID)).diplomacy.guarantee.entrySet()) {
/*  95 */         buffer.putInt(((Integer)entry.getKey()).intValue());
/*  96 */         buffer.putInt(((Diplomacy.DiplomacyData)entry.getValue()).iCivID);
/*  97 */         buffer.putInt(((Diplomacy.DiplomacyData)entry.getValue()).iTurnID);
/*     */       } 
/*     */       
/* 100 */       buffer.limit(buffer.position());
/* 101 */       buffer.position(0);
/*     */       
/* 103 */       return buffer;
/* 104 */     } catch (Exception ex) {
/* 105 */       CFG.exceptionStack(ex);
/* 106 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readObjData(ByteBuffer buffer) {
/*     */     try {
/* 115 */       while (buffer.hasRemaining()) {
/* 116 */         int civID = buffer.getInt();
/* 117 */         int iSize = buffer.getInt();
/*     */         
/* 119 */         (Game.getCiv(civID)).diplomacy.guarantee.clear();
/*     */         
/* 121 */         for (int i = 0; i < iSize; i++) {
/* 122 */           int nID = buffer.getInt();
/* 123 */           int withCivID = buffer.getInt();
/* 124 */           int turnID = buffer.getInt();
/*     */           
/* 126 */           (Game.getCiv(civID)).diplomacy.guarantee.put(Integer.valueOf(nID), new Diplomacy.DiplomacyData(withCivID, turnID));
/* 127 */           (Game.getCiv(withCivID)).diplomacy.guaranteeByCivID.put(Integer.valueOf(nID), new Diplomacy.DiplomacyData(civID, turnID));
/*     */         } 
/*     */       } 
/* 130 */     } catch (Exception ex) {
/* 131 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\Diplomacy\M_SyncGuarantee.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */