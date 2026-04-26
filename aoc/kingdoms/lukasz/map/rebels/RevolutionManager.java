/*     */ package aoc.kingdoms.lukasz.map.rebels;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_Army_Composition;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_DecreaseRevolutionaryRisk;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Rebels.M_RebelsStart;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyPosition;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class RevolutionManager
/*     */ {
/*  28 */   public List<ArmyPosition> armyPosition = new ArrayList<>();
/*  29 */   public int iArmyPositionSize = 0;
/*     */   
/*  31 */   public List<OccupiedProvince> occupiedProvinces = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearData() {
/*  36 */     this.occupiedProvinces.clear();
/*     */     
/*  38 */     this.armyPosition.clear();
/*  39 */     this.iArmyPositionSize = 0;
/*     */     
/*  41 */     Game.revolutionMoveUnits.clearData();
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
/*     */   public final void update() {
/*     */     try {
/*  54 */       moveArmies();
/*  55 */     } catch (Exception ex) {
/*  56 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  60 */       startRevolution();
/*  61 */     } catch (Exception ex) {
/*  62 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void startRevolution() {
/*  69 */     List<Integer> possibleProvinces = new ArrayList<>();
/*     */     
/*  71 */     for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_UPRISING_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_UPRISING_STEPS) {
/*  72 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  73 */         possibleProvinces.clear();
/*     */         
/*  75 */         for (int j = 0; j < Game.getCiv(i).getNumOfProvinces(); j++) {
/*  76 */           if (Game.getProvince(Game.getCiv(i).getProvinceID(j)).getRevulutionaryRisk() >= GameValues.rebels.START_UPRISING_MIN_UNREST && 
/*  77 */             !Game.getProvince(Game.getCiv(i).getProvinceID(j)).isOccupied()) {
/*  78 */             possibleProvinces.add(Integer.valueOf(Game.getCiv(i).getProvinceID(j)));
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/*  83 */         if (possibleProvinces.size() > 0) {
/*  84 */           spawnRevolution(i, possibleProvinces);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  89 */     possibleProvinces.clear();
/*  90 */     possibleProvinces = null;
/*     */   }
/*     */   
/*     */   public void spawnRevolution(int civID, List<Integer> provinces) {
/*  94 */     spawnRevolution(civID, ((Integer)provinces.get(Game.oR.nextInt(provinces.size()))).intValue(), (int)(provinces.size() * GameValues.rebels.UPRISING_PROVINCES_PERC));
/*     */   }
/*     */   
/*     */   public void spawnRevolution(int civID, int provinceID, int limitOfProvinces) {
/*     */     try {
/*     */       try {
/* 100 */         if (Game.getProvince(provinceID).getCivRegionID() >= 0) {
/* 101 */           int regionID = Game.getProvince(provinceID).getCivRegionID();
/*     */           
/* 103 */           for (int j = 0; j < Game.getCiv(civID).getCivRegion(regionID).getProvincesSize(); j++) {
/* 104 */             if (provinceID != Game.getCiv(civID).getCivRegion(regionID).getProvince(j)) {
/* 105 */               Game.getProvince(Game.getCiv(civID).getCivRegion(regionID).getProvince(j)).setRevulutionaryRisk(Game.getProvince(Game.getCiv(civID).getCivRegion(regionID).getProvince(j)).getRevulutionaryRisk() - 
/* 106 */                   Game.getProvince(Game.getCiv(civID).getCivRegion(regionID).getProvince(j)).getRevulutionaryRisk() * GameValues.rebels.DECREASE_UNREST_IN_PROVINCES_BY_AFTER_REVOLT * (1.0F - 
/* 107 */                   Game.getDistance_PercOfMax(provinceID, Game.getCiv(civID).getCivRegion(regionID).getProvince(j))));
/*     */             }
/*     */           }
/*     */         
/*     */         } 
/* 112 */       } catch (Exception ex) {
/* 113 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 116 */       List<Integer> spawnProvinces = new ArrayList<>();
/*     */       
/* 118 */       spawnProvinces.add(Integer.valueOf(provinceID));
/*     */       
/* 120 */       if (limitOfProvinces > 1) {
/* 121 */         int j; for (j = 0; j < Game.getProvince(provinceID).getNeighboringProvincesSize(); j++) {
/* 122 */           if (Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(j)).getCivID() == civID && 
/* 123 */             !Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(j)).isOccupied()) {
/* 124 */             spawnProvinces.add(Integer.valueOf(Game.getProvince(provinceID).getNeighboringProvinces(j)));
/*     */             
/* 126 */             if (spawnProvinces.size() >= limitOfProvinces) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 133 */         if (spawnProvinces.size() < limitOfProvinces) {
/* 134 */           for (j = 0; j < Game.getProvince(provinceID).getNeighboringProvincesSize(); j++) {
/* 135 */             for (int k = 0; k < Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(j)).getNeighboringProvincesSize(); k++) {
/* 136 */               if (Game.getProvince(Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(j)).getNeighboringProvinces(k)).getCivID() == civID && 
/* 137 */                 !Game.getProvince(Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(j)).getNeighboringProvinces(k)).isOccupied()) {
/* 138 */                 spawnProvinces.add(Integer.valueOf(Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(j)).getNeighboringProvinces(k)));
/*     */                 
/* 140 */                 if (spawnProvinces.size() >= limitOfProvinces) {
/*     */                   break;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 148 */             if (spawnProvinces.size() >= limitOfProvinces) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 155 */       spawnRevolution_Start(civID, spawnProvinces, false);
/*     */       
/* 157 */       int regimentsToSpawn = (int)Math.max(GameValues.rebels.UPRISING_REGIMENTS_MIN, (Game.getCiv(civID)).iRegimentsLimit * GameValues.rebels.UPRISING_PERC_OF_REGIMENTS_LIMIT);
/*     */       int i, iSize;
/* 159 */       for (i = 0, iSize = spawnProvinces.size(); i < iSize; i++) {
/* 160 */         List<ArmyRegiment> rebelsRegiments = new ArrayList<>();
/*     */         
/* 162 */         AI_Army_Composition armyComposition = new AI_Army_Composition(civID, Math.min(regimentsToSpawn, GameValues.rebels.UPRISING_MAX_REGIMENTS_IN_PROVINCE));
/* 163 */         armyComposition.numSupport += armyComposition.numSiege;
/*     */         
/* 165 */         List<TechnologyTree.Unit> firstLine = Game.getCiv(civID).getUnlockedUnitsFirstLine();
/* 166 */         List<TechnologyTree.Unit> flank = Game.getCiv(civID).getUnlockedUnitsFlank();
/* 167 */         List<TechnologyTree.Unit> secondLine = Game.getCiv(civID).getUnlockedUnitsSupport();
/*     */         
/* 169 */         if (flank.size() == 0 && armyComposition.numFlank > 0) {
/* 170 */           armyComposition.numFirstLine += armyComposition.numFlank;
/*     */         }
/* 172 */         if (secondLine.size() == 0 && armyComposition.numSupport > 0) {
/* 173 */           armyComposition.numFirstLine += armyComposition.numSupport;
/*     */         }
/*     */         
/* 176 */         if (firstLine.size() == 0) {
/* 177 */           firstLine.add(new TechnologyTree.Unit(0, 0));
/*     */         }
/*     */         
/* 180 */         int randID = 0;
/*     */         int j;
/* 182 */         for (j = 0; j < armyComposition.numFirstLine; j++) {
/* 183 */           randID = Game.oR.nextInt(firstLine.size());
/* 184 */           rebelsRegiments.add(new ArmyRegiment(((TechnologyTree.Unit)firstLine.get(randID)).unitID, ((TechnologyTree.Unit)firstLine.get(randID)).armyID));
/*     */         } 
/*     */         
/* 187 */         if (flank.size() > 0) {
/* 188 */           for (j = 0; j < armyComposition.numFlank; j++) {
/* 189 */             randID = Game.oR.nextInt(flank.size());
/* 190 */             rebelsRegiments.add(new ArmyRegiment(((TechnologyTree.Unit)flank.get(randID)).unitID, ((TechnologyTree.Unit)flank.get(randID)).armyID));
/*     */           } 
/*     */         }
/*     */         
/* 194 */         if (secondLine.size() > 0) {
/* 195 */           for (j = 0; j < armyComposition.numSupport; j++) {
/* 196 */             randID = Game.oR.nextInt(secondLine.size());
/* 197 */             rebelsRegiments.add(new ArmyRegiment(((TechnologyTree.Unit)secondLine.get(randID)).unitID, ((TechnologyTree.Unit)secondLine.get(randID)).armyID));
/*     */           } 
/*     */         }
/*     */         
/* 201 */         regimentsToSpawn -= rebelsRegiments.size();
/*     */         
/* 203 */         ArmyDivision armyDivision = new ArmyDivision(-civID, ((Integer)spawnProvinces.get(i)).intValue(), rebelsRegiments);
/*     */         
/* 205 */         Game.getProvince(((Integer)spawnProvinces.get(i)).intValue()).addArmy(armyDivision);
/*     */         
/* 207 */         M_Army_Add.serializeArmy(armyDivision);
/*     */         
/* 209 */         if (regimentsToSpawn < 0) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */       
/* 214 */       for (i = 0, iSize = spawnProvinces.size(); i < iSize; i++) {
/* 215 */         Game.getProvince(((Integer)spawnProvinces.get(i)).intValue()).checkForBattle();
/*     */       }
/* 217 */     } catch (Exception ex) {
/* 218 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void spawnRevolution_Start(int civID, List<Integer> spawnProvinces, boolean fromMulti) {
/* 223 */     if (!fromMulti) {
/* 224 */       if (SteamMultiManager.isHost()) {
/* 225 */         M_RebelsStart.serializeCommand(civID, spawnProvinces);
/*     */       } else {
/*     */         return;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 232 */     for (int i = 0, iSize = spawnProvinces.size(); i < iSize; i++) {
/* 233 */       Game.getProvince(((Integer)spawnProvinces.get(i)).intValue()).setOccupiedByCivID(-civID);
/* 234 */       addOccupiedProvince(((Integer)spawnProvinces.get(i)).intValue());
/* 235 */       Game.getProvince(((Integer)spawnProvinces.get(i)).intValue()).setRevulutionaryRisk(Math.min(Game.getProvince(((Integer)spawnProvinces.get(i)).intValue()).getRevulutionaryRisk(), GameValues.rebels.UNREST_AFTER_REVOLUTION_IN_PROVINCE));
/*     */     } 
/*     */     
/* 238 */     if (civID == Game.player.iCivID) {
/* 239 */       InGame_Info.iCivID = -civID;
/* 240 */       InGame_Info.iCivID2 = civID;
/*     */       
/* 242 */       int provinceID = ((Integer)spawnProvinces.get(0)).intValue();
/*     */       
/* 244 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("Revolt"), Game.getProvince(provinceID).getProvinceName());
/* 245 */       InGame_Info.imgID = Images.infoUnrest;
/*     */       
/* 247 */       Game.player.addNotification(new Notification(Notification.Notification_Type.SIEGE, Game.lang.get("SiegeLost") + ": " + Game.getProvince(provinceID).getProvinceName(), Images.siege, Game_Calendar.TURN_ID, Notification.Notification_BG.RED)
/*     */           {
/*     */             public void onAction() {
/* 250 */               Game.mapCoords.centerToProvinceID(this.id);
/*     */             }
/*     */           });
/*     */       
/* 254 */       Game.player.addNotification(new Notification(Notification.Notification_Type.REVOLT, Game.lang.get("Revolt") + ": " + Game.getProvince(provinceID).getProvinceName(), Images.siege, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, provinceID)
/*     */           {
/*     */             public void onAction()
/*     */             {
/* 258 */               Game.mapCoords.centerToProvinceID(this.id);
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int declareIndependence_TurnsLeft(int provinceID) {
/* 267 */     for (int i = this.occupiedProvinces.size() - 1; i >= 0; i--) {
/* 268 */       if (((OccupiedProvince)this.occupiedProvinces.get(i)).p == provinceID) {
/* 269 */         return Math.max(1, GameValues.rebels.DECLARE_INDEPENDENCE_AFTER_X_DAYS - Game_Calendar.TURN_ID - ((OccupiedProvince)this.occupiedProvinces.get(i)).sinceTurnID);
/*     */       }
/*     */     } 
/*     */     
/* 273 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void declareIndependence() {
/* 278 */     if (Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_REBELS_INDEPENDENCE_STEPS != 0) {
/*     */       return;
/*     */     }
/*     */     int i;
/* 282 */     for (i = this.occupiedProvinces.size() - 1; i >= 0; i--) {
/* 283 */       if (!Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(i)).p).isOccupied() || Game.getProvinceData(((OccupiedProvince)this.occupiedProvinces.get(i)).p).getOccupiedByCivID() > 0) {
/* 284 */         this.occupiedProvinces.remove(i);
/*     */       }
/*     */       else {
/*     */         
/* 288 */         (Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(i)).p)).aiRebelsIndependenceChecked = false;
/*     */       } 
/*     */     } 
/*     */     
/* 292 */     for (i = this.occupiedProvinces.size() - 1; i >= 0; i--) {
/* 293 */       if (Game_Calendar.TURN_ID - ((OccupiedProvince)this.occupiedProvinces.get(i)).sinceTurnID > GameValues.rebels.DECLARE_INDEPENDENCE_AFTER_X_DAYS && !(Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(i)).p)).aiRebelsIndependenceChecked) {
/* 294 */         boolean cleanOccupiedProvinces = false;
/*     */         
/* 296 */         List<Integer> provinces = new ArrayList<>();
/*     */         
/* 298 */         int provID = ((OccupiedProvince)this.occupiedProvinces.get(i)).p;
/* 299 */         (Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(i)).p)).aiRebelsIndependenceChecked = true;
/*     */         
/* 301 */         cleanOccupiedProvinces = (cleanOccupiedProvinces || Game_Calendar.TURN_ID - ((OccupiedProvince)this.occupiedProvinces.get(i)).sinceTurnID > GameValues.rebels.DISBAND_REBELS_ARMIES_AFTER_X_DAYS);
/*     */         
/* 303 */         int fromCivID = Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(i)).p).getCivID();
/*     */         
/* 305 */         provinces.add(Integer.valueOf(provID));
/*     */         int j;
/* 307 */         for (j = i - 1; j >= 0; j--) {
/* 308 */           if (i != j && Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(j)).p).getCivID() == Game.getProvince(provID).getCivID() && 
/* 309 */             Game_Calendar.TURN_ID - ((OccupiedProvince)this.occupiedProvinces.get(j)).sinceTurnID >= GameValues.rebels.DECLARE_INDEPENDENCE_MIN_OCCUPIED_DAYS) {
/* 310 */             provinces.add(Integer.valueOf(((OccupiedProvince)this.occupiedProvinces.get(j)).p));
/* 311 */             (Game.getProvince(((OccupiedProvince)this.occupiedProvinces.get(j)).p)).aiRebelsIndependenceChecked = true;
/*     */             
/* 313 */             cleanOccupiedProvinces = (cleanOccupiedProvinces || Game_Calendar.TURN_ID - ((OccupiedProvince)this.occupiedProvinces.get(j)).sinceTurnID > GameValues.rebels.DISBAND_REBELS_ARMIES_AFTER_X_DAYS);
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 319 */         if (Game.getProvince(provID).getCivRegionID() >= 0) {
/* 320 */           for (j = provinces.size() - 1; j >= 0; j--) {
/* 321 */             if (Game.getProvince(((Integer)provinces.get(j)).intValue()).getCivRegionID() != Game.getProvince(provID).getCivRegionID()) {
/* 322 */               (Game.getProvince(((Integer)provinces.get(j)).intValue())).aiRebelsIndependenceChecked = false;
/* 323 */               provinces.remove(j);
/*     */             } 
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 329 */         for (j = provinces.size() - 1; j >= 0; j--) {
/* 330 */           for (int n = 0; n < Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvincesSize(); n++) {
/* 331 */             if (!provinces.contains(Integer.valueOf(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n))) && !(Game.getProvince(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n))).isCapital && 
/* 332 */               Game.getProvince(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n)).getCivID() == fromCivID) {
/* 333 */               boolean canBeAdded = true;
/*     */               
/* 335 */               for (int z = 0; z < Game.getProvince(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n)).getNeighboringProvincesSize(); z++) {
/* 336 */                 if (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n)).getNeighboringProvinces(z)).getCivID() == fromCivID && !provinces.contains(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n)).getNeighboringProvinces(z)))) {
/* 337 */                   canBeAdded = false;
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 342 */               if (canBeAdded) {
/* 343 */                 provinces.add(Integer.valueOf(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n)));
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 351 */         for (j = provinces.size() - 1; j > 0; j--) {
/* 352 */           if (Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvincesSize() > 0) {
/* 353 */             boolean removeProvince = true;
/*     */             
/* 355 */             for (int n = 0; n < Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvincesSize(); n++) {
/* 356 */               if (provinces.contains(Integer.valueOf(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n))) || Game.getProvince(Game.getProvince(((Integer)provinces.get(j)).intValue()).getNeighboringProvinces(n)).getCivID() == 0) {
/* 357 */                 removeProvince = false;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/* 362 */             if (removeProvince) {
/* 363 */               provinces.remove(j);
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 368 */         List<Integer> possibleCivs = new ArrayList<>();
/*     */ 
/*     */         
/* 371 */         for (int k = provinces.size() - 1; k >= 0; k--) {
/* 372 */           for (int n = 0; n < (Game.getProvince(((Integer)provinces.get(k)).intValue())).iCoresSize; n++) {
/* 373 */             if (Game.getProvince(((Integer)provinces.get(k)).intValue()).getCore(n) > 0 && Game.getCiv(Game.getProvince(((Integer)provinces.get(k)).intValue()).getCore(n)).getNumOfProvinces() <= 0 && 
/* 374 */               !possibleCivs.contains(Integer.valueOf(Game.getProvince(((Integer)provinces.get(k)).intValue()).getCore(n)))) {
/* 375 */               possibleCivs.add(Integer.valueOf(Game.getProvince(((Integer)provinces.get(k)).intValue()).getCore(n)));
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 381 */         if (possibleCivs.size() > 0) {
/* 382 */           int civID = ((Integer)possibleCivs.get(Game.oR.nextInt(possibleCivs.size()))).intValue();
/*     */           
/* 384 */           for (int n = provinces.size() - 1; n >= 0; n--) {
/* 385 */             Game.getProvince(((Integer)provinces.get(n)).intValue()).setRevulutionaryRisk(0.0F);
/* 386 */             Game.getProvince(((Integer)provinces.get(n)).intValue()).setOccupiedByCivID(0);
/* 387 */             Game.getProvince(((Integer)provinces.get(n)).intValue()).setCivID(civID);
/* 388 */             Game.getProvince(((Integer)provinces.get(n)).intValue()).addCore(civID);
/* 389 */             Game.getProvince(((Integer)provinces.get(n)).intValue()).resetSiegeData();
/*     */             
/* 391 */             removeOccupiedProvince(((Integer)provinces.get(n)).intValue());
/*     */             
/*     */             try {
/* 394 */               for (int a = Game.getProvince(((Integer)provinces.get(n)).intValue()).getArmySize() - 1; a >= 0; a--) {
/* 395 */                 if ((Game.getProvince(((Integer)provinces.get(n)).intValue()).getArmy(a)).civID < 0) {
/* 396 */                   Game.revolutionMoveUnits.removeMove((Game.getProvince(((Integer)provinces.get(n)).intValue()).getArmy(a)).key);
/* 397 */                   removeArmyPosition(((Integer)provinces.get(n)).intValue(), (Game.getProvince(((Integer)provinces.get(n)).intValue()).getArmy(a)).key);
/*     */                   
/* 399 */                   Game.getProvince(((Integer)provinces.get(n)).intValue()).removeArmy((Game.getProvince(((Integer)provinces.get(n)).intValue()).getArmy(a)).key);
/* 400 */                   a--;
/*     */                 } 
/*     */               } 
/* 403 */             } catch (Exception ex) {
/* 404 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           } 
/*     */           
/* 408 */           if (Game.getCiv(civID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(civID).getCapitalProvinceID()).getCivID() == civID) {
/* 409 */             Game.getProvince(Game.getCiv(civID).getCapitalProvinceID()).setIsCapital(true);
/*     */           } else {
/*     */             
/* 412 */             Game.getCiv(civID).moveCapital_ToLargestProvince();
/*     */           } 
/*     */           
/* 415 */           Game.getCiv(civID).setPuppetOfCivID(civID);
/*     */           
/* 417 */           Game.gameThread.addCivUpdateTotalIncomePerMonth(civID);
/* 418 */           Game.gameThread.addCivUpdateLegacyPerMonth(civID);
/* 419 */           Game.gameThread.addCivUpdateResearchPerMonth(civID);
/* 420 */           Game.gameThread.addCivUpdateArmyMaintenance(civID);
/*     */           
/* 422 */           Game.getCiv(civID).updateManpowerPerMonth();
/* 423 */           Game.getCiv(civID).updateDiplomacyPerMonth();
/*     */ 
/*     */           
/* 426 */           Game.getCiv(civID).setManpower(Math.max((Game.getCiv(civID)).fManpower, (Game.getCiv(civID)).fManpowerMax));
/* 427 */           (Game.getCiv(civID)).fGold = Math.max((Game.getCiv(civID)).fGold, (GameValues.rebels.INDEPENDENCE_GOLD + ((GameValues.rebels.INDEPENDENCE_GOLD_RANDOM > 0) ? Game.oR.nextInt(GameValues.rebels.INDEPENDENCE_GOLD_RANDOM) : 0)));
/* 428 */           (Game.getCiv(civID)).fLegacy = Math.max((Game.getCiv(civID)).fLegacy, (GameValues.rebels.INDEPENDENCE_LEGACY + ((GameValues.rebels.INDEPENDENCE_LEGACY_RANDOM > 0) ? Game.oR.nextInt(GameValues.rebels.INDEPENDENCE_LEGACY_RANDOM) : 0)));
/* 429 */           (Game.getCiv(civID)).fDiplomacy = (Game.getCiv(civID)).fDiplomacyMax;
/*     */           
/* 431 */           for (int t = 0; t < TechnologyTree.iTechnologySize; t++) {
/* 432 */             if (Game.getCiv(fromCivID).getTechResearched(t)) {
/* 433 */               Game.getCiv(civID).addTechnology(t, false);
/*     */             }
/*     */           } 
/*     */           
/* 437 */           DiplomacyManager.addTruce(fromCivID, civID);
/*     */           
/* 439 */           sentNotification(fromCivID, civID);
/*     */           
/* 441 */           Game.revolutionMoveUnits.removeAllRebelsArmiesMovingToCiv(civID);
/*     */           
/* 443 */           Game.getCiv(civID).updateProvinceBorder();
/*     */           
/* 445 */           possibleCivs.clear();
/* 446 */           provinces.clear();
/*     */           
/*     */           return;
/*     */         } 
/* 450 */         List<String> civTags = new ArrayList<>();
/*     */         int m;
/* 452 */         for (m = provinces.size() - 1; m >= 0; m--) {
/* 453 */           List<String> tTags = Game.loadSuggestedCivs(((Integer)provinces.get(m)).intValue());
/*     */           
/* 455 */           for (int n = tTags.size() - 1; n >= 0; n--) {
/* 456 */             if (!civTags.contains(tTags.get(n))) {
/* 457 */               civTags.add(tTags.get(n));
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 462 */         for (m = civTags.size() - 1; m >= 0; m--) {
/* 463 */           for (int n = 1; n < Game.getCivsSize(); n++) {
/* 464 */             if (Game.getCiv(n).getCivTag().equals(civTags.get(m))) {
/* 465 */               civTags.remove(m);
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } 
/* 471 */         if (!civTags.isEmpty()) {
/* 472 */           String toAdd = civTags.get(Game.oR.nextInt(civTags.size()));
/*     */           
/* 474 */           if (addCiv(toAdd, provinces, fromCivID)) {
/* 475 */             civTags.clear();
/* 476 */             provinces.clear();
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/* 481 */         if (GameValues.rebels.DECLARE_INDEPENDENCE_ENABLE_DIFFERENT_GOVERNMENT) {
/* 482 */           List<Integer> differentGovernment = new ArrayList<>();
/*     */           int n;
/* 484 */           for (n = 0; n < Game.ideologiesManager.getIdeologiesSize(); n++) {
/* 485 */             if (!(Game.ideologiesManager.getIdeology(n)).TRIBAL && !(Game.ideologiesManager.getIdeology(n)).REVOLUTIONISTS && !(Game.ideologiesManager.getIdeology(n)).CITY_STATE && (
/* 486 */               (Game.ideologiesManager.getIdeology(n)).REQUIRED_TECHNOLOGY < 0 || Game.getCiv(fromCivID).getTechResearched((Game.ideologiesManager.getIdeology(n)).REQUIRED_TECHNOLOGY)) && 
/* 487 */               Game.getCiv(fromCivID).getIdeologyID() != n) {
/* 488 */               differentGovernment.add(Integer.valueOf(n));
/*     */             }
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 494 */           if (differentGovernment.isEmpty()) {
/* 495 */             for (n = 0; n < Game.ideologiesManager.getIdeologiesSize(); n++) {
/* 496 */               if (!(Game.ideologiesManager.getIdeology(n)).TRIBAL && !(Game.ideologiesManager.getIdeology(n)).REVOLUTIONISTS && !(Game.ideologiesManager.getIdeology(n)).CITY_STATE && 
/* 497 */                 Game.getCiv(fromCivID).getIdeologyID() != n) {
/* 498 */                 differentGovernment.add(Integer.valueOf(n));
/*     */               }
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/* 504 */           if (!differentGovernment.isEmpty()) {
/* 505 */             String tag = (Game.getCiv(fromCivID)).realTag;
/*     */             
/* 507 */             for (int g = differentGovernment.size() - 1; g >= 0; g--) {
/* 508 */               String tTag = tag + (((Game.ideologiesManager.getIdeology(((Integer)differentGovernment.get(g)).intValue())).Extra_Tag.length() > 0) ? ("_" + (Game.ideologiesManager.getIdeology(((Integer)differentGovernment.get(g)).intValue())).Extra_Tag) : "");
/*     */               
/* 510 */               for (int i1 = 1; i1 < Game.getCivsSize(); i1++) {
/* 511 */                 if (Game.getCiv(i1).getCivTag().equals(tTag)) {
/* 512 */                   differentGovernment.remove(g);
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 518 */             if (!differentGovernment.isEmpty()) {
/* 519 */               int govID = Game.oR.nextInt(differentGovernment.size());
/*     */               
/* 521 */               tag = tag + (((Game.ideologiesManager.getIdeology(govID)).Extra_Tag.length() > 0) ? ("_" + (Game.ideologiesManager.getIdeology(govID)).Extra_Tag) : "");
/*     */               
/* 523 */               if (addCiv(tag, provinces, fromCivID)) {
/* 524 */                 civTags.clear();
/* 525 */                 provinces.clear();
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 532 */         if (cleanOccupiedProvinces) {
/*     */           try {
/* 534 */             for (m = provinces.size() - 1; m >= 0; m--) {
/* 535 */               Game.getProvince(((Integer)provinces.get(m)).intValue()).setRevulutionaryRisk(0.0F);
/* 536 */               Game.getProvince(((Integer)provinces.get(m)).intValue()).setOccupiedByCivID(0);
/* 537 */               Game.getProvince(((Integer)provinces.get(m)).intValue()).resetSiegeData();
/*     */               
/* 539 */               removeOccupiedProvince(((Integer)provinces.get(m)).intValue());
/*     */               
/*     */               try {
/* 542 */                 for (int a = Game.getProvince(((Integer)provinces.get(m)).intValue()).getArmySize() - 1; a >= 0; a--) {
/* 543 */                   if ((Game.getProvince(((Integer)provinces.get(m)).intValue()).getArmy(a)).civID < 0) {
/* 544 */                     Game.revolutionMoveUnits.removeMove((Game.getProvince(((Integer)provinces.get(m)).intValue()).getArmy(a)).key);
/* 545 */                     removeArmyPosition(((Integer)provinces.get(m)).intValue(), (Game.getProvince(((Integer)provinces.get(m)).intValue()).getArmy(a)).key);
/*     */                     
/* 547 */                     Game.getProvince(((Integer)provinces.get(m)).intValue()).removeArmy((Game.getProvince(((Integer)provinces.get(m)).intValue()).getArmy(a)).key);
/*     */                   } 
/*     */                 } 
/* 550 */               } catch (Exception ex) {
/* 551 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */             } 
/* 554 */           } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */           
/* 558 */           i = Math.min(i, this.occupiedProvinces.size() - 1);
/*     */         } 
/*     */         
/* 561 */         provinces.clear();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addCiv(String toAdd, List<Integer> provinces, int fromCivID) {
/* 569 */     Game.addCivilization(toAdd, ((Integer)provinces.get(0)).intValue(), true, true, true, true, true);
/*     */     
/* 571 */     int civID = -1;
/*     */     int j;
/* 573 */     for (j = Game.getCivsSize() - 1; j > 0; j--) {
/* 574 */       if (Game.getCiv(j).getCivTag().equals(toAdd)) {
/* 575 */         civID = j;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 580 */     if (civID > 0) {
/* 581 */       for (j = provinces.size() - 1; j >= 0; j--) {
/* 582 */         Game.getProvince(((Integer)provinces.get(j)).intValue()).setRevulutionaryRisk(0.0F);
/* 583 */         Game.getProvince(((Integer)provinces.get(j)).intValue()).setOccupiedByCivID(0);
/* 584 */         Game.getProvince(((Integer)provinces.get(j)).intValue()).resetSiegeData();
/* 585 */         Game.getProvince(((Integer)provinces.get(j)).intValue()).setCivID(civID);
/* 586 */         Game.getProvince(((Integer)provinces.get(j)).intValue()).addCore(civID);
/*     */         
/* 588 */         Game.getProvince(((Integer)provinces.get(j)).intValue()).setReligion(Game.getCiv(civID).getReligionID());
/*     */         
/* 590 */         removeOccupiedProvince(((Integer)provinces.get(j)).intValue());
/*     */         
/*     */         try {
/* 593 */           for (int a = Game.getProvince(((Integer)provinces.get(j)).intValue()).getArmySize() - 1; a >= 0; a--) {
/* 594 */             if ((Game.getProvince(((Integer)provinces.get(j)).intValue()).getArmy(a)).civID < 0) {
/* 595 */               Game.revolutionMoveUnits.removeMove((Game.getProvince(((Integer)provinces.get(j)).intValue()).getArmy(a)).key);
/* 596 */               removeArmyPosition(((Integer)provinces.get(j)).intValue(), (Game.getProvince(((Integer)provinces.get(j)).intValue()).getArmy(a)).key);
/*     */               
/* 598 */               Game.getProvince(((Integer)provinces.get(j)).intValue()).removeArmy((Game.getProvince(((Integer)provinces.get(j)).intValue()).getArmy(a)).key);
/*     */             } 
/*     */           } 
/* 601 */         } catch (Exception ex) {
/* 602 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */       
/* 606 */       Game.getCiv(civID).moveCapital_ToLargestProvince();
/*     */       
/* 608 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(civID);
/* 609 */       Game.gameThread.addCivUpdateLegacyPerMonth(civID);
/* 610 */       Game.gameThread.addCivUpdateResearchPerMonth(civID);
/* 611 */       Game.gameThread.addCivUpdateArmyMaintenance(civID);
/*     */       
/* 613 */       Game.getCiv(civID).updateManpowerPerMonth();
/* 614 */       Game.getCiv(civID).updateDiplomacyPerMonth();
/* 615 */       Game.getCiv(civID).setManpower(Math.max((Game.getCiv(civID)).fManpower, (Game.getCiv(civID)).fManpowerMax));
/*     */       
/* 617 */       (Game.getCiv(civID)).fGold = Math.max((Game.getCiv(civID)).fGold, (GameValues.rebels.INDEPENDENCE_GOLD + ((GameValues.rebels.INDEPENDENCE_GOLD_RANDOM > 0) ? Game.oR.nextInt(GameValues.rebels.INDEPENDENCE_GOLD_RANDOM) : 0)));
/* 618 */       (Game.getCiv(civID)).fLegacy = Math.max((Game.getCiv(civID)).fLegacy, (GameValues.rebels.INDEPENDENCE_LEGACY + ((GameValues.rebels.INDEPENDENCE_LEGACY_RANDOM > 0) ? Game.oR.nextInt(GameValues.rebels.INDEPENDENCE_LEGACY_RANDOM) : 0)));
/* 619 */       (Game.getCiv(civID)).fDiplomacy = (Game.getCiv(civID)).fDiplomacyMax;
/*     */       
/* 621 */       for (int t = 0; t < TechnologyTree.iTechnologySize; t++) {
/* 622 */         if (Game.getCiv(fromCivID).getTechResearched(t)) {
/* 623 */           Game.getCiv(civID).addTechnology(t, false);
/*     */         }
/*     */       } 
/*     */       
/* 627 */       DiplomacyManager.addTruce(fromCivID, civID);
/*     */       
/* 629 */       sentNotification(fromCivID, civID);
/*     */       
/* 631 */       if (Game.getCiv(civID).updateArmyRegimentSize() <= 0) {
/* 632 */         Game.mapScenarios.buildStartingArmy(civID);
/* 633 */         Game.getCiv(civID).setAdvantagePoints(Math.min(Game.getCiv(civID).getAdvantagePoints(), GameValues.rebels.INDEPENDENCE_MAX_ADVANTAGE_POINTS));
/*     */       } 
/*     */       
/* 636 */       Game.getCiv(civID).updateProvinceBorder();
/*     */       
/* 638 */       Game.revolutionMoveUnits.removeAllRebelsArmiesMovingToCiv(civID);
/*     */       
/* 640 */       Game.addSimpleTask(new Game.SimpleTask("LOAD_RULER" + civID, civID)
/*     */           {
/*     */             public void update() {
/* 643 */               RulersManager.loadRuler(this.id, Game.getCiv(this.id).getCivTag(), true);
/*     */             }
/*     */           });
/*     */       
/* 647 */       return true;
/*     */     } 
/*     */     
/* 650 */     return false;
/*     */   }
/*     */   
/*     */   public void sentNotification(int fromCivID, int civID) {
/* 654 */     if (fromCivID == Game.player.iCivID && civID < Game.getCivsSize()) {
/* 655 */       InGame_Info.iCivID = fromCivID;
/* 656 */       InGame_Info.iCivID2 = civID;
/*     */       
/* 658 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("Liberation"), Game.getCiv(civID).getCivName());
/* 659 */       InGame_Info.imgID = Images.infoUnrest;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void moveArmies() {
/*     */     try {
/* 667 */       for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_REBELS_ARMIES_STEPS; i < this.iArmyPositionSize; i += GameValues.gameUpdate.GAME_UPDATE_REBELS_ARMIES_STEPS) {
/* 668 */         if (!Game.getProvinceData4(((ArmyPosition)this.armyPosition.get(i)).provinceID).isUnderSiege()) {
/*     */ 
/*     */ 
/*     */           
/* 672 */           int armyID = Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmyKeyID(((ArmyPosition)this.armyPosition.get(i)).key);
/*     */           
/* 674 */           if (armyID >= 0) {
/* 675 */             if ((Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).iArmyRegimentSize < GameValues.siege.SIEGE_REGIMENTS_MIN) {
/* 676 */               M_Army_Remove.serializeData((Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).civID, (Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).provinceID, (Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).key);
/* 677 */               Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).removeArmy(armyID);
/*     */             }
/*     */             else {
/*     */               
/* 681 */               if ((Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).fMorale < GameValues.rebels.REBELS_MAX_MORALE) {
/* 682 */                 Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID).updateMorale_Regiments(GameValues.rebels.REBELS_MAX_MORALE, GameValues.rebels.REBELS_MORALE_RECOVERY);
/*     */               }
/*     */               
/* 685 */               if (!(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).inBattle && !(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).inMovement)
/*     */               {
/*     */                 
/* 688 */                 if (Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getSeaProvince()) {
/* 689 */                   M_Army_Remove.serializeData((Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).civID, (Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).provinceID, (Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getArmy(armyID)).key);
/* 690 */                   Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).removeArmy(((ArmyPosition)this.armyPosition.get(i)).key);
/*     */                 }
/* 692 */                 else if (Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivRegionID() >= 0) {
/* 693 */                   List<Integer> possibleToMove = new ArrayList<>();
/*     */                   
/* 695 */                   for (int r = 0; r < Game.getCiv(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivID()).getCivRegion(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivRegionID()).getProvincesSize(); r++) {
/* 696 */                     if (!Game.getProvince(Game.getCiv(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivID()).getCivRegion(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivRegionID()).getProvince(r)).isOccupied() && 
/* 697 */                       Game.getCiv(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivID()).getCivRegion(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivRegionID()).getProvince(r) != ((ArmyPosition)this.armyPosition.get(i)).provinceID) {
/* 698 */                       possibleToMove.add(Integer.valueOf(Game.getCiv(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivID()).getCivRegion(Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).getCivRegionID()).getProvince(r)));
/*     */                     }
/*     */                   } 
/*     */ 
/*     */                   
/* 703 */                   if (possibleToMove.size() > 0) {
/* 704 */                     int bestID = 0;
/* 705 */                     float bestDistance = Game.getDistanceFromProvinceToProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID, ((Integer)possibleToMove.get(bestID)).intValue());
/*     */ 
/*     */                     
/* 708 */                     for (int j = possibleToMove.size() - 1; j > 0; j--) {
/* 709 */                       float tDistance = Game.getDistanceFromProvinceToProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID, ((Integer)possibleToMove.get(j)).intValue());
/*     */                       
/* 711 */                       if (tDistance < bestDistance) {
/* 712 */                         if (Game.revolutionMoveUnits.isArmyAlreadyMoving(((ArmyPosition)this.armyPosition.get(i)).provinceID, ((Integer)possibleToMove.get(j)).intValue())) {
/* 713 */                           tDistance *= 10.0F;
/*     */                         }
/*     */                         
/* 716 */                         if (tDistance < bestDistance) {
/* 717 */                           bestDistance = tDistance;
/* 718 */                           bestID = j;
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                     
/* 723 */                     Game.revolutionMoveUnits.newMove(((ArmyPosition)this.armyPosition.get(i)).provinceID, ((Integer)possibleToMove.get(bestID)).intValue(), ((ArmyPosition)this.armyPosition.get(i)).key, 0, false);
/*     */                     
/* 725 */                     possibleToMove.clear();
/*     */                   } 
/*     */                 }  } 
/*     */             } 
/*     */           } else {
/* 730 */             this.armyPosition.remove(i);
/* 731 */             this.iArmyPositionSize = this.armyPosition.size();
/*     */             
/* 733 */             i--;
/*     */           } 
/*     */         } 
/*     */       } 
/* 737 */     } catch (Exception ex) {
/* 738 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addOccupiedProvince(int provinceID) {
/* 745 */     for (int i = this.occupiedProvinces.size() - 1; i >= 0; i--) {
/* 746 */       if (((OccupiedProvince)this.occupiedProvinces.get(i)).p == provinceID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 751 */     this.occupiedProvinces.add(new OccupiedProvince(provinceID, Game_Calendar.TURN_ID));
/*     */   }
/*     */   
/*     */   public void removeOccupiedProvince(int provinceID) {
/* 755 */     for (int i = this.occupiedProvinces.size() - 1; i >= 0; i--) {
/* 756 */       if (((OccupiedProvince)this.occupiedProvinces.get(i)).p == provinceID) {
/* 757 */         this.occupiedProvinces.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Integer> getRevolutionaryProvinces(int civID) {
/* 766 */     List<Integer> out = new ArrayList<>();
/*     */     
/* 768 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 769 */       if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getRevulutionaryRisk() > 0.0F) {
/* 770 */         out.add(Integer.valueOf(Game.getCiv(civID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */     
/* 774 */     return out;
/*     */   }
/*     */   
/*     */   public List<Integer> getRevolutionaryProvinces_Sorted(int civID) {
/* 778 */     List<Integer> list = getRevolutionaryProvinces(civID);
/* 779 */     List<Integer> out = new ArrayList<>();
/*     */     
/* 781 */     while (list.size() > 0) {
/* 782 */       int bestID = 0;
/*     */       
/* 784 */       for (int i = list.size() - 1; i > 0; i--) {
/* 785 */         if (Game.getProvince(((Integer)list.get(bestID)).intValue()).getRevulutionaryRisk() < Game.getProvince(((Integer)list.get(i)).intValue()).getRevulutionaryRisk()) {
/* 786 */           bestID = i;
/*     */         }
/*     */       } 
/*     */       
/* 790 */       out.add(list.get(bestID));
/* 791 */       list.remove(bestID);
/*     */     } 
/*     */     
/* 794 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDecreaseRevolutionaryRisk_CostGold(int nProvinceID) {
/* 800 */     return Math.max(0.0F, GameValues.province.UNREST_DECREASE_COST_GOLD * Game.getProvince(nProvinceID).getRevulutionaryRisk());
/*     */   }
/*     */   
/*     */   public float getDecreaseRevolutionaryRisk_CostLegacy(int nProvinceID) {
/* 804 */     return Math.max(0.0F, GameValues.province.UNREST_DECREASE_COST_LEGACY * Game.getProvince(nProvinceID).getRevulutionaryRisk());
/*     */   }
/*     */   
/*     */   public boolean decreaseRevolutionaryRisk(int civID, int provinceID) {
/* 808 */     if (civID != Game.getProvince(provinceID).getCivID()) {
/* 809 */       return false;
/*     */     }
/*     */     
/* 812 */     if (Game.getProvince(provinceID).getRevulutionaryRisk() <= 0.0F) {
/* 813 */       return false;
/*     */     }
/*     */     
/* 816 */     if ((Game.getCiv(civID)).fGold < GameValues.province.UNREST_DECREASE_COST_GOLD) {
/* 817 */       return false;
/*     */     }
/*     */     
/* 820 */     if ((Game.getCiv(civID)).fLegacy < GameValues.province.UNREST_DECREASE_COST_LEGACY) {
/* 821 */       return false;
/*     */     }
/*     */     
/* 824 */     float possibleToDecrease = Game.getProvince(provinceID).getRevulutionaryRisk();
/*     */     
/* 826 */     possibleToDecrease = Math.min(possibleToDecrease, (Game.getCiv(civID)).fGold / GameValues.province.UNREST_DECREASE_COST_GOLD);
/* 827 */     possibleToDecrease = Math.min(possibleToDecrease, (Game.getCiv(civID)).fLegacy / GameValues.province.UNREST_DECREASE_COST_LEGACY);
/*     */ 
/*     */     
/* 830 */     if (possibleToDecrease > 0.0F) {
/* 831 */       Game.getProvince(provinceID).setRevulutionaryRisk(Game.getProvince(provinceID).getRevulutionaryRisk() - possibleToDecrease);
/*     */       
/* 833 */       (Game.getCiv(civID)).fGold -= possibleToDecrease * GameValues.province.UNREST_DECREASE_COST_GOLD;
/* 834 */       (Game.getCiv(civID)).fLegacy -= possibleToDecrease * GameValues.province.UNREST_DECREASE_COST_LEGACY;
/*     */       
/* 836 */       if (SteamMultiManager.isHost()) {
/* 837 */         M_DecreaseRevolutionaryRisk.serializeCommand(provinceID, possibleToDecrease);
/*     */       } else {
/*     */         
/* 840 */         M_DecreaseRevolutionaryRisk.requestCommand(provinceID, possibleToDecrease);
/* 841 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 845 */     return true;
/*     */   }
/*     */   
/*     */   public static void decreaseRevolutionaryRisk_Multi(int civID, int provinceID, float decreaseValue) {
/* 849 */     if (decreaseValue > 0.0F) {
/* 850 */       Game.getProvince(provinceID).setRevulutionaryRisk(Game.getProvince(provinceID).getRevulutionaryRisk() - decreaseValue);
/*     */       
/* 852 */       (Game.getCiv(civID)).fGold -= decreaseValue * GameValues.province.UNREST_DECREASE_COST_GOLD;
/* 853 */       (Game.getCiv(civID)).fLegacy -= decreaseValue * GameValues.province.UNREST_DECREASE_COST_LEGACY;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addArmyPosition(int nProvinceID, String key) {
/*     */     try {
/* 861 */       for (int i = this.iArmyPositionSize - 1; i >= 0; i--) {
/* 862 */         if (((ArmyPosition)this.armyPosition.get(i)).provinceID == nProvinceID && ((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/* 867 */       this.armyPosition.add(new ArmyPosition(nProvinceID, key));
/* 868 */       this.iArmyPositionSize = this.armyPosition.size();
/* 869 */     } catch (Exception ex) {
/* 870 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeArmyPosition(int nProvinceID, String key) {
/*     */     try {
/* 876 */       for (int i = 0; i < this.iArmyPositionSize; i++) {
/* 877 */         if (((ArmyPosition)this.armyPosition.get(i)).provinceID == nProvinceID && ((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) {
/* 878 */           this.armyPosition.remove(i);
/* 879 */           this.iArmyPositionSize = this.armyPosition.size();
/*     */           return;
/*     */         } 
/*     */       } 
/* 883 */     } catch (Exception ex) {
/* 884 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateArmyPosition(String key, int nProvinceID) {
/*     */     try {
/* 890 */       for (int i = 0; i < this.iArmyPositionSize; i++) {
/* 891 */         if (((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) {
/* 892 */           ((ArmyPosition)this.armyPosition.get(i)).provinceID = nProvinceID;
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 897 */       this.armyPosition.add(new ArmyPosition(nProvinceID, key));
/* 898 */       this.iArmyPositionSize = this.armyPosition.size();
/* 899 */     } catch (Exception ex) {
/* 900 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\rebels\RevolutionManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */