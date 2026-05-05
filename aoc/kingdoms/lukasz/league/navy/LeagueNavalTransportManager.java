/*     */ package aoc.kingdoms.lukasz.league.navy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ public final class LeagueNavalTransportManager
/*     */ {
/*  18 */   private static final Map<String, TransportState> transportStates = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isTransportMerged(int paramInt, String paramString) {
/*  23 */     if (paramInt < 0 || paramString == null || paramString.length() == 0) {
/*  24 */       return false;
/*     */     }
/*  26 */     TransportState transportState = getTransportState(paramString);
/*  27 */     if (transportState == null) {
/*  28 */       return false;
/*     */     }
/*  30 */     if (Game.getProvince(paramInt).getArmy(paramString) != null) {
/*  31 */       transportState.provinceID = paramInt;
/*     */     }
/*  33 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean hasSelectedTransportArmy(int paramInt) {
/*  37 */     for (byte b = 0; b < Game.activeArmySize; b++) {
/*  38 */       Game.HoveredArmy hoveredArmy = Game.activeArmy.get(b);
/*  39 */       if (hoveredArmy.iProvinceID == paramInt && isTransportMerged(paramInt, hoveredArmy.key)) {
/*  40 */         return true;
/*     */       }
/*     */     } 
/*  43 */     return false;
/*     */   }
/*     */   
/*     */   public static String[] findSelectedTransportPair(int paramInt1, int paramInt2) {
/*  47 */     String str1 = null;
/*  48 */     String str2 = null;
/*  49 */     for (byte b = 0; b < Game.activeArmySize; b++) {
/*  50 */       Game.HoveredArmy hoveredArmy = Game.activeArmy.get(b);
/*  51 */       if (hoveredArmy.iProvinceID == paramInt1 && hoveredArmy.iCivID == paramInt2) {
/*     */ 
/*     */         
/*  54 */         if (isTransportMerged(paramInt1, hoveredArmy.key)) {
/*  55 */           return null;
/*     */         }
/*  57 */         if (NavalArmyManager.isNavalArmyDivision(paramInt1, hoveredArmy.key)) {
/*  58 */           if (str1 == null) {
/*  59 */             str1 = hoveredArmy.key;
/*     */           }
/*  61 */         } else if (str2 == null) {
/*  62 */           str2 = hoveredArmy.key;
/*     */         } 
/*     */       } 
/*  65 */     }  if (str1 == null || str2 == null || str1.equals(str2)) {
/*  66 */       return null;
/*     */     }
/*  68 */     return new String[] { str1, str2 };
/*     */   }
/*     */   
/*     */   public static String attachTransport(int paramInt, String paramString1, String paramString2) {
/*     */     try {
/*  73 */       if (paramString1 == null || paramString2 == null || paramString1.equals(paramString2)) {
/*  74 */         return null;
/*     */       }
/*  76 */       ArmyDivision armyDivision1 = Game.getProvince(paramInt).getArmy(paramString1);
/*  77 */       ArmyDivision armyDivision2 = Game.getProvince(paramInt).getArmy(paramString2);
/*  78 */       if (armyDivision1 == null || armyDivision2 == null) {
/*  79 */         return null;
/*     */       }
/*  81 */       if (armyDivision1.civID != armyDivision2.civID || !NavalArmyManager.isNavalArmyDivision(paramInt, paramString1) || NavalArmyManager.isNavalArmyDivision(paramInt, paramString2)) {
/*  82 */         return null;
/*     */       }
/*     */       
/*  85 */       TransportState transportState = new TransportState();
/*  86 */       transportState.provinceID = paramInt;
/*  87 */       transportState.civID = armyDivision1.civID;
/*  88 */       transportState.mergedArmyKey = armyDivision1.key;
/*  89 */       transportState.navalArmyKey = armyDivision1.key;
/*  90 */       transportState.landArmyKey = armyDivision2.key;
/*  91 */       transportState.navalGeneral = armyDivision1.armyGeneral;
/*  92 */       transportState.landGeneral = armyDivision2.armyGeneral;
/*     */       
/*  94 */       ArrayList<ArmyRegiment> arrayList = new ArrayList(); byte b;
/*  95 */       for (b = 0; b < armyDivision1.iArmyRegimentSize; b++) {
/*  96 */         ArmyRegiment armyRegiment = armyDivision1.lArmyRegiment.get(b);
/*  97 */         transportState.navalRegimentKeys.add(armyRegiment.key);
/*  98 */         arrayList.add(armyRegiment);
/*     */       } 
/* 100 */       for (b = 0; b < armyDivision2.iArmyRegimentSize; b++) {
/* 101 */         ArmyRegiment armyRegiment = armyDivision2.lArmyRegiment.get(b);
/* 102 */         transportState.landRegimentKeys.add(armyRegiment.key);
/* 103 */         arrayList.add(armyRegiment);
/*     */       } 
/*     */       
/* 106 */       armyDivision1.updateRegiment(arrayList);
/* 107 */       if (transportState.navalGeneral != null) {
/* 108 */         armyDivision1.setArmyGeneral(transportState.navalGeneral);
/* 109 */       } else if (transportState.landGeneral != null) {
/* 110 */         armyDivision1.setArmyGeneral(transportState.landGeneral);
/*     */       } 
/*     */       
/* 113 */       Game.getProvince(paramInt).removeArmy(paramString2);
/* 114 */       transportStates.remove(paramString2);
/* 115 */       transportStates.put(armyDivision1.key, transportState);
/* 116 */       return armyDivision1.key;
/* 117 */     } catch (Exception exception) {
/* 118 */       CFG.exceptionStack(exception);
/* 119 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String detachTransport(int paramInt, String paramString) {
/*     */     try {
/* 125 */       TransportState transportState = getTransportState(paramString);
/* 126 */       if (transportState == null) {
/* 127 */         return null;
/*     */       }
/* 129 */       int i = paramInt;
/* 130 */       if (Game.getProvince(i).getArmy(paramString) == null && transportState.provinceID >= 0 && transportState.provinceID < Game.getProvincesSize()) {
/* 131 */         i = transportState.provinceID;
/*     */       } else {
/* 133 */         transportState.provinceID = i;
/*     */       } 
/* 135 */       if (Game.getProvince(i).getSeaProvince()) {
/* 136 */         Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("ChooseAProvince"), Images.provinces);
/* 137 */         return null;
/*     */       } 
/*     */       
/* 140 */       ArmyDivision armyDivision1 = Game.getProvince(i).getArmy(paramString);
/* 141 */       if (armyDivision1 == null) {
/* 142 */         transportStates.remove(paramString);
/* 143 */         return null;
/*     */       } 
/*     */       
/* 146 */       ArrayList<ArmyRegiment> arrayList1 = new ArrayList();
/* 147 */       ArrayList<ArmyRegiment> arrayList2 = new ArrayList(); int j;
/* 148 */       for (j = 0; j < armyDivision1.iArmyRegimentSize; j++) {
/* 149 */         ArmyRegiment armyRegiment = armyDivision1.lArmyRegiment.get(j);
/* 150 */         if (transportState.navalRegimentKeys.contains(armyRegiment.key)) {
/* 151 */           arrayList1.add(armyRegiment);
/* 152 */         } else if (transportState.landRegimentKeys.contains(armyRegiment.key)) {
/* 153 */           arrayList2.add(armyRegiment);
/* 154 */         } else if (NavalArmyManager.isMappedNavalUnitType(armyRegiment.uID)) {
/* 155 */           arrayList1.add(armyRegiment);
/*     */         } else {
/* 157 */           arrayList2.add(armyRegiment);
/*     */         } 
/*     */       } 
/*     */       
/* 161 */       j = Game.getProvince(i).getArmyKeyID(paramString);
/* 162 */       if (j < 0 || arrayList1.isEmpty()) {
/* 163 */         return null;
/*     */       }
/*     */       
/* 166 */       Game.getProvince(i).updateRegiment(j, arrayList1, true);
/* 167 */       ArmyDivision armyDivision2 = Game.getProvince(i).getArmy(paramString);
/* 168 */       if (armyDivision2 != null) {
/* 169 */         armyDivision2.setArmyGeneral(transportState.navalGeneral);
/*     */       }
/*     */       
/* 172 */       String str = paramString;
/* 173 */       if (!arrayList2.isEmpty()) {
/* 174 */         ArmyDivision armyDivision = new ArmyDivision(transportState.civID, i, arrayList2);
/* 175 */         String str1 = armyDivision.key;
/* 176 */         armyDivision.key = transportState.landArmyKey;
/* 177 */         if (transportState.landGeneral != null) {
/* 178 */           (Game.getCiv(transportState.civID)).armiesWithoutGenerals.removeArmyKey(str1);
/* 179 */           armyDivision.setArmyGeneral(transportState.landGeneral);
/*     */         } else {
/* 181 */           (Game.getCiv(transportState.civID)).armiesWithoutGenerals.removeArmyKey(str1);
/* 182 */           (Game.getCiv(transportState.civID)).armiesWithoutGenerals.addArmyKey(armyDivision.key);
/*     */         } 
/* 184 */         Game.getProvince(i).addArmy(armyDivision);
/* 185 */         str = armyDivision.key;
/* 186 */         if (transportState.civID == Game.player.iCivID && Game.player != null && Game.player.playerData != null && Game.player.playerData.invasion != null && 
/* 187 */           !Game.player.playerData.invasion.transferInvasion(paramString, armyDivision.key)) {
/* 188 */           Game.player.playerData.invasion.removeInvasion(paramString);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 193 */       transportStates.remove(paramString);
/* 194 */       return str;
/* 195 */     } catch (Exception exception) {
/* 196 */       CFG.exceptionStack(exception);
/* 197 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static TransportState getTransportState(String paramString) {
/* 202 */     TransportState transportState = transportStates.get(paramString);
/* 203 */     if (transportState == null) {
/* 204 */       return null;
/*     */     }
/* 206 */     if (transportState.provinceID >= 0 && transportState.provinceID < Game.getProvincesSize() && Game.getProvince(transportState.provinceID).getArmy(paramString) != null) {
/* 207 */       return transportState;
/*     */     }
/* 209 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 210 */       if (Game.getProvince(b).getArmy(paramString) != null) {
/* 211 */         transportState.provinceID = b;
/* 212 */         return transportState;
/*     */       } 
/*     */     } 
/* 215 */     transportStates.remove(paramString);
/* 216 */     return null;
/*     */   }
/*     */   
/*     */   private static final class TransportState {
/*     */     private int provinceID;
/*     */     private int civID;
/*     */     private String mergedArmyKey;
/*     */     private String navalArmyKey;
/*     */     private String landArmyKey;
/*     */     private ArmyGeneral navalGeneral;
/*     */     private ArmyGeneral landGeneral;
/* 227 */     private final Set<String> navalRegimentKeys = new HashSet<>();
/* 228 */     private final Set<String> landRegimentKeys = new HashSet<>();
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\navy\LeagueNavalTransportManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */