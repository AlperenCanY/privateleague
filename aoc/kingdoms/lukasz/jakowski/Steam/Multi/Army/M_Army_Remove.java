/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_Army_Remove
/*    */ {
/*    */   public static void serializeData(int civID, int provinceID, String key) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.ARMY_REMOVE.ordinal());
/*    */       
/* 20 */       buffer.putInt(civID);
/* 21 */       buffer.putInt(provinceID);
/* 22 */       M_Helper.writeStringToBuffer(buffer, key);
/*    */       
/* 24 */       buffer.flip();
/* 25 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static void readData(ByteBuffer buffer) {
/*    */     try {
/* 34 */       int civID = buffer.getInt();
/* 35 */       int provinceID = buffer.getInt();
/*    */       
/* 37 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/*    */       
/* 39 */       Game.ArmyPos armyPos = Game.findArmy_FullCheck(civID, armyKey);
/*    */       
/* 41 */       if (armyPos != null) {
/* 42 */         Game.getProvince(armyPos.iProvinceID).removeArmy(armyKey, civID);
/*    */         
/* 44 */         Game.getProvince(armyPos.iProvinceID).updateDrawArmy();
/* 45 */         Game.getProvince(armyPos.iProvinceID).updateArmyPosY();
/*    */         
/* 47 */         if (provinceID != armyPos.iProvinceID) {
/* 48 */           Game.getProvince(provinceID).removeArmy(armyKey, civID);
/*    */           
/* 50 */           Game.getProvince(provinceID).updateDrawArmy();
/* 51 */           Game.getProvince(provinceID).updateArmyPosY();
/*    */         } 
/*    */       } 
/* 54 */     } catch (Exception e) {
/* 55 */       CFG.exceptionStack(e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Army\M_Army_Remove.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */