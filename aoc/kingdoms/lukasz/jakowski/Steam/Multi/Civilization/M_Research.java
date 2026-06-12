/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_Research
/*     */ {
/*     */   private static boolean isValidResearchCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  20 */       return (paramInt1 > 0 && paramInt1 < Game.getCivsSize() && paramInt2 >= 0 && paramInt2 < TechnologyTree.iTechnologySize);
/*  21 */     } catch (Exception exception) {
/*  22 */       CFG.exceptionStack(exception);
/*  23 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void requestCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  29 */       if (!isValidResearchCommand(paramInt1, paramInt2)) {
/*     */         return;
/*     */       }
/*  32 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*     */       
/*  34 */       byteBuffer.putInt(M_MessageType.RESEARCH_CHOOSE_TECHNOLOGY_REQUEST.ordinal());
/*     */       
/*  36 */       byteBuffer.putInt(paramInt1);
/*  37 */       byteBuffer.putInt(paramInt2);
/*     */       
/*  39 */       byteBuffer.flip();
/*     */       
/*  41 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  42 */     } catch (Exception exception) {
/*  43 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  49 */       if (paramByteBuffer.remaining() < 8) {
/*     */         return;
/*     */       }
/*  52 */       int i = paramByteBuffer.getInt();
/*  53 */       int j = paramByteBuffer.getInt();
/*     */       
/*  55 */       if (!isValidResearchCommand(i, j)) {
/*     */         return;
/*     */       }
/*  58 */       Game.getCiv(i).setActiveTechResearch(j, true);
/*  59 */     } catch (Exception exception) {
/*  60 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void sendCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  68 */       if (!isValidResearchCommand(paramInt1, paramInt2)) {
/*     */         return;
/*     */       }
/*  71 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*     */       
/*  73 */       byteBuffer.putInt(M_MessageType.RESEARCH_CHOOSE_TECHNOLOGY_COMMAND.ordinal());
/*     */       
/*  75 */       byteBuffer.putInt(paramInt1);
/*  76 */       byteBuffer.putInt(paramInt2);
/*     */       
/*  78 */       byteBuffer.flip();
/*     */       
/*  80 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*  81 */     } catch (Exception exception) {
/*  82 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  88 */       if (paramByteBuffer.remaining() < 8) {
/*     */         return;
/*     */       }
/*  91 */       int i = paramByteBuffer.getInt();
/*  92 */       int j = paramByteBuffer.getInt();
/*     */       
/*  94 */       if (!isValidResearchCommand(i, j)) {
/*     */         return;
/*     */       }
/*  97 */       Game.getCiv(i).setActiveTechResearch(j, true);
/*  98 */     } catch (Exception exception) {
/*  99 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class TechData
/*     */   {
/*     */     public int civID;
/*     */     public int id;
/*     */     
/*     */     public TechData(int param1Int1, int param1Int2) {
/* 110 */       this.civID = param1Int1;
/* 111 */       this.id = param1Int2;
/*     */     }
/*     */   }
/*     */   
/* 115 */   public static List<TechData> unlockData = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommand_All() {
/*     */     try {
/* 119 */       if (!unlockData.isEmpty()) {
/* 120 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*     */         
/* 122 */         byteBuffer.putInt(M_MessageType.TECHNOLOGY_UNLOCK_COMMAND.ordinal());
/*     */         
/* 124 */         byte b1 = 8; byte b2; int i;
/* 125 */         for (b2 = 0, i = unlockData.size(); b2 < i; b2++) {
/* 126 */           if (byteBuffer.remaining() < b1) {
/* 127 */             byteBuffer.flip();
/*     */             
/* 129 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*     */             
/* 131 */             byteBuffer.clear();
/* 132 */             byteBuffer.putInt(M_MessageType.TECHNOLOGY_UNLOCK_COMMAND.ordinal());
/*     */           } 
/* 134 */           byteBuffer.putInt(((TechData)unlockData.get(0)).civID);
/* 135 */           byteBuffer.putInt(((TechData)unlockData.get(0)).id);
/*     */           
/* 137 */           unlockData.remove(0);
/*     */         } 
/*     */ 
/*     */         
/* 141 */         if (byteBuffer.position() > 4) {
/* 142 */           byteBuffer.flip();
/* 143 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*     */         } 
/*     */       } 
/* 146 */     } catch (Exception exception) {
/* 147 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommandAll(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 153 */       while (paramByteBuffer.remaining() >= 8) {
/* 154 */         int i = paramByteBuffer.getInt();
/* 155 */         int j = paramByteBuffer.getInt();
/*     */         
/* 157 */         if (!isValidResearchCommand(i, j)) {
/*     */           continue;
/*     */         }
/* 160 */         Game.getCiv(i).addTechnology(j, false, true);
/*     */       } 
/* 162 */     } catch (Exception exception) {
/* 163 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_Research.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */