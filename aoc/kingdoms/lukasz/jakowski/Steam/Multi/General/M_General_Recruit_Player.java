/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.General;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGeneralsPool;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_General_Recruit_Player
/*    */ {
/*    */   public static void serializeCommand(int civID, int provinceID, String armyKey, ArmyGeneral armyGeneral, boolean assignGeneral) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.RECRUIT_GENERAL_COMMAND_PLAYER.ordinal());
/*    */       
/* 22 */       buffer.putInt(civID);
/* 23 */       buffer.putInt(provinceID);
/*    */       
/* 25 */       M_Helper.putBoolean(buffer, assignGeneral);
/*    */       
/* 27 */       M_Helper.writeStringToBuffer(buffer, armyKey);
/*    */       
/* 29 */       M_Helper.writeStringToBuffer(buffer, armyGeneral.key);
/* 30 */       buffer.putInt(armyGeneral.c);
/* 31 */       M_Helper.writeStringToBuffer(buffer, armyGeneral.n);
/* 32 */       buffer.putInt(armyGeneral.y);
/* 33 */       buffer.putInt(armyGeneral.m);
/* 34 */       buffer.putInt(armyGeneral.d);
/* 35 */       buffer.putInt(armyGeneral.g);
/* 36 */       M_Helper.writeStringToBuffer(buffer, armyGeneral.sI);
/* 37 */       buffer.putInt(armyGeneral.at);
/* 38 */       buffer.putInt(armyGeneral.df);
/* 39 */       buffer.putInt(armyGeneral.e);
/*    */       
/* 41 */       buffer.flip();
/* 42 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 43 */     } catch (Exception ex) {
/* 44 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommands(ByteBuffer buffer) {
/*    */     try {
/* 50 */       int civID = buffer.getInt();
/* 51 */       int provinceID = buffer.getInt();
/*    */       
/* 53 */       boolean assignGeneral = M_Helper.readBoolean(buffer);
/*    */       
/* 55 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/*    */       
/* 57 */       ArmyGeneral general = new ArmyGeneral();
/* 58 */       general.key = M_Helper.readStringFromBuffer(buffer);
/* 59 */       general.c = buffer.getInt();
/* 60 */       general.n = M_Helper.readStringFromBuffer(buffer);
/* 61 */       general.y = buffer.getInt();
/* 62 */       general.m = buffer.getInt();
/* 63 */       general.d = buffer.getInt();
/* 64 */       general.g = buffer.getInt();
/* 65 */       general.sI = M_Helper.readStringFromBuffer(buffer);
/* 66 */       general.at = buffer.getInt();
/* 67 */       general.df = buffer.getInt();
/* 68 */       general.e = buffer.getInt();
/*    */       
/* 70 */       CivilizationGeneralsPool.recruitGeneralID_Multi(civID, provinceID, armyKey, general, assignGeneral);
/* 71 */     } catch (Exception ex) {
/* 72 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\General\M_General_Recruit_Player.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */