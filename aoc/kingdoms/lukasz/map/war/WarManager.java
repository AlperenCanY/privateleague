/*     */ package aoc.kingdoms.lukasz.map.war;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.AI_PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ 
/*     */ 
/*     */ public class WarManager
/*     */ {
/*  21 */   public static ConcurrentHashMap<String, War> lWars = new ConcurrentHashMap<>();
/*  22 */   public static int iWarsSize = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String addWar(int nAggressor, int nDefender, boolean conquerVassal, boolean isCoalition, String warKey) {
/*  27 */     if (nAggressor == 0 || nDefender == 0) {
/*  28 */       return null;
/*     */     }
/*     */     
/*  31 */     if (Game.getCiv(nAggressor).getNumOfProvinces() == 0 || Game.getCiv(nDefender).getNumOfProvinces() == 0) {
/*  32 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/*  37 */       for (War nWar : lWars.values()) {
/*  38 */         if (nWar.areInThisWar(nAggressor, nDefender)) {
/*  39 */           return null;
/*     */         }
/*     */       } 
/*  42 */     } catch (Exception ex) {
/*  43 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  46 */     String tKey = (warKey == null) ? CFG.extraRandomTag() : warKey;
/*  47 */     lWars.put(tKey, new War(nAggressor, nDefender, tKey, conquerVassal, isCoalition));
/*  48 */     iWarsSize = lWars.size();
/*     */     
/*  50 */     (Game.getCiv(nAggressor)).diplomacy.addWar(tKey, nAggressor);
/*  51 */     (Game.getCiv(nDefender)).diplomacy.addWar(tKey, nDefender);
/*     */     
/*  53 */     return tKey;
/*     */   }
/*     */   
/*     */   public static String getWarKey(int iCivA, int iCivB) {
/*     */     try {
/*  58 */       for (War nWar : lWars.values()) {
/*  59 */         if (nWar.areInThisWar(iCivA, iCivB)) {
/*  60 */           return nWar.key;
/*     */         }
/*     */       } 
/*  63 */     } catch (Exception ex) {
/*  64 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  67 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateWars_Peace() {
/*     */     try {
/*  85 */       for (War nWar : lWars.values()) {
/*  86 */         if (Math.abs(nWar.warScore) >= GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE) {
/*  87 */           int tCivID = ((WarCivilization)nWar.lAggressors.get(0)).iCivID;
/*  88 */           int tCivID2 = ((WarCivilization)nWar.lDefenders.get(0)).iCivID;
/*     */ 
/*     */           
/*  91 */           if (nWar.warScore > 0.0F) {
/*  92 */             AI_PeaceTreaty.peaceTreaty(nWar.key, tCivID, tCivID2);
/*     */             continue;
/*     */           } 
/*  95 */           AI_PeaceTreaty.peaceTreaty(nWar.key, tCivID2, tCivID);
/*     */         }
/*     */       
/*     */       } 
/*  99 */     } catch (Exception ex) {
/* 100 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateWars_WhitePeace() {
/*     */     try {
/* 106 */       List<String> toRemove = new ArrayList<>();
/*     */       
/* 108 */       for (War nWar : lWars.values()) {
/*     */         try {
/* 110 */           if ((nWar.lastFight_TurnID + GameValues.war.WAR_AUTO_WHITE_PEACE_IF_NOTHING_HAPPENS_IN_WAR_DAYS < Game_Calendar.TURN_ID && Math.abs(nWar.warScore) < GameValues.war.WAR_AUTO_WHITE_PEACE_IF_WARSCORE_BELOW) || (nWar.iWarTurnID + GameValues.war.WAR_AUTO_WHITE_PEACE_AFTER_X_DAYS_OF_WAR < Game_Calendar.TURN_ID && 
/* 111 */             Math.abs(nWar.warScore) < GameValues.war.WAR_AUTO_WHITE_PEACE_AFTER_X_DAYS_OF_WAR_IF_WARSCORE_BELOW) || 
/* 112 */             Game.getCiv(((WarCivilization)nWar.lAggressors.get(0)).iCivID).getNumOfProvinces() <= 0 || 
/* 113 */             Game.getCiv(((WarCivilization)nWar.lDefenders.get(0)).iCivID).getNumOfProvinces() <= 0) {
/*     */             
/* 115 */             int tCivID = ((WarCivilization)nWar.lAggressors.get(0)).iCivID;
/* 116 */             int tCivID2 = ((WarCivilization)nWar.lDefenders.get(0)).iCivID;
/*     */             
/* 118 */             if (DiplomacyManager.whitePeace(nWar.key) && (
/* 119 */               tCivID == Game.player.iCivID || tCivID2 == Game.player.iCivID)) {
/* 120 */               InGame_Info.iCivID = tCivID;
/* 121 */               InGame_Info.iCivID2 = tCivID2;
/*     */               
/* 123 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("WhitePeace"), Game_Calendar.getCurrentDate());
/* 124 */               InGame_Info.imgID = Images.infoDiplomacy;
/*     */               
/* 126 */               Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*     */                   {
/*     */                     public void update() {
/* 129 */                       Game.menuManager.rebuildInGame_Wars();
/*     */                     }
/*     */                   });
/*     */               
/* 133 */               if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(nWar.key)) {
/* 134 */                 Game.menuManager.setVisibleInGame_War(false);
/*     */               }
/*     */             } 
/*     */ 
/*     */             
/* 139 */             toRemove.add(nWar.key);
/*     */           } 
/* 141 */         } catch (Exception exception) {}
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 146 */       for (int i = toRemove.size() - 1; i >= 0; i--) {
/* 147 */         lWars.remove(toRemove.get(i));
/*     */       }
/*     */       
/* 150 */       toRemove.clear();
/* 151 */     } catch (Exception ex) {
/* 152 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/* 156 */   public static int UPDATE_WARS_CHECK_PROVINCES = 0;
/*     */   
/*     */   public static final void updateWars_TickingWarScore() {
/*     */     try {
/* 160 */       if (UPDATE_WARS_CHECK_PROVINCES++ > GameValues.gameUpdate.GAME_UPDATE_WAR_ALL_PROVINCES_OCCUPIED_MONTHS) {
/* 161 */         UPDATE_WARS_CHECK_PROVINCES = 0;
/*     */         
/* 163 */         for (War nWar : lWars.values()) {
/* 164 */           nWar.updateWars_AllProvincesOccupied();
/* 165 */           nWar.updateWars_TickingWarScore();
/*     */         } 
/*     */       } else {
/*     */         
/* 169 */         for (War nWar : lWars.values()) {
/* 170 */           nWar.updateWars_TickingWarScore();
/*     */         }
/*     */       } 
/* 173 */     } catch (Exception ex) {
/* 174 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int retreatToProvinceID(int nCivID, int fromProvinceID) {
/* 181 */     if (fromProvinceID < 0) {
/* 182 */       return -1;
/*     */     }
/*     */     
/* 185 */     List<Integer> was = new ArrayList<>();
/* 186 */     was.add(Integer.valueOf(fromProvinceID));
/* 187 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 188 */       (Game.getProvince(i)).wasRetreat = false;
/*     */     }
/* 190 */     (Game.getProvince(fromProvinceID)).wasRetreat = true;
/*     */     
/* 192 */     List<Integer> in = new ArrayList<>();
/* 193 */     List<List<Integer>> inPath = new ArrayList<>();
/*     */     int j;
/* 195 */     for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringProvincesSize(); j++) {
/* 196 */       if (MoveUnits.canBeUsedInPath(nCivID, Game.getProvince(fromProvinceID).getNeighboringProvinces(j), true, fromProvinceID)) {
/* 197 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*     */         
/* 199 */         List<Integer> tP = new ArrayList<>();
/* 200 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/* 201 */         inPath.add(tP);
/*     */         
/* 203 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/* 204 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID())).wasRetreat = true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 209 */     if (!Game.getProvince(fromProvinceID).getSeaProvince()) {
/* 210 */       for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringSeaProvincesSize(); j++) {
/* 211 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */         
/* 213 */         List<Integer> tP = new ArrayList<>();
/* 214 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 215 */         inPath.add(tP);
/*     */         
/* 217 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 218 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID())).wasRetreat = true;
/*     */       } 
/*     */     }
/*     */     
/* 222 */     return buildPath(nCivID, was, in, inPath, fromProvinceID, nCivID);
/*     */   }
/*     */   
/*     */   protected static int buildPath(int nCivID, List<Integer> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingForCivID) {
/* 226 */     List<Integer> nIN = new ArrayList<>();
/* 227 */     List<List<Integer>> nINPath = new ArrayList<>();
/*     */     
/*     */     int i;
/*     */     
/* 231 */     for (i = 0; i < in.size(); i++) {
/* 232 */       Province province = Game.getProvince(((Integer)in.get(i)).intValue());
/*     */       
/* 234 */       if ((province.getCivID() == lookingForCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == lookingForCivID || province.getCivID() == Game.getCiv(lookingForCivID).getPuppetOfCivID()) && !province.isOccupied()) {
/* 235 */         clearWas(was);
/* 236 */         return ((Integer)in.get(i)).intValue();
/*     */       } 
/*     */     } 
/*     */     
/* 240 */     for (i = 0; i < in.size(); i++) {
/* 241 */       Province province = Game.getProvince(((Integer)in.get(i)).intValue());
/*     */       int j;
/* 243 */       for (j = 0; j < province.getNeighboringProvincesSize(); j++) {
/* 244 */         if (!(Game.getProvince(Game.getProvince(province.getNeighboringProvinces(j)).getProvinceID())).wasRetreat && 
/* 245 */           MoveUnits.canBeUsedInPath(nCivID, Game.getProvince(province.getNeighboringProvinces(j)).getProvinceID(), false, from)) {
/*     */           
/* 247 */           if ((Game.getProvince(province.getNeighboringProvinces(j)).getCivID() == lookingForCivID || Game.getCiv(Game.getProvince(province.getNeighboringProvinces(j)).getCivID()).getPuppetOfCivID() == lookingForCivID || Game.getProvince(province.getNeighboringProvinces(j)).getCivID() == Game.getCiv(lookingForCivID).getPuppetOfCivID()) && !Game.getProvince(province.getNeighboringProvinces(j)).isOccupied()) {
/* 248 */             clearWas(was);
/* 249 */             return province.getNeighboringProvinces(j);
/*     */           } 
/*     */           
/* 252 */           nIN.add(Integer.valueOf(Game.getProvince(province.getNeighboringProvinces(j)).getProvinceID()));
/* 253 */           List<Integer> tPL = new ArrayList<>();
/* 254 */           for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 255 */             tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */           }
/* 257 */           tPL.add(Integer.valueOf(Game.getProvince(province.getNeighboringProvinces(j)).getProvinceID()));
/*     */           
/* 259 */           nINPath.add(tPL);
/*     */           
/* 261 */           (Game.getProvince(Game.getProvince(province.getNeighboringProvinces(j)).getProvinceID())).wasRetreat = true;
/* 262 */           was.add(Integer.valueOf(Game.getProvince(province.getNeighboringProvinces(j)).getProvinceID()));
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 268 */       if (!province.getSeaProvince()) {
/* 269 */         for (j = 0; j < province.getNeighboringSeaProvincesSize(); j++) {
/* 270 */           if (!(Game.getProvince(Game.getProvince(province.getNeighboringSeaProvinces(j)).getProvinceID())).wasRetreat) {
/* 271 */             if (Game.getProvince(province.getNeighboringSeaProvinces(j)).getCivID() == lookingForCivID && !Game.getProvince(province.getNeighboringSeaProvinces(j)).isOccupied()) {
/* 272 */               return province.getNeighboringSeaProvinces(j);
/*     */             }
/*     */             
/* 275 */             nIN.add(Integer.valueOf(Game.getProvince(province.getNeighboringSeaProvinces(j)).getProvinceID()));
/* 276 */             List<Integer> tPL = new ArrayList<>();
/* 277 */             for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 278 */               tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */             }
/* 280 */             tPL.add(Integer.valueOf(Game.getProvince(province.getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             
/* 282 */             nINPath.add(tPL);
/*     */             
/* 284 */             (Game.getProvince(Game.getProvince(province.getNeighboringSeaProvinces(j)).getProvinceID())).wasRetreat = true;
/* 285 */             was.add(Integer.valueOf(Game.getProvince(province.getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 294 */       return buildPath(nCivID, was, nIN, nINPath, from, lookingForCivID);
/* 295 */     } catch (StackOverflowError ex) {
/* 296 */       clearWas(was);
/* 297 */       return -1;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final void clearWas(List<Integer> was) {
/* 302 */     for (int i = was.size() - 1; i >= 0; i--) {
/* 303 */       (Game.getProvince(((Integer)was.get(i)).intValue())).wasRetreat = false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildWars_Load() {
/*     */     try {
/* 309 */       for (War nWar : lWars.values()) {
/* 310 */         int i; for (i = 0; i < nWar.lAggressors.size(); i++) {
/* 311 */           (Game.getCiv(((WarCivilization)nWar.lAggressors.get(i)).iCivID)).diplomacy.addWar(nWar.key, ((WarCivilization)nWar.lAggressors.get(i)).iCivID);
/*     */         }
/*     */         
/* 314 */         for (i = 0; i < nWar.lDefenders.size(); i++) {
/* 315 */           (Game.getCiv(((WarCivilization)nWar.lDefenders.get(i)).iCivID)).diplomacy.addWar(nWar.key, ((WarCivilization)nWar.lDefenders.get(i)).iCivID);
/*     */         }
/*     */         
/* 318 */         for (i = 0; i < nWar.lAggressors.size(); i++) {
/* 319 */           for (int j = 0; j < nWar.lDefenders.size(); j++) {
/* 320 */             (Game.getCiv(((WarCivilization)nWar.lAggressors.get(i)).iCivID)).diplomacy.addAtWar(((WarCivilization)nWar.lDefenders.get(j)).iCivID);
/* 321 */             (Game.getCiv(((WarCivilization)nWar.lDefenders.get(j)).iCivID)).diplomacy.addAtWar(((WarCivilization)nWar.lAggressors.get(i)).iCivID);
/*     */           } 
/*     */         } 
/*     */       } 
/* 325 */     } catch (Exception ex) {
/* 326 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String getWarName(String key) {
/*     */     try {
/* 332 */       int warNameID = key.charAt(0) % GameValues.war.WAR_NAMES.length;
/*     */       
/* 334 */       return Game.lang.get(GameValues.war.WAR_NAMES[warNameID]);
/* 335 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 339 */       return Game.lang.get("WarOverview");
/*     */     } 
/*     */   }
/*     */   public static final void clearData() {
/* 343 */     lWars.clear();
/* 344 */     iWarsSize = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\war\WarManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */