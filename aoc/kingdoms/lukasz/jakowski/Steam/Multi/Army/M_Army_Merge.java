/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ public class M_Army_Merge
/*     */ {
/*     */   public static void requestCommand(int provinceID, List<String> keys) {
/*     */     try {
/*  20 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  22 */       buffer.putInt(M_MessageType.ARMY_MERGE_REQUEST.ordinal());
/*     */       
/*  24 */       buffer.putInt(provinceID);
/*  25 */       buffer.putInt(keys.size());
/*     */       
/*  27 */       for (int i = 0; i < keys.size(); i++) {
/*  28 */         M_Helper.writeStringToBuffer(buffer, keys.get(i));
/*     */       }
/*     */       
/*  31 */       buffer.flip();
/*     */       
/*  33 */       SteamMultiManager.sendDataToHost_Command(buffer);
/*  34 */     } catch (Exception ex) {
/*  35 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  41 */       int provinceID = buffer.getInt();
/*  42 */       int keysSize = buffer.getInt();
/*     */       
/*  44 */       List<String> keys = new ArrayList<>();
/*     */       
/*  46 */       for (int i = 0; i < keysSize; i++) {
/*  47 */         keys.add(M_Helper.readStringFromBuffer(buffer));
/*     */       }
/*     */       
/*  50 */       Game.getProvince(provinceID).mergeUnits(keys, false);
/*  51 */     } catch (Exception ex) {
/*  52 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class MergeUnitsMulti
/*     */   {
/*     */     public int provinceID;
/*  60 */     public List<String> keys = new ArrayList<>();
/*     */     
/*     */     public MergeUnitsMulti(int provinceID, List<String> nKeys) {
/*  63 */       this.provinceID = provinceID;
/*     */       
/*  65 */       for (int i = 0; i < nKeys.size(); i++) {
/*  66 */         this.keys.add(nKeys.get(i));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  73 */   public static List<MergeUnitsMulti> armies = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/*  77 */       if (!armies.isEmpty()) {
/*  78 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */         
/*  81 */         buffer.putInt(M_MessageType.ARMY_MERGE_COMMANDS.ordinal());
/*     */         
/*  83 */         int armyCount = 0;
/*     */         
/*  85 */         for (int i = 0, iSize = armies.size(); i < iSize; i++) {
/*     */           
/*  87 */           ByteBuffer armyBuffer = serializeData(armies.get(0));
/*     */           
/*  89 */           if (armyBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  94 */             if (buffer.position() + armyBuffer.limit() >= buffer.capacity()) {
/*     */               
/*  96 */               buffer.flip();
/*  97 */               SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */               
/* 100 */               armyCount = 0;
/* 101 */               buffer.clear();
/* 102 */               buffer.putInt(M_MessageType.ARMY_MERGE_COMMANDS.ordinal());
/*     */             } 
/*     */             
/* 105 */             buffer.put(armyBuffer);
/* 106 */             armyCount++;
/*     */             
/* 108 */             armies.remove(0);
/*     */           } 
/*     */         } 
/*     */         
/* 112 */         if (armyCount > 0 && buffer.position() > 0) {
/* 113 */           buffer.flip();
/* 114 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */         } 
/*     */       } 
/* 117 */     } catch (Exception ex) {
/* 118 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeData(MergeUnitsMulti mergeData) {
/*     */     try {
/* 125 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 127 */       buffer.putInt(mergeData.provinceID);
/* 128 */       buffer.putInt(mergeData.keys.size());
/*     */       
/* 130 */       for (int i = 0; i < mergeData.keys.size(); i++) {
/* 131 */         M_Helper.writeStringToBuffer(buffer, mergeData.keys.get(i));
/*     */       }
/*     */       
/* 134 */       buffer.limit(buffer.position());
/* 135 */       buffer.position(0);
/*     */       
/* 137 */       return buffer;
/* 138 */     } catch (Exception ex) {
/* 139 */       CFG.exceptionStack(ex);
/* 140 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands(ByteBuffer buffer) {
/*     */     try {
/* 146 */       while (buffer.hasRemaining()) {
/* 147 */         int provinceID = buffer.getInt();
/* 148 */         int keysSize = buffer.getInt();
/*     */         
/* 150 */         List<String> keys = new ArrayList<>();
/*     */         
/* 152 */         for (int i = 0; i < keysSize; i++) {
/* 153 */           keys.add(M_Helper.readStringFromBuffer(buffer));
/*     */         }
/*     */         
/* 156 */         Game.getProvince(provinceID).mergeUnits(keys, true);
/*     */       } 
/* 158 */     } catch (Exception ex) {
/* 159 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Army\M_Army_Merge.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */