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
/*    */ public class M_Infrastructure
/*    */ {
/*    */   public static void requestCommand(int provinceID, int civPaying) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.PROVINCE_INC_INFRASTRUCTURE_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(provinceID);
/* 23 */       buffer.putInt(civPaying);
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
/* 35 */       int provinceID = buffer.getInt();
/* 36 */       int civPaying = buffer.getInt();
/*    */       
/* 38 */       Game.getProvince(provinceID).addDevelopInfrastructure(civPaying, false);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 46 */   public static List<M_ProvinceInvestData> provinceInvests = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 50 */       if (!provinceInvests.isEmpty()) {
/* 51 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 53 */         buffer.putInt(M_MessageType.PROVINCE_INC_INFRASTRUCTURE_COMMANDS.ordinal());
/*    */         
/* 55 */         int entrySize = 8;
/* 56 */         for (int i = provinceInvests.size() - 1; i >= 0; i--) {
/* 57 */           if (buffer.remaining() < entrySize) {
/* 58 */             buffer.flip();
/*    */             
/* 60 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */             
/* 62 */             buffer.clear();
/* 63 */             buffer.putInt(M_MessageType.PROVINCE_INC_INFRASTRUCTURE_COMMANDS.ordinal());
/*    */           } 
/* 65 */           buffer.putInt(((M_ProvinceInvestData)provinceInvests.get(i)).provinceID);
/*    */ 
/*    */           
/* 68 */           provinceInvests.remove(i);
/*    */         } 
/*    */ 
/*    */         
/* 72 */         if (buffer.position() > 4) {
/* 73 */           buffer.flip();
/* 74 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */         } 
/*    */       } 
/* 77 */     } catch (Exception ex) {
/* 78 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 84 */       while (buffer.remaining() >= 4) {
/* 85 */         int provinceID = buffer.getInt();
/*    */ 
/*    */         
/* 88 */         Game.getProvince(provinceID).addDevelopInfrastructure(Game.getProvince(provinceID).getCivID(), true);
/*    */       } 
/* 90 */     } catch (Exception ex) {
/* 91 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_Infrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */