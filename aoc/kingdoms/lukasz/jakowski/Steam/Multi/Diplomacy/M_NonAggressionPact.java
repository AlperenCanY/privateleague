/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ public class M_NonAggressionPact {
/*    */   public static void requestCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.DIPLOMACY_NON_AGGRESSION_PACT_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(fromCivID);
/* 23 */       buffer.putInt(toCivID);
/*    */       
/* 25 */       buffer.flip();
/*    */       
/* 27 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 35 */       int fromCivID = buffer.getInt();
/* 36 */       int toCivID = buffer.getInt();
/*    */       
/* 38 */       DiplomacyManager.offerNonAggressionPact(fromCivID, toCivID, false);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/* 45 */   public static List<M_DiplomacyData> data = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 49 */       if (!data.isEmpty()) {
/* 50 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 52 */         buffer.putInt(M_MessageType.DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS.ordinal());
/*    */         
/* 54 */         int entrySize = 12;
/* 55 */         for (int i = data.size() - 1; i >= 0; i--) {
/* 56 */           if (buffer.remaining() < entrySize) {
/* 57 */             buffer.flip();
/*    */             
/* 59 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */             
/* 61 */             buffer.clear();
/* 62 */             buffer.putInt(M_MessageType.DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS.ordinal());
/*    */           } 
/* 64 */           buffer.putInt(((M_DiplomacyData)data.get(i)).fromCivID);
/* 65 */           buffer.putInt(((M_DiplomacyData)data.get(i)).toCivID);
/* 66 */           buffer.putInt(((M_DiplomacyData)data.get(i)).turnID);
/*    */           
/* 68 */           data.remove(i);
/*    */         } 
/*    */         
/* 71 */         if (buffer.position() > 4) {
/* 72 */           buffer.flip();
/* 73 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */         } 
/*    */       } 
/* 76 */     } catch (Exception ex) {
/* 77 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 83 */       while (buffer.remaining() >= 12) {
/* 84 */         int fromCivID = buffer.getInt();
/* 85 */         int toCivID = buffer.getInt();
/* 86 */         int turnID = buffer.getInt();
/*    */         
/* 88 */         DiplomacyManager.addNonAggressionPact(fromCivID, toCivID, turnID, true);
/*    */       } 
/* 90 */     } catch (Exception ex) {
/* 91 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }
