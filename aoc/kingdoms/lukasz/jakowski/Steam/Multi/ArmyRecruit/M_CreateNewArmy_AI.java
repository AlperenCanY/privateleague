/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_CreateNewArmy;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_CreateNewArmy_Task;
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
/*     */ 
/*     */ public class M_CreateNewArmy_AI
/*     */ {
/*  21 */   public static List<Integer> aiCreateNewArmyTasks_CivID = Collections.synchronizedList(new ArrayList<>());
/*  22 */   public static List<AI_CreateNewArmy_Task> aiCreateNewArmyTasks = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/*  26 */       if (!aiCreateNewArmyTasks.isEmpty()) {
/*  27 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */         
/*  30 */         buffer.putInt(M_MessageType.AI_CREATE_NEW_ARMY_COMMAND.ordinal());
/*     */         
/*  32 */         int armyCount = 0;
/*     */         
/*  34 */         for (int i = 0, iSize = aiCreateNewArmyTasks.size(); i < iSize; i++) {
/*     */           
/*  36 */           ByteBuffer objBuffer = serializeArmyRecruit(((Integer)aiCreateNewArmyTasks_CivID.get(0)).intValue(), aiCreateNewArmyTasks.get(0));
/*     */           
/*  38 */           if (objBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  43 */             if (buffer.position() + objBuffer.limit() >= buffer.capacity()) {
/*     */               
/*  45 */               buffer.flip();
/*  46 */               SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */               
/*  49 */               armyCount = 0;
/*  50 */               buffer.clear();
/*  51 */               buffer.putInt(M_MessageType.AI_CREATE_NEW_ARMY_COMMAND.ordinal());
/*     */             } 
/*     */             
/*  54 */             buffer.put(objBuffer);
/*  55 */             armyCount++;
/*     */             
/*  57 */             aiCreateNewArmyTasks.remove(0);
/*  58 */             aiCreateNewArmyTasks_CivID.remove(0);
/*     */           } 
/*     */         } 
/*     */         
/*  62 */         if (armyCount > 0 && buffer.position() > 0) {
/*  63 */           buffer.flip();
/*  64 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */         } 
/*     */       } 
/*  67 */     } catch (Exception ex) {
/*  68 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeArmyRecruit(int civID, AI_CreateNewArmy_Task createNewArmyTask) {
/*     */     try {
/*  74 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  76 */       buffer.putInt(civID);
/*  77 */       buffer.putInt(createNewArmyTask.t);
/*  78 */       M_Helper.writeStringToBuffer(buffer, createNewArmyTask.key);
/*     */       
/*  80 */       buffer.putInt(createNewArmyTask.cre.size());
/*  81 */       for (int i = 0; i < createNewArmyTask.cre.size(); i++) {
/*  82 */         buffer.putInt(((AI_CreateNewArmy)createNewArmyTask.cre.get(i)).u);
/*  83 */         buffer.putInt(((AI_CreateNewArmy)createNewArmyTask.cre.get(i)).a);
/*  84 */         buffer.putInt(((AI_CreateNewArmy)createNewArmyTask.cre.get(i)).n);
/*     */       } 
/*     */       
/*  87 */       buffer.limit(buffer.position());
/*  88 */       buffer.position(0);
/*     */       
/*  90 */       return buffer;
/*  91 */     } catch (Exception ex) {
/*  92 */       CFG.exceptionStack(ex);
/*  93 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands(ByteBuffer buffer) {
/*  98 */     while (buffer.hasRemaining()) {
/*  99 */       int civID = buffer.getInt();
/* 100 */       int t = buffer.getInt();
/* 101 */       String key = M_Helper.readStringFromBuffer(buffer);
/*     */       
/* 103 */       List<AI_CreateNewArmy> list = new ArrayList<>();
/*     */       
/* 105 */       int listSize = buffer.getInt();
/*     */       
/* 107 */       for (int i = 0; i < listSize; i++) {
/* 108 */         int u = buffer.getInt();
/* 109 */         int a = buffer.getInt();
/* 110 */         int n = buffer.getInt();
/*     */         
/* 112 */         AI_CreateNewArmy aiCreateNewArmy = new AI_CreateNewArmy(u, a, n);
/* 113 */         list.add(aiCreateNewArmy);
/*     */       } 
/*     */       
/* 116 */       (Game.getCiv(civID)).aiCivCreateNewArmy.cNA.add(new AI_CreateNewArmy_Task(key, list, t));
/* 117 */       (Game.getCiv(civID)).aiCivCreateNewArmy.runCreateNewArmy_Task(civID, (Game.getCiv(civID)).aiCivCreateNewArmy.cNA.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ArmyRecruit\M_CreateNewArmy_AI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */