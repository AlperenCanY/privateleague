/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.OLD;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_MoveUnits
/*    */ {
/*    */   public ByteBuffer serializeArmyMovementData(int civID, MoveUnits moveUnits) {
/* 16 */     int bufferSize = calculateBufferSize(moveUnits);
/* 17 */     ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);
/*    */     
/* 19 */     buffer.putInt(M_MessageType.MOVE_UNITS.ordinal());
/* 20 */     buffer.putInt(civID);
/* 21 */     M_Helper.writeStringToBuffer(buffer, moveUnits.key);
/* 22 */     M_Helper.writeListToBuffer(buffer, moveUnits.lRoute);
/* 23 */     buffer.putInt(moveUnits.iRouteSize);
/* 24 */     buffer.putFloat(moveUnits.doneMovementProgressWidth);
/* 25 */     buffer.putFloat(moveUnits.currentMovementProgressWidth);
/* 26 */     buffer.putFloat(moveUnits.movementProgressOverWidth);
/* 27 */     buffer.put((byte)(moveUnits.inBattle ? 1 : 0));
/* 28 */     buffer.put((byte)(moveUnits.inRetreat ? 1 : 0));
/* 29 */     M_Helper.writeListToBuffer(buffer, moveUnits.iWidth);
/* 30 */     buffer.putLong(moveUnits.lMovingTime);
/* 31 */     buffer.putFloat(moveUnits.fMovingPercentage);
/* 32 */     buffer.putLong(moveUnits.lCurrentMovingTime);
/* 33 */     buffer.putFloat(moveUnits.fCurrentMovingPercentage);
/* 34 */     buffer.putFloat(moveUnits.fSpeed);
/* 35 */     buffer.putInt(moveUnits.extraArmyY);
/*    */     
/* 37 */     CFG.LOG("Buffer position after writing: " + buffer.position() + ", expected: " + bufferSize);
/*    */     
/* 39 */     buffer.flip();
/* 40 */     CFG.LOG("serializeArmyMovementData: END");
/* 41 */     return buffer;
/*    */   }
/*    */ 
/*    */   
/*    */   private int calculateBufferSize(MoveUnits moveUnits) {
/* 46 */     int size = 0;
/* 47 */     size += 4;
/* 48 */     size += 4;
/*    */ 
/*    */     
/* 51 */     size += 4;
/* 52 */     size += (moveUnits.key.getBytes(StandardCharsets.UTF_8)).length;
/*    */ 
/*    */     
/* 55 */     size += 4;
/* 56 */     size += moveUnits.lRoute.size() * 4;
/*    */ 
/*    */     
/* 59 */     size += 4;
/* 60 */     size += 12;
/* 61 */     size++;
/* 62 */     size++;
/*    */ 
/*    */     
/* 65 */     size += 4;
/* 66 */     size += moveUnits.iWidth.size() * 4;
/*    */     
/* 68 */     size += 16;
/* 69 */     size += 12;
/* 70 */     size += 4;
/*    */     
/* 72 */     return size;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\MoveUnits\OLD\M_MoveUnits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */