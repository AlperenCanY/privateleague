/*     */ package aoc.kingdoms.lukasz.map.army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_Army_Composition;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy_NewArmy;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ArmyDivision
/*     */ {
/*     */   public String key;
/*  23 */   public List<ArmyRegiment> lArmyRegiment = new ArrayList<>();
/*  24 */   public int iArmyRegimentSize = 0;
/*     */   
/*     */   public int civID;
/*     */   
/*     */   public int provinceID;
/*  29 */   public ArmyGeneral armyGeneral = null;
/*     */ 
/*     */   
/*     */   public boolean inRetreat = false;
/*     */ 
/*     */   
/*     */   public int iArmyOfProvinceID;
/*     */ 
/*     */   
/*  38 */   public float fMaintenanceCost = 0.0F;
/*  39 */   private float fAverageSpeed = 1.0F;
/*     */   
/*  41 */   public float fMorale = 0.0F;
/*  42 */   public int fMoraleDraw = 0;
/*     */ 
/*     */   
/*     */   public boolean inMovement = false;
/*     */ 
/*     */   
/*     */   public boolean inBattle = false;
/*     */ 
/*     */   
/*     */   public boolean addedToBattle = false;
/*     */   
/*  53 */   public int iArmy = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String sArmy;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iShiftX;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iShiftY;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iShiftX_Scaled;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iShiftY_Scaled;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iArmyWidth;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iArmyExtraPosX;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean updateMorale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte iStack;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sortArmyRegiment(List<ArmyRegiment> nArmyRegiment) {
/* 140 */     this.lArmyRegiment.clear();
/*     */     
/* 142 */     while (nArmyRegiment.size() > 0) {
/* 143 */       int addID = 0;
/*     */       
/* 145 */       for (int i = 1, iSize = nArmyRegiment.size(); i < iSize; i++) {
/* 146 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)nArmyRegiment.get(i)).uID)).Line < ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)nArmyRegiment.get(addID)).uID)).Line) {
/* 147 */           addID = i;
/*     */         }
/* 149 */         else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)nArmyRegiment.get(i)).uID)).Line == ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)nArmyRegiment.get(addID)).uID)).Line) {
/* 150 */           if (((ArmyRegiment)nArmyRegiment.get(i)).uID < ((ArmyRegiment)nArmyRegiment.get(addID)).uID) {
/* 151 */             addID = i;
/*     */           }
/* 153 */           else if (((ArmyRegiment)nArmyRegiment.get(i)).uID == ((ArmyRegiment)nArmyRegiment.get(addID)).uID && 
/* 154 */             ((ArmyRegiment)nArmyRegiment.get(i)).aID < ((ArmyRegiment)nArmyRegiment.get(addID)).aID) {
/* 155 */             addID = i;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 161 */       this.lArmyRegiment.add(nArmyRegiment.get(addID));
/* 162 */       nArmyRegiment.remove(addID);
/*     */     } 
/*     */     
/* 165 */     this.iArmyRegimentSize = this.lArmyRegiment.size();
/*     */   }
/*     */   
/*     */   public final void removeRegiment(int i) {
/* 169 */     this.lArmyRegiment.remove(i);
/* 170 */     this.iArmyRegimentSize = this.lArmyRegiment.size();
/*     */     
/* 172 */     updateArmy(false);
/*     */   }
/*     */   
/*     */   public final boolean removeRegiment(String key, boolean bManpowerRecoveryFromADisbandedArmy, int disbandCivID) {
/* 176 */     for (int i = 0; i < this.iArmyRegimentSize; i++) {
/* 177 */       if (((ArmyRegiment)this.lArmyRegiment.get(i)).key.equals(key)) {
/* 178 */         if (bManpowerRecoveryFromADisbandedArmy) {
/* 179 */           Game.getCiv(disbandCivID).setManpower((Game.getCiv(disbandCivID)).fManpower + (int)Math.max(0.0F, ((ArmyRegiment)this.lArmyRegiment.get(i)).num * Game.getManpowerRecoveryFromADisbandedArmy(disbandCivID)));
/*     */         }
/*     */         
/* 182 */         this.lArmyRegiment.remove(i);
/* 183 */         this.iArmyRegimentSize = this.lArmyRegiment.size();
/*     */         
/* 185 */         updateArmy(false);
/* 186 */         updateMorale();
/* 187 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     return false;
/*     */   }
/*     */   
/*     */   public final void addRegiment(ArmyRegiment nArmyRegiment) {
/* 195 */     List<ArmyRegiment> tempArmyRegiment = new ArrayList<>();
/* 196 */     for (int i = 0; i < this.lArmyRegiment.size(); i++) {
/* 197 */       tempArmyRegiment.add(this.lArmyRegiment.get(i));
/*     */     }
/* 199 */     tempArmyRegiment.add(nArmyRegiment);
/* 200 */     sortArmyRegiment(tempArmyRegiment);
/*     */     
/* 202 */     updateArmy(false);
/* 203 */     updateMorale();
/*     */   }
/*     */   
/*     */   public final void updateRegiment(List<ArmyRegiment> nArmyRegiment) {
/* 207 */     List<ArmyRegiment> tempArmyRegiment = new ArrayList<>();
/* 208 */     for (int i = 0, iSize = nArmyRegiment.size(); i < iSize; i++) {
/* 209 */       tempArmyRegiment.add(nArmyRegiment.get(i));
/*     */     }
/* 211 */     sortArmyRegiment(tempArmyRegiment);
/*     */     
/* 213 */     updateArmy(true);
/* 214 */     updateMorale();
/* 215 */     updateSpeed();
/*     */   }
/*     */   
/*     */   public final void updateMaintenanceCost() {
/* 219 */     this.fMaintenanceCost = 0.0F;
/*     */     
/* 221 */     for (int i = 0; i < this.iArmyRegimentSize; i++) {
/* 222 */       this.fMaintenanceCost += ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).MaintenanceCost;
/*     */     }
/*     */     
/* 225 */     Game.gameThread.addCivUpdateArmyMaintenance(this.civID);
/*     */   }
/*     */   
/*     */   public ArmyDivision()
/*     */   {
/* 230 */     this.updateMorale = false;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 334 */     this.iStack = 0; } public ArmyDivision(int nCivID, List<InGame_RecruitArmy_NewArmy.CreateNewArmy> tArmyRegiment) { this.updateMorale = false; this.iStack = 0; this.civID = nCivID; List<ArmyRegiment> nArmyRegiment = new ArrayList<>(); for (int i = 0, iSize = tArmyRegiment.size(); i < iSize; i++) { for (int j = 0; j < ((InGame_RecruitArmy_NewArmy.CreateNewArmy)tArmyRegiment.get(i)).numOfRegiments; j++) nArmyRegiment.add(new ArmyRegiment(((InGame_RecruitArmy_NewArmy.CreateNewArmy)tArmyRegiment.get(i)).iUnitID, ((InGame_RecruitArmy_NewArmy.CreateNewArmy)tArmyRegiment.get(i)).iArmyID));  }  sortArmyRegiment(nArmyRegiment); setArmyGeneral(null); } public ArmyDivision(int nCivID, int nProvinceID, List<ArmyRegiment> nArmyRegiment) { this.updateMorale = false; this.iStack = 0; this.civID = nCivID; this.provinceID = nProvinceID; this.iArmyOfProvinceID = nProvinceID; this.key = CFG.extraRandomTag(); sortArmyRegiment(nArmyRegiment); updateArmy(true); updateMorale(); setArmyGeneral(null); } public ArmyDivision(int nCivID, int nProvinceID, List<ArmyRegiment> nArmyRegiment, ArmyGeneral armyGeneral) { this.updateMorale = false; this.iStack = 0; this.civID = nCivID; this.provinceID = nProvinceID; this.iArmyOfProvinceID = nProvinceID; this.key = CFG.extraRandomTag(); sortArmyRegiment(nArmyRegiment); updateArmy(true); updateMorale(); setArmyGeneral(armyGeneral); } public ArmyDivision(SaveGameManager.Save_Provinces_ArmyDivision armyDivision) { this.updateMorale = false; this.iStack = 0; this.civID = armyDivision.c; this.provinceID = armyDivision.p; this.iArmyOfProvinceID = armyDivision.p; this.key = armyDivision.k; this.inRetreat = armyDivision.t; this.armyGeneral = armyDivision.g; List<ArmyRegiment> nArmyRegiment = new ArrayList<>(); for (int j = 0, jSize = armyDivision.r.size(); j < jSize; j++) nArmyRegiment.add(new ArmyRegiment(armyDivision.r.get(j)));  sortArmyRegiment(nArmyRegiment); updateArmy(true); updateMorale(); }
/*     */   public final void updateMorale_Regiments(float maxMorale, float moraleRecovery) { this.updateMorale = false; for (int i = 0; i < this.iArmyRegimentSize; i++) { if (((ArmyRegiment)this.lArmyRegiment.get(i)).mo != maxMorale) { ((ArmyRegiment)this.lArmyRegiment.get(i)).mo = Math.min(maxMorale, ((ArmyRegiment)this.lArmyRegiment.get(i)).mo + moraleRecovery); this.updateMorale = true; }  }  if (this.updateMorale) updateMorale();  }
/*     */   public final void updateMorale() { this.fMorale = 0.0F; for (int i = this.iArmyRegimentSize - 1; i >= 0; i--) this.fMorale += ((ArmyRegiment)this.lArmyRegiment.get(i)).mo;  this.fMorale /= this.iArmyRegimentSize; this.fMoraleDraw = Math.max(0, Math.min(GameValues.inGame.ARMY_LEFT_IMAGES, (int)(this.fMorale * 10.0F))); }
/* 337 */   public final void updateMoraleIMG() { this.fMoraleDraw = Math.max(0, Math.min(GameValues.inGame.ARMY_LEFT_IMAGES, (int)(this.fMorale * 10.0F))); } public void updateShift() { this.iShiftX = defaultShiftX();
/* 338 */     this.iShiftY = defaultShiftY();
/*     */     
/* 340 */     this.iShiftX_Scaled = 0;
/* 341 */     this.iShiftY_Scaled = 0;
/*     */     
/* 343 */     Game.getProvince(this.provinceID).updateArmyPosY(); }
/*     */   public final float updateReinforce(int maxReinforce, float maxRegimentSize) { float reinforcedManpower = 0.0F; if (this.iArmy < this.iArmyRegimentSize * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) { for (int i = 0; i < this.iArmyRegimentSize; i++) { if (((ArmyRegiment)this.lArmyRegiment.get(i)).num < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) { if (((ArmyRegiment)this.lArmyRegiment.get(i)).num + maxReinforce > ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) { int nReinforce = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE - ((ArmyRegiment)this.lArmyRegiment.get(i)).num; reinforcedManpower += getReinforceCost(nReinforce, ((ArmyRegiment)this.lArmyRegiment.get(i)).uID, ((ArmyRegiment)this.lArmyRegiment.get(i)).aID, maxRegimentSize); ((ArmyRegiment)this.lArmyRegiment.get(i)).num += nReinforce; (Game.getCiv(this.civID)).fManpower -= nReinforce; } else { reinforcedManpower += getReinforceCost(maxReinforce, ((ArmyRegiment)this.lArmyRegiment.get(i)).uID, ((ArmyRegiment)this.lArmyRegiment.get(i)).aID, maxRegimentSize); ((ArmyRegiment)this.lArmyRegiment.get(i)).num += maxReinforce; (Game.getCiv(this.civID)).fManpower -= maxReinforce; }  maxReinforce = (int)Math.min(maxReinforce, (Game.getCiv(this.civID)).fManpower); if (maxReinforce <= 1) break;  }  }  updateArmy(false); }  return reinforcedManpower; }
/*     */   public float getReinforceCost(int nReinforce, int uID, int aID, float maxRegimentSize) { return ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(uID)).get(aID)).Cost * nReinforce / maxRegimentSize * GameValues.army.REINFORCE_ARMY_COST_MODIFIER; }
/*     */   public final void updateSpeed() { this.fAverageSpeed = 0.0F; for (int i = 0; i < this.iArmyRegimentSize; i++)
/*     */       this.fAverageSpeed += ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).MovementSpeed;  this.fAverageSpeed /= this.iArmyRegimentSize; }
/* 348 */   public final void updateArmy(boolean updateShift) { this.iArmy = 0; this.fAverageSpeed = 0.0F; for (int i = 0; i < this.iArmyRegimentSize; i++) { this.iArmy += ((ArmyRegiment)this.lArmyRegiment.get(i)).num; this.fAverageSpeed += ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).MovementSpeed; }  this.fAverageSpeed /= this.iArmyRegimentSize; this.iStack = 0; updateMaintenanceCost(); Renderer.addSimpleTask_ArmyWidth(new Renderer.SimpleTaskArmyText(this.key, this, updateShift)); } public final void updateArmyWidth_Just(boolean updateShift) { try { if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_ARMIES || this.civID == Game.player.iCivID || DiplomacyManager.isAlly(this.civID, Game.player.iCivID) || DiplomacyManager.isAlly(Game.getProvince(this.provinceID).getCivID(), Game.player.iCivID)) {
/* 349 */         if (this.iArmy < 1000) {
/* 350 */           this.sArmy = "" + CFG.getPrecision2(this.iArmy / 1000.0F, 10);
/*     */         } else {
/*     */           
/* 353 */           this.sArmy = "" + (this.iArmy / 1000);
/*     */         } 
/*     */       } else {
/*     */         
/* 357 */         this.sArmy = GameValues.fog.TEXT_UNKNOWN_ARMIES;
/*     */       } 
/*     */       
/* 360 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */ 
/*     */       
/* 363 */       this.iStack = (byte)(this.iStack + 1); if (!glyphLayout.setText(Renderer.fontArmy_GlyphLayout, this.sArmy) && this.iStack < 9) {
/* 364 */         updateArmyWidth_Just(updateShift);
/*     */         
/*     */         return;
/*     */       } 
/* 368 */       int tX = (int)glyphLayout.width;
/*     */ 
/*     */       
/* 371 */       this.iStack = (byte)(this.iStack + 1); if (!glyphLayout.setText(Renderer.fontArmy_GlyphLayout, (this.sArmy.length() > 2 && !this.sArmy.contains(".")) ? this.sArmy : "999") && this.iStack < 9) {
/* 372 */         updateArmyWidth_Just(updateShift);
/*     */         
/*     */         return;
/*     */       } 
/* 376 */       this.iArmyWidth = (int)glyphLayout.width;
/*     */       
/* 378 */       this.iArmyExtraPosX = this.iArmyWidth / 2 - tX / 2;
/*     */       
/* 380 */       if (updateShift) {
/* 381 */         this.iShiftX = defaultShiftX();
/* 382 */         this.iShiftY = defaultShiftY();
/*     */         
/* 384 */         this.iShiftX_Scaled = 0;
/* 385 */         this.iShiftY_Scaled = 0;
/*     */         
/* 387 */         Game.getProvince(this.provinceID).updateArmyPosY();
/*     */       } 
/*     */       
/*     */       return; }
/* 391 */     catch (Exception ex)
/* 392 */     { this.iStack = (byte)(this.iStack + 1); if (this.iStack < 9) {
/* 393 */         updateArmyWidth_Just(updateShift);
/*     */         
/*     */         return;
/*     */       } 
/* 397 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 400 */       this.iArmyWidth = CFG.PADDING;
/*     */       return; }
/*     */      }
/*     */    public final int defaultShiftX() {
/* 404 */     return -ProvinceDrawArmy.getArmyWidth(this.iArmyWidth) / 2;
/*     */   }
/*     */   
/*     */   public final int defaultShiftY() {
/* 408 */     return -ProvinceDrawArmy.getArmyHeight() / 2;
/*     */   }
/*     */   
/*     */   public final float getArmyMovementSpeed() {
/* 412 */     return Math.max(0.1F, this.fAverageSpeed * (1.0F + Game.getCiv(this.civID).getWarWeariness() * GameValues.warWeariness.WW_ARMY_MOVEMENT_SPEED_PER_POINT + (Game.getCiv(this.civID)).civBonuses.ArmyMovementSpeed / 100.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getCivilizationRanking_ArmyScore() {
/* 418 */     float out = 0.0F;
/*     */     
/*     */     try {
/* 421 */       for (int i = 0, iSize = this.lArmyRegiment.size(); i < iSize; i++) {
/* 422 */         out += GameValues.civRank.CIV_SCORE_MAX_PER_REGIMENT * (((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).getAttack() + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).getDefense()) / CivilizationRanking.bestArmyAttackDefense;
/*     */       }
/* 424 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 428 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getSiegeProgressPerDay() {
/* 434 */     float out = 0.0F;
/*     */     
/* 436 */     for (int i = 0; i < this.iArmyRegimentSize; i++) {
/* 437 */       out += ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).SiegeProgress * ((ArmyRegiment)this.lArmyRegiment.get(i)).num / ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*     */     }
/*     */     
/* 440 */     return out * (1.0F + (Game.getCiv(this.civID)).civBonuses.SiegeEffectiveness + Game.getCiv(this.civID).getWarWeariness() * GameValues.warWeariness.WW_SIEGE_EFFECTIVENESS_PER_POINT);
/*     */   }
/*     */   
/*     */   public final void setInMovement(boolean inMovement) {
/* 444 */     this.inMovement = inMovement;
/*     */     
/* 446 */     if (!inMovement) {
/* 447 */       this.inRetreat = false;
/*     */     } else {
/*     */       
/* 450 */       this.inBattle = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumberOfSettlers() {
/* 457 */     int out = 0;
/*     */     
/* 459 */     for (int i = this.iArmyRegimentSize - 1; i >= 0; i--) {
/* 460 */       if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).isSettler) {
/* 461 */         out += ((ArmyRegiment)this.lArmyRegiment.get(i)).num;
/*     */       }
/*     */     } 
/*     */     
/* 465 */     return out;
/*     */   }
/*     */   
/*     */   public final void removeAllSettlers() {
/* 469 */     int tRemoved = 0;
/*     */     
/* 471 */     for (int i = this.iArmyRegimentSize - 1; i >= 0; i--) {
/* 472 */       if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).isSettler) {
/* 473 */         this.lArmyRegiment.remove(i);
/* 474 */         tRemoved++;
/*     */         
/* 476 */         if (tRemoved >= GameValues.colonization.COLONIZATION_MAX_SETTLERS) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 482 */     this.iArmyRegimentSize = this.lArmyRegiment.size();
/*     */     
/* 484 */     updateArmy(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void removeRegiment_ScenarioEditor(int unitTypeID, int armyID) {
/* 490 */     for (int i = this.iArmyRegimentSize - 1; i >= 0; i--) {
/* 491 */       if (((ArmyRegiment)this.lArmyRegiment.get(i)).uID == unitTypeID && ((ArmyRegiment)this.lArmyRegiment.get(i)).aID == armyID) {
/* 492 */         this.lArmyRegiment.remove(i);
/* 493 */         this.iArmyRegimentSize = this.lArmyRegiment.size();
/*     */         
/* 495 */         updateArmy(false);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setArmyGeneral(ArmyGeneral general) {
/* 504 */     this.armyGeneral = general;
/*     */     
/* 506 */     if (general == null) {
/* 507 */       (Game.getCiv(this.civID)).armiesWithoutGenerals.addArmyKey(this.key);
/*     */     } else {
/*     */       
/* 510 */       (Game.getCiv(this.civID)).armiesWithoutGenerals.removeArmyKey(this.key);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AI_Army_Composition getArmyComposition() {
/* 517 */     AI_Army_Composition out = new AI_Army_Composition();
/*     */     
/* 519 */     for (int i = 0; i < this.iArmyRegimentSize; i++) {
/* 520 */       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).Line == 0) {
/* 521 */         out.numFirstLine++;
/*     */       }
/* 523 */       else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).Line == 1) {
/* 524 */         out.numFlank++;
/*     */       
/*     */       }
/* 527 */       else if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).SiegeUnit) {
/* 528 */         out.numSiege++;
/*     */       }
/* 530 */       else if (!((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)this.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)this.lArmyRegiment.get(i)).aID)).isSettler) {
/*     */ 
/*     */ 
/*     */         
/* 534 */         out.numSupport++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 539 */     out.numOfRegiments = out.numFirstLine + out.numFlank + out.numSupport + out.numSiege;
/*     */     
/* 541 */     return out;
/*     */   }
/*     */   
/*     */   public final float getPercOfTotalUnits() {
/* 545 */     return this.iArmy / (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * this.iArmyRegimentSize);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyDivision.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */