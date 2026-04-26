/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ 
/*     */ public class ColonizationManager {
/*     */   public static boolean establishSettlement(int iCivID, int iProvinceID, int numOfSettlers) {
/*     */     try {
/*  14 */       if (Game.getProvince(iProvinceID).getSeaProvince()) {
/*  15 */         return false;
/*     */       }
/*     */       
/*  18 */       if (iCivID == Game.player.iCivID && 
/*  19 */         !GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD && (!GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_PLAYER_TRIBAL || !(Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).TRIBAL))
/*     */       {
/*     */         
/*  22 */         if ((!GameValues.colonization.AI_TRIBAL_CAN_COLONIZE_WITHOUT_LAWS || Game_Calendar.TURN_ID < GameValues.colonization.AI_TRIBAL_CAN_COLONIZE_WITHOUT_LAWS_MIN_TURN_ID) && !(Game.getCiv(iCivID)).canColonize) {
/*  23 */           Game.menuManager.addToast_Error(Game.lang.get("Law") + ": " + Game.lang.get("NoColonization"), Images.law);
/*  24 */           Game.menuManager.addToast_Error(Game.lang.get("NoColonization.d"), Images.provinces);
/*  25 */           return false;
/*     */         } 
/*     */       }
/*     */       
/*  29 */       Province province = Game.getProvince(iProvinceID);
/*     */       
/*  31 */       if (province.getCivID() != 0) {
/*  32 */         return false;
/*     */       }
/*  34 */       numOfSettlers = Math.max(numOfSettlers, getNumberOfSettlers(iCivID, iProvinceID));
/*     */       
/*  36 */       if (numOfSettlers <= 0) {
/*  37 */         return false;
/*     */       }
/*     */       
/*  40 */       numOfSettlers = Math.min(numOfSettlers, ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * GameValues.colonization.COLONIZATION_MAX_SETTLERS);
/*     */       
/*  42 */       province.setCivID(iCivID);
/*     */       
/*  44 */       province.setReligion(Game.getCiv(iCivID).getReligionID());
/*  45 */       province.addCore(iCivID);
/*     */       
/*  47 */       province.clearPopulationData();
/*  48 */       province.setPopulationOfCivID(iCivID, numOfSettlers);
/*     */       
/*  50 */       Game.getProvinceData9(iProvinceID).setColonizationStartedTurnID(Game_Calendar.TURN_ID);
/*  51 */       Game.getProvinceData9(iProvinceID).setColonizationGrowthRateExtra((int)(province.getGrowthRate() * GameValues.colonization.COLONIZATION_GROWTH_RATE_EXTRA));
/*     */       
/*  53 */       Game.getCiv(iCivID).addColonizationProvince(iProvinceID);
/*     */       
/*  55 */       for (int i = province.getArmySize() - 1; i >= 0; i--) {
/*  56 */         if ((province.getArmy(i)).civID == iCivID) {
/*  57 */           province.getArmy(i).removeAllSettlers();
/*     */           
/*  59 */           if ((province.getArmy(i)).iArmyRegimentSize == 0) {
/*  60 */             if ((province.getArmy(i)).armyGeneral != null) {
/*  61 */               Game.getCiv((province.getArmy(i)).civID).addGeneral((province.getArmy(i)).armyGeneral);
/*     */             }
/*  63 */             province.removeArmy(i);
/*     */           } 
/*     */         } 
/*     */       } 
/*  67 */     } catch (Exception ex) {
/*  68 */       CFG.exceptionStack(ex);
/*  69 */       return false;
/*     */     } 
/*     */     
/*  72 */     return true;
/*     */   }
/*     */   
/*     */   public static final int getNumberOfSettlers(int iCivID, int iProvinceID) {
/*  76 */     int numOfSettlers = 0;
/*     */     
/*  78 */     Province province = Game.getProvince(iProvinceID);
/*     */     
/*  80 */     for (int i = province.getArmySize() - 1; i >= 0; i--) {
/*  81 */       if ((province.getArmy(i)).civID == iCivID) {
/*  82 */         numOfSettlers += province.getArmy(i).getNumberOfSettlers();
/*     */       }
/*     */     } 
/*     */     
/*  86 */     return numOfSettlers;
/*     */   }
/*     */   
/*     */   public static final float getSettlementEstablishmentProgress(int iProvinceID) {
/*  90 */     return Math.min(1.0F, (Game_Calendar.TURN_ID - Game.getProvinceData9(iProvinceID).getColonizationStartedTurnID()) / GameValues.colonization.COLONIZATION_TIME);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean establishSettlement_Gold(int iCivID, int iProvinceID) {
/*  96 */     Province province = Game.getProvince(iProvinceID);
/*     */     
/*  98 */     if (province.getCivID() != 0) {
/*  99 */       return false;
/*     */     }
/*     */     
/* 102 */     (Game.getCiv(iCivID)).fGold -= GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST;
/*     */     
/* 104 */     province.setCivID(iCivID);
/*     */     
/* 106 */     province.setReligion(Game.getCiv(iCivID).getReligionID());
/* 107 */     province.addCore(iCivID);
/*     */     
/* 109 */     province.clearPopulationData();
/* 110 */     province.setPopulationOfCivID(iCivID, GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_SETTLERS + Game.oR.nextInt(GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_SETTLERS_RANDOM));
/*     */     
/* 112 */     Game.getProvinceData9(iProvinceID).setColonizationStartedTurnID(Game_Calendar.TURN_ID);
/* 113 */     Game.getProvinceData9(iProvinceID).setColonizationGrowthRateExtra((int)(province.getGrowthRate() * GameValues.colonization.COLONIZATION_GROWTH_RATE_EXTRA));
/*     */     
/* 115 */     Game.getCiv(iCivID).addColonizationProvince(iProvinceID);
/*     */     
/* 117 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\ColonizationManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */