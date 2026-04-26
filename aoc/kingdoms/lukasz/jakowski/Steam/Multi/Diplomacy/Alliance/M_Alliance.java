/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_Alliance
/*    */ {
/*    */   public static void requestCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 20 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 22 */       buffer.putInt(M_MessageType.DIPLOMACY_ALLIANCE_REQUEST.ordinal());
/*    */       
/* 24 */       buffer.putInt(fromCivID);
/* 25 */       buffer.putInt(toCivID);
/*    */       
/* 27 */       buffer.flip();
/*    */       
/* 29 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 30 */     } catch (Exception ex) {
/* 31 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 37 */       int fromCivID = buffer.getInt();
/* 38 */       int toCivID = buffer.getInt();
/*    */       
/* 40 */       DiplomacyManager.offerAlliance(fromCivID, toCivID, false);
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 48 */   public static List<M_DiplomacyData> data = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 52 */       if (!data.isEmpty()) {
/* 53 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 55 */         buffer.putInt(M_MessageType.DIPLOMACY_ALLIANCE_COMMANDS.ordinal());
/*    */         
/* 57 */         int entrySize = 12;
/* 58 */         for (int i = data.size() - 1; i >= 0; i--) {
/* 59 */           if (buffer.remaining() < entrySize) {
/* 60 */             buffer.flip();
/*    */             
/* 62 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */             
/* 64 */             buffer.clear();
/* 65 */             buffer.putInt(M_MessageType.DIPLOMACY_ALLIANCE_COMMANDS.ordinal());
/*    */           } 
/* 67 */           buffer.putInt(((M_DiplomacyData)data.get(i)).fromCivID);
/* 68 */           buffer.putInt(((M_DiplomacyData)data.get(i)).toCivID);
/* 69 */           buffer.putInt(((M_DiplomacyData)data.get(i)).turnID);
/*    */           
/* 71 */           data.remove(i);
/*    */         } 
/*    */ 
/*    */         
/* 75 */         if (buffer.position() > 4) {
/* 76 */           buffer.flip();
/* 77 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */         } 
/*    */       } 
/* 80 */     } catch (Exception ex) {
/* 81 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 87 */       while (buffer.remaining() >= 12) {
/* 88 */         int fromCivID = buffer.getInt();
/* 89 */         int toCivID = buffer.getInt();
/* 90 */         int turnID = buffer.getInt();
/*    */         
/* 92 */         DiplomacyManager.addAlliance(fromCivID, toCivID, turnID, true);
/*    */       } 
/* 94 */     } catch (Exception ex) {
/* 95 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\Alliance\M_Alliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */