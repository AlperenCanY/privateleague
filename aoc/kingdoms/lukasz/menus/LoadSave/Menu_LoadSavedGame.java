/*     */ package aoc.kingdoms.lukasz.menus.LoadSave;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Colonization.AI_Colonization;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSavedGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobbyCreate;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Menu_LoadSavedGame
/*     */   extends Menu
/*     */ {
/*  36 */   public int iStepID = 0;
/*  37 */   public int iNumOfSteps = 250;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String loadingName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Menu_LoadSavedGame() {
/*  49 */     this.loadingName = "";
/*     */     this.iStepID = 0;
/*     */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     setLoadText(Game.lang.get("Loading") + " #1");
/*     */   } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  55 */     loadAction();
/*  56 */     if (InitGame.background != null) {
/*  57 */       oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  58 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  60 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.iStepID / this.iNumOfSteps * 0.25F));
/*  61 */       InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/*  64 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + this.iStepID / this.iNumOfSteps * 0.05F));
/*     */       
/*  66 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  68 */       InitGame.background.getTexture().bind(1);
/*  69 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  71 */       Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/*  73 */       oSB.flush();
/*  74 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  76 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  79 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  80 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  81 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  82 */     oSB.setColor(Color.WHITE);
/*     */     
/*  84 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  86 */     Renderer.drawLoading(oSB, iTranslateX, iTranslateY, 0.12F + 0.88F * this.iStepID / this.iNumOfSteps);
/*     */     
/*  88 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.loadingName, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */   }
/*     */   
/*     */   public void setLoadText(String sText) {
/*  92 */     this.loadingName = sText;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadAction() {
/*     */     try {
/*  99 */       setLoadText(Game.lang.get("Loading") + " #" + (this.iStepID + 2));
/*     */ 
/*     */       
/* 102 */       switch (this.iStepID) {
/*     */         case 0:
/* 104 */           Game.mapScenarios.clearData();
/*     */           
/* 106 */           Menu_LoadSavingGame.SAVE_FILE_ID = 0;
/*     */           break;
/*     */         
/*     */         case 1:
/* 110 */           LoadSavedGameManager.loadSave_Details();
/*     */           break;
/*     */         
/*     */         case 2:
/* 114 */           LoadSavedGameManager.loadSave_Civs();
/*     */           break;
/*     */         
/*     */         case 3:
/* 118 */           Game.mapScenarios.loadScenario_3_A();
/*     */           break;
/*     */         
/*     */         case 4:
/* 122 */           Game.mapScenarios.loadScenario_3_B();
/*     */           break;
/*     */         
/*     */         case 5:
/* 126 */           LoadSavedGameManager.loadSave_Civs2();
/*     */           break;
/*     */         
/*     */         case 6:
/* 130 */           LoadSavedGameManager.loadSave_Civs3();
/*     */           break;
/*     */         
/*     */         case 7:
/* 134 */           LoadSavedGameManager.loadSave_Civs4();
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 8:
/* 141 */           LoadSavedGameManager.loadSave_InitCivsData();
/*     */           break;
/*     */         
/*     */         case 9:
/* 145 */           LoadSavedGameManager.loadSave_CivsUnlockedTechnologies();
/*     */           break;
/*     */         
/*     */         case 10:
/* 149 */           LoadSavedGameManager.loadSave_CivsLaws();
/*     */           break;
/*     */         
/*     */         case 11:
/* 153 */           LoadSavedGameManager.loadSave_CivsUnlockedAdvantages();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 12:
/* 158 */           LoadSavedGameManager.loadSave_BuildTechTree();
/*     */           break;
/*     */         
/*     */         case 13:
/* 162 */           Game.initProvinceData();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 17:
/* 168 */           LoadSavedGameManager.loadSave_ProvinceData();
/*     */           break;
/*     */         
/*     */         case 18:
/* 172 */           LoadSavedGameManager.loadSave_ProvinceData2();
/*     */           break;
/*     */         
/*     */         case 19:
/* 176 */           LoadSavedGameManager.loadSave_ProvinceData3();
/*     */           break;
/*     */         
/*     */         case 20:
/* 180 */           LoadSavedGameManager.loadSave_ProvinceData4();
/*     */           break;
/*     */         
/*     */         case 21:
/* 184 */           LoadSavedGameManager.loadSave_ProvinceData5();
/*     */           break;
/*     */         
/*     */         case 22:
/* 188 */           LoadSavedGameManager.loadSave_ProvinceData6();
/*     */           break;
/*     */         
/*     */         case 23:
/* 192 */           LoadSavedGameManager.loadSave_ProvinceData7();
/*     */           break;
/*     */         
/*     */         case 24:
/* 196 */           LoadSavedGameManager.loadSave_ProvinceData8();
/*     */           break;
/*     */         
/*     */         case 25:
/* 200 */           LoadSavedGameManager.loadSave_ProvinceData9();
/*     */           break;
/*     */         
/*     */         case 26:
/* 204 */           LoadSavedGameManager.loadSave_ProvinceData10();
/*     */           break;
/*     */         
/*     */         case 27:
/* 208 */           LoadSavedGameManager.buildProvinceCores();
/*     */           break;
/*     */         
/*     */         case 28:
/* 212 */           SiegeManager.buildProvinceUnderSiege_Load();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 29:
/* 217 */           Game.buildProvinceIsCapital();
/*     */           break;
/*     */         
/*     */         case 30:
/* 221 */           Game.mapScenarios.loadScenario_7();
/*     */           break;
/*     */         
/*     */         case 31:
/* 225 */           Game.buildWastelandLevels();
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 33:
/* 232 */           LoadSavedGameManager.loadSave_Population();
/*     */           break;
/*     */         
/*     */         case 34:
/* 236 */           LoadSavedGameManager.buildProvincePopulationData();
/*     */           break;
/*     */         
/*     */         case 35:
/* 240 */           Game.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegions")
/*     */               {
/*     */                 public void update() {
/* 243 */                   CivilizationRegionsManager.buildCivilizationsRegions();
/*     */                 }
/*     */               });
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 42:
/* 252 */           LoadSavedGameManager.loadSave_CivsResearchProgress();
/*     */           break;
/*     */         
/*     */         case 43:
/* 256 */           LoadSavedGameManager.loadSave_CivsLegacies();
/*     */           break;
/*     */         
/*     */         case 44:
/* 260 */           LoadSavedGameManager.loadSave_CivsLoans();
/*     */           break;
/*     */         
/*     */         case 45:
/* 264 */           Menu_LoadSavingGame.SAVE_FILE_ID = 0;
/*     */           break;
/*     */         
/*     */         case 46:
/* 268 */           if (LoadSavedGameManager.loadSave_ProvincesBuildings(Menu_LoadSavingGame.SAVE_FILE_ID++)) {
/*     */             return;
/*     */           }
/*     */           break;
/*     */         
/*     */         case 47:
/* 274 */           Menu_LoadSavingGame.SAVE_FILE_ID = 0;
/*     */           
/* 276 */           LoadSavedGameManager.loadSave_ProvinceConstructionBuilding();
/*     */           break;
/*     */         
/*     */         case 48:
/* 280 */           LoadSavedGameManager.loadSave_ProvinceInvestDaysLeft();
/*     */           break;
/*     */         
/*     */         case 49:
/* 284 */           LoadSavedGameManager.loadSave_ProvinceInvestTax();
/*     */           break;
/*     */         
/*     */         case 50:
/* 288 */           LoadSavedGameManager.loadSave_ProvinceInvestManpower();
/*     */           break;
/*     */         
/*     */         case 51:
/* 292 */           LoadSavedGameManager.loadSave_ProvinceInvestGrowthRate();
/*     */           break;
/*     */         
/*     */         case 52:
/* 296 */           LoadSavedGameManager.loadSave_ProvinceInvestInfrastructure();
/*     */           break;
/*     */         
/*     */         case 53:
/* 300 */           LoadSavedGameManager.loadSave_ProvinceCoreCreation();
/*     */           break;
/*     */         
/*     */         case 54:
/* 304 */           LoadSavedGameManager.loadSave_ProvinceReligionConversion();
/*     */           break;
/*     */         
/*     */         case 55:
/* 308 */           LoadSavedGameManager.loadSave_ProvinceWonderConstruction();
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 59:
/* 316 */           LoadSavedGameManager.loadSave_CivsTemporaryBonuses();
/*     */           break;
/*     */         
/*     */         case 60:
/* 320 */           LoadSavedGameManager.loadSave_CivsGoldenAges();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 62:
/* 326 */           LoadSavedGameManager.loadSave_CivsRulers();
/*     */           break;
/*     */         
/*     */         case 63:
/* 330 */           LoadSavedGameManager.loadSave_CivsRulers_Bonuses();
/*     */           break;
/*     */         
/*     */         case 64:
/* 334 */           LoadSavedGameManager.loadSave_CivsAdvisorsAdmBonuses();
/*     */           break;
/*     */         
/*     */         case 65:
/* 338 */           LoadSavedGameManager.loadSave_CivsAdvisorsAdm();
/*     */           break;
/*     */         
/*     */         case 67:
/* 342 */           LoadSavedGameManager.loadSave_CivsAdvisorsEconomyBonuses();
/*     */           break;
/*     */         
/*     */         case 68:
/* 346 */           LoadSavedGameManager.loadSave_CivsAdvisorsEconomy();
/*     */           break;
/*     */         
/*     */         case 69:
/* 350 */           LoadSavedGameManager.loadSave_CivsAdvisorsInnovationBonuses();
/*     */           break;
/*     */         
/*     */         case 70:
/* 354 */           LoadSavedGameManager.loadSave_CivsAdvisorsInnovation();
/*     */           break;
/*     */         
/*     */         case 71:
/* 358 */           LoadSavedGameManager.loadSave_CivsAdvisorsMilitaryBonuses();
/*     */           break;
/*     */         
/*     */         case 72:
/* 362 */           LoadSavedGameManager.loadSave_CivsAdvisorsMilitary();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 73:
/* 367 */           LoadSavedGameManager.loadSave_CivsGeneralsNotAssigned();
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 75:
/* 374 */           if (LoadSavedGameManager.loadSave_ProvincesArmy_MoreFiles(Menu_LoadSavingGame.SAVE_FILE_ID++)) {
/*     */             return;
/*     */           }
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 77:
/* 382 */           LoadSavedGameManager.loadSave_CivsRecruitArmyCreate();
/*     */           break;
/*     */         
/*     */         case 78:
/* 386 */           LoadSavedGameManager.loadSave_CivsRecruitArmy();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 80:
/* 392 */           LoadSavedGameManager.loadSave_MapPlagues();
/*     */           break;
/*     */         
/*     */         case 81:
/* 396 */           LoadSavedGameManager.loadSave_ProvincesPlagues();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 90:
/* 402 */           LoadSavedGameManager.loadSave_CivsEventsVariables();
/*     */           break;
/*     */         
/*     */         case 91:
/* 406 */           LoadSavedGameManager.loadSave_CivsEventsVariables2();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 95:
/* 411 */           LoadSavedGameManager.loadSave_CivsEventsData();
/*     */           break;
/*     */         
/*     */         case 96:
/* 415 */           LoadSavedGameManager.loadSave_CivsEventsData2();
/*     */           break;
/*     */         
/*     */         case 97:
/* 419 */           LoadSavedGameManager.loadSave_CivsEventsData3();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 105:
/* 425 */           LoadSavedGameManager.loadSaveWars();
/*     */           break;
/*     */         
/*     */         case 106:
/* 429 */           LoadSavedGameManager.loadSaveWars_BuildData();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 110:
/* 434 */           LoadSavedGameManager.loadSaveRelations();
/*     */           break;
/*     */         
/*     */         case 111:
/* 438 */           LoadSavedGameManager.loadSaveRelations2();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 115:
/* 443 */           LoadSavedGameManager.loadSaveAlliances();
/*     */           break;
/*     */         
/*     */         case 116:
/* 447 */           LoadSavedGameManager.loadSaveDefensive();
/*     */           break;
/*     */         
/*     */         case 117:
/* 451 */           LoadSavedGameManager.loadSaveTruce();
/*     */           break;
/*     */         
/*     */         case 118:
/* 455 */           LoadSavedGameManager.loadSaveNonAggression();
/*     */           break;
/*     */         
/*     */         case 119:
/* 459 */           LoadSavedGameManager.loadSaveMilitaryAccess();
/*     */           break;
/*     */         
/*     */         case 120:
/* 463 */           LoadSavedGameManager.loadSaveGuarantee();
/*     */           break;
/*     */         
/*     */         case 121:
/* 467 */           LoadSavedGameManager.loadSaveRivals();
/*     */           break;
/*     */         
/*     */         case 122:
/* 471 */           LoadSavedGameManager.loadSaveRelationsImprove();
/*     */           break;
/*     */         
/*     */         case 123:
/* 475 */           LoadSavedGameManager.loadSaveRelationsDamage();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 124:
/* 481 */           LoadSavedGameManager.loadSave_AllianceSpecial();
/*     */           break;
/*     */         
/*     */         case 125:
/* 485 */           Game.loadAlliancesSpecial_Images();
/*     */           break;
/*     */         
/*     */         case 126:
/* 489 */           MapScenarios.buildAlliancesSpecial();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 127:
/* 494 */           LoadSavedGameManager.loadSave_CivsNukesProduction();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 129:
/* 499 */           MapScenarios.buildCivData_Load();
/*     */           break;
/*     */         
/*     */         case 130:
/* 503 */           MapScenarios.buildVassals();
/*     */           break;
/*     */ 
/*     */ 
/*     */         
/*     */         case 135:
/* 509 */           LoadSavedGameManager.loadSave_Vassals();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 140:
/* 514 */           LoadSavedGameManager.loadSave_UpdatePlayersCivID();
/*     */           break;
/*     */         
/*     */         case 141:
/* 518 */           LoadSavedGameManager.loadPlayer_Data();
/*     */           break;
/*     */         
/*     */         case 142:
/* 522 */           LoadSavedGameManager.loadPlayer_Stats();
/*     */           break;
/*     */         
/*     */         case 143:
/* 526 */           LoadSavedGameManager.loadPlayer_Stats2();
/*     */           break;
/*     */         
/*     */         case 144:
/* 530 */           LoadSavedGameManager.loadPlayer_Stats3();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 150:
/* 535 */           Game.mapScenarios.loadScenario_60();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 154:
/* 540 */           Game.mapScenarios.loadScenario_62(false);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 158:
/* 545 */           Game.mapScenarios.loadScenario_64();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 175:
/* 550 */           LoadSavedGameManager.loadSave_MapBattles();
/*     */           break;
/*     */         
/*     */         case 176:
/* 554 */           LoadSavedGameManager.loadSave_MapBattles_Update();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 180:
/* 559 */           LoadSavedGameManager.loadSave_CivsMoveUnits();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 185:
/* 564 */           ResourcesManager.updateWorldResourcesProduced(true);
/*     */           break;
/*     */         
/*     */         case 186:
/* 568 */           ResourcesManager.initUniqueCivsGoods();
/*     */           
/* 570 */           Game.buildDistanceToCapital();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 188:
/* 575 */           Game.mapScenarios.buildCivsGovernmentBuildings_LoadSavedGame();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 190:
/* 580 */           MapScenarios.buildManpower();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 191:
/* 585 */           CivilizationRanking.buildCivilizationRanking();
/*     */           break;
/*     */         
/*     */         case 192:
/* 589 */           Game.mapCities.updateCities();
/*     */           break;
/*     */         
/*     */         case 193:
/* 593 */           Game.mapScenarios.loadScenario_48();
/*     */           break;
/*     */         
/*     */         case 194:
/* 597 */           MapScenarios.buildArmyPosition();
/*     */           break;
/*     */         
/*     */         case 195:
/* 601 */           MapScenarios.buildCivsStability();
/*     */           break;
/*     */         
/*     */         case 196:
/* 605 */           MapScenarios.buildIncome();
/*     */           break;
/*     */         
/*     */         case 197:
/* 609 */           LoadSavedGameManager.loadSave_UpdateDiplomacyPerMonth();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 198:
/* 614 */           LoadSavedGameManager.buildProvinceData();
/*     */           break;
/*     */         
/*     */         case 199:
/* 618 */           LoadSavedGameManager.loadSave_InitCivsData_CoresReligionGenerals();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 200:
/* 623 */           Game.mapScenarios.loadScenario_56();
/*     */           break;
/*     */         
/*     */         case 201:
/* 627 */           Game.mapScenarios.loadScenario_57();
/*     */           break;
/*     */         
/*     */         case 205:
/* 631 */           Game.mapScenarios.loadScenario_58();
/*     */           break;
/*     */         
/*     */         case 207:
/* 635 */           Game.mapScenarios.loadScenario_59();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 208:
/* 640 */           MapScenarios.buildCivData_Load2();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 209:
/* 645 */           LoadSavedGameManager.loadSave_Rebels();
/*     */           break;
/*     */         
/*     */         case 212:
/* 649 */           LoadSavedGameManager.loadSave_RebelsMoveUnits();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 215:
/* 654 */           LoadSavedGameManager.loadSave_AI_Merge();
/*     */           break;
/*     */         
/*     */         case 218:
/* 658 */           LoadSavedGameManager.loadSave_AI_CreateNewArmy();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 220:
/* 663 */           LoadSavedGameManager.loadSave_AI_Diplomacy();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 222:
/* 668 */           LoadSavedGameManager.loadBuildColonization();
/*     */           break;
/*     */         
/*     */         case 224:
/* 672 */           LoadSavedGameManager.loadBuild_ProvincesUnderSiege();
/*     */           break;
/*     */         
/*     */         case 226:
/* 676 */           LoadSavedGameManager.loadBuild_ProvincesOccupied();
/*     */           break;
/*     */         
/*     */         case 228:
/* 680 */           AI_Colonization.initData();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 231:
/* 685 */           LoadSavedGameManager.loadSave_AI_Budget();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 234:
/* 690 */           Game.stats.loadStats(Game.getCiv(Game.player.iCivID).getCivTag(), false);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 249:
/* 695 */           NewGame.initNewGame();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 250:
/* 700 */           Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 701 */           Game.mapScale.setCurrentScale(1.0F);
/*     */           
/* 703 */           Game.mapBG.requestToDisposeMinimap = true;
/*     */           
/* 705 */           if (LoadSavedGameManager.loadMode == 1) {
/* 706 */             MultiLobbyCreate.sName = LoadSavedGameManager.loadModeLobbyName;
/* 707 */             SteamMultiManager.prepareLoadedSaveHost(LoadSavedGameManager.key);
/* 708 */             Game.menuManager.rebuildMultiCreateLobby();
/* 709 */             Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_CREATE_LOBBY);
/* 710 */             LoadSavedGameManager.clearLoadMode();
/*     */             break;
/* 712 */           }  if (LoadSavedGameManager.loadMode == 2) {
/* 713 */             MultiGames.sSearch = LoadSavedGameManager.loadModeLobbyName;
/* 714 */             SteamMultiManager.prepareLoadedSaveJoin(LoadSavedGameManager.key, LoadSavedGameManager.loadModeLobbyName);
/* 715 */             Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/* 716 */             SteamMultiManager.steamMatchmaking.requestLobbyList();
/* 717 */             LoadSavedGameManager.clearLoadMode();
/*     */             break;
/*     */           } 
/* 720 */           Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*     */ 
/*     */           
/* 723 */           Game.addSimpleTask(new Game.SimpleTask("LoadGame_RebuildMenus")
/*     */               {
/*     */                 public void update() {
/* 726 */                   Game.menuManager.rebuildInGame_Messages();
/* 727 */                   Game.menuManager.rebuildInGame_Wars();
/*     */                   
/* 729 */                   Game.menuManager.rebuildInGame_Right();
/*     */                   
/* 731 */                   Game.menuManager.setOrderOfMenu_InGame();
/*     */                   
/* 733 */                   ProvinceDraw.updateDrawExtraDetails();
/*     */                 }
/*     */               });
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 730 */     } catch (Exception ex) {
/* 731 */       CFG.LOG(Game.lang.get("Loading") + ": " + this.iStepID);
/* 732 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 735 */     this.iStepID++;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\LoadSave\Menu_LoadSavedGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
