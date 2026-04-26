/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_MoveUnits_Command_2
/*     */ {
/*     */   public static class MoveUnitsCommand
/*     */   {
/*     */     public int civID;
/*     */     public int turnID;
/*     */     public String key;
/*     */     public int fromProvinceID;
/*     */     public int toProvinceID;
/*     */     public boolean inRetreat;
/*  28 */     public int iRouteSize = 0;
/*  29 */     public List<Integer> lRoute = new ArrayList<>();
/*     */     
/*  31 */     public float doneMovementProgressWidth = 0.0F;
/*  32 */     public float currentMovementProgressWidth = 0.0F;
/*  33 */     public float movementProgressOverWidth = 0.0F;
/*     */     
/*  35 */     public float fSpeed = 0.0F;
/*     */ 
/*     */     
/*     */     public MoveUnitsCommand() {}
/*     */ 
/*     */     
/*     */     public MoveUnitsCommand(int civID, MoveUnits moveUnits) {
/*  42 */       this.civID = civID;
/*  43 */       this.turnID = moveUnits.turnID;
/*  44 */       this.key = moveUnits.key;
/*  45 */       this.fromProvinceID = moveUnits.getFromProvinceID();
/*  46 */       this.toProvinceID = moveUnits.getToProvinceLastID();
/*  47 */       this.inRetreat = moveUnits.inRetreat;
/*     */       
/*  49 */       this.lRoute = moveUnits.lRoute;
/*  50 */       this.iRouteSize = this.lRoute.size();
/*     */       
/*  52 */       this.doneMovementProgressWidth = moveUnits.doneMovementProgressWidth;
/*  53 */       this.currentMovementProgressWidth = moveUnits.currentMovementProgressWidth;
/*  54 */       this.movementProgressOverWidth = moveUnits.movementProgressOverWidth;
/*  55 */       this.fSpeed = moveUnits.fSpeed;
/*     */     }
/*     */   }
/*     */   
/*  59 */   public static List<MoveUnitsCommand> moveUnitsCommands = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeMoveUnitsCommands_All() {
/*     */     try {
/*  63 */       if (!moveUnitsCommands.isEmpty()) {
/*  64 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */         
/*  66 */         buffer.putInt(M_MessageType.MOVE_UNITS_COMMANDS.ordinal());
/*     */         
/*  68 */         int count = 0;
/*     */         
/*     */         try {
/*  71 */           for (int i = 0, iSize = moveUnitsCommands.size(); i < iSize; i++) {
/*     */             
/*  73 */             ByteBuffer dataBuffer = serializeData(moveUnitsCommands.get(0));
/*  74 */             moveUnitsCommands.remove(0);
/*     */             
/*  76 */             if (dataBuffer != null)
/*     */             
/*     */             { 
/*     */ 
/*     */               
/*  81 */               if (buffer.position() + dataBuffer.limit() >= buffer.capacity()) {
/*     */                 
/*  83 */                 buffer.flip();
/*  84 */                 SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*     */ 
/*     */                 
/*  87 */                 count = 0;
/*  88 */                 buffer.clear();
/*  89 */                 buffer.putInt(M_MessageType.MOVE_UNITS_COMMANDS.ordinal());
/*     */               } 
/*     */               
/*  92 */               buffer.put(dataBuffer);
/*  93 */               count++; } 
/*     */           } 
/*  95 */         } catch (Exception ex) {
/*  96 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */ 
/*     */         
/* 100 */         if (count > 0 && buffer.position() > 0) {
/* 101 */           buffer.flip();
/* 102 */           SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*     */         } 
/*     */       } 
/* 105 */     } catch (Exception ex) {
/* 106 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeData(MoveUnitsCommand moveUnitsCommand) {
/*     */     try {
/* 112 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */ 
/*     */ 
/*     */       
/* 116 */       buffer.putInt(moveUnitsCommand.civID);
/* 117 */       buffer.putInt(moveUnitsCommand.turnID);
/* 118 */       M_Helper.writeStringToBuffer(buffer, moveUnitsCommand.key);
/* 119 */       buffer.putInt(moveUnitsCommand.fromProvinceID);
/* 120 */       buffer.putInt(moveUnitsCommand.toProvinceID);
/* 121 */       M_Helper.putBoolean(buffer, moveUnitsCommand.inRetreat);
/*     */       
/* 123 */       buffer.putInt(moveUnitsCommand.lRoute.size());
/*     */       
/* 125 */       for (int i = 0; i < moveUnitsCommand.lRoute.size(); i++) {
/* 126 */         buffer.putInt(((Integer)moveUnitsCommand.lRoute.get(i)).intValue());
/*     */       }
/*     */       
/* 129 */       buffer.putFloat(moveUnitsCommand.doneMovementProgressWidth);
/* 130 */       buffer.putFloat(moveUnitsCommand.currentMovementProgressWidth);
/* 131 */       buffer.putFloat(moveUnitsCommand.movementProgressOverWidth);
/*     */       
/* 133 */       buffer.putFloat(moveUnitsCommand.fSpeed);
/*     */       
/* 135 */       buffer.limit(buffer.position());
/* 136 */       buffer.position(0);
/*     */       
/* 138 */       return buffer;
/* 139 */     } catch (Exception ex) {
/* 140 */       CFG.exceptionStack(ex);
/* 141 */       return null;
/*     */     } 
/*     */   }
/*     */   
/* 145 */   public static List<ByteBuffer> moveUnitsCommands_Buffer = Collections.synchronizedList(new ArrayList<>());
/*     */ 
/*     */   
/*     */   public static void readMoveUnitsCommands_All(ByteBuffer buffer) {
/* 149 */     ByteBuffer copiedBuffer = ByteBuffer.allocate(buffer.capacity());
/*     */     
/* 151 */     buffer.rewind();
/* 152 */     copiedBuffer.put(buffer);
/* 153 */     copiedBuffer.flip();
/*     */     
/* 155 */     moveUnitsCommands_Buffer.add(copiedBuffer);
/*     */   }
/*     */   
/*     */   public static void readMoveUnitsCommands_All_List() {
/*     */     try {
/* 160 */       for (int i = 0, iSize = moveUnitsCommands_Buffer.size(); i < iSize; i++) {
/* 161 */         readMoveUnitsCommands_All_List(moveUnitsCommands_Buffer.get(0));
/* 162 */         moveUnitsCommands_Buffer.remove(0);
/*     */       } 
/* 164 */     } catch (Exception ex) {
/* 165 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readMoveUnitsCommands_All_List(ByteBuffer buffer) {
/*     */     try {
/* 171 */       if (buffer.position() <= 0) {
/* 172 */         int i = buffer.getInt();
/*     */       }
/*     */       
/* 175 */       while (buffer.remaining() >= 20) {
/* 176 */         MoveUnitsCommand moveUnitsCommand = new MoveUnitsCommand();
/*     */         
/* 178 */         moveUnitsCommand.civID = buffer.getInt();
/* 179 */         moveUnitsCommand.turnID = buffer.getInt();
/* 180 */         moveUnitsCommand.key = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 182 */         moveUnitsCommand.fromProvinceID = buffer.getInt();
/* 183 */         moveUnitsCommand.toProvinceID = buffer.getInt();
/*     */         
/* 185 */         moveUnitsCommand.inRetreat = M_Helper.readBoolean(buffer);
/*     */         
/* 187 */         moveUnitsCommand.iRouteSize = buffer.getInt();
/* 188 */         moveUnitsCommand.lRoute = new ArrayList<>();
/*     */         
/* 190 */         for (int i = 0; i < moveUnitsCommand.iRouteSize; i++) {
/* 191 */           moveUnitsCommand.lRoute.add(Integer.valueOf(buffer.getInt()));
/*     */         }
/*     */         
/* 194 */         moveUnitsCommand.doneMovementProgressWidth = buffer.getFloat();
/* 195 */         moveUnitsCommand.currentMovementProgressWidth = buffer.getFloat();
/* 196 */         moveUnitsCommand.movementProgressOverWidth = buffer.getFloat();
/* 197 */         moveUnitsCommand.fSpeed = buffer.getFloat();
/*     */         
/* 199 */         if (moveUnitsCommand.civID > 0) {
/* 200 */           Game.getCiv(moveUnitsCommand.civID).addMove(moveUnitsCommand);
/*     */           continue;
/*     */         } 
/* 203 */         Game.revolutionMoveUnits.addMove(moveUnitsCommand);
/*     */       }
/*     */     
/* 206 */     } catch (Exception ex) {
/* 207 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeMoveUnits_Request(int civID, MoveUnits moveUnits) {
/*     */     try {
/* 215 */       if (moveUnits.inRetreat) {
/*     */         return;
/*     */       }
/*     */       
/* 219 */       if (civID != Game.player.iCivID) {
/*     */         return;
/*     */       }
/*     */       
/* 223 */       ByteBuffer buffer = ByteBuffer.allocateDirect(512);
/*     */       
/* 225 */       buffer.putInt(M_MessageType.MOVE_UNITS_REQUEST.ordinal());
/* 226 */       buffer.putInt(civID);
/* 227 */       M_Helper.writeStringToBuffer(buffer, moveUnits.key);
/* 228 */       buffer.putInt(moveUnits.getFromProvinceID());
/* 229 */       buffer.putInt(moveUnits.getToProvinceLastID());
/*     */ 
/*     */ 
/*     */       
/* 233 */       buffer.flip();
/*     */       
/* 235 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 236 */     } catch (Exception ex) {
/* 237 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readMoveUnits_Request(ByteBuffer buffer) {
/*     */     try {
/* 243 */       int civID = buffer.getInt();
/* 244 */       String key = M_Helper.readStringFromBuffer(buffer);
/*     */       
/* 246 */       int fromProvinceID = buffer.getInt();
/* 247 */       int toProvinceID = buffer.getInt();
/*     */ 
/*     */ 
/*     */       
/* 251 */       Game.ArmyPos armyPos = Game.findArmy_FullCheck(civID, key);
/*     */       
/* 253 */       if (armyPos == null) {
/* 254 */         CFG.LOG("readMoveUnits_Request: armyPos: NULL !!! !!!: " + Game.getCiv(civID).getCivName() + ", " + key);
/* 255 */         CFG.LOG("readMoveUnits_Request: armyPos: NULL !!! !!!: " + Game.getCiv(civID).getCivName() + ", " + key);
/*     */         
/* 257 */         M_Army_Remove.serializeData(civID, fromProvinceID, key);
/*     */         return;
/*     */       } 
/* 260 */       if (armyPos.iProvinceID != fromProvinceID) {
/* 261 */         fromProvinceID = armyPos.iProvinceID;
/*     */       }
/*     */       
/* 264 */       Game.getCiv(civID).newMove(fromProvinceID, toProvinceID, key, 0, false);
/* 265 */     } catch (Exception ex) {
/* 266 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\MoveUnits\M_MoveUnits_Command_2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */