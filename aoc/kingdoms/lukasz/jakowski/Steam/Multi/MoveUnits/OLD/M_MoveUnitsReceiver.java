/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.OLD;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*    */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_MoveUnitsReceiver
/*    */ {
/*    */   public void deserializeArmyMovementData(ByteBuffer buffer) {
/*    */     try {
/* 21 */       MoveUnits movementData = new MoveUnits();
/*    */ 
/*    */       
/* 24 */       int civID = buffer.getInt();
/*    */       
/* 26 */       movementData.key = M_Helper.readStringFromBuffer(buffer);
/* 27 */       movementData.lRoute = M_Helper.readListFromBuffer(buffer);
/* 28 */       movementData.iRouteSize = buffer.getInt();
/* 29 */       movementData.doneMovementProgressWidth = buffer.getFloat();
/* 30 */       movementData.currentMovementProgressWidth = buffer.getFloat();
/* 31 */       movementData.movementProgressOverWidth = buffer.getFloat();
/* 32 */       movementData.inBattle = (buffer.get() == 1);
/* 33 */       movementData.inRetreat = (buffer.get() == 1);
/* 34 */       movementData.iWidth = M_Helper.readListFromBuffer(buffer);
/* 35 */       movementData.lMovingTime = buffer.getLong();
/* 36 */       movementData.fMovingPercentage = buffer.getFloat();
/* 37 */       movementData.lCurrentMovingTime = buffer.getLong();
/* 38 */       movementData.fCurrentMovingPercentage = buffer.getFloat();
/* 39 */       movementData.fSpeed = buffer.getFloat();
/* 40 */       movementData.extraArmyY = buffer.getInt();
/*    */       
/* 42 */       Game.ArmyPos armyPos = Game.findArmy_FullCheck(civID, movementData.key);
/*    */       
/* 44 */       if (armyPos != null) {
/* 45 */         ArmyDivision armyDivision = Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID);
/*    */         
/* 47 */         if (armyDivision == null || 
/* 48 */           Game.getCiv(civID).newMove(movementData.getFromProvinceID(), movementData.getToProvinceLastID(), movementData.key, 0, movementData.inRetreat, true));
/*    */       
/*    */       }
/*    */     
/*    */     }
/* 53 */     catch (Exception ex) {
/* 54 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\MoveUnits\OLD\M_MoveUnitsReceiver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */