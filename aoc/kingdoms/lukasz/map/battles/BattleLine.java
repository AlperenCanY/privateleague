/*      */ package aoc.kingdoms.lukasz.map.battles;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Random;
/*      */ 
/*      */ public class BattleLine
/*      */ {
/*      */   public String text;
/*      */   public int textW;
/*      */   public int armyExtraPosX;
/*   23 */   public int numOfUnits = 0;
/*   24 */   public int numOfUnitsOnBattlefield = 0;
/*   25 */   public int iCasualties = 0;
/*   26 */   public int iRetreated = 0;
/*   27 */   public int inReserve = 0;
/*      */   
/*   29 */   public float fMorale = 0.0F;
/*      */   
/*   31 */   public int diceRollGeneral = 0;
/*      */   
/*   33 */   public int iLastAttackRoundID = 0;
/*      */   
/*   35 */   public int iCivID = 0;
/*   36 */   public ArmyGeneral armyGeneral = null;
/*      */   
/*   38 */   public List<BattleRegiment> firstLine = new ArrayList<>();
/*   39 */   public List<BattleRegiment> secondLine = new ArrayList<>();
/*   40 */   public List<BattleRegiment> reserveFirstLine = new ArrayList<>();
/*   41 */   public List<BattleRegiment> reserveSecondLine = new ArrayList<>();
/*   42 */   public List<BattleRegiment> defeated = new ArrayList<>();
/*      */   
/*   44 */   public List<Integer> lCivs = new ArrayList<>();
/*   45 */   public List<Integer> lCasualties = new ArrayList<>();
/*   46 */   public List<String> lDefeatedArmyDivisionKeys = new ArrayList<>(); public List<String> armyDivisionsKeys;
/*      */   public void updateLoaded_Load() {
/*      */     try {
/*      */       int i;
/*   50 */       for (i = this.firstLine.size() - 1; i >= 0; i--) {
/*   51 */         if (this.firstLine.get(i) != null) {
/*   52 */           ((BattleRegiment)this.firstLine.get(i)).l = 1;
/*      */         }
/*      */       } 
/*      */       
/*   56 */       for (i = this.secondLine.size() - 1; i >= 0; i--) {
/*   57 */         if (this.secondLine.get(i) != null) {
/*   58 */           ((BattleRegiment)this.secondLine.get(i)).l = 1;
/*      */         }
/*      */       } 
/*      */       
/*   62 */       for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/*   63 */         if (this.reserveFirstLine.get(i) != null) {
/*   64 */           ((BattleRegiment)this.reserveFirstLine.get(i)).l = 1;
/*      */         }
/*      */       } 
/*      */       
/*   68 */       for (i = this.reserveSecondLine.size() - 1; i >= 0; i--) {
/*   69 */         if (this.reserveSecondLine.get(i) != null) {
/*   70 */           ((BattleRegiment)this.reserveSecondLine.get(i)).l = 1;
/*      */         }
/*      */       } 
/*      */       
/*   74 */       for (i = this.defeated.size() - 1; i >= 0; i--) {
/*   75 */         if (this.defeated.get(i) != null) {
/*   76 */           ((BattleRegiment)this.defeated.get(i)).l = 1;
/*      */         }
/*      */       } 
/*   79 */     } catch (Exception ex) {
/*   80 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void updateInBattle_Load(int provinceID) {
/*   85 */     List<String> armyKeys = getBattleArmiesKeys();
/*      */     
/*   87 */     for (int i = armyKeys.size() - 1; i >= 0; i--) {
/*   88 */       int armyID = Game.getProvince(provinceID).getArmyKeyID(armyKeys.get(i));
/*      */       
/*   90 */       if (armyID >= 0) {
/*   91 */         (Game.getProvince(provinceID).getArmy(armyID)).inBattle = true;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public List<String> getBattleArmiesKeys() {
/*   97 */     List<String> armyKeys = new ArrayList<>();
/*      */     int i;
/*   99 */     for (i = this.firstLine.size() - 1; i >= 0; i--) {
/*  100 */       if (this.firstLine.get(i) != null && !armyKeys.contains(((BattleRegiment)this.firstLine.get(i)).aK)) {
/*  101 */         armyKeys.add(((BattleRegiment)this.firstLine.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/*  105 */     for (i = this.secondLine.size() - 1; i >= 0; i--) {
/*  106 */       if (this.secondLine.get(i) != null && !armyKeys.contains(((BattleRegiment)this.secondLine.get(i)).aK)) {
/*  107 */         armyKeys.add(((BattleRegiment)this.secondLine.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/*  111 */     for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/*  112 */       if (!armyKeys.contains(((BattleRegiment)this.reserveFirstLine.get(i)).aK)) {
/*  113 */         armyKeys.add(((BattleRegiment)this.reserveFirstLine.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/*  117 */     for (i = this.reserveSecondLine.size() - 1; i >= 0; i--) {
/*  118 */       if (!armyKeys.contains(((BattleRegiment)this.reserveSecondLine.get(i)).aK)) {
/*  119 */         armyKeys.add(((BattleRegiment)this.reserveSecondLine.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/*  123 */     for (i = this.defeated.size() - 1; i >= 0; i--) {
/*  124 */       if (!armyKeys.contains(((BattleRegiment)this.defeated.get(i)).aK)) {
/*  125 */         armyKeys.add(((BattleRegiment)this.defeated.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/*  129 */     return armyKeys;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void joinBattle(ArmyDivision armyDivision, int iMaxBattleWidth, String battleKey) {
/*  265 */     List<BattleRegiment> tempLine0 = new ArrayList<>();
/*  266 */     List<BattleRegiment> tempLine2 = new ArrayList<>();
/*      */     
/*  268 */     addCiv(armyDivision.civID, battleKey);
/*      */     
/*  270 */     armyDivision.inBattle = true;
/*  271 */     if (armyDivision.inMovement) {
/*  272 */       if (armyDivision.civID < 0) {
/*  273 */         Game.revolutionMoveUnits.updateMoveInBattle(armyDivision.key, armyDivision.inBattle);
/*      */       } else {
/*      */         
/*  276 */         Game.getCiv(armyDivision.civID).updateMoveInBattle(armyDivision.key, armyDivision.inBattle);
/*      */       } 
/*      */     }
/*      */     
/*  280 */     if (this.armyGeneral == null && 
/*  281 */       armyDivision.armyGeneral != null) {
/*  282 */       this.armyGeneral = armyDivision.armyGeneral;
/*      */     }
/*      */ 
/*      */     
/*  286 */     if (armyDivision.armyGeneral != null) {
/*  287 */       armyDivision.armyGeneral.addCombatExperience(GameValues.generals.COMBAT_EXPERIENCE_JOIN_BATTLE);
/*      */     }
/*      */     
/*  290 */     for (int i = 0; i < armyDivision.iArmyRegimentSize; i++) {
/*  291 */       this.numOfUnits += ((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).num;
/*      */       
/*  293 */       switch (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line) { case 0:
/*      */         case 1:
/*  295 */           tempLine0.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(i), armyDivision.key));
/*      */           break;
/*      */         default:
/*  298 */           tempLine2.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(i), armyDivision.key));
/*      */           break; }
/*      */ 
/*      */     
/*      */     } 
/*  303 */     int tRegID = 1;
/*      */     
/*  305 */     while (tempLine0.size() > 0) {
/*  306 */       ((BattleRegiment)tempLine0.get(0)).rn = tRegID++;
/*  307 */       this.inReserve += ((BattleRegiment)tempLine0.get(0)).aR.num;
/*      */       
/*  309 */       this.reserveFirstLine.add(tempLine0.get(0));
/*  310 */       tempLine0.remove(0);
/*      */     } 
/*      */     
/*  313 */     while (tempLine2.size() > 0) {
/*  314 */       ((BattleRegiment)tempLine2.get(0)).rn = tRegID++;
/*  315 */       this.inReserve += ((BattleRegiment)tempLine2.get(0)).aR.num;
/*      */       
/*  317 */       this.reserveSecondLine.add(tempLine2.get(0));
/*  318 */       tempLine2.remove(0);
/*      */     } 
/*      */     
/*      */     try {
/*  322 */       for (int j = 0; j < iMaxBattleWidth && this.reserveFirstLine.size() > 0; j++) {
/*  323 */         if (this.firstLine.get(BattleManager.FILL_ORDER[j]) == null) {
/*  324 */           this.firstLine.set(BattleManager.FILL_ORDER[j], this.reserveFirstLine.get(0));
/*  325 */           this.inReserve -= ((BattleRegiment)this.reserveFirstLine.get(0)).aR.num;
/*  326 */           this.numOfUnitsOnBattlefield += ((BattleRegiment)this.reserveFirstLine.get(0)).aR.num;
/*  327 */           this.reserveFirstLine.remove(0);
/*      */         } 
/*      */       } 
/*  330 */     } catch (Exception ex) {
/*  331 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     try {
/*      */       int j;
/*  335 */       for (j = 0; j < iMaxBattleWidth && this.reserveSecondLine.size() > 0; j++) {
/*  336 */         if (this.secondLine.get(BattleManager.FILL_ORDER[j]) == null) {
/*  337 */           this.secondLine.set(BattleManager.FILL_ORDER[j], this.reserveSecondLine.get(0));
/*  338 */           this.inReserve -= ((BattleRegiment)this.reserveSecondLine.get(0)).aR.num;
/*  339 */           this.numOfUnitsOnBattlefield += ((BattleRegiment)this.reserveSecondLine.get(0)).aR.num;
/*  340 */           this.reserveSecondLine.remove(0);
/*      */         } 
/*      */       } 
/*      */       
/*  344 */       for (j = 0; j < iMaxBattleWidth && this.reserveSecondLine.size() > 0; j++) {
/*  345 */         if (this.firstLine.get(BattleManager.FILL_ORDER[j]) == null) {
/*  346 */           this.firstLine.set(BattleManager.FILL_ORDER[j], this.reserveSecondLine.get(0));
/*  347 */           this.inReserve -= ((BattleRegiment)this.reserveSecondLine.get(0)).aR.num;
/*  348 */           this.numOfUnitsOnBattlefield += ((BattleRegiment)this.reserveSecondLine.get(0)).aR.num;
/*  349 */           this.reserveSecondLine.remove(0);
/*      */         } 
/*      */       } 
/*  352 */     } catch (Exception ex) {
/*  353 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  356 */     setText("" + CFG.getPrecision2(this.numOfUnits / 1000.0F, 10));
/*      */   }
/*      */   
/*      */   public void setText(String sText) {
/*  360 */     this.text = sText;
/*      */     
/*  362 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/*  364 */     glyphLayout.setText(Renderer.fontArmy_GlyphLayout, sText);
/*  365 */     int tX = (int)glyphLayout.width;
/*      */     
/*  367 */     glyphLayout.setText(Renderer.fontArmy_GlyphLayout, (sText.length() > 2) ? sText : "999");
/*  368 */     this.textW = (int)glyphLayout.width;
/*      */     
/*  370 */     this.armyExtraPosX = Math.max(0, this.textW / 2 - tX / 2);
/*      */   }
/*      */   
/*      */   public void addCiv(int iCivID, String battleKey) {
/*  374 */     for (int i = 0, iSize = this.lCivs.size(); i < iSize; i++) {
/*  375 */       if (((Integer)this.lCivs.get(i)).intValue() == iCivID) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  380 */     this.lCivs.add(Integer.valueOf(iCivID));
/*      */     
/*  382 */     Game.getCiv(iCivID).addInBattles(battleKey);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAllArmiesNotInBattle(int provinceID) {
/*  388 */     List<String> armyKeys = getBattleArmiesKeys();
/*      */     
/*  390 */     for (int i = armyKeys.size() - 1; i >= 0; i--) {
/*      */       try {
/*  392 */         ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKeys.get(i));
/*      */         
/*  394 */         if (armyDivision != null) {
/*  395 */           armyDivision.inBattle = false;
/*      */         }
/*  397 */       } catch (Exception ex) {
/*  398 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void removeCivsInBattle(String battleKey) {
/*  404 */     for (int i = 0, iSize = this.lCivs.size(); i < iSize; i++) {
/*  405 */       Game.getCiv(((Integer)this.lCivs.get(i)).intValue()).removeInBattles(battleKey);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateNumOfUnits() {
/*  412 */     this.numOfUnits = 0;
/*      */     int i;
/*  414 */     for (i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  415 */       if (this.firstLine.get(i) != null) {
/*  416 */         this.numOfUnits += ((BattleRegiment)this.firstLine.get(i)).aR.num;
/*      */       }
/*      */       
/*  419 */       if (this.secondLine.get(i) != null) {
/*  420 */         this.numOfUnits += ((BattleRegiment)this.secondLine.get(i)).aR.num;
/*      */       }
/*      */     } 
/*      */     
/*  424 */     for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/*  425 */       this.numOfUnits += ((BattleRegiment)this.reserveFirstLine.get(i)).aR.num;
/*      */     }
/*      */     
/*  428 */     for (i = this.reserveSecondLine.size() - 1; i >= 0; i--)
/*  429 */       this.numOfUnits += ((BattleRegiment)this.reserveSecondLine.get(i)).aR.num; 
/*      */   }
/*      */   
/*      */   public final void updateBattle_Summary(int iProvinceID, boolean haveToRetreat, int iRoundID, boolean armyCanBeDestroyed) {
/*      */     int i;
/*  434 */     for (i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  435 */       if (this.firstLine.get(i) != null) {
/*  436 */         ((BattleRegiment)this.firstLine.get(i)).aR.num += ((BattleRegiment)this.firstLine.get(i)).re;
/*      */ 
/*      */         
/*  439 */         if (((BattleRegiment)this.firstLine.get(i)).l > 0) {
/*  440 */           Game.getProvince(iProvinceID).updateArmy_AfterBattle(((BattleRegiment)this.firstLine.get(i)).aK, ((BattleRegiment)this.firstLine.get(i)).aR.key, ((BattleRegiment)this.firstLine.get(i)).aR.num, ((BattleRegiment)this.firstLine.get(i)).aR.mo);
/*      */         }
/*      */       } 
/*      */       
/*  444 */       if (this.secondLine.get(i) != null) {
/*  445 */         ((BattleRegiment)this.secondLine.get(i)).aR.num += ((BattleRegiment)this.secondLine.get(i)).re;
/*      */ 
/*      */         
/*  448 */         if (((BattleRegiment)this.secondLine.get(i)).l > 0) {
/*  449 */           Game.getProvince(iProvinceID).updateArmy_AfterBattle(((BattleRegiment)this.secondLine.get(i)).aK, ((BattleRegiment)this.secondLine.get(i)).aR.key, ((BattleRegiment)this.secondLine.get(i)).aR.num, ((BattleRegiment)this.secondLine.get(i)).aR.mo);
/*      */         }
/*      */       } 
/*      */     } 
/*      */     int iSize;
/*  454 */     for (i = 0, iSize = this.defeated.size(); i < iSize; i++) {
/*  455 */       ((BattleRegiment)this.defeated.get(i)).aR.num = ((BattleRegiment)this.defeated.get(i)).re;
/*      */ 
/*      */       
/*  458 */       if (((BattleRegiment)this.defeated.get(i)).l > 0) {
/*  459 */         Game.getProvince(iProvinceID).updateArmy_AfterBattle(((BattleRegiment)this.defeated.get(i)).aK, ((BattleRegiment)this.defeated.get(i)).aR.key, ((BattleRegiment)this.defeated.get(i)).aR.num, ((BattleRegiment)this.defeated.get(i)).aR.mo);
/*      */       }
/*      */     } 
/*      */     
/*      */     try {
/*  464 */       this.armyDivisionsKeys.clear();
/*      */       try {
/*  466 */         for (i = 0, iSize = this.firstLine.size(); i < iSize; i++) {
/*  467 */           if (this.firstLine.get(i) != null) {
/*  468 */             addArmyDivisionKey(((BattleRegiment)this.firstLine.get(i)).aK);
/*      */           }
/*      */         } 
/*  471 */       } catch (Exception ex) {
/*  472 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       try {
/*  475 */         for (i = 0, iSize = this.secondLine.size(); i < iSize; i++) {
/*  476 */           if (this.secondLine.get(i) != null) {
/*  477 */             addArmyDivisionKey(((BattleRegiment)this.secondLine.get(i)).aK);
/*      */           }
/*      */         } 
/*  480 */       } catch (Exception ex) {
/*  481 */         CFG.exceptionStack(ex);
/*      */       } 
/*  483 */       for (i = 0, iSize = this.reserveFirstLine.size(); i < iSize; i++) {
/*  484 */         addArmyDivisionKey(((BattleRegiment)this.reserveFirstLine.get(i)).aK);
/*      */       }
/*  486 */       for (i = 0, iSize = this.reserveSecondLine.size(); i < iSize; i++) {
/*  487 */         addArmyDivisionKey(((BattleRegiment)this.reserveSecondLine.get(i)).aK);
/*      */       }
/*  489 */       for (i = 0, iSize = this.defeated.size(); i < iSize; i++) {
/*  490 */         addArmyDivisionKey(((BattleRegiment)this.defeated.get(i)).aK);
/*      */       }
/*      */       
/*  493 */       for (i = this.armyDivisionsKeys.size() - 1; i >= 0; i--) {
/*  494 */         Game.getProvince(iProvinceID).updateArmy_BattleSummary(this.armyDivisionsKeys.get(i));
/*      */       }
/*      */       
/*  497 */       this.armyDivisionsKeys.clear();
/*  498 */     } catch (Exception ex) {
/*  499 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  502 */     if (!haveToRetreat && this.armyGeneral != null) {
/*  503 */       this.armyGeneral.addCombatExperience(
/*  504 */           Math.min(GameValues.generals.COMBAT_EXPERIENCE_BATTLE_WON_LIMIT, Math.min(GameValues.generals.COMBAT_EXPERIENCE_BATTLE_WON_LIMIT_PER_DAY_OF_BATTLE * (iRoundID + 1), GameValues.generals.COMBAT_EXPERIENCE_BATTLE_WON_EXPERIENCE_PER_DAY_OF_BATTLE * (iRoundID + 1) + GameValues.generals.COMBAT_EXPERIENCE_BATTLE_WON_MIN)));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  510 */     if (haveToRetreat) {
/*  511 */       int extraArmyY = 0;
/*      */       
/*  513 */       buildArmyDivisionsKeys();
/*      */       
/*  515 */       if (armyCanBeDestroyed && iRoundID < GameValues.battle.BATTLE_ARMY_DESTROYED_ROUND_ID) {
/*  516 */         for (int j = 0; j < this.lDefeatedArmyDivisionKeys.size(); j++) {
/*  517 */           Game.getProvince(iProvinceID).armyDestroyed(this.lDefeatedArmyDivisionKeys.get(j));
/*      */         }
/*      */       } else {
/*      */         
/*  521 */         for (int j = 0; j < this.lDefeatedArmyDivisionKeys.size(); j++) {
/*  522 */           ArmyDivision armyRetreat = Game.getProvince(iProvinceID).getArmy(this.lDefeatedArmyDivisionKeys.get(j));
/*  523 */           if (armyRetreat != null && (
/*  524 */             armyRetreat.iArmy / ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * armyRetreat.iArmyRegimentSize) < GameValues.battle.BATTLE_ARMY_DESTROYED_IF_MANPOWER_PERC_BELOW) {
/*  525 */             Game.getProvince(iProvinceID).armyDestroyed(this.lDefeatedArmyDivisionKeys.get(j));
/*      */           
/*      */           }
/*      */           else {
/*      */ 
/*      */             
/*  531 */             int result = Game.getProvince(iProvinceID).armyRetreat(this.lDefeatedArmyDivisionKeys.get(j), extraArmyY);
/*      */             
/*  533 */             if (result < 0) {
/*  534 */               Game.getProvince(iProvinceID).armyDestroyed(this.lDefeatedArmyDivisionKeys.get(j));
/*      */             } else {
/*      */               
/*  537 */               extraArmyY = result;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*  544 */   public BattleLine() { this.armyDivisionsKeys = new ArrayList<>(); } public BattleLine(List<ArmyDivision> lineArmy, int maxWidth, int sideArmyBegin, String battleKey) { this.armyDivisionsKeys = new ArrayList<>(); for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) { this.firstLine.add(null); this.secondLine.add(null); }  this.numOfUnits = 0; this.numOfUnitsOnBattlefield = 0; List<BattleRegiment> tempLine0 = new ArrayList<>(); List<BattleRegiment> tempLine1 = new ArrayList<>(); List<BattleRegiment> tempLine2 = new ArrayList<>(); for (int j = 0, jSize = lineArmy.size(); j < jSize; j++) { addCiv(((ArmyDivision)lineArmy.get(j)).civID, battleKey); for (int m = 0; m < ((ArmyDivision)lineArmy.get(j)).iArmyRegimentSize; m++) { if (((ArmyRegiment)((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m)).num > 0) { this.numOfUnits += ((ArmyRegiment)((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m)).num; switch (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m)).uID)).Line) { case 0: tempLine0.add(new BattleRegiment(((ArmyDivision)lineArmy.get(j)).civID, ((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m), ((ArmyDivision)lineArmy.get(j)).key)); break;
/*      */             case 1: tempLine1.add(new BattleRegiment(((ArmyDivision)lineArmy.get(j)).civID, ((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m), ((ArmyDivision)lineArmy.get(j)).key)); break;
/*      */             default:
/*  547 */               tempLine2.add(new BattleRegiment(((ArmyDivision)lineArmy.get(j)).civID, ((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m), ((ArmyDivision)lineArmy.get(j)).key)); break; }  } else { this.defeated.add(new BattleRegiment(((ArmyDivision)lineArmy.get(j)).civID, ((ArmyDivision)lineArmy.get(j)).lArmyRegiment.get(m), ((ArmyDivision)lineArmy.get(j)).key)); }  }  }  int firstAdded = 0; int sideArmyWidth = Math.min(maxWidth - (int)(maxWidth * GameValues.battle.BATTLE_SIDES_RATIO), sideArmyBegin); while (firstAdded < maxWidth && (tempLine0.size() > 0 || tempLine1.size() > 0)) { boolean sideArmy = (firstAdded >= sideArmyWidth); if (!sideArmy && tempLine0.size() > 0) { this.firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine0.get(0)); tempLine0.remove(0); continue; }  if (tempLine1.size() > 0) { this.firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine1.get(0)); tempLine1.remove(0); continue; }  if (tempLine0.size() > 0) { this.firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine0.get(0)); tempLine0.remove(0); }  }  int secondAdded = 0; while (secondAdded < maxWidth && tempLine2.size() > 0) { if (tempLine2.size() > 0) { if (this.firstLine.get(BattleManager.FILL_ORDER[secondAdded]) == null) { this.firstLine.set(BattleManager.FILL_ORDER[secondAdded], tempLine2.get(0)); } else { this.secondLine.set(BattleManager.FILL_ORDER[secondAdded++], tempLine2.get(0)); }  tempLine2.remove(0); }  }  while (tempLine0.size() > 0) { this.reserveFirstLine.add(tempLine0.get(0)); tempLine0.remove(0); }  while (tempLine1.size() > 0) { this.reserveFirstLine.add(tempLine1.get(0)); tempLine1.remove(0); }  while (tempLine2.size() > 0) { this.reserveSecondLine.add(tempLine2.get(0)); tempLine2.remove(0); }  int tRegID = 1; int k; for (k = 0; k < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; k++) { if (this.firstLine.get(BattleManager.FILL_ORDER[k]) != null) { ((BattleRegiment)this.firstLine.get(BattleManager.FILL_ORDER[k])).rn = tRegID++; this.numOfUnitsOnBattlefield += ((BattleRegiment)this.firstLine.get(BattleManager.FILL_ORDER[k])).aR.num; }  }  for (k = 0; k < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; k++) { if (this.secondLine.get(BattleManager.FILL_ORDER[k]) != null) { ((BattleRegiment)this.secondLine.get(BattleManager.FILL_ORDER[k])).rn = tRegID++; this.numOfUnitsOnBattlefield += ((BattleRegiment)this.secondLine.get(BattleManager.FILL_ORDER[k])).aR.num; }  }  this.inReserve = 0; int nReserveSize; for (k = 0, nReserveSize = this.reserveFirstLine.size(); k < nReserveSize; k++) { ((BattleRegiment)this.reserveFirstLine.get(k)).rn = tRegID++; this.inReserve += ((BattleRegiment)this.reserveFirstLine.get(k)).aR.num; }  for (k = 0, nReserveSize = this.reserveSecondLine.size(); k < nReserveSize; k++) { ((BattleRegiment)this.reserveSecondLine.get(k)).rn = tRegID++; this.inReserve += ((BattleRegiment)this.reserveSecondLine.get(k)).aR.num; }  setText("" + CFG.getPrecision2(this.numOfUnits / 1000.0F, 10)); updateAverageMoraleOnBattleField(); } public final void addArmyDivisionKey(String key) { for (int i = this.armyDivisionsKeys.size() - 1; i >= 0; i--) {
/*  548 */       if (((String)this.armyDivisionsKeys.get(i)).equals(key)) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  553 */     this.armyDivisionsKeys.add(key); }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateDiceRoll(Random battleRNG) {
/*  559 */     this.diceRollGeneral = 1 + battleRNG.nextInt(GameValues.battle.BATTLE_MAX_DICE_ROLL);
/*      */     
/*  561 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  562 */       if (this.firstLine.get(i) != null) {
/*  563 */         ((BattleRegiment)this.firstLine.get(i)).d = battleRNG.nextInt(GameValues.battle.BATTLE_MAX_DICE_ROLL_REGIMENT);
/*      */       }
/*      */       
/*  566 */       if (this.secondLine.get(i) != null) {
/*  567 */         ((BattleRegiment)this.secondLine.get(i)).d = battleRNG.nextInt(GameValues.battle.BATTLE_MAX_DICE_ROLL_REGIMENT);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateAttack(BattleLine nAttacking, int iRoundID, int iDefense) {
/*  575 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  576 */       if (this.firstLine.get(i) != null) {
/*  577 */         ((BattleRegiment)this.firstLine.get(i)).cL = 0;
/*      */       }
/*      */     } 
/*      */     
/*  581 */     int generalExtraCasualties = 0;
/*      */     
/*  583 */     if (nAttacking.armyGeneral != null) {
/*  584 */       if (this.armyGeneral != null) {
/*  585 */         generalExtraCasualties = Math.max(0, nAttacking.armyGeneral.getAttack() - this.armyGeneral.getDefense() - iDefense);
/*      */       } else {
/*      */         
/*  588 */         generalExtraCasualties = Math.max(0, nAttacking.armyGeneral.getAttack() - iDefense);
/*      */       } 
/*      */     }
/*      */     int j;
/*  592 */     for (j = 0; j < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; j++) {
/*  593 */       if (nAttacking.firstLine.get(j) != null) {
/*  594 */         float fArmyPercLeft = ((BattleRegiment)nAttacking.firstLine.get(j)).aR.num / ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*      */         
/*  596 */         if (this.firstLine.get(j) != null && ((BattleRegiment)this.firstLine.get(j)).aR.num > 0) {
/*  597 */           ((BattleRegiment)this.firstLine.get(j)).cL += getAttackCasualties(iRoundID, generalExtraCasualties, fArmyPercLeft, ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  598 */               .get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.aID)).getAttack(((BattleRegiment)nAttacking.firstLine.get(j)).c) / (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  599 */               .get(((BattleRegiment)this.firstLine.get(j)).aR.uID)).get(((BattleRegiment)this.firstLine.get(j)).aR.aID)).getDefense(((BattleRegiment)this.firstLine.get(j)).c) + iDefense), ((BattleRegiment)nAttacking.firstLine
/*  600 */               .get(j)).c);
/*      */ 
/*      */           
/*  603 */           this.iLastAttackRoundID = iRoundID;
/*      */         } else {
/*      */           
/*  606 */           for (int k = 1; k < ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.aID)).AttackRange + 1; k++) {
/*  607 */             if (j + k < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH && this.firstLine.get(j + k) != null && ((BattleRegiment)this.firstLine.get(j + k)).aR.num > 0) {
/*  608 */               ((BattleRegiment)this.firstLine.get(j + k)).cL += getAttackCasualties(iRoundID, generalExtraCasualties, fArmyPercLeft, ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  609 */                   .get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.aID)).getAttack(((BattleRegiment)nAttacking.firstLine.get(j)).c) / (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  610 */                   .get(((BattleRegiment)this.firstLine.get(j + k)).aR.uID)).get(((BattleRegiment)this.firstLine.get(j + k)).aR.aID)).getDefense(((BattleRegiment)this.firstLine.get(j + k)).c) + iDefense), ((BattleRegiment)nAttacking.firstLine
/*  611 */                   .get(j)).c);
/*      */ 
/*      */               
/*  614 */               this.iLastAttackRoundID = iRoundID;
/*      */               
/*      */               break;
/*      */             } 
/*  618 */             if (j - k >= 0 && this.firstLine.get(j - k) != null && ((BattleRegiment)this.firstLine.get(j - k)).aR.num > 0) {
/*  619 */               ((BattleRegiment)this.firstLine.get(j - k)).cL += getAttackCasualties(iRoundID, generalExtraCasualties, fArmyPercLeft, ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  620 */                   .get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.firstLine.get(j)).aR.aID)).getAttack(((BattleRegiment)nAttacking.firstLine.get(j)).c) / (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  621 */                   .get(((BattleRegiment)this.firstLine.get(j - k)).aR.uID)).get(((BattleRegiment)this.firstLine.get(j - k)).aR.aID)).getDefense(((BattleRegiment)this.firstLine.get(j - k)).c) + iDefense), ((BattleRegiment)nAttacking.firstLine
/*  622 */                   .get(j)).c);
/*      */ 
/*      */               
/*  625 */               this.iLastAttackRoundID = iRoundID;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  634 */     for (j = 0; j < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; j++) {
/*  635 */       if (nAttacking.secondLine.get(j) != null && ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.uID)).Line >= 2) {
/*  636 */         float fArmyPercLeft = ((BattleRegiment)nAttacking.secondLine.get(j)).aR.num / ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*      */         
/*  638 */         if (this.firstLine.get(j) != null && ((BattleRegiment)this.firstLine.get(j)).aR.num > 0) {
/*  639 */           ((BattleRegiment)this.firstLine.get(j)).cL += getAttackCasualties(iRoundID, generalExtraCasualties, fArmyPercLeft, ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  640 */               .get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.aID)).getAttack(((BattleRegiment)nAttacking.secondLine.get(j)).c) / (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  641 */               .get(((BattleRegiment)this.firstLine.get(j)).aR.uID)).get(((BattleRegiment)this.firstLine.get(j)).aR.aID)).getDefense(((BattleRegiment)this.firstLine.get(j)).c) + iDefense), ((BattleRegiment)nAttacking.secondLine
/*  642 */               .get(j)).c);
/*      */ 
/*      */           
/*  645 */           this.iLastAttackRoundID = iRoundID;
/*      */         } else {
/*      */           
/*  648 */           for (int k = 1; k < ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.aID)).AttackRange + 1; k++) {
/*  649 */             if (j + k < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH && this.firstLine.get(j + k) != null && ((BattleRegiment)this.firstLine.get(j + k)).aR.num > 0) {
/*  650 */               ((BattleRegiment)this.firstLine.get(j + k)).cL += getAttackCasualties(iRoundID, generalExtraCasualties, fArmyPercLeft, ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  651 */                   .get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.aID)).getAttack(((BattleRegiment)nAttacking.secondLine.get(j)).c) / (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  652 */                   .get(((BattleRegiment)this.firstLine.get(j + k)).aR.uID)).get(((BattleRegiment)this.firstLine.get(j + k)).aR.aID)).getDefense(((BattleRegiment)this.firstLine.get(j + k)).c) + iDefense), ((BattleRegiment)nAttacking.secondLine
/*  653 */                   .get(j)).c);
/*      */ 
/*      */               
/*  656 */               this.iLastAttackRoundID = iRoundID;
/*      */               
/*      */               break;
/*      */             } 
/*  660 */             if (j - k >= 0 && this.firstLine.get(j - k) != null && ((BattleRegiment)this.firstLine.get(j - k)).aR.num > 0) {
/*  661 */               ((BattleRegiment)this.firstLine.get(j - k)).cL += getAttackCasualties(iRoundID, generalExtraCasualties, fArmyPercLeft, ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  662 */                   .get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.uID)).get(((BattleRegiment)nAttacking.secondLine.get(j)).aR.aID)).getAttack(((BattleRegiment)nAttacking.secondLine.get(j)).c) / (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy
/*  663 */                   .get(((BattleRegiment)this.firstLine.get(j - k)).aR.uID)).get(((BattleRegiment)this.firstLine.get(j - k)).aR.aID)).getDefense(((BattleRegiment)this.firstLine.get(j - k)).c) + iDefense), ((BattleRegiment)nAttacking.secondLine
/*  664 */                   .get(j)).c);
/*      */ 
/*      */               
/*  667 */               this.iLastAttackRoundID = iRoundID;
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private final int getAttackCasualties(int iRoundID, int generalExtraCasualties, float fArmyPercLeft, float fAttackDefense, int iCivID) {
/*  677 */     return (int)Math.ceil(((GameValues.battle.BATTLE_CASUALTIES + generalExtraCasualties + this.diceRollGeneral) * fArmyPercLeft * fAttackDefense * (1.0F + iRoundID / 50.0F + 
/*      */         
/*  679 */         (Game.getCiv(iCivID)).civBonuses.Discipline)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateMoraleAndRetreat() {
/*  686 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  687 */       if (this.firstLine.get(i) != null && 
/*  688 */         ((BattleRegiment)this.firstLine.get(i)).cL > 0 && ((BattleRegiment)this.firstLine.get(i)).aR.num > 0 && ((BattleRegiment)this.firstLine.get(i)).cL > 0) {
/*  689 */         ((BattleRegiment)this.firstLine.get(i)).aR.mo = Math.max(0.0F, 
/*  690 */             ((BattleRegiment)this.firstLine.get(i)).aR.mo - ((BattleRegiment)this.firstLine.get(i)).cL / ((BattleRegiment)this.firstLine.get(i)).aR.num * GameValues.battle.BATTLE_MORALE_LOSS_MULTIPLIER);
/*      */         
/*  692 */         if (((BattleRegiment)this.firstLine.get(i)).aR.mo < 0.96F) {
/*  693 */           if (((BattleRegiment)this.firstLine.get(i)).aR.mo <= GameValues.battle.BATTLE_FULL_RETREAT_IF_MORALE_BELOW) {
/*  694 */             ((BattleRegiment)this.firstLine.get(i)).rL = ((BattleRegiment)this.firstLine.get(i)).aR.num;
/*      */             
/*  696 */             ((BattleRegiment)this.firstLine.get(i)).re += ((BattleRegiment)this.firstLine.get(i)).rL;
/*  697 */             ((BattleRegiment)this.firstLine.get(i)).aR.num -= ((BattleRegiment)this.firstLine.get(i)).rL;
/*      */             
/*  699 */             this.iRetreated += ((BattleRegiment)this.firstLine.get(i)).rL;
/*  700 */             this.numOfUnits -= ((BattleRegiment)this.firstLine.get(i)).rL;
/*  701 */             this.numOfUnitsOnBattlefield -= ((BattleRegiment)this.firstLine.get(i)).rL;
/*      */           } else {
/*      */             
/*  704 */             ((BattleRegiment)this.firstLine.get(i)).rL = (int)Math.max(0.0F, ((BattleRegiment)this.firstLine.get(i)).cL * (1.0F - ((BattleRegiment)this.firstLine.get(i)).aR.mo));
/*      */             
/*  706 */             if (((BattleRegiment)this.firstLine.get(i)).rL > 0) {
/*  707 */               if (((BattleRegiment)this.firstLine.get(i)).rL > ((BattleRegiment)this.firstLine.get(i)).aR.num) {
/*  708 */                 ((BattleRegiment)this.firstLine.get(i)).rL = ((BattleRegiment)this.firstLine.get(i)).aR.num;
/*      */               }
/*      */               
/*  711 */               ((BattleRegiment)this.firstLine.get(i)).re += ((BattleRegiment)this.firstLine.get(i)).rL;
/*  712 */               ((BattleRegiment)this.firstLine.get(i)).aR.num -= ((BattleRegiment)this.firstLine.get(i)).rL;
/*      */               
/*  714 */               this.iRetreated += ((BattleRegiment)this.firstLine.get(i)).rL;
/*  715 */               this.numOfUnits -= ((BattleRegiment)this.firstLine.get(i)).rL;
/*  716 */               this.numOfUnitsOnBattlefield -= ((BattleRegiment)this.firstLine.get(i)).rL;
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  724 */     updateAverageMoraleOnBattleField();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateAverageMoraleOnBattleField() {
/*  730 */     this.fMorale = 0.0F;
/*  731 */     int tNum = 0;
/*      */     int i;
/*  733 */     for (i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  734 */       if (this.firstLine.get(i) != null) {
/*  735 */         this.fMorale += ((BattleRegiment)this.firstLine.get(i)).aR.mo;
/*  736 */         tNum++;
/*      */       } 
/*      */     } 
/*      */     
/*  740 */     for (i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  741 */       if (this.secondLine.get(i) != null) {
/*  742 */         this.fMorale += ((BattleRegiment)this.secondLine.get(i)).aR.mo;
/*  743 */         tNum++;
/*      */       } 
/*      */     } 
/*      */     
/*  747 */     this.fMorale /= tNum;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateCasualties() {
/*  753 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  754 */       if (this.firstLine.get(i) != null) {
/*  755 */         if (((BattleRegiment)this.firstLine.get(i)).cL > ((BattleRegiment)this.firstLine.get(i)).aR.num) {
/*  756 */           ((BattleRegiment)this.firstLine.get(i)).cL = ((BattleRegiment)this.firstLine.get(i)).aR.num;
/*      */         }
/*      */         
/*  759 */         ((BattleRegiment)this.firstLine.get(i)).ca += ((BattleRegiment)this.firstLine.get(i)).cL;
/*  760 */         ((BattleRegiment)this.firstLine.get(i)).aR.num -= ((BattleRegiment)this.firstLine.get(i)).cL;
/*      */         
/*  762 */         this.iCasualties += ((BattleRegiment)this.firstLine.get(i)).cL;
/*  763 */         this.numOfUnits -= ((BattleRegiment)this.firstLine.get(i)).cL;
/*  764 */         this.numOfUnitsOnBattlefield -= ((BattleRegiment)this.firstLine.get(i)).cL;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateDefeated() {
/*      */     try {
/*  773 */       int regroup = 0;
/*      */       int i;
/*  775 */       for (i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  776 */         if (this.firstLine.get(i) != null && 
/*  777 */           ((BattleRegiment)this.firstLine.get(i)).aR.num <= 0) {
/*  778 */           if (((BattleRegiment)this.firstLine.get(i)).f == 0) {
/*  779 */             this.defeated.add(this.firstLine.get(i));
/*  780 */             ((BattleRegiment)this.firstLine.get(i)).f = 1;
/*      */           } 
/*      */           
/*  783 */           if (this.reserveFirstLine.size() > 0) {
/*  784 */             this.firstLine.set(i, this.reserveFirstLine.get(0));
/*  785 */             this.inReserve -= ((BattleRegiment)this.reserveFirstLine.get(0)).aR.num;
/*  786 */             this.numOfUnitsOnBattlefield += ((BattleRegiment)this.reserveFirstLine.get(0)).aR.num;
/*  787 */             this.reserveFirstLine.remove(0);
/*      */           }
/*      */           else {
/*      */             
/*  791 */             boolean updated = false;
/*      */             
/*  793 */             for (int j = 0; j < this.secondLine.size(); j++) {
/*  794 */               if (this.secondLine.get(j) != null && ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)this.secondLine.get(j)).aR.uID)).Line < 2) {
/*  795 */                 this.firstLine.set(i, this.secondLine.get(j));
/*  796 */                 this.secondLine.set(j, null);
/*  797 */                 updated = true;
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/*  802 */             if (!updated)
/*      */             {
/*      */ 
/*      */               
/*  806 */               if (this.reserveSecondLine.size() > 0) {
/*  807 */                 this.firstLine.set(i, this.reserveSecondLine.get(0));
/*  808 */                 this.inReserve -= ((BattleRegiment)this.reserveSecondLine.get(0)).aR.num;
/*  809 */                 this.numOfUnitsOnBattlefield += ((BattleRegiment)this.reserveSecondLine.get(0)).aR.num;
/*  810 */                 this.reserveSecondLine.remove(0);
/*      */ 
/*      */               
/*      */               }
/*  814 */               else if (this.secondLine.get(i) != null) {
/*  815 */                 this.firstLine.set(i, this.secondLine.get(i));
/*  816 */                 this.secondLine.set(i, null);
/*      */ 
/*      */               
/*      */               }
/*  820 */               else if (i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2) {
/*  821 */                 if (i > 0) {
/*  822 */                   BattleRegiment tRegiment = this.firstLine.get(i);
/*  823 */                   this.firstLine.set(i, this.firstLine.get(i - 1));
/*  824 */                   this.firstLine.set(i - 1, tRegiment);
/*      */                   
/*  826 */                   regroup++;
/*      */                 }
/*      */               
/*      */               }
/*  830 */               else if (i + 1 < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH) {
/*  831 */                 BattleRegiment tRegiment = this.firstLine.get(i);
/*  832 */                 this.firstLine.set(i, this.firstLine.get(i + 1));
/*  833 */                 this.firstLine.set(i + 1, tRegiment);
/*      */                 
/*  835 */                 regroup++;
/*      */               } 
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  842 */       if (regroup > 0) {
/*  843 */         for (int k = 0; k < regroup; k++) {
/*  844 */           for (int j = 0; j < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; j++) {
/*  845 */             if (this.firstLine.get(j) != null && 
/*  846 */               ((BattleRegiment)this.firstLine.get(j)).aR.num <= 0) {
/*  847 */               if (j < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2) {
/*  848 */                 if (j > 0) {
/*  849 */                   BattleRegiment tRegiment = this.firstLine.get(j);
/*  850 */                   this.firstLine.set(j, this.firstLine.get(j - 1));
/*  851 */                   this.firstLine.set(j - 1, tRegiment);
/*      */                 }
/*      */               
/*      */               }
/*  855 */               else if (j + 1 < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH) {
/*  856 */                 BattleRegiment tRegiment = this.firstLine.get(j);
/*  857 */                 this.firstLine.set(j, this.firstLine.get(j + 1));
/*  858 */                 this.firstLine.set(j + 1, tRegiment);
/*      */               } 
/*      */             }
/*      */           } 
/*      */         } 
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  867 */       for (i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  868 */         if (this.firstLine.get(i) != null) {
/*  869 */           if (((BattleRegiment)this.firstLine.get(i)).f > 0) {
/*  870 */             this.firstLine.set(i, null);
/*      */           } else {
/*      */             break;
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  878 */       for (i = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH - 1; i >= 0; i--) {
/*  879 */         if (this.firstLine.get(i) != null) {
/*  880 */           if (((BattleRegiment)this.firstLine.get(i)).f > 0) {
/*  881 */             this.firstLine.set(i, null);
/*      */           } else {
/*      */             break;
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  892 */       if (regroup > 0) {
/*  893 */         int firstID = -1;
/*  894 */         int lastID = -1;
/*  895 */         int numOfNull = 0;
/*      */         int j;
/*  897 */         for (j = 0; j < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; j++) {
/*  898 */           if (this.firstLine.get(j) != null) {
/*  899 */             firstID = j;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  904 */         for (j = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH - 1; j >= 0; j--) {
/*  905 */           if (this.firstLine.get(j) != null) {
/*  906 */             lastID = j;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  911 */         if (firstID >= 0 && lastID >= 0) {
/*  912 */           List<BattleRegiment> tReg = new ArrayList<>();
/*      */           int k;
/*  914 */           for (k = firstID; k <= lastID; k++) {
/*  915 */             if (this.firstLine.get(k) == null) {
/*  916 */               numOfNull++;
/*      */             } else {
/*  918 */               tReg.add(this.firstLine.get(k));
/*  919 */               this.firstLine.set(k, null);
/*      */             } 
/*      */           }  try {
/*      */             int m;
/*      */             int pos;
/*  924 */             for (k = firstID, m = 0, pos = (int)Math.max(0.0D, (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2) - Math.floor(((lastID - numOfNull - firstID) / 2.0F))); k <= lastID - numOfNull; k++, m++, pos++) {
/*  925 */               this.firstLine.set(pos, tReg.get(m));
/*      */             }
/*  927 */           } catch (Exception exception) {}
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  934 */         firstID = -1;
/*  935 */         lastID = -1;
/*  936 */         numOfNull = 0;
/*      */         
/*  938 */         for (j = 0; j < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; j++) {
/*  939 */           if (this.secondLine.get(j) != null) {
/*  940 */             firstID = j;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  945 */         for (j = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH - 1; j >= 0; j--) {
/*  946 */           if (this.secondLine.get(j) != null) {
/*  947 */             lastID = j;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  952 */         if (firstID >= 0 && lastID >= 0) {
/*  953 */           List<BattleRegiment> tReg = new ArrayList<>();
/*      */           int k;
/*  955 */           for (k = firstID; k <= lastID; k++) {
/*  956 */             if (this.secondLine.get(k) == null) {
/*  957 */               numOfNull++;
/*      */             } else {
/*  959 */               tReg.add(this.secondLine.get(k));
/*  960 */               this.secondLine.set(k, null);
/*      */             } 
/*      */           }  try {
/*      */             int m;
/*      */             int pos;
/*  965 */             for (k = firstID, m = 0, pos = (int)Math.max(0.0D, (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2) - Math.floor(((lastID - numOfNull - firstID) / 2.0F))); k <= lastID - numOfNull; k++, m++, pos++) {
/*  966 */               this.secondLine.set(pos, tReg.get(m));
/*      */             }
/*  968 */           } catch (Exception exception) {}
/*      */         }
/*      */       
/*      */       }
/*      */     
/*  973 */     } catch (Exception ex) {
/*  974 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildCasualties() {
/*  981 */     this.lCasualties.clear();
/*      */     int i;
/*  983 */     for (i = this.lCivs.size() - 1; i >= 0; i--) {
/*  984 */       this.lCasualties.add(Integer.valueOf(0));
/*      */     }
/*      */     
/*  987 */     for (i = this.firstLine.size() - 1; i >= 0; i--) {
/*  988 */       if (this.firstLine.get(i) != null) {
/*  989 */         addCasualties(((BattleRegiment)this.firstLine.get(i)).c, ((BattleRegiment)this.firstLine.get(i)).ca);
/*      */       }
/*      */     } 
/*      */     
/*  993 */     for (i = this.secondLine.size() - 1; i >= 0; i--) {
/*  994 */       if (this.secondLine.get(i) != null) {
/*  995 */         addCasualties(((BattleRegiment)this.secondLine.get(i)).c, ((BattleRegiment)this.secondLine.get(i)).ca);
/*      */       }
/*      */     } 
/*      */     
/*  999 */     for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/* 1000 */       addCasualties(((BattleRegiment)this.reserveFirstLine.get(i)).c, ((BattleRegiment)this.reserveFirstLine.get(i)).ca);
/*      */     }
/*      */     
/* 1003 */     for (i = this.reserveSecondLine.size() - 1; i >= 0; i--) {
/* 1004 */       addCasualties(((BattleRegiment)this.reserveSecondLine.get(i)).c, ((BattleRegiment)this.reserveSecondLine.get(i)).ca);
/*      */     }
/*      */     
/* 1007 */     for (i = this.defeated.size() - 1; i >= 0; i--) {
/* 1008 */       addCasualties(((BattleRegiment)this.defeated.get(i)).c, ((BattleRegiment)this.defeated.get(i)).ca);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void addCasualties(int iCivID, int iCasualties) {
/* 1013 */     if (iCasualties > 0) {
/* 1014 */       for (int i = this.lCivs.size() - 1; i >= 0; i--) {
/* 1015 */         if (((Integer)this.lCivs.get(i)).intValue() == iCivID) {
/* 1016 */           this.lCasualties.set(i, Integer.valueOf(((Integer)this.lCasualties.get(i)).intValue() + iCasualties));
/*      */           return;
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildArmyDivisionsKeys() {
/* 1026 */     this.lDefeatedArmyDivisionKeys.clear();
/*      */     int i;
/* 1028 */     for (i = this.firstLine.size() - 1; i >= 0; i--) {
/* 1029 */       if (this.firstLine.get(i) != null) {
/* 1030 */         addDefeatedArmyDivisionKey(((BattleRegiment)this.firstLine.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/* 1034 */     for (i = this.secondLine.size() - 1; i >= 0; i--) {
/* 1035 */       if (this.secondLine.get(i) != null) {
/* 1036 */         addDefeatedArmyDivisionKey(((BattleRegiment)this.secondLine.get(i)).aK);
/*      */       }
/*      */     } 
/*      */     
/* 1040 */     for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/* 1041 */       addDefeatedArmyDivisionKey(((BattleRegiment)this.reserveFirstLine.get(i)).aK);
/*      */     }
/*      */     
/* 1044 */     for (i = this.reserveSecondLine.size() - 1; i >= 0; i--) {
/* 1045 */       addDefeatedArmyDivisionKey(((BattleRegiment)this.reserveSecondLine.get(i)).aK);
/*      */     }
/*      */     
/* 1048 */     for (i = this.defeated.size() - 1; i >= 0; i--) {
/* 1049 */       addDefeatedArmyDivisionKey(((BattleRegiment)this.defeated.get(i)).aK);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void addDefeatedArmyDivisionKey(String key) {
/* 1054 */     if (key != null) {
/* 1055 */       for (int i = this.lDefeatedArmyDivisionKeys.size() - 1; i >= 0; i--) {
/* 1056 */         if (((String)this.lDefeatedArmyDivisionKeys.get(i)).equals(key)) {
/*      */           return;
/*      */         }
/*      */       } 
/*      */       
/* 1061 */       this.lDefeatedArmyDivisionKeys.add(key);
/*      */     } 
/*      */   }
/*      */   public boolean isInBattleArmy(String key) {
/*      */     try {
/*      */       int i;
/* 1067 */       for (i = this.firstLine.size() - 1; i >= 0; i--) {
/* 1068 */         if (this.firstLine.get(i) != null && 
/* 1069 */           ((BattleRegiment)this.firstLine.get(i)).aK.equals(key)) {
/* 1070 */           return true;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1075 */       for (i = this.secondLine.size() - 1; i >= 0; i--) {
/* 1076 */         if (this.secondLine.get(i) != null && 
/* 1077 */           ((BattleRegiment)this.secondLine.get(i)).aK.equals(key)) {
/* 1078 */           return true;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1083 */       for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/* 1084 */         if (((BattleRegiment)this.reserveFirstLine.get(i)).aK.equals(key)) {
/* 1085 */           return true;
/*      */         }
/*      */       } 
/*      */       
/* 1089 */       for (i = this.reserveSecondLine.size() - 1; i >= 0; i--) {
/* 1090 */         if (((BattleRegiment)this.reserveSecondLine.get(i)).aK.equals(key)) {
/* 1091 */           return true;
/*      */         }
/*      */       } 
/*      */       
/* 1095 */       for (i = this.defeated.size() - 1; i >= 0; i--) {
/* 1096 */         if (((BattleRegiment)this.defeated.get(i)).aK.equals(key)) {
/* 1097 */           return true;
/*      */         }
/*      */       } 
/* 1100 */     } catch (Exception ex) {
/* 1101 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1104 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInBattleCiv(int iCivID) {
/* 1110 */     for (int i = this.lCivs.size() - 1; i >= 0; i--) {
/* 1111 */       if (((Integer)this.lCivs.get(i)).intValue() == iCivID) {
/* 1112 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1116 */     return false;
/*      */   }
/*      */   
/*      */   public int getCivsRegimentsLimit() {
/* 1120 */     int out = 0;
/*      */     
/* 1122 */     for (int i = this.lCivs.size() - 1; i >= 0; i--) {
/* 1123 */       out += (Game.getCiv(((Integer)this.lCivs.get(i)).intValue())).iRegimentsLimit;
/*      */     }
/*      */     
/* 1126 */     return out;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void updateMoraleEndOfBattle(float fMorale) {
/*      */     int i;
/* 1132 */     for (i = this.firstLine.size() - 1; i >= 0; i--) {
/* 1133 */       if (this.firstLine.get(i) != null) {
/* 1134 */         ((BattleRegiment)this.firstLine.get(i)).aR.mo = Math.max(fMorale, ((BattleRegiment)this.firstLine.get(i)).aR.mo);
/*      */       }
/*      */     } 
/*      */     
/* 1138 */     for (i = this.secondLine.size() - 1; i >= 0; i--) {
/* 1139 */       if (this.secondLine.get(i) != null) {
/* 1140 */         ((BattleRegiment)this.secondLine.get(i)).aR.mo = Math.max(fMorale, ((BattleRegiment)this.secondLine.get(i)).aR.mo);
/*      */       }
/*      */     } 
/*      */     
/* 1144 */     for (i = this.reserveFirstLine.size() - 1; i >= 0; i--) {
/* 1145 */       ((BattleRegiment)this.reserveFirstLine.get(i)).aR.mo = Math.max(fMorale, ((BattleRegiment)this.reserveFirstLine.get(i)).aR.mo);
/*      */     }
/*      */     
/* 1148 */     for (i = this.reserveSecondLine.size() - 1; i >= 0; i--) {
/* 1149 */       ((BattleRegiment)this.reserveSecondLine.get(i)).aR.mo = Math.max(fMorale, ((BattleRegiment)this.reserveSecondLine.get(i)).aR.mo);
/*      */     }
/*      */     
/* 1152 */     for (i = this.defeated.size() - 1; i >= 0; i--)
/* 1153 */       ((BattleRegiment)this.defeated.get(i)).aR.mo = Math.max(fMorale, ((BattleRegiment)this.defeated.get(i)).aR.mo); 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\battles\BattleLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */