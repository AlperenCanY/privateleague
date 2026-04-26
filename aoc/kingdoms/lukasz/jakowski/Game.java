/*      */ package aoc.kingdoms.lukasz.jakowski;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Manager;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Values.AI_Values;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Values.AI_ValuesArmies;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Values.AI_ValuesBuild;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Values.AI_ValuesConvert;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Values.AI_ValuesCores;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Values.AI_ValuesDiplomacy;
/*      */ import aoc.kingdoms.lukasz.jakowski.FlagsEditor.FlagManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Events;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Multi_Commands;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Multi_CommandsLarge;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Multi_Default;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Multi_Large;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Turns;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Update;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.RendererGame;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Stats.StatsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*      */ import aoc.kingdoms.lukasz.map.IdeologiesManager;
/*      */ import aoc.kingdoms.lukasz.map.ReligionManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision_Shadow;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*      */ import aoc.kingdoms.lukasz.map.clouds.CloudsManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.map.Continents;
/*      */ import aoc.kingdoms.lukasz.map.map.GeographicalRegions;
/*      */ import aoc.kingdoms.lukasz.map.map.Map;
/*      */ import aoc.kingdoms.lukasz.map.map.MapBG;
/*      */ import aoc.kingdoms.lukasz.map.map.MapCities;
/*      */ import aoc.kingdoms.lukasz.map.map.MapCoords;
/*      */ import aoc.kingdoms.lukasz.map.map.MapEdgeMove;
/*      */ import aoc.kingdoms.lukasz.map.map.MapModeManager;
/*      */ import aoc.kingdoms.lukasz.map.map.MapOver;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScroll;
/*      */ import aoc.kingdoms.lukasz.map.map.MapTouchManager;
/*      */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.other.MoveUnits_RegroupLine;
/*      */ import aoc.kingdoms.lukasz.map.province.Province;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceCut;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceHover;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*      */ import aoc.kingdoms.lukasz.map.province.animation.ProvinceAnimation;
/*      */ import aoc.kingdoms.lukasz.map.province.animation.ProvinceAnimationHover;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData10;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData2;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData3;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData4;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData5;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData6;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData7;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData8;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData9;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData_Population;
/*      */ import aoc.kingdoms.lukasz.map.rebels.RevolutionManager;
/*      */ import aoc.kingdoms.lukasz.map.rebels.RevolutionMoveUnits;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.map.terrain.TerrainManager;
/*      */ import aoc.kingdoms.lukasz.menu.HoverManager;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menus.Init_SelectLanguage;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DrawOver.InGameDrawOver;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DrawOver.InGameDrawOver_InvasionArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DrawOver.InGameDrawOver_RegroupArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Cursor;
/*      */ import com.badlogic.gdx.graphics.Pixmap;
/*      */ import com.badlogic.gdx.graphics.PixmapIO;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Random;
/*      */ import java.util.concurrent.ConcurrentLinkedDeque;
/*      */ 
/*      */ public class Game
/*      */ {
/*  111 */   public static int versionWidth = 0;
/*      */ 
/*      */ 
/*      */   
/*  115 */   public static Random oR = new Random();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  120 */   public static AI_Manager aiManager = new AI_Manager();
/*      */ 
/*      */ 
/*      */   
/*  124 */   public static AI_Values aiValues = new AI_Values();
/*  125 */   public static AI_ValuesBuild aiValuesBuild = new AI_ValuesBuild();
/*  126 */   public static AI_ValuesConvert aiValuesConvert = new AI_ValuesConvert();
/*  127 */   public static AI_ValuesCores aiValuesCores = new AI_ValuesCores();
/*  128 */   public static AI_ValuesArmies aiValuesArmies = new AI_ValuesArmies();
/*  129 */   public static AI_ValuesDiplomacy aiValuesDiplomacy = new AI_ValuesDiplomacy();
/*      */   public static Map map;
/*      */   public static MapBG mapBG;
/*      */   
/*      */   public static void loadAiValues() {
/*  134 */     aiValuesBuild.BUILD_SCORE_CAPITAL_TOTAL = 0;
/*      */     
/*  136 */     for (int i = aiValuesBuild.BUILD_SCORE_CAPITAL.length - 1; i >= 0; i--) {
/*  137 */       aiValuesBuild.BUILD_SCORE_CAPITAL_TOTAL += aiValuesBuild.BUILD_SCORE_CAPITAL[i];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  145 */   public static MapCoords mapCoords = new MapCoords();
/*  146 */   public static MapScale mapScale = new MapScale();
/*  147 */   public static MapEdgeMove mapEdgeMove = new MapEdgeMove();
/*  148 */   public static MapScroll mapScroll = new MapScroll();
/*  149 */   public static CloudsManager cloudsAnimation = new CloudsManager();
/*  150 */   public static MapCities mapCities = new MapCities();
/*  151 */   public static MapOver mapOver = new MapOver();
/*  152 */   public static MapOver mapOverSea = new MapOver();
/*      */   
/*  154 */   public static MapModeManager mapModes = new MapModeManager();
/*      */   
/*  156 */   public static MapTouchManager mapTouchManager = new MapTouchManager();
/*      */   
/*  158 */   public static TerrainManager terrainManager = new TerrainManager();
/*  159 */   public static Continents continents = new Continents();
/*  160 */   public static GeographicalRegions geographicalRegions = new GeographicalRegions();
/*      */   
/*  162 */   public static GeneralManager generalManager = new GeneralManager();
/*  163 */   public static AdvisorManager advisorManager = new AdvisorManager();
/*      */ 
/*      */   
/*      */   public static MenuManager menuManager;
/*      */ 
/*      */   
/*      */   public static HoverManager hoverManager;
/*      */ 
/*      */   
/*      */   public static SoundsManager soundsManager;
/*      */   
/*      */   public static AmbienceManager ambienceManager;
/*      */   
/*  176 */   public static Keyboard keyboard = new Keyboard();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AnimationManager animationManager;
/*      */ 
/*      */ 
/*      */   
/*  185 */   public static GameThread gameThread = new GameThread();
/*  186 */   public static GameThread_Update gameThreadUpdate = new GameThread_Update();
/*  187 */   public static GameThread_Turns gameThreadTurns = new GameThread_Turns();
/*  188 */   public static GameThread_Events gameThreadEvents = new GameThread_Events();
/*      */   
/*  190 */   public static GameThread_Multi_Default gameThreadMultiDefault = new GameThread_Multi_Default();
/*  191 */   public static GameThread_Multi_Large gameThreadMultiLarge = new GameThread_Multi_Large();
/*  192 */   public static GameThread_Multi_Commands gameThreadMultiCommands = new GameThread_Multi_Commands();
/*  193 */   public static GameThread_Multi_CommandsLarge gameThreadMultiCommandsLarge = new GameThread_Multi_CommandsLarge();
/*      */   
/*  195 */   public static IdeologiesManager ideologiesManager = new IdeologiesManager();
/*  196 */   public static ReligionManager religionManager = new ReligionManager();
/*  197 */   public static Game_Ages gameAges = new Game_Ages();
/*      */ 
/*      */ 
/*      */   
/*  201 */   public static FlagManager flagManager = new FlagManager();
/*      */   
/*  203 */   public static StatsManager stats = new StatsManager();
/*      */ 
/*      */   
/*      */   public static boolean FOG_OF_WAR = false;
/*      */   
/*      */   public static boolean SPECTATOR_MODE = false;
/*      */   
/*      */   public static boolean SANDBOX = false;
/*      */   
/*      */   public static boolean SCENARIO_EVENTS = true;
/*      */   
/*      */   public static boolean ENABLE_CALL_VASSALS = false;
/*      */   
/*      */   public static int HOURS_PER_TURN;
/*      */   
/*  218 */   public static int scenarioID = 0;
/*      */   
/*      */   public static boolean reloadScenario = false;
/*  221 */   public static MapScenarios mapScenarios = new MapScenarios();
/*      */   
/*      */   public static final void updateDaultScenarioID() {
/*  224 */     for (int i = 0; i < mapScenarios.SCENARIOS_SIZE; i++) {
/*  225 */       if (((String)mapScenarios.lScenarios_TagsList.get(i)).equals(((Map_Data)map.lMaps.get(map.getActiveMapID())).mapData.DefaultScenario)) {
/*  226 */         scenarioID = i;
/*  227 */         mapScenarios.sActiveScenarioTag = mapScenarios.lScenarios_TagsList.get(i);
/*      */         break;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean highTextureSettings = true;
/*      */ 
/*      */   
/*      */   public static boolean highTextueSettings() {
/*  238 */     return highTextureSettings;
/*      */   }
/*      */   
/*      */   public static void loadLowSettings() {
/*  242 */     if (CFG.isDesktop()) {
/*      */       try {
/*  244 */         if (FileManager.loadFile("settings/LoadTexturesHigh.txt").exists()) {
/*  245 */           FileHandle tempFileT2 = FileManager.loadFile("settings/LoadTexturesHigh.txt");
/*  246 */           highTextureSettings = Boolean.parseBoolean(tempFileT2.readString());
/*      */         } 
/*  248 */       } catch (Exception ex) {
/*  249 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } else {
/*      */       
/*  253 */       highTextureSettings = true;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void saveTextueSettings() {
/*      */     FileHandle fileSave;
/*  259 */     if (FileManager.IS_MAC) {
/*  260 */       fileSave = Gdx.files.external("settings/LoadTexturesHigh.txt");
/*      */     } else {
/*  262 */       fileSave = Gdx.files.local("settings/LoadTexturesHigh.txt");
/*      */     } 
/*      */     
/*  265 */     fileSave.writeString("" + highTextureSettings, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  270 */   public static int aiAggressivnes = 0;
/*      */ 
/*      */ 
/*      */   
/*  274 */   public static int difficultyID = 0;
/*      */   
/*      */   public static final void initDifficulty() {
/*  277 */     if (!SPECTATOR_MODE && Game_Calendar.TURN_ID == 1) {
/*  278 */       int turnID = Game_Calendar.TURN_ID + GameValues.difficulty.BONUS_DURATION;
/*      */       
/*  280 */       CivilizationBonuses bonusDifficulty = new CivilizationBonuses(turnID);
/*      */       
/*  282 */       bonusDifficulty.IncomeProduction = GameValues.difficulty.INCOME_PRODUCTION[difficultyID];
/*  283 */       bonusDifficulty.MonthlyIncome = GameValues.difficulty.MONTHLY_INCOME[difficultyID];
/*      */       
/*  285 */       bonusDifficulty.MonthlyLegacy_Percentage = GameValues.difficulty.LEGACY[difficultyID];
/*      */       
/*  287 */       bonusDifficulty.MaxManpower_Percentage = GameValues.difficulty.MANPOWER[difficultyID];
/*  288 */       bonusDifficulty.RecruitArmyCost = GameValues.difficulty.RECRUIT_ARMY_COST[difficultyID];
/*  289 */       bonusDifficulty.RecruitmentTime = GameValues.difficulty.RECRUIT_ARMY_TIME[difficultyID];
/*  290 */       bonusDifficulty.RegimentsLimit = GameValues.difficulty.REGIMENTS_LIMIT[difficultyID];
/*      */       
/*  292 */       bonusDifficulty.ConstructionCost = GameValues.difficulty.CONSTRUCTION_COST[difficultyID];
/*      */       
/*  294 */       bonusDifficulty.CoreCost = GameValues.difficulty.CORE_COST[difficultyID];
/*  295 */       bonusDifficulty.ReligionCost = GameValues.difficulty.RELIGION_COST[difficultyID];
/*      */       
/*  297 */       getCiv(player.iCivID).addCivilizationBonus_Temporary(bonusDifficulty);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  303 */   public static float DRAW_CITIES_MIN_SCALE = 1.3F;
/*  304 */   public static float DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE = 0.6F;
/*  305 */   public static float DRAW_INNER_BORDERS = 0.6F;
/*  306 */   public static float DRAW_OCCUPIED_PROVINCES_MIN_SCALE = 0.15F;
/*  307 */   public static float DRAW_ARMY_MIN_SCALE = 0.5F;
/*  308 */   public static float DRAW_OCCUPIED_SCALE = 2.0F;
/*      */ 
/*      */   
/*      */   public static FlagData flagData;
/*      */ 
/*      */ 
/*      */   
/*      */   public static class FlagData
/*      */   {
/*      */     public int NumOfFlags;
/*      */   }
/*      */ 
/*      */   
/*  321 */   public static List<Province> lProvinces = new ArrayList<>();
/*  322 */   public static int iProvincesSize = 0;
/*      */   
/*  324 */   public static List<ProvinceData> lProvincesData = new ArrayList<>();
/*  325 */   public static List<ProvinceData2> lProvincesData2 = new ArrayList<>();
/*  326 */   public static List<ProvinceData3> lProvincesData3 = new ArrayList<>();
/*  327 */   public static List<ProvinceData4> lProvincesData4 = new ArrayList<>();
/*  328 */   public static List<ProvinceData5> lProvincesData5 = new ArrayList<>();
/*  329 */   public static List<ProvinceData6> lProvincesData6 = new ArrayList<>();
/*  330 */   public static List<ProvinceData7> lProvincesData7 = new ArrayList<>();
/*  331 */   public static List<ProvinceData8> lProvincesData8 = new ArrayList<>();
/*  332 */   public static List<ProvinceData9> lProvincesData9 = new ArrayList<>();
/*  333 */   public static List<ProvinceData10> lProvincesData10 = new ArrayList<>();
/*      */   
/*  335 */   public static List<ProvinceData_Population> lProvincesPopulation = new ArrayList<>();
/*      */ 
/*      */ 
/*      */   
/*  339 */   public static List<Alliance> alliancesSpecial = new ArrayList<>();
/*  340 */   public static int alliancesSpecialSize = 0;
/*      */   
/*  342 */   public static List<Image> alliancesSpecial_Flag = new ArrayList<>();
/*      */   
/*      */   public static final void clearAllianceSpecial() {
/*      */     try {
/*  346 */       alliancesSpecial.clear();
/*  347 */       alliancesSpecialSize = 0;
/*  348 */     } catch (Exception ex) {
/*  349 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  353 */       for (int i = alliancesSpecial_Flag.size() - 1; i >= 0; i--) {
/*  354 */         ((Image)alliancesSpecial_Flag.get(i)).dispose();
/*  355 */         alliancesSpecial_Flag.set(i, null);
/*      */       } 
/*      */       
/*  358 */       alliancesSpecial_Flag.clear();
/*  359 */     } catch (Exception ex) {
/*  360 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getAllianceSpecialNumOfCivs(int allianceID) {
/*  367 */     int out = 0;
/*      */     
/*  369 */     if (getCiv(((Alliance)alliancesSpecial.get(allianceID)).iLeaderCivID).getNumOfProvinces() > 0 && 
/*  370 */       !((Alliance)alliancesSpecial.get(allianceID)).firstTier.contains(Integer.valueOf(((Alliance)alliancesSpecial.get(allianceID)).iLeaderCivID)) && 
/*  371 */       !((Alliance)alliancesSpecial.get(allianceID)).secondTier.contains(Integer.valueOf(((Alliance)alliancesSpecial.get(allianceID)).iLeaderCivID))) {
/*  372 */       out++;
/*      */     }
/*      */     
/*      */     try {
/*      */       int i;
/*      */       
/*  378 */       for (i = ((Alliance)alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/*  379 */         if (getCiv(((Integer)((Alliance)alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/*  380 */           out++;
/*      */         }
/*      */       } 
/*      */       
/*  384 */       for (i = ((Alliance)alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/*  385 */         if (getCiv(((Integer)((Alliance)alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/*  386 */           out++;
/*      */         }
/*      */       } 
/*  389 */     } catch (Exception ex) {
/*  390 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  393 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void addAllianceSpecial(Alliance nAlliance) {
/*  399 */     for (int i = 0; i < alliancesSpecial.size(); i++) {
/*  400 */       if (((Alliance)alliancesSpecial.get(i)).Name_Alliance.equals(nAlliance.Name_Alliance)) {
/*  401 */         alliancesSpecial.set(i, nAlliance);
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*  406 */     alliancesSpecial.add(nAlliance);
/*      */   }
/*      */   
/*      */   public static void removeAllianceSpecial(String tag) {
/*  410 */     for (int i = 0; i < alliancesSpecial.size(); i++) {
/*  411 */       if (((Alliance)alliancesSpecial.get(i)).Name_Alliance.equals(tag)) {
/*  412 */         alliancesSpecial.remove(i);
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void removeAllianceSpecial(int id) {
/*      */     try {
/*  420 */       alliancesSpecial.remove(id);
/*  421 */     } catch (Exception ex) {
/*  422 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void loadAlliancesSpecial_Images() {
/*  427 */     for (int i = 0; i < alliancesSpecial.size(); i++) {
/*  428 */       if (FileManager.loadFile("gfx/flagsXH/" + ((Alliance)alliancesSpecial.get(i)).FlagTag + ".png").exists()) {
/*  429 */         alliancesSpecial_Flag.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + ((Alliance)alliancesSpecial.get(i)).FlagTag + ".png")), Texture.TextureFilter.Linear));
/*      */       }
/*  431 */       else if (FileManager.loadFile("gfx/flagsH/" + ((Alliance)alliancesSpecial.get(i)).FlagTag + ".png").exists()) {
/*  432 */         alliancesSpecial_Flag.add(new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + ((Alliance)alliancesSpecial.get(i)).FlagTag + ".png")), Texture.TextureFilter.Linear));
/*      */       }
/*  434 */       else if (FileManager.loadFile("gfx/flags/" + ((Alliance)alliancesSpecial.get(i)).FlagTag + ".png").exists()) {
/*  435 */         alliancesSpecial_Flag.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + ((Alliance)alliancesSpecial.get(i)).FlagTag + ".png")), Texture.TextureFilter.Nearest));
/*      */       } else {
/*      */         
/*  438 */         alliancesSpecial_Flag.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/ran.png")), Texture.TextureFilter.Nearest));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  445 */   public static ArmyRecruit armyRecruit = new ArmyRecruit(0, 0, 0, null);
/*      */   
/*  447 */   public static GameActiveProvince gameActiveProvince = new GameActiveProvince();
/*  448 */   public static ProvinceAnimation activeProvince_Animation_Data = new ProvinceAnimation();
/*  449 */   public static ProvinceAnimation selectedProvinces_Animation_Data = new ProvinceAnimation();
/*  450 */   public static ProvinceAnimationHover animationHover = new ProvinceAnimationHover();
/*      */   
/*  452 */   public static int iActiveProvince = -1;
/*  453 */   public static int iHoveredProvinceID = -1;
/*      */   
/*      */   public static MenuElement_Hover provinceHover_Informations;
/*  456 */   public static int iOldActiveProvinceID = -1;
/*      */   
/*      */   public static void setActiveProvinceID(int nActiveProvince) {
/*  459 */     iActiveProvince = nActiveProvince;
/*      */     
/*  461 */     if (iHoveredProvinceID == iActiveProvince) {
/*  462 */       if (MapCities.lTIME_HOVERED_CITIES > CFG.currentTimeMillis - 2000L) {
/*  463 */         MapCities.lTIME_ACTIVE_CITIES = CFG.currentTimeMillis - (long)(550.0F * (float)(CFG.currentTimeMillis - MapCities.lTIME_HOVERED_CITIES) / 2000.0F);
/*      */       } else {
/*      */         
/*  466 */         MapCities.lTIME_ACTIVE_CITIES = 0L;
/*      */       } 
/*      */     } else {
/*      */       
/*  470 */       MapCities.lTIME_ACTIVE_CITIES = CFG.currentTimeMillis;
/*      */     } 
/*      */   }
/*      */   
/*  474 */   public static int iOldHoveredProvinceID = 0;
/*      */   
/*      */   public static void setHoveredProvinceID(int nHoveredProvinceID) {
/*  477 */     if (iOldHoveredProvinceID != iHoveredProvinceID && nHoveredProvinceID >= 0) {
/*  478 */       iOldHoveredProvinceID = iHoveredProvinceID;
/*      */       
/*  480 */       if (mapScale.getCurrentScale() >= DRAW_INNER_BORDERS) {
/*  481 */         soundsManager.playHover();
/*      */       }
/*      */     } 
/*      */     
/*  485 */     iHoveredProvinceID = nHoveredProvinceID;
/*  486 */     MapCities.lTIME_HOVERED_CITIES = CFG.currentTimeMillis;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getInvestEconomyGrowth(int iProvinceID) {
/*  492 */     return GameValues.economy.INVEST_ECONOMY_GROWTH;
/*      */   }
/*      */   
/*      */   public static float getInvestCost(int nProvinceID) {
/*  496 */     Province province = getProvince(nProvinceID);
/*      */     
/*      */     try {
/*  499 */       if (province.iProvinceInvestSize > 0) {
/*  500 */         return Math.max(1.0F, (GameValues.economy.INVEST_COST + (province.getEconomyWithBonuses() + getInvestEconomyGrowth(nProvinceID) * ((ProvinceInvest)province.provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)province.provinceInvestDaysLeft.get(0)).investTime + getInvestEconomyGrowth(nProvinceID) * (province.iProvinceInvestSize - 1)) * GameValues.economy.INVEST_COST_PER_ECONOMY) * (1.0F + province.provBonuses.InvestInEconomyCost + province
/*  501 */             .getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL + getCiv(province.getCivID()).getInflation() + (getCiv(province.getCivID())).civBonuses.InvestInEconomyCost + GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[(getCiv(province.getCivID())).iCivRankID]));
/*      */       }
/*  503 */     } catch (Exception ex) {
/*  504 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  507 */     return Math.max(1.0F, (GameValues.economy.INVEST_COST + province.getEconomyWithBonuses() * GameValues.economy.INVEST_COST_PER_ECONOMY) * (1.0F + province.provBonuses.InvestInEconomyCost + province
/*  508 */         .getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL + getCiv(province.getCivID()).getInflation() + (getCiv(province.getCivID())).civBonuses.InvestInEconomyCost + GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[(getCiv(province.getCivID())).iCivRankID]));
/*      */   }
/*      */   
/*      */   public static float getInvestCost_Legacy(int nProvinceID) {
/*  512 */     Province province = getProvince(nProvinceID);
/*      */     
/*      */     try {
/*  515 */       if (province.iProvinceInvestSize > 0) {
/*  516 */         return Math.max(1.0F, (GameValues.economy.INVEST_COST_LEGACY + (province.getEconomyWithBonuses() + getInvestEconomyGrowth(nProvinceID) * ((ProvinceInvest)province.provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)province.provinceInvestDaysLeft.get(0)).investTime + getInvestEconomyGrowth(nProvinceID) * (province.iProvinceInvestSize - 1)) * GameValues.economy.INVEST_COST_LEGACY_PER_ECONOMY) * (1.0F + province.provBonuses.InvestInEconomyCost + province
/*  517 */             .getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL + getCiv(province.getCivID()).getInflation() + (getCiv(province.getCivID())).civBonuses.InvestInEconomyCost + GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[(getCiv(province.getCivID())).iCivRankID]));
/*      */       }
/*  519 */     } catch (Exception ex) {
/*  520 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  523 */     return Math.max(1.0F, (GameValues.economy.INVEST_COST_LEGACY + province.getEconomyWithBonuses() * GameValues.economy.INVEST_COST_LEGACY_PER_ECONOMY) * (1.0F + province.provBonuses.InvestInEconomyCost + province
/*  524 */         .getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL + getCiv(province.getCivID()).getInflation() + (getCiv(province.getCivID())).civBonuses.InvestInEconomyCost + GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[(getCiv(province.getCivID())).iCivRankID]));
/*      */   }
/*      */   
/*      */   public static int getInvestTime(int nCivID) {
/*  528 */     return GameValues.economy.INVEST_IN_PROVINCE_DAYS;
/*      */   }
/*      */   
/*      */   public static float getMaxEconomy(int nProvinceID) {
/*  532 */     return getProvince(nProvinceID).getGrowthRateWithBonuses() * GameValues.economy.MAX_ECONOMY_GROWTH_RATE;
/*      */   }
/*      */   
/*      */   public static boolean canInvestInEconomy(int nProvinceID) {
/*  536 */     return (getProvince(nProvinceID).getEconomyWithBonuses() + (getProvince(nProvinceID)).iProvinceInvestSize * getInvestEconomyGrowth(nProvinceID) > getMaxEconomy(nProvinceID));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getExploitEconomy_Lose(int iProvinceID) {
/*  542 */     return Math.min(GameValues.economy.EXPLOIT_ECONOMY, (getProvince(iProvinceID).getEconomy() > GameValues.economy.EXPLOIT_ECONOMY_MIN_ECONOMY) ? (getProvince(iProvinceID).getEconomy() - GameValues.economy.EXPLOIT_ECONOMY_MIN_ECONOMY) : 0.0F);
/*      */   }
/*      */   
/*      */   public static final float getExploitEconomy_Gain(int iProvinceID) {
/*  546 */     return getInvestCost(iProvinceID) * getExploitEconomy_Lose(iProvinceID) / GameValues.economy.INVEST_ECONOMY_GROWTH * GameValues.economy.EXPLOIT_ECONOMY_GAIN_PER_INVEST_COST;
/*      */   }
/*      */   
/*      */   public static final boolean exploitEconomy(int iProvinceID) {
/*  550 */     if (getProvince(iProvinceID).getEconomy() > GameValues.economy.EXPLOIT_ECONOMY_MIN_ECONOMY) {
/*  551 */       getCiv(getProvince(iProvinceID).getCivID()).addGold(getExploitEconomy_Gain(iProvinceID));
/*      */       
/*  553 */       getProvince(iProvinceID).setEconomy(getProvince(iProvinceID).getEconomy() - getExploitEconomy_Lose(iProvinceID));
/*      */       
/*  555 */       getProvince(iProvinceID).updateAfterEconomyChange();
/*      */       
/*  557 */       getCiv(getProvince(iProvinceID).getCivID()).updateTotalIncomePerMonth();
/*      */       
/*  559 */       return true;
/*      */     } 
/*      */     
/*  562 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getLootValue(int iProvinceID) {
/*  568 */     return getProvince(iProvinceID).getProvinceIncome() * GameValues.siege.LOOT_PROVINCE_PER_PROVINCE_INCOME * getProvince(iProvinceID).getLoot();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getDevelopInfrastructureCost(int nProvinceID) {
/*  574 */     Province province = getProvince(nProvinceID);
/*      */     
/*  576 */     return Math.max(1.0F, (GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_GOLD + (province.getInfrastructure() + province.iProvinceDevelopInfrastructureSize) * GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_GOLD_PER_INFRASTRUCTURE) * (1.0F + province.provBonuses.DevelopInfrastructureCost + (getCiv(province.getCivID())).civBonuses.DevelopInfrastructureCost));
/*      */   }
/*      */   
/*      */   public static final float getDevelopInfrastructureCostLegacy(int nProvinceID) {
/*  580 */     Province province = getProvince(nProvinceID);
/*      */     
/*  582 */     return Math.max(1.0F, (GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_LEGACY + (province.getInfrastructure() + province.iProvinceDevelopInfrastructureSize) * GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_LEGACY_PER_INFRASTRUCTURE) * (1.0F + province.provBonuses.DevelopInfrastructureCost + (getCiv(province.getCivID())).civBonuses.DevelopInfrastructureCost));
/*      */   }
/*      */   
/*      */   public static final int getDevelopInfrastructureTime(int nProvinceID) {
/*  586 */     Province province = getProvince(nProvinceID);
/*      */     
/*  588 */     return Math.max(1, GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_TIME + (province.getInfrastructure() + province.iProvinceDevelopInfrastructureSize) * GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_TIME_PER_INFRASTRUCTURE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getProvinceMaintenanceEconomy(int iCivID, int iProvinceID) {
/*  594 */     return GameValues.province.PROVINCE_MAINTENANCE_PER_ECONOMY * getProvince(iProvinceID).getEconomyWithBonuses();
/*      */   }
/*      */   
/*      */   public static float getProvinceMaintenanceTax(int iCivID, int iProvinceID) {
/*  598 */     return GameValues.province.PROVINCE_MAINTENANCE_PER_TAX * getProvince(iProvinceID).getEconomyWithBonuses();
/*      */   }
/*      */   
/*      */   public static float getProvinceMaintenanceManpower(int iCivID, int iProvinceID) {
/*  602 */     return GameValues.province.PROVINCE_MAINTENANCE_PER_MANPOWER * getProvince(iProvinceID).getEconomyWithBonuses();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getDevastationOccupiedProvince(int iCivID) {
/*  608 */     return GameValues.siege.DEVASTATION_LOOTED * (1.0F + (getCiv(iCivID)).civBonuses.Devastation);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getIncomeFromVassal(int iCivID, int iVassalCivID) {
/*  614 */     return getIncomeFromVassal(iCivID, iVassalCivID, (getCiv(iCivID)).diplomacy.getVassal_TributeLevel(iVassalCivID));
/*      */   }
/*      */   
/*      */   public static float getIncomeFromVassal(int iCivID, int iVassalCivID, int iLevel) {
/*  618 */     return (getCiv(iVassalCivID)).fTotalIncomePerMonth * GameValues.vassal.VASSAL_INCOME_TO_LORD[iLevel] * (1.0F + (getCiv(iCivID)).civBonuses.IncomeFromVassals);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static double getManpowerFromVassal_INFO(int iCivID, int iVassalCivID, int iLevel) {
/*  624 */     return ((getCiv(iVassalCivID)).fManpowerMax + (getCiv(iVassalCivID)).fManpowerMax_ToLord - GameValues.manpower.MANPOWER_MAX_BASE) * GameValues.vassal.VASSAL_MANPOWER_TO_LORD[iLevel];
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getIncomeFromEconomy(int iProvinceID) {
/*  630 */     Province province = getProvince(iProvinceID);
/*  631 */     Civilization civ = getCiv(province.getCivID());
/*      */     
/*  633 */     return province.getEconomyWithBonuses() * GameValues.economy.INCOME_ECONOMY_PER_ECONOMY * 
/*  634 */       Math.max(0.01F, 1.0F + GameValues.budget.TAXATION_LEVEL_INCOME_ECONOMY[civ.getTaxationLevel()] + civ.fProsperity_AverageEconomy / 100.0F * GameValues.prosperity.PROSPERITY_INCOME + civ.civBonuses.IncomeEconomy - province.getDevastation() - civ.getCorruption() + ((province.getReligion() == civ.getReligionID()) ? 0.0F : GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION) + (
/*  635 */         province.haveACore ? 0.0F : GameValues.core.BASE_INCOME_NON_CORE));
/*      */   }
/*      */   
/*      */   public static float getIncomeFromEconomy_Invest(int iProvinceID) {
/*  639 */     Province province = getProvince(iProvinceID);
/*  640 */     Civilization civ = getCiv(province.getCivID());
/*      */     
/*  642 */     return getInvestEconomyGrowth(iProvinceID) * GameValues.economy.INCOME_ECONOMY_PER_ECONOMY * 
/*  643 */       Math.max(0.01F, 1.0F + GameValues.budget.TAXATION_LEVEL_INCOME_ECONOMY[civ.getTaxationLevel()] + civ.fProsperity_AverageEconomy / 100.0F * GameValues.prosperity.PROSPERITY_INCOME + civ.civBonuses.IncomeEconomy - province.getDevastation() - civ.getCorruption() + ((province.getReligion() == civ.getReligionID()) ? 0.0F : GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION) + (
/*  644 */         province.haveACore ? 0.0F : GameValues.core.BASE_INCOME_NON_CORE));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getBuildingConstructionCost(int iCivID, int iProvinceID, int building, int buildingID) {
/*      */     try {
/*      */       if (!isValidBuilding(building)) return 1;
/*      */       Province province = (iProvinceID >= 0) ? getProvince(iProvinceID) : null;
/*      */       BuildingsManager.Buildings buildingData = (BuildingsManager.Buildings)BuildingsManager.buildings.get(building);
/*      */       float costGold = getBuildingFloat(buildingData.CostGold, buildingID, 1.0F);
/*      */       float researchCost = (buildingData.ResearchPoints != null && getBuildingFloat(buildingData.ResearchPoints, buildingID, 0.0F) > 0.0F) ? (GameValues.research.RESEARCH_BUILDING_COST_PER_RESEARCH_POINT * (getCiv(iCivID)).fResearchPerMonth) : 0.0F;
/*      */       return Math.max(1, (int)Math.ceil((costGold + researchCost) * ((iProvinceID >= 0) ? (((Terrain)terrainManager.terrains.get(province.getTerrainID())).BuildCost + getCiv(iCivID).getInflation() + GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_COST_PER_LVL * province.getInfrastructure() + province.provBonuses.ConstructionCost + (getCiv(iCivID)).civBonuses.ConstructionCost + getBuildingGroupCost(iCivID, building)) : 1.0F)));
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */       return 1;
/*      */     }
/*      */   }
/*      */   
/*      */   public static int getBuildingConstructionTime(int iCivID, int iProvinceID, int building, int buildingID) {
/*      */     try {
/*      */       if (!isValidBuilding(building)) return 1;
/*      */       Province province = (iProvinceID >= 0) ? getProvince(iProvinceID) : null;
/*      */       BuildingsManager.Buildings buildingData = (BuildingsManager.Buildings)BuildingsManager.buildings.get(building);
/*      */       return Math.max(1, (int)Math.ceil(getBuildingInt(buildingData.ConstructionTime, buildingID, 1) * (1.0F + ((iProvinceID >= 0) ? (province.getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_TIME_PER_LVL + province.provBonuses.ConstructionTimeBonus) : 0.0F) + (getCiv(iCivID)).civBonuses.ConstructionTime)));
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */       return 1;
/*      */     }
/*      */   }
/*      */   
/*      */   private static boolean isValidBuilding(int building) {
/*      */     return (building >= 0 && building < BuildingsManager.buildings.size());
/*      */   }
/*      */   
/*      */   private static float getBuildingFloat(float[] values, int buildingID, float fallback) {
/*      */     if (values == null || values.length == 0) return fallback;
/*      */     return values[Math.max(0, Math.min(buildingID, values.length - 1))];
/*      */   }
/*      */   
/*      */   private static int getBuildingInt(int[] values, int buildingID, int fallback) {
/*      */     if (values == null || values.length == 0) return fallback;
/*      */     return values[Math.max(0, Math.min(buildingID, values.length - 1))];
/*      */   }
/*      */   
/*      */   public static float getBuildingGroupCost(int iCivID, int building) {
/*  664 */     switch (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).GroupID) {
/*      */       case 0:
/*  666 */         return (getCiv(iCivID)).civBonuses.AdministrationBuildingsCost;
/*      */       
/*      */       case 1:
/*  669 */         return (getCiv(iCivID)).civBonuses.MilitaryBuildingsCost;
/*      */       
/*      */       case 2:
/*  672 */         return (getCiv(iCivID)).civBonuses.EconomyBuildingsCost;
/*      */     } 
/*      */ 
/*      */     
/*  676 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getCoreCreationCost(int iProvinceID) {
/*  682 */     Province province = getProvince(iProvinceID);
/*  683 */     Civilization civ = getCiv(province.getCivID());
/*      */     
/*  685 */     return Math.max(1.0F, (GameValues.core.CORE_CREATION_COST_DEFAULT + province
/*  686 */         .getEconomyWithBonuses() * GameValues.core.CORE_CREATION_COST_PER_ECONOMY + province.getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_CORE_COST_PER_LVL) * (1.0F + civ
/*      */         
/*  688 */         .getInflation() + civ
/*  689 */         .getWarWeariness() * GameValues.warWeariness.WW_CORE_COST_PER_POINT + civ.civBonuses.CoreCost / 100.0F));
/*      */   }
/*      */ 
/*      */   
/*      */   public static int getCoreCreationTime(int iProvinceID) {
/*  694 */     return Math.max(1, (int)(GameValues.core.CORE_CREATION_TIME_DEFAULT + getProvince(iProvinceID).getTaxEfficiencyWithBonuses() * GameValues.core.CORE_CREATION_TIME_PER_TAX_EFFICIENCY));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getProvinceTaxEfficiency(int iProvinceID) {
/*  700 */     return Math.max(0.1F, getProvince(iProvinceID).getTaxEfficiencyWithBonuses()) * (1.0F + GameValues.budget.TAXATION_LEVEL_EFFICIENCY[getCiv(getProvince(iProvinceID).getCivID()).getTaxationLevel()]);
/*      */   }
/*      */   
/*      */   public static float getIncomePopulationTaxation(int iProvinceID) {
/*  704 */     return getIncomePopulationTaxation(iProvinceID, getProvinceTaxEfficiency(iProvinceID));
/*      */   }
/*      */   
/*      */   public static float getIncomePopulationTaxation(int iProvinceID, float taxEfficiency) {
/*  708 */     Province province = getProvince(iProvinceID);
/*  709 */     Civilization civ = getCiv(province.getCivID());
/*      */     
/*  711 */     return GameValues.tax.BASE_INCOME_POPULATION_INCOME + Math.min(province.getPopulationTotal(), GameValues.tax.TAX_EFFICIENCY_MAX_POPULATION) / GameValues.tax.TAX_EFFICIENCY_POPULATION_DIVIDE * taxEfficiency / 100.0F * 
/*      */       
/*  713 */       Math.max(0.01F, 1.0F + civ.civBonuses.IncomeTaxation - province.getDevastation() - civ.getCorruption() + ((province.getReligion() == civ.getReligionID()) ? 0.0F : GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION) + (
/*  714 */         province.haveACore ? 0.0F : GameValues.core.BASE_INCOME_NON_CORE));
/*      */   }
/*      */   
/*      */   public static float getIncomePopulationTaxation_Invest(int iProvinceID) {
/*  718 */     return 
/*  719 */       getIncomePopulationTaxation(iProvinceID, getProvinceTaxEfficiency(iProvinceID) + GameValues.tax.INCREASE_TAX_EFFICIENCY_GROWTH) - 
/*  720 */       getIncomePopulationTaxation(iProvinceID, getProvinceTaxEfficiency(iProvinceID));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getManpowerMaxFromProvinceManpowerLvl(int iProvinceID) {
/*  726 */     Province province = getProvince(iProvinceID);
/*      */     
/*  728 */     return 
/*  729 */       (int)(province.getManpower() * GameValues.manpower.MANPOWER_MAX_PER_PROVINCE_MANPOWER_LVL * Math.min(province.getGrowthRateWithBonuses(), GameValues.manpower.MANPOWER_MAX_PER_PROVINCE_MAX_GROWTH_RATE) / 100.0F * (1.0F + province.provBonuses.LocalManpower + ((province.getReligion() != getCiv(province.getCivID()).getReligionID()) ? GameValues.manpower.MANPOWER_MAX_DIFFERENT_RELIGION : 0.0F) + (province.haveACore(province.getCivID()) ? 0.0F : GameValues.manpower.MANPOWER_MAX_NON_CORE)));
/*      */   }
/*      */   
/*      */   public static final float getManpowerFromProvincePerMonth_Info(int iProvinceID) {
/*  733 */     return getManpowerMaxFromProvinceManpowerLvl(iProvinceID) / GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS;
/*      */   }
/*      */   
/*      */   public static int getIncreseManpower_MaximumManpowerInfo(int iProvinceID) {
/*  737 */     Province province = getProvince(iProvinceID);
/*      */     
/*  739 */     return 
/*  740 */       (int)(GameValues.manpower.MANPOWER_MAX_PER_PROVINCE_MANPOWER_LVL * GameValues.manpower.INCREASE_MANPOWER_GROWTH * Math.min(province.getGrowthRateWithBonuses(), GameValues.manpower.MANPOWER_MAX_PER_PROVINCE_MAX_GROWTH_RATE) / 100.0F * (1.0F + province.provBonuses.LocalManpower + ((province.getReligion() != getCiv(province.getCivID()).getReligionID()) ? GameValues.manpower.MANPOWER_MAX_DIFFERENT_RELIGION : 0.0F) + (province.haveACore(province.getCivID()) ? 0.0F : GameValues.manpower.MANPOWER_MAX_NON_CORE)));
/*      */   }
/*      */   
/*      */   public static float getIncreseManpower_ManpowerPerMonthInfo(int nProvinceID) {
/*  744 */     return getIncreseManpower_MaximumManpowerInfo(nProvinceID) / GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS;
/*      */   }
/*      */   
/*      */   public static final double getManpowerPerMonth(int iCivID, double iManpowerMax) {
/*  748 */     return iManpowerMax / GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS * (1.0F + (getCiv(iCivID)).civBonuses.ManpowerRecoverySpeed);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getManpowerRecoveryFromADisbandedArmy(int iCivID) {
/*  754 */     return Math.min(1.0F, GameValues.manpower.MANPOWER_RECOVERY_FROM_DISBANDED_ARMY_DEFAULT + (getCiv(iCivID)).civBonuses.ManpowerRecoveryFromADisbandedArmy);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getMilitaryAcademyForGenerals_MaxLvl(int iCivID) {
/*  760 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_MAX_LVL + (getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademyForGenerals;
/*      */   }
/*      */   
/*      */   public static final int getMilitaryAcademyForGenerals_GeneralAttack(int iCivID) {
/*  764 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_ATTACK_PER_LVL * getCiv(iCivID).getMilitaryAcademyForGeneralsLevel();
/*      */   }
/*      */   
/*      */   public static final int getMilitaryAcademyForGenerals_GeneralDefense(int iCivID) {
/*  768 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_DEFENSE_PER_LVL * getCiv(iCivID).getMilitaryAcademyForGeneralsLevel();
/*      */   }
/*      */   
/*      */   public static final float getMilitaryAcademyForGenerals_Cost(int iCivID) {
/*  772 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_COST + GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_COST_PER_LVL * getCiv(iCivID).getMilitaryAcademyForGeneralsLevel();
/*      */   }
/*      */   
/*      */   public static final float getMilitaryAcademyForGenerals_MaintenanceCost(int iCivID) {
/*  776 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_MAINTENANCE_COST_PER_LVL * getCiv(iCivID).getMilitaryAcademyForGeneralsLevel();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getMilitaryAcademy_MaxLvl(int iCivID) {
/*  782 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_MAX_LVL + (getCiv(iCivID)).civBonuses.MaximumLevelOfTheMilitaryAcademy;
/*      */   }
/*      */   
/*      */   public static final int getMilitaryAcademy_Attack(int iCivID) {
/*  786 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_ATTACK_PER_LVL * getCiv(iCivID).getMilitaryAcademyLevel();
/*      */   }
/*      */   
/*      */   public static final int getMilitaryAcademy_Defense(int iCivID) {
/*  790 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_DEFENSE_PER_LVL * getCiv(iCivID).getMilitaryAcademyLevel();
/*      */   }
/*      */   
/*      */   public static final int getMilitaryAcademy_RegimentsLimit(int iCivID) {
/*  794 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_REGIMENTS_LIMIT_PER_LVL * getCiv(iCivID).getMilitaryAcademyLevel();
/*      */   }
/*      */   
/*      */   public static final float getMilitaryAcademy_Cost(int iCivID) {
/*  798 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_COST + GameValues.militaryAcademy.MILITARY_ACADEMY_COST_PER_LVL * getCiv(iCivID).getMilitaryAcademyLevel();
/*      */   }
/*      */   
/*      */   public static final float getMilitaryAcademy_MaintenanceCost(int iCivID) {
/*  802 */     return GameValues.militaryAcademy.MILITARY_ACADEMY_MAINTENANCE_COST_PER_LVL * getCiv(iCivID).getMilitaryAcademyLevel();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getSupremeCourt_MaxLvl(int iCivID) {
/*  808 */     return GameValues.supremeCourt.SUPREME_COURT_MAX_LVL + (getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt;
/*      */   }
/*      */   
/*      */   public static final float getSupremeCourt_Corruption(int iCivID) {
/*  812 */     return GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * getCiv(iCivID).getSupremeCourtLevel();
/*      */   }
/*      */   
/*      */   public static final float getSupremeCourt_Cost(int iCivID) {
/*  816 */     return GameValues.supremeCourt.SUPREME_COURT_COST + GameValues.supremeCourt.SUPREME_COURT_COST_PER_LVL * getCiv(iCivID).getSupremeCourtLevel();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getCapital_MaxLvl(int iCivID) {
/*  822 */     return GameValues.capital.CAPITAL_MAX_LVL + (getCiv(iCivID)).civBonuses.MaximumLevelOfCapitalCity;
/*      */   }
/*      */   
/*      */   public static final float getCapital_Income(int iCivID) {
/*  826 */     return GameValues.capital.CAPITAL_INCOME_PER_LVL * getCiv(iCivID).getCapitalLevel();
/*      */   }
/*      */   
/*      */   public static final float getCapital_ProvincesMaintenance(int iCivID) {
/*  830 */     return GameValues.capital.CAPITAL_PROVINCES_MAINTENANCE_COST_PER_LVL * getCiv(iCivID).getCapitalLevel();
/*      */   }
/*      */   
/*      */   public static final float getCapital_MaxResearch(int iCivID) {
/*  834 */     return GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL * getCiv(iCivID).getCapitalLevel();
/*      */   }
/*      */   
/*      */   public static final float getCapital_Cost(int iCivID) {
/*  838 */     return GameValues.capital.CAPITAL_COST + GameValues.capital.CAPITAL_COST_PER_LVL * getCiv(iCivID).getCapitalLevel();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getAtomicBombCasualties(int iProvinceID) {
/*  844 */     return GameValues.atomic.ATOMIC_BOMB_POPULATION_CASUALTIES * Math.max(0.01F, 1.0F + (getProvince(iProvinceID)).provBonuses.CasualtiesNuclearAttacks);
/*      */   }
/*      */   
/*      */   public static final int dropAtomicBomb(int iCivID, int iProvinceID) {
/*  848 */     if (getCiv(iCivID).getNukes() > 0 && 
/*  849 */       DiplomacyManager.isAtWar(iCivID, getProvince(iProvinceID).getCivID())) {
/*  850 */       getCiv(iCivID).setNukes(getCiv(iCivID).getNukes() - 1);
/*      */       
/*  852 */       int iCasualties = getProvince(iProvinceID).atomicBombDropped();
/*      */       
/*  854 */       if (iCivID == player.iCivID || getProvince(iProvinceID).getCivID() == player.iCivID) {
/*  855 */         InGame_Info.iCivID = iCivID;
/*  856 */         InGame_Info.iCivID2 = getProvince(iProvinceID).getCivID();
/*      */         
/*  858 */         menuManager.rebuildInGame_Info(lang.get("AtomicBombing") + ": " + getProvince(iProvinceID).getProvinceName(), lang.get("Casualties") + ": " + CFG.getNumberWithSpaces("" + CFG.getPrecision2(iCasualties, 1)));
/*  859 */         InGame_Info.imgID = Images.infoAtomic;
/*      */         
/*  861 */         if (iCivID == player.iCivID) {
/*  862 */           SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.DROP_NUKE);
/*      */         }
/*      */       } 
/*      */       
/*  866 */       RendererGame.addNuke(iProvinceID);
/*      */     } 
/*      */ 
/*      */     
/*  870 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getNuclearReactor_MaxLvl(int iCivID) {
/*  876 */     return GameValues.atomic.NUCLEAR_REACTOR_MAX_LVL + (getCiv(iCivID)).civBonuses.MaximumLevelOfTheSupremeCourt;
/*      */   }
/*      */   
/*      */   public static final float getNuclearReactor_ProductionEfficiency(int iCivID) {
/*  880 */     return GameValues.atomic.NUCLEAR_REACTOR_PRODUCTION_EFFICIENCY_PER_LVL * getCiv(iCivID).getNuclearReactorLevel();
/*      */   }
/*      */   
/*      */   public static final float getNuclearReactor_AtomicBombCost(int iCivID) {
/*  884 */     return GameValues.atomic.NUCLEAR_REACTOR_ATOMIC_BOMB_COST_PER_LEVEL * getCiv(iCivID).getNuclearReactorLevel();
/*      */   }
/*      */   
/*      */   public static final float getNuclearReactor_Cost(int iCivID) {
/*  888 */     return GameValues.atomic.NUCLEAR_REACTOR_COST + GameValues.atomic.NUCLEAR_REACTOR_COST_PER_LVL * getCiv(iCivID).getNuclearReactorLevel();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getAtomicBombCost(int iCivID) {
/*  894 */     return Math.max(1.0F, (GameValues.atomic.ATOMIC_BOMB_COST + GameValues.atomic.ATOMIC_BOMB_COST_PER_ATOMIC_BOMB * (getCiv(iCivID).getNukes() + (getCiv(iCivID)).iNukesSize)) * (1.0F + getNuclearReactor_AtomicBombCost(iCivID)));
/*      */   }
/*      */   
/*      */   public static final int getAtomicBombProductionTime(int iCivID) {
/*  898 */     return (int)GameValues.atomic.ATOMIC_BOMB_PRODUCTION_TIME;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getIncreaseManpowerCost(int nProvinceID) {
/*  904 */     return Math.max(1.0F, (GameValues.manpower.INCREASE_MANPOWER_COST + getProvince(nProvinceID).getManpower() * GameValues.manpower.INCREASE_MANPOWER_COST_PER_LEVEL) * (1.0F + (getProvince(nProvinceID)).provBonuses.IncreaseManpowerCost + (getCiv(getProvince(nProvinceID).getCivID())).civBonuses.IncreaseManpowerCost / 100.0F));
/*      */   }
/*      */   
/*      */   public static float getIncreaseManpowerCostLegacy(int nProvinceID) {
/*  908 */     return Math.max(0.05F, (GameValues.manpower.INCREASE_MANPOWER_COST_LEGACY + getProvince(nProvinceID).getManpower() * GameValues.manpower.INCREASE_MANPOWER_COST_LEGACY_PER_LEVEL) * (1.0F + (getProvince(nProvinceID)).provBonuses.IncreaseManpowerCost + (getCiv(getProvince(nProvinceID).getCivID())).civBonuses.IncreaseManpowerCost / 100.0F));
/*      */   }
/*      */   
/*      */   public static int getIncreseManpowerTime(int nCivID) {
/*  912 */     return GameValues.manpower.INCREASE_MANPOWER_IN_PROVINCE_DAYS;
/*      */   }
/*      */   
/*      */   public static float getLegacyPerUniqueResources(int iCivID) {
/*  916 */     return GameValues.legacy.LEGACY_PER_UNIQUE_RESOURCE * (getCiv(iCivID)).iUniqueResources * Math.min(GameValues.legacy.LEGACY_PER_UNIQUE_RESOURCE_PER_TECHS_MAX, getCiv(iCivID).getResearchedTechnologies() * GameValues.legacy.LEGACY_PER_UNIQUE_RESOURCE_PER_TECHS);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getIncreaseTaxEfficiencyCost(int nProvinceID) {
/*  922 */     return Math.max(1.0F, (GameValues.tax.INCREASE_TAX_EFFICIENCY_COST + getProvince(nProvinceID).getTaxEfficiencyWithBonuses() * GameValues.tax.INCREASE_TAX_EFFICIENCY_COST_PER_TAX_EFFICIENCY) * (1.0F + (getProvince(nProvinceID)).provBonuses.IncreaseTaxEfficiencyCost + getCiv(getProvince(nProvinceID).getCivID()).getInflation() + (getCiv(getProvince(nProvinceID).getCivID())).civBonuses.IncreaseTaxEfficiencyCost));
/*      */   }
/*      */   
/*      */   public static float getIncreaseTaxEfficiencyCostLegacy(int nProvinceID) {
/*  926 */     return Math.max(1.0F, (GameValues.tax.INCREASE_TAX_EFFICIENCY_COST_LEGACY + getProvince(nProvinceID).getTaxEfficiencyWithBonuses() * GameValues.tax.INCREASE_TAX_EFFICIENCY_COST_LEGACY_PER_TAX) * (1.0F + (getProvince(nProvinceID)).provBonuses.IncreaseTaxEfficiencyCost + getCiv(getProvince(nProvinceID).getCivID()).getInflation() + (getCiv(getProvince(nProvinceID).getCivID())).civBonuses.IncreaseTaxEfficiencyCost));
/*      */   }
/*      */   
/*      */   public static int getIncreasTaxEfficiencyTime(int nCivID) {
/*  930 */     return GameValues.tax.INCREASE_TAX_EFFICIENCY_IN_PROVINCE_DAYS;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getIncreaseGrowthRateCost(int nProvinceID) {
/*  936 */     return Math.max(1, 
/*      */ 
/*      */         
/*  939 */         (int)((GameValues.growthRate.INCREASE_GROWTH_RATE_COST + (getProvince(nProvinceID).getGrowthRateWithBonuses() + (getProvince(nProvinceID)).iProvinceIncreaseGrowthRateSize * GameValues.growthRate.INCREASE_GROWTH_RATE_GROWTH) * GameValues.growthRate.INCREASE_GROWTH_RATE_COST_PER_GROWTH_RATE) * (((Terrain)terrainManager.terrains.get(getProvince(nProvinceID).getTerrainID())).IncreaseGrowthRateCost + (getProvince(nProvinceID)).provBonuses.IncreaseGrowthRateCost + (getCiv(getProvince(nProvinceID).getCivID())).civBonuses.IncreaseGrowthRateCost)));
/*      */   }
/*      */   
/*      */   public static int getIncreaseGrowthRateTime(int nCivID) {
/*  943 */     return GameValues.growthRate.INCREASE_GROWTH_RATE_IN_PROVINCE_DAYS;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  948 */   public static HoveredArmy hoveredArmy = new HoveredArmy();
/*  949 */   public static List<HoveredArmy> activeArmy = new ArrayList<>();
/*  950 */   public static int activeArmySize = 0;
/*      */   
/*  952 */   public static int iHoveredCapitalProvinceID = -1;
/*      */   
/*      */   public static class HoveredArmy
/*      */   {
/*      */     public String key;
/*      */     public int iCivID;
/*  958 */     public int iProvinceID = -1;
/*      */     public int iArmyID;
/*      */   }
/*      */   
/*      */   public static final void checkHoveredArmy_Fog() {
/*  963 */     if (hoveredArmy.iProvinceID >= 0 && 
/*  964 */       !getProvince(hoveredArmy.iProvinceID).getFogDrawArmy()) {
/*  965 */       hoveredArmy.iProvinceID = -1;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean invasionArmyMode = false;
/*      */ 
/*      */   
/*  974 */   public static List<Integer> invasionArmyProvinces = new ArrayList<>();
/*  975 */   public static int invasionArmyProvincesSize = 0;
/*      */   
/*      */   public static void setInvasionArmyMode() {
/*  978 */     setInvasionArmyMode(!invasionArmyMode);
/*      */   }
/*      */   
/*      */   public static void setInvasionArmyMode(boolean nInvasionArmyMode) {
/*  982 */     if (invasionArmyMode != nInvasionArmyMode) {
/*  983 */       invasionArmyMode = nInvasionArmyMode;
/*      */       
/*  985 */       invasionArmy_Clear();
/*  986 */       CFG.brushTool = false;
/*      */       
/*  988 */       menuManager.rebuildInGame_ProvinceArmy_InvasionArmy();
/*      */       
/*  990 */       if (invasionArmyMode) {
/*  991 */         InGame.drawOver = (InGameDrawOver)new InGameDrawOver_InvasionArmy();
/*      */       } else {
/*      */         
/*  994 */         InGame.drawOver = new InGameDrawOver();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void invasionArmy_AddProvince(int nProvinceID) {
/*      */     try {
/* 1001 */       if (invasionArmyProvinces.contains(Integer.valueOf(nProvinceID))) {
/*      */         return;
/*      */       }
/*      */       
/* 1005 */       if (getProvince(nProvinceID).isOccupied()) {
/* 1006 */         if (getCiv(getProvince(nProvinceID).getCivID()).getPuppetOfCivID() != player.iCivID)
/*      */         {
/*      */           return;
/*      */         
/*      */         }
/*      */       
/*      */       }
/* 1013 */       else if (!DiplomacyManager.isAtWar(player.iCivID, getProvince(nProvinceID).getCivID())) {
/*      */         return;
/*      */       } 
/*      */       
/* 1017 */       invasionArmyProvinces.add(Integer.valueOf(nProvinceID));
/* 1018 */       invasionArmyProvincesSize = invasionArmyProvinces.size();
/* 1019 */     } catch (Exception ex) {
/* 1020 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void invasionArmy_UndoProvince() {
/*      */     try {
/* 1027 */       if (invasionArmyProvincesSize > 0) {
/* 1028 */         invasionArmyProvinces.remove(invasionArmyProvincesSize - 1);
/* 1029 */         invasionArmyProvincesSize = invasionArmyProvinces.size();
/*      */       } 
/* 1031 */     } catch (Exception ex) {
/* 1032 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void invasionArmy_RemoveProvince(int nProvinceID) {
/*      */     try {
/* 1038 */       for (int i = 0; i < invasionArmyProvincesSize; i++) {
/* 1039 */         if (((Integer)invasionArmyProvinces.get(i)).intValue() == nProvinceID) {
/* 1040 */           invasionArmyProvinces.remove(i);
/* 1041 */           invasionArmyProvincesSize = invasionArmyProvinces.size();
/*      */           return;
/*      */         } 
/*      */       } 
/* 1045 */     } catch (Exception ex) {
/* 1046 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void invasionArmy_Clear() {
/* 1051 */     invasionArmyProvinces.clear();
/* 1052 */     invasionArmyProvincesSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean regroupArmyMode = false;
/*      */   
/* 1059 */   public static List<Integer> regroupArmyProvinces = new ArrayList<>();
/* 1060 */   public static List<ArmyDivision_Shadow> regroupArmyShadows = new ArrayList<>();
/* 1061 */   public static int iRegroupArmyProvincesSize = 0;
/*      */   
/* 1063 */   public static MoveUnits_RegroupLine regroupArmyLine = null;
/*      */   
/*      */   public static void setRegroupArmyMode() {
/* 1066 */     setRegroupArmyMode(!regroupArmyMode);
/*      */   }
/*      */   
/*      */   public static void setRegroupArmyMode(boolean nRegroupArmyMode) {
/* 1070 */     if (regroupArmyMode != nRegroupArmyMode) {
/* 1071 */       regroupArmyMode = nRegroupArmyMode;
/*      */       
/* 1073 */       regroupArmy_Clear();
/* 1074 */       CFG.brushTool = false;
/*      */       
/* 1076 */       menuManager.rebuildInGame_ProvinceArmy_RegroupArmy();
/*      */       
/* 1078 */       if (regroupArmyMode) {
/* 1079 */         InGame.drawOver = (InGameDrawOver)new InGameDrawOver_RegroupArmy();
/*      */       } else {
/*      */         
/* 1082 */         InGame.drawOver = new InGameDrawOver();
/* 1083 */         regroupArmyLine = null;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void regroupArmy_AddProvince(int nProvinceID) {
/*      */     try {
/* 1090 */       for (int i = 0; i < iRegroupArmyProvincesSize; i++) {
/* 1091 */         if (((Integer)regroupArmyProvinces.get(i)).intValue() == nProvinceID) {
/*      */           return;
/*      */         }
/*      */       } 
/*      */       
/* 1096 */       regroupArmyProvinces.add(Integer.valueOf(nProvinceID));
/* 1097 */       iRegroupArmyProvincesSize = regroupArmyProvinces.size();
/*      */       
/* 1099 */       regroupArmy_BuildArmyShadow();
/*      */       
/* 1101 */       regroupArmyLine = new MoveUnits_RegroupLine(regroupArmyProvinces);
/* 1102 */     } catch (Exception ex) {
/* 1103 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void regroupArmy_UndoProvince() {
/*      */     try {
/* 1109 */       if (iRegroupArmyProvincesSize > 0) {
/* 1110 */         regroupArmyProvinces.remove(iRegroupArmyProvincesSize - 1);
/* 1111 */         iRegroupArmyProvincesSize = regroupArmyProvinces.size();
/*      */         
/* 1113 */         regroupArmy_BuildArmyShadow();
/*      */         
/* 1115 */         regroupArmyLine = new MoveUnits_RegroupLine(regroupArmyProvinces);
/*      */       } 
/* 1117 */     } catch (Exception ex) {
/* 1118 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void regroupArmy_RemoveProvince(int nProvinceID) {
/*      */     try {
/* 1124 */       for (int i = 0; i < iRegroupArmyProvincesSize; i++) {
/* 1125 */         if (((Integer)regroupArmyProvinces.get(i)).intValue() == nProvinceID) {
/* 1126 */           regroupArmyProvinces.remove(i);
/* 1127 */           iRegroupArmyProvincesSize = regroupArmyProvinces.size();
/*      */           
/* 1129 */           regroupArmy_BuildArmyShadow();
/* 1130 */           regroupArmyLine = new MoveUnits_RegroupLine(regroupArmyProvinces);
/*      */           return;
/*      */         } 
/*      */       } 
/* 1134 */     } catch (Exception ex) {
/* 1135 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void regroupArmy_BuildArmyShadow() {
/*      */     try {
/* 1141 */       regroupArmyShadows.clear();
/*      */       
/* 1143 */       List<Integer> numOfArmies = new ArrayList<>(); int i;
/* 1144 */       for (i = 0; i < iRegroupArmyProvincesSize; i++) {
/* 1145 */         numOfArmies.add(Integer.valueOf(0));
/*      */       }
/*      */       
/* 1148 */       if (iRegroupArmyProvincesSize > 0) {
/* 1149 */         for (i = 0; i < activeArmySize; i++) {
/* 1150 */           ArmyPos nArmyPos = findArmy_FullCheck(((HoveredArmy)activeArmy.get(i)).iCivID, ((HoveredArmy)activeArmy.get(i)).key);
/*      */           
/* 1152 */           if (nArmyPos != null) {
/* 1153 */             regroupArmyShadows.add(new ArmyDivision_Shadow((getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).sArmy, ((Integer)regroupArmyProvinces.get(i % iRegroupArmyProvincesSize)).intValue(), ((Integer)numOfArmies.get(i % iRegroupArmyProvincesSize)).intValue()));
/*      */             
/* 1155 */             numOfArmies.set(i % iRegroupArmyProvincesSize, Integer.valueOf(((Integer)numOfArmies.get(i % iRegroupArmyProvincesSize)).intValue() + 1));
/*      */           } 
/*      */         } 
/*      */       }
/* 1159 */     } catch (Exception ex) {
/* 1160 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void regroupArmy_Move() {
/*      */     try {
/* 1166 */       if (iRegroupArmyProvincesSize > 0) {
/* 1167 */         for (int i = 0; i < activeArmySize; i++) {
/* 1168 */           ArmyPos nArmyPos = findArmy_FullCheck(((HoveredArmy)activeArmy.get(i)).iCivID, ((HoveredArmy)activeArmy.get(i)).key);
/*      */           
/* 1170 */           if (nArmyPos != null) {
/* 1171 */             int extraY = 0;
/*      */             
/*      */             try {
/* 1174 */               for (int j = 0; j < i; j++) {
/* 1175 */                 if (((HoveredArmy)activeArmy.get(i)).iProvinceID == ((HoveredArmy)activeArmy.get(j)).iProvinceID) {
/* 1176 */                   extraY++;
/*      */                 }
/*      */               } 
/* 1179 */             } catch (Exception ex) {
/* 1180 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/* 1183 */             player.playerData.invasion.removeInvasion(((HoveredArmy)activeArmy.get(i)).key);
/*      */             
/* 1185 */             getCiv(((HoveredArmy)activeArmy.get(i)).iCivID).newMove(nArmyPos.iProvinceID, ((Integer)regroupArmyProvinces.get(i % iRegroupArmyProvincesSize)).intValue(), ((HoveredArmy)activeArmy.get(i)).key, extraY, false);
/*      */           } 
/*      */         } 
/*      */       }
/*      */       
/* 1190 */       setRegroupArmyMode(false);
/*      */       
/* 1192 */       soundsManager.playMove();
/* 1193 */       if (menuManager.getVisibleInGame_ProvinceArmy()) {
/* 1194 */         menuManager.rebuildInGame_ProvinceArmy(true, true);
/*      */       }
/* 1196 */     } catch (Exception ex) {
/* 1197 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void regroupArmy_Clear() {
/* 1202 */     regroupArmyProvinces.clear();
/* 1203 */     regroupArmyShadows.clear();
/* 1204 */     iRegroupArmyProvincesSize = 0;
/*      */     
/* 1206 */     regroupArmyLine = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1211 */   public static int hoveredShipID = -1;
/*      */ 
/*      */ 
/*      */   
/* 1215 */   public static HoveredBattle hoveredBattle = new HoveredBattle();
/*      */   
/*      */   public static class HoveredBattle {
/*      */     public String key;
/* 1219 */     public int iProvinceID = -1;
/*      */   }
/*      */   
/* 1222 */   public static int hoveredSiegeID = -1;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void addActiveArmy(HoveredArmy nHA) {
/* 1227 */     for (int i = 0; i < activeArmySize; i++) {
/* 1228 */       if (((HoveredArmy)activeArmy.get(i)).key.equals(nHA.key)) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/* 1233 */     activeArmy.add(nHA);
/* 1234 */     activeArmySize = activeArmy.size();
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
/*      */   public static final boolean isAlreadyActiveArmy(String key) {
/* 1246 */     for (int i = 0; i < activeArmySize; i++) {
/* 1247 */       if (((HoveredArmy)activeArmy.get(i)).key.equals(key)) {
/* 1248 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1252 */     return false;
/*      */   }
/*      */   
/*      */   public static final void setActiveArmy(int nProvinceID, String sKey) {
/* 1256 */     clearActiveArmy();
/*      */     
/*      */     try {
/* 1259 */       int tID = getProvince(nProvinceID).getArmyKeyID(sKey);
/*      */       
/* 1261 */       if (tID >= 0) {
/* 1262 */         HoveredArmy nHA = new HoveredArmy();
/*      */         
/* 1264 */         nHA.key = (getProvince(nProvinceID).getArmy(tID)).key;
/* 1265 */         nHA.iCivID = (getProvince(nProvinceID).getArmy(tID)).civID;
/* 1266 */         nHA.iProvinceID = nProvinceID;
/* 1267 */         nHA.iArmyID = tID;
/*      */         
/* 1269 */         activeArmy.add(nHA);
/* 1270 */         activeArmySize = activeArmy.size();
/*      */       } 
/* 1272 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateActiveArmy_MoveUnits(String key, int oldProvinceID, int newProvinceID) {
/*      */     try {
/* 1279 */       if (hoveredArmy.iProvinceID == oldProvinceID) {
/* 1280 */         hoveredArmy.iProvinceID = newProvinceID;
/* 1281 */         hoveredArmy.iArmyID = getProvince(hoveredArmy.iProvinceID).getArmyKeyID(hoveredArmy.key);
/*      */         
/* 1283 */         if (hoveredArmy.iArmyID < 0) {
/* 1284 */           hoveredArmy.iProvinceID = -1;
/*      */         }
/*      */       } 
/*      */       
/* 1288 */       for (int i = 0; i < activeArmySize; i++) {
/* 1289 */         if (((HoveredArmy)activeArmy.get(i)).iProvinceID == oldProvinceID && 
/* 1290 */           ((HoveredArmy)activeArmy.get(i)).key.equals(key)) {
/* 1291 */           ((HoveredArmy)activeArmy.get(i)).iArmyID = getProvince(newProvinceID).getArmyKeyID(((HoveredArmy)activeArmy.get(i)).key);
/*      */           
/* 1293 */           if (((HoveredArmy)activeArmy.get(i)).iArmyID >= 0) {
/* 1294 */             ((HoveredArmy)activeArmy.get(i)).iProvinceID = newProvinceID;
/* 1295 */             ((HoveredArmy)activeArmy.get(i)).iArmyID = newProvinceID;
/*      */             
/* 1297 */             if (menuManager.getVisibleInGame_ProvinceArmy() && InGame_ProvinceArmy.sActiveKEY.equals(key)) {
/* 1298 */               addSimpleTask(new SimpleTask("rebuildProvinceArmy")
/*      */                   {
/*      */                     public void update() {
/* 1301 */                       Game.menuManager.rebuildInGame_ProvinceArmy(true, false);
/*      */                     }
/*      */                   });
/*      */             }
/*      */           } else {
/*      */             
/* 1307 */             activeArmy.remove(i);
/* 1308 */             activeArmySize = activeArmy.size();
/*      */             
/* 1310 */             if (activeArmySize == 0) {
/* 1311 */               menuManager.setVisibleInGame_ProvinceArmy(false);
/*      */             }
/* 1313 */             else if (menuManager.getVisibleInGame_ProvinceArmy() && InGame_ProvinceArmy.sActiveKEY.equals(key)) {
/* 1314 */               addSimpleTask(new SimpleTask("rebuildProvinceArmy")
/*      */                   {
/*      */                     public void update() {
/* 1317 */                       Game.menuManager.rebuildInGame_ProvinceArmy(true, false);
/*      */                     }
/*      */                   });
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/* 1327 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void clearActiveArmy() {
/* 1333 */     activeArmy.clear();
/* 1334 */     activeArmySize = 0;
/*      */     
/* 1336 */     setRegroupArmyMode(false);
/*      */   }
/*      */   
/*      */   public static final void removeActiveArmy(int id) {
/* 1340 */     activeArmy.remove(id);
/* 1341 */     activeArmySize = activeArmy.size();
/*      */     
/* 1343 */     if (activeArmySize == 0) {
/* 1344 */       setRegroupArmyMode(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void removeActiveArmy(String key) {
/* 1349 */     for (int i = 0; i < activeArmySize; i++) {
/* 1350 */       if (((HoveredArmy)activeArmy.get(i)).key.equals(key)) {
/* 1351 */         activeArmy.remove(i);
/* 1352 */         activeArmySize = activeArmy.size();
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean checkActiveArmy_Fog() {
/* 1361 */     boolean outUpdate = false;
/*      */     
/*      */     try {
/* 1364 */       for (int i = 0; i < activeArmySize; i++) {
/* 1365 */         if (!getProvince(((HoveredArmy)activeArmy.get(i)).iProvinceID).getFogDrawArmy()) {
/* 1366 */           activeArmy.remove(i);
/* 1367 */           activeArmySize = activeArmy.size();
/*      */           
/* 1369 */           outUpdate = true;
/*      */           
/* 1371 */           i--;
/*      */         } 
/*      */       } 
/* 1374 */     } catch (Exception ex) {
/* 1375 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1378 */     return outUpdate;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean chooseProvinceMode = false;
/*      */ 
/*      */   
/* 1386 */   public static int MAX_BELOW_ZERO_POINT_X = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1391 */   public static List<ProvinceCut> cutProvinces = null;
/*      */   
/* 1393 */   public static RegionManager regions = new RegionManager();
/*      */   
/*      */   public static boolean updateProvincesInView = true;
/*      */   
/* 1397 */   public static List<Integer> lProvincesInView = new ArrayList<>();
/* 1398 */   public static List<Integer> lSeaProvincesInView = new ArrayList<>();
/* 1399 */   public static List<Integer> lWastelandProvincesInView = new ArrayList<>();
/*      */   
/* 1401 */   public static List<Integer> lExtraProvincesInView = new ArrayList<>();
/*      */   
/* 1403 */   public static int NUM_OF_PROVINCES_IN_VIEW = 0;
/* 1404 */   public static int NUM_OF_EXTRA_PROVINCES_IN_VIEW = 0;
/* 1405 */   public static int NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
/* 1406 */   public static int NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1411 */   public static List<Civilization> lCivs = new ArrayList<>();
/* 1412 */   public static int iCivsSize = 0; public static BattleManager battleManager;
/*      */   
/*      */   public static final Civilization getNeutralCivilization() {
/* 1415 */     return new Civilization(0, "neu", 0, 251, 251, 221, -1, 0, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1425 */   public static RevolutionManager revolutionManager = new RevolutionManager();
/* 1426 */   public static RevolutionMoveUnits revolutionMoveUnits = new RevolutionMoveUnits();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1431 */   public static Player player = new Player();
/*      */   
/*      */   public static SettingsManager settingsManager;
/*      */   
/*      */   public static LanguageManager lang;
/*      */   
/*      */   protected static final void loadSettings() {
/* 1438 */     settingsManager = new SettingsManager();
/*      */     
/* 1440 */     loadSettingsDefault();
/*      */     
/*      */     try {
/* 1443 */       if (FileManager.loadFile("settings/Settings.txt").exists()) {
/* 1444 */         FileHandle fileList = FileManager.loadFile("settings/Settings.txt");
/*      */         
/* 1446 */         Json json = new Json();
/* 1447 */         settingsManager = (SettingsManager)json.fromJson(SettingsManager.class, fileList);
/*      */       } 
/* 1449 */     } catch (Exception ex) {
/* 1450 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1453 */     Map.updateDrawProvincesFlags();
/*      */   }
/*      */   public static void saveSettings() {
/*      */     FileHandle file;
/* 1457 */     Json json = SaveManager.getJson();
/*      */     
/* 1459 */     json.setElementType(LoadManager.ConfigJson.class, "Data", SettingsManager.class);
/*      */ 
/*      */     
/* 1462 */     if (FileManager.IS_MAC) {
/* 1463 */       file = Gdx.files.external("settings/Settings.txt");
/*      */     } else {
/* 1465 */       file = Gdx.files.local("settings/Settings.txt");
/*      */     } 
/* 1467 */     file.writeString(json.prettyPrint(settingsManager), false);
/*      */   }
/*      */   
/*      */   public static final void loadSettingsDefault() {
/* 1471 */     if (!CFG.isDesktop()) {
/*      */ 
/*      */ 
/*      */       
/* 1475 */       settingsManager.DOUBLE_BORDER = false;
/* 1476 */       settingsManager.SETTINGS_PROVINCE_BORDER = 2;
/* 1477 */       settingsManager.SETTINGS_PROVINCE_FLAGS = 1;
/* 1478 */       settingsManager.SETTINGS_PROVINCE_NAMES = 2;
/* 1479 */       settingsManager.CLOUDS = false;
/* 1480 */       settingsManager.SHIPS_ON_MAP = 30;
/* 1481 */       settingsManager.SETTINGS_CIV_NAMES = 1;
/* 1482 */       settingsManager.BORDER_EXTRA_WIDTH = 0.5F;
/*      */       
/* 1484 */       settingsManager.FONT_BORDER_SIZE = 84;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static final void loadLanguage() {
/* 1494 */     Init_SelectLanguage.loadLanguages();
/*      */     
/* 1496 */     lang = new LanguageManager(settingsManager.LANGUAGE_TAG);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1501 */   public static float deltaTime = Gdx.graphics.getDeltaTime();
/*      */   
/*      */   public static final void updateGame() {
/* 1504 */     deltaTime = Math.min(2.0F, Gdx.graphics.getDeltaTime() / 0.016667F);
/*      */     
/* 1506 */     ProvinceBorderManager.update();
/* 1507 */     ProvinceBorderManager.action.update();
/*      */     
/* 1509 */     if (activeArmySize > 0 || hoveredArmy.iProvinceID >= 0) {
/* 1510 */       animationHover.update();
/*      */     }
/*      */     
/* 1513 */     if (iActiveProvince >= 0 && 
/* 1514 */       getProvince(iActiveProvince).getDrawProvince()) {
/* 1515 */       activeProvince_Animation_Data.update();
/*      */     }
/*      */ 
/*      */     
/* 1519 */     selectedProvinces_Animation_Data.update();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1524 */   private static ConcurrentLinkedDeque<SimpleTask> simpleTasks = new ConcurrentLinkedDeque<>();
/*      */   
/*      */   public static class SimpleTask {
/*      */     public String taskKey;
/*      */     public int id;
/*      */     public int id2;
/*      */     
/*      */     public SimpleTask(String taskKey) {
/* 1532 */       this.taskKey = taskKey;
/*      */     }
/*      */     
/*      */     public SimpleTask(String taskKey, int id) {
/* 1536 */       this.taskKey = taskKey;
/* 1537 */       this.id = id;
/*      */     }
/*      */     
/*      */     public SimpleTask(String taskKey, int id, int id2) {
/* 1541 */       this.taskKey = taskKey;
/* 1542 */       this.id = id;
/* 1543 */       this.id2 = id2;
/*      */     }
/*      */ 
/*      */     
/*      */     public void update() {}
/*      */     
/*      */     public boolean equals(Object o) {
/* 1550 */       if (this == o) return true; 
/* 1551 */       if (!(o instanceof SimpleTask)) return false; 
/* 1552 */       SimpleTask that = (SimpleTask)o;
/*      */       
/* 1554 */       return Objects.equals(this.taskKey, that.taskKey);
/*      */     }
/*      */ 
/*      */     
/*      */     public int hashCode() {
/* 1559 */       return 0;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateSimpleTask() {
/*      */     try {
/* 1567 */       for (int i = simpleTasks.size() - 1; i >= 0; i--) {
/*      */         try {
/* 1569 */           ((SimpleTask)simpleTasks.remove()).update();
/* 1570 */         } catch (Exception ex) {
/* 1571 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/* 1574 */     } catch (Exception ex) {
/* 1575 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void addSimpleTask(SimpleTask nSimpleTask) {
/* 1580 */     if (simpleTasks.contains(nSimpleTask)) {
/*      */       return;
/*      */     }
/*      */     
/* 1584 */     simpleTasks.add(nSimpleTask);
/*      */   }
/*      */   
/*      */   public static final void addSimpleTask_First(SimpleTask nSimpleTask) {
/* 1588 */     if (simpleTasks.contains(nSimpleTask)) {
/*      */       return;
/*      */     }
/*      */     
/* 1592 */     simpleTasks.addFirst(nSimpleTask);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1597 */   public static List<Cursor> lCursors = new ArrayList<>();
/*      */   
/*      */   public static final void loadCursor(boolean resetToDefault) {
/* 1600 */     if (settingsManager.loadCursor) {
/* 1601 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/standard.png")), 0, 0));
/* 1602 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/drag.png")), 0, 0));
/* 1603 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/build.png")), 0, 0));
/* 1604 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/recruit.png")), 0, 0));
/* 1605 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/recruit2.png")), 0, 0));
/* 1606 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/x.png")), 0, 0));
/* 1607 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/plus.png")), 0, 0));
/* 1608 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/economy.png")), 0, 0));
/* 1609 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/tax.png")), 0, 0));
/* 1610 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/core.png")), 0, 0));
/* 1611 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/religion.png")), 0, 0));
/* 1612 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/populationGrowth.png")), 0, 0));
/* 1613 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/infrastructure.png")), 0, 0));
/* 1614 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/recruit3.png")), 0, 0));
/* 1615 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/economy2.png")), 0, 0));
/* 1616 */       lCursors.add(Gdx.graphics.newCursor(new Pixmap(FileManager.loadFile("gfx/cursor/nuke.png")), 0, 0));
/*      */       
/* 1618 */       Gdx.graphics.setCursor(lCursors.get(0));
/*      */     }
/* 1620 */     else if (resetToDefault) {
/* 1621 */       Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);
/*      */     } 
/*      */   }
/*      */   
/* 1625 */   public static int activeCursorID = -1;
/*      */   
/*      */   public static final void setCursorDefault() {
/* 1628 */     if (settingsManager.loadCursor && activeCursorID != 0) {
/* 1629 */       Gdx.graphics.setCursor(lCursors.get(0));
/* 1630 */       activeCursorID = 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorDrag() {
/* 1635 */     if (settingsManager.loadCursor && activeCursorID != 1) {
/* 1636 */       Gdx.graphics.setCursor(lCursors.get(1));
/* 1637 */       activeCursorID = 1;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorBuild() {
/* 1642 */     if (settingsManager.loadCursor && activeCursorID != 2) {
/* 1643 */       Gdx.graphics.setCursor(lCursors.get(2));
/* 1644 */       activeCursorID = 2;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorRecruit() {
/* 1649 */     if (settingsManager.loadCursor && activeCursorID != 3) {
/* 1650 */       if (((Game_Ages.Data_Ages)gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID > 2) {
/* 1651 */         Gdx.graphics.setCursor(lCursors.get(13));
/* 1652 */         activeCursorID = 13;
/*      */       }
/* 1654 */       else if (((Game_Ages.Data_Ages)gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID > 1) {
/* 1655 */         Gdx.graphics.setCursor(lCursors.get(4));
/* 1656 */         activeCursorID = 4;
/*      */       } else {
/* 1658 */         Gdx.graphics.setCursor(lCursors.get(3));
/* 1659 */         activeCursorID = 3;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void setCursorX() {
/* 1665 */     if (settingsManager.loadCursor && activeCursorID != 5) {
/* 1666 */       Gdx.graphics.setCursor(lCursors.get(5));
/* 1667 */       activeCursorID = 5;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorPlus() {
/* 1672 */     if (settingsManager.loadCursor && activeCursorID != 6) {
/* 1673 */       Gdx.graphics.setCursor(lCursors.get(6));
/* 1674 */       activeCursorID = 6;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorEconomy() {
/* 1679 */     if (settingsManager.loadCursor && activeCursorID != 7) {
/* 1680 */       if (((Game_Ages.Data_Ages)gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID > 2) {
/* 1681 */         Gdx.graphics.setCursor(lCursors.get(14));
/* 1682 */         activeCursorID = 14;
/*      */       } else {
/* 1684 */         Gdx.graphics.setCursor(lCursors.get(7));
/* 1685 */         activeCursorID = 7;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void setCursorTax() {
/* 1691 */     if (settingsManager.loadCursor && activeCursorID != 8) {
/* 1692 */       Gdx.graphics.setCursor(lCursors.get(8));
/* 1693 */       activeCursorID = 8;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorCore() {
/* 1698 */     if (settingsManager.loadCursor && activeCursorID != 9) {
/* 1699 */       Gdx.graphics.setCursor(lCursors.get(9));
/* 1700 */       activeCursorID = 9;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorReligion() {
/* 1705 */     if (settingsManager.loadCursor && activeCursorID != 10) {
/* 1706 */       Gdx.graphics.setCursor(lCursors.get(10));
/* 1707 */       activeCursorID = 10;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorPopulationGrowth() {
/* 1712 */     if (settingsManager.loadCursor && activeCursorID != 11) {
/* 1713 */       Gdx.graphics.setCursor(lCursors.get(11));
/* 1714 */       activeCursorID = 11;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorInfrastructure() {
/* 1719 */     if (settingsManager.loadCursor && activeCursorID != 12) {
/* 1720 */       Gdx.graphics.setCursor(lCursors.get(12));
/* 1721 */       activeCursorID = 12;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setCursorNuke() {
/* 1726 */     if (settingsManager.loadCursor && activeCursorID != 15) {
/* 1727 */       Gdx.graphics.setCursor(lCursors.get(15));
/* 1728 */       activeCursorID = 15;
/*      */     } 
/*      */   }
/*      */   public static class LoadCivilizationData { public String Tag;
/*      */     public String Name;
/*      */     public int iR;
/*      */     public int iG;
/*      */     
/*      */     public LoadCivilizationData() {
/* 1737 */       this.Name = null;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1742 */       this.GroupID = 0;
/*      */     }
/*      */     public int iB; public int ReligionID; public int GroupID; public String Wiki; }
/*      */   public static final LoadCivilizationData loadCivilization(String nTag) {
/*      */     try {
/*      */       LoadCivilizationData outCivData;
/* 1748 */       Json json = new Json();
/*      */ 
/*      */       
/* 1751 */       if (FileManager.loadFile("game/civilizations/" + nTag + ".json").exists()) {
/* 1752 */         FileHandle file = FileManager.loadFile("game/civilizations/" + nTag + ".json");
/* 1753 */         outCivData = (LoadCivilizationData)json.fromJson(LoadCivilizationData.class, file);
/*      */       }
/* 1755 */       else if (FileManager.loadFile("game/civilizations/" + ideologiesManager.getRealTag(nTag) + ".json").exists()) {
/* 1756 */         FileHandle file = FileManager.loadFile("game/civilizations/" + ideologiesManager.getRealTag(nTag) + ".json");
/* 1757 */         outCivData = (LoadCivilizationData)json.fromJson(LoadCivilizationData.class, file);
/*      */       }
/* 1759 */       else if (FileManager.loadFile("mods/GameCivs/game/civilizations/" + nTag + ".json").exists()) {
/* 1760 */         FileHandle file = FileManager.loadFile("mods/GameCivs/game/civilizations/" + nTag + ".json");
/* 1761 */         outCivData = (LoadCivilizationData)json.fromJson(LoadCivilizationData.class, file);
/*      */       }
/* 1763 */       else if (FileManager.loadFile("mods/GameCivs/game/civilizations/" + ideologiesManager.getRealTag(nTag) + ".json").exists()) {
/* 1764 */         FileHandle file = FileManager.loadFile("mods/GameCivs/game/civilizations/" + ideologiesManager.getRealTag(nTag) + ".json");
/* 1765 */         outCivData = (LoadCivilizationData)json.fromJson(LoadCivilizationData.class, file);
/*      */       } else {
/*      */         
/* 1768 */         return new LoadCivilizationData();
/*      */       } 
/*      */       
/* 1771 */       return outCivData;
/* 1772 */     } catch (GdxRuntimeException ex) {
/* 1773 */       CFG.exceptionStack((Throwable)ex);
/*      */ 
/*      */       
/* 1776 */       return new LoadCivilizationData();
/*      */     } 
/*      */   } public static final void initProvinceData() {
/*      */     int i;
/* 1780 */     for (i = 0; i < getProvincesSize(); i++) {
/* 1781 */       getProvince(i).updateBuildingLimit();
/* 1782 */       getProvince(i).updateInfrastructureMax();
/*      */     } 
/*      */     
/* 1785 */     for (i = 0; i < getProvincesSize(); i++) {
/* 1786 */       getProvince(i).updateProvinceValue();
/* 1787 */       getProvince(i).updateCityScale();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void removeCivilization(int nRemoveCivID) {
/* 1792 */     if (nRemoveCivID == 0) {
/*      */       return;
/*      */     }
/*      */     
/* 1796 */     getCiv(nRemoveCivID).getFlag().getTexture().dispose();
/* 1797 */     if (getCiv(nRemoveCivID).getCapitalProvinceID() >= 0) {
/* 1798 */       getProvince(getCiv(nRemoveCivID).getCapitalProvinceID()).setIsCapital(false);
/*      */     }
/*      */     int i;
/* 1801 */     for (i = 0; i < getProvincesSize(); i++) {
/* 1802 */       getProvince(i).clearArmiesCivID(nRemoveCivID);
/*      */     }
/*      */     
/* 1805 */     lCivs.remove(nRemoveCivID);
/* 1806 */     iCivsSize = lCivs.size();
/*      */ 
/*      */ 
/*      */     
/* 1810 */     for (i = 1; i < iCivsSize; i++) {
/* 1811 */       getCiv(i).setCivID_Just(i);
/*      */       
/* 1813 */       if (getCiv(i).getPuppetOfCivID() > nRemoveCivID) {
/* 1814 */         getCiv(i).setPuppetOfCivID(getCiv(i).getPuppetOfCivID() - 1);
/*      */       }
/* 1816 */       else if (getCiv(i).getPuppetOfCivID() == nRemoveCivID) {
/* 1817 */         getCiv(i).setPuppetOfCivID(getCiv(i).getCivID());
/*      */       } 
/*      */     } 
/*      */     
/* 1821 */     for (i = 0; i < iProvincesSize; i++) {
/* 1822 */       if (getProvince(i).getCivID() > nRemoveCivID) {
/* 1823 */         getProvince(i).setCivID_Just(getProvince(i).getCivID() - 1);
/*      */       }
/* 1825 */       else if (getProvince(i).getCivID() == nRemoveCivID) {
/* 1826 */         getProvince(i).setCivID_Just(0);
/* 1827 */         updateProvinceBorder(i);
/*      */       } 
/*      */       
/* 1830 */       for (int j = getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 1831 */         if ((getProvince(i).getArmy(j)).civID > nRemoveCivID) {
/* 1832 */           (getProvince(i).getArmy(j)).civID--;
/*      */         }
/* 1834 */         else if ((getProvince(i).getArmy(j)).civID == nRemoveCivID) {
/* 1835 */           getProvince(i).removeArmy(j);
/*      */         } 
/*      */       } 
/*      */       
/* 1839 */       getProvince(i).updateCores_AfterRemoveCiv(nRemoveCivID);
/*      */     } 
/*      */     
/*      */     try {
/* 1843 */       for (i = 0; i < alliancesSpecialSize; i++) {
/* 1844 */         ((Alliance)alliancesSpecial.get(i)).updateAfterRemoveOfCiv(nRemoveCivID);
/*      */       }
/* 1846 */     } catch (Exception ex) {
/* 1847 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1850 */     DiplomacyManager.updateAfterRemoveCiv(nRemoveCivID);
/*      */     
/* 1852 */     updateProvincesInView = true;
/* 1853 */     CivilizationRegionsManager.updateRegionsInView = true;
/*      */   }
/*      */   
/*      */   public static final boolean addCivilization(String nCivTag, int nProvinceID, boolean rebuildCores, boolean addCore, boolean isInGame, boolean updateOwnerOfProvince, boolean loadFlagLater) {
/* 1857 */     for (int i = 0; i < getCivsSize(); i++) {
/* 1858 */       if (getCiv(i).getCivTag().equals(nCivTag)) {
/* 1859 */         return false;
/*      */       }
/*      */     } 
/*      */     
/* 1863 */     LoadCivilizationData civData = loadCivilization(nCivTag);
/*      */     
/* 1865 */     if (loadFlagLater) {
/* 1866 */       lCivs.add(new Civilization(getCivsSize(), nCivTag, iCivsSize, civData.iR, civData.iG, civData.iB, nProvinceID, civData.ReligionID, civData.GroupID, true));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1873 */       ((Civilization)lCivs.get(lCivs.size() - 1)).loadScenario_A();
/*      */       
/* 1875 */       addSimpleTask(new SimpleTask("LOAD_FLAG" + lCivs.size() + CFG.extraRandomTag(), lCivs.size() - 1)
/*      */           {
/*      */             public void update() {
/* 1878 */               Game.getCiv(this.id).loadFlag();
/*      */             }
/*      */           });
/*      */     } else {
/*      */       
/* 1883 */       lCivs.add(new Civilization(getCivsSize(), nCivTag, iCivsSize, civData.iR, civData.iG, civData.iB, nProvinceID, civData.ReligionID, civData.GroupID));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1891 */     iCivsSize = lCivs.size();
/*      */     
/* 1893 */     ((Civilization)lCivs.get(iCivsSize - 1)).initTechTree();
/* 1894 */     ((Civilization)lCivs.get(iCivsSize - 1)).initGoodsProduced();
/*      */     
/* 1896 */     if (updateOwnerOfProvince) {
/* 1897 */       int tCivID = getProvince(nProvinceID).getCivID();
/*      */       
/* 1899 */       getCiv(iCivsSize - 1).addProvince(nProvinceID);
/* 1900 */       getProvince(nProvinceID).setCivID_RemoveOldAddNewToCiv(iCivsSize - 1);
/* 1901 */       getProvince(nProvinceID).setIsCapital(true);
/* 1902 */       getProvince(nProvinceID).setDrawCities(true);
/*      */       
/* 1904 */       if (tCivID > 0) {
/* 1905 */         getCiv(tCivID).removeProvince(nProvinceID);
/*      */         
/* 1907 */         addSimpleTask(new SimpleTask("buildCivilizationsRegion" + tCivID, tCivID)
/*      */             {
/*      */               public void update() {
/* 1910 */                 CivilizationRegionsManager.buildCivilizationsRegion(this.id);
/*      */               }
/*      */             });
/*      */       } 
/*      */     } 
/*      */     
/* 1916 */     return true;
/*      */   }
/*      */   
/*      */   public static final void updateProvinceBorder(int i) {
/* 1920 */     for (int j = 0; j < getProvince(i).getNeighboringProvincesSize(); j++) {
/* 1921 */       if (i < getProvince(i).getNeighboringProvinces(j)) {
/* 1922 */         getProvince(i).getProvinceBordersLandByLand(getProvince(i).getNeighboringProvinces(j)).setIsCivilizationBorder((getProvince(i).getCivID() != getProvince(getProvince(i).getNeighboringProvinces(j)).getCivID()), i);
/*      */       } else {
/*      */         
/* 1925 */         getProvince(getProvince(i).getNeighboringProvinces(j)).getProvinceBordersLandByLand(i).setIsCivilizationBorder((getProvince(i).getCivID() != getProvince(getProvince(i).getNeighboringProvinces(j)).getCivID()), getProvince(i).getNeighboringProvinces(j));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void buildProvinceIsCapital() {
/* 1932 */     for (int i = 1; i < getCivsSize(); i++) {
/* 1933 */       if (getCiv(i).getCapitalProvinceID() >= 0 && getProvince(getCiv(i).getCapitalProvinceID()).getCivID() == i) {
/* 1934 */         getProvince(getCiv(i).getCapitalProvinceID()).setIsCapital(true);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void disposeCivilizations() {
/* 1940 */     if (lCivs != null) {
/* 1941 */       clearActiveArmy();
/*      */       int i;
/* 1943 */       for (i = 0; i < getCivsSize(); i++) {
/*      */         try {
/* 1945 */           getCiv(i).disposeFlag();
/* 1946 */         } catch (Exception ex) {
/* 1947 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1952 */       for (i = 0; i < getProvincesSize(); i++) {
/* 1953 */         getProvince(i).clearData();
/*      */       }
/*      */       
/* 1956 */       lProvincesData.clear();
/* 1957 */       lProvincesData2.clear();
/* 1958 */       lProvincesData3.clear();
/* 1959 */       lProvincesData4.clear();
/* 1960 */       lProvincesData5.clear();
/* 1961 */       lProvincesData6.clear();
/* 1962 */       lProvincesData7.clear();
/* 1963 */       lProvincesData8.clear();
/* 1964 */       lProvincesData9.clear();
/* 1965 */       lProvincesData10.clear();
/* 1966 */       lProvincesPopulation.clear();
/*      */       
/* 1968 */       for (i = 0; i < getProvincesSize(); i++) {
/* 1969 */         lProvincesData.add(new ProvinceData());
/* 1970 */         lProvincesData2.add(new ProvinceData2());
/* 1971 */         lProvincesData3.add(new ProvinceData3());
/* 1972 */         lProvincesData4.add(new ProvinceData4());
/* 1973 */         lProvincesData5.add(new ProvinceData5());
/* 1974 */         lProvincesData6.add(new ProvinceData6());
/* 1975 */         lProvincesData7.add(new ProvinceData7());
/* 1976 */         lProvincesData8.add(new ProvinceData8());
/* 1977 */         lProvincesData9.add(new ProvinceData9());
/* 1978 */         lProvincesData10.add(new ProvinceData10());
/* 1979 */         lProvincesPopulation.add(new ProvinceData_Population());
/*      */       } 
/*      */       
/* 1982 */       lCivs.clear();
/* 1983 */       iCivsSize = 0;
/*      */       
/* 1985 */       WondersManager.initProvinceWonders();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void disposeCutProvinces() {
/* 1994 */     cutProvinces.clear();
/* 1995 */     cutProvinces = null;
/*      */   }
/*      */   
/*      */   public static final void loadProvincesBG() {
/* 1999 */     for (int i = 0; i < iProvincesSize; i++) {
/* 2000 */       getProvince(i).loadProvinceBG();
/*      */     }
/*      */     
/* 2003 */     disposeCutProvinces();
/*      */   }
/*      */   
/*      */   public static final void loadProvinceBG(int nProvinceID) {
/* 2007 */     getProvince(nProvinceID).loadProvinceBG();
/*      */   }
/*      */   
/* 2010 */   public static int maxWastelandLvl = 99;
/*      */   
/*      */   public static final void buildWastelandLevels() {
/*      */     try {
/* 2014 */       List<Integer> tWasteland = new ArrayList<>();
/*      */       
/* 2016 */       for (int i = 0; i < getProvincesSize(); i++) {
/* 2017 */         if (getProvince(i).getWasteland() >= 0 && !getProvince(i).getSeaProvince()) {
/* 2018 */           tWasteland.add(Integer.valueOf(i));
/* 2019 */           getProvince(i).setWasteland(0);
/*      */         } 
/*      */       } 
/*      */       
/* 2023 */       buildWastelandLevels(tWasteland, 0, tWasteland.size());
/*      */       
/* 2025 */       tWasteland.clear();
/* 2026 */       tWasteland = null;
/* 2027 */     } catch (Exception ex) {
/* 2028 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildWastelandLevels(List<Integer> tWasteland, int nLevel, int nWastelandSize) {
/*      */     try {
/* 2034 */       boolean rec = false;
/*      */       
/* 2036 */       for (int i = 0; i < nWastelandSize; i++) {
/* 2037 */         if (getProvince(((Integer)tWasteland.get(i)).intValue()).getWasteland() != nLevel || getProvince(((Integer)tWasteland.get(i)).intValue()).getNeighboringSeaProvincesSize() > 0) {
/* 2038 */           tWasteland.remove(i);
/* 2039 */           i--;
/* 2040 */           nWastelandSize = tWasteland.size();
/*      */         }
/*      */         else {
/*      */           
/* 2044 */           boolean incLevel = true;
/*      */           
/* 2046 */           for (int j = 0; j < getProvince(((Integer)tWasteland.get(i)).intValue()).getNeighboringProvincesSize(); j++) {
/* 2047 */             if (getProvince(getProvince(((Integer)tWasteland.get(i)).intValue()).getNeighboringProvinces(j)).getWasteland() < nLevel) {
/* 2048 */               incLevel = false;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/* 2053 */           if (incLevel) {
/* 2054 */             getProvince(((Integer)tWasteland.get(i)).intValue()).setWasteland(nLevel + 1);
/* 2055 */             rec = true;
/*      */           } else {
/*      */             
/* 2058 */             tWasteland.remove(i);
/* 2059 */             i--;
/* 2060 */             nWastelandSize = tWasteland.size();
/*      */           } 
/*      */         } 
/*      */       } 
/* 2064 */       if (rec && 
/* 2065 */         nLevel < maxWastelandLvl) {
/* 2066 */         buildWastelandLevels(tWasteland, nLevel + 1, nWastelandSize);
/*      */       }
/*      */     }
/* 2069 */     catch (StackOverflowError ex) {
/* 2070 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final boolean checkClosedSea(int nProvinceID) {
/* 2075 */     for (int i = 0; i < getProvince(nProvinceID).getNeighboringSeaProvincesSize(); i++) {
/* 2076 */       if (getProvince(getProvince(nProvinceID).getNeighboringSeaProvinces(i)).getLevelOfPort() == -2) {
/* 2077 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 2081 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2086 */   public static int hoveredProvinceBG_LoadedID = -1;
/* 2087 */   public static Image hoveredProvinceBG = null; private static final float HIGHLIGHTED_PROVINCES_ANIMATION_TIME = 750.0F; private static final float HIGHLIGHTED_PROVINCES_ANIMATION_TIME_BACK = 350.0F;
/*      */   
/*      */   public static final void updateProvinceBG_ActiveHoveredProvince() {
/*      */     try {
/* 2091 */       if (!GameValues.value.LOAD_SEA_PROVINCES && GameValues.value.LOAD_HOVERED_SEA_PROVINCE && 
/* 2092 */         iHoveredProvinceID >= 0 && 
/* 2093 */         getProvince(iHoveredProvinceID).getSeaProvince() && 
/* 2094 */         hoveredProvinceBG_LoadedID != iHoveredProvinceID) {
/* 2095 */         if (hoveredProvinceBG != null) {
/* 2096 */           hoveredProvinceBG.dispose();
/* 2097 */           hoveredProvinceBG = null;
/*      */           
/* 2099 */           hoveredProvinceBG_LoadedID = -1;
/*      */         } 
/*      */         
/* 2102 */         if (FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "data/" + "scales/" + ((getProvince(iHoveredProvinceID).getLevelOfPort() == -4) ? 1 : (int)(mapBG.iMapScale / mapBG.iMapExtraScale)) + "/" + iHoveredProvinceID).exists()) {
/* 2103 */           Pixmap pixmap = PixmapIO.readCIM(FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "data/" + "scales/" + ((getProvince(iHoveredProvinceID).getLevelOfPort() == -4) ? 1 : (int)(mapBG.iMapScale / mapBG.iMapExtraScale)) + "/" + iHoveredProvinceID));
/*      */ 
/*      */           
/* 2106 */           Pixmap convertedPixmap = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), Pixmap.Format.Alpha);
/* 2107 */           convertedPixmap.drawPixmap(pixmap, 0, 0);
/*      */           
/* 2109 */           hoveredProvinceBG = new Image(new Texture(convertedPixmap), Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
/*      */           
/* 2111 */           pixmap.dispose();
/* 2112 */           pixmap = null;
/*      */           
/* 2114 */           convertedPixmap.dispose();
/* 2115 */           convertedPixmap = null;
/*      */         
/*      */         }
/*      */       
/*      */       }
/*      */     
/*      */     }
/* 2122 */     catch (Exception ex) {
/* 2123 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawActiveProvince(SpriteBatch oSB) {
/* 2128 */     updateProvinceBG_ActiveHoveredProvince();
/*      */     
/* 2130 */     oSB.setShader(Renderer.shaderDefaultProvince);
/*      */     
/*      */     try {
/* 2133 */       if (mapScale.getCurrentScale() >= DRAW_INNER_BORDERS) {
/* 2134 */         if (iActiveProvince >= 0 && 
/* 2135 */           getProvince(iActiveProvince).getDrawProvince()) {
/*      */           try {
/* 2137 */             if (chooseProvinceMode) {
/* 2138 */               oSB.setColor(new Color(CFG.getColorStep(255, 55, activeProvince_Animation_Data.getColorStepID(), 30), 
/* 2139 */                     CFG.getColorStep(255, 55, activeProvince_Animation_Data.getColorStepID(), 30), 
/* 2140 */                     CFG.getColorStep(255, 55, activeProvince_Animation_Data.getColorStepID(), 30), (
/*      */                     
/* 2142 */                     getProvince(iActiveProvince).getSeaProvince() ? ((activeProvince_Animation_Data.getAlpha() + 35.0F) / 255.0F / 3.0F) : ((activeProvince_Animation_Data.getAlpha() + 35.0F) / 255.0F * fDashedLine_Percentage_HighlitedProvinceBorder / 100.0F)) / (
/* 2143 */                     (mapScale.getCurrentScale() > 1.0F) ? mapScale.getCurrentScale() : 1.0F)));
/*      */ 
/*      */ 
/*      */               
/* 2147 */               getProvince(iActiveProvince).drawProvince_ActiveProvince(oSB);
/*      */             } else {
/*      */               
/* 2150 */               if (getProvince(iActiveProvince).getSeaProvince()) {
/* 2151 */                 oSB.setColor(new Color(1.0F, 1.0F, 1.0F, activeProvince_Animation_Data.getAlpha() / 2.0F / 255.0F));
/*      */               
/*      */               }
/*      */               else {
/*      */                 
/* 2156 */                 oSB.setColor(new Color(0.96F, 0.96F, 0.94F, activeProvince_Animation_Data.getAlpha() / 255.0F / ((mapScale.getCurrentScale() > 1.0F) ? mapScale.getCurrentScale() : 1.0F)));
/*      */               } 
/*      */               
/* 2159 */               getProvince(iActiveProvince).drawProvince_ActiveProvince(oSB);
/*      */             } 
/* 2161 */           } catch (Exception exception) {}
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/* 2168 */           if (iHoveredProvinceID >= 0 && 
/* 2169 */             getProvince(iHoveredProvinceID).getDrawProvince()) {
/* 2170 */             if (!GameValues.value.LOAD_SEA_PROVINCES && getProvince(iHoveredProvinceID).getSeaProvince()) {
/* 2171 */               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (getProvince(iHoveredProvinceID).getSeaProvince() ? 0.02F : 0.05F) / ((mapScale.getCurrentScale() > 1.0F) ? mapScale.getCurrentScale() : 1.0F)));
/* 2172 */               getProvince(iHoveredProvinceID).drawProvince_ActiveProvince(oSB, hoveredProvinceBG);
/*      */             }
/* 2174 */             else if (iActiveProvince != iHoveredProvinceID) {
/*      */               try {
/* 2176 */                 oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (getProvince(iHoveredProvinceID).getSeaProvince() ? 0.02F : 0.05F) / ((mapScale.getCurrentScale() > 1.0F) ? mapScale.getCurrentScale() : 1.0F)));
/* 2177 */                 getProvince(iHoveredProvinceID).drawProvince_ActiveProvince(oSB);
/* 2178 */               } catch (Exception exception) {}
/*      */ 
/*      */             
/*      */             }
/*      */ 
/*      */ 
/*      */           
/*      */           }
/*      */         
/*      */         }
/* 2188 */         catch (Exception ex) {
/* 2189 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/* 2192 */         oSB.setColor(Color.WHITE);
/*      */       } 
/* 2194 */     } catch (Exception ex) {
/* 2195 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 2198 */     oSB.setShader(Renderer.shaderDefault);
/*      */   }
/*      */   
/*      */   protected static final void updateHoveredProvince_HoverInMapMode(int nPosX, int nPosY) {
/* 2202 */     if (menuManager.dialogMenu.getVisible()) {
/* 2203 */       provinceHover_Informations = null;
/*      */       
/*      */       return;
/*      */     } 
/* 2207 */     if (hoverManager.hoverActiveMenuTitleID >= 0) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/* 2212 */       if (iHoveredProvinceID >= 0) {
/*      */         
/* 2214 */         if (setProvinceID_IsMouseOverAProvinceID((int)(nPosX / mapScale.getCurrentScale()), (int)(nPosY / mapScale.getCurrentScale()), iHoveredProvinceID)) {
/*      */           return;
/*      */         }
/*      */         
/* 2218 */         setHoveredProvinceID(setProvinceID_HoverAProvince((int)(nPosX / mapScale.getCurrentScale()), (int)(nPosY / mapScale.getCurrentScale())));
/*      */         
/* 2220 */         if (iHoveredProvinceID < 0) {
/* 2221 */           provinceHover_Informations = null;
/*      */         }
/*      */       }
/*      */       else {
/*      */         
/* 2226 */         setHoveredProvinceID(setProvinceID_HoverAProvince((int)(nPosX / mapScale.getCurrentScale()), (int)(nPosY / mapScale.getCurrentScale())));
/*      */         
/* 2228 */         if (iHoveredProvinceID >= 0) {
/* 2229 */           MenuElement_Hover.resetAnimation();
/*      */         } else {
/*      */           
/* 2232 */           provinceHover_Informations = null;
/*      */         } 
/*      */       } 
/*      */       
/* 2236 */       provinceHover_Informations = (getProvince(iHoveredProvinceID)).drawDetails.buildHover(iHoveredProvinceID);
/* 2237 */     } catch (NullPointerException ex) {
/* 2238 */       provinceHover_Informations = null;
/* 2239 */       iHoveredProvinceID = -1;
/* 2240 */     } catch (IndexOutOfBoundsException ex) {
/* 2241 */       provinceHover_Informations = null;
/* 2242 */       iHoveredProvinceID = -1;
/*      */     } 
/*      */   }
/*      */   
/*      */   protected static final void updateHoveredProvince_Hover(int nPosX, int nPosY) {
/*      */     try {
/* 2248 */       if (menuManager.dialogMenu.getVisible()) {
/* 2249 */         provinceHover_Informations = null;
/*      */         
/*      */         return;
/*      */       } 
/* 2253 */       if (hoverManager.hoverActiveMenuTitleID >= 0) {
/*      */         return;
/*      */       }
/*      */       
/*      */       try {
/* 2258 */         if (iHoveredProvinceID >= 0) {
/*      */           
/* 2260 */           if (!getProvince(iHoveredProvinceID).getSeaProvince() && setProvinceID_IsMouseOverAProvinceID((int)(nPosX / mapScale.getCurrentScale()), (int)(nPosY / mapScale.getCurrentScale()), iHoveredProvinceID)) {
/*      */             return;
/*      */           }
/*      */           
/* 2264 */           setHoveredProvinceID(setProvinceID_HoverAProvince((int)(nPosX / mapScale.getCurrentScale()), (int)(nPosY / mapScale.getCurrentScale())));
/*      */           
/* 2266 */           if (iHoveredProvinceID < 0) {
/* 2267 */             provinceHover_Informations = null;
/*      */           }
/*      */         }
/*      */         else {
/*      */           
/* 2272 */           setHoveredProvinceID(setProvinceID_HoverAProvince((int)(nPosX / mapScale.getCurrentScale()), (int)(nPosY / mapScale.getCurrentScale())));
/*      */           
/* 2274 */           if (iHoveredProvinceID >= 0) {
/* 2275 */             MenuElement_Hover.resetAnimation();
/*      */           } else {
/*      */             
/* 2278 */             provinceHover_Informations = null;
/*      */           } 
/*      */         } 
/*      */         
/* 2282 */         ProvinceHover.provinceHoverBuild.build();
/* 2283 */       } catch (Exception ex) {
/* 2284 */         provinceHover_Informations = null;
/* 2285 */         iHoveredProvinceID = -1;
/*      */         
/* 2287 */         CFG.exceptionStack(ex);
/*      */       } 
/* 2289 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2299 */   public static float fDashedLine_Percentage_HighlitedProvinceBorder = 0.0F;
/*      */   
/*      */   public static long lDashedLineTime_Percentage_HighlitedProvinceBorder;
/*      */   
/*      */   public static boolean highlightedProvinceBorder_BackAnimation = false;
/*      */   public static boolean highlightedProvinceBorder_Update = false;
/*      */   
/*      */   public static final void updateHighlitghtProvinceBorder(SpriteBatch oSB) {
/* 2307 */     if (!highlightedProvinceBorder_Update) {
/*      */       return;
/*      */     }
/*      */     
/* 2311 */     if (highlightedProvinceBorder_BackAnimation) {
/*      */       
/* 2313 */       fDashedLine_Percentage_HighlitedProvinceBorder -= (float)(CFG.currentTimeMillis - lDashedLineTime_Percentage_HighlitedProvinceBorder) / 350.0F * 100.0F;
/*      */       
/* 2315 */       if (fDashedLine_Percentage_HighlitedProvinceBorder <= 0.0F) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2320 */         highlightedProvinceBorder_Update = false;
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/* 2325 */       lDashedLineTime_Percentage_HighlitedProvinceBorder = CFG.currentTimeMillis;
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 2330 */       fDashedLine_Percentage_HighlitedProvinceBorder += (float)(CFG.currentTimeMillis - lDashedLineTime_Percentage_HighlitedProvinceBorder) / 750.0F * 95.0F;
/*      */       
/* 2332 */       if (fDashedLine_Percentage_HighlitedProvinceBorder > 100.0F) {
/* 2333 */         fDashedLine_Percentage_HighlitedProvinceBorder = 100.0F;
/*      */ 
/*      */ 
/*      */         
/* 2337 */         highlightedProvinceBorder_Update = false;
/*      */         
/*      */         return;
/*      */       } 
/* 2341 */       lDashedLineTime_Percentage_HighlitedProvinceBorder = CFG.currentTimeMillis;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final int setProvinceID_HoverAProvince(int nPosX, int nPosY) {
/*      */     int i;
/*      */     int tPosX;
/* 2348 */     for (i = 0, tPosX = 0; i < iProvincesSize; i++) {
/* 2349 */       tPosX = (int)Math.abs(checkPosOfClickX((mapCoords.getPosX() - nPosX)));
/*      */       
/* 2351 */       if (getProvince(i).getMinX() <= tPosX && getProvince(i).getMaxX() >= tPosX && getProvince(i).getMinY() <= -mapCoords.getPosY() + nPosY && getProvince(i).getMaxY() >= -mapCoords.getPosY() + nPosY && 
/* 2352 */         pathContains(i, tPosX, -mapCoords.getPosY() + nPosY)) {
/* 2353 */         return i;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2358 */     if (Math.abs(checkPosOfClickX((mapCoords.getPosX() - nPosX))) + (-MAX_BELOW_ZERO_POINT_X * mapBG.iMapScale) / mapScale.getCurrentScale() > mapBG.getWidth()) {
/* 2359 */       for (i = 0, tPosX = 0; i < iProvincesSize; i++) {
/* 2360 */         if (getProvince(i).getBelowZero()) {
/* 2361 */           tPosX = (int)Math.abs(checkPosOfClickX((mapCoords.getPosX() - nPosX)));
/*      */           
/* 2363 */           if (getProvince(i).getMinX() <= tPosX - mapBG.getWidth() && getProvince(i).getMaxX() >= tPosX - mapBG.getWidth() && getProvince(i).getMinY() <= -mapCoords.getPosY() + nPosY && getProvince(i).getMaxY() >= -mapCoords.getPosY() + nPosY && 
/* 2364 */             pathContains(i, tPosX - mapBG.getWidth(), -mapCoords.getPosY() + nPosY)) {
/* 2365 */             return i;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 2372 */     return -1;
/*      */   }
/*      */   
/*      */   protected static final boolean setProvinceID_IsMouseOverAProvinceID(int nPosX, int nPosY, int nProvinceID) {
/* 2376 */     int tPosX = (int)Math.abs(checkPosOfClickX((mapCoords.getPosX() - nPosX)));
/*      */     
/* 2378 */     if (getProvince(nProvinceID).getMinX() <= tPosX && getProvince(nProvinceID).getMaxX() >= tPosX && getProvince(nProvinceID).getMinY() <= -mapCoords.getPosY() + nPosY && getProvince(nProvinceID).getMaxY() >= -mapCoords.getPosY() + nPosY && 
/* 2379 */       pathContains(nProvinceID, tPosX, -mapCoords.getPosY() + nPosY)) {
/* 2380 */       return true;
/*      */     }
/*      */ 
/*      */     
/* 2384 */     if (Math.abs(checkPosOfClickX((mapCoords.getPosX() - nPosX))) + (-MAX_BELOW_ZERO_POINT_X * mapBG.iMapScale) / mapScale.getCurrentScale() > mapBG.getWidth() && 
/* 2385 */       getProvince(nProvinceID).getBelowZero()) {
/* 2386 */       tPosX = (int)Math.abs(checkPosOfClickX((mapCoords.getPosX() - nPosX)));
/*      */       
/* 2388 */       if (getProvince(nProvinceID).getMinX() <= tPosX - mapBG.getWidth() && getProvince(nProvinceID).getMaxX() >= tPosX - mapBG.getWidth() && getProvince(nProvinceID).getMinY() <= -mapCoords.getPosY() + nPosY && getProvince(nProvinceID).getMaxY() >= -mapCoords.getPosY() + nPosY && 
/* 2389 */         pathContains(nProvinceID, tPosX - mapBG.getWidth(), -mapCoords.getPosY() + nPosY)) {
/* 2390 */         return true;
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2396 */     return false;
/*      */   }
/*      */   public static final int setProvinceID_Point(int nPosX, int nPosY) {
/*      */     int i;
/* 2400 */     for (i = 0; i < iProvincesSize; i++) {
/* 2401 */       if (getProvince(i).getMinX() <= nPosX && getProvince(i).getMaxX() >= nPosX && getProvince(i).getMinY() <= nPosY && getProvince(i).getMaxY() >= nPosY && 
/* 2402 */         pathContains(i, nPosX, nPosY)) {
/* 2403 */         return i;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2408 */     if (Math.abs(checkPosOfClickX(nPosX)) + (-MAX_BELOW_ZERO_POINT_X * mapBG.iMapScale) / mapScale.getCurrentScale() > mapBG.getWidth()) {
/* 2409 */       int tPosX; for (i = 0, tPosX = 0; i < iProvincesSize; i++) {
/* 2410 */         if (getProvince(i).getBelowZero()) {
/* 2411 */           tPosX = (int)Math.abs(checkPosOfClickX(nPosX));
/*      */           
/* 2413 */           if (getProvince(i).getMinX() <= tPosX - mapBG.getWidth() && getProvince(i).getMaxX() >= tPosX - mapBG.getWidth() && getProvince(i).getMinY() <= nPosY && getProvince(i).getMaxY() >= nPosY && 
/* 2414 */             pathContains(i, tPosX - mapBG.getWidth(), nPosY)) {
/* 2415 */             return i;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2422 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateProvincesInView() {
/* 2429 */     if (!updateProvincesInView) {
/*      */       return;
/*      */     }
/* 2432 */     updateProvincesInView = false;
/*      */     
/*      */     int i;
/* 2435 */     for (i = 0; i < NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2436 */       getProvince(((Integer)lProvincesInView.get(i)).intValue()).setDrawProvince(false);
/*      */     }
/*      */     
/* 2439 */     for (i = 0; i < NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 2440 */       getProvince(((Integer)lSeaProvincesInView.get(i)).intValue()).setDrawProvince(false);
/*      */     }
/*      */     
/* 2443 */     for (i = 0; i < NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/* 2444 */       getProvince(((Integer)lWastelandProvincesInView.get(i)).intValue()).setDrawProvince(false);
/*      */     }
/*      */     
/* 2447 */     for (i = 0; i < NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2448 */       getProvince(((Integer)lExtraProvincesInView.get(i)).intValue()).setDrawProvince(false);
/*      */     }
/*      */     
/* 2451 */     NUM_OF_PROVINCES_IN_VIEW = 0;
/* 2452 */     NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
/* 2453 */     NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
/* 2454 */     NUM_OF_EXTRA_PROVINCES_IN_VIEW = 0;
/*      */     
/* 2456 */     lProvincesInView.clear();
/* 2457 */     lSeaProvincesInView.clear();
/* 2458 */     lWastelandProvincesInView.clear();
/* 2459 */     lExtraProvincesInView.clear();
/*      */     
/* 2461 */     for (i = 0; i < regions.iRegionsSize; i++) {
/* 2462 */       Region region = regions.lRegions.get(i);
/*      */       
/* 2464 */       if (inViewY(region.getMinY(), region.getMaxY())) {
/* 2465 */         if (inViewX(region.getMinX(), region.getMaxX()) || inViewX2(region.getMinX(), region.getMaxX())) {
/* 2466 */           updateDrawRegionProvinces(i);
/*      */         }
/* 2468 */         else if (region.getBelowZero() && 
/* 2469 */           inViewXBelowZero(region.getMinX(), region.getMaxX())) {
/* 2470 */           updateDrawRegionProvinces(i);
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2476 */     NUM_OF_PROVINCES_IN_VIEW = lProvincesInView.size();
/* 2477 */     NUM_OF_SEA_PROVINCES_IN_VIEW = lSeaProvincesInView.size();
/* 2478 */     NUM_OF_WASTELAND_PROVINCES_IN_VIEW = lWastelandProvincesInView.size();
/* 2479 */     NUM_OF_EXTRA_PROVINCES_IN_VIEW = lExtraProvincesInView.size();
/*      */   }
/*      */ 
/*      */   
/*      */   private static final void updateDrawRegionProvinces(int iID) {
/* 2484 */     Region region = regions.lRegions.get(iID);
/*      */     
/* 2486 */     if (inViewY_WholeRegion(region.getMinY(), region.getMaxY())) {
/* 2487 */       if (inViewX_WholeRegion(region.getMinX(), region.getMaxX())) {
/* 2488 */         for (int j = 0; j < region.getProvincesSize(); j++) {
/* 2489 */           getProvince(region.getProvince(j)).setTranslateProvincePosX(mapCoords.getSecondSideOfMap_MoveX() + mapCoords.getPosX());
/*      */           
/* 2491 */           updateProvinceInViewLists(region.getProvince(j));
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/* 2496 */       if (inViewX_WholeRegion2(region.getMinX(), region.getMaxX())) {
/* 2497 */         for (int j = 0; j < region.getProvincesSize(); j++) {
/* 2498 */           getProvince(region.getProvince(j)).setTranslateProvincePosX(mapCoords.getPosX());
/*      */           
/* 2500 */           updateProvinceInViewLists(region.getProvince(j));
/*      */         } 
/*      */ 
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*      */     
/* 2508 */     for (int i = 0; i < region.getProvincesSize(); i++) {
/* 2509 */       updateDrawProvince2(region.getProvince(i));
/*      */     }
/*      */   }
/*      */   
/*      */   protected static final void updateDrawProvince2(int nProvinceID) {
/* 2514 */     if (inViewY(nProvinceID)) {
/* 2515 */       if (inViewX(nProvinceID)) {
/* 2516 */         getProvince(nProvinceID).setTranslateProvincePosX(mapCoords.getSecondSideOfMap_MoveX() + mapCoords.getPosX());
/* 2517 */         updateProvinceInViewLists(nProvinceID);
/*      */         
/*      */         return;
/*      */       } 
/* 2521 */       if (inViewX2(nProvinceID)) {
/* 2522 */         getProvince(nProvinceID).setTranslateProvincePosX(mapCoords.getPosX());
/* 2523 */         updateProvinceInViewLists(nProvinceID);
/*      */         
/*      */         return;
/*      */       } 
/* 2527 */       if (getProvince(nProvinceID).getBelowZero() && inViewXBelowZero(nProvinceID)) {
/* 2528 */         getProvince(nProvinceID).setTranslateProvincePosX(mapBG.getWidth() + mapCoords.getPosX());
/* 2529 */         updateProvinceInViewLists(nProvinceID);
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*      */     
/* 2535 */     getProvince(nProvinceID).setDrawProvince(false);
/*      */   }
/*      */   
/*      */   protected static final void updateProvinceInViewLists(int nProvinceID) {
/* 2539 */     getProvince(nProvinceID).setDrawProvince(true);
/*      */     
/* 2541 */     if (getProvince(nProvinceID).getWasteland() >= 0) {
/* 2542 */       lWastelandProvincesInView.add(Integer.valueOf(nProvinceID));
/*      */     }
/* 2544 */     else if (getProvince(nProvinceID).getSeaProvince()) {
/* 2545 */       lSeaProvincesInView.add(Integer.valueOf(nProvinceID));
/*      */     } else {
/*      */       
/* 2548 */       lProvincesInView.add(Integer.valueOf(nProvinceID));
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
/*      */   public static final void updateDrawProvince_CheckExtra(int nProvinceID) {
/* 2611 */     if (mapCoords.getSecondSideOfMap() && 
/* 2612 */       getProvince(nProvinceID).getMinX() < inViewX_CordsX && 
/* 2613 */       getProvince(nProvinceID).getMaxX() > inViewX_CordsX) {
/* 2614 */       lExtraProvincesInView.add(Integer.valueOf(nProvinceID));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void clearProvincesInView() {
/* 2621 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 2622 */       getProvince(i).setDrawProvince(false);
/*      */     }
/*      */     
/* 2625 */     NUM_OF_PROVINCES_IN_VIEW = 0;
/* 2626 */     NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
/* 2627 */     NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
/* 2628 */     NUM_OF_EXTRA_PROVINCES_IN_VIEW = 0;
/*      */     
/* 2630 */     lProvincesInView.clear();
/* 2631 */     lSeaProvincesInView.clear();
/* 2632 */     lWastelandProvincesInView.clear();
/* 2633 */     lExtraProvincesInView.clear();
/*      */   }
/*      */   
/*      */   public static final int getProvinceInViewID(int iID) {
/*      */     try {
/* 2638 */       return ((Integer)lProvincesInView.get(iID)).intValue();
/* 2639 */     } catch (Exception ex) {
/* 2640 */       CFG.exceptionStack(ex);
/*      */       
/* 2642 */       return 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final int getExtraProvinceInViewID(int iID) {
/*      */     try {
/* 2648 */       return ((Integer)lExtraProvincesInView.get(iID)).intValue();
/* 2649 */     } catch (Exception ex) {
/* 2650 */       CFG.exceptionStack(ex);
/*      */       
/* 2652 */       return 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final int getSeaProvinceInViewID(int iID) {
/*      */     try {
/* 2658 */       return ((Integer)lSeaProvincesInView.get(iID)).intValue();
/* 2659 */     } catch (Exception ex) {
/* 2660 */       CFG.exceptionStack(ex);
/*      */       
/* 2662 */       return 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final int getWastelandProvinceInViewID(int iID) {
/*      */     try {
/* 2668 */       return ((Integer)lWastelandProvincesInView.get(iID)).intValue();
/* 2669 */     } catch (Exception ex) {
/* 2670 */       CFG.exceptionStack(ex);
/*      */       
/* 2672 */       return 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void setUpdateProvincesInView(boolean nUpdateProvincesInView) {
/* 2677 */     updateProvincesInView = nUpdateProvincesInView;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2683 */   public static int inViewY_CordsY = 0;
/* 2684 */   public static int inViewY_CordsY_Height = 0;
/*      */   
/* 2686 */   public static int inViewX_CordsX = 0;
/* 2687 */   public static int inViewX_CordsX_Width = 0;
/*      */   
/*      */   public static final void updateInView_CordsXY() {
/* 2690 */     inViewY_CordsY = -mapCoords.getPosY();
/* 2691 */     inViewY_CordsY_Height = (int)(-mapCoords.getPosY() + CFG.GAME_HEIGHT / mapScale.getCurrentScale());
/*      */     
/* 2693 */     inViewX_CordsX = -mapCoords.getPosX();
/* 2694 */     inViewX_CordsX_Width = (int)(-mapCoords.getPosX() + CFG.GAME_WIDTH / mapScale.getCurrentScale());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected static final boolean inViewY(int nProvinceID) {
/* 2700 */     return (inViewY_CordsY_Height >= getProvince(nProvinceID).getMinY() && inViewY_CordsY <= getProvince(nProvinceID).getMaxY());
/*      */   }
/*      */   
/*      */   protected static final boolean inViewX(int nProvinceID) {
/* 2704 */     return (inViewX_CordsX_Width >= getProvince(nProvinceID).getMinX() + mapCoords.getSecondSideOfMap_MoveX() && inViewX_CordsX <= getProvince(nProvinceID).getMaxX() + mapCoords.getSecondSideOfMap_MoveX());
/*      */   }
/*      */   
/*      */   protected static final boolean inViewX2(int nProvinceID) {
/* 2708 */     return (inViewX_CordsX_Width >= getProvince(nProvinceID).getMinX() && inViewX_CordsX <= getProvince(nProvinceID).getMaxX());
/*      */   }
/*      */   
/*      */   protected static final boolean inViewXBelowZero(int nProvinceID) {
/* 2712 */     return (inViewX_CordsX_Width >= getProvince(nProvinceID).getMinX() + mapBG.getWidth() && inViewX_CordsX <= getProvince(nProvinceID).getMaxX() + mapBG.getWidth());
/*      */   }
/*      */   
/*      */   public static final boolean inViewY(int nMinY, int nMaxY) {
/* 2716 */     return (inViewY_CordsY_Height >= nMinY && inViewY_CordsY <= nMaxY);
/*      */   }
/*      */   
/*      */   public static final boolean inViewX(int nMinX, int nMaxX) {
/* 2720 */     return (inViewX_CordsX_Width >= nMinX + mapCoords.getSecondSideOfMap_MoveX() && inViewX_CordsX <= nMaxX + mapCoords.getSecondSideOfMap_MoveX());
/*      */   }
/*      */   
/*      */   public static final boolean inViewX2(int nMinX, int nMaxX) {
/* 2724 */     return (inViewX_CordsX_Width >= nMinX && inViewX_CordsX <= nMaxX);
/*      */   }
/*      */   
/*      */   protected static final boolean inViewXBelowZero(int nMinX, int nMaxX) {
/* 2728 */     return (inViewX_CordsX_Width >= nMinX + mapBG.getWidth() && inViewX_CordsX <= nMaxX + mapBG.getWidth());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected static final boolean inViewY_WholeRegion(int nMinY, int nMaxY) {
/* 2734 */     return (nMinY >= inViewY_CordsY && nMaxY <= inViewY_CordsY_Height);
/*      */   }
/*      */   
/*      */   protected static final boolean inViewX_WholeRegion(int nMinX, int nMaxX) {
/* 2738 */     return (nMinX + mapCoords.getSecondSideOfMap_MoveX() >= inViewX_CordsX && nMaxX + mapCoords.getSecondSideOfMap_MoveX() <= inViewX_CordsX_Width);
/*      */   }
/*      */   
/*      */   protected static final boolean inViewX_WholeRegion2(int nMinX, int nMaxX) {
/* 2742 */     return (nMinX >= inViewX_CordsX && nMaxX <= inViewX_CordsX_Width);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static final String getFogOfWarName(int i) {
/* 2749 */     switch (i) {
/*      */       case 0:
/* 2751 */         return lang.get("Off");
/*      */       case 2:
/* 2753 */         return lang.get("Discovery");
/*      */     } 
/* 2755 */     return lang.get("Classic");
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean pathContains(int nProvinceID, int nPosX, int nPosY) {
/* 2760 */     boolean output = false;
/*      */     int j = getProvince(nProvinceID).getPointsSize() - 1;
/* 2762 */     for (int i = 0, iSize = getProvince(nProvinceID).getPointsSize(); i < iSize; j = i++) {
/* 2763 */       if (((getProvince(nProvinceID).getPointsY(i) > nPosY) ? true : false) != ((getProvince(nProvinceID).getPointsY(j) > nPosY) ? true : false) && nPosX < (getProvince(nProvinceID).getPointsX(j) - getProvince(nProvinceID).getPointsX(i)) * (nPosY - getProvince(nProvinceID).getPointsY(i)) / (getProvince(nProvinceID).getPointsY(j) - getProvince(nProvinceID).getPointsY(i)) + getProvince(nProvinceID).getPointsX(i)) {
/* 2764 */         output = !output;
/*      */       }
/*      */     } 
/*      */     
/* 2768 */     return output;
/*      */   }
/*      */   
/*      */   public static final boolean pathContains_Cut(int nProvinceID, int nPosX, int nPosY) {
/* 2772 */     boolean output = false;
/*      */     
/* 2774 */     if (nPosX >= ((ProvinceCut)cutProvinces.get(nProvinceID)).iMinX * mapBG.iMapScale && nPosX <= ((ProvinceCut)cutProvinces.get(nProvinceID)).iMaxX * mapBG.iMapScale && 
/* 2775 */       nPosY >= ((ProvinceCut)cutProvinces.get(nProvinceID)).iMinY * mapBG.iMapScale && nPosY <= ((ProvinceCut)cutProvinces.get(nProvinceID)).iMaxY * mapBG.iMapScale) {
/*      */       int j = ((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsSize() - 1;
/* 2777 */       for (int i = 0, iSize = ((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsSize(); i < iSize; j = i++) {
/* 2778 */         if (((((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsY(i) > nPosY) ? true : false) != ((((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsY(j) > nPosY) ? true : false) && nPosX < (((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsX(j) - ((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsX(i)) * (nPosY - ((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsY(i)) / (((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsY(j) - ((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsY(i)) + ((ProvinceCut)cutProvinces.get(nProvinceID)).getPointsX(i)) {
/* 2779 */           output = !output;
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2786 */     return output;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final float checkPosOfClickX(float nPosX) {
/* 2791 */     if (-nPosX > mapBG.getWidth()) {
/* 2792 */       while (-nPosX > mapBG.getWidth()) {
/* 2793 */         nPosX += mapBG.getWidth();
/*      */       }
/* 2795 */     } else if (nPosX > 0.0F) {
/* 2796 */       while (nPosX > 0.0F) {
/* 2797 */         nPosX -= mapBG.getWidth();
/*      */       }
/*      */     } 
/*      */     
/* 2801 */     return nPosX;
/*      */   }
/*      */   
/*      */   public static final void centerToRandomMapPosition() {
/* 2805 */     mapScroll.stopScrollingTheMap();
/* 2806 */     mapScale.setCurrentScale(MapScale.STANDARD_SCALE);
/*      */     
/* 2808 */     Point_XY tempPointToCenterTheMap = CFG.getRandomPointToCenterTheMap();
/*      */     
/* 2810 */     mapCoords.setNewPosX(-(tempPointToCenterTheMap.getPosX() * mapBG.iMapScale - CFG.GAME_WIDTH / 2));
/* 2811 */     mapCoords.setNewPosY(-(tempPointToCenterTheMap.getPosY() * mapBG.iMapScale - CFG.GAME_HEIGHT / 2));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateCivilizationIdeology(int nCivID, String nCivTag) {
/*      */     try {
/* 2818 */       for (int i = 0; i < getCivsSize(); i++) {
/* 2819 */         if (getCiv(i).getCivTag().equals(nCivTag)) {
/*      */           return;
/*      */         }
/*      */       } 
/*      */       
/* 2824 */       LoadCivilizationData civData = loadCivilization(nCivTag);
/*      */       
/* 2826 */       getCiv(nCivID).updateCivilizationTAG(nCivTag, civData.iR, civData.iG, civData.iB);
/*      */ 
/*      */ 
/*      */       
/* 2830 */       Renderer.addSimpleTaskCivsNames(new SimpleTask("" + nCivID, nCivID)
/*      */           {
/*      */             public void update() {
/* 2833 */               CivilizationRegionsManager.buildCivilizationsRegions_TextOver(this.id);
/*      */             }
/*      */           });
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 2840 */     catch (Exception ex) {
/* 2841 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void updateCivilizationIdeology_InGame(int nCivID, String nCivTag) {
/*      */     try {
/* 2847 */       LoadCivilizationData civData = loadCivilization(nCivTag);
/*      */       
/* 2849 */       getCiv(nCivID).updateCivilizationTAG(nCivTag, civData.iR, civData.iG, civData.iB);
/*      */       
/* 2851 */       Renderer.addSimpleTaskCivsNames(new SimpleTask("" + nCivID, nCivID)
/*      */           {
/*      */             public void update() {
/* 2854 */               CivilizationRegionsManager.buildCivilizationsRegions_TextOver(this.id);
/*      */             }
/*      */           });
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 2861 */     catch (Exception ex) {
/* 2862 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Province getProvince(int ID) {
/* 2870 */     return lProvinces.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData getProvinceData(int ID) {
/* 2874 */     return lProvincesData.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData2 getProvinceData2(int ID) {
/* 2878 */     return lProvincesData2.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData3 getProvinceData3(int ID) {
/* 2882 */     return lProvincesData3.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData4 getProvinceData4(int ID) {
/* 2886 */     return lProvincesData4.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData5 getProvinceData5(int ID) {
/* 2890 */     return lProvincesData5.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData6 getProvinceData6(int ID) {
/* 2894 */     return lProvincesData6.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData7 getProvinceData7(int ID) {
/* 2898 */     return lProvincesData7.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData8 getProvinceData8(int ID) {
/* 2902 */     return lProvincesData8.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData9 getProvinceData9(int ID) {
/* 2906 */     return lProvincesData9.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData10 getProvinceData10(int ID) {
/* 2910 */     return lProvincesData10.get(ID);
/*      */   }
/*      */   
/*      */   public static final ProvinceData_Population getProvincePopulation(int ID) {
/* 2914 */     return lProvincesPopulation.get(ID);
/*      */   }
/*      */   
/*      */   public static final int getProvincesSize() {
/* 2918 */     return iProvincesSize;
/*      */   }
/*      */   
/*      */   public static final Civilization getCiv(int i) {
/*      */     try {
/* 2923 */       return lCivs.get(i);
/* 2924 */     } catch (Exception ex) {
/* 2925 */       return lCivs.get(0);
/*      */     } 
/*      */   }
/*      */   public static final int getCivID(String tag) {
/*      */     try {
/*      */       int i;
/* 2931 */       for (i = 1; i < getCivsSize(); i++) {
/* 2932 */         if (getCiv(i).getCivTag().equals(tag)) {
/* 2933 */           return i;
/*      */         }
/*      */       } 
/*      */       
/* 2937 */       for (i = 1; i < getCivsSize(); i++) {
/* 2938 */         if ((getCiv(i)).realTag.equals(tag)) {
/* 2939 */           return i;
/*      */         }
/*      */       } 
/* 2942 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/* 2946 */     return -1;
/*      */   }
/*      */   
/*      */   public static final int getCivsSize() {
/* 2950 */     return iCivsSize;
/*      */   }
/*      */   
/*      */   public final ProvinceAnimation getProvinceAnimation_Active_Data() {
/* 2954 */     return activeProvince_Animation_Data;
/*      */   }
/*      */   
/*      */   public static final int getRegionID(int nProvinceID) {
/* 2958 */     for (int i = 0; i < regions.iRegionsSize; i++) {
/* 2959 */       for (int j = 0; j < ((Region)regions.lRegions.get(i)).getProvincesSize(); j++) {
/* 2960 */         if (((Region)regions.lRegions.get(i)).getProvince(j) == nProvinceID) {
/* 2961 */           return i;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2966 */     return 0;
/*      */   }
/*      */   
/*      */   public static final int countContinentProvinces(int nContinentID) {
/* 2970 */     int out = 0;
/*      */     
/* 2972 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 2973 */       if (getProvince(i).getContinent() == nContinentID) {
/* 2974 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 2978 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int countPlayableProvince() {
/* 2984 */     int out = 0;
/*      */     
/* 2986 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 2987 */       if (!getProvince(i).getSeaProvince() && getProvince(i).getWasteland() < 0) {
/* 2988 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 2992 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getLoanValue(int iCivID) {
/* 2998 */     float out = GameValues.loan.LOAN_VALUE_MIN;
/*      */     
/* 3000 */     for (int i = 0; i < getCiv(iCivID).getNumOfProvinces(); i++) {
/* 3001 */       out += getProvince(getCiv(iCivID).getProvinceID(i)).getEconomyWithBonuses();
/*      */     }
/*      */     
/* 3004 */     return out * GameValues.loan.LOAN_VALUE_BY_ECONOMY;
/*      */   }
/*      */   
/*      */   public static float getLoanInterestValue(int iCivID) {
/* 3008 */     return getLoanValue(iCivID) * getLoanInterest(iCivID) / 100.0F * getLoanExpires_Years();
/*      */   }
/*      */   
/*      */   public static float getLoanInterest(int iCivID) {
/* 3012 */     return GameValues.loan.LOAN_DEFAULT_INTEREST * (1.0F + ((getCiv(iCivID)).civBonuses.LoanInterest + GameValues.civRank.CIV_RANK_LOAN_INTEREST[(getCiv(iCivID)).iCivRankID]) / 100.0F);
/*      */   }
/*      */   
/*      */   public static int getLoanExpires_Years() {
/* 3016 */     return GameValues.loan.LOAN_YEARS;
/*      */   }
/*      */   
/*      */   public static int getLoanExpires() {
/* 3020 */     return GameValues.loan.LOAN_DAYS * getLoanExpires_Years();
/*      */   }
/*      */   
/*      */   public static float getLoanMonthlyExpenses(float fValue) {
/* 3024 */     return fValue / (12 * getLoanExpires_Years());
/*      */   }
/*      */   
/*      */   public static int getLoanMaxNumber(int iCivID) {
/* 3028 */     return GameValues.loan.MAX_NUMBER_OF_LOANS + (getCiv(iCivID)).civBonuses.MaxNumberOfLoans;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getInflationReduceCost_Legacy(int iCivID) {
/* 3034 */     return getCiv(iCivID).getInflation() * 100.0F * GameValues.inflation.INFLATION_REDUCE_COST_LEGACY_PER_INFLATION;
/*      */   }
/*      */   
/*      */   public static int getMaxAmountOfGold(int iCivID) {
/* 3038 */     Civilization civ = getCiv(iCivID);
/*      */     
/* 3040 */     return (int)((GameValues.budget.MAX_AMOUNT_OF_GOLD_MIN + (int)civ.civBonuses.MaximumAmountOfGold + (int)(civ.fTotalIncomePerMonth * GameValues.budget.MAX_AMOUNT_OF_GOLD_PER_INCOME)) * (1.0F + civ.civBonuses.MaximumAmountOfGold_Percentage));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getResearchCost(int iCivID) {
/* 3047 */     return (getCiv(iCivID)).fResearchPerMonth * GameValues.research.RESEARCH_MAINTENANCE_COST * (1.0F + GameValues.budget.RESEARCH_LEVEL_COST[getCiv(iCivID).getResearchLevel()]);
/*      */   }
/*      */   
/*      */   public static float getResearchCost(int iCivID, float value) {
/* 3051 */     return value * GameValues.research.RESEARCH_MAINTENANCE_COST * (1.0F + GameValues.budget.RESEARCH_LEVEL_COST[getCiv(iCivID).getResearchLevel()]);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getCivilizationsInGame() {
/* 3057 */     int out = 0;
/*      */     
/* 3059 */     for (int i = 1; i < getCivsSize(); i++) {
/* 3060 */       if (getCiv(i).getNumOfProvinces() > 0) {
/* 3061 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 3065 */     return out;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class ArmyPos
/*      */   {
/*      */     public int iProvinceID;
/*      */     public int iID;
/*      */     
/*      */     public ArmyPos(int iProvinceID, int iID) {
/* 3075 */       this.iProvinceID = iProvinceID;
/* 3076 */       this.iID = iID;
/*      */     }
/*      */   }
/*      */   
/*      */   public static ArmyPos findArmy(int iCivID, String key) {
/*      */     try {
/* 3082 */       if (key != null) {
/* 3083 */         Civilization civ = getCiv(iCivID);
/*      */         
/* 3085 */         for (int i = civ.getNumOfProvinces() - 1; i >= 0; i--) {
/* 3086 */           for (int j = getProvince(civ.getProvinceID(i)).getArmySize() - 1; j >= 0; j--) {
/* 3087 */             if ((getProvince(civ.getProvinceID(i)).getArmy(j)).civID == iCivID && (getProvince(civ.getProvinceID(i)).getArmy(j)).key.equals(key)) {
/* 3088 */               return new ArmyPos(civ.getProvinceID(i), j);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/* 3093 */     } catch (Exception ex) {
/* 3094 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3097 */     return null;
/*      */   }
/*      */   
/*      */   public static ArmyPos findArmy_IncludeVassals(int iCivID, String key) {
/*      */     try {
/* 3102 */       if (key != null) {
/* 3103 */         Civilization civ = getCiv(iCivID);
/*      */         
/* 3105 */         for (int i = civ.getNumOfProvinces() - 1; i >= 0; i--) {
/* 3106 */           for (int j = getProvince(civ.getProvinceID(i)).getArmySize() - 1; j >= 0; j--) {
/* 3107 */             if ((getProvince(civ.getProvinceID(i)).getArmy(j)).civID == iCivID && (getProvince(civ.getProvinceID(i)).getArmy(j)).key.equals(key)) {
/* 3108 */               return new ArmyPos(civ.getProvinceID(i), j);
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 3113 */         for (int a = 0; a < civ.diplomacy.iVassalsSize; a++) {
/* 3114 */           for (int j = getCiv(((Vassal)civ.diplomacy.lVassals.get(a)).c).getNumOfProvinces() - 1; j >= 0; j--) {
/* 3115 */             for (int k = getProvince(getCiv(((Vassal)civ.diplomacy.lVassals.get(a)).c).getProvinceID(j)).getArmySize() - 1; k >= 0; k--) {
/* 3116 */               if ((getProvince(getCiv(((Vassal)civ.diplomacy.lVassals.get(a)).c).getProvinceID(j)).getArmy(k)).civID == iCivID && (getProvince(getCiv(((Vassal)civ.diplomacy.lVassals.get(a)).c).getProvinceID(j)).getArmy(k)).key.equals(key)) {
/* 3117 */                 return new ArmyPos(getCiv(((Vassal)civ.diplomacy.lVassals.get(a)).c).getProvinceID(j), k);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 3123 */     } catch (Exception ex) {
/* 3124 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3127 */     return null;
/*      */   }
/*      */   
/*      */   public static ArmyPos findArmy_FullCheck(int iCivID, String key) {
/*      */     try {
/* 3132 */       if (key != null) {
/* 3133 */         Civilization civ = getCiv(iCivID);
/*      */         int i;
/* 3135 */         for (i = civ.iArmyPositionSize - 1; i >= 0; i--) {
/* 3136 */           for (int j = getProvince(civ.getArmyPosition(i)).getArmySize() - 1; j >= 0; j--) {
/* 3137 */             if ((getProvince(civ.getArmyPosition(i)).getArmy(j)).civID == iCivID && (getProvince(civ.getArmyPosition(i)).getArmy(j)).key.equals(key)) {
/* 3138 */               return new ArmyPos(civ.getArmyPosition(i), j);
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 3143 */         for (i = civ.getNumOfProvinces() - 1; i >= 0; i--) {
/* 3144 */           for (int j = getProvince(civ.getProvinceID(i)).getArmySize() - 1; j >= 0; j--) {
/* 3145 */             if ((getProvince(civ.getProvinceID(i)).getArmy(j)).civID == iCivID && (getProvince(civ.getProvinceID(i)).getArmy(j)).key.equals(key)) {
/* 3146 */               return new ArmyPos(civ.getProvinceID(i), j);
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 3151 */         for (i = 0; i < getProvincesSize(); i++) {
/* 3152 */           for (int j = getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 3153 */             if ((getProvince(i).getArmy(j)).civID == iCivID && (getProvince(i).getArmy(j)).key.equals(key)) {
/* 3154 */               return new ArmyPos(i, j);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/* 3159 */     } catch (Exception ex) {
/* 3160 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3163 */     return null;
/*      */   }
/*      */   
/*      */   public static final void buildProsperity_AverageEconomy() {
/* 3167 */     for (int i = 1; i < getCivsSize(); i++) {
/* 3168 */       getCiv(i).updateProsperity_AverageEconomy();
/*      */     }
/*      */   }
/*      */   
/*      */   public static String getProsperityLevel(int iCivID) {
/* 3173 */     for (int i = 0; i < GameValues.prosperity.PROSPERITY_LEVELS_VALUE.length; i++) {
/* 3174 */       if ((getCiv(iCivID)).fProsperity_AverageEconomy < GameValues.prosperity.PROSPERITY_LEVELS_VALUE[i]) {
/* 3175 */         return lang.get(GameValues.prosperity.PROSPERITY_LEVELS[i]);
/*      */       }
/*      */     } 
/*      */     
/* 3179 */     return lang.get(GameValues.prosperity.PROSPERITY_LEVELS[GameValues.prosperity.PROSPERITY_LEVELS.length - 1]);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 3184 */   public static float iMaxDistance = 1.0F;
/* 3185 */   public static float iMaxDistanceManhattan = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 3210 */   public static MapDistance mapDistance = new MapDistance()
/*      */     {
/*      */       public float getManhattanDistance(int provA, int provB) {
/* 3213 */         return 0.0F;
/*      */       }
/*      */ 
/*      */       
/*      */       public float getDistanceFromProvinceToProvince(int provA, int provB) {
/* 3218 */         return 0.0F;
/*      */       }
/*      */     };
/*      */   
/*      */   public static final void updateMapDistance() {
/* 3223 */     if (map.isWorldMap(map.getActiveMapID())) {
/* 3224 */       mapDistance = new MapDistance()
/*      */         {
/*      */           public float getManhattanDistance(int provA, int provB) {
/* 3227 */             Province provinceA = Game.getProvince(provA);
/* 3228 */             Province provinceB = Game.getProvince(provB);
/*      */             
/* 3230 */             int xDifference = Math.abs(provinceA.getCenterX_Real() - provinceB.getCenterX_Real());
/* 3231 */             int yDifference = Math.abs(provinceA.getCenterY_Real() - provinceB.getCenterY_Real());
/*      */             
/* 3233 */             return Math.min(xDifference + yDifference, Math.abs(provinceA.getCenterX_Real() + Game.mapBG.getWidth_Real() - provinceB.getCenterX_Real()) + Math.abs(provinceA.getCenterY_Real() - provinceB.getCenterY_Real()));
/*      */           }
/*      */ 
/*      */           
/*      */           public float getDistanceFromProvinceToProvince(int provA, int provB) {
/* 3238 */             Province provinceA = Game.getProvince(provA);
/* 3239 */             Province provinceB = Game.getProvince(provB);
/*      */             
/*      */             try {
/* 3242 */               return Math.min(
/* 3243 */                   Math.min((float)Math.sqrt(Math.pow((provinceB.getCenterX_Real() + Game.mapBG.getWidth_Real() - provinceA.getCenterX_Real()), 2.0D) + Math.pow((provinceB.getCenterY_Real() - provinceA.getCenterY_Real()), 2.0D)), 
/* 3244 */                     (float)Math.sqrt(Math.pow((provinceB.getCenterX_Real() - provinceA.getCenterX_Real() + Game.mapBG.getWidth_Real()), 2.0D) + Math.pow((provinceB.getCenterY_Real() - provinceA.getCenterY_Real()), 2.0D))), 
/* 3245 */                   (float)Math.sqrt(Math.pow((provinceB.getCenterX_Real() - provinceA.getCenterX_Real()), 2.0D) + Math.pow((provinceB.getCenterY_Real() - provinceA.getCenterY_Real()), 2.0D)));
/* 3246 */             } catch (Exception ex) {
/* 3247 */               CFG.exceptionStack(ex);
/* 3248 */               return Game.iMaxDistance;
/*      */             } 
/*      */           }
/*      */         };
/*      */     } else {
/*      */       
/* 3254 */       mapDistance = new MapDistance()
/*      */         {
/*      */           public float getManhattanDistance(int provA, int provB) {
/* 3257 */             Province provinceA = Game.getProvince(provA);
/* 3258 */             Province provinceB = Game.getProvince(provB);
/*      */             
/* 3260 */             int xDifference = Math.abs(provinceA.getCenterX_Real() - provinceB.getCenterX_Real());
/* 3261 */             int yDifference = Math.abs(provinceA.getCenterY_Real() - provinceB.getCenterY_Real());
/*      */             
/* 3263 */             return (xDifference + yDifference);
/*      */           }
/*      */ 
/*      */           
/*      */           public float getDistanceFromProvinceToProvince(int provA, int provB) {
/* 3268 */             Province provinceA = Game.getProvince(provA);
/* 3269 */             Province provinceB = Game.getProvince(provB);
/*      */             
/*      */             try {
/* 3272 */               return (float)Math.sqrt(Math.pow((provinceB.getCenterX_Real() - provinceA.getCenterX_Real()), 2.0D) + Math.pow((provinceB.getCenterY_Real() - provinceA.getCenterY_Real()), 2.0D));
/* 3273 */             } catch (Exception ex) {
/* 3274 */               CFG.exceptionStack(ex);
/* 3275 */               return Game.iMaxDistance;
/*      */             } 
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */   
/*      */   public static float getManhattanDistance(int provA, int provB) {
/* 3283 */     return mapDistance.getManhattanDistance(provA, provB);
/*      */   }
/*      */   
/*      */   public static final float getManhattanDistance_PercOfMax(int provA, int provB) {
/* 3287 */     return getManhattanDistance(provA, provB) / iMaxDistanceManhattan;
/*      */   }
/*      */   
/*      */   public static final float getDistanceFromProvinceToProvince(int provA, int provB) {
/*      */     try {
/* 3292 */       Province provinceA = getProvince(provA);
/* 3293 */       Province provinceB = getProvince(provB);
/*      */       
/* 3295 */       return mapDistance.getDistanceFromProvinceToProvince(provA, provB);
/* 3296 */     } catch (Exception ex) {
/* 3297 */       return iMaxDistance;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final float getDistanceFromProvinceToProvince_Simpler(int provA, int provB) {
/* 3302 */     Province provinceA = getProvince(provA);
/* 3303 */     Province provinceB = getProvince(provB);
/*      */     
/*      */     try {
/* 3306 */       return (float)Math.sqrt(Math.pow((provinceB.getCenterX_Real() - provinceA.getCenterX_Real()), 2.0D) + Math.pow((provinceB.getCenterY_Real() - provinceA.getCenterY_Real()), 2.0D));
/* 3307 */     } catch (Exception ex) {
/* 3308 */       CFG.exceptionStack(ex);
/* 3309 */       return iMaxDistance;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final float getDistance_PercOfMax(int provA, int provB) {
/* 3314 */     return getDistanceFromProvinceToProvince(provA, provB) / iMaxDistance;
/*      */   }
/*      */   
/*      */   public static final float getDistance_PercOfMax_Simpler(int provA, int provB) {
/* 3318 */     return getDistanceFromProvinceToProvince_Simpler(provA, provB) / iMaxDistance;
/*      */   }
/*      */   
/*      */   public static final float getDistanceFromAToB_Km(int provA, int provB) {
/* 3322 */     return getDistanceFromProvinceToProvince(provA, provB) * ((Map_Data)map.lMaps.get(map.getActiveMapID())).mapData.DistanceKm;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void buildDistanceToCapital() {
/* 3328 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 3329 */       getProvince(i).buildDistanceToCapital();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static class VassalsToRelease
/*      */   {
/*      */     public int iCivID;
/* 3337 */     public int iNumOfProvinces = 0;
/*      */     
/*      */     public VassalsToRelease(int iCivID, int iNumOfProvinces) {
/* 3340 */       this.iCivID = iCivID;
/* 3341 */       this.iNumOfProvinces = iNumOfProvinces;
/*      */     }
/*      */   }
/*      */   
/*      */   public static List<VassalsToRelease> getVassalsToRelease(int civID) {
/* 3346 */     List<VassalsToRelease> out = new ArrayList<>();
/*      */     
/* 3348 */     for (int i = 0; i < getCiv(civID).getNumOfProvinces(); i++) {
/* 3349 */       for (int j = 0; j < (getProvince(getCiv(civID).getProvinceID(i))).iCoresSize; j++) {
/* 3350 */         if (getCiv(getProvince(getCiv(civID).getProvinceID(i)).getCore(j)).getNumOfProvinces() == 0) {
/* 3351 */           boolean found = false;
/*      */           
/* 3353 */           for (int k = out.size() - 1; k >= 0; k--) {
/* 3354 */             if (((VassalsToRelease)out.get(k)).iCivID == getProvince(getCiv(civID).getProvinceID(i)).getCore(j)) {
/* 3355 */               ((VassalsToRelease)out.get(k)).iNumOfProvinces++;
/* 3356 */               found = true;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/* 3361 */           if (!found) {
/* 3362 */             out.add(new VassalsToRelease(getProvince(getCiv(civID).getProvinceID(i)).getCore(j), 1));
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 3368 */     return out;
/*      */   }
/*      */   
/*      */   public static List<Integer> getVassalsToRelease_Provinces(int civID, int releaseCivID) {
/* 3372 */     List<Integer> out = new ArrayList<>();
/*      */     
/* 3374 */     for (int i = 0; i < getCiv(civID).getNumOfProvinces(); i++) {
/* 3375 */       for (int j = 0; j < (getProvince(getCiv(civID).getProvinceID(i))).iCoresSize; j++) {
/* 3376 */         if (getProvince(getCiv(civID).getProvinceID(i)).getCore(j) == releaseCivID && getCiv(getProvince(getCiv(civID).getProvinceID(i)).getCore(j)).getNumOfProvinces() == 0) {
/* 3377 */           out.add(Integer.valueOf(getCiv(civID).getProvinceID(i)));
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/* 3383 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<String> loadSuggestedCivs(int provinceID) {
/* 3389 */     List<String> out = new ArrayList<>();
/*      */     
/* 3391 */     if (FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + provinceID + ".txt").exists()) {
/* 3392 */       FileHandle file = FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + provinceID + ".txt");
/* 3393 */       String sOwners = file.readString();
/* 3394 */       String[] sRes = sOwners.split(";");
/*      */       
/* 3396 */       for (int a = 0; a < sRes.length; a++) {
/* 3397 */         out.add(sRes[a]);
/*      */       }
/*      */     } 
/*      */     
/* 3401 */     return out;
/*      */   }
/*      */   
/*      */   public static void buildSuggestedCivs_ToSmallerMap_OnlyToConvert() {
/* 3405 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 3406 */       if (getProvince(i).getCitiesSize() > 0 && FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + i + ".txt").exists()) {
/* 3407 */         FileHandle file = FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + i + ".txt");
/* 3408 */         String sOwners = file.readString();
/* 3409 */         String[] sRes = sOwners.split(";");
/*      */         
/* 3411 */         for (int a = 0; a < sRes.length; a++) {
/* 3412 */           FileHandle fileWrite = Gdx.files.local("map/" + map.getFile_ActiveMap_Path() + "SUGGESTED_TEST.txt");
/* 3413 */           fileWrite.writeString((getProvince(i).getCity(0).getPosX() / mapBG.iMapScale) + ";" + (getProvince(i).getCity(0).getPosY() / mapBG.iMapScale) + ";" + sRes[a] + ";", true);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void generateSuggestedCivs_ToSmallerMap_OnlyToConvert() {
/* 3420 */     FileHandle file = FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "SUGGESTED_TEST.txt");
/* 3421 */     String sOwners = file.readString();
/* 3422 */     String[] sRes = sOwners.split(";");
/*      */     
/* 3424 */     for (int a = 0; a < sRes.length; a += 3) {
/* 3425 */       int tx = Integer.parseInt(sRes[a]) * mapBG.iMapScale;
/* 3426 */       int ty = Integer.parseInt(sRes[a + 1]) * mapBG.iMapScale;
/*      */       
/* 3428 */       for (int j = 0; j < getProvincesSize(); j++) {
/* 3429 */         if (getProvince(j).getMinX() <= tx && getProvince(j).getMaxX() >= tx && 
/* 3430 */           getProvince(j).getMinY() <= ty && getProvince(j).getMaxY() >= ty)
/*      */         {
/* 3432 */           if (pathContains(j, tx, ty)) {
/*      */             
/* 3434 */             if (FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + j + ".txt").exists()) {
/* 3435 */               FileHandle file2 = FileManager.loadFile("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + j + ".txt");
/* 3436 */               String sOwners2 = file2.readString();
/*      */               
/* 3438 */               String[] sRes3 = sOwners2.split(";");
/*      */               
/* 3440 */               boolean add = true;
/*      */               
/* 3442 */               for (int az = 0; az < sRes3.length; az++) {
/* 3443 */                 if (sRes3[az].equals(sRes[a + 2])) {
/* 3444 */                   add = false;
/*      */                 }
/*      */               } 
/*      */               
/* 3448 */               if (add) {
/* 3449 */                 FileHandle fileHandle = Gdx.files.local("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + j + ".txt");
/* 3450 */                 fileHandle.writeString(sRes[a + 2] + ";", true);
/*      */               } 
/*      */               break;
/*      */             } 
/* 3454 */             FileHandle fileWrite = Gdx.files.local("map/" + map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + j + ".txt");
/* 3455 */             fileWrite.writeString(sRes[a + 2] + ";", false);
/*      */             break;
/*      */           } 
/*      */         }
/*      */       } 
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
/*      */   public static void updateDrawArmy() {
/* 3474 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 3475 */       getProvince(i).updateDrawArmy();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void dispose() {
/* 3482 */     map.dispose();
/* 3483 */     mapBG.dispose();
/*      */   }
/*      */   
/*      */   public static interface MapDistance {
/*      */     float getManhattanDistance(int param1Int1, int param1Int2);
/*      */     
/*      */     float getDistanceFromProvinceToProvince(int param1Int1, int param1Int2);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Game.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */