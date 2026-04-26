/*      */ package aoc.kingdoms.lukasz.events;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AI_Aggression;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AddAdvisor;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AddAdvisor_Character;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AddArmy;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AddGeneral_Character;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AddVariable_Civ;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AdvantagePoints;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AnnexedByCivilization;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_ChangeIdeologyCiv;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_ChangeReligion;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_DeclareWar2;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Gold;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Guarantee;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Inflation;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_JoinAllianceSpecialFirstTier;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_JoinAllianceSpecialSecondTier;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_KillAdvisor;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_KillRuler;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_LeaveAllianceSpecial;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_MilitaryAcademyForGenerals;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_MilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_NuclearReactor;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_PlayMusic;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Resource_PriceChange;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Resource_PriceChangeDown;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Resource_PriceChangeGroup;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Resource_PriceChangeGroupUp;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Resource_PriceChangeRandomDown;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Resource_PriceChangeUp;
/*      */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_Vassalize;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusArmyMaintenance;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusArmyMovementSpeed;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusBattleWidth;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusConstructionTime;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusCoreCost;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusCorruption;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusDiscipline;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusDiseaseDeathRate;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusGeneralAttack;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusGeneralCost;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusGeneralDefense;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusGrowthRate;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusImproveRelationsModifier;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusIncomeEconomy;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusIncomeFromVassals;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusIncreaseManpowerCost;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusIncreaseTaxEfficiencyCost;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusMaintenanceCost;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusMaxManpower;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusMonthlyIncome;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusMonthlyLegacy;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusProvinceMaintenance;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusRecruitmentTime;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusRevolutionaryRisk;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusSiegeEffectiveness;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusTaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusUnitsDefense;
/*      */ import aoc.kingdoms.lukasz.events.outcome.civilizationBonus.EventOutcome_BonusWarScoreCost;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Devastation;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Devastation_All;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_GrowthRate_Capital;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_GrowthRate_ID;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_ID_CoreRemove;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Infrastructure_All;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Infrastructure_ID;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Manpower_Capital;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Population_Capital;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Religion;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Religion_All;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Religion_Capital;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_TaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_TaxEfficiency_ID;
/*      */ import aoc.kingdoms.lukasz.events.outcome.province.EventOutcome_Province_Unrest_Capital;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_AllianceIsLeaderID;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_AreNotAtWar;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Buildings_ConstructedAdministrativeBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Buildings_ConstructedBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Buildings_ConstructedEconomyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Buildings_ConstructedMilitaryBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivAdvisor_AgeOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivAdvisor_ProductionEfficiencyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapitalCityOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_EconomyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_GrowthRateBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_GrowthRateOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_IncomeOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_InfrastructureOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_IsOccupiedNot;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_ManpowerOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_PopulationBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_ReligionIs;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivCapital_TaxEfficiencyBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivEconomyAdvisorSkillBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivEconomyBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivEconomyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivGoldBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivGoldOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivGoldOver_MaxAmountOfGold;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivHasHigherRankThanCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivHasLargerEconomyThanCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivHasLargerPopulationThanCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivHasMoreRegimentsThanCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivHasMoreTechsThanCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivHasResourceOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivIncomeBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivIncomeOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivIncomeProductionBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivIncomeTaxationBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivInflationBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivInflationOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivInnovationAdvisorSkillBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivLegacyBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivLegacyPerMonthBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivManpowerBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivMaxManpowerOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivMilitaryAcademyBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivMilitaryAcademyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivNonAggressionPactsBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivNuclearReactorBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivNuclearReactorOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivProvincesBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivRankPositionOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivRankPrestigeBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivRegimentsLimitBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivRegimentsLimitOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivResearchPerMonthBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivResearchPerMonthOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivSupremeCourtOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivTag_ReligionIs;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivTag_ReligionIsNot;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivUnlockedAdvantagesBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivUnlockedLegaciesBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivWarsTotalOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivsAreNeighbors;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_CivsAreRivals;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ConqueredProvincesBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ConqueredProvincesOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_DevelopedInfrastructureOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ExistsAny;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ExistsNot;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_HasVariable;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_HasVariableNot;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_HaveAlliance;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_HaveDefensivePact;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_HaveNonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_IncreasedManpowerBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_InvestedInEconomyBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_IsNotAtWar;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_IsNotPlayer;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_IsVassalOfCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_LargestProducer_ProductionOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_OpinionBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_OpinionOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceBuildingsBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceBuildingsLimitOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceBuildingsOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceControlledByCiv;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceEconomyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceGrowthRateBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceHasBuilding;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceInfrastructureBelow;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceInfrastructureOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceIsOccupied;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceManpowerOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvincePopulationOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceTaxEfficiencyOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_ProvinceUnrestOver;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_RandomChance;
/*      */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Value;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationEventsData_Variables;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import com.codedisaster.steamworks.SteamUGC;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class EventsManager {
/*  192 */   public static Image eventIMG = null;
/*  193 */   public static String loadedEventIMG = "";
/*      */   
/*  195 */   public static List<Event> events = new ArrayList<>();
/*  196 */   public static int iEventsSize = 0;
/*      */   
/*  198 */   public static List<Event> eventsSiege = new ArrayList<>();
/*  199 */   public static int iEventsSiegeSize = 0;
/*      */   
/*  201 */   public static List<Event> eventsGlobal = new ArrayList<>();
/*  202 */   public static int iEventsGlobalSize = 0;
/*      */   
/*  204 */   public static List<Event> eventsScenario = new ArrayList<>();
/*  205 */   public static int iEventsScenarioSize = 0;
/*      */   
/*  207 */   public static List<Event> eventsSiegeScenario = new ArrayList<>();
/*  208 */   public static int iEventsSiegeScenarioSize = 0;
/*      */   
/*  210 */   public static List<Event> eventsGlobalScenario = new ArrayList<>();
/*  211 */   public static int iEventsGlobalScenarioSize = 0;
/*      */   
/*  213 */   public static CivilizationEventsData_Variables eventsGlobal_Variables = new CivilizationEventsData_Variables();
/*      */   
/*  215 */   public static List<Image> missionImages = new ArrayList<>();
/*      */   
/*  217 */   public static List<String> runEvent = new ArrayList<>();
/*      */   
/*  219 */   public static List<Event_ExactDate> exactDate_Events = new ArrayList<>();
/*  220 */   public static List<Event_ExactDate> exactDate_EventsScenario = new ArrayList<>();
/*      */   
/*      */   public static class Event_ExactDate
/*      */   {
/*      */     public int eventID;
/*      */     public int day;
/*      */     public int month;
/*      */     public int year;
/*      */     
/*      */     public Event_ExactDate(int eventID, int day, int month, int year) {
/*  230 */       this.eventID = eventID;
/*  231 */       this.day = day;
/*  232 */       this.month = month;
/*  233 */       this.year = year;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static Event getActiveEvent(int id, int eventType) {
/*  240 */     switch (eventType) {
/*      */       case 0:
/*  242 */         return events.get(id);
/*      */       
/*      */       case 1:
/*  245 */         return eventsSiege.get(id);
/*      */       
/*      */       case 2:
/*  248 */         return eventsGlobal.get(id);
/*      */       
/*      */       case 3:
/*  251 */         return eventsScenario.get(id);
/*      */       
/*      */       case 4:
/*  254 */         return eventsSiegeScenario.get(id);
/*      */       
/*      */       case 5:
/*  257 */         return eventsGlobalScenario.get(id);
/*      */     } 
/*      */ 
/*      */     
/*  261 */     return events.get(id);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void runEvents(int turnID) {
/*  267 */     if (runEvent.size() > 0) {
/*  268 */       for (int i = runEvent.size() - 1; i >= 0; i--) {
/*  269 */         runEvent(i);
/*      */       }
/*      */     }
/*      */     
/*  273 */     runEvents_ExactDay();
/*      */     try {
/*      */       int i;
/*  276 */       for (i = turnID % GameValues.gameUpdate.GAME_UPDATE_EVENTS_EVENTS; i < iEventsSize; i += GameValues.gameUpdate.GAME_UPDATE_EVENTS_EVENTS) {
/*  277 */         for (int j = ((Event)events.get(i)).runCivsID % GameValues.gameUpdate.GAME_UPDATE_EVENTS_CIVS; j < Game.getCivsSize(); j += GameValues.gameUpdate.GAME_UPDATE_EVENTS_CIVS) {
/*  278 */           if (Game.getCiv(j).getNumOfProvinces() > 0 && (
/*  279 */             !((Event)events.get(i)).only_once || !(Game.getCiv(j)).eventsDataVariables.hasVariable(((Event)events.get(i)).id)))
/*      */           {
/*  281 */             if (((Event)events.get(i)).possible_to_run && ((Event)events.get(i)).runTriggers(j)) {
/*  282 */               updateRandomProvinceID(j);
/*      */               
/*  284 */               if (M_Players.isPlayer(j)) {
/*      */ 
/*      */                 
/*  287 */                 Game.player.addActiveEvent(0, i, 0);
/*      */                 
/*  289 */                 Game.addSimpleTask(new Game.SimpleTask(((Event)events.get(i)).id + "0", i)
/*      */                     {
/*      */                       public void update() {
/*  292 */                         Game.menuManager.rebuildInGame_Right();
/*      */                         
/*  294 */                         Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
/*      */                         
/*  296 */                         if (((Event)EventsManager.events.get(this.id)).popUp && !Game.menuManager.getVisibleInGame_Event()) {
/*  297 */                           Game.menuManager.rebuildInGame_Event(EventsManager.events.get(this.id), 0, this.id);
/*  298 */                           Game.soundsManager.playSound(SoundsManager.EVENT);
/*      */ 
/*      */                         
/*      */                         }
/*      */                       
/*      */                       }
/*      */                     });
/*      */               
/*      */               }
/*  307 */               else if (((Event)events.get(i)).options.size() > 0) {
/*  308 */                 int score = 0;
/*      */                 
/*  310 */                 for (int a = 0; a < ((Event)events.get(i)).options.size(); a++) {
/*  311 */                   score = (int)(score + ((EventOption)((Event)events.get(i)).options.get(a)).ai);
/*      */                 }
/*      */                 
/*  314 */                 int takeID = 0;
/*      */                 
/*  316 */                 if (score > 0) {
/*  317 */                   score = Game.oR.nextInt(score);
/*  318 */                   for (int k = 0, currentScore = 0; k < ((Event)events.get(i)).options.size(); k++) {
/*  319 */                     if (score <= currentScore + ((EventOption)((Event)events.get(i)).options.get(k)).ai) {
/*  320 */                       takeID = k;
/*      */                       
/*      */                       break;
/*      */                     } 
/*      */                   } 
/*      */                 } 
/*  326 */                 (Game.getCiv(j)).eventsDataVariables.addVariable(((Event)events.get(i)).id);
/*  327 */                 ((EventOption)((Event)events.get(i)).options.get(takeID)).executeOutcome(j);
/*      */               } 
/*      */             } 
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  335 */         ((Event)events.get(i)).runCivsID++;
/*  336 */         if (((Event)events.get(i)).runCivsID >= GameValues.gameUpdate.GAME_UPDATE_EVENTS_CIVS) {
/*  337 */           ((Event)events.get(i)).runCivsID = 0;
/*      */         }
/*      */       } 
/*      */       
/*  341 */       if (Game.SCENARIO_EVENTS) {
/*  342 */         for (i = turnID % GameValues.gameUpdate.GAME_UPDATE_EVENTS_EVENTS; i < iEventsScenarioSize; i += GameValues.gameUpdate.GAME_UPDATE_EVENTS_EVENTS) {
/*  343 */           for (int j = ((Event)eventsScenario.get(i)).runCivsID % GameValues.gameUpdate.GAME_UPDATE_EVENTS_CIVS; j < Game.getCivsSize(); j += GameValues.gameUpdate.GAME_UPDATE_EVENTS_CIVS) {
/*  344 */             if (Game.getCiv(j).getNumOfProvinces() > 0 && (
/*  345 */               !((Event)eventsScenario.get(i)).only_once || !(Game.getCiv(j)).eventsDataVariables.hasVariable(((Event)eventsScenario.get(i)).id)) && 
/*  346 */               ((Event)eventsScenario.get(i)).possible_to_run && ((Event)eventsScenario.get(i)).runTriggers(j)) {
/*  347 */               updateRandomProvinceID(j);
/*      */               
/*  349 */               if (M_Players.isPlayer(j)) {
/*      */ 
/*      */                 
/*  352 */                 Game.player.addActiveEvent(3, i, 0);
/*      */                 
/*  354 */                 Game.addSimpleTask(new Game.SimpleTask(((Event)eventsScenario.get(i)).id + "3", i)
/*      */                     {
/*      */                       public void update() {
/*  357 */                         Game.menuManager.rebuildInGame_Right();
/*      */                         
/*  359 */                         Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
/*      */                         
/*  361 */                         if (((Event)EventsManager.eventsScenario.get(this.id)).popUp && !Game.menuManager.getVisibleInGame_Event()) {
/*  362 */                           Game.menuManager.rebuildInGame_Event(EventsManager.eventsScenario.get(this.id), 3, this.id);
/*  363 */                           Game.soundsManager.playSound(SoundsManager.EVENT);
/*      */ 
/*      */                         
/*      */                         }
/*      */                       
/*      */                       }
/*      */                     });
/*      */               
/*      */               }
/*  372 */               else if (((Event)eventsScenario.get(i)).options.size() > 0) {
/*  373 */                 int score = 0;
/*      */                 
/*  375 */                 for (int a = 0; a < ((Event)eventsScenario.get(i)).options.size(); a++) {
/*  376 */                   score = (int)(score + ((EventOption)((Event)eventsScenario.get(i)).options.get(a)).ai);
/*      */                 }
/*      */                 
/*  379 */                 int takeID = 0;
/*      */                 
/*  381 */                 if (score > 0) {
/*  382 */                   score = Game.oR.nextInt(score);
/*  383 */                   for (int k = 0, currentScore = 0; k < ((Event)eventsScenario.get(i)).options.size(); k++) {
/*  384 */                     if (score <= currentScore + ((EventOption)((Event)eventsScenario.get(i)).options.get(k)).ai) {
/*  385 */                       takeID = k;
/*      */                       
/*      */                       break;
/*      */                     } 
/*      */                   } 
/*      */                 } 
/*  391 */                 (Game.getCiv(j)).eventsDataVariables.addVariable(((Event)eventsScenario.get(i)).id);
/*  392 */                 ((EventOption)((Event)eventsScenario.get(i)).options.get(takeID)).executeOutcome(j);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  400 */           ((Event)eventsScenario.get(i)).runCivsID++;
/*  401 */           if (((Event)eventsScenario.get(i)).runCivsID >= GameValues.gameUpdate.GAME_UPDATE_EVENTS_CIVS) {
/*  402 */             ((Event)eventsScenario.get(i)).runCivsID = 0;
/*      */           }
/*      */         } 
/*      */       }
/*  406 */     } catch (Exception ex) {
/*  407 */       CFG.exceptionStack(ex);
/*      */     } 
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
/*      */   public static final void runEvent(int runID) {}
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
/*      */   public static final void runEvents_ExactDay() {}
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
/*      */   public static final void runEvents_Siege(int iCivID, int iProvinceID) {}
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
/*  812 */   public static int runEventGlobalID = 0;
/*  813 */   public static int runEventGlobalID_Scenario = 0;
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
/*      */   public static final void runEvents_Global(int turnID) {}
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
/*      */   public static final void takeEventDecision(int iCivID, int eventType, int eventID, int optionID) {
/*      */     try {
/*  935 */       if (eventType == 2) {
/*  936 */         eventsGlobal_Variables.addVariable((getActiveEvent(eventID, eventType)).id);
/*      */       }
/*  938 */       else if (eventType == 5) {
/*  939 */         eventsGlobal_Variables.addVariable((getActiveEvent(eventID, eventType)).id);
/*      */       } else {
/*      */         
/*  942 */         (Game.getCiv(iCivID)).eventsDataVariables.addVariable((getActiveEvent(eventID, eventType)).id);
/*      */       } 
/*  944 */     } catch (Exception ex) {
/*  945 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  949 */       ((EventOption)(getActiveEvent(eventID, eventType)).options.get(optionID)).executeOutcome(iCivID);
/*  950 */     } catch (Exception ex) {
/*  951 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateRandomProvinceID(int iCivID) {
/*  958 */     if (Game.getCiv(iCivID).getNumOfProvinces() > 0) {
/*  959 */       (Game.getCiv(iCivID)).eventProvinceID = Game.getCiv(iCivID).getProvinceID(Game.oR.nextInt(Game.getCiv(iCivID).getNumOfProvinces()));
/*      */       
/*      */       return;
/*      */     } 
/*  963 */     if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID) {
/*  964 */       (Game.getCiv(iCivID)).eventProvinceID = Game.getCiv(iCivID).getCapitalProvinceID();
/*      */       
/*      */       return;
/*      */     } 
/*  968 */     if (iCivID == 0) {
/*  969 */       for (int i = 0; i < 500; i++) {
/*  970 */         (Game.getCiv(iCivID)).eventProvinceID = Game.oR.nextInt(Game.getProvincesSize());
/*      */         
/*  972 */         if (!Game.getProvince((Game.getCiv(iCivID)).eventProvinceID).getSeaProvince() && Game.getProvince((Game.getCiv(iCivID)).eventProvinceID).getWasteland() < 0) {
/*      */           return;
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadEvents() {
/*  982 */     if (CFG.isDesktop()) {
/*      */       try {
/*  984 */         boolean generateList = false;
/*      */         
/*  986 */         FileHandle tempFileT = FileManager.loadFile("game/events/generate_list.txt");
/*  987 */         generateList = Boolean.parseBoolean(tempFileT.readString());
/*      */         
/*  989 */         if (generateList) {
/*  990 */           FileHandle[] files = Gdx.files.local("game/events/common/").list();
/*      */           
/*  992 */           FileHandle fileWrite = Gdx.files.local("game/events/list_common.txt");
/*  993 */           fileWrite.writeString("", false);
/*      */           
/*  995 */           for (int i = 0; i < files.length; i++) {
/*  996 */             fileWrite.writeString(files[i].name() + ";", true);
/*      */           }
/*      */           
/*  999 */           FileHandle[] files2 = Gdx.files.local("game/events/siege/").list();
/*      */           
/* 1001 */           FileHandle fileWrite2 = Gdx.files.local("game/events/list_siege.txt");
/* 1002 */           fileWrite2.writeString("", false);
/*      */           
/* 1004 */           for (int j = 0; j < files2.length; j++) {
/* 1005 */             fileWrite2.writeString(files2[j].name() + ";", true);
/*      */           }
/*      */           
/* 1008 */           FileHandle[] files3 = Gdx.files.local("game/events/global/").list();
/*      */           
/* 1010 */           FileHandle fileWrite3 = Gdx.files.local("game/events/list_global.txt");
/* 1011 */           fileWrite3.writeString("", false);
/*      */           
/* 1013 */           for (int k = 0; k < files3.length; k++) {
/* 1014 */             fileWrite3.writeString(files3[k].name() + ";", true);
/*      */           }
/*      */         }
/*      */       
/* 1018 */       } catch (Exception ex) {
/* 1019 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 1024 */     loadEvents(0);
/* 1025 */     loadEvents(1);
/* 1026 */     loadEvents(2);
/*      */     
/* 1028 */     loadMissionImages();
/*      */   }
/*      */   
/*      */   public static final void loadEvents_Scenario() {
/* 1032 */     loadEvents_Scenario(3);
/* 1033 */     loadEvents_Scenario(4);
/* 1034 */     loadEvents_Scenario(5);
/*      */   }
/*      */   
/*      */   public static void clearEventsScenario() {
/* 1038 */     eventsScenario.clear();
/* 1039 */     eventsSiegeScenario.clear();
/* 1040 */     eventsGlobalScenario.clear();
/*      */     
/* 1042 */     iEventsScenarioSize = 0;
/* 1043 */     iEventsSiegeScenarioSize = 0;
/* 1044 */     iEventsGlobalScenarioSize = 0;
/*      */     
/* 1046 */     runEvent.clear();
/* 1047 */     exactDate_EventsScenario.clear();
/* 1048 */     exactDate_Events.clear();
/*      */   }
/*      */   
/*      */   public static final void loadEvents(int eventsType) {
/* 1052 */     String sEventsPath = (eventsType == 0) ? "common/" : ((eventsType == 1) ? "siege/" : "global/");
/* 1053 */     String sEventsPath_List = (eventsType == 0) ? "list_common.txt" : ((eventsType == 1) ? "list_siege.txt" : "list_global.txt");
/*      */     
/* 1055 */     if (CFG.isDesktop()) {
/* 1056 */       if (FileManager.IS_MAC) {
/*      */         try {
/* 1058 */           FileHandle tempFileT = FileManager.loadFile("game/events/" + sEventsPath_List);
/* 1059 */           String[] tempSplit = tempFileT.readString().split(";");
/*      */           
/* 1061 */           for (int j = 0, iSize = tempSplit.length; j < iSize; j++) {
/*      */             try {
/* 1063 */               if (tempSplit[j].length() > 0) {
/* 1064 */                 FileHandle tempFileEvent = FileManager.loadFile("game/events/" + sEventsPath + tempSplit[j]);
/* 1065 */                 loadEvent(eventsType, tempFileEvent.readString().split("\\r?\\n"));
/*      */               } 
/* 1067 */             } catch (Exception ex) {
/* 1068 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           } 
/* 1071 */         } catch (GdxRuntimeException ex) {
/* 1072 */           CFG.exceptionStack((Throwable)ex);
/*      */         } 
/*      */       }
/*      */       
/* 1076 */       FileHandle[] files = Gdx.files.internal("game/events/" + sEventsPath).list();
/*      */       
/* 1078 */       for (FileHandle file : files) {
/*      */         try {
/* 1080 */           loadEvent(eventsType, file.readString().split("\\r?\\n"));
/* 1081 */         } catch (Exception ex) {
/* 1082 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*      */       int i;
/* 1086 */       for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/* 1087 */         if (FileManager.IS_MAC) {
/* 1088 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(i) + "game/" + "events/" + sEventsPath).list();
/*      */         } else {
/* 1090 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "game/" + "events/" + sEventsPath).list();
/*      */         } 
/*      */         
/* 1093 */         for (FileHandle file : files) {
/*      */           try {
/* 1095 */             loadEvent(eventsType, file.readString().split("\\r?\\n"));
/* 1096 */           } catch (Exception ex) {
/* 1097 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 1102 */       for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/* 1103 */         files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "game/" + "events/" + sEventsPath).list();
/*      */         
/* 1105 */         for (FileHandle file : files) {
/*      */           try {
/* 1107 */             loadEvent(eventsType, file.readString().split("\\r?\\n"));
/* 1108 */           } catch (Exception ex) {
/* 1109 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/*      */       try {
/* 1116 */         FileHandle tempFileT = FileManager.loadFile("game/events/" + sEventsPath_List);
/* 1117 */         String[] tempSplit = tempFileT.readString().split(";");
/*      */         
/* 1119 */         for (int i = 0, iSize = tempSplit.length; i < iSize; i++) {
/*      */           try {
/* 1121 */             if (tempSplit[i].length() > 0) {
/* 1122 */               FileHandle tempFileEvent = FileManager.loadFile("game/events/" + sEventsPath + tempSplit[i]);
/* 1123 */               loadEvent(eventsType, tempFileEvent.readString().split("\\r?\\n"));
/*      */             } 
/* 1125 */           } catch (Exception ex) {
/* 1126 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/* 1129 */       } catch (GdxRuntimeException ex) {
/* 1130 */         CFG.exceptionStack((Throwable)ex);
/*      */       } 
/*      */     } 
/*      */     
/* 1134 */     if (eventsType == 0) {
/* 1135 */       iEventsSize = events.size();
/*      */     }
/* 1137 */     else if (eventsType == 1) {
/* 1138 */       iEventsSiegeSize = eventsSiege.size();
/*      */     }
/* 1140 */     else if (eventsType == 2) {
/* 1141 */       iEventsGlobalSize = eventsGlobal.size();
/*      */       
/* 1143 */       GameValues.events.RUN_GLOBAL_EVENTS_EVERY_X_TURNS = Math.max(10, GameValues.events.RUN_GLOBAL_EVENTS_EVERY_X_TURNS / Math.max(1, iEventsGlobalSize));
/*      */     } 
/* 1145 */     if (eventsType == 3) {
/* 1146 */       iEventsScenarioSize = eventsScenario.size();
/*      */     }
/* 1148 */     else if (eventsType == 4) {
/* 1149 */       iEventsSiegeScenarioSize = eventsSiegeScenario.size();
/*      */     }
/* 1151 */     else if (eventsType == 5) {
/* 1152 */       iEventsGlobalScenarioSize = eventsGlobalScenario.size();
/*      */     } 
/*      */   }
/*      */   
/* 1156 */   public static String loadScenarioEventsTag = "";
/*      */   
/*      */   public static final void loadEvents_Scenario(int eventsType) {
/* 1159 */     String sEventsPath = (eventsType == 3) ? "common/" : ((eventsType == 4) ? "siege/" : "global/");
/* 1160 */     String sEventsPath_List = (eventsType == 3) ? "list_common.txt" : ((eventsType == 4) ? "list_siege.txt" : "list_global.txt");
/*      */     
/* 1162 */     if (CFG.isDesktop()) {
/* 1163 */       if (FileManager.IS_MAC) {
/*      */         
/*      */         try {
/*      */           try {
/* 1167 */             if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/").exists()) {
/* 1168 */               FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath_List);
/* 1169 */               String[] tempSplit = tempFileT.readString().split(";");
/*      */               
/* 1171 */               for (int j = 0, iSize = tempSplit.length; j < iSize; j++) {
/*      */                 try {
/* 1173 */                   if (tempSplit[j].length() > 0) {
/* 1174 */                     FileHandle tempFileEvent = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath + tempSplit[j]);
/* 1175 */                     loadEvent(eventsType, tempFileEvent.readString().split("\\r?\\n"));
/*      */                   } 
/* 1177 */                 } catch (Exception ex) {
/* 1178 */                   CFG.exceptionStack(ex);
/*      */                 } 
/*      */               } 
/*      */             } 
/* 1182 */           } catch (Exception ex) {
/* 1183 */             CFG.exceptionStack(ex);
/*      */           } 
/* 1185 */         } catch (GdxRuntimeException ex) {
/* 1186 */           CFG.exceptionStack((Throwable)ex);
/*      */         } 
/*      */       }
/*      */       
/* 1190 */       FileHandle[] files = Gdx.files.internal("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath).list();
/*      */       
/* 1192 */       for (FileHandle file : files) {
/*      */         try {
/* 1194 */           loadEvent(eventsType, file.readString().split("\\r?\\n"));
/* 1195 */         } catch (Exception ex) {
/* 1196 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*      */       int i;
/* 1200 */       for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/* 1201 */         if (FileManager.IS_MAC) {
/* 1202 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(i) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath).list();
/*      */         } else {
/* 1204 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath).list();
/*      */         } 
/*      */         
/* 1207 */         for (FileHandle file : files) {
/*      */           try {
/* 1209 */             loadEvent(eventsType, file.readString().split("\\r?\\n"));
/* 1210 */           } catch (Exception ex) {
/* 1211 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 1216 */       for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/* 1217 */         files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath).list();
/*      */         
/* 1219 */         for (FileHandle file : files) {
/*      */           try {
/* 1221 */             loadEvent(eventsType, file.readString().split("\\r?\\n"));
/* 1222 */           } catch (Exception ex) {
/* 1223 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */ 
/*      */       
/*      */       try {
/*      */         try {
/* 1232 */           if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/").exists()) {
/* 1233 */             FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath_List);
/* 1234 */             String[] tempSplit = tempFileT.readString().split(";");
/*      */             
/* 1236 */             for (int i = 0, iSize = tempSplit.length; i < iSize; i++) {
/*      */               try {
/* 1238 */                 if (tempSplit[i].length() > 0) {
/* 1239 */                   FileHandle tempFileEvent = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + loadScenarioEventsTag + "/" + "events/" + sEventsPath + tempSplit[i]);
/* 1240 */                   loadEvent(eventsType, tempFileEvent.readString().split("\\r?\\n"));
/*      */                 } 
/* 1242 */               } catch (Exception ex) {
/* 1243 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             } 
/*      */           } 
/* 1247 */         } catch (Exception ex) {
/* 1248 */           CFG.exceptionStack(ex);
/*      */         } 
/* 1250 */       } catch (GdxRuntimeException ex) {
/* 1251 */         CFG.exceptionStack((Throwable)ex);
/*      */       } 
/*      */     } 
/*      */     
/* 1255 */     if (eventsType == 0) {
/* 1256 */       iEventsSize = events.size();
/*      */     }
/* 1258 */     else if (eventsType == 1) {
/* 1259 */       iEventsSiegeSize = eventsSiege.size();
/*      */     }
/* 1261 */     else if (eventsType == 2) {
/* 1262 */       iEventsGlobalSize = eventsGlobal.size();
/*      */       
/* 1264 */       GameValues.events.RUN_GLOBAL_EVENTS_EVERY_X_TURNS = Math.max(10, GameValues.events.RUN_GLOBAL_EVENTS_EVERY_X_TURNS / Math.max(1, iEventsGlobalSize));
/*      */     } 
/* 1266 */     if (eventsType == 3) {
/* 1267 */       iEventsScenarioSize = eventsScenario.size();
/*      */     }
/* 1269 */     else if (eventsType == 4) {
/* 1270 */       iEventsSiegeScenarioSize = eventsSiegeScenario.size();
/*      */     }
/* 1272 */     else if (eventsType == 5) {
/* 1273 */       iEventsGlobalScenarioSize = eventsGlobalScenario.size();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static Event loadEvent(int eventsType, String[] sSplit) {
/*      */     try {
/* 1280 */       int iSize = sSplit.length;
/*      */       
/* 1282 */       boolean exactDate = false;
/* 1283 */       int exactDay = 1;
/* 1284 */       int exactMonth = 1;
/* 1285 */       int exactYear = 1;
/*      */       
/* 1287 */       if (iSize > 1) {
/* 1288 */         Event nEvent = new Event();
/*      */         
/* 1290 */         boolean inTrigger = false;
/* 1291 */         boolean inOption = false;
/*      */         
/* 1293 */         EventTrigger trigger = new EventTrigger();
/* 1294 */         EventOption option = new EventOption();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1301 */         int nextType = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1308 */         int triggerType = 0;
/*      */         
/* 1310 */         for (int i = 0; i < iSize; i++) {
/*      */ 
/*      */           
/*      */           try {
/* 1314 */             String[] sLine = sSplit[i].split("=");
/*      */             
/* 1316 */             if (sLine.length == 1) {
/* 1317 */               if (sLine[0].length() > 0) {
/* 1318 */                 if (inTrigger) {
/* 1319 */                   switch (sLine[0]) { case "trigger_and_end":
/*      */                     case "trigger_and_not_end":
/*      */                     case "trigger_or_end":
/*      */                     case "trigger_or_not_end":
/* 1323 */                       inTrigger = false;
/* 1324 */                       nEvent.addTrigger(trigger, triggerType);
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     case "next_and":
/* 1329 */                       nextType = 0;
/*      */                       break;
/*      */                     
/*      */                     case "next_and_not":
/* 1333 */                       nextType = 1;
/*      */                       break;
/*      */                     
/*      */                     case "next_or":
/* 1337 */                       nextType = 2;
/*      */                       break;
/*      */                     
/*      */                     case "next_or_not":
/* 1341 */                       nextType = 3;
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     default:
/* 1346 */                       CFG.LOG(" MISSING LEN=1 IN TRIGGER -> " + sLine[0] + " *** Line: " + (i + 1));
/*      */                       break; }
/*      */ 
/*      */ 
/*      */                 
/* 1351 */                 } else if (inOption) {
/* 1352 */                   switch (sLine[0]) {
/*      */ 
/*      */                     
/*      */                     case "option_end":
/* 1356 */                       inOption = false;
/* 1357 */                       nEvent.options.add(option);
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     case "next_and":
/* 1362 */                       nextType = 0;
/*      */                       break;
/*      */                     
/*      */                     case "next_and_not":
/* 1366 */                       nextType = 1;
/*      */                       break;
/*      */                     
/*      */                     case "next_or":
/* 1370 */                       nextType = 2;
/*      */                       break;
/*      */                     
/*      */                     case "next_or_not":
/* 1374 */                       nextType = 3;
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     default:
/* 1379 */                       CFG.LOG(" MISSING LEN=1 IN TRIGGER -> " + sLine[0] + " *** Line: " + (i + 1));
/*      */                       break;
/*      */                   } 
/*      */ 
/*      */                 
/*      */                 } else {
/* 1385 */                   switch (sLine[0]) {
/*      */                     
/*      */                     case "trigger_and":
/* 1388 */                       triggerType = 0;
/* 1389 */                       inTrigger = true;
/* 1390 */                       trigger = new EventTrigger();
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     case "trigger_and_not":
/* 1395 */                       triggerType = 1;
/* 1396 */                       inTrigger = true;
/* 1397 */                       trigger = new EventTrigger();
/*      */                       break;
/*      */ 
/*      */ 
/*      */                     
/*      */                     case "trigger_or":
/* 1403 */                       triggerType = 2;
/* 1404 */                       inTrigger = true;
/* 1405 */                       trigger = new EventTrigger();
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     case "trigger_or_not":
/* 1410 */                       triggerType = 3;
/* 1411 */                       inTrigger = true;
/* 1412 */                       trigger = new EventTrigger();
/*      */                       break;
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*      */                     case "option_btn":
/* 1419 */                       inOption = true;
/* 1420 */                       option = new EventOption();
/*      */                       break;
/*      */ 
/*      */                     
/*      */                     default:
/* 1425 */                       CFG.LOG(" MISSING LEN=1 -> " + sLine[0] + " *** Line: " + (i + 1));
/*      */                       break;
/*      */                   } 
/*      */ 
/*      */                 
/*      */                 } 
/*      */               }
/* 1432 */             } else if (sLine.length > 1) {
/* 1433 */               if (inTrigger) {
/* 1434 */                 switch (sLine[0]) {
/*      */                   case "random_chance":
/* 1436 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_RandomChance(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "invested_in_economy_over":
/* 1440 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_InvestedInEconomyOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "invested_in_economy_below":
/* 1444 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_InvestedInEconomyBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "developed_infrastructure_over":
/* 1448 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_DevelopedInfrastructureOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "developed_infrastructure_below":
/* 1452 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_DevelopedInfrastructureBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_conquered_provinces_over":
/* 1456 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ConqueredProvincesOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_conquered_provinces_below":
/* 1460 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ConqueredProvincesBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_wars_total_over":
/* 1464 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivWarsTotalOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_wars_total_below":
/* 1468 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivWarsTotalBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "increased_growth_rate_over":
/* 1472 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IncreasedGrowthRateOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "increased_growth_rate_below":
/* 1476 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IncreasedGrowthRateBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "increased_tax_efficiency_over":
/* 1480 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IncreasedTaxEfficiencyOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "increased_tax_efficiency_below":
/* 1484 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IncreasedTaxEfficiencyBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "increased_manpower_over":
/* 1488 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IncreasedManpowerOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "increased_manpower_below":
/* 1492 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IncreasedManpowerBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_resource":
/* 1496 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasResource(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   case "civ_has_resource_over":
/*      */                   case "civ_production_over":
/* 1500 */                     if (sLine.length > 2) {
/* 1501 */                       trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasResourceOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     }
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_economy_over":
/* 1507 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceEconomyOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_economy_below":
/* 1511 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceEconomyBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_growth_rate_over":
/* 1515 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceGrowthRateOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_growth_rate_below":
/* 1519 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceGrowthRateBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_tax_efficiency_over":
/* 1523 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceTaxEfficiencyOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_tax_efficiency_below":
/* 1527 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceTaxEfficiencyBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_population_over":
/* 1531 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvincePopulationOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_population_below":
/* 1535 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvincePopulationBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_manpower_over":
/* 1539 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceManpowerOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_manpower_below":
/* 1543 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceManpowerBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_income_over":
/* 1547 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceIncomeOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_income_below":
/* 1551 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceIncomeBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_religion_is":
/* 1555 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceReligionIs(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_religion_is_not":
/* 1559 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceReligionIsNot(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_unrest_over":
/* 1563 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceUnrestOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_unrest_below":
/* 1567 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceUnrestBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_infrastructure_over":
/* 1571 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceInfrastructureOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_infrastructure_below":
/* 1575 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceInfrastructureBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_buildings_over":
/* 1579 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceBuildingsOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_buildings_below":
/* 1583 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceBuildingsBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_defense_lvl_over":
/* 1587 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceDefenseLevelOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_defense_lvl_below":
/* 1591 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceDefenseLevelBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */ 
/*      */ 
/*      */                   
/*      */                   case "province_civ_has_core":
/* 1597 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceCivHasCore(Integer.parseInt(sLine[1]), sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_controlled_by":
/* 1602 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceControlledByCiv(Integer.parseInt(sLine[1]), sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_not_controlled_by":
/* 1606 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceControlledByCivNot(Integer.parseInt(sLine[1]), sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_has_building":
/* 1611 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceHasBuilding(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_capital_has_building":
/* 1616 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_HasBuilding(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_religion_is":
/* 1620 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_ReligionIs(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_buildings_limit_over":
/* 1625 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceBuildingsLimitOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_buildings_limit_below":
/* 1629 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceBuildingsBelow(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_is_capital":
/* 1634 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceIsCapital(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_is_occupied":
/* 1639 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceIsOccupied(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "province_is_not_occupied":
/* 1643 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceIsOccupiedNot(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_is_under_siege":
/* 1648 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ProvinceIsUnderSiege(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "buildings_constructed_over":
/* 1653 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "buildings_constructed_below":
/* 1657 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "administrative_buildings_constructed_over":
/* 1661 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedAdministrativeOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "administrative_buildings_constructed_below":
/* 1665 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedAdministrativeBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "economy_buildings_constructed_over":
/* 1669 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedEconomyOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "economy_buildings_constructed_below":
/* 1673 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedEconomyBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "military_buildings_constructed_over":
/* 1677 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedMilitaryOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "military_buildings_constructed_below":
/* 1681 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedMilitaryBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "unique_capital_buildings_constructed_over":
/* 1685 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedCapitalOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "unique_capital_buildings_constructed_below":
/* 1689 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Buildings_ConstructedCapitalBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "playing_time_over":
/* 1694 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_PlayingTimeOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "playing_time_below":
/* 1698 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_PlayingTimeBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */ 
/*      */                   
/*      */                   case "year_over":
/* 1704 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_YearOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "year_below":
/* 1708 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_YearBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "exact_day":
/* 1712 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ExactDay(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3])), nextType);
/* 1713 */                     exactDate = true;
/*      */                     
/* 1715 */                     exactDay = Integer.parseInt(sLine[1]);
/* 1716 */                     exactMonth = Integer.parseInt(sLine[2]);
/* 1717 */                     exactYear = Integer.parseInt(sLine[3]);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_provinces_over":
/* 1722 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivProvincesOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_provinces_below":
/* 1726 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivProvincesBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_provinces_equals":
/* 1730 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivProvincesEquals(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_population_over":
/* 1735 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivPopulationOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_population_below":
/* 1739 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivPopulationBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_economy_over":
/* 1744 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivEconomyOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_economy_below":
/* 1748 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivEconomyBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_capital_buildings_over":
/* 1753 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_BuildingsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_buildings_below":
/* 1757 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_BuildingsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_tax_efficiency_over":
/* 1761 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_TaxEfficiencyOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_tax_efficiency_below":
/* 1765 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_TaxEfficiencyBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_continent_is":
/* 1769 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_ContinentIs(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_continent_is_not":
/* 1773 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_ContinentIsNot(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_economy_over":
/* 1777 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_EconomyOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_economy_below":
/* 1781 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_EconomyBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_manpower_over":
/* 1785 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_ManpowerOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_manpower_below":
/* 1789 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_ManpowerBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_unrest_over":
/* 1793 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_UnrestOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_unrest_below":
/* 1797 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_UnrestBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_growth_rate_over":
/* 1801 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_GrowthRateOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_growth_rate_below":
/* 1805 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_GrowthRateBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_income_over":
/* 1809 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_IncomeOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_income_below":
/* 1813 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_IncomeBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_infrastructure_over":
/* 1817 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_InfrastructureOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_infrastructure_below":
/* 1821 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_InfrastructureBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_population_over":
/* 1825 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_PopulationOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_population_below":
/* 1829 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_PopulationBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_fort_level_over":
/* 1833 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_FortLevelOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_fort_level_below":
/* 1837 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_FortLevelBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_capital_is_occupied":
/* 1842 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_IsOccupied(), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_is_not_occupied":
/* 1846 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_IsOccupiedNot(), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_is_under_siege":
/* 1850 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapital_IsUnderSiege(), nextType);
/*      */                     break;
/*      */ 
/*      */ 
/*      */                   
/*      */                   case "civ_gold_over":
/* 1856 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivGoldOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_gold_below":
/* 1860 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivGoldBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_religion_is":
/* 1865 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivReligionIs(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_government_is":
/* 1869 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivGovernmentIs(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_allies_over":
/* 1874 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAlliesOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_allies_below":
/* 1878 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAlliesBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_defensive_pacts_over":
/* 1883 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivDefensivePactsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_defensive_pacts_below":
/* 1887 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivDefensivePactsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_non_aggression_pacts_over":
/* 1892 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivNonAggressionPactsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_non_aggression_pacts_below":
/* 1896 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivNonAggressionPactsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_vassals_over":
/* 1901 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivVassalsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_vassals_below":
/* 1905 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivVassalsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_neighbors_over":
/* 1910 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivNeighborsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_neighbors_below":
/* 1914 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivNeighborsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_unlocked_legacies_over":
/* 1919 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivUnlockedLegaciesOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_unlocked_legacies_below":
/* 1923 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivUnlockedLegaciesBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_unlocked_technologies_over":
/* 1928 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivUnlockedTechnologiesOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_unlocked_technologies_below":
/* 1932 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivUnlockedTechnologiesBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_unlocked_advantages_over":
/* 1937 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivUnlockedAdvantagesOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_unlocked_advantages_below":
/* 1941 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivUnlockedAdvantagesBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_rank_position_over":
/* 1946 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRankPositionOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_rank_position_below":
/* 1950 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRankPositionBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_prestige_over":
/* 1955 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRankPrestigeOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_prestige_below":
/* 1959 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRankPrestigeBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "is_civ":
/* 1964 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsCiv(sLine[1]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_battle_width_over":
/* 1969 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivBattleWidthOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_battle_width_below":
/* 1973 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivBattleWidthBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_military_academy_over":
/* 1977 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMilitaryAcademyOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_military_academy_below":
/* 1981 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMilitaryAcademyBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_military_academy_for_generals_over":
/* 1985 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMilitaryAcademyForGeneralsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_military_academy_for_generals_below":
/* 1989 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMilitaryAcademyForGeneralsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_city_over":
/* 1993 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapitalCityOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_capital_city_below":
/* 1997 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivCapitalCityBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_supreme_court_over":
/* 2001 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivSupremeCourtOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_supreme_court_below":
/* 2005 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivSupremeCourtBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_nuclear_reactor_over":
/* 2009 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivNuclearReactorOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_nuclear_reactor_below":
/* 2013 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivNuclearReactorBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_regiments_limit_over":
/* 2018 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRegimentsLimitOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_regiments_limit_below":
/* 2022 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRegimentsLimitBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_regiments_over":
/* 2026 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRegimentsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_regiments_below":
/* 2030 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRegimentsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_regiments_over_regiments_limit":
/* 2034 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRegimentsOverRegimentsLimit(Boolean.parseBoolean(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_gold_over_max_amount_of_gold":
/* 2038 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivGoldOver_MaxAmountOfGold(Boolean.parseBoolean(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_administrative_advisor_skill_over":
/* 2042 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAdministrativeAdvisorSkillOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_administrative_advisor_skill_below":
/* 2046 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAdministrativeAdvisorSkillBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_economic_advisor_skill_over":
/* 2050 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivEconomyAdvisorSkillOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_economic_advisor_skill_below":
/* 2054 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivEconomyAdvisorSkillBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_innovation_advisor_skill_over":
/* 2058 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivInnovationAdvisorSkillOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_innovation_advisor_skill_below":
/* 2062 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivInnovationAdvisorSkillBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_military_advisor_skill_over":
/* 2066 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMilitaryAdvisorSkillOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_military_advisor_skill_below":
/* 2070 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMilitaryAdvisorSkillBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_advisor_age_over":
/* 2075 */                     if (sLine.length > 2) {
/* 2076 */                       trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAdvisor_AgeOver(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])), nextType);
/*      */                     }
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_advisor_production_efficiency_over":
/* 2082 */                     if (sLine.length > 2) {
/* 2083 */                       trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAdvisor_ProductionEfficiencyOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     }
/*      */                     break;
/*      */                   
/*      */                   case "civ_advisor_construction_cost_over":
/* 2088 */                     if (sLine.length > 2) {
/* 2089 */                       trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivAdvisor_ConstructionCostOver(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])), nextType);
/*      */                     }
/*      */                     break;
/*      */ 
/*      */ 
/*      */                   
/*      */                   case "civ_manpower_over":
/* 2096 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivManpowerOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_manpower_below":
/* 2100 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivManpowerBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_max_manpower_over":
/* 2105 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMaxManpowerOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_max_manpower_below":
/* 2109 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivMaxManpowerBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_manpower_perc_over":
/* 2114 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivManpower_PercOfMax_Over(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_manpower_perc_below":
/* 2118 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivManpower_PercOfMax_Below(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_largest_producer_over":
/* 2123 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLargestProducerOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "largest_producer_production_over":
/* 2128 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_LargestProducer_ProductionOver(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_is_largest_producer":
/* 2133 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsLargestProducer(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_legacy_over":
/* 2138 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLegacyOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_legacy_below":
/* 2142 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLegacyBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "recruited_advisors_over":
/* 2147 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_RecruitedAdvisorsOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "recruited_advisors_below":
/* 2151 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_RecruitedAdvisorsBelow(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_inflation_over":
/* 2156 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivInflationOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_inflation_below":
/* 2160 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivInflationBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "alliance_special_is_leader":
/* 2165 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_AllianceIsLeader(), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "alliance_special_is_leader_id":
/* 2169 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_AllianceIsLeaderID(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "alliance_special_is_member_id":
/* 2173 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_AllianceIsInAlliance(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "alliance_special_is_not_member_id":
/* 2177 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_AllianceIsNotInAlliance(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_loans_over":
/* 2182 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLoansOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_loans_below":
/* 2186 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLoansBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_total_income_over":
/* 2191 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_total_income_below":
/* 2195 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_diplomacy_over":
/* 2200 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivDiplomacyOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_diplomacy_below":
/* 2204 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivDiplomacyBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_legacy_per_month_over":
/* 2209 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLegacyPerMonthOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_legacy_per_month_below":
/* 2213 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivLegacyPerMonthBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_research_per_month_over":
/* 2218 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivResearchPerMonthOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_research_per_month_below":
/* 2222 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivResearchPerMonthBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_income_taxation_over":
/* 2227 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeTaxationOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_income_taxation_below":
/* 2231 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeTaxationBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_income_economy_over":
/* 2235 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeEconomyOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_income_economy_below":
/* 2239 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeEconomyBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_income_production_over":
/* 2243 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeProductionOver(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_income_production_below":
/* 2247 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivIncomeProductionBelow(Float.parseFloat(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_is_at_war":
/* 2252 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsAtWar(), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_is_not_at_war":
/* 2256 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsNotAtWar(), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_is_at_war_days_over":
/* 2260 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsAtWar_DaysOver(Integer.parseInt(sLine[1])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civs_are_at_war":
/* 2265 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_AreAtWar(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civs_are_not_at_war":
/* 2269 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_AreNotAtWar(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_has_more_provinces_than_civ":
/* 2274 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasMoreProvinceThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_larger_population_than_civ":
/* 2278 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasLargerPopulationThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_larger_economy_than_civ":
/* 2282 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasLargerEconomyThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_larger_regiments_limit_than_civ":
/* 2286 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasLargerRegimentsLimitThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_more_regiments_than_civ":
/* 2290 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasMoreRegimentsThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_higher_ranking_than_civ":
/* 2294 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasHigherRankThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_more_technologies_than_civ":
/* 2298 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivHasMoreTechsThanCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civs_are_rivals":
/* 2303 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivsAreRivals(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_rivalry":
/* 2307 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRivaledCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_has_rivalry_not":
/* 2311 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivRivaledCivNot(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_is_vassal_of_civ":
/* 2315 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsVassalOfCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */ 
/*      */                   
/*      */                   case "civs_are_neighbors":
/* 2321 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivsAreNeighbors(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civs_are_not_neighbors":
/* 2325 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivsAreNeighborsNot(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civs_opinion_over":
/* 2330 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_OpinionOver(sLine[1], sLine[2], Float.parseFloat(sLine[3])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civs_opinion_below":
/* 2334 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_OpinionBelow(sLine[1], sLine[2], Float.parseFloat(sLine[3])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civs_have_defensive_pact":
/* 2339 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HaveDefensivePact(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civs_have_non_aggression":
/* 2343 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HaveNonAggressionPact(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civs_have_alliance":
/* 2347 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HaveAlliance(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civs_have_truce":
/* 2351 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HaveTruce(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_have_guarantee":
/* 2356 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HaveGuarantee(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_have_military_access":
/* 2360 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HaveMilitaryAccess(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "has_variable":
/* 2365 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HasVariable(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "has_variable_not":
/* 2369 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HasVariableNot(sLine[1]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "has_variable_civ":
/* 2374 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_HasVariableCiv(sLine[1], sLine[2]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "is_puppet":
/* 2379 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsVassal(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "is_not_puppet":
/* 2383 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsNotVassal(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "is_player":
/* 2387 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsPlayer(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "is_not_player":
/* 2391 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_IsNotPlayer(sLine[1]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "exists":
/* 2396 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_Exists(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "not_exists":
/* 2400 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ExistsNot(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "exists_any":
/* 2404 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ExistsAny(sLine[1]), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "exists_any_not":
/* 2408 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_ExistsAnyNot(sLine[1]), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_tag_religion_is":
/* 2413 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivTag_ReligionIs(sLine[1], Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_tag_religion_is_not":
/* 2417 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivTag_ReligionIsNot(sLine[1], Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "civ_tag_government_is":
/* 2422 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivTag_GovernmentIs(sLine[1], Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */                   
/*      */                   case "civ_tag_government_is_not":
/* 2426 */                     trigger.addTrigger((EventTrigger_Value)new EventTrigger_CivTag_GovernmentIsNot(sLine[1], Integer.parseInt(sLine[2])), nextType);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   default:
/* 2431 */                     CFG.LOG(" MISSING IN TRIGGER -> " + sLine[0] + " *** Line: " + (i + 1));
/*      */                     break;
/*      */                 } 
/*      */ 
/*      */               
/* 2436 */               } else if (inOption) {
/* 2437 */                 List<Integer> unitID; List<Integer> armyID; switch (sLine[0]) {
/*      */                   case "name":
/* 2439 */                     option.name = sLine[1];
/*      */                     break;
/*      */                   
/*      */                   case "gold":
/* 2443 */                     option.outcome.add(new EventOutcome_Gold(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "gold_monthly_income":
/* 2447 */                     option.outcome.add(new EventOutcome_Gold_MonthlyIncome(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "legacy":
/* 2451 */                     option.outcome.add(new EventOutcome_Legacy(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "legacy_monthly":
/* 2455 */                     option.outcome.add(new EventOutcome_Legacy_Monthly(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "research":
/* 2459 */                     option.outcome.add(new EventOutcome_Research(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "inflation":
/* 2463 */                     option.outcome.add(new EventOutcome_Inflation(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "move_capital":
/* 2467 */                     option.outcome.add(new EventOutcome_MoveCapital(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "manpower":
/* 2471 */                     option.outcome.add(new EventOutcome_Manpower(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "ae_set":
/* 2475 */                     option.outcome.add(new EventOutcome_AggressiveExpansion_Set(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "advantage_points":
/* 2479 */                     option.outcome.add(new EventOutcome_AdvantagePoints(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "add_variable":
/* 2483 */                     option.outcome.add(new EventOutcome_AddVariable(sLine[1]));
/*      */                     break;
/*      */                   
/*      */                   case "add_variable2":
/* 2487 */                     option.outcome.add(new EventOutcome_AddVariable_Civ(sLine[1], sLine[2]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "ai_aggression":
/* 2492 */                     option.outcome.add(new EventOutcome_AI_Aggression(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "add_new_army":
/* 2497 */                     unitID = new ArrayList<>();
/* 2498 */                     armyID = new ArrayList<>();
/*      */                     
/*      */                     try {
/* 2501 */                       for (int z = 1; z < sLine.length - 1; z += 2) {
/* 2502 */                         unitID.add(Integer.valueOf(Integer.parseInt(sLine[z])));
/* 2503 */                         armyID.add(Integer.valueOf(Integer.parseInt(sLine[z + 1])));
/*      */                       } 
/* 2505 */                     } catch (Exception ex) {
/* 2506 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     
/* 2509 */                     option.outcome.add(new EventOutcome_AddArmy(unitID, armyID));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "military_academy":
/* 2514 */                     option.outcome.add(new EventOutcome_MilitaryAcademy(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "military_academy_generals":
/* 2518 */                     option.outcome.add(new EventOutcome_MilitaryAcademyForGenerals(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "capital_city_level":
/* 2522 */                     option.outcome.add(new EventOutcome_CapitalCityLevel(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "supreme_court":
/* 2526 */                     option.outcome.add(new EventOutcome_SupremeCourt(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "nuclear_reactor":
/* 2530 */                     option.outcome.add(new EventOutcome_NuclearReactor(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "set_civ_tag":
/* 2535 */                     option.outcome.add(new EventOutcome_SetCiv(sLine[1]));
/*      */                     break;
/*      */                   
/*      */                   case "set_civ_tag2":
/* 2539 */                     option.outcome.add(new EventOutcome_SetCiv2(sLine[1], sLine[2]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "declare_war":
/* 2544 */                     option.outcome.add(new EventOutcome_DeclareWar(sLine[1]));
/*      */                     break;
/*      */                   
/*      */                   case "declare_war2":
/* 2548 */                     option.outcome.add(new EventOutcome_DeclareWar2(sLine[1], sLine[2]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "player_set_civ":
/* 2553 */                     option.outcome.add(new EventOutcome_PlayerChangeCiv(sLine[1]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "change_ideology":
/* 2558 */                     option.outcome.add(new EventOutcome_ChangeIdeology(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "change_religion":
/* 2562 */                     option.outcome.add(new EventOutcome_ChangeReligion(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "change_ideology_civ":
/* 2566 */                     option.outcome.add(new EventOutcome_ChangeIdeologyCiv(Integer.parseInt(sLine[1]), sLine[2]));
/*      */                     break;
/*      */                   
/*      */                   case "change_religion_civ":
/* 2570 */                     option.outcome.add(new EventOutcome_ChangeReligionCiv(Integer.parseInt(sLine[1]), sLine[2]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "run_event":
/* 2575 */                     option.outcome.add(new EventOutcome_RunEvent(sLine[1]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "promote_advisor":
/* 2580 */                     option.outcome.add(new EventOutcome_PromoteAdvisor(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */ 
/*      */ 
/*      */                   
/*      */                   case "join_alliance_special_id_first_tier":
/* 2586 */                     option.outcome.add(new EventOutcome_JoinAllianceSpecialFirstTier(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "join_alliance_special_id_second_tier":
/* 2590 */                     option.outcome.add(new EventOutcome_JoinAllianceSpecialSecondTier(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "leave_alliance_special_id":
/* 2594 */                     option.outcome.add(new EventOutcome_LeaveAllianceSpecial(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "kill_advisor":
/* 2599 */                     option.outcome.add(new EventOutcome_KillAdvisor(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "kill_ruler":
/* 2603 */                     option.outcome.add(new EventOutcome_KillRuler());
/*      */                     break;
/*      */                   
/*      */                   case "kill_ruler_chance":
/* 2607 */                     option.outcome.add(new EventOutcome_KillRuler_Chance(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "add_general":
/* 2611 */                     option.outcome.add(new EventOutcome_AddGeneral());
/*      */                     break;
/*      */                   
/*      */                   case "price_change":
/* 2615 */                     option.outcome.add(new EventOutcome_Resource_PriceChange(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_up":
/* 2619 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeUp(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_down":
/* 2623 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeDown(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_group":
/* 2627 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeGroup(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_group_up":
/* 2631 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeGroupUp(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_group_down":
/* 2635 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeGroupDown(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_random":
/* 2639 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeRandom(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_random_up":
/* 2643 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeRandomUp(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4])));
/*      */                     break;
/*      */                   
/*      */                   case "price_change_random_down":
/* 2647 */                     option.outcome.add(new EventOutcome_Resource_PriceChangeRandomDown(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3]), Integer.parseInt(sLine[4])));
/*      */                     break;
/*      */                   
/*      */                   case "add_general2":
/* 2651 */                     option.outcome.add(new EventOutcome_AddGeneral_Character(sLine[1]));
/*      */                     break;
/*      */                   
/*      */                   case "add_general3":
/* 2655 */                     option.outcome.add(new EventOutcome_AddGeneral_CharacterAttackDefense(sLine[1], Integer.parseInt(sLine[2]), Integer.parseInt(sLine[3])));
/*      */                     break;
/*      */                   
/*      */                   case "add_ruler":
/*      */                     try {
/* 2660 */                       option.outcome.add(new EventOutcome_AddRuler(sLine[1], sLine[2], sLine[3], Integer.parseInt(sLine[4]), Integer.parseInt(sLine[5]), Integer.parseInt(sLine[6])));
/* 2661 */                     } catch (Exception ex) {
/* 2662 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */                   
/*      */                   case "add_advisor":
/* 2667 */                     option.outcome.add(new EventOutcome_AddAdvisor(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "add_advisor2":
/* 2671 */                     option.outcome.add(new EventOutcome_AddAdvisor_Character(sLine[2], Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "annex":
/*      */                     try {
/* 2677 */                       if (sLine.length > 1 && sLine[1] != null && sLine[1].length() > 0) {
/* 2678 */                         String[] tSplit = sLine[1].split(";");
/*      */                         
/* 2680 */                         List<Integer> nProvinces = new ArrayList<>();
/*      */                         
/* 2682 */                         for (int j = 0; j < tSplit.length; j++) {
/*      */                           try {
/* 2684 */                             nProvinces.add(Integer.valueOf(Integer.parseInt(tSplit[j])));
/* 2685 */                           } catch (Exception ex) {
/* 2686 */                             CFG.exceptionStack(ex);
/*      */                           } 
/*      */                         } 
/*      */                         
/* 2690 */                         if (nProvinces.size() > 0) {
/* 2691 */                           option.outcome.add(new EventOutcome_AnnexProvinces(nProvinces));
/*      */                         }
/*      */                       } 
/* 2694 */                     } catch (Exception ex) {
/* 2695 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "annex_from_civ":
/*      */                     try {
/* 2702 */                       if (sLine.length > 2 && sLine[2] != null && sLine[2].length() > 0 && sLine[1].length() > 0) {
/* 2703 */                         String[] tSplit = sLine[2].split(";");
/*      */                         
/* 2705 */                         List<Integer> nProvinces = new ArrayList<>();
/*      */                         
/* 2707 */                         for (int j = 0; j < tSplit.length; j++) {
/*      */                           try {
/* 2709 */                             nProvinces.add(Integer.valueOf(Integer.parseInt(tSplit[j])));
/* 2710 */                           } catch (Exception ex) {
/* 2711 */                             CFG.exceptionStack(ex);
/*      */                           } 
/*      */                         } 
/*      */                         
/* 2715 */                         if (nProvinces.size() > 0) {
/* 2716 */                           option.outcome.add(new EventOutcome_AnnexProvincesFromCiv(sLine[1], nProvinces));
/*      */                         }
/*      */                       } 
/* 2719 */                     } catch (Exception ex) {
/* 2720 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "annex_by_civ_from_civ":
/*      */                     try {
/* 2727 */                       if (sLine.length > 3 && sLine[3] != null && sLine[3].length() > 0) {
/* 2728 */                         String[] tSplit = sLine[3].split(";");
/*      */                         
/* 2730 */                         List<Integer> nProvinces = new ArrayList<>();
/*      */                         
/* 2732 */                         for (int j = 0; j < tSplit.length; j++) {
/*      */                           try {
/* 2734 */                             nProvinces.add(Integer.valueOf(Integer.parseInt(tSplit[j])));
/* 2735 */                           } catch (Exception ex) {
/* 2736 */                             CFG.exceptionStack(ex);
/*      */                           } 
/*      */                         } 
/*      */                         
/* 2740 */                         if (nProvinces.size() > 0) {
/* 2741 */                           option.outcome.add(new EventOutcome_AnnexedProvincesByCivFromCiv(sLine[1], sLine[2], nProvinces));
/*      */                         }
/*      */                       } 
/* 2744 */                     } catch (Exception ex) {
/* 2745 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "make_puppet":
/*      */                     try {
/* 2752 */                       option.outcome.add(new EventOutcome_Vassalize(sLine[1], sLine[2]));
/* 2753 */                     } catch (Exception ex) {
/* 2754 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "annex_civ":
/*      */                     try {
/* 2761 */                       if (sLine.length > 1 && sLine[1] != null && sLine[1].length() > 0) {
/* 2762 */                         option.outcome.add(new EventOutcome_AnnexCivilization(sLine[1]));
/*      */                       }
/* 2764 */                     } catch (Exception ex) {
/* 2765 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */                   
/*      */                   case "annexed_by_civ":
/*      */                     try {
/* 2771 */                       if (sLine.length > 1 && sLine[1] != null && sLine[1].length() > 0) {
/* 2772 */                         option.outcome.add(new EventOutcome_AnnexedByCivilization(sLine[1]));
/*      */                       }
/* 2774 */                     } catch (Exception ex) {
/* 2775 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "add_alliance":
/*      */                     try {
/* 2782 */                       option.outcome.add(new EventOutcome_Alliance(sLine[1], sLine[2]));
/* 2783 */                     } catch (Exception ex) {
/* 2784 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "explode":
/*      */                     try {
/* 2791 */                       option.outcome.add(new EventOutcome_Explode(sLine[1]));
/* 2792 */                     } catch (Exception ex) {
/* 2793 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "add_non_aggression":
/*      */                     try {
/* 2800 */                       option.outcome.add(new EventOutcome_NonAggressionPact(sLine[1], sLine[2]));
/* 2801 */                     } catch (Exception ex) {
/* 2802 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */                   
/*      */                   case "add_military_access":
/*      */                     try {
/* 2808 */                       option.outcome.add(new EventOutcome_MilitaryAccess(sLine[1], sLine[2]));
/* 2809 */                     } catch (Exception ex) {
/* 2810 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */                   
/*      */                   case "add_guarantee":
/*      */                     try {
/* 2816 */                       option.outcome.add(new EventOutcome_Guarantee(sLine[1], sLine[2]));
/* 2817 */                     } catch (Exception ex) {
/* 2818 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */                   
/*      */                   case "add_defensive_pact":
/*      */                     try {
/* 2824 */                       option.outcome.add(new EventOutcome_DefensivePact(sLine[1], sLine[2]));
/* 2825 */                     } catch (Exception ex) {
/* 2826 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */                   
/*      */                   case "add_truce":
/*      */                     try {
/* 2832 */                       option.outcome.add(new EventOutcome_AddTruce(sLine[1], sLine[2]));
/* 2833 */                     } catch (Exception ex) {
/* 2834 */                       CFG.exceptionStack(ex);
/*      */                     } 
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "ai":
/* 2840 */                     option.ai = Float.parseFloat(sLine[1]);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "play_music":
/* 2845 */                     option.outcome.add(new EventOutcome_PlayMusic(sLine[1]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_add_core_civ":
/* 2850 */                     option.outcome.add(new EventOutcome_Province_ID_CoreAdd(Integer.parseInt(sLine[1]), sLine[2]));
/*      */                     break;
/*      */                   
/*      */                   case "province_remove_core_civ":
/* 2854 */                     option.outcome.add(new EventOutcome_Province_ID_CoreRemove(Integer.parseInt(sLine[1]), sLine[2]));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "province_economy":
/* 2859 */                     option.outcome.add(new EventOutcome_Province_Economy(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_economy_id":
/* 2863 */                     option.outcome.add(new EventOutcome_Province_Economy_ID(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_economy_capital":
/* 2867 */                     option.outcome.add(new EventOutcome_Province_Economy_Capital(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_economy_all":
/* 2871 */                     option.outcome.add(new EventOutcome_Province_Economy_All(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_tax_efficiency":
/* 2875 */                     option.outcome.add(new EventOutcome_Province_TaxEfficiency(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_tax_efficiency_id":
/* 2879 */                     option.outcome.add(new EventOutcome_Province_TaxEfficiency_ID(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_tax_efficiency_capital":
/* 2883 */                     option.outcome.add(new EventOutcome_Province_TaxEfficiency_Capital(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_tax_efficiency_all":
/* 2887 */                     option.outcome.add(new EventOutcome_Province_TaxEfficiency_All(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_manpower":
/* 2891 */                     option.outcome.add(new EventOutcome_Province_Manpower(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_manpower_capital":
/* 2895 */                     option.outcome.add(new EventOutcome_Province_Manpower_Capital(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_manpower_all":
/* 2899 */                     option.outcome.add(new EventOutcome_Province_Manpower_All(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_manpower_id":
/* 2903 */                     option.outcome.add(new EventOutcome_Province_Manpower_ID(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_growth_rate":
/* 2907 */                     option.outcome.add(new EventOutcome_Province_GrowthRate(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_growth_rate_capital":
/* 2911 */                     option.outcome.add(new EventOutcome_Province_GrowthRate_Capital(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_growth_rate_all":
/* 2915 */                     option.outcome.add(new EventOutcome_Province_GrowthRate_All(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_growth_rate_id":
/* 2919 */                     option.outcome.add(new EventOutcome_Province_GrowthRate_ID(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_population":
/* 2923 */                     option.outcome.add(new EventOutcome_Province_Population(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_population_capital":
/* 2927 */                     option.outcome.add(new EventOutcome_Province_Population_Capital(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_population_all":
/* 2931 */                     option.outcome.add(new EventOutcome_Province_Population_All(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_religion":
/* 2935 */                     option.outcome.add(new EventOutcome_Province_Religion(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_religion_capital":
/* 2939 */                     option.outcome.add(new EventOutcome_Province_Religion_Capital(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_religion_all":
/* 2943 */                     option.outcome.add(new EventOutcome_Province_Religion_All(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_religion_id":
/* 2947 */                     option.outcome.add(new EventOutcome_Province_Religion_ID(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_devastation":
/* 2951 */                     option.outcome.add(new EventOutcome_Province_Devastation(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_devastation_capital":
/* 2955 */                     option.outcome.add(new EventOutcome_Province_Devastation_Capital(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_devastation_all":
/* 2959 */                     option.outcome.add(new EventOutcome_Province_Devastation_All(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_devastation_id":
/* 2963 */                     option.outcome.add(new EventOutcome_Province_Devastation_ID(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_unrest":
/* 2967 */                     option.outcome.add(new EventOutcome_Province_Unrest(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_unrest_capital":
/* 2971 */                     option.outcome.add(new EventOutcome_Province_Unrest_Capital(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_unrest_all":
/* 2975 */                     option.outcome.add(new EventOutcome_Province_Unrest_All(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_unrest_id":
/* 2979 */                     option.outcome.add(new EventOutcome_Province_Unrest_ID(Integer.parseInt(sLine[1]), Float.parseFloat(sLine[2])));
/*      */                     break;
/*      */                   
/*      */                   case "province_infrastructure":
/* 2983 */                     option.outcome.add(new EventOutcome_Province_Infrastructure(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_infrastructure_capital":
/* 2987 */                     option.outcome.add(new EventOutcome_Province_Infrastructure_Capital(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_infrastructure_all":
/* 2991 */                     option.outcome.add(new EventOutcome_Province_Infrastructure_All(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "province_infrastructure_id":
/* 2995 */                     option.outcome.add(new EventOutcome_Province_Infrastructure_ID(Integer.parseInt(sLine[1]), Integer.parseInt(sLine[2])));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "bonus_duration":
/* 3000 */                     option.bonus_duration = Integer.parseInt(sLine[1]);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   case "bonus_monthly_income":
/* 3005 */                     option.outcome.add(new EventOutcome_BonusMonthlyIncome(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_monthly_legacy":
/* 3009 */                     option.outcome.add(new EventOutcome_BonusMonthlyLegacy(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_monthly_legacy_percentage":
/* 3013 */                     option.outcome.add(new EventOutcome_BonusMonthlyLegacyPerc(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_tax_efficiency":
/* 3017 */                     option.outcome.add(new EventOutcome_BonusTaxEfficiency(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_province_maintenance":
/* 3021 */                     option.outcome.add(new EventOutcome_BonusProvinceMaintenance(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_buildings_maintenance_cost":
/* 3025 */                     option.outcome.add(new EventOutcome_BonusBuildingsMaintenanceCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_maintenance_cost":
/* 3029 */                     option.outcome.add(new EventOutcome_BonusMaintenanceCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_growth_rate":
/* 3033 */                     option.outcome.add(new EventOutcome_BonusGrowthRate(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_corruption":
/* 3037 */                     option.outcome.add(new EventOutcome_BonusCorruption(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_inflation":
/* 3041 */                     option.outcome.add(new EventOutcome_BonusInflation(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_production_efficiency":
/* 3045 */                     option.outcome.add(new EventOutcome_BonusProductionEfficiency(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_income_taxation":
/* 3049 */                     option.outcome.add(new EventOutcome_BonusIncomeTaxation(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_income_economy":
/* 3053 */                     option.outcome.add(new EventOutcome_BonusIncomeEconomy(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_income_production":
/* 3057 */                     option.outcome.add(new EventOutcome_BonusIncomeProduction(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_max_manpower":
/* 3061 */                     option.outcome.add(new EventOutcome_BonusMaxManpower(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_max_manpower_percentage":
/* 3065 */                     option.outcome.add(new EventOutcome_BonusMaxManpowerPercentage(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_manpower_recovery_speed":
/* 3069 */                     option.outcome.add(new EventOutcome_BonusManpowerRecoverySpeed(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_reinforcement_speed":
/* 3073 */                     option.outcome.add(new EventOutcome_BonusReinforcementSpeed(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_army_morale_recovery":
/* 3077 */                     option.outcome.add(new EventOutcome_BonusArmyMoraleRecovery(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_war_score_cost":
/* 3081 */                     option.outcome.add(new EventOutcome_BonusWarScoreCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_army_maintenance":
/* 3085 */                     option.outcome.add(new EventOutcome_BonusArmyMaintenance(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_recruitment_time":
/* 3089 */                     option.outcome.add(new EventOutcome_BonusRecruitmentTime(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_recruit_army_cost":
/* 3093 */                     option.outcome.add(new EventOutcome_BonusRecruitArmyCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_recruit_army_first_line_cost":
/* 3097 */                     option.outcome.add(new EventOutcome_BonusRecruitArmyFirstLineCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_recruit_army_second_line_cost":
/* 3101 */                     option.outcome.add(new EventOutcome_BonusRecruitArmySecondLineCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_research":
/* 3105 */                     option.outcome.add(new EventOutcome_BonusResearch(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_research_points":
/* 3109 */                     option.outcome.add(new EventOutcome_BonusResearchPoints(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_construction_cost":
/* 3113 */                     option.outcome.add(new EventOutcome_BonusConstructionCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_administration_buildings_cost":
/* 3117 */                     option.outcome.add(new EventOutcome_BonusAdministrationBuildingsCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_military_buildings_cost":
/* 3121 */                     option.outcome.add(new EventOutcome_BonusMilitaryBuildingsCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_economy_buildings_cost":
/* 3125 */                     option.outcome.add(new EventOutcome_BonusEconomyBuildingsCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_construction_time":
/* 3129 */                     option.outcome.add(new EventOutcome_BonusConstructionTime(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_invest_in_economy_cost":
/* 3133 */                     option.outcome.add(new EventOutcome_BonusInvestInEconomyCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_maximum_amount_of_gold":
/* 3137 */                     option.outcome.add(new EventOutcome_BonusMaximumAmountOfGold(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_increase_manpower_cost":
/* 3141 */                     option.outcome.add(new EventOutcome_BonusIncreaseManpowerCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_increase_tax_efficiency_cost":
/* 3145 */                     option.outcome.add(new EventOutcome_BonusIncreaseTaxEfficiencyCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_develop_infrastructure_cost":
/* 3149 */                     option.outcome.add(new EventOutcome_BonusDevelopInfrastructureCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_increase_growth_rate_cost":
/* 3153 */                     option.outcome.add(new EventOutcome_BonusIncreaseGrowthRateCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_generals_attack":
/* 3157 */                     option.outcome.add(new EventOutcome_BonusGeneralAttack(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_generals_defense":
/* 3161 */                     option.outcome.add(new EventOutcome_BonusGeneralDefense(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_units_attack":
/* 3165 */                     option.outcome.add(new EventOutcome_BonusUnitsAttack(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_units_defense":
/* 3169 */                     option.outcome.add(new EventOutcome_BonusUnitsDefense(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_max_morale":
/* 3173 */                     option.outcome.add(new EventOutcome_BonusMaxMorale(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_army_movement_speed":
/* 3177 */                     option.outcome.add(new EventOutcome_BonusArmyMovementSpeed(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_siege_effectiveness":
/* 3181 */                     option.outcome.add(new EventOutcome_BonusSiegeEffectiveness(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_improve_relations_modifier":
/* 3185 */                     option.outcome.add(new EventOutcome_BonusImproveRelationsModifier(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_loan_interest":
/* 3189 */                     option.outcome.add(new EventOutcome_BonusLoanInterest(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_loans_limit":
/* 3193 */                     option.outcome.add(new EventOutcome_BonusLoansLimit(Integer.parseInt(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_aggressive_expansion":
/* 3197 */                     option.outcome.add(new EventOutcome_BonusAggressiveExpansion(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_income_from_vassals":
/* 3201 */                     option.outcome.add(new EventOutcome_BonusIncomeFromVassals(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_revolutionary_risk":
/* 3205 */                     option.outcome.add(new EventOutcome_BonusRevolutionaryRisk(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_core_cost":
/* 3209 */                     option.outcome.add(new EventOutcome_BonusCoreCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_religion_cost":
/* 3213 */                     option.outcome.add(new EventOutcome_BonusReligionCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_advisor_cost":
/* 3217 */                     option.outcome.add(new EventOutcome_BonusAdvisorCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_general_cost":
/* 3221 */                     option.outcome.add(new EventOutcome_BonusGeneralCost(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_disease_death_rate":
/* 3225 */                     option.outcome.add(new EventOutcome_BonusDiseaseDeathRate(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_diplomacy_points":
/* 3229 */                     option.outcome.add(new EventOutcome_BonusDiplomacyPoints(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_battle_width":
/* 3233 */                     option.outcome.add(new EventOutcome_BonusBattleWidth(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_discipline":
/* 3237 */                     option.outcome.add(new EventOutcome_BonusDiscipline(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_manpower_recovery_from_disbanded_army":
/* 3241 */                     option.outcome.add(new EventOutcome_BonusManpowerRecoveryFromADisbandedArmy(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_advisors_max_level":
/* 3245 */                     option.outcome.add(new EventOutcome_BonusAdvisorMaxLevel(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_all_characters_life_expectancy":
/* 3249 */                     option.outcome.add(new EventOutcome_BonusAllCharactersLifeExpectancy(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */                   
/*      */                   case "bonus_regiments_limit":
/* 3253 */                     option.outcome.add(new EventOutcome_BonusRegimentsLimit(Float.parseFloat(sLine[1])));
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   default:
/* 3258 */                     CFG.LOG(" MISSING IN OPTION -> " + sLine[0] + " *** Line: " + (i + 1));
/*      */                     break;
/*      */                 } 
/*      */ 
/*      */               
/*      */               } else {
/* 3264 */                 switch (sLine[0]) {
/*      */                   case "id":
/* 3266 */                     nEvent.id = sLine[1];
/*      */                     break;
/*      */                   
/*      */                   case "title":
/* 3270 */                     nEvent.title = sLine[1];
/*      */                     break;
/*      */                   
/*      */                   case "desc":
/* 3274 */                     nEvent.desc = sLine[1];
/*      */                     break;
/*      */                   
/*      */                   case "mission_desc":
/* 3278 */                     nEvent.mission_desc = sLine[1];
/*      */                     break;
/*      */                   
/*      */                   case "image":
/* 3282 */                     nEvent.image = sLine[1];
/*      */                     break;
/*      */                   
/*      */                   case "only_once":
/* 3286 */                     nEvent.only_once = Boolean.parseBoolean(sLine[1]);
/*      */                     break;
/*      */                   
/*      */                   case "possible_to_run":
/* 3290 */                     nEvent.possible_to_run = Boolean.parseBoolean(sLine[1]);
/*      */                     break;
/*      */                   
/*      */                   case "show_in_missions":
/* 3294 */                     nEvent.show_in_missions = Boolean.parseBoolean(sLine[1]);
/*      */                     break;
/*      */                   
/*      */                   case "mission_image":
/* 3298 */                     nEvent.mission_image = Integer.parseInt(sLine[1]);
/*      */                     break;
/*      */                   
/*      */                   case "popUp":
/* 3302 */                     nEvent.popUp = Boolean.parseBoolean(sLine[1]);
/*      */                     break;
/*      */ 
/*      */                   
/*      */                   default:
/* 3307 */                     CFG.LOG(" MISSING -> " + sLine[0] + " *** Line: " + (i + 1));
/*      */                     break;
/*      */                 } 
/*      */               
/*      */               } 
/*      */             } 
/* 3313 */           } catch (Exception exr) {
/* 3314 */             CFG.exceptionStack(exr);
/*      */           } 
/*      */         } 
/*      */         
/* 3318 */         if (nEvent.addEvent()) {
/* 3319 */           if (eventsType == 999 || eventsType == 1000) {
/* 3320 */             return nEvent;
/*      */           }
/*      */           
/* 3323 */           if (eventsType == 0) {
/* 3324 */             events.add(nEvent);
/*      */             
/* 3326 */             if (exactDate) {
/* 3327 */               exactDate_Events.add(new Event_ExactDate(events.size() - 1, exactDay, exactMonth, exactYear));
/*      */             }
/*      */           }
/* 3330 */           else if (eventsType == 1) {
/* 3331 */             eventsSiege.add(nEvent);
/*      */           }
/* 3333 */           else if (eventsType == 2) {
/* 3334 */             eventsGlobal.add(nEvent);
/*      */           }
/* 3336 */           else if (eventsType == 3) {
/* 3337 */             eventsScenario.add(nEvent);
/*      */             
/* 3339 */             if (exactDate) {
/* 3340 */               exactDate_EventsScenario.add(new Event_ExactDate(eventsScenario.size() - 1, exactDay, exactMonth, exactYear));
/*      */             }
/*      */           }
/* 3343 */           else if (eventsType == 4) {
/* 3344 */             eventsSiegeScenario.add(nEvent);
/*      */           }
/* 3346 */           else if (eventsType == 5) {
/* 3347 */             eventsGlobalScenario.add(nEvent);
/*      */           } 
/*      */         } 
/*      */       } 
/* 3351 */     } catch (Exception ex) {
/* 3352 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3355 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void loadMissionImages() {
/*      */     try {
/* 3362 */       FileHandle tempFileT = FileManager.loadFile("game/events/imagesMissions/numOfImages.txt");
/* 3363 */       int numOfImages = Integer.parseInt(tempFileT.readString());
/*      */       
/* 3365 */       for (int i = 0; i < numOfImages; i++) {
/* 3366 */         if (FileManager.loadFile("game/events/imagesMissions/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 3367 */           missionImages.add(new Image(ImageManager.loadTexture("game/events/imagesMissions/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */         } else {
/*      */           
/* 3370 */           missionImages.add(new Image(ImageManager.loadTexture("game/events/imagesMissions/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */         }
/*      */       
/*      */       } 
/* 3374 */     } catch (Exception ex) {
/* 3375 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void loadEventIMG(String sName) {
/* 3382 */     if (sName.equals(loadedEventIMG)) {
/*      */       return;
/*      */     }
/*      */     
/* 3386 */     if (eventIMG != null) {
/* 3387 */       eventIMG.dispose();
/* 3388 */       eventIMG = null;
/*      */     } 
/*      */     
/*      */     try {
/* 3392 */       if (FileManager.loadFile("game/events/images/" + CFG.getRescouresPath_Short() + sName).exists()) {
/* 3393 */         eventIMG = new Image(ImageManager.loadTexture_RGB888("game/events/images/" + CFG.getRescouresPath_Short() + sName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */       } else {
/*      */         
/* 3396 */         eventIMG = new Image(ImageManager.loadTexture_RGB888("game/events/images/" + CFG.getRescouresPath_Short_H() + sName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */       } 
/*      */       
/* 3399 */       loadedEventIMG = sName;
/* 3400 */     } catch (Exception ex) {
/* 3401 */       eventIMG = new Image(ImageManager.loadTexture_RGB888("game/events/images/" + CFG.getRescouresPath_Short() + "default.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/* 3402 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\EventsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */