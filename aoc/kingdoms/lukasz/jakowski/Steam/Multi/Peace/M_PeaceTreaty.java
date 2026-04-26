/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ public class M_PeaceTreaty
/*     */ {
/*     */   public static void serializeCommand(PeaceTreaty peaceTreaty, boolean byPlayer, boolean isRequest) {
/*     */     try {
/*  18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */       
/*  20 */       if (isRequest) {
/*  21 */         buffer.putInt(M_MessageType.PEACE_TREATY_REQUEST.ordinal());
/*     */       } else {
/*     */         
/*  24 */         buffer.putInt(M_MessageType.PEACE_TREATY_COMMAND.ordinal());
/*     */       } 
/*     */       
/*  27 */       M_Helper.putBoolean(buffer, byPlayer);
/*     */       
/*  29 */       buffer.putInt(peaceTreaty.iCivID);
/*  30 */       buffer.putInt(peaceTreaty.iCivID2);
/*     */       
/*  32 */       buffer.putFloat(peaceTreaty.fScore);
/*  33 */       buffer.putFloat(peaceTreaty.fScoreTotal);
/*  34 */       buffer.putFloat(peaceTreaty.fTotalProvinceWarScore_CivLost);
/*     */       
/*  36 */       buffer.putInt(peaceTreaty.lProvinces.size()); int i;
/*  37 */       for (i = 0; i < peaceTreaty.lProvinces.size(); i++) {
/*  38 */         buffer.putInt(((Integer)peaceTreaty.lProvinces.get(i)).intValue());
/*     */       }
/*     */       
/*  41 */       buffer.putInt(peaceTreaty.lProvinces_Liberate.size());
/*  42 */       for (i = 0; i < peaceTreaty.lProvinces_Liberate.size(); i++) {
/*  43 */         buffer.putInt(((Integer)peaceTreaty.lProvinces_Liberate.get(i)).intValue());
/*     */       }
/*     */       
/*  46 */       buffer.putInt(peaceTreaty.lSubjectTransfer.size());
/*  47 */       for (i = 0; i < peaceTreaty.lSubjectTransfer.size(); i++) {
/*  48 */         buffer.putInt(((Integer)peaceTreaty.lSubjectTransfer.get(i)).intValue());
/*     */       }
/*     */       
/*  51 */       buffer.putInt(peaceTreaty.lLiberateCiv.size());
/*  52 */       for (i = 0; i < peaceTreaty.lLiberateCiv.size(); i++) {
/*  53 */         buffer.putInt(((Integer)peaceTreaty.lLiberateCiv.get(i)).intValue());
/*     */       }
/*     */       
/*  56 */       buffer.putInt(peaceTreaty.demandGold);
/*     */       
/*  58 */       buffer.putFloat(peaceTreaty.fAggressiveExpansion);
/*     */       
/*  60 */       M_Helper.putBoolean(buffer, peaceTreaty.demandWarReparations);
/*  61 */       M_Helper.putBoolean(buffer, peaceTreaty.demandVassalization);
/*  62 */       M_Helper.putBoolean(buffer, peaceTreaty.demandGovernmentChange);
/*  63 */       M_Helper.putBoolean(buffer, peaceTreaty.demandReligionConversion);
/*  64 */       M_Helper.putBoolean(buffer, peaceTreaty.demandMilitaryAccess);
/*  65 */       M_Helper.putBoolean(buffer, peaceTreaty.demandHumiliate);
/*     */       
/*  67 */       M_Helper.putBoolean(buffer, peaceTreaty.demandReturnProvinces);
/*     */       
/*  69 */       buffer.flip();
/*  70 */       if (isRequest) {
/*  71 */         SteamMultiManager.sendDataToHost_Large(buffer);
/*     */       } else {
/*  73 */         SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */       } 
/*  75 */     } catch (Exception ex) {
/*  76 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer buffer, boolean isRequest) {
/*     */     try {
/*  82 */       PeaceTreaty peaceTreaty = new PeaceTreaty();
/*     */       
/*  84 */       boolean byPlayer = M_Helper.readBoolean(buffer);
/*     */       
/*  86 */       peaceTreaty.iCivID = buffer.getInt();
/*  87 */       peaceTreaty.iCivID2 = buffer.getInt();
/*     */       
/*  89 */       peaceTreaty.fScore = buffer.getFloat();
/*  90 */       peaceTreaty.fScoreTotal = buffer.getFloat();
/*  91 */       peaceTreaty.fTotalProvinceWarScore_CivLost = buffer.getFloat();
/*     */       
/*  93 */       int listSize = buffer.getInt(); int i;
/*  94 */       for (i = 0; i < listSize; i++) {
/*  95 */         peaceTreaty.lProvinces.add(Integer.valueOf(buffer.getInt()));
/*     */       }
/*     */       
/*  98 */       listSize = buffer.getInt();
/*  99 */       for (i = 0; i < listSize; i++) {
/* 100 */         peaceTreaty.lProvinces_Liberate.add(Integer.valueOf(buffer.getInt()));
/*     */       }
/*     */       
/* 103 */       listSize = buffer.getInt();
/* 104 */       for (i = 0; i < listSize; i++) {
/* 105 */         peaceTreaty.lSubjectTransfer.add(Integer.valueOf(buffer.getInt()));
/*     */       }
/*     */       
/* 108 */       listSize = buffer.getInt();
/* 109 */       for (i = 0; i < listSize; i++) {
/* 110 */         peaceTreaty.lLiberateCiv.add(Integer.valueOf(buffer.getInt()));
/*     */       }
/*     */       
/* 113 */       peaceTreaty.demandGold = buffer.getInt();
/*     */       
/* 115 */       peaceTreaty.fAggressiveExpansion = buffer.getFloat();
/*     */       
/* 117 */       peaceTreaty.demandWarReparations = M_Helper.readBoolean(buffer);
/* 118 */       peaceTreaty.demandVassalization = M_Helper.readBoolean(buffer);
/* 119 */       peaceTreaty.demandGovernmentChange = M_Helper.readBoolean(buffer);
/* 120 */       peaceTreaty.demandReligionConversion = M_Helper.readBoolean(buffer);
/* 121 */       peaceTreaty.demandMilitaryAccess = M_Helper.readBoolean(buffer);
/* 122 */       peaceTreaty.demandHumiliate = M_Helper.readBoolean(buffer);
/*     */       
/* 124 */       peaceTreaty.demandReturnProvinces = M_Helper.readBoolean(buffer);
/*     */ 
/*     */       
/* 127 */       peaceTreaty.warKey = WarManager.getWarKey(peaceTreaty.iCivID, peaceTreaty.iCivID2);
/*     */       
/* 129 */       if (peaceTreaty.warKey != null) {
/* 130 */         if (isRequest) {
/* 131 */           peaceTreaty.enforceDemands(byPlayer, false);
/*     */         } else {
/*     */           
/* 134 */           peaceTreaty.enforceDemands(byPlayer, true);
/*     */         } 
/*     */         Game.addSimpleTask(new Game.SimpleTask("multiPeaceCleanup")
/*     */             {
/*     */               public void update() {
/*     */                 try {
/*     */                   if (Game.menuManager.getVisibleInGame_Peace()) {
/*     */                     Game.menuManager.setVisibleInGame_Peace(false);
/*     */                   }
/*     */                   if (Game.menuManager.getVisibleInGame_War()) {
/*     */                     Game.menuManager.setVisibleInGame_War(false);
/*     */                   }
/*     */                   Game.menuManager.rebuildInGame_Wars();
/*     */                 } catch (Exception ex) {
/*     */                   CFG.exceptionStack(ex);
/*     */                 }
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/* 138 */         CFG.LOG("PeaceTreaty: WAR KEY IS NULL, WAR NOT FOUND !!! " + Game.getCiv(peaceTreaty.iCivID).getCivName() + " vs " + Game.getCiv(peaceTreaty.iCivID2).getCivName());
/*     */       }
/*     */     
/* 141 */     } catch (Exception ex) {
/* 142 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Peace\M_PeaceTreaty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
