/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_MoveUnits_Moved
/*     */ {
/*     */   public static class MovedArmy
/*     */   {
/*     */     public int fromProvinceID;
/*     */     public int toProvinceID;
/*     */     public int civID;
/*     */     public String key;
/*     */     
/*     */     public MovedArmy() {}
/*     */     
/*     */     public MovedArmy(int civID, String key, int fromProvinceID, int toProvinceID) {
/*  32 */       this.civID = civID;
/*  33 */       this.key = key;
/*  34 */       this.fromProvinceID = fromProvinceID;
/*  35 */       this.toProvinceID = toProvinceID;
/*     */     }
/*     */   }
/*     */   
/*  39 */   public static List<MovedArmy> movedArmies = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeMovedArmiesCommands_All() {
/*     */     try {
/*  43 */       if (!movedArmies.isEmpty()) {
/*  44 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */         
/*  46 */         buffer.putInt(M_MessageType.MOVE_UNITS_MOVED_COMMANDS.ordinal());
/*     */         
/*  48 */         int count = 0;
/*     */         
/*     */         try {
/*  51 */           for (int i = 0, iSize = movedArmies.size(); i < iSize; i++) {
/*     */             
/*  53 */             ByteBuffer dataBuffer = serializeData(movedArmies.get(0));
/*  54 */             movedArmies.remove(0);
/*     */             
/*  56 */             if (dataBuffer != null)
/*     */             
/*     */             { 
/*     */               
/*  60 */               if (buffer.position() + dataBuffer.limit() >= buffer.capacity()) {
/*  61 */                 buffer.flip();
/*  62 */                 SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*     */                 
/*  64 */                 count = 0;
/*  65 */                 buffer.clear();
/*  66 */                 buffer.putInt(M_MessageType.MOVE_UNITS_MOVED_COMMANDS.ordinal());
/*     */               } 
/*     */               
/*  69 */               buffer.put(dataBuffer);
/*  70 */               count++; } 
/*     */           } 
/*  72 */         } catch (Exception ex) {
/*  73 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/*  76 */         if (count > 0 && buffer.position() > 0) {
/*  77 */           buffer.flip();
/*  78 */           SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*     */         } 
/*     */       } 
/*  81 */     } catch (Exception ex) {
/*  82 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeData(MovedArmy movedArmy) {
/*     */     try {
/*  88 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  90 */       buffer.putInt(movedArmy.civID);
/*  91 */       M_Helper.writeStringToBuffer(buffer, movedArmy.key);
/*  92 */       buffer.putInt(movedArmy.fromProvinceID);
/*  93 */       buffer.putInt(movedArmy.toProvinceID);
/*     */       
/*  95 */       buffer.limit(buffer.position());
/*  96 */       buffer.position(0);
/*     */       
/*  98 */       return buffer;
/*  99 */     } catch (Exception ex) {
/* 100 */       CFG.exceptionStack(ex);
/* 101 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readMovedArmiesCommands_All(ByteBuffer buffer) {
/*     */     try {
/* 107 */       while (buffer.remaining() >= 16) {
/* 108 */         MovedArmy movedArmy = new MovedArmy();
/*     */         
/* 110 */         movedArmy.civID = buffer.getInt();
/* 111 */         movedArmy.key = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 113 */         movedArmy.fromProvinceID = buffer.getInt();
/* 114 */         movedArmy.toProvinceID = buffer.getInt();
/*     */         
/* 116 */         GameThread.updateMoveUnits_Multi(movedArmy);
/*     */       } 
/* 118 */     } catch (Exception ex) {
/* 119 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\MoveUnits\M_MoveUnits_Moved.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */