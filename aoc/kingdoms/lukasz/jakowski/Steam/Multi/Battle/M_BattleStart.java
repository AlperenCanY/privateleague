/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_BattleStart
/*     */ {
/*     */   public static class BattleStarted
/*     */   {
/*     */     public int provinceID;
/*  24 */     public List<M_BattleStart.BattleStarted_ArmyData> armiesAttacking = new ArrayList<>();
/*  25 */     public List<M_BattleStart.BattleStarted_ArmyData> armiesDefending = new ArrayList<>();
/*     */ 
/*     */     
/*     */     public BattleStarted() {}
/*     */ 
/*     */     
/*     */     public BattleStarted(int provinceID, List<ArmyDivision> tAttackingDiv, List<ArmyDivision> tDefendingDiv) {
/*  32 */       this.provinceID = provinceID;
/*     */       int i;
/*  34 */       for (i = 0; i < tAttackingDiv.size(); i++) {
/*  35 */         this.armiesAttacking.add(new M_BattleStart.BattleStarted_ArmyData(((ArmyDivision)tAttackingDiv.get(i)).civID, ((ArmyDivision)tAttackingDiv.get(i)).key));
/*     */       }
/*     */       
/*  38 */       for (i = 0; i < tDefendingDiv.size(); i++) {
/*  39 */         this.armiesDefending.add(new M_BattleStart.BattleStarted_ArmyData(((ArmyDivision)tDefendingDiv.get(i)).civID, ((ArmyDivision)tDefendingDiv.get(i)).key));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class BattleStarted_ArmyData
/*     */   {
/*     */     public int civID;
/*     */     public String key;
/*     */     
/*     */     public BattleStarted_ArmyData() {}
/*     */     
/*     */     public BattleStarted_ArmyData(int civID, String key) {
/*  53 */       this.civID = civID;
/*  54 */       this.key = key;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  60 */   public static List<BattleStarted> battleStartedList = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/*  64 */       if (!battleStartedList.isEmpty()) {
/*  65 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */         
/*  67 */         buffer.putInt(M_MessageType.BATTLE_STARTED_COMMANDS.ordinal());
/*     */         
/*  69 */         int count = 0;
/*     */         
/*     */         try {
/*  72 */           for (int i = 0, iSize = battleStartedList.size(); i < iSize; i++) {
/*     */             
/*  74 */             ByteBuffer dataBuffer = serializeData(battleStartedList.get(0));
/*  75 */             battleStartedList.remove(0);
/*     */             
/*  77 */             if (dataBuffer != null)
/*     */             
/*     */             { 
/*     */               
/*  81 */               if (buffer.position() + dataBuffer.limit() >= buffer.capacity()) {
/*  82 */                 buffer.flip();
/*  83 */                 SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*     */                 
/*  85 */                 count = 0;
/*  86 */                 buffer.clear();
/*  87 */                 buffer.putInt(M_MessageType.BATTLE_STARTED_COMMANDS.ordinal());
/*     */               } 
/*     */               
/*  90 */               buffer.put(dataBuffer);
/*  91 */               count++; } 
/*     */           } 
/*  93 */         } catch (Exception ex) {
/*  94 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/*  97 */         if (count > 0 && buffer.position() > 0) {
/*  98 */           buffer.flip();
/*  99 */           SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*     */         } 
/*     */       } 
/* 102 */     } catch (Exception ex) {
/* 103 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeData(BattleStarted battleStarted) {
/*     */     try {
/* 109 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 111 */       buffer.putInt(battleStarted.provinceID);
/*     */       
/* 113 */       buffer.putInt(battleStarted.armiesAttacking.size()); int i;
/* 114 */       for (i = 0; i < battleStarted.armiesAttacking.size(); i++) {
/* 115 */         buffer.putInt(((BattleStarted_ArmyData)battleStarted.armiesAttacking.get(i)).civID);
/* 116 */         M_Helper.writeStringToBuffer(buffer, ((BattleStarted_ArmyData)battleStarted.armiesAttacking.get(i)).key);
/*     */       } 
/*     */       
/* 119 */       buffer.putInt(battleStarted.armiesDefending.size());
/* 120 */       for (i = 0; i < battleStarted.armiesDefending.size(); i++) {
/* 121 */         buffer.putInt(((BattleStarted_ArmyData)battleStarted.armiesDefending.get(i)).civID);
/* 122 */         M_Helper.writeStringToBuffer(buffer, ((BattleStarted_ArmyData)battleStarted.armiesDefending.get(i)).key);
/*     */       } 
/*     */       
/* 125 */       buffer.limit(buffer.position());
/* 126 */       buffer.position(0);
/*     */       
/* 128 */       return buffer;
/* 129 */     } catch (Exception ex) {
/* 130 */       CFG.exceptionStack(ex);
/* 131 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 137 */   public static List<ByteBuffer> battleCommands_Buffer = Collections.synchronizedList(new ArrayList<>());
/*     */ 
/*     */   
/*     */   public static void readCommands_All(ByteBuffer buffer) {
/* 141 */     ByteBuffer copiedBuffer = ByteBuffer.allocate(buffer.capacity());
/*     */     
/* 143 */     buffer.rewind();
/* 144 */     copiedBuffer.put(buffer);
/* 145 */     copiedBuffer.flip();
/*     */     
/* 147 */     battleCommands_Buffer.add(copiedBuffer);
/*     */   }
/*     */   
/*     */   public static void readCommands_All_List() {
/*     */     try {
/* 152 */       for (int i = 0, iSize = battleCommands_Buffer.size(); i < iSize; i++) {
/* 153 */         readCommands_All_List(battleCommands_Buffer.get(0));
/* 154 */         battleCommands_Buffer.remove(0);
/*     */       } 
/* 156 */     } catch (Exception ex) {
/* 157 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands_All_List(ByteBuffer buffer) {
/*     */     try {
/* 163 */       if (buffer.position() <= 0) {
/* 164 */         int i = buffer.getInt();
/*     */       }
/*     */       
/* 167 */       while (buffer.remaining() >= 16) {
/* 168 */         BattleStarted battleStarted = new BattleStarted();
/*     */         
/* 170 */         battleStarted.provinceID = buffer.getInt();
/*     */         
/* 172 */         int attackingSize = buffer.getInt();
/* 173 */         for (int i = 0; i < attackingSize; i++) {
/* 174 */           int civID = buffer.getInt();
/* 175 */           String key = M_Helper.readStringFromBuffer(buffer);
/*     */           
/* 177 */           battleStarted.armiesAttacking.add(new BattleStarted_ArmyData(civID, key));
/*     */         } 
/*     */ 
/*     */         
/* 181 */         int defendingSize = buffer.getInt();
/* 182 */         for (int j = 0; j < defendingSize; j++) {
/* 183 */           int civID = buffer.getInt();
/* 184 */           String key = M_Helper.readStringFromBuffer(buffer);
/*     */           
/* 186 */           battleStarted.armiesDefending.add(new BattleStarted_ArmyData(civID, key));
/*     */         } 
/*     */         
/* 189 */         Game.getProvince(battleStarted.provinceID).startBattle(true, battleStarted);
/*     */       } 
/* 191 */     } catch (Exception ex) {
/* 192 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Battle\M_BattleStart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */