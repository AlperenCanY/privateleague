/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class M_ConvertReligion
/*    */ {
/*    */   public static void requestCommand(int provinceID) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(8);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.PROVINCE_CONVERT_RELIGION_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(provinceID);
/*    */       
/* 24 */       buffer.flip();
/*    */       
/* 26 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 34 */       int provinceID = buffer.getInt();
/*    */       
/* 36 */       Game.getProvince(provinceID).addReligionConversion(false);
/* 37 */     } catch (Exception ex) {
/* 38 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 44 */   public static List<Integer> provincesIDs = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 48 */       if (!provincesIDs.isEmpty()) {
/* 49 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 51 */         buffer.putInt(M_MessageType.PROVINCE_CONVERT_RELIGION_COMMANDS.ordinal());
/*    */         
/* 53 */         int entrySize = 4;
/* 54 */         for (int i = provincesIDs.size() - 1; i >= 0; i--) {
/* 55 */           if (buffer.remaining() < entrySize) {
/* 56 */             buffer.flip();
/*    */             
/* 58 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */             
/* 60 */             buffer.clear();
/* 61 */             buffer.putInt(M_MessageType.PROVINCE_CONVERT_RELIGION_COMMANDS.ordinal());
/*    */           } 
/* 63 */           buffer.putInt(((Integer)provincesIDs.get(i)).intValue());
/*    */           
/* 65 */           provincesIDs.remove(i);
/*    */         } 
/*    */ 
/*    */         
/* 69 */         if (buffer.position() > 4) {
/* 70 */           buffer.flip();
/* 71 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */         } 
/*    */       } 
/* 74 */     } catch (Exception ex) {
/* 75 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 81 */       while (buffer.remaining() >= 4) {
/* 82 */         int provinceID = buffer.getInt();
/*    */         
/* 84 */         Game.getProvince(provinceID).addReligionConversion(true);
/*    */       } 
/* 86 */     } catch (Exception ex) {
/* 87 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_ConvertReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */