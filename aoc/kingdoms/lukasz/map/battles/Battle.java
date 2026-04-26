/*     */ package aoc.kingdoms.lukasz.map.battles;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleResult;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ public class Battle
/*     */ {
/*     */   public String key;
/*     */   public int provinceID;
/*     */   public int roundID;
/*     */   public BattleLine attackingArmy;
/*     */   public BattleLine defendingArmy;
/*  35 */   public int posX = 0;
/*  36 */   public int posY = 0;
/*  37 */   public int battleWidth = 0;
/*     */   
/*  39 */   public int iMaxBattleWidth = 0;
/*     */   
/*  41 */   public Random battleRNG = new Random();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean battleEnded = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> attackerKeys;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> defendersKeys;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void deployArmies(List<ArmyDivision> nAttackingArmy, List<ArmyDivision> nDefendingArmy) {
/*  64 */     int maxWidth = GameValues.battle.BATTLE_MIN_BATTLE_WIDTH; int i;
/*  65 */     for (i = 0; i < nAttackingArmy.size(); i++) {
/*  66 */       maxWidth = Math.min(GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, BattleManager.getBattleWidth(((ArmyDivision)nAttackingArmy.get(i)).civID));
/*  67 */       ((ArmyDivision)nAttackingArmy.get(i)).inBattle = true;
/*     */       
/*  69 */       if (((ArmyDivision)nAttackingArmy.get(i)).inMovement) {
/*  70 */         if (((ArmyDivision)nAttackingArmy.get(i)).civID < 0) {
/*  71 */           Game.revolutionMoveUnits.updateMoveInBattle(((ArmyDivision)nAttackingArmy.get(i)).key, ((ArmyDivision)nAttackingArmy.get(i)).inBattle);
/*     */         } else {
/*     */           
/*  74 */           Game.getCiv(((ArmyDivision)nAttackingArmy.get(i)).civID).updateMoveInBattle(((ArmyDivision)nAttackingArmy.get(i)).key, ((ArmyDivision)nAttackingArmy.get(i)).inBattle);
/*     */         } 
/*     */       }
/*     */     } 
/*  78 */     for (i = 0; i < nDefendingArmy.size(); i++) {
/*  79 */       maxWidth = Math.min(GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, BattleManager.getBattleWidth(((ArmyDivision)nDefendingArmy.get(i)).civID));
/*  80 */       ((ArmyDivision)nDefendingArmy.get(i)).inBattle = true;
/*     */       
/*  82 */       if (((ArmyDivision)nDefendingArmy.get(i)).inMovement) {
/*  83 */         if (((ArmyDivision)nDefendingArmy.get(i)).civID < 0) {
/*  84 */           Game.revolutionMoveUnits.updateMoveInBattle(((ArmyDivision)nDefendingArmy.get(i)).key, ((ArmyDivision)nDefendingArmy.get(i)).inBattle);
/*     */         } else {
/*     */           
/*  87 */           Game.getCiv(((ArmyDivision)nDefendingArmy.get(i)).civID).updateMoveInBattle(((ArmyDivision)nDefendingArmy.get(i)).key, ((ArmyDivision)nDefendingArmy.get(i)).inBattle);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/*  92 */     this.iMaxBattleWidth = maxWidth;
/*     */     
/*  94 */     int sideArmyMin = Math.min(getArmyInFirstLine(nAttackingArmy), getArmyInFirstLine(nDefendingArmy));
/*     */     
/*  96 */     this.attackingArmy = new BattleLine(nAttackingArmy, maxWidth, sideArmyMin, this.key);
/*  97 */     this.defendingArmy = new BattleLine(nDefendingArmy, maxWidth, sideArmyMin, this.key);
/*     */     
/*  99 */     if (((ArmyDivision)nAttackingArmy.get(0)).armyGeneral == null) {
/* 100 */       for (int k = 0; k < nAttackingArmy.size(); k++) {
/* 101 */         if (((ArmyDivision)nAttackingArmy.get(k)).armyGeneral != null) {
/* 102 */           this.attackingArmy.armyGeneral = ((ArmyDivision)nAttackingArmy.get(k)).armyGeneral;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 108 */       this.attackingArmy.armyGeneral = ((ArmyDivision)nAttackingArmy.get(0)).armyGeneral;
/*     */     } 
/*     */     
/* 111 */     if (((ArmyDivision)nDefendingArmy.get(0)).armyGeneral == null) {
/* 112 */       for (int k = 0; k < nDefendingArmy.size(); k++) {
/* 113 */         if (((ArmyDivision)nDefendingArmy.get(k)).armyGeneral != null) {
/* 114 */           this.defendingArmy.armyGeneral = ((ArmyDivision)nDefendingArmy.get(k)).armyGeneral;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 120 */       this.defendingArmy.armyGeneral = ((ArmyDivision)nDefendingArmy.get(0)).armyGeneral;
/*     */     } 
/*     */     
/* 123 */     this.attackingArmy.iCivID = ((ArmyDivision)nAttackingArmy.get(0)).civID;
/* 124 */     this.defendingArmy.iCivID = ((ArmyDivision)nDefendingArmy.get(0)).civID;
/*     */     int j;
/* 126 */     for (j = 0; j < nAttackingArmy.size(); j++) {
/* 127 */       if (((ArmyDivision)nAttackingArmy.get(j)).armyGeneral != null) {
/* 128 */         ((ArmyDivision)nAttackingArmy.get(j)).armyGeneral.addCombatExperience(GameValues.generals.COMBAT_EXPERIENCE_JOIN_BATTLE);
/*     */       }
/*     */     } 
/*     */     
/* 132 */     for (j = 0; j < nDefendingArmy.size(); j++) {
/* 133 */       if (((ArmyDivision)nDefendingArmy.get(j)).armyGeneral != null) {
/* 134 */         ((ArmyDivision)nDefendingArmy.get(j)).armyGeneral.addCombatExperience(GameValues.generals.COMBAT_EXPERIENCE_JOIN_BATTLE);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getArmyInFirstLine(List<ArmyDivision> nArmy) {
/* 140 */     int out = 0;
/*     */     
/* 142 */     for (int j = 0, jSize = nArmy.size(); j < jSize; j++) {
/* 143 */       for (int i = 0; i < ((ArmyDivision)nArmy.get(j)).iArmyRegimentSize; i++) {
/* 144 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)((ArmyDivision)nArmy.get(j)).lArmyRegiment.get(i)).uID)).Line < 2) {
/* 145 */           out++;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBattleWidth() {
/* 156 */     return (ImageManager.getImage(Images.armyFlag).getWidth() + 3 + 2) * 2 + this.attackingArmy.textW + 10 + ImageManager.getImage(Images.battleIcon0).getWidth() + this.defendingArmy.textW + 10;
/*     */   }
/*     */   
/*     */   public final void drawBattle_Just(SpriteBatch oSB, float fAlpha) {
/* 160 */     if (Game.getProvince(this.provinceID).getDrawProvince()) {
/* 161 */       this.battleWidth = getBattleWidth();
/*     */       
/* 163 */       this.posX = getArmyPosX(this.provinceID) - this.battleWidth / 2;
/* 164 */       this.posY = getArmyPosY(this.provinceID) - (ImageManager.getImage(Images.army).getHeight() + 2) * (Game.getProvince(this.provinceID)).iBattlesInProvince++;
/*     */       
/* 166 */       if (Game.hoveredBattle.iProvinceID == this.provinceID && Game.hoveredBattle.key.equals(this.key)) {
/* 167 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.animationHover.getAlpha() / 255.0F * fAlpha));
/* 168 */         ProvinceDrawArmy.drawProvinceArmyHover(oSB, this.posX, this.posY, this.battleWidth);
/* 169 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*     */       
/* 172 */       drawBattle_Just(oSB, fAlpha, this.posX, this.posY);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void drawBattle_Just(SpriteBatch oSB, float fAlpha, int posX, int posY) {
/* 177 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 179 */     drawProvinceArmyFlag(oSB, posX, posY, this.attackingArmy.iCivID, Images.armyLeft, false);
/*     */     
/* 181 */     int nX = ImageManager.getImage(Images.armyFlag).getWidth() + 3 + 2;
/*     */     
/* 183 */     ImageManager.getImage(Images.armyPlayer0).draw2(oSB, posX + nX, posY, this.attackingArmy.textW + 10 + 
/* 184 */         ImageManager.getImage(Images.battleIcon0).getWidth() / 2, 
/* 185 */         ImageManager.getImage(Images.army).getHeight(), true, false);
/*     */     
/* 187 */     Renderer.drawText(oSB, CFG.FONT_ARMY, this.attackingArmy.text, posX + nX + this.attackingArmy.armyExtraPosX + 5, posY + 
/*     */         
/* 189 */         (int)(ImageManager.getImage(Images.armyLeft).getHeight() / 2.0F) - (int)(ProvinceDrawArmy.ARMY_HEIGHT / 2.0F), new Color(ProvinceDrawArmy.COLOR_ARMY.r, ProvinceDrawArmy.COLOR_ARMY.g, ProvinceDrawArmy.COLOR_ARMY.b, ProvinceDrawArmy.COLOR_ARMY.a * fAlpha));
/*     */ 
/*     */     
/* 192 */     nX += this.attackingArmy.textW + 10 + ImageManager.getImage(Images.battleIcon0).getWidth() / 2;
/*     */     
/* 194 */     ImageManager.getImage(Images.armyEnemy).draw2(oSB, posX + nX, posY, this.defendingArmy.textW + 10 + 
/* 195 */         ImageManager.getImage(Images.battleIcon0).getWidth() / 2, 
/* 196 */         ImageManager.getImage(Images.army).getHeight(), false, false);
/*     */     
/* 198 */     nX += ImageManager.getImage(Images.battleIcon0).getWidth() / 2;
/*     */     
/* 200 */     Renderer.drawText(oSB, CFG.FONT_ARMY, this.defendingArmy.text, posX + nX + this.defendingArmy.armyExtraPosX + 5, posY + 
/*     */         
/* 202 */         (int)(ImageManager.getImage(Images.armyLeft).getHeight() / 2.0F) - (int)(ProvinceDrawArmy.ARMY_HEIGHT / 2.0F), new Color(ProvinceDrawArmy.COLOR_ARMY.r, ProvinceDrawArmy.COLOR_ARMY.g, ProvinceDrawArmy.COLOR_ARMY.b, ProvinceDrawArmy.COLOR_ARMY.a * fAlpha));
/*     */ 
/*     */ 
/*     */     
/* 206 */     nX += this.defendingArmy.textW + 10;
/*     */     
/* 208 */     drawProvinceArmyFlag(oSB, posX + nX, posY, this.defendingArmy.iCivID, Images.armyLeft, true);
/*     */     
/* 210 */     ImageManager.getImage(BattleManager.BATTLE_IMG_ID).draw(oSB, posX + 
/* 211 */         ImageManager.getImage(Images.armyFlag).getWidth() + 3 + 2 + this.attackingArmy.textW + 10, posY + 
/* 212 */         ImageManager.getImage(Images.army).getHeight() / 2 - ImageManager.getImage(BattleManager.BATTLE_IMG_ID).getHeight() / 2);
/*     */     
/* 214 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   private static final void drawProvinceArmyFlag(SpriteBatch oSB, int nPosX, int nPosY, int nCivID, int ImageID, boolean flipX) {
/* 218 */     ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY, ImageManager.getImage(Images.armyFlag).getWidth() + 3 + 2, ImageManager.getImage(ImageID).getHeight(), flipX, false);
/*     */     
/* 220 */     if (nCivID < 0) {
/* 221 */       ImageManager.getImage(Images.rebelsFlag).draw(oSB, nPosX + 3, nPosY + 2, ImageManager.getImage(Images.armyFlag).getWidth(), ImageManager.getImage(Images.armyFlag).getHeight());
/*     */     } else {
/*     */       
/* 224 */       Game.getCiv(nCivID).getFlag().draw(oSB, nPosX + 3, nPosY + 2, ImageManager.getImage(Images.armyFlag).getWidth(), ImageManager.getImage(Images.armyFlag).getHeight());
/*     */     } 
/*     */     
/* 227 */     ImageManager.getImage(Images.armyFlag).draw(oSB, nPosX + 3, nPosY + 2);
/*     */   }
/*     */   
/*     */   public static final int getArmyPosX(int nProvinceID) {
/* 231 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale());
/*     */   }
/*     */   
/*     */   public static final int getArmyPosY(int nProvinceID) {
/* 235 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale() - ImageManager.getImage(Images.army).getHeight() - (ImageManager.getImage(Images.army).getHeight() / 2) - 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateBattle() {
/* 241 */     if (++this.roundID > GameValues.battle.BATTLE_DEPLOYMENT_PHASE_TURNS) {
/* 242 */       this.attackingArmy.updateDefeated();
/* 243 */       this.defendingArmy.updateDefeated();
/*     */       
/* 245 */       this.attackingArmy.updateDiceRoll(this.battleRNG);
/* 246 */       this.defendingArmy.updateDiceRoll(this.battleRNG);
/*     */       
/* 248 */       this.attackingArmy.updateAttack(this.defendingArmy, this.roundID, 0);
/* 249 */       this.defendingArmy.updateAttack(this.attackingArmy, this.roundID, getDefendersProvinceBonuses(this.provinceID));
/*     */       
/* 251 */       this.attackingArmy.updateCasualties();
/* 252 */       this.defendingArmy.updateCasualties();
/*     */       
/* 254 */       this.attackingArmy.updateMoraleAndRetreat();
/* 255 */       this.defendingArmy.updateMoraleAndRetreat();
/*     */       
/* 257 */       if (this.roundID % 2 == 1) {
/* 258 */         updateNumOfUnits();
/*     */       }
/*     */       
/* 261 */       this.attackingArmy.setText("" + CFG.getPrecision2(this.attackingArmy.numOfUnits / 1000.0F, 10));
/* 262 */       this.defendingArmy.setText("" + CFG.getPrecision2(this.defendingArmy.numOfUnits / 1000.0F, 10));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getDefendersProvinceBonuses(int iProvinceID) {
/* 267 */     return ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(iProvinceID).getTerrainID())).Defense + (Game.getProvince(iProvinceID)).provBonuses.DefenseBonus;
/*     */   }
/*     */   
/*     */   public final boolean endOfBattle() {
/* 271 */     return (this.attackingArmy.numOfUnits <= 0 || this.defendingArmy.numOfUnits <= 0);
/*     */   }
/*     */   
/*     */   public final boolean endOfBattle_NoAttacks() {
/* 275 */     return (this.roundID - this.attackingArmy.iLastAttackRoundID > 7 || this.roundID - this.defendingArmy.iLastAttackRoundID > 7);
/*     */   }
/*     */   
/*     */   public final void updateNumOfUnits() {
/* 279 */     this.attackingArmy.updateNumOfUnits();
/* 280 */     this.defendingArmy.updateNumOfUnits();
/*     */   }
/*     */ 
/*     */   
/*     */   public Battle() {
/* 285 */     this.attackerKeys = new ArrayList<>();
/* 286 */     this.defendersKeys = new ArrayList<>(); } public Battle(int iProvinceID, List<ArmyDivision> nAttackingArmy, List<ArmyDivision> nDefendingArmy) { this.attackerKeys = new ArrayList<>(); this.defendersKeys = new ArrayList<>(); this.key = CFG.extraRandomTag(); this.roundID = 0; this.provinceID = iProvinceID;
/*     */     long sharedBattleSeed = this.provinceID * 31L + Game.getProvince(iProvinceID).getCivID();
/*     */     this.battleRNG = new Random(sharedBattleSeed);
/* 289 */     deployArmies(nAttackingArmy, nDefendingArmy); } public final void updateBattle_Summary(boolean armyCanBeDestroyed) { boolean aggressorsWon = (this.attackingArmy.numOfUnits > this.defendingArmy.numOfUnits);
/*     */     
/* 291 */     List<Integer> outSummary = updateBattle_SummaryCasualties(aggressorsWon);
/*     */     
/* 293 */     if (SteamMultiManager.isHost()) {
/* 294 */       this.attackerKeys.clear();
/* 295 */       this.defendersKeys.clear();
/*     */       
/* 297 */       this.attackerKeys = this.attackingArmy.getBattleArmiesKeys();
/* 298 */       this.defendersKeys = this.defendingArmy.getBattleArmiesKeys();
/*     */     } 
/*     */     
/* 301 */     this.attackingArmy.updateBattle_Summary(this.provinceID, !aggressorsWon, this.roundID, armyCanBeDestroyed);
/* 302 */     this.defendingArmy.updateBattle_Summary(this.provinceID, aggressorsWon, this.roundID, armyCanBeDestroyed);
/*     */     
/* 304 */     if (SteamMultiManager.isHost()) {
/* 305 */       M_BattleResult.serializeBattle(this.provinceID, armyCanBeDestroyed, this.attackerKeys, this.defendersKeys, ((Integer)this.attackingArmy.lCivs.get(0)).intValue(), ((Integer)this.defendingArmy.lCivs.get(0)).intValue(), outSummary);
/*     */     }
/*     */     
/* 308 */     Game.getProvince(this.provinceID).updateArmyPosY(); }
/*     */ 
/*     */   
/*     */   public final List<Integer> updateBattle_SummaryCasualties(boolean aggressorsWon) {
/* 312 */     String warKey = WarManager.getWarKey(((Integer)this.attackingArmy.lCivs.get(0)).intValue(), ((Integer)this.defendingArmy.lCivs.get(0)).intValue());
/*     */     
/* 314 */     List<Integer> out = new ArrayList<>();
/*     */     
/* 316 */     if (warKey != null) {
/*     */       try {
/* 318 */         float fWarScore; this.attackingArmy.buildCasualties();
/* 319 */         this.defendingArmy.buildCasualties();
/*     */         
/*     */         int i;
/*     */         
/* 323 */         for (i = this.attackingArmy.lCivs.size() - 1; i >= 0; i--) {
/* 324 */           ((War)WarManager.lWars.get(warKey)).addCasualties(((Integer)this.attackingArmy.lCivs.get(i)).intValue(), ((Integer)this.attackingArmy.lCasualties.get(i)).intValue());
/*     */         }
/*     */         
/* 327 */         for (i = this.defendingArmy.lCivs.size() - 1; i >= 0; i--) {
/* 328 */           ((War)WarManager.lWars.get(warKey)).addCasualties(((Integer)this.defendingArmy.lCivs.get(i)).intValue(), ((Integer)this.defendingArmy.lCasualties.get(i)).intValue());
/*     */         }
/*     */         
/* 331 */         out.add(Integer.valueOf(this.attackingArmy.iCasualties));
/* 332 */         out.add(Integer.valueOf(this.defendingArmy.iCasualties));
/*     */         
/* 334 */         if (aggressorsWon) {
/* 335 */           fWarScore = Math.min(this.defendingArmy.iCasualties * GameValues.battle.BATTLE_WAR_SCORE_CASUALTIES / (this.defendingArmy.getCivsRegimentsLimit() * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), GameValues.battle.BATTLE_WAR_SCORE_MAX);
/* 336 */           fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd(fWarScore, ((Integer)this.attackingArmy.lCivs.get(0)).intValue(), ((Integer)this.defendingArmy.lCivs.get(0)).intValue());
/*     */           
/* 338 */           if (((War)WarManager.lWars.get(warKey)).isAggressor(((Integer)this.attackingArmy.lCivs.get(0)).intValue())) {
/* 339 */             ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 340 */             ((War)WarManager.lWars.get(warKey)).warScoreFromBattles += fWarScore;
/*     */             
/* 342 */             out.add(Integer.valueOf((int)(fWarScore * 10000.0F)));
/*     */           } else {
/*     */             
/* 345 */             ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 346 */             ((War)WarManager.lWars.get(warKey)).warScoreFromBattles -= fWarScore;
/*     */             
/* 348 */             out.add(Integer.valueOf(-((int)(fWarScore * 10000.0F))));
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 353 */           this.attackingArmy.updateMoraleEndOfBattle(GameValues.battle.BATTLE_MIN_MORALE_VICTORIOUS_ARMY);
/* 354 */           this.defendingArmy.updateMoraleEndOfBattle(GameValues.battle.BATTLE_MIN_MORALE_DEFEATED_ARMY);
/*     */         } else {
/*     */           
/* 357 */           fWarScore = Math.min(this.attackingArmy.iCasualties * GameValues.battle.BATTLE_WAR_SCORE_CASUALTIES / (this.attackingArmy.getCivsRegimentsLimit() * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), GameValues.battle.BATTLE_WAR_SCORE_MAX);
/* 358 */           fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd(fWarScore, ((Integer)this.attackingArmy.lCivs.get(0)).intValue(), ((Integer)this.defendingArmy.lCivs.get(0)).intValue());
/*     */           
/* 360 */           if (((War)WarManager.lWars.get(warKey)).isAggressor(((Integer)this.defendingArmy.lCivs.get(0)).intValue())) {
/* 361 */             ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 362 */             ((War)WarManager.lWars.get(warKey)).warScoreFromBattles += fWarScore;
/*     */             
/* 364 */             out.add(Integer.valueOf((int)(fWarScore * 10000.0F)));
/*     */           } else {
/*     */             
/* 367 */             ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 368 */             ((War)WarManager.lWars.get(warKey)).warScoreFromBattles -= fWarScore;
/*     */             
/* 370 */             out.add(Integer.valueOf(-((int)(fWarScore * 10000.0F))));
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 375 */           this.attackingArmy.updateMoraleEndOfBattle(GameValues.battle.BATTLE_MIN_MORALE_DEFEATED_ARMY);
/* 376 */           this.defendingArmy.updateMoraleEndOfBattle(GameValues.battle.BATTLE_MIN_MORALE_VICTORIOUS_ARMY);
/*     */         } 
/*     */         
/* 379 */         if (this.attackingArmy.isInBattleCiv(Game.player.iCivID) || this.defendingArmy.isInBattleCiv(Game.player.iCivID)) {
/* 380 */           boolean battleWon = false;
/*     */           
/* 382 */           if (aggressorsWon && this.attackingArmy.isInBattleCiv(Game.player.iCivID)) {
/* 383 */             battleWon = true;
/* 384 */           } else if (!aggressorsWon && this.defendingArmy.isInBattleCiv(Game.player.iCivID)) {
/* 385 */             battleWon = true;
/*     */           } 
/*     */           
/* 388 */           String notificationKey = CFG.extraRandomTag();
/*     */           
/* 390 */           Game.player.addNotification(new Notification(Notification.Notification_Type.BATTLE_REPORT, (battleWon ? Game.lang.get("BattleWon") : Game.lang.get("BattleLost")) + ": " + Game.getProvince(this.provinceID).getProvinceName(), Images.battle, Game_Calendar.TURN_ID, battleWon ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED, notificationKey, this.provinceID));
/*     */           
/* 392 */           Game.player.addBattleReport(new BattleReport(notificationKey, this.provinceID, fWarScore, aggressorsWon, battleWon, Game_Calendar.TURN_ID, new BattleReport.CivReport(((Integer)this.attackingArmy.lCivs
/*     */                   
/* 394 */                   .get(0)).intValue(), this.attackingArmy.numOfUnits + this.attackingArmy.iCasualties + this.attackingArmy.iRetreated, this.attackingArmy.iCasualties, this.attackingArmy.iRetreated), new BattleReport.CivReport(((Integer)this.defendingArmy.lCivs
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 400 */                   .get(0)).intValue(), this.defendingArmy.numOfUnits + this.defendingArmy.iCasualties + this.defendingArmy.iRetreated, this.defendingArmy.iCasualties, this.defendingArmy.iRetreated)));
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 406 */       catch (Exception ex) {
/* 407 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 411 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInBattle(String key) {
/* 417 */     if (this.attackingArmy.isInBattleArmy(key)) {
/* 418 */       return true;
/*     */     }
/* 420 */     if (this.defendingArmy.isInBattleArmy(key)) {
/* 421 */       return true;
/*     */     }
/*     */     
/* 424 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\battles\Battle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */