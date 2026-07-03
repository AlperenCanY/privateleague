/*     */ package aoc.kingdoms.lukasz.league.navy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Update;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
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
/*  20 */   private static final Map<String, TransportState> transportStates = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isTransportMerged(int paramInt, String paramString) {
/*  25 */     if (paramInt < 0 || paramString == null || paramString.length() == 0) {
/*  26 */       return false;
/*     */     }
/*  28 */     TransportState transportState = getTransportState(paramString);
/*  29 */     if (transportState == null) {
/*  30 */       return false;
/*     */     }
/*  32 */     if (Game.getProvince(paramInt).getArmy(paramString) != null) {
/*  33 */       transportState.provinceID = paramInt;
/*     */     }
/*  35 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean hasSelectedTransportArmy(int paramInt) {
/*  39 */     for (byte b = 0; b < Game.activeArmySize; b++) {
/*  40 */       Game.HoveredArmy hoveredArmy = Game.activeArmy.get(b);
/*  41 */       if (hoveredArmy.iProvinceID == paramInt && isTransportMerged(paramInt, hoveredArmy.key)) {
/*  42 */         return true;
/*     */       }
/*     */     } 
/*  45 */     return false;
/*     */   }
/*     */   
/*     */   public static String[] findSelectedTransportPair(int paramInt1, int paramInt2) {
/*  49 */     String str1 = null;
/*  50 */     String str2 = null;
/*  51 */     for (byte b = 0; b < Game.activeArmySize; b++) {
/*  52 */       Game.HoveredArmy hoveredArmy = Game.activeArmy.get(b);
/*  53 */       if (hoveredArmy.iProvinceID == paramInt1 && hoveredArmy.iCivID == paramInt2) {
/*     */ 
/*     */         
/*  56 */         if (isTransportMerged(paramInt1, hoveredArmy.key)) {
/*  57 */           return null;
/*     */         }
/*  59 */         if (NavalArmyManager.isNavalArmyDivision(paramInt1, hoveredArmy.key)) {
/*  60 */           if (str1 == null) {
/*  61 */             str1 = hoveredArmy.key;
/*     */           }
/*  63 */         } else if (str2 == null) {
/*  64 */           str2 = hoveredArmy.key;
/*     */         } 
/*     */       } 
/*  67 */     }  if (str1 == null || str2 == null || str1.equals(str2)) {
/*  68 */       return null;
/*     */     }
/*  70 */     return new String[] { str1, str2 };
/*     */   }
/*     */   
/*     */   public static String attachTransport(int paramInt, String paramString1, String paramString2) {
/*     */     try {
/*  75 */       if (paramString1 == null || paramString2 == null || paramString1.equals(paramString2)) {
/*  76 */         return null;
/*     */       }
/*  78 */       ArmyDivision armyDivision1 = Game.getProvince(paramInt).getArmy(paramString1);
/*  79 */       ArmyDivision armyDivision2 = Game.getProvince(paramInt).getArmy(paramString2);
/*  80 */       if (armyDivision1 == null || armyDivision2 == null) {
/*  81 */         return null;
/*     */       }
/*  83 */       if (armyDivision1.civID != armyDivision2.civID || !NavalArmyManager.isNavalArmyDivision(paramInt, paramString1) || NavalArmyManager.isNavalArmyDivision(paramInt, paramString2)) {
/*  84 */         return null;
/*     */       }
/*     */       
/*  87 */       TransportState transportState = new TransportState();
/*  88 */       transportState.provinceID = paramInt;
/*  89 */       transportState.civID = armyDivision1.civID;
/*  90 */       transportState.mergedArmyKey = armyDivision1.key;
/*  91 */       transportState.navalArmyKey = armyDivision1.key;
/*  92 */       transportState.landArmyKey = armyDivision2.key;
/*  93 */       transportState.navalGeneral = armyDivision1.armyGeneral;
/*  94 */       transportState.landGeneral = armyDivision2.armyGeneral;
/*     */       
/*  96 */       ArrayList<ArmyRegiment> arrayList = new ArrayList(); byte b;
/*  97 */       for (b = 0; b < armyDivision1.iArmyRegimentSize; b++) {
/*  98 */         ArmyRegiment armyRegiment = armyDivision1.lArmyRegiment.get(b);
/*  99 */         transportState.navalRegimentKeys.add(armyRegiment.key);
/* 100 */         arrayList.add(armyRegiment);
/*     */       } 
/* 102 */       for (b = 0; b < armyDivision2.iArmyRegimentSize; b++) {
/* 103 */         ArmyRegiment armyRegiment = armyDivision2.lArmyRegiment.get(b);
/* 104 */         transportState.landRegimentKeys.add(armyRegiment.key);
/* 105 */         arrayList.add(armyRegiment);
/*     */       } 
/*     */       
/* 108 */       armyDivision1.updateRegiment(arrayList);
/* 109 */       if (transportState.navalGeneral != null) {
/* 110 */         armyDivision1.setArmyGeneral(transportState.navalGeneral);
/* 111 */       } else if (transportState.landGeneral != null) {
/* 112 */         armyDivision1.setArmyGeneral(transportState.landGeneral);
/*     */       } 
/*     */       
/* 115 */       Game.getProvince(paramInt).removeArmy(paramString2);
/* 116 */       transportStates.remove(paramString2);
/* 117 */       transportStates.put(armyDivision1.key, transportState);
/* 118 */       return armyDivision1.key;
/* 119 */     } catch (Exception exception) {
/* 120 */       CFG.exceptionStack(exception);
/* 121 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String detachTransport(int paramInt, String paramString) {
/*     */     try {
/* 127 */       TransportState transportState = getTransportState(paramString);
/* 128 */       if (transportState == null) {
/* 129 */         return null;
/*     */       }
/* 131 */       int i = paramInt;
/* 132 */       if (Game.getProvince(i).getArmy(paramString) == null && transportState.provinceID >= 0 && transportState.provinceID < Game.getProvincesSize()) {
/* 133 */         i = transportState.provinceID;
/*     */       } else {
/* 135 */         transportState.provinceID = i;
/*     */       } 
/* 137 */       if (Game.getProvince(i).getSeaProvince()) {
/* 138 */         Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("ChooseAProvince"), Images.provinces);
/* 139 */         return null;
/*     */       } 
/*     */       
/* 142 */       ArmyDivision armyDivision1 = Game.getProvince(i).getArmy(paramString);
/* 143 */       if (armyDivision1 == null) {
/* 144 */         transportStates.remove(paramString);
/* 145 */         return null;
/*     */       } 
/*     */       
/* 148 */       ArrayList<ArmyRegiment> arrayList1 = new ArrayList();
/* 149 */       ArrayList<ArmyRegiment> arrayList2 = new ArrayList(); int j;
/* 150 */       for (j = 0; j < armyDivision1.iArmyRegimentSize; j++) {
/* 151 */         ArmyRegiment armyRegiment = armyDivision1.lArmyRegiment.get(j);
/* 152 */         if (transportState.navalRegimentKeys.contains(armyRegiment.key)) {
/* 153 */           arrayList1.add(armyRegiment);
/* 154 */         } else if (transportState.landRegimentKeys.contains(armyRegiment.key)) {
/* 155 */           arrayList2.add(armyRegiment);
/* 156 */         } else if (NavalArmyManager.isMappedNavalUnitType(armyRegiment.uID)) {
/* 157 */           arrayList1.add(armyRegiment);
/*     */         } else {
/* 159 */           arrayList2.add(armyRegiment);
/*     */         } 
/*     */       } 
/*     */       
/* 163 */       j = Game.getProvince(i).getArmyKeyID(paramString);
/* 164 */       if (j < 0 || arrayList1.isEmpty()) {
/* 165 */         return null;
/*     */       }
/*     */       
/* 168 */       Game.getProvince(i).updateRegiment(j, arrayList1, true);
/* 169 */       ArmyDivision armyDivision2 = Game.getProvince(i).getArmy(paramString);
/* 170 */       if (armyDivision2 != null) {
/* 171 */         armyDivision2.setArmyGeneral(transportState.navalGeneral);
/* 172 */         resetDetachedArmyState(armyDivision2, i);
/*     */       } 
/*     */       
/* 175 */       String str = paramString;
/* 176 */       ArmyDivision armyDivision3 = null;
/* 177 */       if (!arrayList2.isEmpty()) {
/* 178 */         armyDivision3 = new ArmyDivision(transportState.civID, i, arrayList2);
/* 179 */         String str1 = armyDivision3.key;
/* 180 */         armyDivision3.key = transportState.landArmyKey;
/* 181 */         if (transportState.landGeneral != null) {
/* 182 */           (Game.getCiv(transportState.civID)).armiesWithoutGenerals.removeArmyKey(str1);
/* 183 */           armyDivision3.setArmyGeneral(transportState.landGeneral);
/*     */         } else {
/* 185 */           (Game.getCiv(transportState.civID)).armiesWithoutGenerals.removeArmyKey(str1);
/* 186 */           (Game.getCiv(transportState.civID)).armiesWithoutGenerals.addArmyKey(armyDivision3.key);
/*     */         } 
/* 188 */         Game.getProvince(i).addArmy(armyDivision3);
/* 189 */         resetDetachedArmyState(armyDivision3, i);
/* 190 */         str = armyDivision3.key;
/* 191 */         if (Game.player != null && transportState.civID == Game.player.iCivID && Game.player.playerData != null && Game.player.playerData.invasion != null && 
/* 192 */           !Game.player.playerData.invasion.transferInvasion(paramString, armyDivision3.key)) {
/* 193 */           Game.player.playerData.invasion.removeInvasion(paramString);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 198 */       clearMoveState(transportState.civID, paramString);
/* 199 */       refreshDetachedProvince(i);
/* 200 */       syncDetachedArmy(armyDivision2);
/* 201 */       syncDetachedArmy(armyDivision3);
/* 202 */       transportStates.remove(paramString);
/* 203 */       return str;
/* 204 */     } catch (Exception exception) {
/* 205 */       CFG.exceptionStack(exception);
/* 206 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void resetDetachedArmyState(ArmyDivision paramArmyDivision, int paramInt) {
/*     */     try {
/* 212 */       if (paramArmyDivision == null) {
/*     */         return;
/*     */       }
/* 215 */       paramArmyDivision.provinceID = paramInt;
/* 216 */       paramArmyDivision.iArmyOfProvinceID = paramInt;
/* 217 */       paramArmyDivision.setInMovement(false);
/* 218 */       paramArmyDivision.inBattle = false;
/* 219 */       paramArmyDivision.addedToBattle = false;
/* 220 */       paramArmyDivision.inRetreat = false;
/* 221 */       paramArmyDivision.iShiftX = paramArmyDivision.defaultShiftX();
/* 222 */       paramArmyDivision.iShiftY = paramArmyDivision.defaultShiftY();
/* 223 */       paramArmyDivision.iShiftX_Scaled = 0;
/* 224 */       paramArmyDivision.iShiftY_Scaled = 0;
/* 225 */       paramArmyDivision.updateMorale();
/* 226 */       paramArmyDivision.updateSpeed();
/* 227 */       paramArmyDivision.updateArmy(true);
/* 228 */     } catch (Exception exception) {
/* 229 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void clearMoveState(int paramInt, String paramString) {
/*     */     try {
/* 235 */       if (paramInt >= 0 && paramInt < Game.getCivsSize() && paramString != null) {
/* 236 */         Game.getCiv(paramInt).removeMove(paramString);
/*     */       }
/* 238 */     } catch (Exception exception) {
/* 239 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void refreshDetachedProvince(int paramInt) {
/*     */     try {
/* 245 */       Game.getProvince(paramInt).updateDrawArmy();
/* 246 */       Game.getProvince(paramInt).updateArmyPosY();
/* 247 */       Game.getProvince(paramInt).checkForBattle();
/* 248 */     } catch (Exception exception) {
/* 249 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void syncDetachedArmy(ArmyDivision paramArmyDivision) {
/*     */     try {
/* 255 */       if (paramArmyDivision != null && SteamMultiManager.isHost()) {
/* 256 */         M_Army_Update.serializeArmy(paramArmyDivision);
/*     */       }
/* 258 */     } catch (Exception exception) {
/* 259 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static TransportState getTransportState(String paramString) {
/* 264 */     TransportState transportState = transportStates.get(paramString);
/* 265 */     if (transportState == null) {
/* 266 */       return null;
/*     */     }
/* 268 */     if (transportState.provinceID >= 0 && transportState.provinceID < Game.getProvincesSize() && Game.getProvince(transportState.provinceID).getArmy(paramString) != null) {
/* 269 */       return transportState;
/*     */     }
/* 271 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 272 */       if (Game.getProvince(b).getArmy(paramString) != null) {
/* 273 */         transportState.provinceID = b;
/* 274 */         return transportState;
/*     */       } 
/*     */     } 
/* 277 */     transportStates.remove(paramString);
/* 278 */     return null;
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
/* 289 */     private final Set<String> navalRegimentKeys = new HashSet<>();
/* 290 */     private final Set<String> landRegimentKeys = new HashSet<>();
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\navy\LeagueNavalTransportManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */