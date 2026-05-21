/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty_DemandData;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class M_PeaceTreaty
/*     */ {
/*     */   static class WarSides {
/*     */     final List<Integer> aggressors = new ArrayList<>();
/*     */     final List<Integer> defenders = new ArrayList<>();
/*     */   }

/*     */   public static void serializeCommand(PeaceTreaty paramPeaceTreaty, boolean paramBoolean1, boolean paramBoolean2) {
/*     */     try {
/*  19 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*  20 */       paramPeaceTreaty.syncCurrentDemandData();
/*     */       
/*  22 */       if (paramBoolean2) {
/*  23 */         byteBuffer.putInt(M_MessageType.PEACE_TREATY_REQUEST.ordinal());
/*     */       } else {
/*     */         
/*  26 */         byteBuffer.putInt(M_MessageType.PEACE_TREATY_COMMAND.ordinal());
/*     */       } 
/*     */       
/*  29 */       M_Helper.putBoolean(byteBuffer, paramBoolean1);
/*     */       
/*  31 */       byteBuffer.putInt(paramPeaceTreaty.iCivID);
/*  32 */       byteBuffer.putInt(paramPeaceTreaty.iCivID2);
/*     */       
/*  34 */       byteBuffer.putFloat(paramPeaceTreaty.fScore);
/*  35 */       byteBuffer.putFloat(paramPeaceTreaty.fScoreTotal);
/*  36 */       byteBuffer.putFloat(paramPeaceTreaty.fTotalProvinceWarScore_CivLost);
/*     */       
/*  38 */       byteBuffer.putInt(paramPeaceTreaty.lProvinces.size()); byte b;
/*  39 */       for (b = 0; b < paramPeaceTreaty.lProvinces.size(); b++) {
/*  40 */         byteBuffer.putInt(((Integer)paramPeaceTreaty.lProvinces.get(b)).intValue());
/*     */       }
/*     */       
/*  43 */       byteBuffer.putInt(paramPeaceTreaty.lProvinces_Liberate.size());
/*  44 */       for (b = 0; b < paramPeaceTreaty.lProvinces_Liberate.size(); b++) {
/*  45 */         byteBuffer.putInt(((Integer)paramPeaceTreaty.lProvinces_Liberate.get(b)).intValue());
/*     */       }
/*     */       
/*  48 */       byteBuffer.putInt(paramPeaceTreaty.lSubjectTransfer.size());
/*  49 */       for (b = 0; b < paramPeaceTreaty.lSubjectTransfer.size(); b++) {
/*  50 */         byteBuffer.putInt(((Integer)paramPeaceTreaty.lSubjectTransfer.get(b)).intValue());
/*     */       }
/*     */       
/*  53 */       byteBuffer.putInt(paramPeaceTreaty.lLiberateCiv.size());
/*  54 */       for (b = 0; b < paramPeaceTreaty.lLiberateCiv.size(); b++) {
/*  55 */         byteBuffer.putInt(((Integer)paramPeaceTreaty.lLiberateCiv.get(b)).intValue());
/*     */       }
/*     */       
/*  58 */       byteBuffer.putInt(paramPeaceTreaty.demandGold);
/*     */       
/*  60 */       byteBuffer.putFloat(paramPeaceTreaty.fAggressiveExpansion);
/*     */       
/*  62 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandWarReparations);
/*  63 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandVassalization);
/*  64 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandGovernmentChange);
/*  65 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandReligionConversion);
/*  66 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandMilitaryAccess);
/*  67 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandHumiliate);
/*     */       
/*  69 */       M_Helper.putBoolean(byteBuffer, paramPeaceTreaty.demandReturnProvinces);
/*  70 */       byteBuffer.putInt(paramPeaceTreaty.currentDemandTargetCivID);
/*  71 */       byteBuffer.putInt(paramPeaceTreaty.currentDemandRecipientCivID);
/*  72 */       byteBuffer.putInt(paramPeaceTreaty.lCivDemands.size());
/*  73 */       for (b = 0; b < paramPeaceTreaty.lCivDemands.size(); b++) {
/*  74 */         PeaceTreaty_DemandData peaceTreaty_DemandData = paramPeaceTreaty.lCivDemands.get(b);
/*  75 */         byteBuffer.putInt(peaceTreaty_DemandData.iCivID2);
/*  76 */         byteBuffer.putInt(peaceTreaty_DemandData.iRecipientCivID);
/*  77 */         byteBuffer.putInt(peaceTreaty_DemandData.lProvinces.size()); byte b1;
/*  78 */         for (b1 = 0; b1 < peaceTreaty_DemandData.lProvinces.size(); ) { byteBuffer.putInt(((Integer)peaceTreaty_DemandData.lProvinces.get(b1)).intValue()); b1++; }
/*  79 */          byteBuffer.putInt(peaceTreaty_DemandData.lProvinceRecipients.size());
/*  80 */         for (b1 = 0; b1 < peaceTreaty_DemandData.lProvinceRecipients.size(); ) { byteBuffer.putInt(((Integer)peaceTreaty_DemandData.lProvinceRecipients.get(b1)).intValue()); b1++; }
/*  81 */          byteBuffer.putInt(peaceTreaty_DemandData.lProvinces_Liberate.size());
/*  82 */         for (b1 = 0; b1 < peaceTreaty_DemandData.lProvinces_Liberate.size(); ) { byteBuffer.putInt(((Integer)peaceTreaty_DemandData.lProvinces_Liberate.get(b1)).intValue()); b1++; }
/*  83 */          byteBuffer.putInt(peaceTreaty_DemandData.lSubjectTransfer.size());
/*  84 */         for (b1 = 0; b1 < peaceTreaty_DemandData.lSubjectTransfer.size(); ) { byteBuffer.putInt(((Integer)peaceTreaty_DemandData.lSubjectTransfer.get(b1)).intValue()); b1++; }
/*  85 */          byteBuffer.putInt(peaceTreaty_DemandData.lSubjectTransferRecipients.size());
/*  86 */         for (b1 = 0; b1 < peaceTreaty_DemandData.lSubjectTransferRecipients.size(); ) { byteBuffer.putInt(((Integer)peaceTreaty_DemandData.lSubjectTransferRecipients.get(b1)).intValue()); b1++; }
/*  87 */          byteBuffer.putInt(peaceTreaty_DemandData.lLiberateCiv.size());
/*  88 */         for (b1 = 0; b1 < peaceTreaty_DemandData.lLiberateCiv.size(); ) { byteBuffer.putInt(((Integer)peaceTreaty_DemandData.lLiberateCiv.get(b1)).intValue()); b1++; }
/*  89 */          byteBuffer.putInt(peaceTreaty_DemandData.demandGold);
/*  90 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandWarReparations);
/*  91 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandVassalization);
/*  92 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandGovernmentChange);
/*  93 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandReligionConversion);
/*  94 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandMilitaryAccess);
/*  95 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandHumiliate);
/*  96 */         M_Helper.putBoolean(byteBuffer, peaceTreaty_DemandData.demandReturnProvinces);
/*     */       } 
/*     */       
/*  99 */       byteBuffer.flip();
/* 100 */       if (paramBoolean2) {
/* 101 */         SteamMultiManager.sendDataToHost_Large(byteBuffer);
/*     */       } else {
/* 103 */         SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*     */       } 
/* 105 */     } catch (Exception exception) {
/* 106 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer, boolean paramBoolean) {
/*     */     try {
/* 112 */       PeaceTreaty peaceTreaty = new PeaceTreaty();
/*     */       
/* 114 */       boolean bool = M_Helper.readBoolean(paramByteBuffer);
/*     */       
/* 116 */       peaceTreaty.iCivID = paramByteBuffer.getInt();
/* 117 */       peaceTreaty.iCivID2 = paramByteBuffer.getInt();
/*     */       
/* 119 */       peaceTreaty.fScore = paramByteBuffer.getFloat();
/* 120 */       peaceTreaty.fScoreTotal = paramByteBuffer.getFloat();
/* 121 */       peaceTreaty.fTotalProvinceWarScore_CivLost = paramByteBuffer.getFloat();
/*     */       
/* 123 */       int i = paramByteBuffer.getInt(); byte b;
/* 124 */       for (b = 0; b < i; b++) {
/* 125 */         peaceTreaty.lProvinces.add(Integer.valueOf(paramByteBuffer.getInt()));
/*     */       }
/*     */       
/* 128 */       i = paramByteBuffer.getInt();
/* 129 */       for (b = 0; b < i; b++) {
/* 130 */         peaceTreaty.lProvinces_Liberate.add(Integer.valueOf(paramByteBuffer.getInt()));
/*     */       }
/*     */       
/* 133 */       i = paramByteBuffer.getInt();
/* 134 */       for (b = 0; b < i; b++) {
/* 135 */         peaceTreaty.lSubjectTransfer.add(Integer.valueOf(paramByteBuffer.getInt()));
/*     */       }
/*     */       
/* 138 */       i = paramByteBuffer.getInt();
/* 139 */       for (b = 0; b < i; b++) {
/* 140 */         peaceTreaty.lLiberateCiv.add(Integer.valueOf(paramByteBuffer.getInt()));
/*     */       }
/*     */       
/* 143 */       peaceTreaty.demandGold = paramByteBuffer.getInt();
/*     */       
/* 145 */       peaceTreaty.fAggressiveExpansion = paramByteBuffer.getFloat();
/*     */       
/* 147 */       peaceTreaty.demandWarReparations = M_Helper.readBoolean(paramByteBuffer);
/* 148 */       peaceTreaty.demandVassalization = M_Helper.readBoolean(paramByteBuffer);
/* 149 */       peaceTreaty.demandGovernmentChange = M_Helper.readBoolean(paramByteBuffer);
/* 150 */       peaceTreaty.demandReligionConversion = M_Helper.readBoolean(paramByteBuffer);
/* 151 */       peaceTreaty.demandMilitaryAccess = M_Helper.readBoolean(paramByteBuffer);
/* 152 */       peaceTreaty.demandHumiliate = M_Helper.readBoolean(paramByteBuffer);
/*     */       
/* 154 */       peaceTreaty.demandReturnProvinces = M_Helper.readBoolean(paramByteBuffer);
/* 155 */       peaceTreaty.warKey = WarManager.getWarKey(peaceTreaty.iCivID, peaceTreaty.iCivID2);
/*     */       WarSides warSides = captureWarSides(peaceTreaty.warKey);
/* 156 */       if (paramByteBuffer.remaining() > 0) {
/* 157 */         peaceTreaty.currentDemandTargetCivID = paramByteBuffer.getInt();
/* 158 */         peaceTreaty.currentDemandRecipientCivID = paramByteBuffer.getInt();
/* 159 */         i = paramByteBuffer.getInt();
/* 160 */         for (b = 0; b < i; b++) {
/* 161 */           PeaceTreaty_DemandData peaceTreaty_DemandData = new PeaceTreaty_DemandData(paramByteBuffer.getInt());
/* 162 */           peaceTreaty_DemandData.iRecipientCivID = paramByteBuffer.getInt();
/* 163 */           int j = paramByteBuffer.getInt(); byte b1;
/* 164 */           for (b1 = 0; b1 < j; ) { peaceTreaty_DemandData.lProvinces.add(Integer.valueOf(paramByteBuffer.getInt())); b1++; }
/* 165 */            j = paramByteBuffer.getInt();
/* 166 */           for (b1 = 0; b1 < j; ) { peaceTreaty_DemandData.lProvinceRecipients.add(Integer.valueOf(paramByteBuffer.getInt())); b1++; }
/* 167 */            j = paramByteBuffer.getInt();
/* 168 */           for (b1 = 0; b1 < j; ) { peaceTreaty_DemandData.lProvinces_Liberate.add(Integer.valueOf(paramByteBuffer.getInt())); b1++; }
/* 169 */            j = paramByteBuffer.getInt();
/* 170 */           for (b1 = 0; b1 < j; ) { peaceTreaty_DemandData.lSubjectTransfer.add(Integer.valueOf(paramByteBuffer.getInt())); b1++; }
/* 171 */            j = paramByteBuffer.getInt();
/* 172 */           for (b1 = 0; b1 < j; ) { peaceTreaty_DemandData.lSubjectTransferRecipients.add(Integer.valueOf(paramByteBuffer.getInt())); b1++; }
/* 173 */            j = paramByteBuffer.getInt();
/* 174 */           for (b1 = 0; b1 < j; ) { peaceTreaty_DemandData.lLiberateCiv.add(Integer.valueOf(paramByteBuffer.getInt())); b1++; }
/* 175 */            peaceTreaty_DemandData.demandGold = paramByteBuffer.getInt();
/* 176 */           peaceTreaty_DemandData.demandWarReparations = M_Helper.readBoolean(paramByteBuffer);
/* 177 */           peaceTreaty_DemandData.demandVassalization = M_Helper.readBoolean(paramByteBuffer);
/* 178 */           peaceTreaty_DemandData.demandGovernmentChange = M_Helper.readBoolean(paramByteBuffer);
/* 179 */           peaceTreaty_DemandData.demandReligionConversion = M_Helper.readBoolean(paramByteBuffer);
/* 180 */           peaceTreaty_DemandData.demandMilitaryAccess = M_Helper.readBoolean(paramByteBuffer);
/* 181 */           peaceTreaty_DemandData.demandHumiliate = M_Helper.readBoolean(paramByteBuffer);
/* 182 */           peaceTreaty_DemandData.demandReturnProvinces = M_Helper.readBoolean(paramByteBuffer);
/* 183 */           peaceTreaty.lCivDemands.add(peaceTreaty_DemandData);
/*     */         } 
/*     */       } 
/* 186 */       if (peaceTreaty.lCivDemands.size() == 0) {
/* 187 */         peaceTreaty.currentDemandTargetCivID = peaceTreaty.iCivID2;
/* 188 */         peaceTreaty.currentDemandRecipientCivID = peaceTreaty.iCivID;
/* 189 */         PeaceTreaty_DemandData peaceTreaty_DemandData = new PeaceTreaty_DemandData(peaceTreaty.iCivID2);
/* 190 */         peaceTreaty_DemandData.iRecipientCivID = peaceTreaty.iCivID;
/* 191 */         peaceTreaty_DemandData.lProvinces.addAll(peaceTreaty.lProvinces);
/* 192 */         for (b = 0; b < peaceTreaty.lProvinces.size(); ) { peaceTreaty_DemandData.lProvinceRecipients.add(Integer.valueOf(peaceTreaty.iCivID)); b++; }
/* 193 */          peaceTreaty_DemandData.lProvinces_Liberate.addAll(peaceTreaty.lProvinces_Liberate);
/* 194 */         peaceTreaty_DemandData.lSubjectTransfer.addAll(peaceTreaty.lSubjectTransfer);
/* 195 */         for (b = 0; b < peaceTreaty.lSubjectTransfer.size(); ) { peaceTreaty_DemandData.lSubjectTransferRecipients.add(Integer.valueOf(peaceTreaty.iCivID)); b++; }
/* 196 */          peaceTreaty_DemandData.lLiberateCiv.addAll(peaceTreaty.lLiberateCiv);
/* 197 */         peaceTreaty_DemandData.demandGold = peaceTreaty.demandGold;
/* 198 */         peaceTreaty_DemandData.demandWarReparations = peaceTreaty.demandWarReparations;
/* 199 */         peaceTreaty_DemandData.demandVassalization = peaceTreaty.demandVassalization;
/* 200 */         peaceTreaty_DemandData.demandGovernmentChange = peaceTreaty.demandGovernmentChange;
/* 201 */         peaceTreaty_DemandData.demandReligionConversion = peaceTreaty.demandReligionConversion;
/* 202 */         peaceTreaty_DemandData.demandMilitaryAccess = peaceTreaty.demandMilitaryAccess;
/* 203 */         peaceTreaty_DemandData.demandHumiliate = peaceTreaty.demandHumiliate;
/* 204 */         peaceTreaty_DemandData.demandReturnProvinces = peaceTreaty.demandReturnProvinces;
/* 205 */         peaceTreaty.lCivDemands.add(peaceTreaty_DemandData);
/*     */       } 
/* 207 */       if (peaceTreaty.currentDemandTargetCivID <= 0) peaceTreaty.currentDemandTargetCivID = peaceTreaty.iCivID2; 
/* 208 */       if (peaceTreaty.currentDemandRecipientCivID <= 0) peaceTreaty.currentDemandRecipientCivID = peaceTreaty.iCivID; 
/* 209 */       peaceTreaty.loadDemandData(peaceTreaty.currentDemandTargetCivID);
/*     */       
/* 211 */       if (peaceTreaty.warKey != null) {
/* 212 */         if (paramBoolean) {
/* 213 */           peaceTreaty.enforceDemands(bool, false);
/*     */         } else {
/*     */           
/* 216 */           peaceTreaty.enforceDemands(bool, true);
/*     */         } 
/*     */         cleanupEndedWarState(peaceTreaty.warKey, warSides);
/*     */         closePeaceMenuIfWarEnded(peaceTreaty.iCivID, peaceTreaty.iCivID2);
/*     */       } else {
/*     */         
/* 220 */         CFG.LOG("PeaceTreaty: WAR KEY IS NULL, WAR NOT FOUND !!! " + Game.getCiv(peaceTreaty.iCivID).getCivName() + " vs " + Game.getCiv(peaceTreaty.iCivID2).getCivName());
/*     */       }
/*     */     
/* 223 */     } catch (Exception exception) {
/* 224 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   static WarSides captureWarSides(String warKey) {
/*     */     WarSides out = new WarSides();
/*     */     try {
/*     */       if (warKey == null || !WarManager.lWars.containsKey(warKey)) {
/*     */         return out;
/*     */       }
/*     */       War war = (War)WarManager.lWars.get(warKey);
/*     */       for (int i = 0; i < war.lAggressors.size(); i++) {
/*     */         out.aggressors.add(Integer.valueOf(((WarCivilization)war.lAggressors.get(i)).iCivID));
/*     */       }
/*     */       for (int i = 0; i < war.lDefenders.size(); i++) {
/*     */         out.defenders.add(Integer.valueOf(((WarCivilization)war.lDefenders.get(i)).iCivID));
/*     */       }
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     }
/*     */     return out;
/*     */   }
/*     */   
/*     */   static void cleanupEndedWarState(String warKey, WarSides warSides) {
/*     */     try {
/*     */       if (warKey == null || warSides == null || WarManager.lWars.containsKey(warKey)) {
/*     */         return;
/*     */       }
/*     */       WarManager.iWarsSize = WarManager.lWars.size();
/*     */       cleanupWarKeyList(warKey, warSides.aggressors);
/*     */       cleanupWarKeyList(warKey, warSides.defenders);
/*     */       for (int i = 0; i < warSides.aggressors.size(); i++) {
/*     */         int aggressor = ((Integer)warSides.aggressors.get(i)).intValue();
/*     */         for (int j = 0; j < warSides.defenders.size(); j++) {
/*     */           int defender = ((Integer)warSides.defenders.get(j)).intValue();
/*     */           if (WarManager.getWarKey(aggressor, defender) == null) {
/*     */             Game.getCiv(aggressor).diplomacy.removeAtWar(defender);
/*     */             Game.getCiv(defender).diplomacy.removeAtWar(aggressor);
/*     */           }
/*     */         }
/*     */       }
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void cleanupWarKeyList(String warKey, List<Integer> civs) {
/*     */     for (int i = 0; i < civs.size(); i++) {
/*     */       int civID = ((Integer)civs.get(i)).intValue();
/*     */       try {
/*     */         Game.getCiv(civID).diplomacy.removeWar(warKey, civID);
/*     */       } catch (Exception exception) {
/*     */         CFG.exceptionStack(exception);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private static void closePeaceMenuIfWarEnded(int paramInt1, int paramInt2) {
/*     */     try {
/*     */       if (WarManager.getWarKey(paramInt1, paramInt2) != null) {
/*     */         return;
/*     */       }
/*     */       cleanupPeaceWarUi();
/*     */       Game.addSimpleTask(new Game.SimpleTask("Multi_PeaceWarCleanup") {
/*     */         public void update() {
/*     */           M_PeaceTreaty.cleanupPeaceWarUi();
/*     */         }
/*     */       });
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void cleanupPeaceWarUi() {
/*     */     try {
/*     */       if (Game.menuManager == null) {
/*     */         return;
/*     */       }
/*     */       if (Game.menuManager.getVisibleInGame_Peace()) {
/*     */         Game.menuManager.setVisibleInGame_Peace(false);
/*     */       }
/*     */       if (Game.menuManager.getVisibleInGame_War()) {
/*     */         Game.menuManager.setVisibleInGame_War(false);
/*     */       }
/*     */       Game.menuManager.rebuildInGame_Wars();
/*     */       Game.menuManager.rebuildInGame_Messages();
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Peace\M_PeaceTreaty.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
