/*      */ package aoc.kingdoms.lukasz.map.civilization;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Civ;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_CivDiplomacy;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Civ_CreateNewArmy;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_Merge;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_MoveNoConnection;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Technology.AI_UnlockedTechnology;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Missions.Mission;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetMilitary;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetResearch;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetTaxation;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_MoveCapital;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeCapitalCity;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademyForGenerals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeNuclearReactor;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeSupremeCourt;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanTake;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_BattleTactics;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_LegacyUnlock;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied_NotAssigned;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Cancel;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.ColonizationManager;
/*      */ import aoc.kingdoms.lukasz.map.LawsManager;
/*      */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*      */ import aoc.kingdoms.lukasz.map.Loan;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.Ruler;
/*      */ import aoc.kingdoms.lukasz.map.RulersManager;
/*      */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*      */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyPosition;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.data.Civilization_ArmiesWithoutGenerals;
/*      */ import aoc.kingdoms.lukasz.map.civilization.data.Civilization_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.map.civilization.data.Civilization_Cores;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData3;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData4;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData2;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData3;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits_Player;
/*      */ import aoc.kingdoms.lukasz.map.province.Province;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyResearch;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Legacies;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Pixmap;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collections;
/*      */ import java.util.List;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Civilization
/*      */ {
/*      */   public int iCivID;
/*  105 */   public CivData civData = new CivData();
/*  106 */   public CivData3 civData3 = new CivData3();
/*  107 */   public CivData4 civData4 = new CivData4();
/*      */   
/*      */   public String sCivName;
/*      */   
/*      */   public String realTag;
/*      */   
/*      */   public Ruler ruler;
/*      */   
/*  115 */   public CivilizationEventsData eventsData = new CivilizationEventsData();
/*  116 */   public CivilizationEventsData2 eventsData2 = new CivilizationEventsData2();
/*  117 */   public CivilizationEventsData3 eventsData3 = new CivilizationEventsData3();
/*      */   
/*  119 */   public CivilizationEventsData_Variables eventsDataVariables = new CivilizationEventsData_Variables();
/*      */   
/*  121 */   public CivilizationGoldenAge goldenAge = new CivilizationGoldenAge();
/*      */   
/*  123 */   public int eventProvinceID = -1;
/*      */   
/*  125 */   public float fGold = 0.0F;
/*  126 */   public float fLegacy = 0.0F;
/*  127 */   public double fManpower = 0.0D;
/*  128 */   public float fDiplomacy = 0.0F;
/*      */   
/*  130 */   public Diplomacy diplomacy = new Diplomacy(); private int iR; private int iG;
/*      */   private int iB;
/*      */   private float fR;
/*      */   private float fG;
/*      */   private float fB;
/*  135 */   public int iCivRankID = 0;
/*      */   
/*  137 */   public int iCivRankPosition = 999;
/*  138 */   public float iCivRankScore = 0.0F;
/*  139 */   public float iCivRankScoreArmy = 0.0F;
/*      */   
/*  141 */   public int iIdeologyID = 0;
/*  142 */   public int iGroupID = 0;
/*      */   
/*  144 */   public int iRegiments = 0;
/*  145 */   public int iRegimentsLimit = 0;
/*      */   
/*  147 */   public int iUniqueResources = 0;
/*      */   
/*      */   public boolean haveAccessSea = false;
/*      */   
/*      */   public boolean canAccessSea = false;
/*      */   
/*      */   public boolean canColonize = false;
/*      */   
/*      */   public boolean canBuildNuke = false;
/*  156 */   public List<ProvinceInvest> nukesDaysLeft = new ArrayList<>();
/*  157 */   public int iNukesSize = 0;
/*      */   
/*  159 */   private List<CivilizationLegacy> legacies = new ArrayList<>();
/*  160 */   private int iLegaciesSize = 0;
/*      */   
/*  162 */   public List<MoveUnits> lMoveUnits = Collections.synchronizedList(new ArrayList<>());
/*      */   
/*      */   private int iMoveUnitsSize;
/*  165 */   public ArrayList<ArrayList<ArmyRecruit>> lArmyRecruit = new ArrayList<>();
/*      */   
/*      */   public int iArmyRecruitSize;
/*      */   
/*      */   public int iArmyRecruitSize_Total;
/*  170 */   public ConcurrentHashMap<String, Integer> lCreateNewArmy = new ConcurrentHashMap<>();
/*      */   
/*  172 */   private List<ArmyGeneral> lGeneralsNotAssigned = Collections.synchronizedList(new ArrayList<>());
/*  173 */   public int iGeneralsSize = 0;
/*      */ 
/*      */   
/*      */   public boolean isPlayerAlly = false;
/*      */   
/*      */   private int iNumOfProvinces;
/*      */   
/*  180 */   public float civStability_LostFrom100 = 0.0F;
/*      */   
/*  182 */   private List<Integer> lProvinces = new ArrayList<>();
/*      */   
/*  184 */   public Advisor advisorAdministration = new Advisor();
/*  185 */   public Advisor advisorEconomy = new Advisor();
/*  186 */   public Advisor advisorTechnology = new Advisor();
/*  187 */   public Advisor advisorMilitary = new Advisor();
/*      */ 
/*      */   
/*  190 */   public int iAlternativeTechResearch = -1;
/*      */ 
/*      */ 
/*      */   
/*  194 */   public List<Mission> lMissions = new ArrayList<>();
/*  195 */   public int iMissionsSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  199 */   public CivilizationsNeighbors civNeighbors = new CivilizationsNeighbors();
/*      */   
/*  201 */   public AI_Civ aiCiv = new AI_Civ();
/*  202 */   public AI_CivDiplomacy aiCivDiplomacy = new AI_CivDiplomacy();
/*      */   
/*  204 */   public AI_Civ_CreateNewArmy aiCivCreateNewArmy = new AI_Civ_CreateNewArmy();
/*  205 */   public AI_Merge aiMerge = new AI_Merge();
/*      */   
/*  207 */   public int aiUpdateID = 0;
/*      */ 
/*      */   
/*      */   public float aiScore;
/*      */   
/*  212 */   public AI_MoveNoConnection noConnectionMoveUnits = new AI_MoveNoConnection();
/*      */ 
/*      */ 
/*      */   
/*  216 */   public List<String> inBattles = new ArrayList<>();
/*      */   
/*  218 */   public List<Integer> underSiege = new ArrayList<>();
/*  219 */   public int underSiegeSize = 0;
/*      */   
/*  221 */   public List<Integer> occupiedProvinces = new ArrayList<>();
/*  222 */   public int occupiedProvincesSize = 0;
/*      */   
/*  224 */   public Civilization_ConvertReligion convertReligion = new Civilization_ConvertReligion();
/*  225 */   public Civilization_Cores civilizationCores = new Civilization_Cores();
/*  226 */   public Civilization_ArmiesWithoutGenerals armiesWithoutGenerals = new Civilization_ArmiesWithoutGenerals();
/*      */ 
/*      */ 
/*      */   
/*  230 */   public float fTotalIncomePerMonth = 0.0F;
/*  231 */   public float fTotalExpensesPerMonth = 0.0F;
/*      */   
/*  233 */   public float fArmyMaintenance = 0.0F;
/*      */   
/*  235 */   public float fIncomeLord = 0.0F;
/*  236 */   public float fExpenseVassal = 0.0F;
/*      */   
/*  238 */   public float fProsperity_AverageEconomy = 0.0F;
/*      */   
/*      */   public float getBalance() {
/*  241 */     return this.fTotalIncomePerMonth + this.civBonuses.MonthlyIncome - this.fTotalExpensesPerMonth;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  246 */   public float fLoansCost = 0.0F;
/*      */   
/*  248 */   public List<Loan> loans = new ArrayList<>();
/*  249 */   public int iLoansSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  253 */   public float fLegacyPerMonth = 0.0F;
/*      */   
/*  255 */   public double fManpowerMax = 0.0D;
/*  256 */   public double fManpowerPerMonth = 0.0D;
/*      */   
/*  258 */   public double fManpowerMax_ToLord = 0.0D;
/*      */   
/*  260 */   public float fResearchPerMonth = 0.0F;
/*      */   
/*  262 */   public float fDiplomacyMax = 0.0F;
/*  263 */   private float fDiplomacyPerMonth = 0.0F;
/*      */ 
/*      */ 
/*      */   
/*  267 */   public List<Integer> inAlliance = new ArrayList<>();
/*  268 */   public int inAllianceSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  272 */   public CivilizationBonuses civBonuses = new CivilizationBonuses();
/*      */   
/*  274 */   public List<CivilizationBonuses> civBonusesTemporary = new ArrayList<>();
/*  275 */   public int iCivBonusesTemporarySize = 0;
/*      */ 
/*      */ 
/*      */   
/*  279 */   public List<Integer> colonizationProvince = new ArrayList<>();
/*  280 */   public int iColonizationProvinceSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  284 */   public List<Boolean> lTechResearched = new ArrayList<>();
/*  285 */   public List<TechnologyResearch> lResearching = new ArrayList<>();
/*      */   
/*  287 */   public List<CivilizationLegacy> lAdvantages = new ArrayList<>();
/*  288 */   public int iAdvantagesSize = 0;
/*      */   
/*  290 */   private List<TechnologyTree.Building> unlockedBuildings = new ArrayList<>();
/*  291 */   private List<TechnologyTree.Unit> unlockedUnits = new ArrayList<>();
/*      */   
/*  293 */   public List<TechnologyTree.Unit> unitsBest = new ArrayList<>();
/*      */   
/*  295 */   public List<TechnologyTree.Unit> unitsBest_FirstLine = new ArrayList<>();
/*  296 */   public List<TechnologyTree.Unit> unitsBest_Flank = new ArrayList<>();
/*  297 */   public List<TechnologyTree.Unit> unitsBest_Support = new ArrayList<>();
/*  298 */   public List<TechnologyTree.Unit> unitsBest_Siege = new ArrayList<>();
/*      */   
/*  300 */   public int unitsBestSize = 0;
/*  301 */   public int unitsBest_FirstLineSize = 0;
/*  302 */   public int unitsBest_FlankSize = 0;
/*  303 */   public int unitsBest_SupportSize = 0;
/*  304 */   public int unitsBest_SiegeSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  308 */   public List<Integer> laws = new ArrayList<>();
/*      */ 
/*      */ 
/*      */   
/*  312 */   public List<Integer> goodsProduced = new ArrayList<>();
/*      */ 
/*      */   
/*  315 */   public int largestProducerNum = 0;
/*      */ 
/*      */ 
/*      */   
/*  319 */   public List<String> sTagsCanForm = new ArrayList<>();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  324 */   public List<ArmyPosition> armyPosition = Collections.synchronizedList(new ArrayList<>());
/*  325 */   public int iArmyPositionSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  329 */   public int iArmyImgID = 0;
/*      */   
/*  331 */   public int iCapitalNameWidth = 0;
/*  332 */   public int iCapitalNameHeight = 0;
/*      */ 
/*      */ 
/*      */   
/*  336 */   public MapScenarios.ScenarioCivData scenarioEditorData = new MapScenarios.ScenarioCivData();
/*      */ 
/*      */   
/*      */   private Image civFlag;
/*      */ 
/*      */   
/*      */   public List<String> lCivNameChars;
/*      */ 
/*      */   
/*      */   public int iCivNameLength;
/*      */ 
/*      */   
/*      */   public String sCivName_UpperCase;
/*      */ 
/*      */   
/*      */   public int iCivNameWidth;
/*      */ 
/*      */   
/*      */   public int iCivNameHeight;
/*      */ 
/*      */   
/*      */   private List<CivilizationRegion> lCivRegions;
/*      */ 
/*      */   
/*      */   private int iCivRegionsSize;
/*      */ 
/*      */   
/*      */   private boolean updateRegions;
/*      */ 
/*      */   
/*      */   public float fTotalProvincesValue;
/*      */ 
/*      */   
/*      */   public boolean warView_ParticipatesInWar;
/*      */ 
/*      */   
/*      */   public boolean warView_IsAggressor;
/*      */ 
/*      */   
/*      */   public boolean isFlagNearest;
/*      */ 
/*      */   
/*      */   public Color civColor;
/*      */ 
/*      */   
/*      */   public Color civColorMap;
/*      */ 
/*      */   
/*      */   public Color civColorFog;
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadScenario_A() {
/*  389 */     setCivName(Game.lang.getCiv(getCivTag()));
/*  390 */     updateCivilizationTAG();
/*  391 */     buildLaws();
/*      */   }
/*      */   
/*      */   public void loadScenario_B() {
/*  395 */     loadFlag();
/*      */   }
/*      */   
/*      */   public Civilization(int iCivID, String sCivTag, int iPuppetOfCivID, int iR, int iG, int iB, int iCapitalProvinceID, int iReligionID, int iGroupID)
/*      */   {
/*  400 */     this.civFlag = null;
/*      */ 
/*      */     
/*  403 */     this.iCivNameLength = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  411 */     this.lCivRegions = new ArrayList<>();
/*      */ 
/*      */     
/*  414 */     this.updateRegions = false;
/*      */ 
/*      */ 
/*      */     
/*  418 */     this.fTotalProvincesValue = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  574 */     this.warView_ParticipatesInWar = false;
/*  575 */     this.warView_IsAggressor = false;
/*      */ 
/*      */ 
/*      */     
/*  579 */     this.isFlagNearest = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  778 */     this.civColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*      */     
/*  780 */     this.civColorMap = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  781 */     this.civColorFog = new Color(1.0F, 1.0F, 1.0F, 1.0F); this.civData.t = sCivTag; this.realTag = Game.ideologiesManager.getRealTag(sCivTag); setCivName(Game.lang.getCiv(sCivTag)); this.iCivID = iCivID; this.civData.p = iPuppetOfCivID; this.civData.c = iCapitalProvinceID; setR(iR); setG(iG); setB(iB); this.civData.r = iReligionID; this.iGroupID = iGroupID; this.iArmyImgID = Images.army; this.isPlayerAlly = false; loadFlag(); updateCivilizationTAG(); buildLaws(); } public Civilization(int iCivID, String sCivTag, int iPuppetOfCivID, int iR, int iG, int iB, int iCapitalProvinceID, int iReligionID, int iGroupID, boolean loadScenario) { this.civFlag = null; this.iCivNameLength = 0; this.lCivRegions = new ArrayList<>(); this.updateRegions = false; this.fTotalProvincesValue = 1.0F; this.warView_ParticipatesInWar = false; this.warView_IsAggressor = false; this.isFlagNearest = false; this.civColor = new Color(1.0F, 1.0F, 1.0F, 1.0F); this.civColorMap = new Color(1.0F, 1.0F, 1.0F, 1.0F); this.civColorFog = new Color(1.0F, 1.0F, 1.0F, 1.0F); this.civData.t = sCivTag; this.realTag = Game.ideologiesManager.getRealTag(sCivTag); this.iCivID = iCivID; this.civData.p = iPuppetOfCivID; this.civData.c = iCapitalProvinceID; setR(iR); setG(iG); setB(iB); this.civData.r = iReligionID; this.iGroupID = iGroupID; this.iArmyImgID = Images.army; this.isPlayerAlly = false; }
/*      */   public final void addProvince_Just(int nProvinceID) { for (int i = 0; i < this.iNumOfProvinces; i++) { if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) return;  }  this.lProvinces.add(Integer.valueOf(nProvinceID)); updateNumOfProvinces(); }
/*      */   public final void addProvince_LoadScenario(int nProvinceID) { for (int i = 0; i < this.iNumOfProvinces; i++) { if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) return;  }  this.lProvinces.add(Integer.valueOf(nProvinceID)); this.iNumOfProvinces = this.lProvinces.size(); }
/*  784 */   public final void addProvince(int nProvinceID) { for (int i = 0; i < this.iNumOfProvinces; i++) { if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) return;  }  this.lProvinces.add(Integer.valueOf(nProvinceID)); updateNumOfProvinces(); Game.getProvince(nProvinceID).setCivRegionID(-1); this.convertReligion.checkProvince(nProvinceID, getCivID()); this.civilizationCores.checkProvince_Full(nProvinceID, getCivID()); } public final void removeProvince(int nProvinceID) { for (int i = 0; i < this.iNumOfProvinces; i++) { if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) { this.lProvinces.remove(i); updateNumOfProvinces(); break; }  }  Game.getProvince(nProvinceID).setCivRegionID(-1); this.convertReligion.removeProvince(nProvinceID); this.civilizationCores.removeProvince(nProvinceID); } public final void updateNumOfProvinces() { this.iNumOfProvinces = this.lProvinces.size(); if (this.iCivRankID != CivilizationRanking.getCivilizationRank(this.iNumOfProvinces)) { this.iCivRankID = CivilizationRanking.getCivilizationRank(this.iNumOfProvinces); Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID()); Game.gameThread.addCivUpdateLegacyPerMonth(getCivID()); Game.gameThread.addCivUpdateResearchPerMonth(getCivID()); Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iCivID); }  } public final void addArmyPosition(int nProvinceID, String key) { try { for (int i = this.iArmyPositionSize - 1; i >= 0; i--) { if (((ArmyPosition)this.armyPosition.get(i)).provinceID == nProvinceID && ((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) return;  }  this.armyPosition.add(new ArmyPosition(nProvinceID, key)); this.iArmyPositionSize = this.armyPosition.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmyPosition(int nProvinceID, String key) { try { for (int i = 0; i < this.iArmyPositionSize; i++) { if (((ArmyPosition)this.armyPosition.get(i)).provinceID == nProvinceID && ((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) { this.armyPosition.remove(i); this.iArmyPositionSize = this.armyPosition.size(); return; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public void updateArmyPosition(String key, int nProvinceID) { try { for (int i = 0; i < this.iArmyPositionSize; i++) { if (((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) { ((ArmyPosition)this.armyPosition.get(i)).provinceID = nProvinceID; return; }  }  this.armyPosition.add(new ArmyPosition(nProvinceID, key)); this.iArmyPositionSize = this.armyPosition.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public int getArmyPosition(int i) { try { return ((ArmyPosition)this.armyPosition.get(i)).provinceID; } catch (Exception ex) { CFG.exceptionStack(ex); return -1; }  } public String getArmyPositionKey(int i) { try { return ((ArmyPosition)this.armyPosition.get(i)).key; } catch (Exception ex) { CFG.exceptionStack(ex); return ""; }  } public final void clearArmyPosition() { this.armyPosition.clear(); this.iArmyPositionSize = 0; } public boolean armyExists(String key) { try { for (int i = 0; i < this.iArmyPositionSize; i++) { if (((ArmyPosition)this.armyPosition.get(i)).key.equals(key)) return true;  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return false; } public final boolean loadFlag() { if (FileManager.loadFile("gfx/flagsXH/" + getCivTag() + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + getCivTag() + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Linear); } else if (FileManager.loadFile("gfx/flagsXH/" + this.realTag + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + this.realTag + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Linear); } else if (FileManager.loadFile("gfx/flagsH/" + getCivTag() + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + getCivTag() + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Linear); } else if (FileManager.loadFile("gfx/flagsH/" + this.realTag + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + this.realTag + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Linear); } else if (FileManager.loadFile("gfx/flags/" + getCivTag() + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flags/" + getCivTag() + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Nearest); this.isFlagNearest = true; } else if (FileManager.loadFile("gfx/flags/" + this.realTag + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flags/" + this.realTag + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Nearest); this.isFlagNearest = true; } else if (FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + getCivTag() + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + getCivTag() + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Linear); } else if (FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + this.realTag + ".png").exists()) { this.civFlag = new Image(new Texture(FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + this.realTag + ".png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Linear); } else { this.civFlag = new Image(new Texture(FileManager.loadFile("gfx/flagsXH/ran.png"), Pixmap.Format.RGB888, false), Texture.TextureFilter.Nearest); this.isFlagNearest = true; }  return true; } public final Image getFlag() { return (this.civFlag == null) ? ImageManager.getImage(Images.randomCivilizationFlag) : this.civFlag; } public final void disposeFlag() { if (this.civFlag != null) { this.civFlag.getTexture().dispose(); this.civFlag = null; }  } public final void createCivilizationRegion(int nProvinceID) { this.lCivRegions.add(new CivilizationRegion(nProvinceID, this.iCivRegionsSize)); this.iCivRegionsSize = this.lCivRegions.size(); try { for (int i = 0; i < getNumOfProvinces(); i++) (Game.getProvince(getProvinceID(i))).wasCivRegion = false;  } catch (Exception exception) {} (Game.getProvince(nProvinceID)).wasCivRegion = true; buildCivilizationRegion(nProvinceID, this.iCivRegionsSize - 1); } private final void buildCivilizationRegion(int nProvinceID, int nCivRegionID) { for (int i = 0; i < Game.getProvince(nProvinceID).getNeighboringProvincesSize(); i++) { int neighborProvinceID = Game.getProvince(nProvinceID).getNeighboringProvinces(i); Province neighProvince = Game.getProvince(neighborProvinceID); if (neighProvince.getCivID() == this.iCivID && !neighProvince.wasCivRegion && neighProvince.getCivRegionID() < 0) { neighProvince.wasCivRegion = true; ((CivilizationRegion)this.lCivRegions.get(nCivRegionID)).addProvince(neighborProvinceID); neighProvince.setCivRegionID(nCivRegionID); CivilizationRegionsManager.updateIsProvinceAssigned(neighborProvinceID, true); buildCivilizationRegion(neighborProvinceID, nCivRegionID); }  }  } public final void setR(int nR) { this.iR = nR;
/*  785 */     this.fR = nR / 255.0F;
/*      */     
/*  787 */     this.civColor.r = this.fR;
/*  788 */     this.civColorMap.r = this.fR;
/*  789 */     this.civColorFog.r = Math.max(0.0F, this.fR - GameValues.fog.PROVINCE_FOG_COLOR_DIFFERENCE); }
/*      */   protected final boolean civRegionsContainsProvince(int nProvinceID) { for (int i = 0; i < this.iCivRegionsSize; i++) { if (((CivilizationRegion)this.lCivRegions.get(i)).containsProvince(nProvinceID)) return true;  }  return false; }
/*      */   public final void clearCivRegions() { for (int i = 0; i < getNumOfProvinces(); i++) Game.getProvince(getProvinceID(i)).setCivRegionID(-1);  this.lCivRegions.clear(); this.iCivRegionsSize = 0; }
/*      */   public final void clearCivRegions_Just() { this.lCivRegions.clear(); this.iCivRegionsSize = 0; }
/*  793 */   public final CivilizationRegion getCivRegion(int i) { return this.lCivRegions.get(i); } public final int getCivRegionsSize() { return this.iCivRegionsSize; } public final void setCivName(String sCivName) { if (sCivName.length() <= 0) sCivName = "AB";  this.sCivName = sCivName; GlyphLayout_Game glyphLayout = new GlyphLayout_Game(); glyphLayout.setText(Renderer.fontMain.get(0), sCivName); this.iCivNameWidth = (int)glyphLayout.width; this.iCivNameHeight = (int)glyphLayout.height; this.lCivNameChars = new ArrayList<>(); this.sCivName_UpperCase = sCivName.toUpperCase(); for (int i = 0; i < this.sCivName.length(); i++) this.lCivNameChars.add("" + this.sCivName_UpperCase.charAt(i));  this.iCivNameLength = this.lCivNameChars.size(); glyphLayout.setText(Renderer.fontMain.get(4), this.sCivName); this.iCapitalNameWidth = (int)glyphLayout.width; this.iCapitalNameHeight = (int)glyphLayout.height; } public final int getCivNameWidth() { return this.iCivNameWidth; } public final int getCivNameHeight() { return this.iCivNameHeight; } public final String getCivNameCharacter(int id) { return this.lCivNameChars.get(id); } public final int getCivNameLength() { return this.iCivNameLength; } public final boolean getUpdateRegions() { return this.updateRegions; } public final void setUpdateRegions(boolean updateRegions) { this.updateRegions = updateRegions; } public final int getIdeologyID() { return this.iIdeologyID; } public final void setIdeologyID(int iIdeologyID) { this.iIdeologyID = iIdeologyID; } public final int getReligionID() { return this.civData.r; } public final void setReligionID(int iReligionID) { this.civData.r = iReligionID; } public final void setReligionID_UpdateBonuses(int nReligionID) { Game.religionManager.updateCivBonuses(this.iCivID, this.civData.r, -1, true); this.civData.r = nReligionID; Game.religionManager.updateCivBonuses(this.iCivID, this.civData.r, 1, false); } public final void setG(int nG) { this.iG = nG;
/*  794 */     this.fG = nG / 255.0F;
/*      */     
/*  796 */     this.civColor.g = this.fG;
/*  797 */     this.civColorMap.g = this.fG;
/*  798 */     this.civColorFog.g = Math.max(0.0F, this.fG - GameValues.fog.PROVINCE_FOG_COLOR_DIFFERENCE); }
/*      */ 
/*      */   
/*      */   public final void setB(int nB) {
/*  802 */     this.iB = nB;
/*  803 */     this.fB = nB / 255.0F;
/*      */     
/*  805 */     this.civColor.b = this.fB;
/*  806 */     this.civColorMap.b = this.fB;
/*  807 */     this.civColorFog.b = Math.max(0.0F, this.fB - GameValues.fog.PROVINCE_FOG_COLOR_DIFFERENCE);
/*      */     
/*  809 */     updateVassalsColors();
/*      */   }
/*      */   
/*      */   public final void updateColorMap() {
/*  813 */     if (this.iCivID == getPuppetOfCivID()) {
/*  814 */       this.civColorMap = this.civColor;
/*      */     } else {
/*      */       
/*  817 */       this.civColorMap = CFG.getColorMixed_2(this.civColor, (Game.getCiv(getPuppetOfCivID())).civColor);
/*      */     } 
/*      */     
/*  820 */     this.civColorFog.r = Math.max(0.0F, this.civColorMap.r - GameValues.fog.PROVINCE_FOG_COLOR_DIFFERENCE);
/*  821 */     this.civColorFog.g = Math.max(0.0F, this.civColorMap.g - GameValues.fog.PROVINCE_FOG_COLOR_DIFFERENCE);
/*  822 */     this.civColorFog.b = Math.max(0.0F, this.civColorMap.b - GameValues.fog.PROVINCE_FOG_COLOR_DIFFERENCE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateVassalsColors() {
/*  828 */     for (int i = 0; i < this.diplomacy.iVassalsSize; i++) {
/*  829 */       Game.getCiv(((Vassal)this.diplomacy.lVassals.get(i)).c).updateColorMap();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getR_Int() {
/*  836 */     return this.iR;
/*      */   }
/*      */   
/*      */   public final int getG_Int() {
/*  840 */     return this.iG;
/*      */   }
/*      */   
/*      */   public final int getB_Int() {
/*  844 */     return this.iB;
/*      */   }
/*      */   
/*      */   public final float getR() {
/*  848 */     return this.fR;
/*      */   }
/*      */   
/*      */   public final float getG() {
/*  852 */     return this.fG;
/*      */   }
/*      */   
/*      */   public final float getB() {
/*  856 */     return this.fB;
/*      */   }
/*      */   
/*      */   public final Color getColor(float fAlpha) {
/*  860 */     return getRGB(fAlpha);
/*      */   }
/*      */   
/*      */   public final Color getRGB(float fAlpha) {
/*  864 */     return new Color(getR(), getG(), getB(), fAlpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final String getCivName() {
/*  870 */     return this.sCivName;
/*      */   }
/*      */   
/*      */   public final int getNumOfProvinces() {
/*  874 */     return this.iNumOfProvinces;
/*      */   }
/*      */   
/*      */   public final int getProvinceID(int i) {
/*      */     try {
/*  879 */       return ((Integer)this.lProvinces.get(i)).intValue();
/*  880 */     } catch (Exception ex) {
/*      */ 
/*      */       
/*  883 */       return -1;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final List<Integer> getProvinces() {
/*  888 */     return this.lProvinces;
/*      */   }
/*      */   
/*      */   public final int getCapitalProvinceID() {
/*  892 */     return this.civData.c;
/*      */   }
/*      */   
/*      */   public final void moveCapital_ToLargestProvince() {
/*  896 */     if (getNumOfProvinces() > 0) {
/*  897 */       int tBestID = 0;
/*      */       
/*  899 */       for (int i = getNumOfProvinces() - 1; i > 0; i--) {
/*  900 */         if (Game.getProvince(getProvinceID(tBestID)).getPopulationTotal() < Game.getProvince(getProvinceID(i)).getPopulationTotal()) {
/*  901 */           tBestID = i;
/*      */         }
/*      */       } 
/*      */       
/*  905 */       setCapitalProvinceID(getProvinceID(tBestID));
/*      */     } 
/*      */   }
/*      */   
/*      */   public final boolean moveCapital(int toProvinceID) {
/*  910 */     return moveCapital(toProvinceID, false);
/*      */   }
/*      */   
/*      */   public final boolean moveCapital(int toProvinceID, boolean fromMulti) {
/*  914 */     if (!fromMulti) {
/*  915 */       if (toProvinceID < 0 || toProvinceID >= Game.getProvincesSize() || toProvinceID == getCapitalProvinceID() || Game.getProvince(toProvinceID).isOccupied()) {
/*  916 */         return false;
/*      */       }
/*      */       
/*  919 */       if (this.fGold < GameValues.capital.MOVE_CAPITAL_COST) {
/*  920 */         return false;
/*      */       }
/*      */       
/*  923 */       if (SteamMultiManager.isHost()) {
/*  924 */         M_MoveCapital.serializeCommand(getCivID(), toProvinceID);
/*      */       } else {
/*      */         
/*  927 */         M_MoveCapital.requestCommand(getCivID(), toProvinceID);
/*  928 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/*  932 */     this.fGold -= GameValues.capital.MOVE_CAPITAL_COST;
/*      */     
/*  934 */     setCapitalProvinceID(toProvinceID);
/*      */     
/*  936 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setCapitalProvinceID(int nCapitalProvinceID) {
/*  941 */     if (Game.getProvince(this.civData.c).getCivID() == this.iCivID) {
/*  942 */       Game.getProvince(this.civData.c).setIsCapital(false);
/*  943 */       Game.getProvince(this.civData.c).updateBuildingLimit();
/*  944 */       Game.getProvince(this.civData.c).updateInfrastructureMax();
/*      */     } 
/*  946 */     this.civData.c = nCapitalProvinceID;
/*      */     
/*  948 */     if (Game.getProvince(this.civData.c).getCivID() == this.iCivID) {
/*  949 */       Game.getProvince(this.civData.c).setIsCapital(true);
/*  950 */       Game.getProvince(this.civData.c).updateBuildingLimit();
/*  951 */       Game.getProvince(this.civData.c).updateInfrastructureMax();
/*  952 */       Game.getProvince(this.civData.c).setDrawCities(true);
/*      */       
/*  954 */       Game.buildDistanceToCapital();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setCivTag(String sCivTag) {
/*  959 */     this.civData.t = sCivTag;
/*  960 */     this.realTag = Game.ideologiesManager.getRealTag(sCivTag);
/*      */     
/*  962 */     setCivName(Game.lang.getCiv(sCivTag));
/*      */   }
/*      */   
/*      */   public final void updateCivilizationTAG(String nCivTag, int iR, int iG, int iB) {
/*  966 */     setCivTag(nCivTag);
/*      */     
/*  968 */     setR(iR);
/*  969 */     setG(iG);
/*  970 */     setB(iB);
/*      */     
/*  972 */     updateCivilizationTAG();
/*  973 */     loadFlag();
/*      */     
/*  975 */     updateColorMap();
/*      */   }
/*      */   
/*      */   public final void updateCivilizationTAG() {
/*  979 */     setIdeologyID(Game.ideologiesManager.getIdeologyID(getCivTag()));
/*      */   }
/*      */   
/*      */   public final String getCivTag() {
/*  983 */     return this.civData.t;
/*      */   }
/*      */   
/*      */   public int getCivID() {
/*  987 */     return this.iCivID;
/*      */   }
/*      */   
/*      */   public final void setCivID(int iCivID) {
/*  991 */     this.iCivID = iCivID;
/*  992 */     this.civData.p = iCivID;
/*      */   }
/*      */   
/*      */   public final void setCivID_Just(int iCivID) {
/*  996 */     this.iCivID = iCivID;
/*      */   }
/*      */   
/*      */   public int getPuppetOfCivID() {
/* 1000 */     return this.civData.p;
/*      */   }
/*      */   
/*      */   public final void setPuppetOfCivID(int nPuppetOfCivID) {
/* 1004 */     if (nPuppetOfCivID != this.iCivID || nPuppetOfCivID != getPuppetOfCivID()) {
/* 1005 */       Game.getCiv(getPuppetOfCivID()).removeVassal(this.iCivID);
/*      */     }
/*      */     
/* 1008 */     this.civData.p = nPuppetOfCivID;
/*      */     
/* 1010 */     if (getPuppetOfCivID() != this.iCivID) {
/* 1011 */       Game.getCiv(getPuppetOfCivID()).addVassal(this.iCivID);
/*      */     }
/*      */     
/* 1014 */     updateColorMap();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addVassal(int nCivID) {
/*      */     try {
/* 1021 */       for (int i = 0; i < this.diplomacy.lVassals.size(); i++) {
/* 1022 */         if (((Vassal)this.diplomacy.lVassals.get(i)).c == nCivID) {
/*      */           return;
/*      */         }
/*      */       } 
/*      */       
/* 1027 */       this.diplomacy.lVassals.add(new Vassal(nCivID));
/* 1028 */       this.diplomacy.iVassalsSize = this.diplomacy.lVassals.size();
/* 1029 */     } catch (Exception ex) {
/* 1030 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void removeVassal(int nCivID) {
/*      */     try {
/* 1036 */       for (int i = 0; i < this.diplomacy.lVassals.size(); i++) {
/* 1037 */         if (((Vassal)this.diplomacy.lVassals.get(i)).c == nCivID) {
/* 1038 */           this.diplomacy.lVassals.remove(i);
/* 1039 */           this.diplomacy.iVassalsSize = this.diplomacy.lVassals.size();
/*      */           return;
/*      */         } 
/*      */       } 
/* 1043 */     } catch (Exception ex) {
/* 1044 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateVassalsIncome() {
/*      */     try {
/* 1050 */       this.fIncomeLord = 0.0F;
/*      */       
/* 1052 */       for (int i = 0; i < this.diplomacy.lVassals.size(); i++) {
/* 1053 */         this.fIncomeLord += (Game.getCiv(((Vassal)this.diplomacy.lVassals.get(i)).c)).fExpenseVassal;
/*      */       }
/* 1055 */     } catch (Exception ex) {
/* 1056 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateMoveInBattle(String key, boolean inBattle) {
/*      */     try {
/* 1064 */       for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1065 */         if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 1066 */           ((MoveUnits)this.lMoveUnits.get(i)).inBattle = inBattle;
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/* 1071 */     } catch (Exception ex) {
/* 1072 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final boolean newMove(int fromProvinceID, int toProvinceID, String key, int extraArmyY, boolean retreat) {
/* 1077 */     return newMove(fromProvinceID, toProvinceID, key, extraArmyY, retreat, false);
/*      */   }
/*      */   
/*      */   public final boolean newMove(int fromProvinceID, int toProvinceID, String key, int extraArmyY, boolean retreat, boolean fromMulti) {
/*      */     try {
/* 1082 */       if (fromProvinceID == toProvinceID) {
/* 1083 */         return false;
/*      */       }
/* 1085 */       if (NavalArmyManager.isNavalArmyDivision(fromProvinceID, key) && !NavalArmyManager.isCoastalOrSeaProvince(toProvinceID)) {
/* 1086 */         if (!fromMulti && getCivID() == Game.player.iCivID) {
/* 1087 */           Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*      */         }
/* 1089 */         return false;
/*      */       }
/*      */       
/* 1092 */       int armyID = Game.getProvince(fromProvinceID).getArmyKeyID(key);
/*      */       
/* 1088 */       if (armyID >= 0) {
/* 1089 */         MoveUnits nMoveUnits = null; if ((Game.getProvince(fromProvinceID).getArmy(armyID)).inBattle && 
/* 1090 */           Game.battleManager.isArmyInBattle(fromProvinceID, key)) {
/* 1091 */           return false;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1097 */         if (getCivID() == Game.player.iCivID) {
/* 1098 */           MoveUnits_Player moveUnits_Player = new MoveUnits_Player(getCivID(), fromProvinceID, toProvinceID, key, extraArmyY, retreat, false);
/*      */           
/* 1100 */           if (((MoveUnits)moveUnits_Player).iRouteSize > 2 && ((MoveUnits)moveUnits_Player).iRouteSize < GameValues.army.MOVE_UNITS_TRY_MOVING_LAND_IF_PATH_IS_BELOW_PLAYER && 
/* 1101 */             moveUnits_Player.haveSeaProvince()) {
/* 1102 */             MoveUnits_Player moveUnits_Player1 = new MoveUnits_Player(getCivID(), fromProvinceID, toProvinceID, key, extraArmyY, retreat, true);
/*      */             
/* 1104 */             if (((MoveUnits)moveUnits_Player1).iRouteSize > 1 && 
/* 1105 */               moveUnits_Player1.getWidthTotal() < moveUnits_Player.getWidthTotal()) {
/* 1106 */               moveUnits_Player = moveUnits_Player1;
/* 1107 */               moveUnits_Player1 = null;
/*      */             }
/*      */           
/*      */           }
/* 1111 */           nMoveUnits = moveUnits_Player;
/*      */         
/*      */         } else {
/*      */           
/* 1114 */           nMoveUnits = new MoveUnits(getCivID(), fromProvinceID, toProvinceID, key, extraArmyY, retreat, false);
/*      */           
/* 1116 */           if (nMoveUnits.iRouteSize > 2 && nMoveUnits.iRouteSize < GameValues.army.MOVE_UNITS_TRY_MOVING_LAND_IF_PATH_IS_BELOW && 
/* 1117 */             nMoveUnits.haveSeaProvince()) {
/* 1118 */             MoveUnits nMoveUnitsLand = new MoveUnits(getCivID(), fromProvinceID, toProvinceID, key, extraArmyY, retreat, true);
/*      */             
/* 1120 */             if (nMoveUnitsLand.iRouteSize > 1 && 
/* 1121 */               nMoveUnitsLand.getWidthTotal() < nMoveUnits.getWidthTotal()) {
/* 1122 */               nMoveUnits = nMoveUnitsLand;
/* 1123 */               nMoveUnitsLand = null;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 1130 */         if (nMoveUnits.iRouteSize > 1) {
/* 1131 */           for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1132 */             if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 1133 */               if (((MoveUnits)this.lMoveUnits.get(i)).inRetreat) {
/* 1134 */                 return false;
/*      */               }
/*      */               
/* 1137 */               if (((MoveUnits)this.lMoveUnits.get(i)).getToProvinceID() == nMoveUnits.getToProvinceID()) {
/* 1138 */                 nMoveUnits.doneMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).doneMovementProgressWidth;
/* 1139 */                 nMoveUnits.movementProgressOverWidth = ((MoveUnits)this.lMoveUnits.get(i)).movementProgressOverWidth;
/* 1140 */                 nMoveUnits.currentMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth;
/* 1141 */                 nMoveUnits.lCurrentMovingTime = ((MoveUnits)this.lMoveUnits.get(i)).lCurrentMovingTime;
/* 1142 */                 nMoveUnits.fCurrentMovingPercentage = ((MoveUnits)this.lMoveUnits.get(i)).fCurrentMovingPercentage;
/*      */                 
/* 1144 */                 removeMove(i);
/*      */                 break;
/*      */               } 
/* 1147 */               if (((MoveUnits)this.lMoveUnits.get(i)).getProgressPerc() >= GameValues.army.MOVE_UNITS_LOCKED_MOVE) {
/* 1148 */                 nMoveUnits = new MoveUnits(getCivID(), ((MoveUnits)this.lMoveUnits.get(i)).getToProvinceID(), toProvinceID, key, ((MoveUnits)this.lMoveUnits.get(i)).extraArmyY, ((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID());
/*      */                 
/* 1150 */                 if (nMoveUnits.iRouteSize > 1) {
/* 1151 */                   nMoveUnits.doneMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).doneMovementProgressWidth;
/* 1152 */                   nMoveUnits.movementProgressOverWidth = ((MoveUnits)this.lMoveUnits.get(i)).movementProgressOverWidth;
/* 1153 */                   nMoveUnits.currentMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth;
/* 1154 */                   nMoveUnits.lCurrentMovingTime = ((MoveUnits)this.lMoveUnits.get(i)).lCurrentMovingTime;
/* 1155 */                   nMoveUnits.fCurrentMovingPercentage = ((MoveUnits)this.lMoveUnits.get(i)).fCurrentMovingPercentage;
/*      */                   
/* 1157 */                   this.lMoveUnits.set(i, nMoveUnits);
/*      */                   
/* 1159 */                   if (!fromMulti) {
/* 1160 */                     if (SteamMultiManager.isHost()) {
/* 1161 */                       M_MoveUnits_Command_2.moveUnitsCommands.add(new M_MoveUnits_Command_2.MoveUnitsCommand(getCivID(), nMoveUnits));
/*      */                     } else {
/*      */                       
/* 1164 */                       M_MoveUnits_Command_2.serializeMoveUnits_Request(getCivID(), nMoveUnits);
/* 1165 */                       return true;
/*      */                     } 
/*      */                   }
/*      */                   
/* 1169 */                   (Game.getProvince(fromProvinceID).getArmy(armyID)).inRetreat = retreat;
/* 1170 */                   return true;
/*      */                 } 
/*      */                 
/* 1173 */                 return false;
/*      */               } 
/*      */ 
/*      */               
/* 1177 */               removeMove(i);
/*      */ 
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/* 1185 */           if (!fromMulti) {
/* 1186 */             if (SteamMultiManager.isHost()) {
/* 1187 */               M_MoveUnits_Command_2.moveUnitsCommands.add(new M_MoveUnits_Command_2.MoveUnitsCommand(getCivID(), nMoveUnits));
/*      */             } else {
/*      */               
/* 1190 */               M_MoveUnits_Command_2.serializeMoveUnits_Request(getCivID(), nMoveUnits);
/* 1191 */               return true;
/*      */             } 
/*      */           }
/*      */           
/* 1195 */           this.lMoveUnits.add(nMoveUnits);
/* 1196 */           this.iMoveUnitsSize = this.lMoveUnits.size();
/*      */           
/* 1198 */           (Game.getProvince(fromProvinceID).getArmy(armyID)).inRetreat = retreat;
/* 1199 */           Game.getProvince(fromProvinceID).getArmy(armyID).setInMovement(true);
/* 1200 */           Game.getProvince(fromProvinceID).updateArmyPosY();
/*      */           
/* 1202 */           Game.getProvince(fromProvinceID).updateIsUnderSiege();
/*      */           
/* 1204 */           return true;
/*      */         } 
/*      */         
/* 1207 */         return false;
/*      */       }
/*      */     
/* 1210 */     } catch (Exception ex) {
/* 1211 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1214 */     return false;
/*      */   }
/*      */   
/*      */   public final void addMove(M_MoveUnits_Command_2.MoveUnitsCommand moveUnitsCommand) {
/* 1218 */     MoveUnits moveUnits = new MoveUnits(moveUnitsCommand);
/*      */     
/* 1220 */     int fromArmyID = Game.getProvince(moveUnits.getFromProvinceID()).getArmyKeyID(moveUnits.key);
/*      */     
/* 1222 */     if (fromArmyID < 0) {
/* 1223 */       CFG.LOG("### Civ.addMove -> ARMY NOT FOUND ### ###, fromArmyID: " + fromArmyID + ", Civ: " + ((moveUnitsCommand.civID >= 0) ? Game.getCiv(moveUnitsCommand.civID).getCivName() : String.valueOf(moveUnitsCommand.civID)) + ", key: " + moveUnitsCommand.key);
/* 1224 */       CFG.LOG("moveUnits.key: " + moveUnits.key + ", From: " + Game.getProvince(moveUnits.getFromProvinceID()).getProvinceName() + ", To: " + Game.getProvince(moveUnits.getToProvinceID()).getProvinceName() + ", ToLast: " + Game.getProvince(moveUnits.getToProvinceLastID()).getProvinceName());
/*      */       
/* 1226 */       Game.ArmyPos armyPos = Game.findArmy_FullCheck(moveUnitsCommand.civID, moveUnits.key);
/*      */       
/* 1228 */       if (armyPos == null) {
/* 1229 */         CFG.LOG("Civ.addMove, armyPos: NULL !!!: " + Game.getCiv(moveUnitsCommand.civID).getCivName() + ", " + moveUnitsCommand.key);
/* 1230 */         CFG.LOG("Civ.addMove, armyPos: NULL !!!: " + Game.getCiv(moveUnitsCommand.civID).getCivName() + ", " + moveUnitsCommand.key);
/*      */       } else {
/*      */         
/* 1233 */         CFG.LOG("Civ.addMove, corrected Position, NEW: " + Game.getProvince(moveUnits.getFromProvinceID()).getProvinceName() + ", OLD: " + Game.getProvince(armyPos.iProvinceID).getProvinceName() + ", key: " + moveUnits.key);
/*      */         
/* 1235 */         ArmyDivision armyDivision = Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID);
/* 1236 */         armyDivision.provinceID = moveUnits.getFromProvinceID();
/*      */         
/* 1238 */         Game.getProvince(armyPos.iProvinceID).removeArmy(moveUnits.key);
/* 1239 */         Game.getProvince(moveUnits.getFromProvinceID()).addArmy(armyDivision);
/*      */       } 
/*      */     } 
/*      */     
/* 1243 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1244 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(moveUnits.key)) {
/* 1245 */         if (((MoveUnits)this.lMoveUnits.get(i)).getToProvinceID() != moveUnits.getToProvinceID())
/*      */         {
/*      */ 
/*      */           
/* 1249 */           if (((MoveUnits)this.lMoveUnits.get(i)).getProgressPerc() >= GameValues.army.MOVE_UNITS_LOCKED_MOVE) {
/* 1250 */             moveUnits.lCurrentMovingTime = ((MoveUnits)this.lMoveUnits.get(i)).lCurrentMovingTime;
/* 1251 */             moveUnits.fCurrentMovingPercentage = ((MoveUnits)this.lMoveUnits.get(i)).fCurrentMovingPercentage;
/*      */             
/* 1253 */             this.lMoveUnits.set(i, moveUnits);
/*      */             
/* 1255 */             int j = Game.getProvince(moveUnits.getFromProvinceID()).getArmyKeyID(moveUnitsCommand.key);
/*      */             
/* 1257 */             if (j >= 0) {
/* 1258 */               (Game.getProvince(moveUnits.getFromProvinceID()).getArmy(j)).inRetreat = moveUnits.inRetreat;
/* 1259 */               Game.getProvince(moveUnits.getFromProvinceID()).getArmy(j).setInMovement(true);
/*      */             } else {
/*      */               
/* 1262 */               CFG.LOG("armyID NOT FOUND -> Civ -> addMove");
/*      */             } 
/*      */             
/*      */             return;
/*      */           } 
/*      */         }
/* 1268 */         this.lMoveUnits.set(i, moveUnits);
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/* 1273 */     this.lMoveUnits.add(moveUnits);
/* 1274 */     this.iMoveUnitsSize = this.lMoveUnits.size();
/*      */     
/* 1276 */     int armyID = Game.getProvince(moveUnits.getFromProvinceID()).getArmyKeyID(moveUnitsCommand.key);
/*      */     
/* 1278 */     if (armyID >= 0) {
/* 1279 */       (Game.getProvince(moveUnits.getFromProvinceID()).getArmy(armyID)).inRetreat = moveUnits.inRetreat;
/* 1280 */       Game.getProvince(moveUnits.getFromProvinceID()).getArmy(armyID).setInMovement(true);
/* 1281 */       Game.getProvince(moveUnits.getFromProvinceID()).updateArmyPosY();
/*      */     } else {
/*      */       
/* 1284 */       CFG.LOG("armyID NOT FOUND -> Civ -> addMove");
/*      */     } 
/*      */     
/* 1287 */     Game.getProvince(moveUnits.getFromProvinceID()).updateIsUnderSiege();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void removeMove(int i) {
/*      */     try {
/* 1293 */       int tID = Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmyKeyID(((MoveUnits)this.lMoveUnits.get(i)).key);
/*      */       
/* 1295 */       if (tID >= 0) {
/* 1296 */         Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID).setInMovement(false);
/* 1297 */         (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).inRetreat = false;
/* 1298 */         (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftX_Scaled = 0;
/* 1299 */         (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftY_Scaled = 0;
/*      */       } else {
/*      */         
/* 1302 */         Game.ArmyPos armyPos = Game.findArmy_FullCheck(getCivID(), ((MoveUnits)this.lMoveUnits.get(i)).key);
/*      */         
/* 1304 */         if (armyPos != null) {
/* 1305 */           Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID).setInMovement(false);
/* 1306 */           (Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID)).inRetreat = false;
/* 1307 */           (Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID)).iShiftX_Scaled = 0;
/* 1308 */           (Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID)).iShiftY_Scaled = 0;
/*      */         }
/*      */       
/*      */       } 
/* 1312 */     } catch (Exception ex) {
/* 1313 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/* 1317 */       this.lMoveUnits.remove(i);
/* 1318 */     } catch (Exception exception) {}
/*      */ 
/*      */     
/* 1321 */     this.iMoveUnitsSize = this.lMoveUnits.size();
/*      */   }
/*      */   
/*      */   public final boolean cancelMove(String key) {
/* 1325 */     return cancelMove(key, false);
/*      */   }
/*      */   
/*      */   public final boolean cancelMove(String key, boolean fromMulti) {
/* 1329 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1330 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 1331 */         if (((MoveUnits)this.lMoveUnits.get(i)).inRetreat) {
/* 1332 */           return false;
/*      */         }
/*      */         
/* 1335 */         if (!fromMulti) {
/* 1336 */           if (SteamMultiManager.isHost()) {
/* 1337 */             M_MoveUnits_Cancel.serializeCommand(getCivID(), key);
/*      */           }
/* 1339 */           else if (getCivID() == Game.player.iCivID) {
/* 1340 */             M_MoveUnits_Cancel.serializeCommand(getCivID(), key);
/*      */           } 
/*      */         }
/*      */         
/* 1344 */         if (((MoveUnits)this.lMoveUnits.get(i)).getProgressPerc() >= GameValues.army.MOVE_UNITS_LOCKED_MOVE) {
/* 1345 */           MoveUnits nMoveUnits = new MoveUnits(getCivID(), ((MoveUnits)this.lMoveUnits.get(i)).getToProvinceID(), ((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID(), key, ((MoveUnits)this.lMoveUnits.get(i)).extraArmyY, ((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID());
/*      */           
/* 1347 */           nMoveUnits.doneMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).doneMovementProgressWidth;
/* 1348 */           nMoveUnits.movementProgressOverWidth = ((MoveUnits)this.lMoveUnits.get(i)).movementProgressOverWidth;
/* 1349 */           nMoveUnits.currentMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth;
/* 1350 */           nMoveUnits.lCurrentMovingTime = ((MoveUnits)this.lMoveUnits.get(i)).lCurrentMovingTime;
/* 1351 */           nMoveUnits.fCurrentMovingPercentage = ((MoveUnits)this.lMoveUnits.get(i)).fCurrentMovingPercentage;
/*      */           
/* 1353 */           this.lMoveUnits.set(i, nMoveUnits);
/*      */         } else {
/*      */           
/* 1356 */           int tID = Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmyKeyID(((MoveUnits)this.lMoveUnits.get(i)).key);
/*      */           
/* 1358 */           if (tID >= 0) {
/* 1359 */             Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID).setInMovement(false);
/* 1360 */             (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftX_Scaled = 0;
/* 1361 */             (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftY_Scaled = 0;
/*      */           } 
/*      */           
/* 1364 */           SiegeManager.checkForSiege(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID());
/*      */           
/* 1366 */           Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).updateArmyPosY();
/*      */           
/* 1368 */           removeMove(i);
/*      */         } 
/* 1370 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1374 */     return false;
/*      */   }
/*      */   
/*      */   public final boolean removeMove(String key) {
/* 1378 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1379 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 1380 */         int tID = Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmyKeyID(((MoveUnits)this.lMoveUnits.get(i)).key);
/*      */         
/* 1382 */         if (tID >= 0) {
/* 1383 */           Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID).setInMovement(false);
/* 1384 */           (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftX_Scaled = 0;
/* 1385 */           (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftY_Scaled = 0;
/*      */         } 
/*      */         
/* 1388 */         removeMove(i);
/* 1389 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1393 */     return false;
/*      */   }
/*      */   
/*      */   public final void clearMoveUnits() {
/* 1397 */     this.lMoveUnits.clear();
/* 1398 */     this.iMoveUnitsSize = this.lMoveUnits.size();
/*      */   }
/*      */   
/*      */   public final MoveUnits getMoveUnits(int i) {
/* 1402 */     return this.lMoveUnits.get(i);
/*      */   }
/*      */   
/*      */   public final void updateMoveUnits_Load(SaveGameManager.Save_Civ_MoveUnits civMoveUnits, boolean nInRetreat, boolean nInBattle) {
/* 1406 */     for (int i = this.iMoveUnitsSize - 1; i >= 0; i--) {
/* 1407 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(civMoveUnits.k)) {
/* 1408 */         ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth = civMoveUnits.m;
/*      */         
/* 1410 */         ((MoveUnits)this.lMoveUnits.get(i)).inRetreat = nInRetreat;
/* 1411 */         ((MoveUnits)this.lMoveUnits.get(i)).inBattle = nInBattle;
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final boolean isArmyMovingToProvince(String armyKey, int toProvinceID) {
/* 1418 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1419 */       if (((MoveUnits)this.lMoveUnits.get(i)).getToProvinceLastID() == toProvinceID && ((MoveUnits)this.lMoveUnits.get(i)).key.equals(armyKey)) {
/* 1420 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1424 */     return false;
/*      */   }
/*      */   
/*      */   public final int getMoveUnitsSize() {
/* 1428 */     return this.iMoveUnitsSize;
/*      */   }
/*      */   
/*      */   public final boolean isArmyMovingToProvince_MoveUnits(int provinceID) {
/* 1432 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1433 */       if (((MoveUnits)this.lMoveUnits.get(i)).getToProvinceLastID() == provinceID) {
/* 1434 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1438 */     return false;
/*      */   }
/*      */   
/*      */   public final boolean isInMoveUnits_ArmyKey(String key) {
/* 1442 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1443 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 1444 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1448 */     return false;
/*      */   }
/*      */   
/*      */   public final int armyMovingToProvince_MoveUnits(int provinceID) {
/* 1452 */     int out = 0;
/*      */     
/* 1454 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 1455 */       if (((MoveUnits)this.lMoveUnits.get(i)).getToProvinceLastID() == provinceID) {
/* 1456 */         ArmyDivision armyDivision = Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(((MoveUnits)this.lMoveUnits.get(i)).key);
/*      */         
/* 1458 */         if (armyDivision != null) {
/* 1459 */           out += armyDivision.iArmyRegimentSize;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1464 */     return out;
/*      */   }
/*      */   
/*      */   public final boolean recruitArmy(ArmyRecruit nArmyRecruit) {
/* 1468 */     return recruitArmy(nArmyRecruit, false);
/*      */   }
/*      */   
/*      */   public final boolean recruitArmy(ArmyRecruit nArmyRecruit, boolean fromMulti) {
/*      */     try {
/* 1473 */       if (NavalArmyManager.isMappedNavalUnitType(nArmyRecruit.unitID) && !NavalArmyManager.isCoastalOrSeaProvince(nArmyRecruit.provinceID)) {
/* 1474 */         if (!fromMulti && getCivID() == Game.player.iCivID) {
/* 1475 */           Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*      */         }
/* 1477 */         return false;
/*      */       }
/*      */       
/* 1480 */       if (!fromMulti) {
/* 1481 */         if (this.fGold < ArmyManager.getRecruitmentCost(getCivID(), nArmyRecruit.provinceID, nArmyRecruit.unitID, nArmyRecruit.armyID)) {
/* 1482 */           return false;
/*      */         }
/* 1484 */         if (this.fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/* 1485 */           return false;
/*      */         }
/*      */         
/* 1488 */         if (SteamMultiManager.isHost()) {
/* 1489 */           M_ArmyRecruit.armyRecruitList.add(nArmyRecruit);
/*      */         } else {
/*      */           
/* 1492 */           M_ArmyRecruit.requestCommand(nArmyRecruit);
/* 1493 */           return true;
/*      */         } 
/*      */       } 
/*      */       
/* 1497 */       int nID = -1;
/*      */       
/* 1499 */       nArmyRecruit.cost = ArmyManager.getRecruitmentCost(getCivID(), nArmyRecruit.provinceID, nArmyRecruit.unitID, nArmyRecruit.armyID);
/* 1500 */       nArmyRecruit.timeLeft = ArmyManager.getRecruitmentTime(getCivID(), nArmyRecruit.provinceID, nArmyRecruit.unitID, nArmyRecruit.armyID);
/*      */       
/* 1495 */       this.fGold -= nArmyRecruit.cost;
/* 1496 */       setManpower(this.fManpower - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/*      */       int i;
/* 1498 */       for (i = 0; i < this.iArmyRecruitSize; i++) {
/* 1499 */         if (((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).provinceID == nArmyRecruit.provinceID) {
/* 1500 */           nID = i;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 1505 */       if (nID >= 0) {
/* 1506 */         ((ArrayList<ArmyRecruit>)this.lArmyRecruit.get(nID)).add(nArmyRecruit);
/*      */       } else {
/*      */         
/* 1509 */         ArrayList<ArmyRecruit> nListArmyRecruit = new ArrayList<>();
/*      */         
/* 1511 */         nListArmyRecruit.add(nArmyRecruit);
/* 1512 */         this.lArmyRecruit.add(nListArmyRecruit);
/*      */       } 
/*      */       
/* 1515 */       this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */       
/* 1517 */       this.iArmyRecruitSize_Total = 0;
/* 1518 */       for (i = 0; i < this.iArmyRecruitSize; i++) {
/* 1519 */         this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(i)).size();
/*      */       }
/*      */       
/* 1522 */       if (getCivID() == Game.player.iCivID) {
/* 1523 */         Game.menuManager.addRebuildInGame_RightQueue();
/*      */       }
/* 1525 */       return true;
/* 1526 */     } catch (Exception ex) {
/* 1527 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/* 1530 */       return false;
/*      */     } 
/*      */   }
/*      */   public final void addRecruitArmy_Load(ArmyRecruit nArmyRecruit) {
/* 1534 */     int nID = -1;
/*      */     
/* 1536 */     for (int i = 0; i < this.iArmyRecruitSize; i++) {
/* 1537 */       if (((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).provinceID == nArmyRecruit.provinceID) {
/* 1538 */         nID = i;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1543 */     if (nID >= 0) {
/* 1544 */       ((ArrayList<ArmyRecruit>)this.lArmyRecruit.get(nID)).add(nArmyRecruit);
/*      */     } else {
/*      */       
/* 1547 */       ArrayList<ArmyRecruit> nListArmyRecruit = new ArrayList<>();
/*      */       
/* 1549 */       nListArmyRecruit.add(nArmyRecruit);
/* 1550 */       this.lArmyRecruit.add(nListArmyRecruit);
/*      */     } 
/*      */     
/* 1553 */     this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */   }
/*      */   
/*      */   public final void addRecruitArmy_LoadUpdateSize() {
/* 1557 */     this.iArmyRecruitSize_Total = 0;
/* 1558 */     for (int i = 0; i < this.iArmyRecruitSize; i++) {
/* 1559 */       this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(i)).size();
/*      */     }
/*      */   }
/*      */   
/*      */   public final boolean cancelRecruitArmy(ArmyRecruit nArmyRecruit) {
/* 1564 */     return cancelRecruitArmy(nArmyRecruit.provinceID);
/*      */   }
/*      */   
/*      */   public final boolean cancelRecruitArmy(int nProvinceID) {
/*      */     try {
/* 1569 */       for (int i = this.iArmyRecruitSize - 1; i >= 0; i--) {
/* 1570 */         if (((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).provinceID == nProvinceID) {
/* 1571 */           int tRemoveID = ((ArrayList)this.lArmyRecruit.get(i)).size() - 1;
/*      */           
/* 1573 */           this.fGold += ((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(tRemoveID)).cost;
/* 1574 */           setManpower(this.fManpower + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/* 1575 */           ((ArrayList)this.lArmyRecruit.get(i)).remove(tRemoveID);
/*      */           
/* 1577 */           if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1578 */             this.lArmyRecruit.remove(i);
/* 1579 */             this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */           } 
/*      */           
/* 1582 */           this.iArmyRecruitSize_Total = 0;
/* 1583 */           for (int o = 0; o < this.iArmyRecruitSize; o++) {
/* 1584 */             this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(o)).size();
/*      */           }
/*      */           
/* 1587 */           if (getCivID() == Game.player.iCivID) {
/* 1588 */             Game.menuManager.addRebuildInGame_RightQueue();
/*      */           }
/* 1590 */           return true;
/*      */         } 
/*      */       } 
/* 1593 */     } catch (Exception ex) {
/* 1594 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1597 */     return false;
/*      */   }
/*      */   
/*      */   public final void cancelRecruitArmy_All() {
/*      */     try {
/* 1602 */       for (int i = this.iArmyRecruitSize - 1; i >= 0; i--) {
/* 1603 */         for (int j = ((ArrayList)this.lArmyRecruit.get(i)).size() - 1; j >= 0; j--) {
/* 1604 */           this.fGold += ((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(j)).cost;
/* 1605 */           setManpower(this.fManpower + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/* 1606 */           ((ArrayList)this.lArmyRecruit.get(i)).remove(j);
/*      */           
/* 1608 */           if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1609 */             this.lArmyRecruit.remove(i);
/* 1610 */             this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */           } 
/*      */           
/* 1613 */           this.iArmyRecruitSize_Total = 0;
/* 1614 */           for (int o = 0; o < this.iArmyRecruitSize; o++) {
/* 1615 */             this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(o)).size();
/*      */           }
/*      */         } 
/*      */       } 
/* 1619 */     } catch (Exception ex) {
/* 1620 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateRecruitArmy(int i, int j) {
/* 1625 */     ArmyRecruit armyRecruit = ((ArrayList<ArmyRecruit>)this.lArmyRecruit.get(i)).get(j);
/*      */     
/* 1627 */     armyRecruit.timeLeft--;
/*      */     
/* 1629 */     if (armyRecruit.timeLeft > 0) {
/*      */       return;
/*      */     }
/*      */     
/* 1633 */     if (armyRecruit.toArmyKey != null) {
/*      */       try {
/* 1635 */         Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(getCivID(), armyRecruit.toArmyKey);
/*      */         
/* 1637 */         if (nArmyPos != null) {
/* 1638 */           if (nArmyPos.iProvinceID >= 0 && nArmyPos.iID >= 0)
/*      */           {
/* 1640 */             if ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).civID == getCivID()) {
/* 1641 */               Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID).addRegiment(new ArmyRegiment(armyRecruit.unitID, armyRecruit.armyID));
/*      */               
/* 1643 */               ((ArrayList)this.lArmyRecruit.get(i)).remove(j);
/*      */               
/* 1645 */               if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1646 */                 this.lArmyRecruit.remove(i);
/* 1647 */                 this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */               } 
/*      */               
/* 1650 */               this.iArmyRecruitSize_Total = 0;
/* 1651 */               for (int k = 0; k < this.iArmyRecruitSize; k++) {
/* 1652 */                 this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(k)).size();
/*      */               }
/*      */               
/* 1655 */               Game.gameThread.addCivUpdateArmyMaintenance(getCivID());
/*      */               
/* 1657 */               if (getCivID() == Game.player.iCivID) {
/* 1658 */                 Game.player.playerStats.recruitedRegiments++;
/* 1659 */                 Game.stats.civStats.rr++;
/* 1660 */                 Game.menuManager.addRebuildInGame_RightQueue();
/*      */               } 
/*      */ 
/*      */ 
/*      */               
/*      */               return;
/*      */             } 
/*      */           }
/* 1668 */         } else if (this.lCreateNewArmy.containsKey(armyRecruit.toArmyKey)) {
/* 1669 */           int nProvinceID = ((Integer)this.lCreateNewArmy.get(armyRecruit.toArmyKey)).intValue();
/*      */           
/* 1671 */           if (nProvinceID >= 0) {
/* 1672 */             if (getNumOfProvinces() > 0) {
/* 1673 */               List<ArmyRegiment> nArmyRegiment = new ArrayList<>();
/* 1674 */               nArmyRegiment.add(new ArmyRegiment(armyRecruit.unitID, armyRecruit.armyID));
/*      */               
/* 1676 */               if (Game.getProvince(nProvinceID).getCivID() != getCivID() && Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID() != getCivID()) {
/* 1677 */                 if (getCapitalProvinceID() >= 0 && Game.getProvince(getCapitalProvinceID()).getCivID() == getCivID()) {
/* 1678 */                   nProvinceID = getCapitalProvinceID();
/*      */                 } else {
/*      */                   
/* 1681 */                   nProvinceID = getProvinceID(0);
/*      */                 } 
/*      */               }
/*      */               
/* 1685 */               ArmyDivision nArmyDivision = new ArmyDivision(getCivID(), nProvinceID, nArmyRegiment);
/* 1686 */               nArmyDivision.key = armyRecruit.toArmyKey;
/*      */               
/* 1688 */               Game.getProvince(nProvinceID).addArmy(nArmyDivision);
/*      */             } 
/*      */             
/* 1691 */             this.lCreateNewArmy.remove(armyRecruit.toArmyKey);
/*      */             
/* 1693 */             ((ArrayList)this.lArmyRecruit.get(i)).remove(j);
/*      */             
/* 1695 */             if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1696 */               this.lArmyRecruit.remove(i);
/* 1697 */               this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */             } 
/*      */             
/* 1700 */             this.iArmyRecruitSize_Total = 0;
/* 1701 */             for (int k = 0; k < this.iArmyRecruitSize; k++) {
/* 1702 */               this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(k)).size();
/*      */             }
/*      */             
/* 1705 */             Game.gameThread.addCivUpdateArmyMaintenance(getCivID());
/*      */             
/* 1707 */             if (getCivID() == Game.player.iCivID) {
/* 1708 */               Game.player.playerStats.recruitedRegiments++;
/* 1709 */               Game.stats.civStats.rr++;
/* 1710 */               Game.menuManager.addRebuildInGame_RightQueue();
/*      */             } 
/*      */             
/*      */             return;
/*      */           } 
/*      */         } else {
/* 1716 */           int nProvinceID = armyRecruit.provinceID;
/*      */           
/* 1718 */           if (nProvinceID >= 0) {
/* 1719 */             if (getNumOfProvinces() > 0) {
/* 1720 */               List<ArmyRegiment> nArmyRegiment = new ArrayList<>();
/* 1721 */               nArmyRegiment.add(new ArmyRegiment(armyRecruit.unitID, armyRecruit.armyID));
/*      */               
/* 1723 */               if (Game.getProvince(nProvinceID).getCivID() != getCivID() && Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID() != getCivID()) {
/* 1724 */                 if (getCapitalProvinceID() >= 0 && Game.getProvince(getCapitalProvinceID()).getCivID() == getCivID()) {
/* 1725 */                   nProvinceID = getCapitalProvinceID();
/*      */                 } else {
/*      */                   
/* 1728 */                   nProvinceID = getProvinceID(0);
/*      */                 } 
/*      */               }
/*      */               
/* 1732 */               ArmyDivision nArmyDivision = new ArmyDivision(getCivID(), nProvinceID, nArmyRegiment);
/* 1733 */               nArmyDivision.key = armyRecruit.toArmyKey;
/*      */               
/* 1735 */               Game.getProvince(nProvinceID).addArmy(nArmyDivision);
/*      */             } 
/*      */             
/* 1738 */             ((ArrayList)this.lArmyRecruit.get(i)).remove(j);
/*      */             
/* 1740 */             if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1741 */               this.lArmyRecruit.remove(i);
/* 1742 */               this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */             } 
/*      */             
/* 1745 */             this.iArmyRecruitSize_Total = 0;
/* 1746 */             for (int k = 0; k < this.iArmyRecruitSize; k++) {
/* 1747 */               this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(k)).size();
/*      */             }
/*      */             
/* 1750 */             Game.gameThread.addCivUpdateArmyMaintenance(getCivID());
/*      */             
/* 1752 */             if (getCivID() == Game.player.iCivID) {
/* 1753 */               Game.player.playerStats.recruitedRegiments++;
/* 1754 */               Game.stats.civStats.rr++;
/* 1755 */               Game.menuManager.addRebuildInGame_RightQueue();
/*      */             } 
/*      */ 
/*      */             
/*      */             return;
/*      */           } 
/*      */         } 
/* 1762 */       } catch (Exception ex) {
/* 1763 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     int o;
/* 1767 */     for (o = 0; o < Game.getProvince(armyRecruit.provinceID).getArmySize(); o++) {
/* 1768 */       if ((Game.getProvince(armyRecruit.provinceID).getArmy(o)).civID == getCivID()) {
/* 1769 */         Game.getProvince(armyRecruit.provinceID).getArmy(o).addRegiment(new ArmyRegiment(armyRecruit.unitID, armyRecruit.armyID));
/*      */         
/* 1771 */         ((ArrayList)this.lArmyRecruit.get(i)).remove(j);
/*      */         
/* 1773 */         if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1774 */           this.lArmyRecruit.remove(i);
/* 1775 */           this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */         } 
/*      */         
/* 1778 */         this.iArmyRecruitSize_Total = 0;
/* 1779 */         for (int a = 0; a < this.iArmyRecruitSize; a++) {
/* 1780 */           this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(a)).size();
/*      */         }
/*      */         
/* 1783 */         Game.gameThread.addCivUpdateArmyMaintenance(getCivID());
/*      */         
/* 1785 */         if (getCivID() == Game.player.iCivID) {
/* 1786 */           Game.player.playerStats.recruitedRegiments++;
/* 1787 */           Game.stats.civStats.rr++;
/* 1788 */           Game.menuManager.addRebuildInGame_RightQueue();
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/* 1794 */     if (getNumOfProvinces() > 0) {
/* 1795 */       int recruitInProvinceID = armyRecruit.provinceID;
/*      */       
/* 1797 */       if ((Game.getProvince(recruitInProvinceID).getCivID() != getCivID() && Game.getCiv(Game.getProvince(recruitInProvinceID).getCivID()).getPuppetOfCivID() != getCivID()) || Game.getProvince(recruitInProvinceID).isOccupied()) {
/* 1798 */         if (getCapitalProvinceID() >= 0 && Game.getProvince(getCapitalProvinceID()).getCivID() == getCivID() && !Game.getProvince(getCapitalProvinceID()).isOccupied()) {
/* 1799 */           recruitInProvinceID = getCapitalProvinceID();
/*      */         } else {
/*      */           
/* 1802 */           recruitInProvinceID = -1;
/*      */           
/* 1804 */           for (int p = 0; p < getNumOfProvinces(); p++) {
/* 1805 */             if (Game.getProvince(getProvinceID(p)).getCivID() == getCivID() && !Game.getProvince(getProvinceID(p)).isOccupied()) {
/* 1806 */               recruitInProvinceID = getProvinceID(p);
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/* 1813 */       if (recruitInProvinceID >= 0) {
/* 1814 */         List<ArmyRegiment> nArmyRegiment = new ArrayList<>();
/* 1815 */         nArmyRegiment.add(new ArmyRegiment(armyRecruit.unitID, armyRecruit.armyID));
/*      */         
/* 1817 */         ArmyDivision nArmyDivision = new ArmyDivision(getCivID(), recruitInProvinceID, nArmyRegiment);
/* 1818 */         nArmyDivision.key = armyRecruit.armyKey;
/* 1819 */         Game.getProvince(recruitInProvinceID).addArmy(nArmyDivision);
/*      */       } 
/*      */     } 
/*      */     
/* 1823 */     ((ArrayList)this.lArmyRecruit.get(i)).remove(j);
/*      */     
/* 1825 */     if (((ArrayList)this.lArmyRecruit.get(i)).size() == 0) {
/* 1826 */       this.lArmyRecruit.remove(i);
/* 1827 */       this.iArmyRecruitSize = this.lArmyRecruit.size();
/*      */     } 
/*      */     
/* 1830 */     this.iArmyRecruitSize_Total = 0;
/* 1831 */     for (o = 0; o < this.iArmyRecruitSize; o++) {
/* 1832 */       this.iArmyRecruitSize_Total += ((ArrayList)this.lArmyRecruit.get(o)).size();
/*      */     }
/*      */     
/* 1835 */     Game.gameThread.addCivUpdateArmyMaintenance(getCivID());
/*      */     
/* 1837 */     if (getCivID() == Game.player.iCivID) {
/* 1838 */       Game.player.playerStats.recruitedRegiments++;
/* 1839 */       Game.stats.civStats.rr++;
/* 1840 */       Game.menuManager.addRebuildInGame_RightQueue();
/*      */     } 
/*      */   }
/*      */   
/*      */   public int getRecruitArmyInProvinceID(int nProvinceID) {
/*      */     try {
/* 1846 */       for (int i = 0; i < this.iArmyRecruitSize; i++) {
/* 1847 */         if (((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).provinceID == nProvinceID) {
/* 1848 */           return i;
/*      */         }
/*      */       } 
/* 1851 */     } catch (Exception ex) {
/* 1852 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1855 */     return -1;
/*      */   }
/*      */   
/*      */   public int getRecruitArmyInProgress(String key) {
/* 1859 */     int out = 0;
/*      */     
/* 1861 */     for (int i = 0; i < this.iArmyRecruitSize; i++) {
/* 1862 */       if (((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).toArmyKey != null && ((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).toArmyKey.equals(key)) {
/* 1863 */         out += ((ArrayList)this.lArmyRecruit.get(i)).size();
/*      */       }
/*      */     } 
/*      */     
/* 1867 */     return out;
/*      */   }
/*      */   
/*      */   public boolean isRecruitArmyInProgress(String key) {
/* 1871 */     for (int i = 0; i < this.iArmyRecruitSize; i++) {
/* 1872 */       if (((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).toArmyKey != null && ((ArmyRecruit)((ArrayList)this.lArmyRecruit.get(i)).get(0)).toArmyKey.equals(key)) {
/* 1873 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1877 */     return false;
/*      */   }
/*      */   
/*      */   public int getArmyRecruitSize() {
/* 1881 */     return this.iArmyRecruitSize;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLegaciesSize() {
/* 1887 */     return this.iLegaciesSize;
/*      */   }
/*      */   
/*      */   public int getLegacyLevel(int legacyID) {
/* 1891 */     for (int i = 0; i < this.iLegaciesSize; i++) {
/* 1892 */       if (((CivilizationLegacy)this.legacies.get(i)).id == legacyID) {
/* 1893 */         return ((CivilizationLegacy)this.legacies.get(i)).lvl;
/*      */       }
/*      */     } 
/*      */     
/* 1897 */     return -1;
/*      */   }
/*      */   
/*      */   public final boolean addLegacy(int legacyID, int levelID) {
/* 1901 */     for (int i = 0; i < this.iLegaciesSize; i++) {
/* 1902 */       if (((CivilizationLegacy)this.legacies.get(i)).id == legacyID) {
/* 1903 */         ((CivilizationLegacy)this.legacies.get(i)).lvl = Math.max(((CivilizationLegacy)this.legacies.get(i)).lvl, levelID);
/* 1904 */         return false;
/*      */       } 
/*      */     } 
/*      */     
/* 1908 */     this.legacies.add(new CivilizationLegacy(legacyID, levelID));
/* 1909 */     this.iLegaciesSize = this.legacies.size();
/*      */     
/* 1911 */     return true;
/*      */   }
/*      */   
/*      */   public final void addLegacy_Load(int legacyID, int levelID) {
/* 1915 */     this.legacies.add(new CivilizationLegacy(legacyID, levelID));
/* 1916 */     this.iLegaciesSize = this.legacies.size();
/*      */     
/*      */     try {
/* 1919 */       for (int a = levelID; a >= 0; a--) {
/* 1920 */         LegacyManager.updateCivBonuses(legacyID, a, getCivID(), true);
/*      */       }
/* 1922 */     } catch (Exception ex) {
/* 1923 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final boolean unlockLegacy(int legacyID) {
/* 1928 */     return unlockLegacy(legacyID, false);
/*      */   }
/*      */   
/*      */   public final boolean unlockLegacy(int legacyID, boolean fromMulti) {
/* 1932 */     if (fromMulti) {
/* 1933 */       for (int j = 0; j < this.iLegaciesSize; j++) {
/* 1934 */         if (((CivilizationLegacy)this.legacies.get(j)).id == legacyID) {
/* 1935 */           if (this.fLegacy < ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[((CivilizationLegacy)this.legacies.get(j)).lvl + 1]) {
/* 1936 */             return false;
/*      */           }
/*      */           
/* 1939 */           this.fLegacy -= ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[((CivilizationLegacy)this.legacies.get(j)).lvl + 1];
/*      */           
/* 1941 */           ((CivilizationLegacy)this.legacies.get(j)).lvl = Math.min(((CivilizationLegacy)this.legacies.get(j)).lvl + 1, ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy.length - 1);
/* 1942 */           LegacyManager.updateCivBonuses(legacyID, ((CivilizationLegacy)this.legacies.get(j)).lvl, getCivID());
/*      */           
/* 1944 */           if (getCivID() == Game.player.iCivID) {
/* 1945 */             InGame_Legacies.unlockLegacy_Player();
/*      */           }
/* 1947 */           return true;
/*      */         } 
/*      */       } 
/*      */       
/* 1951 */       this.fLegacy -= ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[0];
/*      */       
/* 1953 */       this.legacies.add(new CivilizationLegacy(legacyID, 0));
/* 1954 */       this.iLegaciesSize = this.legacies.size();
/*      */       
/* 1956 */       LegacyManager.updateCivBonuses(legacyID, 0, getCivID());
/*      */       
/* 1958 */       if (getCivID() == Game.player.iCivID) {
/* 1959 */         InGame_Legacies.unlockLegacy_Player();
/*      */       }
/* 1961 */       return true;
/*      */     } 
/*      */     
/* 1964 */     for (int i = 0; i < this.iLegaciesSize; i++) {
/* 1965 */       if (((CivilizationLegacy)this.legacies.get(i)).id == legacyID) {
/* 1966 */         if (((CivilizationLegacy)this.legacies.get(i)).lvl + 1 < ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy.length) {
/* 1967 */           if (this.fLegacy < ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[((CivilizationLegacy)this.legacies.get(i)).lvl + 1]) {
/* 1968 */             return false;
/*      */           }
/*      */           
/* 1971 */           if (SteamMultiManager.isHost()) {
/* 1972 */             M_LegacyUnlock.serializeCommand(this.iCivID, legacyID);
/*      */           } else {
/*      */             
/* 1975 */             M_LegacyUnlock.requestCommand(this.iCivID, legacyID);
/* 1976 */             return false;
/*      */           } 
/*      */           
/* 1979 */           this.fLegacy -= ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[((CivilizationLegacy)this.legacies.get(i)).lvl + 1];
/*      */           
/* 1981 */           ((CivilizationLegacy)this.legacies.get(i)).lvl = Math.min(((CivilizationLegacy)this.legacies.get(i)).lvl + 1, ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy.length - 1);
/* 1982 */           LegacyManager.updateCivBonuses(legacyID, ((CivilizationLegacy)this.legacies.get(i)).lvl, getCivID());
/* 1983 */           return true;
/*      */         } 
/*      */         
/* 1986 */         return false;
/*      */       } 
/*      */     } 
/*      */     
/* 1990 */     if (this.fLegacy < ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[0]) {
/* 1991 */       return false;
/*      */     }
/*      */     
/* 1994 */     if (SteamMultiManager.isHost()) {
/* 1995 */       M_LegacyUnlock.serializeCommand(this.iCivID, legacyID);
/*      */     } else {
/*      */       
/* 1998 */       M_LegacyUnlock.requestCommand(this.iCivID, legacyID);
/* 1999 */       return false;
/*      */     } 
/*      */     
/* 2002 */     this.fLegacy -= ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy[0];
/*      */     
/* 2004 */     this.legacies.add(new CivilizationLegacy(legacyID, 0));
/* 2005 */     this.iLegaciesSize = this.legacies.size();
/*      */     
/* 2007 */     LegacyManager.updateCivBonuses(legacyID, 0, getCivID());
/*      */     
/* 2009 */     return true;
/*      */   }
/*      */   
/*      */   public CivilizationLegacy getCivLegacy(int i) {
/*      */     try {
/* 2014 */       return this.legacies.get(i);
/* 2015 */     } catch (Exception exception) {
/*      */ 
/*      */ 
/*      */       
/* 2019 */       return new CivilizationLegacy(0, 0);
/*      */     } 
/*      */   }
/*      */   public int getLegaciesUnlocked() {
/* 2023 */     int out = 0;
/*      */     
/* 2025 */     for (int i = 0; i < this.iLegaciesSize; i++) {
/* 2026 */       out += ((CivilizationLegacy)this.legacies.get(i)).lvl + 1;
/*      */     }
/*      */     
/* 2029 */     return out;
/*      */   }
/*      */   
/*      */   public int getLegaciesUnlocked(int groupID) {
/* 2033 */     int out = 0;
/*      */     
/* 2035 */     for (int i = 0; i < this.iLegaciesSize; i++) {
/* 2036 */       if (((LegacyManager.Legacy)LegacyManager.legacies.get(((CivilizationLegacy)this.legacies.get(i)).id)).GroupID == groupID) {
/* 2037 */         out += ((CivilizationLegacy)this.legacies.get(i)).lvl + 1;
/*      */       }
/*      */     } 
/*      */     
/* 2041 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ArmyGeneral getGeneralNotAssigned(int i) {
/* 2047 */     return this.lGeneralsNotAssigned.get(i);
/*      */   }
/*      */   
/*      */   public final void addGeneral(ArmyGeneral armyGeneral) {
/* 2051 */     this.lGeneralsNotAssigned.add(armyGeneral);
/* 2052 */     this.iGeneralsSize = this.lGeneralsNotAssigned.size();
/*      */   }
/*      */   
/*      */   public final void clearGeneralsNotAssigned() {
/* 2056 */     this.lGeneralsNotAssigned.clear();
/* 2057 */     this.iGeneralsSize = this.lGeneralsNotAssigned.size();
/*      */   }
/*      */   
/*      */   public final boolean assignGeneralToArmy(int nProvinceID, int nArmyID) {
/* 2061 */     if (this.iGeneralsSize > 0) {
/* 2062 */       return assignGeneralToArmy(nProvinceID, nArmyID, ((ArmyGeneral)this.lGeneralsNotAssigned.get(Game.oR.nextInt(this.lGeneralsNotAssigned.size()))).key, false);
/*      */     }
/*      */     
/* 2065 */     return false;
/*      */   }
/*      */   
/*      */   public final boolean assignGeneralToArmy(int nProvinceID, int nArmyID, String generalKey, boolean fromMulti) {
/* 2069 */     for (int i = this.iGeneralsSize - 1; i >= 0; i--) {
/* 2070 */       if (((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).key.equals(generalKey)) {
/* 2071 */         if (!fromMulti) {
/* 2072 */           M_GeneralAssign.serializeCommand(nProvinceID, (Game.getProvince(nProvinceID).getArmy(nArmyID)).key, generalKey, getCivID());
/*      */         }
/*      */         
/* 2075 */         assignGeneralToArmy(nProvinceID, nArmyID, i);
/* 2076 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 2080 */     return false;
/*      */   }
/*      */   
/*      */   public final void assignGeneralToArmy(int nProvinceID, int nArmyID, int generalID) {
/*      */     try {
/* 2085 */       if ((Game.getProvince(nProvinceID).getArmy(nArmyID)).armyGeneral != null) {
/* 2086 */         addGeneral((Game.getProvince(nProvinceID).getArmy(nArmyID)).armyGeneral);
/*      */       }
/*      */       
/* 2089 */       Game.getProvince(nProvinceID).getArmy(nArmyID).setArmyGeneral(this.lGeneralsNotAssigned.get(generalID));
/*      */       
/* 2091 */       this.lGeneralsNotAssigned.remove(generalID);
/* 2092 */       this.iGeneralsSize = this.lGeneralsNotAssigned.size();
/* 2093 */     } catch (Exception ex) {
/* 2094 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void assignGeneralToArmy_Multi(int provinceID, String armyKey, String generalKey, int civID) {
/*      */     try {
/* 2100 */       ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKey);
/*      */       
/* 2102 */       if (armyDivision == null) {
/* 2103 */         Game.ArmyPos armyPos = Game.findArmy(civID, armyKey);
/*      */         
/* 2105 */         if (armyPos != null) {
/* 2106 */           armyDivision = Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID);
/*      */         }
/*      */       } 
/*      */       
/* 2110 */       if (armyDivision != null) {
/* 2111 */         int generalID = -1;
/*      */         
/* 2113 */         for (int i = 0; i < this.iGeneralsSize; i++) {
/* 2114 */           if (((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).key.equals(generalKey)) {
/* 2115 */             generalID = i;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/* 2120 */         if (generalID >= 0) {
/* 2121 */           if (armyDivision.armyGeneral != null) {
/* 2122 */             addGeneral(armyDivision.armyGeneral);
/*      */           }
/*      */           
/* 2125 */           armyDivision.setArmyGeneral(this.lGeneralsNotAssigned.get(generalID));
/*      */           
/* 2127 */           this.lGeneralsNotAssigned.remove(generalID);
/* 2128 */           this.iGeneralsSize = this.lGeneralsNotAssigned.size();
/*      */         } 
/*      */       } 
/* 2131 */     } catch (Exception ex) {
/* 2132 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void update_ChanceOfGeneral_NotAssigned() {
/*      */     try {
/* 2138 */       for (int i = this.iGeneralsSize - 1; i >= 0; i--) {
/* 2139 */         if (((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).d % 12 + 1 == Game_Calendar.currentMonth && RulersManager.characterDies(this.iCivID, ((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).y)) {
/* 2140 */           if (this.iCivID == Game.player.iCivID) {
/* 2141 */             Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + ((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).n, Images.general, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*      */ 
/*      */             
/* 2144 */             Game.addSimpleTask(new Game.SimpleTask("rebuildGenerals")
/*      */                 {
/*      */                   public void update() {
/* 2147 */                     if (Game.menuManager.getVisibleInGame_Generals()) {
/* 2148 */                       Game.menuManager.rebuildInGame_Generals();
/* 2149 */                       Game.menuManager.setVisibleInGame_Generals(true);
/* 2150 */                       InGame_Generals.lTime = 0L;
/*      */                     } 
/*      */                   }
/*      */                 });
/*      */           } 
/*      */           
/* 2156 */           M_GeneralDied_NotAssigned.serializeCommand(getCivID(), ((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).key);
/*      */           
/* 2158 */           this.lGeneralsNotAssigned.remove(i);
/* 2159 */           this.iGeneralsSize = this.lGeneralsNotAssigned.size();
/*      */         } 
/*      */       } 
/* 2162 */     } catch (Exception ex) {
/* 2163 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   public final void generalDied_NotAssigned_Multi(String key) {
/*      */     try {
/*      */       int i;
/* 2169 */       for (i = this.iGeneralsSize - 1; i >= 0; i--) {
/* 2170 */         if (((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).key.equals(key)) {
/*      */           try {
/* 2172 */             if (this.iCivID == Game.player.iCivID) {
/* 2173 */               Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + ((ArmyGeneral)this.lGeneralsNotAssigned.get(i)).n, Images.general, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*      */ 
/*      */               
/* 2176 */               Game.addSimpleTask(new Game.SimpleTask("rebuildGenerals")
/*      */                   {
/*      */                     public void update() {
/* 2179 */                       if (Game.menuManager.getVisibleInGame_Generals()) {
/* 2180 */                         Game.menuManager.rebuildInGame_Generals();
/* 2181 */                         Game.menuManager.setVisibleInGame_Generals(true);
/* 2182 */                         InGame_Generals.lTime = 0L;
/*      */                       } 
/*      */                     }
/*      */                   });
/*      */             } 
/* 2187 */           } catch (Exception ex) {
/* 2188 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */           
/* 2191 */           this.lGeneralsNotAssigned.remove(i);
/* 2192 */           this.iGeneralsSize = this.lGeneralsNotAssigned.size();
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */       
/* 2198 */       for (i = 0; i < this.iArmyPositionSize; i++) {
/* 2199 */         ArmyDivision armyDivision = Game.getProvince(getArmyPosition(i)).getArmyKey(getArmyPositionKey(i));
/*      */         
/* 2201 */         if (armyDivision != null && armyDivision.armyGeneral != null && 
/* 2202 */           armyDivision.armyGeneral.equals(key)) {
/*      */           return;
/*      */         }
/*      */       }
/*      */     
/* 2207 */     } catch (Exception ex) {
/* 2208 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildTechTree_UnlockTechnologies(int iTechID) {
/* 2215 */     iTechID = Math.max(0, Math.min(TechnologyTree.iTechnologySize, iTechID));
/*      */     
/* 2217 */     this.lTechResearched.set(iTechID, Boolean.valueOf(true));
/*      */     
/* 2219 */     buildUnlockTechnologies_TechQueue1(iTechID);
/* 2220 */     buildUnlockTechnologies_TechQueue2(iTechID);
/*      */   }
/*      */   
/*      */   private final void buildUnlockTechnologies_TechQueue1(int iTechID) {
/* 2224 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech >= 0 && 
/* 2225 */       !getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech)) {
/* 2226 */       this.lTechResearched.set(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech, Boolean.valueOf(true));
/*      */       
/* 2228 */       buildUnlockTechnologies_TechQueue1(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech);
/* 2229 */       buildUnlockTechnologies_TechQueue2(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private final void buildUnlockTechnologies_TechQueue2(int iTechID) {
/* 2235 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2 >= 0 && 
/* 2236 */       !Game.getCiv(this.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2)) {
/* 2237 */       this.lTechResearched.set(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2, Boolean.valueOf(true));
/*      */       
/* 2239 */       buildUnlockTechnologies_TechQueue1(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2);
/* 2240 */       buildUnlockTechnologies_TechQueue2(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setTechnologyResearched(int iTechID, boolean researched) {
/* 2246 */     this.lTechResearched.set(iTechID, Boolean.valueOf(researched));
/*      */     
/* 2248 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnlocksNukes) {
/* 2249 */       this.canBuildNuke = true;
/*      */     }
/*      */     
/* 2252 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnlocksAccessToTheSea) {
/* 2253 */       this.canAccessSea = true;
/*      */     }
/*      */     
/* 2256 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnlocksColonization) {
/* 2257 */       this.canColonize = true;
/*      */     }
/*      */   }
/*      */   
/*      */   public void initTechTree() {
/* 2262 */     this.lTechResearched.clear();
/*      */     
/* 2264 */     for (int i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 2265 */       this.lTechResearched.add(Boolean.valueOf(false));
/*      */     }
/*      */   }
/*      */   
/*      */   public void buildTechTree() {
/* 2270 */     this.lTechResearched.clear();
/* 2271 */     this.unlockedUnits.clear();
/* 2272 */     this.unlockedBuildings.clear();
/*      */     int i;
/* 2274 */     for (i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 2275 */       this.lTechResearched.add(Boolean.valueOf(false));
/*      */     }
/*      */     
/* 2278 */     if (this.scenarioEditorData.TechnologyID != MapScenarios.DEFAULT_VALUE) {
/* 2279 */       if (this.scenarioEditorData.TechnologyID >= 0) {
/* 2280 */         buildTechTree_UnlockTechnologies(this.scenarioEditorData.TechnologyID);
/*      */       }
/* 2282 */       else if (((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology >= 0) {
/* 2283 */         buildTechTree_UnlockTechnologies(((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology);
/*      */       }
/*      */     
/*      */     }
/* 2287 */     else if (((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology >= 0) {
/* 2288 */       buildTechTree_UnlockTechnologies(((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology);
/*      */     } 
/*      */ 
/*      */     
/* 2292 */     for (i = 0; i < BuildingsManager.buildingsSize; i++) {
/* 2293 */       for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(i)).intValue(); j++) {
/* 2294 */         if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID[j] < 0) {
/* 2295 */           this.unlockedBuildings.add(new TechnologyTree.Building(i, j));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2300 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/* 2301 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 2302 */         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(i)).get(j)).RequiredTechID < 0) {
/* 2303 */           this.unlockedUnits.add(new TechnologyTree.Unit(i, j));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2308 */     for (i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 2309 */       if (((Boolean)this.lTechResearched.get(i)).booleanValue()) {
/* 2310 */         addTechnology(i, true);
/*      */       }
/*      */     } 
/*      */     
/* 2314 */     updateBestUnits();
/* 2315 */     initMaxLaws();
/*      */   }
/*      */   
/*      */   public void buildTechTree_SyncInitGame(int techID) {
/* 2319 */     this.lTechResearched.clear();
/* 2320 */     this.unlockedUnits.clear();
/* 2321 */     this.unlockedBuildings.clear();
/*      */     int i;
/* 2323 */     for (i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 2324 */       this.lTechResearched.add(Boolean.valueOf(false));
/*      */     }
/*      */     
/* 2327 */     if (techID >= 0) {
/* 2328 */       buildTechTree_UnlockTechnologies(techID);
/*      */     }
/*      */     
/* 2331 */     for (i = 0; i < BuildingsManager.buildingsSize; i++) {
/* 2332 */       for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(i)).intValue(); j++) {
/* 2333 */         if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID[j] < 0) {
/* 2334 */           this.unlockedBuildings.add(new TechnologyTree.Building(i, j));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2339 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/* 2340 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 2341 */         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(i)).get(j)).RequiredTechID < 0) {
/* 2342 */           this.unlockedUnits.add(new TechnologyTree.Unit(i, j));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2347 */     for (i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 2348 */       if (((Boolean)this.lTechResearched.get(i)).booleanValue()) {
/* 2349 */         addTechnology(i, true);
/*      */       }
/*      */     } 
/*      */     
/* 2353 */     updateBestUnits();
/* 2354 */     initMaxLaws();
/*      */   }
/*      */   
/*      */   public void buildTechTree_Load() {
/* 2358 */     this.unlockedUnits.clear();
/* 2359 */     this.unlockedBuildings.clear();
/*      */     int j;
/* 2361 */     for (j = 0; j < BuildingsManager.buildingsSize; j++) {
/* 2362 */       for (int k = 0; k < ((Integer)BuildingsManager.buildingSize.get(j)).intValue(); k++) {
/* 2363 */         if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).RequiredTechID[k] < 0) {
/* 2364 */           this.unlockedBuildings.add(new TechnologyTree.Building(j, k));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2369 */     for (j = 0; j < ArmyManager.iUnitsTypesSize; j++) {
/* 2370 */       for (int k = 0; k < ((Integer)ArmyManager.lArmySize.get(j)).intValue(); k++) {
/* 2371 */         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(j)).get(k)).RequiredTechID < 0) {
/* 2372 */           this.unlockedUnits.add(new TechnologyTree.Unit(j, k));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2377 */     for (int t = 0; t < TechnologyTree.iTechnologySize; t++) {
/* 2378 */       if (getTechResearched(t)) {
/* 2379 */         int k; for (k = 0; k < ((List)TechnologyTree.lTechUnlocksBuildings.get(t)).size(); k++) {
/* 2380 */           this.unlockedBuildings.add(((List<TechnologyTree.Building>)TechnologyTree.lTechUnlocksBuildings.get(t)).get(k));
/*      */         }
/*      */         
/* 2383 */         for (k = 0; k < ((List)TechnologyTree.lTechUnlocksUnits.get(t)).size(); k++) {
/* 2384 */           this.unlockedUnits.add(((List<TechnologyTree.Unit>)TechnologyTree.lTechUnlocksUnits.get(t)).get(k));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2389 */     for (int i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 2390 */       if (((Boolean)this.lTechResearched.get(i)).booleanValue()) {
/* 2391 */         updateTechnologyBonuses(i);
/*      */       }
/*      */     } 
/*      */     
/* 2395 */     updateBestUnits();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getActiveTechResearch() {
/* 2401 */     return this.civData4.e;
/*      */   }
/*      */   
/*      */   public final void setActiveTechResearch(int iTechID) {
/* 2405 */     setActiveTechResearch(iTechID, false);
/*      */   }
/*      */   
/*      */   public final void setActiveTechResearch(int iTechID, boolean fromMulti) {
/* 2409 */     this.civData4.e = iTechID;
/*      */     
/* 2411 */     if (!fromMulti) {
/* 2412 */       if (SteamMultiManager.isHost() && M_Players.isPlayer(getCivID())) {
/* 2413 */         M_Research.sendCommand(getCivID(), iTechID);
/*      */       }
/* 2415 */       else if (getCivID() == Game.player.iCivID) {
/* 2416 */         M_Research.requestCommand(getCivID(), iTechID);
/*      */         
/*      */         return;
/*      */       } 
/*      */     }
/* 2421 */     if (iTechID < 0) {
/*      */       return;
/*      */     }
/*      */     
/* 2425 */     for (int i = this.lResearching.size() - 1; i >= 0; i--) {
/* 2426 */       if (((TechnologyResearch)this.lResearching.get(i)).iTechID == iTechID) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/* 2431 */     this.lResearching.add(new TechnologyResearch(iTechID));
/*      */   }
/*      */   
/*      */   public final void addResearchProgress(float nProgress) {
/* 2435 */     addResearchProgress(getActiveTechResearch(), nProgress);
/*      */   }
/*      */   
/*      */   public final void addResearchProgress(int iTechID, float nProgress) {
/* 2439 */     if (iTechID >= 0) {
/* 2440 */       for (int i = this.lResearching.size() - 1; i >= 0; i--) {
/* 2441 */         if (((TechnologyResearch)this.lResearching.get(i)).iTechID == iTechID) {
/* 2442 */           ((TechnologyResearch)this.lResearching.get(i)).fProgress = Math.max(0.0F, ((TechnologyResearch)this.lResearching.get(i)).fProgress + nProgress);
/*      */           
/* 2444 */           if (((TechnologyResearch)this.lResearching.get(i)).fProgress >= TechnologyTree.getResearchCost(((TechnologyResearch)this.lResearching.get(i)).iTechID, getCivID()) && 
/* 2445 */             SteamMultiManager.isHost()) {
/* 2446 */             addTechnology(iTechID, false);
/*      */           }
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */       
/* 2453 */       this.lResearching.add(new TechnologyResearch(iTechID));
/* 2454 */       ((TechnologyResearch)this.lResearching.get(this.lResearching.size() - 1)).fProgress += nProgress;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void addTechnology(int iTechID, boolean loadScenario) {
/* 2459 */     addTechnology(iTechID, loadScenario, false);
/*      */   }
/*      */   
/*      */   public void addTechnology(int iTechID, boolean loadScenario, boolean fromMulti) {
/* 2463 */     if (!((Boolean)this.lTechResearched.get(iTechID)).booleanValue() || ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Repeatable || loadScenario) {
/* 2464 */       if (!loadScenario) {
/* 2465 */         if (SteamMultiManager.isHost()) {
/* 2466 */           M_Research.unlockData.add(new M_Research.TechData(getCivID(), iTechID));
/*      */         }
/* 2468 */         else if (!fromMulti) {
/*      */           return;
/*      */         } 
/*      */       }
/*      */       
/* 2473 */       this.lTechResearched.set(iTechID, Boolean.valueOf(true));
/* 2474 */       if (!loadScenario) {
/* 2475 */         setAdvantagePoints(getAdvantagePoints() + 1);
/*      */       }
/*      */       
/* 2478 */       for (int i = 0; i < ((List)TechnologyTree.lTechUnlocksBuildings.get(iTechID)).size(); i++) {
/* 2479 */         this.unlockedBuildings.add(((List<TechnologyTree.Building>)TechnologyTree.lTechUnlocksBuildings.get(iTechID)).get(i));
/*      */       }
/*      */       
/* 2482 */       boolean updateBestUnits = false;
/*      */       int j;
/* 2484 */       for (j = 0; j < ((List)TechnologyTree.lTechUnlocksUnits.get(iTechID)).size(); j++) {
/* 2485 */         this.unlockedUnits.add(((List<TechnologyTree.Unit>)TechnologyTree.lTechUnlocksUnits.get(iTechID)).get(j));
/* 2486 */         updateBestUnits = true;
/*      */       } 
/*      */       
/* 2489 */       if (!loadScenario && updateBestUnits) {
/* 2490 */         updateBestUnits();
/*      */       }
/*      */       
/* 2493 */       for (j = this.lResearching.size() - 1; j >= 0; j--) {
/* 2494 */         if (((TechnologyResearch)this.lResearching.get(j)).iTechID == iTechID) {
/* 2495 */           this.lResearching.remove(j);
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 2500 */       if (!((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Repeatable) {
/* 2501 */         this.civData4.e = -1;
/*      */       }
/* 2503 */       this.iAlternativeTechResearch = -1;
/*      */       
/* 2505 */       updateTechnologyBonuses(iTechID);
/*      */       
/* 2507 */       if (!loadScenario) {
/* 2508 */         if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Legacy != 0) {
/* 2509 */           addLegacy(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Legacy);
/*      */         }
/*      */         
/* 2512 */         if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Gold != 0) {
/* 2513 */           this.fGold += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Gold;
/*      */         }
/*      */         
/* 2516 */         Game.gameThread.addCivUpdateLegacyPerMonth(getCivID());
/*      */         
/* 2518 */         if (getCivID() == Game.player.iCivID) {
/* 2519 */           if (Game.menuManager.getVisibleInGame_TechnologyChoose() && InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE) {
/* 2520 */             Game.addSimpleTask(new Game.SimpleTask("rebuildTechTree")
/*      */                 {
/*      */                   public void update() {
/* 2523 */                     Game.menuManager.rebuildInGame_TechnologyChoose(true, false);
/* 2524 */                     InGame_TechnologyChoose.lTime = 0L;
/*      */                   }
/*      */                 });
/*      */           }
/*      */           
/* 2529 */           if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 2530 */             Game.addSimpleTask(new Game.SimpleTask("rebuildTechTree")
/*      */                 {
/*      */                   public void update() {
/* 2533 */                     Game.menuManager.rebuildInGame_TechnologyTree(true, false);
/* 2534 */                     InGame_TechnologyTree.lTime = 0L;
/*      */                   }
/*      */                 });
/*      */           }
/*      */           
/* 2539 */           if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.buildID && Game.mapModes.MODE_BUILDING != Game.mapModes.iActiveMapModeID) {
/* 2540 */             Game.addSimpleTask(new Game.SimpleTask("rebuildBuildings2SavePos")
/*      */                 {
/*      */                   public void update() {
/* 2543 */                     Game.menuManager.rebuildInGame_Buildings2SavePos();
/* 2544 */                     Game.menuManager.setVisibleInGame_Court(true);
/*      */                     
/* 2546 */                     InGame_Court.lTime = 0L;
/*      */                   }
/*      */                 });
/*      */           }
/*      */ 
/*      */           
/* 2552 */           InGame_Info.iCivID = Game.player.iCivID;
/* 2553 */           InGame_Info.iCivID2 = 0;
/*      */           
/* 2555 */           Game.menuManager.rebuildInGame_Info(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Name, Game.lang.get("ResearchCompleted"));
/* 2556 */           if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID > 2) {
/* 2557 */             InGame_Info.imgID = Images.infoTechnology2;
/*      */           } else {
/* 2559 */             InGame_Info.imgID = Images.infoTechnology;
/*      */           } 
/*      */           
/* 2562 */           if (Game.player.playerData.techQueue.lTechQueue.size() > 0) {
/* 2563 */             setActiveTechResearch(Game.player.playerData.techQueue.getTechQueue());
/*      */           }
/*      */           
/* 2566 */           Game.player.currSituation.updateCurrentSituation();
/*      */         } 
/*      */       } 
/*      */       
/* 2570 */       if (!loadScenario && 
/* 2571 */         getCivID() != Game.player.iCivID) {
/* 2572 */         AI_UnlockedTechnology.unlockedTechnology(getCivID(), iTechID);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateTechnologyBonuses(int iTechID) {
/* 2579 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).BattleWidth != 0) {
/* 2580 */       this.civBonuses.BattleWidth += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).BattleWidth;
/*      */     }
/*      */     
/* 2583 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnitsAttack != 0) {
/* 2584 */       this.civBonuses.UnitsAttack += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnitsAttack;
/*      */     }
/* 2586 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnitsDefense != 0) {
/* 2587 */       this.civBonuses.UnitsDefense += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnitsDefense;
/*      */     }
/*      */     
/* 2590 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).GeneralAttack != 0) {
/* 2591 */       this.civBonuses.GeneralAttack += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).GeneralAttack;
/*      */     }
/* 2593 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).GeneralDefense != 0) {
/* 2594 */       this.civBonuses.GeneralDefense += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).GeneralDefense;
/*      */     }
/*      */     
/* 2597 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaxMorale != 0) {
/* 2598 */       this.civBonuses.MaxMorale += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaxMorale / 100.0F;
/*      */     }
/* 2600 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Discipline != 0) {
/* 2601 */       this.civBonuses.Discipline += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Discipline / 100.0F;
/*      */     }
/*      */     
/* 2604 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaximumLevelOfCapitalCity != 0) {
/* 2605 */       this.civBonuses.MaximumLevelOfCapitalCity += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaximumLevelOfCapitalCity;
/*      */     }
/* 2607 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaximumLevelOfTheMilitaryAcademy != 0) {
/* 2608 */       this.civBonuses.MaximumLevelOfTheMilitaryAcademy += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaximumLevelOfTheMilitaryAcademy;
/*      */     }
/* 2610 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaximumLevelOfTheMilitaryAcademyForGenerals != 0) {
/* 2611 */       this.civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).MaximumLevelOfTheMilitaryAcademyForGenerals;
/*      */     }
/*      */     
/* 2614 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnlocksNukes) {
/* 2615 */       this.canBuildNuke = true;
/*      */     }
/*      */     
/* 2618 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnlocksAccessToTheSea) {
/* 2619 */       this.canAccessSea = true;
/*      */     }
/*      */     
/* 2622 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).UnlocksColonization) {
/* 2623 */       this.canColonize = true;
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean getAvailableToResearch(int iTechID) {
/* 2628 */     if (getTechResearched(iTechID) && !((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).Repeatable) {
/* 2629 */       return false;
/*      */     }
/*      */     
/* 2632 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech >= 0 && 
/* 2633 */       !Game.getCiv(this.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech)) {
/* 2634 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 2638 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2 >= 0 && 
/* 2639 */       !Game.getCiv(this.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2)) {
/* 2640 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 2644 */     return true;
/*      */   }
/*      */   
/*      */   public boolean getTechResearched(int iTechID) {
/*      */     try {
/* 2649 */       if (iTechID < 0) {
/* 2650 */         return true;
/*      */       }
/*      */       
/* 2653 */       return ((Boolean)this.lTechResearched.get(iTechID)).booleanValue();
/* 2654 */     } catch (Exception ex) {
/* 2655 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/* 2658 */       return true;
/*      */     } 
/*      */   }
/*      */   public float getResearchProgress(int iTechID) {
/* 2662 */     for (int i = this.lResearching.size() - 1; i >= 0; i--) {
/* 2663 */       if (((TechnologyResearch)this.lResearching.get(i)).iTechID == iTechID) {
/* 2664 */         return ((TechnologyResearch)this.lResearching.get(i)).fProgress / TechnologyTree.getResearchCost(((TechnologyResearch)this.lResearching.get(i)).iTechID, getCivID());
/*      */       }
/*      */     } 
/*      */     
/* 2668 */     return 0.0F;
/*      */   }
/*      */   
/*      */   public final void updateBestUnits() {
/* 2672 */     this.unitsBest.clear();
/*      */     
/* 2674 */     this.unitsBest_FirstLine.clear();
/* 2675 */     this.unitsBest_Flank.clear();
/* 2676 */     this.unitsBest_Support.clear();
/*      */     
/* 2678 */     this.unitsBestSize = 0;
/* 2679 */     this.unitsBest_FirstLineSize = 0;
/* 2680 */     this.unitsBest_FlankSize = 0;
/* 2681 */     this.unitsBest_SupportSize = 0;
/* 2682 */     this.unitsBest_SiegeSize = 0;
/*      */     int i, jSize;
/* 2684 */     for (i = 0, jSize = this.unlockedUnits.size(); i < ArmyManager.iUnitsTypesSize; i++) {
/* 2685 */       int bestID = -1;
/*      */       
/* 2687 */       for (int j = 0; j < jSize; j++) {
/* 2688 */         if (((TechnologyTree.Unit)this.unlockedUnits.get(j)).unitID == i) {
/* 2689 */           if (bestID < 0) {
/* 2690 */             bestID = j;
/*      */           }
/* 2692 */           else if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unlockedUnits.get(bestID)).unitID)).get(((TechnologyTree.Unit)this.unlockedUnits.get(bestID)).armyID)).UnitLevel < ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unlockedUnits.get(j)).unitID)).get(((TechnologyTree.Unit)this.unlockedUnits.get(j)).armyID)).UnitLevel) {
/* 2693 */             bestID = j;
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 2698 */       if (bestID >= 0) {
/* 2699 */         this.unitsBest.add(this.unlockedUnits.get(bestID));
/*      */       }
/*      */     } 
/*      */     
/* 2703 */     this.unitsBestSize = this.unitsBest.size();
/*      */     
/* 2705 */     for (i = this.unitsBestSize - 1; i >= 0; i--) {
/* 2706 */       if (!((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)this.unitsBest.get(i)).armyID)).isSettler) {
/* 2707 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).Line == 0) {
/* 2708 */           this.unitsBest_FirstLine.add(this.unitsBest.get(i));
/*      */         }
/* 2710 */         else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).Line == 1) {
/* 2711 */           this.unitsBest_Flank.add(this.unitsBest.get(i));
/*      */         
/*      */         }
/* 2714 */         else if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)this.unitsBest.get(i)).armyID)).SiegeUnit) {
/* 2715 */           this.unitsBest_Siege.add(this.unitsBest.get(i));
/*      */         } else {
/*      */           
/* 2718 */           this.unitsBest_Support.add(this.unitsBest.get(i));
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2724 */     this.unitsBest_FirstLineSize = this.unitsBest_FirstLine.size();
/* 2725 */     this.unitsBest_FlankSize = this.unitsBest_Flank.size();
/* 2726 */     this.unitsBest_SupportSize = this.unitsBest_Support.size();
/* 2727 */     this.unitsBest_SiegeSize = this.unitsBest_Siege.size();
/*      */   }
/*      */   
/*      */   public int getResearchedTechnologies() {
/* 2731 */     int out = 0;
/*      */     
/* 2733 */     for (int i = this.lTechResearched.size() - 1; i >= 0; i--) {
/* 2734 */       if (((Boolean)this.lTechResearched.get(i)).booleanValue()) {
/* 2735 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 2739 */     return out;
/*      */   }
/*      */   
/*      */   public int getInfrastructure() {
/* 2743 */     int out = 0;
/*      */     
/* 2745 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 2746 */       out += Game.getProvince(getProvinceID(i)).getInfrastructure();
/*      */     }
/*      */     
/* 2749 */     return out;
/*      */   }
/*      */   
/*      */   public int getConstructedBuildings() {
/* 2753 */     int out = 0;
/*      */     
/* 2755 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 2756 */       out += (Game.getProvince(getProvinceID(i))).iBuildingsSize;
/*      */     }
/*      */     
/* 2759 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isBuildingResearched(int building, int buildingID) {
/* 2766 */     for (int i = this.unlockedBuildings.size() - 1; i >= 0; i--) {
/* 2767 */       if (((TechnologyTree.Building)this.unlockedBuildings.get(i)).building == building && ((TechnologyTree.Building)this.unlockedBuildings.get(i)).buildingID == buildingID) {
/* 2768 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 2772 */     return false;
/*      */   }
/*      */   
/*      */   public boolean isUnitResearched(int unitID, int armyID) {
/* 2776 */     for (int i = this.unlockedUnits.size() - 1; i >= 0; i--) {
/* 2777 */       if (((TechnologyTree.Unit)this.unlockedUnits.get(i)).unitID == unitID && ((TechnologyTree.Unit)this.unlockedUnits.get(i)).armyID == armyID) {
/* 2778 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 2782 */     return false;
/*      */   }
/*      */   
/*      */   public boolean isUnitBest(int unitID, int armyID) {
/* 2786 */     for (int i = this.unitsBest.size() - 1; i >= 0; i--) {
/* 2787 */       if (((TechnologyTree.Unit)this.unitsBest.get(i)).unitID == unitID && ((TechnologyTree.Unit)this.unitsBest.get(i)).armyID == armyID) {
/* 2788 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 2792 */     return false;
/*      */   }
/*      */   
/*      */   public final int getUnitsBest_AttackDefense() {
/* 2796 */     int out = 0;
/*      */     
/*      */     try {
/* 2799 */       for (int i = this.unitsBest.size() - 1; i >= 0; i--) {
/* 2800 */         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)this.unitsBest.get(i)).armyID)).getAttack() + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)this.unitsBest.get(i)).armyID)).getDefense() > out) {
/* 2801 */           out = ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)this.unitsBest.get(i)).armyID)).getAttack() + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)this.unitsBest.get(i)).armyID)).getDefense();
/*      */         }
/*      */       } 
/* 2804 */     } catch (Exception ex) {
/* 2805 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 2808 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateResearchPerMonth() {
/* 2814 */     this.fResearchPerMonth = 0.0F;
/* 2815 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 2816 */       this.fResearchPerMonth += (Game.getProvince(getProvinceID(i))).provBonuses.ResearchPoints;
/*      */     }
/*      */     
/* 2819 */     this.fResearchPerMonth += GameValues.research.BASE_RESEARCH + this.civBonuses.ResearchPoints + GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[this.iCivRankID];
/*      */     
/* 2821 */     this.fResearchPerMonth *= Math.max(0.0F, 1.0F + this.civBonuses.Research / 100.0F + GameValues.budget.TAXATION_LEVEL_RESEARCH[getTaxationLevel()] + GameValues.budget.RESEARCH_LEVEL_RESEARCH[getResearchLevel()]);
/* 2822 */     this.fResearchPerMonth = Math.min(TechnologyTree.getMaxResearch(getCivID()), this.fResearchPerMonth);
/*      */   }
/*      */   
/*      */   public final float getResearchFromBuildings() {
/* 2826 */     float fOut = 0.0F;
/*      */     
/* 2828 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 2829 */       fOut += (Game.getProvince(getProvinceID(i))).provBonuses.ResearchPoints;
/*      */     }
/*      */     
/* 2832 */     return fOut;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateLegacyPerMonth() {
/* 2838 */     this.fLegacyPerMonth = this.civBonuses.MonthlyLegacy;
/*      */     
/* 2840 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 2841 */       this.fLegacyPerMonth += (Game.getProvince(getProvinceID(i))).provBonuses.MonthlyLegacy;
/*      */     }
/*      */     
/* 2844 */     this.fLegacyPerMonth += GameValues.civRank.CIV_RANK_MONTHLY_LEGACY[this.iCivRankID] + Game.getLegacyPerUniqueResources(getCivID()) + this.diplomacy.getRivalsLegacy(getCivID());
/*      */     
/* 2846 */     this.fLegacyPerMonth *= 1.0F + this.civBonuses.MonthlyLegacy_Percentage;
/* 2847 */     this.fLegacyPerMonth *= 1.0F + GameValues.budget.TAXATION_LEVEL_LEGACY[getTaxationLevel()];
/*      */   }
/*      */   
/*      */   public final void addLegacy(float fValue) {
/* 2851 */     this.fLegacy = Math.max(GameValues.legacy.MIN_LEGACY_POINTS, Math.min(GameValues.legacy.MAX_LEGACY_POINTS, this.fLegacy + fValue));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateManpowerPerMonth() {
/* 2857 */     this.fManpowerMax_ToLord = 0.0D;
/* 2858 */     this.fManpowerMax = this.civBonuses.MaxManpower;
/*      */     
/*      */     try {
/* 2861 */       for (int j = 0; j < getNumOfProvinces(); j++) {
/* 2862 */         this.fManpowerMax += (Game.getProvince(getProvinceID(j))).provBonuses.MaximumManpower;
/* 2863 */         this.fManpowerMax += Game.getManpowerMaxFromProvinceManpowerLvl(getProvinceID(j));
/*      */       } 
/* 2865 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/* 2869 */     this.fManpowerMax += GameValues.civRank.CIV_RANK_MANPOWER_MAX[this.iCivRankID];
/*      */     
/* 2871 */     if (getPuppetOfCivID() != getCivID()) {
/* 2872 */       this.fManpowerMax_ToLord = this.fManpowerMax * GameValues.vassal.VASSAL_MANPOWER_TO_LORD[(Game.getCiv(getPuppetOfCivID())).diplomacy.getVassal_ManpowerLevel(getCivID())];
/* 2873 */       this.fManpowerMax = Math.max(0.0D, this.fManpowerMax - this.fManpowerMax_ToLord);
/*      */     } 
/*      */     
/* 2876 */     this.fManpowerMax += GameValues.manpower.MANPOWER_MAX_BASE;
/* 2877 */     this.fManpowerMax *= (1.0F + this.civBonuses.MaxManpower_Percentage);
/*      */     int i;
/* 2879 */     for (i = 0; i < this.diplomacy.lVassals.size(); i++) {
/* 2880 */       this.fManpowerMax += (Game.getCiv(((Vassal)this.diplomacy.lVassals.get(i)).c)).fManpowerMax_ToLord;
/*      */     }
/*      */     
/* 2883 */     this.fManpowerMax += this.diplomacy.getRivalsManpower(getCivID());
/*      */     
/* 2885 */     for (i = 0; i < this.inAllianceSize; i++) {
/* 2886 */       if (((Alliance)Game.alliancesSpecial.get(((Integer)this.inAlliance.get(i)).intValue())).iLeaderCivID == getCivID() && 
/* 2887 */         ((Alliance)Game.alliancesSpecial.get(((Integer)this.inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/* 2888 */         this.fManpowerMax += HREManager.getManpower_Emperor(((Integer)this.inAlliance.get(i)).intValue());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2893 */     this.fManpowerPerMonth = Game.getManpowerPerMonth(getCivID(), this.fManpowerMax) * (1.0F + GameValues.budget.MILITARY_LEVEL_MANPOWER[getMilitaryLevel()]);
/*      */   }
/*      */   
/*      */   public final float getManpowerMax_Provinces_INFO() {
/* 2897 */     float out = 0.0F;
/*      */     
/* 2899 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 2900 */       out += (Game.getProvince(getProvinceID(i))).provBonuses.MaximumManpower;
/* 2901 */       out += Game.getManpowerMaxFromProvinceManpowerLvl(getProvinceID(i));
/*      */     } 
/*      */     
/* 2904 */     return out * (1.0F + this.civBonuses.MaxManpower_Percentage);
/*      */   }
/*      */   
/*      */   public final float getManpowerMax_Vassals_INFO() {
/* 2908 */     float out = 0.0F;
/*      */     
/* 2910 */     for (int i = 0; i < this.diplomacy.lVassals.size(); i++) {
/* 2911 */       out = (float)(out + (Game.getCiv(((Vassal)this.diplomacy.lVassals.get(i)).c)).fManpowerMax_ToLord);
/*      */     }
/*      */     
/* 2914 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateDiplomacyPerMonth() {
/* 2920 */     this.fDiplomacyPerMonth = GameValues.diplomacy.DIPLOMACY_POINTS_PER_MONTH_BASE_VALUE * (1.0F + this.civBonuses.DiplomacyPoints) + CivilizationRanking.getDiplomacyPoints_RankStar(getCivID());
/*      */     
/* 2922 */     this.fDiplomacyMax = GameValues.diplomacy.DIPLOMACY_POINTS_MAX + getNumOfProvinces() * GameValues.diplomacy.DIPLOMACY_POINTS_MAX_PER_PROVINCE;
/*      */   }
/*      */   
/*      */   public final float getDiplomacyPerMonth() {
/* 2926 */     return this.fDiplomacyPerMonth - GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_COST_PER_MONTH * this.diplomacy.iImprovingRelationsSize - GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_COST_PER_MONTH * this.diplomacy.iDamagingRelationsSize;
/*      */   }
/*      */   
/*      */   public final void setDiplomacyPerMonth(float fDiplomacyPerMonth) {
/* 2930 */     this.fDiplomacyPerMonth = fDiplomacyPerMonth;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateIncome() {
/* 2936 */     if (getPuppetOfCivID() == getCivID()) {
/* 2937 */       this.fTotalIncomePerMonth = GameValues.civRank.CIV_BASE_INCOME[this.iCivRankID];
/*      */     } else {
/*      */       
/* 2940 */       this.fTotalIncomePerMonth = GameValues.civRank.CIV_BASE_INCOME_VASSAL[this.iCivRankID];
/*      */     } 
/*      */     
/* 2943 */     this.fTotalExpensesPerMonth = 0.0F;
/*      */     int i;
/* 2945 */     for (i = 0; i < getNumOfProvinces(); i++) {
/* 2946 */       this.fTotalIncomePerMonth += (Game.getProvince(getProvinceID(i))).fProvinceIncome;
/* 2947 */       this.fTotalExpensesPerMonth += (Game.getProvince(getProvinceID(i))).fProvinceMaintenance;
/*      */     } 
/*      */     
/* 2950 */     for (i = 0; i < this.inAllianceSize; i++) {
/* 2951 */       if (((Alliance)Game.alliancesSpecial.get(((Integer)this.inAlliance.get(i)).intValue())).iLeaderCivID == getCivID() && 
/* 2952 */         ((Alliance)Game.alliancesSpecial.get(((Integer)this.inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/* 2953 */         this.fTotalIncomePerMonth += HREManager.getIncome_Emperor(((Integer)this.inAlliance.get(i)).intValue());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2958 */     this.fTotalExpensesPerMonth += this.fArmyMaintenance;
/* 2959 */     this.fTotalExpensesPerMonth += Game.getResearchCost(getCivID());
/*      */     
/* 2961 */     if (getPuppetOfCivID() != getCivID()) {
/* 2962 */       this.fExpenseVassal = Game.getIncomeFromVassal(getPuppetOfCivID(), getCivID());
/* 2963 */       this.fTotalExpensesPerMonth += this.fExpenseVassal;
/*      */     } else {
/* 2965 */       this.fExpenseVassal = 0.0F;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateTotalIncomePerMonth() {
/* 2970 */     updateIncome();
/* 2971 */     updateVassalsIncome();
/*      */     
/* 2973 */     this.fTotalIncomePerMonth += this.fIncomeLord - this.fLoansCost + this.civBonuses.MaintenanceCost;
/*      */   }
/*      */   
/*      */   public final void updateArmyMaintenance() {
/* 2977 */     this.fArmyMaintenance = 0.0F;
/*      */     
/* 2979 */     for (int i = this.iArmyPositionSize - 1; i >= 0; i--) {
/* 2980 */       Province province = Game.getProvince(getArmyPosition(i));
/*      */       
/* 2982 */       for (int j = province.getArmySize() - 1; j >= 0; j--) {
/* 2983 */         ArmyDivision army = Game.getProvince(getArmyPosition(i)).getArmy(j);
/*      */         
/* 2985 */         if (army.civID == getCivID() && getArmyPositionKey(i).equals(army.key)) {
/* 2986 */           this.fArmyMaintenance += army.fMaintenanceCost;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2991 */     this
/* 2992 */       .fArmyMaintenance = this.fArmyMaintenance * Math.max(0.05F, 1.0F + this.civBonuses.ArmyMaintenance / 100.0F + GameValues.budget.MILITARY_LEVEL_ARMY_MAINTENANCE[getMilitaryLevel()]) * (1.0F + Math.max(0.0F, this.iRegiments / this.iRegimentsLimit - 1.0F) * GameValues.army.ARMY_MAINTENANCE_OVER_REGIMENTS_LIMIT_MODIFIER);
/*      */   }
/*      */   
/*      */   public final float getAdditionalExpenses() {
/* 2996 */     return this.civBonuses.MaintenanceCost + this.fExpenseVassal;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getIncomeTaxation() {
/* 3002 */     float out = 0.0F;
/*      */     
/* 3004 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3005 */       out += (Game.getProvince(getProvinceID(i))).fProvinceIncomeTaxation;
/*      */     }
/*      */     
/* 3008 */     return out;
/*      */   }
/*      */   
/*      */   public float getIncomeEconomy() {
/* 3012 */     float out = 0.0F;
/*      */     
/* 3014 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3015 */       out += (Game.getProvince(getProvinceID(i))).fProvinceIncomeEconomy;
/*      */     }
/*      */     
/* 3018 */     return out;
/*      */   }
/*      */   
/*      */   public float getIncomeProduction() {
/* 3022 */     float out = 0.0F;
/*      */     
/* 3024 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3025 */       out += (Game.getProvince(getProvinceID(i))).fProvinceIncomeProduction;
/*      */     }
/*      */     
/* 3028 */     return out;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getIncomeBuildings() {
/* 3033 */     float out = 0.0F;
/*      */     
/* 3035 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3036 */       out += (Game.getProvince(getProvinceID(i))).provBonuses.MonthlyIncome;
/*      */     }
/*      */     
/* 3039 */     return out;
/*      */   }
/*      */   
/*      */   public float getProvinceMaintenance() {
/* 3043 */     float out = 0.0F;
/*      */     
/* 3045 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3046 */       out += (Game.getProvince(getProvinceID(i))).fProvinceMaintenance;
/*      */     }
/*      */     
/* 3049 */     return out;
/*      */   }
/*      */   
/*      */   public float getBuildingsMaintenance() {
/* 3053 */     float out = 0.0F;
/*      */     
/* 3055 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3056 */       out += Game.getProvince(getProvinceID(i)).getProvinceBuildingsMaintenance();
/*      */     }
/*      */     
/* 3059 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean takeLoan() {
/* 3065 */     return takeLoan(false);
/*      */   }
/*      */   
/*      */   public final boolean takeLoan(boolean fromMulti) {
/* 3069 */     if (this.iLoansSize >= Game.getLoanMaxNumber(getCivID())) {
/* 3070 */       return false;
/*      */     }
/*      */     
/* 3073 */     if (!fromMulti) {
/* 3074 */       if (SteamMultiManager.isHost()) {
/* 3075 */         M_LoanTake.serializeCommand(getCivID());
/*      */       } else {
/*      */         
/* 3078 */         M_LoanTake.requestCommand(getCivID());
/* 3079 */         return true;
/*      */       } 
/*      */     }
/*      */     
/* 3083 */     float fValue = Game.getLoanValue(getCivID()) + Game.getLoanInterestValue(getCivID());
/*      */     
/* 3085 */     this.loans.add(new Loan(fValue));
/* 3086 */     this.iLoansSize = this.loans.size();
/*      */     
/* 3088 */     this.fGold += fValue;
/*      */     
/* 3090 */     this.fLoansCost += ((Loan)this.loans.get(this.iLoansSize - 1)).fInterestPerMonth;
/* 3091 */     this.fTotalExpensesPerMonth += ((Loan)this.loans.get(this.iLoansSize - 1)).fInterestPerMonth;
/*      */     
/* 3093 */     setInflation(this.civData3.getInflation() + GameValues.loan.LOAN_INFLATION);
/*      */     
/* 3095 */     Game.gameThread.addCivUpdateLoans(getCivID());
/* 3096 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     
/* 3098 */     return true;
/*      */   }
/*      */   
/*      */   public final void addLoan_Load(Loan nLoan) {
/* 3102 */     this.loans.add(nLoan);
/* 3103 */     this.iLoansSize = this.loans.size();
/*      */     
/* 3105 */     this.fLoansCost += nLoan.fInterestPerMonth;
/* 3106 */     this.fTotalExpensesPerMonth += nLoan.fInterestPerMonth;
/*      */   }
/*      */   
/*      */   public final void updateLoans() {
/* 3110 */     if (this.iLoansSize > 0) {
/* 3111 */       for (int i = this.iLoansSize - 1; i >= 0; i--) {
/* 3112 */         if (Game_Calendar.TURN_ID >= ((Loan)this.loans.get(i)).iExpires_TurnID) {
/* 3113 */           this.fLoansCost -= ((Loan)this.loans.get(i)).fInterestPerMonth;
/* 3114 */           this.fTotalExpensesPerMonth -= ((Loan)this.loans.get(i)).fInterestPerMonth;
/*      */           
/* 3116 */           this.loans.remove(i);
/* 3117 */           this.iLoansSize = this.loans.size();
/*      */           
/* 3119 */           if (this.iLoansSize == 0) {
/* 3120 */             this.fLoansCost = 0.0F;
/*      */             
/* 3122 */             Game.gameThread.removeCivUpdateLoans(getCivID());
/* 3123 */             Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public final boolean repayLoan(int i) {
/* 3131 */     return repayLoan(i, false);
/*      */   }
/*      */   
/*      */   public final boolean repayLoan(int i, boolean fromMulti) {
/*      */     try {
/* 3136 */       if (i < this.iLoansSize) {
/* 3137 */         float toRepay = ((Loan)this.loans.get(i)).fLoanValue - ((Loan)this.loans.get(i)).getLoanValueLeft();
/*      */         
/* 3139 */         if (this.fGold >= toRepay) {
/* 3140 */           this.fGold -= toRepay;
/*      */           
/* 3142 */           this.fLoansCost -= ((Loan)this.loans.get(i)).fInterestPerMonth;
/*      */           
/* 3144 */           this.loans.remove(i);
/* 3145 */           this.iLoansSize = this.loans.size();
/*      */           
/* 3147 */           if (this.iLoansSize == 0) {
/* 3148 */             this.fLoansCost = 0.0F;
/*      */             
/* 3150 */             Game.gameThread.removeCivUpdateLoans(getCivID());
/* 3151 */             Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */           } 
/*      */           
/* 3154 */           return true;
/*      */         } 
/*      */       } 
/* 3157 */     } catch (Exception ex) {
/* 3158 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3161 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateProvincesIncomeAndExpenses() {
/* 3167 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3168 */       Game.getProvince(getProvinceID(i)).updateProvinceIncome();
/*      */     }
/*      */     
/* 3171 */     updateResearchPerMonth();
/* 3172 */     updateLegacyPerMonth();
/* 3173 */     updateTotalIncomePerMonth();
/*      */   }
/*      */   
/*      */   public final void updateTaxationLevel(int nTaxationLevel) {
/* 3177 */     updateTaxationLevel(nTaxationLevel, false);
/*      */   }
/*      */   
/*      */   public final void updateTaxationLevel(int nTaxationLevel, boolean fromMulti) {
/* 3181 */     if (getTaxationLevel() != nTaxationLevel) {
/* 3182 */       if (!fromMulti && (
/* 3183 */         SteamMultiManager.isHost() || getCivID() == Game.player.iCivID)) {
/* 3184 */         M_BudgetTaxation.serializeCommand(getCivID(), nTaxationLevel);
/*      */       }
/*      */ 
/*      */       
/* 3188 */       setTaxationLevel(nTaxationLevel);
/*      */       
/* 3190 */       for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3191 */         Game.getProvince(getProvinceID(i)).updateProvinceIncome();
/*      */       }
/*      */       
/* 3194 */       updateResearchPerMonth();
/* 3195 */       updateLegacyPerMonth();
/* 3196 */       updateTotalIncomePerMonth();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateResearchLevel(int nResearchLevel) {
/* 3201 */     updateResearchLevel(nResearchLevel, false);
/*      */   }
/*      */   
/*      */   public final void updateResearchLevel(int nResearchLevel, boolean fromMulti) {
/* 3205 */     if (getResearchLevel() != nResearchLevel) {
/* 3206 */       if (!fromMulti && (
/* 3207 */         SteamMultiManager.isHost() || getCivID() == Game.player.iCivID)) {
/* 3208 */         M_BudgetResearch.serializeCommand(getCivID(), nResearchLevel);
/*      */       }
/*      */ 
/*      */       
/* 3212 */       setResearchLevel(nResearchLevel);
/*      */       
/* 3214 */       updateResearchPerMonth();
/* 3215 */       updateTotalIncomePerMonth();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateMilitaryLevel(int nMilitaryLevel) {
/* 3220 */     updateMilitaryLevel(nMilitaryLevel, false);
/*      */   }
/*      */   
/*      */   public final void updateMilitaryLevel(int nMilitaryLevel, boolean fromMulti) {
/* 3224 */     if (getMilitaryLevel() != nMilitaryLevel) {
/* 3225 */       if (!fromMulti && (
/* 3226 */         SteamMultiManager.isHost() || getCivID() == Game.player.iCivID)) {
/* 3227 */         M_BudgetMilitary.serializeCommand(getCivID(), nMilitaryLevel);
/*      */       }
/*      */ 
/*      */       
/* 3231 */       setMilitaryLevel(nMilitaryLevel);
/*      */       
/* 3233 */       updateManpowerPerMonth();
/* 3234 */       updateArmyMaintenance();
/* 3235 */       updateTotalIncomePerMonth();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean reduceInflation() {
/* 3242 */     if (this.civData3.getInflation() > 0.0F && this.fLegacy > 0.0F) {
/* 3243 */       if (this.fLegacy >= Game.getInflationReduceCost_Legacy(getCivID())) {
/* 3244 */         this.fLegacy -= Game.getInflationReduceCost_Legacy(getCivID());
/* 3245 */         this.civData3.setInflation(0.0F);
/*      */       } else {
/*      */         
/* 3248 */         float maxDecrease = this.fLegacy / GameValues.inflation.INFLATION_REDUCE_COST_LEGACY_PER_INFLATION;
/*      */         
/* 3250 */         this.civData3.setInflation(Math.max(0.0F, this.civData3.getInflation() - maxDecrease / 100.0F));
/* 3251 */         this.fLegacy -= maxDecrease * GameValues.inflation.INFLATION_REDUCE_COST_LEGACY_PER_INFLATION;
/*      */       } 
/*      */       
/* 3254 */       return true;
/*      */     } 
/*      */     
/* 3257 */     return false;
/*      */   }
/*      */   
/*      */   public final float getInflation() {
/* 3261 */     return this.civData3.getInflation() + this.civBonuses.Inflation;
/*      */   }
/*      */   
/*      */   public final float getInflation_Just() {
/* 3265 */     return this.civData3.getInflation();
/*      */   }
/*      */   
/*      */   public final void setInflation(float fInflation) {
/* 3269 */     this.civData3.setInflation(Math.max(0.0F, Math.min(fInflation, GameValues.inflation.INFLATION_MAX)));
/*      */   }
/*      */   
/*      */   public final float getCorruption() {
/* 3273 */     return this.civData3.getCorruption() + this.civBonuses.Corruption;
/*      */   }
/*      */   
/*      */   public final void setCorruption(float fCorruption) {
/* 3277 */     this.civData3.setCorruption(Math.max(GameValues.supremeCourt.CORRUPTION_MIN, Math.min(fCorruption, GameValues.supremeCourt.CORRUPTION_MAX)));
/*      */   }
/*      */   
/*      */   public final void addGold(float nGold) {
/* 3281 */     if (this.fGold < Game.getMaxAmountOfGold(getCivID())) {
/* 3282 */       this.fGold = Math.min(Game.getMaxAmountOfGold(getCivID()), this.fGold + nGold);
/*      */     }
/* 3284 */     else if (nGold < 0.0F) {
/* 3285 */       this.fGold += nGold;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean upgradeMilitaryAcademyForGenerals() {
/* 3292 */     return upgradeMilitaryAcademyForGenerals(false);
/*      */   }
/*      */   
/*      */   public final boolean upgradeMilitaryAcademyForGenerals(boolean fromMulti) {
/* 3296 */     if (!fromMulti) {
/* 3297 */       if (this.fGold < Game.getMilitaryAcademyForGenerals_Cost(getCivID())) {
/* 3298 */         return false;
/*      */       }
/* 3300 */       if (getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(getCivID())) {
/* 3301 */         return false;
/*      */       }
/*      */       
/* 3304 */       if (SteamMultiManager.isHost()) {
/* 3305 */         M_UpgradeMilitaryAcademyForGenerals.serializeCommand(getCivID());
/*      */       } else {
/*      */         
/* 3308 */         M_UpgradeMilitaryAcademyForGenerals.requestCommand(getCivID());
/* 3309 */         return true;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 3314 */     this.fGold -= Game.getMilitaryAcademyForGenerals_Cost(getCivID());
/*      */     
/* 3316 */     this.civBonuses.GeneralAttack -= Game.getMilitaryAcademyForGenerals_GeneralAttack(getCivID());
/* 3317 */     this.civBonuses.GeneralDefense -= Game.getMilitaryAcademyForGenerals_GeneralDefense(getCivID());
/* 3318 */     this.civBonuses.MaintenanceCost -= Game.getMilitaryAcademyForGenerals_MaintenanceCost(getCivID());
/*      */     
/* 3320 */     setMilitaryAcademyForGeneralsLevel(getMilitaryAcademyForGeneralsLevel() + 1);
/*      */     
/* 3322 */     this.civBonuses.GeneralAttack += Game.getMilitaryAcademyForGenerals_GeneralAttack(getCivID());
/* 3323 */     this.civBonuses.GeneralDefense += Game.getMilitaryAcademyForGenerals_GeneralDefense(getCivID());
/* 3324 */     this.civBonuses.MaintenanceCost += Game.getMilitaryAcademyForGenerals_MaintenanceCost(getCivID());
/*      */     
/* 3326 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     
/* 3328 */     return true;
/*      */   }
/*      */   
/*      */   public final void buildMilitaryAcademyForGenerals_Bonuses() {
/* 3332 */     if (getMilitaryAcademyForGeneralsLevel() > 0) {
/* 3333 */       this.civBonuses.GeneralAttack += Game.getMilitaryAcademyForGenerals_GeneralAttack(getCivID());
/* 3334 */       this.civBonuses.GeneralDefense += Game.getMilitaryAcademyForGenerals_GeneralDefense(getCivID());
/* 3335 */       this.civBonuses.MaintenanceCost += Game.getMilitaryAcademyForGenerals_MaintenanceCost(getCivID());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean upgradeMilitaryAcademy() {
/* 3342 */     return upgradeMilitaryAcademy(false);
/*      */   }
/*      */   
/*      */   public final boolean upgradeMilitaryAcademy(boolean fromMulti) {
/* 3346 */     if (!fromMulti) {
/* 3347 */       if (this.fGold < Game.getMilitaryAcademy_Cost(getCivID())) {
/* 3348 */         return false;
/*      */       }
/* 3350 */       if (getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(getCivID())) {
/* 3351 */         return false;
/*      */       }
/*      */       
/* 3354 */       if (SteamMultiManager.isHost()) {
/* 3355 */         M_UpgradeMilitaryAcademy.serializeCommand(getCivID());
/*      */       } else {
/*      */         
/* 3358 */         M_UpgradeMilitaryAcademy.requestCommand(getCivID());
/* 3359 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 3363 */     this.fGold -= Game.getMilitaryAcademy_Cost(getCivID());
/*      */     
/* 3365 */     this.civBonuses.UnitsAttack -= Game.getMilitaryAcademy_Attack(getCivID());
/* 3366 */     this.civBonuses.UnitsDefense -= Game.getMilitaryAcademy_Defense(getCivID());
/* 3367 */     this.civBonuses.MaintenanceCost -= Game.getMilitaryAcademy_MaintenanceCost(getCivID());
/* 3368 */     this.civBonuses.RegimentsLimit -= Game.getMilitaryAcademy_RegimentsLimit(getCivID());
/*      */     
/* 3370 */     setMilitaryAcademyLevel(getMilitaryAcademyLevel() + 1);
/*      */     
/* 3372 */     this.civBonuses.UnitsAttack += Game.getMilitaryAcademy_Attack(getCivID());
/* 3373 */     this.civBonuses.UnitsDefense += Game.getMilitaryAcademy_Defense(getCivID());
/* 3374 */     this.civBonuses.MaintenanceCost += Game.getMilitaryAcademy_MaintenanceCost(getCivID());
/* 3375 */     this.civBonuses.RegimentsLimit += Game.getMilitaryAcademy_RegimentsLimit(getCivID());
/*      */     
/* 3377 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/* 3378 */     updateRegimentsLimit();
/*      */     
/* 3380 */     return true;
/*      */   }
/*      */   
/*      */   public final void buildMilitaryAcademy_Bonuses() {
/* 3384 */     if (getMilitaryAcademyLevel() > 0) {
/* 3385 */       this.civBonuses.UnitsAttack += Game.getMilitaryAcademy_Attack(getCivID());
/* 3386 */       this.civBonuses.UnitsDefense += Game.getMilitaryAcademy_Defense(getCivID());
/* 3387 */       this.civBonuses.MaintenanceCost += Game.getMilitaryAcademy_MaintenanceCost(getCivID());
/* 3388 */       this.civBonuses.RegimentsLimit += Game.getMilitaryAcademy_RegimentsLimit(getCivID());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean upgradeNuclearReactor() {
/* 3395 */     return upgradeNuclearReactor(false);
/*      */   }
/*      */   
/*      */   public final boolean upgradeNuclearReactor(boolean fromMulti) {
/* 3399 */     if (!fromMulti) {
/* 3400 */       if (this.fGold < Game.getNuclearReactor_Cost(getCivID())) {
/* 3401 */         return false;
/*      */       }
/* 3403 */       if (getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(getCivID())) {
/* 3404 */         return false;
/*      */       }
/*      */       
/* 3407 */       if (SteamMultiManager.isHost()) {
/* 3408 */         M_UpgradeNuclearReactor.serializeCommand(getCivID());
/*      */       } else {
/*      */         
/* 3411 */         M_UpgradeNuclearReactor.requestCommand(getCivID());
/* 3412 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 3416 */     this.fGold -= Game.getNuclearReactor_Cost(getCivID());
/*      */     
/* 3418 */     this.civBonuses.ProductionEfficiency -= Game.getNuclearReactor_ProductionEfficiency(getCivID());
/*      */     
/* 3420 */     setNuclearReactorLevel(getNuclearReactorLevel() + 1);
/*      */     
/* 3422 */     this.civBonuses.ProductionEfficiency += Game.getNuclearReactor_ProductionEfficiency(getCivID());
/*      */     
/* 3424 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3425 */       Game.getProvince(getProvinceID(i)).updateProvinceIncome();
/*      */     }
/*      */     
/* 3428 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     
/* 3430 */     return true;
/*      */   }
/*      */   
/*      */   public final void buildNuclearReactor_Bonuses() {
/* 3434 */     if (getNuclearReactorLevel() > 0) {
/* 3435 */       this.civBonuses.ProductionEfficiency += Game.getNuclearReactor_ProductionEfficiency(getCivID());
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean upgradeCapitalCity() {
/* 3442 */     return upgradeCapitalCity(false);
/*      */   }
/*      */   
/*      */   public final boolean upgradeCapitalCity(boolean fromMulti) {
/* 3446 */     if (!fromMulti) {
/* 3447 */       if (this.fGold < Game.getCapital_Cost(getCivID())) {
/* 3448 */         return false;
/*      */       }
/* 3450 */       if (getCapitalLevel() >= Game.getCapital_MaxLvl(getCivID())) {
/* 3451 */         return false;
/*      */       }
/*      */       
/* 3454 */       if (SteamMultiManager.isHost()) {
/* 3455 */         M_UpgradeCapitalCity.serializeCommand(getCivID());
/*      */       } else {
/*      */         
/* 3458 */         M_UpgradeCapitalCity.requestCommand(getCivID());
/* 3459 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 3463 */     this.fGold -= Game.getCapital_Cost(getCivID());
/*      */     
/* 3465 */     this.civBonuses.MonthlyIncome -= Game.getCapital_Income(getCivID());
/* 3466 */     this.civBonuses.ProvinceMaintenance -= Game.getCapital_ProvincesMaintenance(getCivID()) * 100.0F;
/*      */     
/* 3468 */     setCapitalLevel(getCapitalLevel() + 1);
/*      */     
/* 3470 */     this.civBonuses.MonthlyIncome += Game.getCapital_Income(getCivID());
/* 3471 */     this.civBonuses.ProvinceMaintenance += Game.getCapital_ProvincesMaintenance(getCivID()) * 100.0F;
/*      */     
/* 3473 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     
/* 3475 */     return true;
/*      */   }
/*      */   
/*      */   public final void buildCapitalCity_Bonuses() {
/* 3479 */     if (getCapitalLevel() > 0) {
/* 3480 */       this.civBonuses.MonthlyIncome += Game.getCapital_Income(getCivID());
/* 3481 */       this.civBonuses.ProvinceMaintenance += Game.getCapital_ProvincesMaintenance(getCivID()) * 100.0F;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildSupremeCourt_Bonuses() {
/* 3488 */     this.civData3.setCorruption(this.civData3.getCorruption() + GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * getSupremeCourtLevel());
/*      */   }
/*      */   
/*      */   public final boolean upgradeSupremeCourt() {
/* 3492 */     return upgradeSupremeCourt(false);
/*      */   }
/*      */   
/*      */   public final boolean upgradeSupremeCourt(boolean fromMulti) {
/* 3496 */     if (!fromMulti) {
/* 3497 */       if (this.fGold < Game.getSupremeCourt_Cost(getCivID())) {
/* 3498 */         return false;
/*      */       }
/* 3500 */       if (getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(getCivID())) {
/* 3501 */         return false;
/*      */       }
/*      */       
/* 3504 */       if (SteamMultiManager.isHost()) {
/* 3505 */         M_UpgradeSupremeCourt.serializeCommand(getCivID());
/*      */       } else {
/*      */         
/* 3508 */         M_UpgradeSupremeCourt.requestCommand(getCivID());
/* 3509 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 3513 */     this.fGold -= Game.getSupremeCourt_Cost(getCivID());
/*      */     
/* 3515 */     setSupremeCourtLevel(getSupremeCourtLevel() + 1);
/*      */     
/* 3517 */     this.civData3.setCorruption(this.civData3.getCorruption() + GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL);
/*      */     
/* 3519 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 3520 */       Game.getProvince(getProvinceID(i)).updateProvinceIncome();
/*      */     }
/*      */     
/* 3523 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     
/* 3525 */     return true;
/*      */   }
/*      */   
/*      */   public final void updateRegimentsLimit() {
/* 3529 */     this
/*      */ 
/*      */       
/* 3532 */       .iRegimentsLimit = (int)(((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENTS_LIMIT_BASE_VALUE + this.civBonuses.RegimentsLimit + GameValues.army.REGIMENTS_LIMIT_PER_VASSAL * this.diplomacy.iVassalsSize) + getRegimentsLimit_FromAllianceSpecial() + getRegimentsLimit_Manpower()) * ((getCivID() == getPuppetOfCivID()) ? 1.0F : GameValues.army.REGIMENTS_LIMIT_VASSAL));
/*      */   }
/*      */   
/*      */   public final int getRegimentsLimit_Manpower() {
/* 3536 */     double sum = 0.0D;
/*      */     
/* 3538 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3539 */       sum += Game.getProvince(getProvinceID(i)).getManpower();
/*      */     }
/*      */     
/* 3542 */     return (int)(sum * GameValues.army.REGIMENTS_LIMIT_MANPOWER_LEVEL);
/*      */   }
/*      */   
/*      */   public final float getRegimentsLimit_FromAllianceSpecial() {
/* 3546 */     float sum = 0.0F;
/*      */     
/* 3548 */     for (int i = 0; i < this.inAllianceSize; i++) {
/* 3549 */       if (((Alliance)Game.alliancesSpecial.get(((Integer)this.inAlliance.get(i)).intValue())).iLeaderCivID == getCivID() && 
/* 3550 */         ((Alliance)Game.alliancesSpecial.get(((Integer)this.inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/* 3551 */         sum += GameValues.hre.HRE_EMPEROR_REGIMENTS;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 3556 */     return sum;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateMorale_Reinforce() {
/* 3562 */     float maxMorale = getMaxMorale();
/* 3563 */     float moraleRecovery = getMoraleRecoveryPerMonth();
/*      */     
/* 3565 */     int maxReinforce = getMaxReinforce();
/*      */     
/* 3567 */     float maxRegimentSize = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*      */     
/* 3569 */     float reinforceCost = 0.0F;
/*      */     
/* 3571 */     for (int i = 0; i < this.iArmyPositionSize; i++) {
/* 3572 */       Province province = Game.getProvince(getArmyPosition(i));
/*      */       
/* 3574 */       for (int j = 0; j < province.getArmySize(); j++) {
/* 3575 */         ArmyDivision army = province.getArmy(j);
/*      */         
/* 3577 */         if (!Game.getProvince(army.provinceID).getSeaProvince() && !army.inBattle && !army.inRetreat && army.civID == getCivID() && army.key.equals(getArmyPositionKey(i))) {
/* 3578 */           army.updateMorale_Regiments(maxMorale, moraleRecovery);
/*      */           
/* 3580 */           if (this.fManpower > GameValues.army.REINFORCE_MIN_MANPOWER) {
/* 3581 */             reinforceCost += army.updateReinforce(maxReinforce, maxRegimentSize);
/* 3582 */             maxReinforce = (int)Math.max(maxReinforce, this.fManpower);
/*      */           } else {
/*      */             
/* 3585 */             i = this.iArmyPositionSize;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/* 3592 */     this.fGold -= reinforceCost;
/*      */     
/* 3594 */     if (getCivID() == Game.player.iCivID && reinforceCost >= 0.01F) {
/* 3595 */       Game.stats.civStats.rf += (int)(reinforceCost * 100.0F);
/*      */       
/* 3597 */       Game.player.addNotification_Reinforce(new Notification(Notification.Notification_Type.REINFORCE_ARMY_COST, Game.lang.get("ReinforceCost") + ": " + CFG.getPrecision2(reinforceCost, (reinforceCost > 99.9F) ? 1 : ((reinforceCost < 0.1F) ? 100 : 10)), Images.gold, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, (int)(reinforceCost * 100.0F)));
/*      */     } 
/*      */   }
/*      */   
/*      */   public final float getMaxMorale() {
/* 3602 */     return (GameValues.army.MORALE_BASE_VALUE + this.civBonuses.MaxMorale) * GameValues.budget.MILITARY_LEVEL_MORALE[getMilitaryLevel()];
/*      */   }
/*      */   
/*      */   public final float getMoraleRecoveryPerMonth() {
/* 3606 */     return GameValues.army.MORALE_RECOVERY_PER_MONTH * (1.0F + this.civBonuses.ArmyMoraleRecovery + this.civStability_LostFrom100 * GameValues.civStability.CS_ARMY_MORALE_RECOVERY_PER_POINT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final int getMaxReinforce() {
/* 3612 */     if (this.fManpower < GameValues.army.REINFORCE_MIN_MANPOWER) {
/* 3613 */       return 0;
/*      */     }
/*      */     
/* 3616 */     return (int)Math.min(this.fManpower, (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (GameValues.army.REINFORCE_PER_MONTH + this.civBonuses.ReinforcementSpeed) * GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[getMilitaryLevel()]));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final long getPopulationTotal() {
/* 3622 */     long out = 0L;
/*      */     
/* 3624 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3625 */       out += Game.getProvince(getProvinceID(i)).getPopulationTotal();
/*      */     }
/*      */     
/* 3628 */     return out;
/*      */   }
/*      */   
/*      */   public final float getAverageGrowthRate() {
/* 3632 */     float out = 0.0F;
/*      */     
/* 3634 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3635 */       out += Game.getProvince(getProvinceID(i)).getGrowthRateWithBonuses();
/*      */     }
/*      */     
/* 3638 */     return out / getNumOfProvinces();
/*      */   }
/*      */   
/*      */   public final float getEconomyTotal() {
/* 3642 */     float out = 0.0F;
/*      */     
/* 3644 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3645 */       out += Game.getProvince(getProvinceID(i)).getEconomyWithBonuses();
/*      */     }
/*      */     
/* 3648 */     return out;
/*      */   }
/*      */   
/*      */   public final float getEconomyTotal_CivRank() {
/* 3652 */     float out = 0.0F;
/*      */     
/* 3654 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3655 */       out += Game.getProvince(getProvinceID(i)).getEconomyWithBonuses() * (1.0F + ((Game.getProvince(i)).haveACore ? 0.0F : GameValues.civRank.CIV_SCORE_NON_CORE) + ((Game.getProvince(getProvinceID(i)).getReligion() == getReligionID()) ? 0.0F : GameValues.civRank.CIV_SCORE_DIFFERENT_RELIGION));
/*      */     }
/*      */     
/* 3658 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTaxEfficiencyTotal_CivRank() {
/* 3662 */     float out = 0.0F;
/*      */     
/* 3664 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3665 */       out += Game.getProvince(getProvinceID(i)).getTaxEfficiencyWithBonuses() * (1.0F + ((Game.getProvince(i)).haveACore ? 0.0F : GameValues.civRank.CIV_SCORE_NON_CORE) + ((Game.getProvince(getProvinceID(i)).getReligion() == getReligionID()) ? 0.0F : GameValues.civRank.CIV_SCORE_DIFFERENT_RELIGION));
/*      */     }
/*      */     
/* 3668 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTaxEfficiencyTotal() {
/* 3672 */     float out = 0.0F;
/*      */     
/* 3674 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3675 */       out += Game.getProvince(getProvinceID(i)).getTaxEfficiencyWithBonuses();
/*      */     }
/*      */     
/* 3678 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTotalProvinceIncome() {
/* 3682 */     float out = 0.0F;
/*      */     
/* 3684 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3685 */       out += Game.getProvince(getProvinceID(i)).getProvinceIncome();
/*      */     }
/*      */     
/* 3688 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTotalProvinceIncomeTax() {
/* 3692 */     float out = 0.0F;
/*      */     
/* 3694 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3695 */       out += (Game.getProvince(getProvinceID(i))).fProvinceIncomeTaxation;
/*      */     }
/*      */     
/* 3698 */     return out;
/*      */   }
/*      */   
/*      */   public final float getAverageTaxEfficiency() {
/* 3702 */     float out = 0.0F;
/*      */     
/* 3704 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3705 */       out += Game.getProvince(getProvinceID(i)).getTaxEfficiencyWithBonuses();
/*      */     }
/*      */     
/* 3708 */     return out / getNumOfProvinces();
/*      */   }
/*      */   
/*      */   public final float getTotalIncome() {
/* 3712 */     float out = 0.0F;
/*      */     
/* 3714 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3715 */       out += Game.getProvince(getProvinceID(i)).getProvinceIncome() - (Game.getProvince(getProvinceID(i))).fProvinceMaintenance;
/*      */     }
/*      */     
/* 3718 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTotalLoot() {
/* 3722 */     float out = 0.0F;
/*      */     
/* 3724 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3725 */       out += Game.getLootValue(getProvinceID(i));
/*      */     }
/*      */     
/* 3728 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTotalIncomeFromEconomy() {
/* 3732 */     float out = 0.0F;
/*      */     
/* 3734 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3735 */       out += Game.getIncomeFromEconomy(getProvinceID(i));
/*      */     }
/*      */     
/* 3738 */     return out;
/*      */   }
/*      */   
/*      */   public final float getTotalIncomeFromProduction() {
/* 3742 */     float out = 0.0F;
/*      */     
/* 3744 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3745 */       out += ResourcesManager.getMonthlyIncome(getProvinceID(i));
/*      */     }
/*      */     
/* 3748 */     return out;
/*      */   }
/*      */   
/*      */   public final int getTotalGenerals() {
/* 3752 */     int outGenerals = 0;
/*      */     
/* 3754 */     for (int i = 0; i < this.iArmyPositionSize; i++) {
/* 3755 */       for (int j = 0; j < Game.getProvince(getArmyPosition(i)).getArmySize(); j++) {
/* 3756 */         if (getCivID() == (Game.getProvince(getArmyPosition(i)).getArmy(j)).civID && getArmyPositionKey(i).equals((Game.getProvince(getArmyPosition(i)).getArmy(j)).key) && 
/* 3757 */           (Game.getProvince(getArmyPosition(i)).getArmy(j)).armyGeneral != null) {
/* 3758 */           outGenerals++;
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 3764 */     return this.lGeneralsNotAssigned.size() + outGenerals;
/*      */   }
/*      */   
/*      */   public final int getGeneralsNotAssignedSize() {
/* 3768 */     return this.lGeneralsNotAssigned.size();
/*      */   }
/*      */   
/*      */   public final int getArmySize() {
/* 3772 */     int out = 0;
/*      */     
/* 3774 */     for (int i = 0; i < this.iArmyPositionSize; i++) {
/* 3775 */       for (int j = 0; j < Game.getProvince(getArmyPosition(i)).getArmySize(); j++) {
/* 3776 */         if (getCivID() == (Game.getProvince(getArmyPosition(i)).getArmy(j)).civID && getArmyPositionKey(i).equals((Game.getProvince(getArmyPosition(i)).getArmy(j)).key)) {
/* 3777 */           out += (Game.getProvince(getArmyPosition(i)).getArmy(j)).iArmy;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 3782 */     return out;
/*      */   }
/*      */   
/*      */   public final int getArmyRegimentSize() {
/* 3786 */     return this.iRegiments;
/*      */   }
/*      */   
/*      */   public final int updateArmyRegimentSize() {
/* 3790 */     this.iRegiments = 0;
/*      */     
/* 3792 */     for (int i = 0; i < this.iArmyPositionSize; i++) {
/* 3793 */       Province province = Game.getProvince(getArmyPosition(i));
/*      */       
/* 3795 */       for (int j = 0; j < province.getArmySize(); j++) {
/* 3796 */         ArmyDivision army = province.getArmy(j);
/*      */         
/* 3798 */         if (getCivID() == army.civID && getArmyPositionKey(i).equals(army.key)) {
/* 3799 */           this.iRegiments += army.iArmyRegimentSize;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 3804 */     return this.iRegiments;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateBuildingLimit() {
/* 3810 */     for (int o = 0; o < getNumOfProvinces(); o++) {
/* 3811 */       Game.getProvince(getProvinceID(o)).updateBuildingLimit();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void updateInfrastructureMax() {
/* 3816 */     for (int o = 0; o < getNumOfProvinces(); o++) {
/* 3817 */       Game.getProvince(getProvinceID(o)).updateInfrastructureMax();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addNukeProduction() {
/* 3824 */     if (getNuclearReactorLevel() < GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE) {
/* 3825 */       return false;
/*      */     }
/*      */     
/* 3828 */     if (this.fGold < Game.getAtomicBombCost(getCivID())) {
/* 3829 */       return false;
/*      */     }
/*      */     
/* 3832 */     (Game.getCiv(getCivID())).fGold -= Game.getAtomicBombCost(getCivID());
/*      */     
/* 3834 */     int investTime = Game.getAtomicBombProductionTime(getCivID());
/* 3835 */     this.nukesDaysLeft.add(new ProvinceInvest(investTime, investTime));
/* 3836 */     this.iNukesSize = this.nukesDaysLeft.size();
/*      */     
/* 3838 */     Game.gameThreadTurns.addCivsNukes(getCivID());
/*      */     
/* 3840 */     return true;
/*      */   }
/*      */   
/*      */   public void addNukeProduction_Load(int daysLeft, int investTime) {
/* 3844 */     this.nukesDaysLeft.add(new ProvinceInvest(daysLeft, investTime));
/* 3845 */     this.iNukesSize = this.nukesDaysLeft.size();
/*      */     
/* 3847 */     Game.gameThreadTurns.addCivsNukes(getCivID());
/*      */   }
/*      */   
/*      */   public void updateNukeProduction(int turns) {
/* 3851 */     if (this.iNukesSize > 0) {
/* 3852 */       ((ProvinceInvest)this.nukesDaysLeft.get(0)).daysLeft -= turns;
/*      */       
/* 3854 */       if (((ProvinceInvest)this.nukesDaysLeft.get(0)).daysLeft <= 0) {
/* 3855 */         this.nukesDaysLeft.remove(0);
/* 3856 */         this.iNukesSize = this.nukesDaysLeft.size();
/*      */         
/* 3858 */         setNukes(getNukes() + 1);
/*      */         
/* 3860 */         if (getCivID() == Game.player.iCivID) {
/* 3861 */           InGame_Info.iCivID = Game.player.iCivID;
/* 3862 */           InGame_Info.iCivID2 = 0;
/*      */           
/* 3864 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("AnAtomicBombHasBeenBuilt"), Game.lang.get("AtomicBombs") + ": " + getNukes());
/* 3865 */           InGame_Info.imgID = Images.infoAtomic;
/*      */         } 
/*      */         
/* 3868 */         if (this.iNukesSize == 0) {
/* 3869 */           Game.gameThreadTurns.removeCivsNukes(getCivID());
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setManpower(double nManpower) {
/* 3876 */     this.fManpower = Math.max(0.0D, Math.min(Math.max(this.fManpowerMax, this.fManpower), nManpower));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean haveAdvantage(int iAdvantageID, int iLevel) {
/* 3882 */     for (int i = 0; i < this.iAdvantagesSize; i++) {
/* 3883 */       if (((CivilizationLegacy)this.lAdvantages.get(i)).id == iAdvantageID) {
/* 3884 */         return (((CivilizationLegacy)this.lAdvantages.get(i)).lvl >= iLevel);
/*      */       }
/*      */     } 
/*      */     
/* 3888 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean haveAdvantageMaxLvl(int iAdvantageID) {
/* 3893 */     for (int i = 0; i < this.iAdvantagesSize; i++) {
/* 3894 */       if (((CivilizationLegacy)this.lAdvantages.get(i)).id == iAdvantageID) {
/* 3895 */         return (((CivilizationLegacy)this.lAdvantages.get(i)).lvl >= ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(iAdvantageID)).ImageID.length - 1);
/*      */       }
/*      */     } 
/*      */     
/* 3899 */     return false;
/*      */   }
/*      */   
/*      */   public final int getAdvantageLvl(int iAdvantageID) {
/* 3903 */     for (int i = 0; i < this.iAdvantagesSize; i++) {
/* 3904 */       if (((CivilizationLegacy)this.lAdvantages.get(i)).id == iAdvantageID) {
/* 3905 */         return ((CivilizationLegacy)this.lAdvantages.get(i)).lvl;
/*      */       }
/*      */     } 
/*      */     
/* 3909 */     return -1;
/*      */   }
/*      */   
/*      */   public final boolean canUnlockAdvantage(int iAdvantageID, int iLevel) {
/* 3913 */     if (iLevel == 0) {
/* 3914 */       return true;
/*      */     }
/*      */     
/* 3917 */     for (int i = 0; i < this.iAdvantagesSize; i++) {
/* 3918 */       if (((CivilizationLegacy)this.lAdvantages.get(i)).id == iAdvantageID) {
/* 3919 */         return (((CivilizationLegacy)this.lAdvantages.get(i)).lvl + 1 >= iLevel);
/*      */       }
/*      */     } 
/*      */     
/* 3923 */     return false;
/*      */   }
/*      */   
/*      */   public final void addAdvantage(int iAdvantageID, int iLevel) {
/* 3927 */     if (!haveAdvantage(iAdvantageID, iLevel)) {
/* 3928 */       if (iLevel == 0) {
/* 3929 */         this.lAdvantages.add(new CivilizationLegacy(iAdvantageID, iLevel));
/* 3930 */         this.iAdvantagesSize = this.lAdvantages.size();
/*      */       }
/*      */       else {
/*      */         
/* 3934 */         for (int i = 0; i < this.iAdvantagesSize; i++) {
/* 3935 */           if (((CivilizationLegacy)this.lAdvantages.get(i)).id == iAdvantageID && 
/* 3936 */             ((CivilizationLegacy)this.lAdvantages.get(i)).lvl + 1 >= iLevel) {
/* 3937 */             ((CivilizationLegacy)this.lAdvantages.get(i)).lvl = iLevel;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateTotalProvincesValue() {
/* 3948 */     this.fTotalProvincesValue = 0.0F;
/*      */     
/* 3950 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 3951 */       this.fTotalProvincesValue += (Game.getProvince(getProvinceID(i))).fProvinceValue;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addCivilizationBonus_Temporary(CivilizationBonuses nBonus) {
/*      */     try {
/* 3959 */       updateCivilizationBonuses_Temporary(nBonus, 1.0F);
/* 3960 */     } catch (Exception ex) {
/* 3961 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3964 */     this.civBonusesTemporary.add(nBonus);
/* 3965 */     this.iCivBonusesTemporarySize = this.civBonusesTemporary.size();
/*      */   }
/*      */   
/*      */   public final void updateCivilizationBonuses_Temporary() {
/*      */     try {
/* 3970 */       for (int i = this.iCivBonusesTemporarySize - 1; i >= 0; i--) {
/* 3971 */         if (((CivilizationBonuses)this.civBonusesTemporary.get(i)).TempTurnID <= Game_Calendar.TURN_ID) {
/*      */           try {
/* 3973 */             updateCivilizationBonuses_Temporary(this.civBonusesTemporary.get(i), -1.0F);
/* 3974 */           } catch (Exception ex) {
/* 3975 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */           
/* 3978 */           this.civBonusesTemporary.remove(i);
/* 3979 */           this.iCivBonusesTemporarySize = this.civBonusesTemporary.size();
/*      */         } 
/*      */       } 
/* 3982 */     } catch (Exception ex) {
/* 3983 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateCivilizationBonuses_Temporary(CivilizationBonuses nBonus, float mod) {
/* 3988 */     if (nBonus.MonthlyIncome != 0.0F) {
/* 3989 */       this.civBonuses.MonthlyIncome += nBonus.MonthlyIncome * mod;
/*      */     }
/*      */     
/* 3992 */     if (nBonus.TaxEfficiency != 0.0F) {
/* 3993 */       this.civBonuses.TaxEfficiency += nBonus.TaxEfficiency * mod;
/*      */     }
/*      */     
/* 3996 */     if (nBonus.IncomeProduction != 0.0F) {
/* 3997 */       this.civBonuses.IncomeProduction += nBonus.IncomeProduction * mod;
/* 3998 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/*      */     
/* 4001 */     if (nBonus.IncomeTaxation != 0.0F) {
/* 4002 */       this.civBonuses.IncomeTaxation += nBonus.IncomeTaxation * mod;
/* 4003 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/*      */     
/* 4006 */     if (nBonus.IncomeEconomy != 0.0F) {
/* 4007 */       this.civBonuses.IncomeEconomy += nBonus.IncomeEconomy * mod;
/* 4008 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/*      */     
/* 4011 */     if (nBonus.ProductionEfficiency != 0.0F) {
/* 4012 */       this.civBonuses.ProductionEfficiency += nBonus.ProductionEfficiency * mod;
/*      */     }
/*      */     
/* 4015 */     if (nBonus.MaintenanceCost != 0.0F) {
/* 4016 */       this.civBonuses.MaintenanceCost += nBonus.MaintenanceCost * mod;
/* 4017 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/* 4019 */     if (nBonus.BuildingsMaintenanceCost != 0.0F) {
/* 4020 */       this.civBonuses.BuildingsMaintenanceCost += nBonus.BuildingsMaintenanceCost * mod;
/* 4021 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/* 4023 */     if (nBonus.ProvinceMaintenance != 0.0F) {
/* 4024 */       this.civBonuses.ProvinceMaintenance += nBonus.ProvinceMaintenance * mod;
/* 4025 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/* 4027 */     if (nBonus.GrowthRate != 0.0F) {
/* 4028 */       this.civBonuses.GrowthRate += nBonus.GrowthRate * mod;
/*      */       
/* 4030 */       Game.getCiv(getCivID()).updateResearchPerMonth();
/* 4031 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/*      */     
/* 4034 */     if (nBonus.MonthlyLegacy != 0.0F) {
/* 4035 */       this.civBonuses.MonthlyLegacy += nBonus.MonthlyLegacy * mod;
/*      */       
/* 4037 */       Game.gameThread.addCivUpdateLegacyPerMonth(getCivID());
/*      */     } 
/*      */     
/* 4040 */     if (nBonus.MonthlyLegacy_Percentage != 0.0F) {
/* 4041 */       this.civBonuses.MonthlyLegacy_Percentage += nBonus.MonthlyLegacy_Percentage * mod;
/*      */       
/* 4043 */       Game.gameThread.addCivUpdateLegacyPerMonth(getCivID());
/*      */     } 
/*      */     
/* 4046 */     if (nBonus.MaxManpower != 0.0F) {
/* 4047 */       this.civBonuses.MaxManpower += nBonus.MaxManpower * mod;
/*      */       
/* 4049 */       Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID());
/*      */     } 
/*      */     
/* 4052 */     if (nBonus.MaxManpower_Percentage != 0.0F) {
/* 4053 */       this.civBonuses.MaxManpower_Percentage += nBonus.MaxManpower_Percentage * mod;
/*      */       
/* 4055 */       Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID());
/*      */     } 
/*      */     
/* 4058 */     if (nBonus.ManpowerRecoverySpeed != 0.0F) {
/* 4059 */       this.civBonuses.ManpowerRecoverySpeed += nBonus.ManpowerRecoverySpeed * mod;
/*      */     }
/*      */     
/* 4062 */     if (nBonus.ReinforcementSpeed != 0.0F) {
/* 4063 */       this.civBonuses.ReinforcementSpeed += nBonus.ReinforcementSpeed * mod;
/*      */     }
/*      */     
/* 4066 */     if (nBonus.ArmyMoraleRecovery != 0.0F) {
/* 4067 */       this.civBonuses.ArmyMoraleRecovery += nBonus.ArmyMoraleRecovery * mod;
/*      */     }
/*      */     
/* 4070 */     if (nBonus.WarScoreCost != 0.0F) {
/* 4071 */       this.civBonuses.WarScoreCost += nBonus.WarScoreCost * mod;
/*      */     }
/*      */     
/* 4074 */     if (nBonus.ArmyMaintenance != 0.0F) {
/* 4075 */       this.civBonuses.ArmyMaintenance += nBonus.ArmyMaintenance * mod;
/*      */       
/* 4077 */       Game.gameThread.addCivUpdateArmyMaintenance(getCivID());
/*      */     } 
/*      */     
/* 4080 */     if (nBonus.RecruitmentTime != 0.0F) {
/* 4081 */       this.civBonuses.RecruitmentTime += nBonus.RecruitmentTime * mod;
/*      */     }
/*      */     
/* 4084 */     if (nBonus.RecruitArmyCost != 0.0F) {
/* 4085 */       this.civBonuses.RecruitArmyCost += nBonus.RecruitArmyCost * mod;
/*      */     }
/*      */     
/* 4088 */     if (nBonus.RecruitArmyFirstLineCost != 0.0F) {
/* 4089 */       this.civBonuses.RecruitArmyFirstLineCost += nBonus.RecruitArmyFirstLineCost * mod;
/*      */     }
/*      */     
/* 4092 */     if (nBonus.RecruitArmySecondLineCost != 0.0F) {
/* 4093 */       this.civBonuses.RecruitArmySecondLineCost += nBonus.RecruitArmySecondLineCost * mod;
/*      */     }
/*      */     
/* 4096 */     if (nBonus.ResearchPoints != 0.0F) {
/* 4097 */       this.civBonuses.ResearchPoints += nBonus.ResearchPoints * mod;
/*      */       
/* 4099 */       Game.gameThread.addCivUpdateResearchPerMonth(getCivID());
/* 4100 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/*      */     
/* 4103 */     if (nBonus.Research != 0.0F) {
/* 4104 */       this.civBonuses.Research += nBonus.Research * mod;
/*      */       
/* 4106 */       Game.gameThread.addCivUpdateResearchPerMonth(getCivID());
/* 4107 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/*      */     } 
/* 4109 */     if (nBonus.TechnologyCost != 0.0F) {
/* 4110 */       this.civBonuses.TechnologyCost += nBonus.TechnologyCost * mod;
/*      */     }
/*      */     
/* 4113 */     if (nBonus.ConstructionCost != 0.0F) {
/* 4114 */       this.civBonuses.ConstructionCost += nBonus.ConstructionCost * mod;
/*      */     }
/* 4116 */     if (nBonus.AdministrationBuildingsCost != 0.0F) {
/* 4117 */       this.civBonuses.AdministrationBuildingsCost += nBonus.AdministrationBuildingsCost * mod;
/*      */     }
/*      */ 
/*      */     
/* 4121 */     if (nBonus.EconomyBuildingsCost != 0.0F) {
/* 4122 */       this.civBonuses.EconomyBuildingsCost += nBonus.EconomyBuildingsCost * mod;
/*      */     }
/* 4124 */     if (nBonus.MilitaryBuildingsCost != 0.0F) {
/* 4125 */       this.civBonuses.MilitaryBuildingsCost += nBonus.MilitaryBuildingsCost * mod;
/*      */     }
/* 4127 */     if (nBonus.WonderConstructionCost != 0.0F) {
/* 4128 */       this.civBonuses.WonderConstructionCost += nBonus.WonderConstructionCost * mod;
/*      */     }
/*      */     
/* 4131 */     if (nBonus.ConstructionTime != 0.0F) {
/* 4132 */       this.civBonuses.ConstructionTime += nBonus.ConstructionTime * mod;
/*      */     }
/* 4134 */     if (nBonus.InvestInEconomyCost != 0.0F) {
/* 4135 */       this.civBonuses.InvestInEconomyCost += nBonus.InvestInEconomyCost * mod;
/*      */     }
/*      */     
/* 4138 */     if (nBonus.IncreaseTaxEfficiencyCost != 0.0F) {
/* 4139 */       this.civBonuses.IncreaseTaxEfficiencyCost += nBonus.IncreaseTaxEfficiencyCost * mod;
/*      */     }
/* 4141 */     if (nBonus.IncreaseGrowthRateCost != 0.0F) {
/* 4142 */       this.civBonuses.IncreaseGrowthRateCost += nBonus.IncreaseGrowthRateCost * mod;
/*      */     }
/*      */     
/* 4145 */     if (nBonus.DevelopInfrastructureCost != 0.0F) {
/* 4146 */       this.civBonuses.DevelopInfrastructureCost += nBonus.DevelopInfrastructureCost * mod;
/*      */     }
/* 4148 */     if (nBonus.IncreaseManpowerCost != 0.0F) {
/* 4149 */       this.civBonuses.IncreaseManpowerCost += nBonus.IncreaseManpowerCost * mod;
/*      */     }
/*      */     
/* 4152 */     if (nBonus.GeneralAttack != 0) {
/* 4153 */       this.civBonuses.GeneralAttack = (int)(this.civBonuses.GeneralAttack + nBonus.GeneralAttack * mod);
/*      */     }
/* 4155 */     if (nBonus.GeneralDefense != 0) {
/* 4156 */       this.civBonuses.GeneralDefense = (int)(this.civBonuses.GeneralDefense + nBonus.GeneralDefense * mod);
/*      */     }
/*      */     
/* 4159 */     if (nBonus.UnitsAttack != 0) {
/* 4160 */       this.civBonuses.UnitsAttack = (int)(this.civBonuses.UnitsAttack + nBonus.UnitsAttack * mod);
/*      */     }
/* 4162 */     if (nBonus.UnitsDefense != 0) {
/* 4163 */       this.civBonuses.UnitsDefense = (int)(this.civBonuses.UnitsDefense + nBonus.UnitsDefense * mod);
/*      */     }
/*      */     
/* 4166 */     if (nBonus.AdvisorCost != 0.0F) {
/* 4167 */       this.civBonuses.AdvisorCost += nBonus.AdvisorCost * mod;
/*      */     }
/*      */     
/* 4170 */     if (nBonus.GeneralCost != 0.0F) {
/* 4171 */       this.civBonuses.GeneralCost += nBonus.GeneralCost * mod;
/*      */     }
/*      */     
/* 4174 */     if (nBonus.MaxMorale != 0.0F) {
/* 4175 */       this.civBonuses.MaxMorale += nBonus.MaxMorale * mod;
/*      */     }
/*      */     
/* 4178 */     if (nBonus.DiseaseDeathRate != 0.0F) {
/* 4179 */       this.civBonuses.DiseaseDeathRate += nBonus.DiseaseDeathRate * mod;
/*      */     }
/*      */     
/* 4182 */     if (nBonus.AllCharactersLifeExpectancy != 0) {
/* 4183 */       this.civBonuses.AllCharactersLifeExpectancy = (int)(this.civBonuses.AllCharactersLifeExpectancy + nBonus.AllCharactersLifeExpectancy * mod);
/*      */     }
/*      */     
/* 4186 */     if (nBonus.BattleWidth != 0) {
/* 4187 */       this.civBonuses.BattleWidth = (int)(this.civBonuses.BattleWidth + nBonus.BattleWidth * mod);
/*      */     }
/*      */     
/* 4190 */     if (nBonus.Discipline != 0.0F) {
/* 4191 */       this.civBonuses.Discipline += nBonus.Discipline * mod;
/*      */     }
/*      */     
/* 4194 */     if (nBonus.ManpowerRecoveryFromADisbandedArmy != 0.0F) {
/* 4195 */       this.civBonuses.ManpowerRecoveryFromADisbandedArmy += nBonus.ManpowerRecoveryFromADisbandedArmy * mod;
/*      */     }
/*      */     
/* 4198 */     if (nBonus.MaxInfrastructure != 0) {
/* 4199 */       this.civBonuses.MaxInfrastructure = (int)(this.civBonuses.MaxInfrastructure + nBonus.MaxInfrastructure * mod);
/*      */       
/* 4201 */       for (int o = 0; o < Game.getCiv(getCivID()).getNumOfProvinces(); o++) {
/* 4202 */         Game.getProvince(Game.getCiv(getCivID()).getProvinceID(o)).updateInfrastructureMax();
/*      */       }
/*      */     } 
/*      */     
/* 4206 */     if (nBonus.ArmyMovementSpeed != 0.0F) {
/* 4207 */       this.civBonuses.ArmyMovementSpeed += nBonus.ArmyMovementSpeed * mod;
/*      */     }
/* 4209 */     if (nBonus.SiegeEffectiveness != 0.0F) {
/* 4210 */       this.civBonuses.SiegeEffectiveness += nBonus.SiegeEffectiveness * mod;
/*      */     }
/*      */ 
/*      */     
/* 4214 */     if (nBonus.ImproveRelationsModifier != 0.0F) {
/* 4215 */       this.civBonuses.ImproveRelationsModifier += nBonus.ImproveRelationsModifier * mod;
/*      */     }
/* 4217 */     if (nBonus.IncomeFromVassals != 0.0F) {
/* 4218 */       this.civBonuses.IncomeFromVassals += nBonus.IncomeFromVassals * mod;
/*      */       
/* 4220 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iCivID);
/*      */     } 
/* 4222 */     if (nBonus.LoanInterest != 0.0F) {
/* 4223 */       this.civBonuses.LoanInterest += nBonus.LoanInterest * mod;
/*      */     }
/*      */     
/* 4226 */     if (nBonus.DiplomacyPoints != 0.0F) {
/* 4227 */       this.civBonuses.DiplomacyPoints += nBonus.DiplomacyPoints * mod;
/* 4228 */       Game.getCiv(getCivID()).updateDiplomacyPerMonth();
/*      */     } 
/*      */     
/* 4231 */     if (nBonus.AggressiveExpansion != 0.0F) {
/* 4232 */       this.civBonuses.AggressiveExpansion += nBonus.AggressiveExpansion * mod;
/*      */     }
/*      */     
/* 4235 */     if (nBonus.RevolutionaryRisk != 0.0F) {
/* 4236 */       this.civBonuses.RevolutionaryRisk += nBonus.RevolutionaryRisk * mod;
/*      */     }
/* 4238 */     if (nBonus.Devastation != 0.0F) {
/* 4239 */       this.civBonuses.Devastation += nBonus.Devastation * mod;
/*      */     }
/*      */     
/* 4242 */     if (nBonus.CoreCost != 0.0F) {
/* 4243 */       this.civBonuses.CoreCost += nBonus.CoreCost * mod;
/*      */     }
/*      */     
/* 4246 */     if (nBonus.ReligionCost != 0.0F) {
/* 4247 */       this.civBonuses.ReligionCost += nBonus.ReligionCost * mod;
/*      */     }
/*      */     
/* 4250 */     if (nBonus.AdvisorMaxLevel != 0) {
/* 4251 */       this.civBonuses.AdvisorMaxLevel = (int)(this.civBonuses.AdvisorMaxLevel + nBonus.AdvisorMaxLevel * mod);
/*      */     }
/*      */     
/* 4254 */     if (nBonus.MaximumAmountOfGold != 0.0F) {
/* 4255 */       this.civBonuses.MaximumAmountOfGold += nBonus.MaximumAmountOfGold * mod;
/*      */     }
/*      */     
/* 4258 */     if (nBonus.MaximumAmountOfGold_Percentage != 0.0F) {
/* 4259 */       this.civBonuses.MaximumAmountOfGold_Percentage += nBonus.MaximumAmountOfGold_Percentage * mod;
/*      */     }
/*      */     
/* 4262 */     if (nBonus.Corruption != 0.0F) {
/* 4263 */       this.civBonuses.Corruption += nBonus.Corruption * mod;
/* 4264 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iCivID);
/*      */     } 
/*      */     
/* 4267 */     if (nBonus.Inflation != 0.0F) {
/* 4268 */       this.civBonuses.Inflation += nBonus.Inflation * mod;
/* 4269 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iCivID);
/*      */     } 
/*      */     
/* 4272 */     if (nBonus.RegimentsLimit != 0) {
/* 4273 */       this.civBonuses.RegimentsLimit = (int)(this.civBonuses.RegimentsLimit + nBonus.RegimentsLimit * mod);
/* 4274 */       updateRegimentsLimit();
/*      */     } 
/*      */     
/* 4277 */     Game.getCiv(getCivID()).updateProvincesIncomeAndExpenses();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addGoodsProduced(int iResourceID, int value) {
/*      */     try {
/* 4284 */       this.goodsProduced.set(iResourceID, Integer.valueOf(((Integer)this.goodsProduced.get(iResourceID)).intValue() + value));
/*      */       return;
/* 4286 */     } catch (Exception ex) {
/* 4287 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/* 4290 */       initGoodsProduced();
/*      */       return;
/*      */     } 
/*      */   } public final int getGoodsProduced(int iResourceID) {
/*      */     try {
/* 4295 */       return ((Integer)this.goodsProduced.get(iResourceID)).intValue();
/* 4296 */     } catch (Exception ex) {
/* 4297 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/* 4300 */       initGoodsProduced();
/*      */       
/* 4302 */       return 0;
/*      */     } 
/*      */   }
/*      */   public final void initGoodsProduced() {
/* 4306 */     this.goodsProduced.clear();
/*      */     
/* 4308 */     for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 4309 */       this.goodsProduced.add(Integer.valueOf(0));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void resetGoodsProduced() {
/*      */     try {
/* 4315 */       for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 4316 */         this.goodsProduced.set(i, Integer.valueOf(0));
/*      */       }
/* 4318 */     } catch (Exception ex) {
/* 4319 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildLaws() {
/* 4326 */     this.laws.clear();
/*      */     
/* 4328 */     for (int i = 0; i < LawsManager.iLawsSize; i++) {
/* 4329 */       this.laws.add(Integer.valueOf(0));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void adoptReform(int lawID, int lawID2) {
/*      */     try {
/* 4335 */       this.laws.set(lawID, Integer.valueOf(lawID2));
/*      */       return;
/* 4337 */     } catch (Exception ex) {
/* 4338 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/* 4341 */       buildLaws();
/*      */       return;
/*      */     } 
/*      */   } public final void initMaxLaws() {
/*      */     try {
/* 4346 */       for (int i = 0; i < LawsManager.iLawsSize; i++) {
/* 4347 */         for (int j = ((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID.length - 1; j > 0; ) {
/* 4348 */           if (!getTechResearched(((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID[j]) || (
/* 4349 */             ((LawsManager.Law)LawsManager.laws.get(i)).RequiredGovernmentID != null && 
/* 4350 */             ((LawsManager.Law)LawsManager.laws.get(i)).RequiredGovernmentID[j] >= 0 && ((LawsManager.Law)LawsManager.laws.get(i)).RequiredGovernmentID[j] != getIdeologyID())) {
/*      */             j--;
/*      */             
/*      */             continue;
/*      */           } 
/* 4355 */           LawsManager.updateCivBonuses(i, ((Integer)this.laws.get(i)).intValue(), this.iCivID, -1.0F);
/* 4356 */           this.laws.set(i, Integer.valueOf(j));
/* 4357 */           LawsManager.updateCivBonuses(i, j, this.iCivID, 1.0F);
/*      */         }
/*      */       
/*      */       }
/*      */     
/* 4362 */     } catch (Exception ex) {
/* 4363 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addColonizationProvince(int iProvinceID) {
/*      */     try {
/* 4371 */       for (int i = this.iColonizationProvinceSize - 1; i >= 0; i--) {
/* 4372 */         if (((Integer)this.colonizationProvince.get(i)).intValue() == iProvinceID) {
/*      */           return;
/*      */         }
/*      */       } 
/* 4376 */     } catch (Exception ex) {
/* 4377 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 4380 */     this.colonizationProvince.add(Integer.valueOf(iProvinceID));
/* 4381 */     this.iColonizationProvinceSize = this.colonizationProvince.size();
/*      */   }
/*      */   
/*      */   public final void removeColonizationProvince(int iProvinceID) {
/*      */     try {
/* 4386 */       for (int i = this.iColonizationProvinceSize - 1; i >= 0; i--) {
/* 4387 */         if (((Integer)this.colonizationProvince.get(i)).intValue() == iProvinceID) {
/* 4388 */           this.colonizationProvince.remove(i);
/* 4389 */           this.iColonizationProvinceSize = this.colonizationProvince.size();
/*      */           return;
/*      */         } 
/*      */       } 
/* 4393 */     } catch (Exception ex) {
/* 4394 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildColonizationProvince() {
/* 4399 */     this.colonizationProvince.clear();
/*      */     
/*      */     try {
/* 4402 */       for (int i = 0; i < getNumOfProvinces(); i++) {
/* 4403 */         if (Game.getProvinceData9(getProvinceID(i)).getColonizationStartedTurnID() >= 0) {
/* 4404 */           if (ColonizationManager.getSettlementEstablishmentProgress(getProvinceID(i)) >= 0.99F) {
/* 4405 */             Game.getProvince(getProvinceID(i)).resetColonizationData();
/*      */           
/*      */           }
/* 4408 */           else if (!this.colonizationProvince.contains(Integer.valueOf(getProvinceID(i)))) {
/* 4409 */             this.colonizationProvince.add(Integer.valueOf(getProvinceID(i)));
/*      */           }
/*      */         
/*      */         }
/*      */       } 
/* 4414 */     } catch (Exception ex) {
/* 4415 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 4418 */     this.iColonizationProvinceSize = this.colonizationProvince.size();
/*      */   }
/*      */   
/*      */   public final void clearColonizationProvince() {
/* 4422 */     this.colonizationProvince.clear();
/* 4423 */     this.iColonizationProvinceSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateColonizationProvince() {
/*      */     try {
/* 4430 */       for (int i = this.iColonizationProvinceSize - 1; i >= 0; i--) {
/* 4431 */         if (ColonizationManager.getSettlementEstablishmentProgress(((Integer)this.colonizationProvince.get(i)).intValue()) >= 0.99F) {
/* 4432 */           if (getCivID() == Game.player.iCivID) {
/* 4433 */             Game.player.addNotification(new Notification(Notification.Notification_Type.SETTLEMENT_ESTABLISHED, Game.lang.get("SettlementEstablished") + ": " + Game.getProvince(((Integer)this.colonizationProvince.get(i)).intValue()).getProvinceName(), Images.population, Game_Calendar.TURN_ID, Notification.Notification_BG.GREEN, ((Integer)this.colonizationProvince
/* 4434 */                   .get(i)).intValue()));
/*      */           }
/*      */           
/* 4437 */           expandColony(((Integer)this.colonizationProvince.get(i)).intValue());
/*      */           
/* 4439 */           Game.getProvince(((Integer)this.colonizationProvince.get(i)).intValue()).resetColonizationData();
/*      */           
/* 4441 */           this.colonizationProvince.remove(i);
/* 4442 */           this.iColonizationProvinceSize = this.colonizationProvince.size();
/*      */         }
/*      */       
/*      */       } 
/* 4446 */     } catch (Exception ex) {
/* 4447 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void expandColony(int provinceID) {
/* 4452 */     if (Game.oR.nextInt(100) < GameValues.colonization.AUTO_EXPAND_CHANCE) {
/* 4453 */       List<Integer> possibleExpand = new ArrayList<>();
/*      */       
/* 4455 */       for (int i = 0; i < Game.getProvince(provinceID).getNeighboringProvincesSize(); i++) {
/* 4456 */         if (Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getWasteland() < 0 && Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getCivID() == 0 && !Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getSeaProvince()) {
/* 4457 */           possibleExpand.add(Integer.valueOf(Game.getProvince(provinceID).getNeighboringProvinces(i)));
/*      */         }
/*      */       } 
/*      */       
/* 4461 */       if (possibleExpand.size() > 0) {
/* 4462 */         List<Integer> possibleScore = new ArrayList<>();
/* 4463 */         int bestID = 0;
/*      */         int j;
/* 4465 */         for (j = 0; j < possibleExpand.size(); j++) {
/* 4466 */           int score = 0;
/* 4467 */           boolean isLastNeutral = true;
/*      */           
/* 4469 */           for (int k = 0; k < Game.getProvince(((Integer)possibleExpand.get(j)).intValue()).getNeighboringProvincesSize(); k++) {
/* 4470 */             if (Game.getProvince(Game.getProvince(((Integer)possibleExpand.get(j)).intValue()).getNeighboringProvinces(k)).getCivID() == Game.getProvince(provinceID).getCivID()) {
/* 4471 */               score += 10;
/*      */             }
/* 4473 */             else if (Game.getProvince(Game.getProvince(((Integer)possibleExpand.get(j)).intValue()).getNeighboringProvinces(k)).getCivID() == 0) {
/* 4474 */               isLastNeutral = false;
/*      */             } 
/*      */           } 
/*      */           
/* 4478 */           if (isLastNeutral) {
/* 4479 */             score += 500;
/*      */           }
/*      */           
/* 4482 */           possibleScore.add(Integer.valueOf(score));
/*      */         } 
/*      */         
/* 4485 */         for (j = 1; j < possibleExpand.size(); j++) {
/* 4486 */           if (((Integer)possibleScore.get(bestID)).intValue() < ((Integer)possibleScore.get(j)).intValue()) {
/* 4487 */             bestID = j;
/*      */           }
/*      */         } 
/*      */         
/* 4491 */         if (ColonizationManager.establishSettlement(Game.getProvince(provinceID).getCivID(), ((Integer)possibleExpand.get(bestID)).intValue(), GameValues.colonization.AUTO_EXPAND_POPULATION) && 
/* 4492 */           Game.getProvince(provinceID).getCivID() == Game.player.iCivID) {
/* 4493 */           InGame_Info.iCivID = Game.player.iCivID;
/* 4494 */           InGame_Info.iCivID2 = 0;
/*      */           
/* 4496 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("SettlementEstablished") + ": " + Game.getProvince(((Integer)possibleExpand.get(bestID)).intValue()).getProvinceName(), Game.lang.get("Population") + ": " + CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)possibleExpand.get(bestID)).intValue()).getPopulationTotal()));
/* 4497 */           InGame_Info.imgID = Images.infoCrown;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 4502 */         possibleScore.clear();
/*      */       } 
/*      */       
/* 4505 */       possibleExpand.clear();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void clearTagsCanForm() {
/* 4512 */     this.sTagsCanForm.clear();
/*      */   }
/*      */   
/*      */   public final void addTagsCanForm(String nTag) {
/* 4516 */     for (int i = 0; i < this.sTagsCanForm.size(); i++) {
/* 4517 */       if (((String)this.sTagsCanForm.get(i)).equals(nTag)) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/* 4522 */     this.sTagsCanForm.add(nTag);
/*      */   }
/*      */   
/*      */   public final void removeTagsCanForm(int i) {
/* 4526 */     this.sTagsCanForm.remove(i);
/*      */   }
/*      */   
/*      */   public final void removeTagsCanForm(String nTag) {
/* 4530 */     for (int i = 0; i < this.sTagsCanForm.size(); i++) {
/* 4531 */       if (((String)this.sTagsCanForm.get(i)).equals(nTag)) {
/* 4532 */         this.sTagsCanForm.remove(i);
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getLegacyPerMonth() {
/* 4541 */     return this.fLegacyPerMonth * (1.0F + getWarWeariness() * GameValues.warWeariness.WW_LEGACY_PER_POINT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setBattleTacticsID(int nBattleTactics) {
/* 4547 */     setBattleTacticsID(nBattleTactics, false);
/*      */   }
/*      */   
/*      */   public final void setBattleTacticsID(int nBattleTactics, boolean fromMulti) {
/* 4551 */     int newValue = Math.max(0, Math.min(GameValues.battleTactics.BATTLE_TACTICS.length - 1, nBattleTactics));
/*      */     
/* 4553 */     if (this.civData4.b != newValue) {
/* 4554 */       this.civData4.b = newValue;
/*      */       
/* 4556 */       if (!fromMulti && (
/* 4557 */         SteamMultiManager.isHost() || getCivID() == Game.player.iCivID)) {
/* 4558 */         M_BattleTactics.serializeCommand(getCivID(), newValue);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateArmyImgID() {
/* 4567 */     if (getCivID() == Game.player.iCivID) {
/* 4568 */       updateArmyImgID_Player();
/* 4569 */       this.isPlayerAlly = true;
/*      */     }
/* 4571 */     else if (DiplomacyManager.isAtWar(Game.player.iCivID, getCivID())) {
/* 4572 */       this.iArmyImgID = Images.armyEnemy;
/* 4573 */       this.isPlayerAlly = false;
/*      */     }
/* 4575 */     else if (DiplomacyManager.isAlly(Game.player.iCivID, getCivID())) {
/* 4576 */       this.iArmyImgID = Images.armyAlly;
/* 4577 */       this.isPlayerAlly = true;
/*      */     } else {
/*      */       
/* 4580 */       this.iArmyImgID = Images.army;
/* 4581 */       this.isPlayerAlly = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateArmyImgID_Player() {
/* 4586 */     switch (Game.player.playerData.armyImgID) {
/*      */       case 0:
/* 4588 */         this.iArmyImgID = Images.armyPlayer0;
/*      */         return;
/*      */       
/*      */       case 1:
/* 4592 */         this.iArmyImgID = Images.armyPlayer1;
/*      */         return;
/*      */       
/*      */       case 2:
/* 4596 */         this.iArmyImgID = Images.armyPlayer2;
/*      */         return;
/*      */       
/*      */       case 3:
/* 4600 */         this.iArmyImgID = Images.armyPlayer3;
/*      */         return;
/*      */       
/*      */       case 4:
/* 4604 */         this.iArmyImgID = Images.armyPlayer4;
/*      */         return;
/*      */       
/*      */       case 5:
/* 4608 */         this.iArmyImgID = Images.armyPlayer5;
/*      */         return;
/*      */       
/*      */       case 6:
/* 4612 */         this.iArmyImgID = Images.armyPlayer6;
/*      */         return;
/*      */       
/*      */       case 7:
/* 4616 */         this.iArmyImgID = Images.armyPlayer7;
/*      */         return;
/*      */       
/*      */       case 8:
/* 4620 */         this.iArmyImgID = Images.armyPlayer8;
/*      */         return;
/*      */       
/*      */       case 9:
/* 4624 */         this.iArmyImgID = Images.armyPlayer9;
/*      */         return;
/*      */       
/*      */       case 10:
/* 4628 */         this.iArmyImgID = Images.armyPlayer10;
/*      */         return;
/*      */       
/*      */       case 11:
/* 4632 */         this.iArmyImgID = Images.armyPlayer11;
/*      */         return;
/*      */       
/*      */       case 12:
/* 4636 */         this.iArmyImgID = Images.armyPlayer12;
/*      */         return;
/*      */       
/*      */       case 13:
/* 4640 */         this.iArmyImgID = Images.armyPlayer13;
/*      */         return;
/*      */       
/*      */       case 14:
/* 4644 */         this.iArmyImgID = Images.armyPlayer14;
/*      */         return;
/*      */     } 
/*      */     
/* 4648 */     this.iArmyImgID = Images.armyPlayer0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateProsperity_AverageEconomy() {
/* 4657 */     long popTotal = getPopulationTotal();
/*      */     
/* 4659 */     float out = 0.0F;
/*      */     
/* 4661 */     for (int i = getNumOfProvinces() - 1; i >= 0; i--) {
/* 4662 */       out += Game.getProvince(getProvinceID(i)).getEconomyWithBonuses() * Game.getProvince(getProvinceID(i)).getPopulationTotal() / (float)popTotal;
/*      */     }
/*      */     
/* 4665 */     this.fProsperity_AverageEconomy = out;
/*      */   }
/*      */   
/*      */   public final void addInAllianceSpecial(int nAllianceID) {
/* 4669 */     if (!this.inAlliance.contains(Integer.valueOf(nAllianceID))) {
/* 4670 */       this.inAlliance.add(Integer.valueOf(nAllianceID));
/* 4671 */       this.inAllianceSize = this.inAlliance.size();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean areInAllianceSpecial(int civID) {
/* 4677 */     for (int i = 0; i < (Game.getCiv(civID)).inAllianceSize; i++) {
/* 4678 */       if (this.inAlliance.contains((Game.getCiv(civID)).inAlliance.get(i))) {
/* 4679 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 4683 */     return false;
/*      */   }
/*      */   
/*      */   public final void removeInAllianceSpecial(int nAllianceID) {
/* 4687 */     for (int i = 0; i < this.inAllianceSize; i++) {
/* 4688 */       if (((Integer)this.inAlliance.get(i)).intValue() == nAllianceID) {
/* 4689 */         this.inAlliance.remove(i);
/* 4690 */         this.inAllianceSize = this.inAlliance.size();
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addAggressiveExpansion(float fValue) {
/* 4699 */     setAggressiveExpansion(Math.min(GameValues.aggressiveExpansion.AE_MAX_VALUE, getAggressiveExpansion() + fValue * Math.max(0.0F, 1.0F + this.civBonuses.AggressiveExpansion / 100.0F)));
/*      */   }
/*      */   
/*      */   public final void decayAggressiveExpansion() {
/* 4703 */     setAggressiveExpansion(Math.max(0.0F, getAggressiveExpansion() - GameValues.aggressiveExpansion.AE_DECAY_PER_TICK));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateWarWeariness(float fValue) {
/* 4709 */     setWarWeariness(Math.max(0.0F, Math.min(GameValues.warWeariness.WAR_WEARINESS_MAX, getWarWeariness() + fValue)));
/*      */   }
/*      */   
/*      */   public final boolean reduceWarWeariness() {
/* 4713 */     if (this.fGold < GameValues.warWeariness.WW_REDUCE_COST_GOLD) {
/* 4714 */       return false;
/*      */     }
/*      */     
/* 4717 */     if (this.fLegacy < GameValues.warWeariness.WW_REDUCE_COST_LEGACY) {
/* 4718 */       return false;
/*      */     }
/*      */     
/* 4721 */     if (getWarWeariness() <= 0.005D) {
/* 4722 */       return false;
/*      */     }
/*      */     
/* 4725 */     updateWarWeariness(GameValues.warWeariness.WW_REDUCE);
/*      */     
/* 4727 */     addGold(GameValues.warWeariness.WW_REDUCE_COST_GOLD);
/* 4728 */     addLegacy(GameValues.warWeariness.WW_REDUCE_COST_LEGACY);
/*      */     
/* 4730 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void removeAllArmies() {
/* 4736 */     for (int i = this.iArmyPositionSize - 1; i >= 0; i--) {
/* 4737 */       Game.getProvince(((ArmyPosition)this.armyPosition.get(i)).provinceID).removeArmyCivID(getCivID());
/*      */     }
/*      */     
/* 4740 */     this.armyPosition.clear();
/* 4741 */     this.iArmyPositionSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateCivStability() {
/* 4747 */     if (getNumOfProvinces() > 0) {
/* 4748 */       float score = 0.0F;
/* 4749 */       int numOfProvinces = 0;
/*      */       
/* 4751 */       for (int i = 0; i < getNumOfProvinces(); i++) {
/* 4752 */         if (!(Game.getProvince(getProvinceID(i))).haveACore) {
/* 4753 */           score += GameValues.civStability.CS_SCORE_NON_CORE;
/*      */           
/* 4755 */           numOfProvinces++;
/*      */         } 
/*      */         
/* 4758 */         if (Game.getProvince(getProvinceID(i)).getReligion() != getReligionID()) {
/* 4759 */           score += GameValues.civStability.CS_SCORE_DIFFERENT_RELIGION;
/*      */           
/* 4761 */           if ((Game.getProvince(getProvinceID(i))).haveACore) {
/* 4762 */             numOfProvinces++;
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 4767 */       this.civStability_LostFrom100 = Math.min(GameValues.civStability.CS_MAX_VALUE, Math.min(GameValues.civStability.CS_SCORE_MAX_PER_PROVINCE * numOfProvinces, score / getNumOfProvinces()));
/*      */     } else {
/*      */       
/* 4770 */       this.civStability_LostFrom100 = 0.0F;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final int civStability_NumOfProvinces() {
/* 4775 */     int score = 0;
/*      */     
/* 4777 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 4778 */       if (!(Game.getProvince(getProvinceID(i))).haveACore) {
/* 4779 */         score++;
/*      */       }
/* 4781 */       else if (Game.getProvince(getProvinceID(i)).getReligion() != getReligionID()) {
/* 4782 */         score++;
/*      */       } 
/*      */     } 
/*      */     
/* 4786 */     return score;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addInBattles(String key) {
/* 4792 */     if (!this.inBattles.contains(key)) {
/* 4793 */       this.inBattles.add(key);
/*      */       
/* 4795 */       if (this.iCivID == Game.player.iCivID) {
/* 4796 */         Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Right")
/*      */             {
/*      */               public void update() {
/* 4799 */                 Game.menuManager.rebuildInGame_Right();
/*      */               }
/*      */             });
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void removeInBattles(String key) {
/* 4807 */     this.inBattles.remove(key);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getAdvantagePoints() {
/* 4813 */     return this.civData3.a;
/*      */   }
/*      */   
/*      */   public void setAdvantagePoints(int iAdvantagePoints) {
/* 4817 */     this.civData3.a = iAdvantagePoints;
/*      */   }
/*      */   
/*      */   public float getWarWeariness() {
/* 4821 */     return this.civData3.w;
/*      */   }
/*      */   
/*      */   public void setWarWeariness(float warWeariness) {
/* 4825 */     this.civData3.w = warWeariness;
/*      */   }
/*      */   
/*      */   public float getAggressiveExpansion() {
/* 4829 */     return this.civData3.e;
/*      */   }
/*      */   
/*      */   public void setAggressiveExpansion(float aggressiveExpansion) {
/* 4833 */     this.civData3.e = aggressiveExpansion;
/*      */   }
/*      */   
/*      */   public int getMilitaryAcademyForGeneralsLevel() {
/* 4837 */     return this.civData4.g;
/*      */   }
/*      */   
/*      */   public void setMilitaryAcademyForGeneralsLevel(int iMilitaryAcademyForGeneralsLevel) {
/* 4841 */     this.civData4.g = iMilitaryAcademyForGeneralsLevel;
/*      */   }
/*      */   
/*      */   public int getMilitaryAcademyLevel() {
/* 4845 */     return this.civData4.m;
/*      */   }
/*      */   
/*      */   public void setMilitaryAcademyLevel(int iMilitaryAcademyLevel) {
/* 4849 */     this.civData4.m = iMilitaryAcademyLevel;
/*      */   }
/*      */   
/*      */   public int getSupremeCourtLevel() {
/* 4853 */     return this.civData4.s;
/*      */   }
/*      */   
/*      */   public void setSupremeCourtLevel(int iSupremeCourtLevel) {
/* 4857 */     this.civData4.s = iSupremeCourtLevel;
/*      */   }
/*      */   
/*      */   public int getNuclearReactorLevel() {
/* 4861 */     return this.civData4.n;
/*      */   }
/*      */   
/*      */   public void setNuclearReactorLevel(int iNuclearReactorLevel) {
/* 4865 */     this.civData4.n = iNuclearReactorLevel;
/*      */   }
/*      */   
/*      */   public int getCapitalLevel() {
/* 4869 */     return this.civData4.c;
/*      */   }
/*      */   
/*      */   public void setCapitalLevel(int iCapitalLevel) {
/* 4873 */     this.civData4.c = iCapitalLevel;
/*      */   }
/*      */   
/*      */   public int getWarPlayDefensiveUntilTurnID() {
/* 4877 */     return this.civData4.d;
/*      */   }
/*      */   
/*      */   public void setWarPlayDefensiveUntilTurnID(int untilTurnID) {
/* 4881 */     this.civData4.d = untilTurnID;
/*      */   }
/*      */   
/*      */   public int getExtraAggressiveness() {
/* 4885 */     return this.civData4.v;
/*      */   }
/*      */   
/*      */   public void setExtraAggressiveness(int extraAggressiveness) {
/* 4889 */     this.civData4.v = extraAggressiveness;
/*      */   }
/*      */   
/*      */   public int getBattleTacticsID() {
/* 4893 */     return this.civData4.b;
/*      */   }
/*      */   
/*      */   public int getNukes() {
/* 4897 */     return this.civData4.u;
/*      */   }
/*      */   
/*      */   public void setNukes(int iNukes) {
/* 4901 */     this.civData4.u = iNukes;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTaxationLevel() {
/* 4907 */     return this.civData4.t;
/*      */   }
/*      */   
/*      */   public void setTaxationLevel(int iTaxationLevel) {
/* 4911 */     this.civData4.t = iTaxationLevel;
/*      */   }
/*      */   
/*      */   public int getResearchLevel() {
/* 4915 */     return this.civData4.r;
/*      */   }
/*      */   
/*      */   public void setResearchLevel(int iResearchLevel) {
/* 4919 */     this.civData4.r = iResearchLevel;
/*      */   }
/*      */   
/*      */   public int getMilitaryLevel() {
/* 4923 */     return this.civData4.y;
/*      */   }
/*      */   
/*      */   public void setMilitaryLevel(int iMilitaryLevel) {
/* 4927 */     this.civData4.y = iMilitaryLevel;
/*      */   }
/*      */   
/*      */   public int getAlternativeTechResearch() {
/* 4931 */     return this.iAlternativeTechResearch;
/*      */   }
/*      */   
/*      */   public void setAlternativeTechResearch(int iAlternativeTechResearch) {
/* 4935 */     this.iAlternativeTechResearch = iAlternativeTechResearch;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateProvinceBorder() {
/* 4941 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 4942 */       Game.updateProvinceBorder(getProvinceID(i));
/*      */     }
/*      */   }
/*      */   
/*      */   public List<TechnologyTree.Unit> getUnlockedUnitsFirstLine() {
/* 4947 */     List<TechnologyTree.Unit> out = new ArrayList<>();
/*      */     
/* 4949 */     for (int i = this.unlockedUnits.size() - 1; i >= 0; i--) {
/* 4950 */       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).unitID)).Line == 0) {
/* 4951 */         out.add(this.unlockedUnits.get(i));
/*      */       }
/*      */     } 
/*      */     
/* 4955 */     return out;
/*      */   }
/*      */   
/*      */   public List<TechnologyTree.Unit> getUnlockedUnitsFlank() {
/* 4959 */     List<TechnologyTree.Unit> out = new ArrayList<>();
/*      */     
/* 4961 */     for (int i = this.unlockedUnits.size() - 1; i >= 0; i--) {
/* 4962 */       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).unitID)).Line == 1) {
/* 4963 */         out.add(this.unlockedUnits.get(i));
/*      */       }
/*      */     } 
/*      */     
/* 4967 */     return out;
/*      */   }
/*      */   
/*      */   public List<TechnologyTree.Unit> getUnlockedUnitsSupport() {
/* 4971 */     List<TechnologyTree.Unit> out = new ArrayList<>();
/*      */     
/* 4973 */     for (int i = this.unlockedUnits.size() - 1; i >= 0; i--) {
/* 4974 */       if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).unitID)).Line == 2 && 
/* 4975 */         !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).unitID)).get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).armyID)).isSettler && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).unitID)).get(((TechnologyTree.Unit)this.unlockedUnits.get(i)).armyID)).SiegeUnit) {
/* 4976 */         out.add(this.unlockedUnits.get(i));
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 4981 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addUnderSiege(int provinceID) {
/* 4987 */     if (!this.underSiege.contains(Integer.valueOf(provinceID))) {
/* 4988 */       this.underSiege.add(Integer.valueOf(provinceID));
/* 4989 */       this.underSiegeSize = this.underSiege.size();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void removeUnderSiege(int provinceID) {
/* 4994 */     for (int i = this.underSiege.size() - 1; i >= 0; i--) {
/* 4995 */       if (((Integer)this.underSiege.get(i)).intValue() == provinceID) {
/* 4996 */         this.underSiege.remove(i);
/* 4997 */         this.underSiegeSize = this.underSiege.size();
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildUnderSiege() {
/* 5004 */     this.underSiege.clear();
/*      */     
/* 5006 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 5007 */       if (Game.getProvinceData4(getProvinceID(i)).isUnderSiege()) {
/* 5008 */         this.underSiege.add(Integer.valueOf(getProvinceID(i)));
/*      */       }
/*      */     } 
/*      */     
/* 5012 */     this.underSiegeSize = this.underSiege.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addOccupiedProvince(int provinceID) {
/* 5018 */     if (!this.occupiedProvinces.contains(Integer.valueOf(provinceID))) {
/* 5019 */       this.occupiedProvinces.add(Integer.valueOf(provinceID));
/* 5020 */       this.occupiedProvincesSize = this.occupiedProvinces.size();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void removeOccupiedProvince(int provinceID) {
/* 5025 */     for (int i = this.occupiedProvinces.size() - 1; i >= 0; i--) {
/* 5026 */       if (((Integer)this.occupiedProvinces.get(i)).intValue() == provinceID) {
/* 5027 */         this.occupiedProvinces.remove(i);
/* 5028 */         this.occupiedProvincesSize = this.occupiedProvinces.size();
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildOccupiedProvinces() {
/* 5035 */     this.occupiedProvinces.clear();
/*      */     
/* 5037 */     for (int i = 0; i < getNumOfProvinces(); i++) {
/* 5038 */       if (Game.getProvinceData(getProvinceID(i)).getOccupiedByCivID() != 0) {
/* 5039 */         this.occupiedProvinces.add(Integer.valueOf(getProvinceID(i)));
/*      */       }
/*      */     } 
/*      */     
/* 5043 */     this.occupiedProvincesSize = this.occupiedProvinces.size();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\Civilization.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
