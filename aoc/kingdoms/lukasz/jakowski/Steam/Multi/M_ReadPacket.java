/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Split;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Update;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleResult;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorDied;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorFire;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorPromote;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorRecruit;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetMilitary;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetResearch;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetTaxation;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_MoveCapital;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeCapitalCity;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademy;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademyForGenerals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeNuclearReactor;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeSupremeCourt;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanRepay;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanTake;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_BattleTactics;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeGovernment;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Gold;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Laws;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_LegacyUnlock;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_DeclareWar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Manpower;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Tribute;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceAccept_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceOffer_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactAccept_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactOffer_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccessAccept_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeAccept_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeOffer_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactAccept_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactOffer_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_RivalsEnd_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign_2;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied_NotAssigned;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Cancel;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Moved;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.OLD.M_MoveUnitsReceiver;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_Occupy;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_OccupyRetake;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_WhitePeace;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuildingCancel;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildingDestroy;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_DecreaseRevolutionaryRisk;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Rebels.M_RebelsStart;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncAlliance;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncDefensivePacts;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncGuarantee;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncNonAggression;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncTruces;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Advisors;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Generals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameStateTurn;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncArmies;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWarRequest;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_JoinWar;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.nio.ByteBuffer;
/*     */
/*     */
/*     */
/*     */ public class M_ReadPacket
/*     */ {
/* 108 */   public static int BUFFER_SIZE_GAME_STATE = 256;
/*     */
/* 110 */   public static int BUFFER_SIZE = 256072;
/* 111 */   public static int BUFFER_SIZE_MEDIUM = 256072;
/* 112 */   public static int BUFFER_SIZE_LARGE = 256072;
/*     */
/* 114 */   public static int BUFFER_SIZE_COMMANDS = 256072;
/* 115 */   public static int BUFFER_SIZE_COMMANDS_LARGE = 256072;
/*     */
/* 117 */   public static int channelsNumber = 3;
/*     */
/* 119 */   public static int channelGameState = 0;
/* 120 */   public static int channelMain = 1;
/* 121 */   public static int channelLarge = 2;
/* 122 */   public static int channelCommands = 2;
/* 123 */   public static int channelCommandsLarge = 2;
/*     */
/*     */   public static void processIncomingP2PPacket(int bufferSize, int channel) {
/* 126 */     int[] packetSize = new int[1];
/* 127 */     boolean packetAvailable = SteamMultiManager.steamNetworking.isP2PPacketAvailable(channel, packetSize);
/*     */
/* 129 */     if (!packetAvailable || packetSize[0] <= 0) {
/*     */       return;
/*     */     }
/*     */
/*     */
/* 134 */     ByteBuffer buffer = ByteBuffer.allocateDirect(bufferSize);
/*     */
/*     */
/* 137 */     SteamID steamIDRemote = new SteamID();
/*     */
/*     */     try {
/*     */       while (true) {
/*     */         M_MoveUnitsReceiver moveUnitsReceiver;
/* 142 */         int bytesRead = SteamMultiManager.steamNetworking.readP2PPacket(steamIDRemote, buffer, channel);
/*     */
/* 144 */         if (bytesRead <= 0) {
/*     */           return;
/*     */         }
/*     */
/*     */
/*     */
/*     */
/* 151 */         buffer.limit(bytesRead);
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
/* 175 */         int messageTypeInt = buffer.getInt();
/*     */
/* 177 */         M_MessageType messageType = M_MessageType.values()[messageTypeInt];
/*     */
/*     */
/*     */
/*     */
/* 182 */         switch (messageType) {
/*     */
/*     */
/*     */
/*     */
/*     */           case BATTLE_STARTED_COMMANDS:
/* 188 */             M_BattleStart.readCommands_All(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case NEW_GAME_SELECT_CIV_TO_HOST:
/* 193 */             M_Players.readCivToHost(buffer);
/*     */             break;
/*     */
/*     */           case NEW_GAME_SELECT_CIV_TO_ALL:
/* 197 */             M_Players.readCivToAll(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_GAME_STATE:
/* 202 */             M_GameState.readGameState(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_GAME_STATE_TURN_COMMAND:
/* 207 */             M_GameStateTurn.readGameState(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_GAME_STATE_TURN_CHANNELS:
/* 211 */             M_GameState.readChannelsTurnID(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_GAME_STATE_TURN_TO_HOST:
/* 215 */             M_GameStateTurn.readInTurnID_ToHost(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME:
/* 220 */             M_SyncTechnologiesInitGame.readData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_PROVINCES:
/* 225 */             M_SyncProvinces.readData(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_PROVINCES_CIVS:
/* 229 */             M_SyncProvincesCivs.readData(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_PROVINCES_CORES:
/* 233 */             M_SyncProvincesCores.readData(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_PROVINCES_POPULATION:
/* 237 */             M_SyncProvincesPopulation.readData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ARMY_ADD:
/* 242 */             M_Army_Add.readArmyData(buffer);
/*     */             break;
/*     */
/*     */           case ARMY_UPDATE:
/* 246 */             M_Army_Update.readArmyData(buffer);
/*     */             break;
/*     */
/*     */           case ARMY_SPLIT_REQUEST:
/* 250 */             M_Army_Split.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_ARMIES:
/* 255 */             M_SyncArmies.readArmyData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_GENERALS_NOT_ASSIGNED:
/* 260 */             M_SyncGeneralsNotAssigned.readData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_CIVILIZATIONS_DATA:
/* 265 */             M_SyncCivilizationsData.reconstructCivilizationsData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_GV_ADVISORS:
/* 270 */             M_GV_Advisors.readData(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_GV_GENERALS:
/* 274 */             M_GV_Generals.readData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_RELATIONS_CLEAR:
/* 279 */             M_SyncRelations.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_RELATIONS:
/* 283 */             M_SyncRelations.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_TRUCES_CLEAR:
/* 288 */             M_SyncTruces.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_TRUCES:
/* 292 */             M_SyncTruces.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_RIVALS_CLEAR:
/* 297 */             M_SyncRivals.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_RIVALS:
/* 301 */             M_SyncRivals.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_ALLIANCES_CLEAR:
/* 306 */             M_SyncAlliance.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_ALLIANCES:
/* 310 */             M_SyncAlliance.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_NON_AGGRESSION_CLEAR:
/* 315 */             M_SyncNonAggression.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_NON_AGGRESSION:
/* 319 */             M_SyncNonAggression.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS_CLEAR:
/* 324 */             M_SyncDefensivePacts.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS:
/* 328 */             M_SyncDefensivePacts.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_GUARANTEE_CLEAR:
/* 333 */             M_SyncGuarantee.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_GUARANTEE:
/* 337 */             M_SyncGuarantee.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case SYNC_DIPLOMACY_MILITARY_ACCESS_CLEAR:
/* 342 */             M_SyncMilitaryAccess.readCommandClear();
/*     */             break;
/*     */
/*     */           case SYNC_DIPLOMACY_MILITARY_ACCESS:
/* 346 */             M_SyncMilitaryAccess.readObjData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case MOVE_UNITS:
/* 351 */             moveUnitsReceiver = new M_MoveUnitsReceiver();
/*     */
/* 353 */             moveUnitsReceiver.deserializeArmyMovementData(buffer);
/*     */             break;
/*     */
/*     */           case MOVE_UNITS_REQUEST:
/* 357 */             M_MoveUnits_Command_2.readMoveUnits_Request(buffer);
/*     */             break;
/*     */
/*     */           case MOVE_UNITS_COMMANDS:
/* 361 */             M_MoveUnits_Command_2.readMoveUnitsCommands_All(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case MOVE_UNITS_MOVED_COMMANDS:
/* 366 */             M_MoveUnits_Moved.readMovedArmiesCommands_All(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case MOVE_UNITS_CANCEL_COMMAND:
/* 371 */             M_MoveUnits_Cancel.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_OCCUPIED_COMMAND:
/* 376 */             M_Occupy.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_OCCUPIED_RETAKE_COMMAND:
/* 380 */             M_OccupyRetake.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_INVEST_REQUEST:
/* 385 */             M_Invest.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_INVEST_COMMANDS:
/* 389 */             M_Invest.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_INC_TAX_REQUEST:
/* 394 */             M_TaxEfficiency.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_INC_TAX_COMMANDS:
/* 398 */             M_TaxEfficiency.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_INC_MANPOWER_REQUEST:
/* 403 */             M_IncreaseManpower.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_INC_MANPOWER_COMMANDS:
/* 407 */             M_IncreaseManpower.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_INC_GROWTH_RATE_REQUEST:
/* 412 */             M_GrowthRate.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_INC_GROWTH_RATE_COMMANDS:
/* 416 */             M_GrowthRate.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_INC_INFRASTRUCTURE_REQUEST:
/* 421 */             M_Infrastructure.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_INC_INFRASTRUCTURE_COMMANDS:
/* 425 */             M_Infrastructure.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_CONVERT_RELIGION_REQUEST:
/* 430 */             M_ConvertReligion.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_CONVERT_RELIGION_COMMANDS:
/* 434 */             M_ConvertReligion.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_CREATE_CORE_REQUEST:
/* 439 */             M_CreateCore.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_CREATE_CORE_COMMANDS:
/* 443 */             M_CreateCore.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_BUILD_BUILDING_REQUEST:
/* 448 */             M_BuildBuilding.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_BUILD_BUILDING_COMMANDS:
/* 452 */             M_BuildBuilding.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_BUILD_BUILDING_CANCEL_COMMAND:
/* 457 */             M_BuildBuildingCancel.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_WONDER_REQUEST:
/* 462 */             M_Wonder.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_WONDER_COMMANDS:
/* 466 */             M_Wonder.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_BUILDING_DESTROY_REQUEST:
/* 471 */             M_BuildingDestroy.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_BUILDING_DESTROY_COMMANDS:
/* 475 */             M_BuildingDestroy.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case RULER:
/* 480 */             M_Ruler.readRulerData(buffer);
/*     */             break;
/*     */
/*     */           case RULERS_LARGE:
/* 484 */             M_Ruler.reaRulersData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ADVISOR_RECRUIT:
/* 489 */             M_AdvisorRecruit.readAdvisorData(buffer);
/*     */             break;
/*     */
/*     */           case ADVISOR_RECRUIT_LARGE:
/* 493 */             M_Advisor.readAdvisorsData_All(buffer, true);
/*     */             break;
/*     */
/*     */           case ADVISOR_LARGE:
/* 497 */             M_Advisor.readAdvisorsData_All(buffer, false);
/*     */             break;
/*     */
/*     */
/*     */           case ADVISOR_FIRE_REQUEST:
/* 502 */             M_AdvisorFire.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case ADVISOR_FIRE_COMMAND:
/* 506 */             M_AdvisorFire.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ADVISOR_PROMOTE_REQUEST:
/* 511 */             M_AdvisorPromote.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case ADVISOR_PROMOTE_COMMAND:
/* 515 */             M_AdvisorPromote.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ADVISOR_DIED_COMMAND:
/* 520 */             M_AdvisorDied.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case BUDGET_TAXATION:
/* 525 */             M_BudgetTaxation.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case BUDGET_RESEARCH:
/* 529 */             M_BudgetResearch.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case BUDGET_MILITARY:
/* 533 */             M_BudgetMilitary.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case LOAN_TAKE_REQUEST:
/* 538 */             M_LoanTake.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case LOAN_TAKE_COMMAND:
/* 542 */             M_LoanTake.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case LOAN_REPAY_REQUEST:
/* 547 */             M_LoanRepay.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case LOAN_REPAY_COMMAND:
/* 551 */             M_LoanRepay.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case UPGRADE_CAPITAL_CITY_REQUEST:
/* 556 */             M_UpgradeCapitalCity.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case UPGRADE_CAPITAL_CITY_COMMAND:
/* 560 */             M_UpgradeCapitalCity.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case UPGRADE_MILITARY_ACADEMY_REQUEST:
/* 565 */             M_UpgradeMilitaryAcademy.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case UPGRADE_MILITARY_ACADEMY_COMMAND:
/* 569 */             M_UpgradeMilitaryAcademy.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case UPGRADE_MILITARY_ACADEMY_GENERALS_REQUEST:
/* 574 */             M_UpgradeMilitaryAcademyForGenerals.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case UPGRADE_MILITARY_ACADEMY_GENERALS_COMMAND:
/* 578 */             M_UpgradeMilitaryAcademyForGenerals.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case UPGRADE_SUPREME_COURT_REQUEST:
/* 583 */             M_UpgradeSupremeCourt.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case UPGRADE_SUPREME_COURT_COMMAND:
/* 587 */             M_UpgradeSupremeCourt.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case UPGRADE_NUCLEAR_REACTOR_REQUEST:
/* 592 */             M_UpgradeNuclearReactor.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case UPGRADE_NUCLEAR_REACTOR_COMMAND:
/* 596 */             M_UpgradeNuclearReactor.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case MOVE_CAPITAL_REQUEST:
/* 601 */             M_MoveCapital.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case MOVE_CAPITAL_COMMAND:
/* 605 */             M_MoveCapital.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case BATTLE_TACTICS:
/* 610 */             M_BattleTactics.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case CHANGE_GOVERNMENT_REQUEST:
/* 615 */             M_ChangeGovernment.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case CHANGE_GOVERNMENT_COMMAND:
/* 619 */             M_ChangeGovernment.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case RECRUIT_ARMY_REQUEST:
/* 624 */             M_ArmyRecruit.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case RECRUIT_ARMY_COMMANDS:
/* 628 */             M_ArmyRecruit.readCommands(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case RECRUIT_CREATE_NEW_ARMY_COMMAND:
/* 633 */             M_CreateNewArmy.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case AI_CREATE_NEW_ARMY_COMMAND:
/* 638 */             M_CreateNewArmy_AI.readCommands(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_RIVALS_REQUEST:
/* 643 */             M_Rivals.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_RIVALS_COMMANDS:
/* 647 */             M_Rivals.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_RIVALS_END_COMMAND:
/* 652 */             M_RivalsEnd_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_ALLIANCE_PLAYER:
/* 657 */             M_AllianceOffer_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_ALLIANCE_REQUEST:
/* 662 */             M_Alliance.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_ALLIANCE_COMMANDS:
/* 666 */             M_Alliance.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_ALLIANCE_ACCEPT_PLAYER:
/* 670 */             M_AllianceAccept_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_DEFENSIVE_PACT_REQUEST:
/* 675 */             M_DefensivePact.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DEFENSIVE_PACT_COMMANDS:
/* 679 */             M_DefensivePact.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DEFENSIVE_PACT_PLAYER:
/* 683 */             M_DefensivePactOffer_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_DEFENSIVE_PACT_ACCEPT_PLAYER:
/* 688 */             M_DefensivePactAccept_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_NON_AGGRESSION_PACT_REQUEST:
/* 692 */             M_NonAggressionPact.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS:
/* 696 */             M_NonAggressionPact.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_NON_AGGRESSION_PACT_PLAYER:
/* 701 */             M_NonAggressionPactOffer_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_NON_AGGRESSION_PACT_ACCEPT_PLAYER:
/* 705 */             M_NonAggressionPactAccept_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_GUARANTEE_REQUEST:
/* 710 */             M_Guarantee.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_GUARANTEE_COMMANDS:
/* 714 */             M_Guarantee.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_GUARANTEE_PLAYER:
/* 718 */             M_GuaranteeOffer_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_GUARANTEE_ACCEPT_PLAYER:
/* 722 */             M_GuaranteeAccept_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_OFFER_MILITARY_ACCESS_REQUEST:
/* 727 */             M_OfferMilitaryAccess.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_MILITARY_ACCESS_COMMANDS:
/* 731 */             M_OfferMilitaryAccess.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_OFFER_MILITARY_ACCESS_PLAYER:
/* 735 */             M_OfferMilitaryAccess_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_REQUEST:
/* 739 */             M_DemandMilitaryAccess.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_PLAYER:
/* 743 */             M_DemandMilitaryAccess_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER:
/* 747 */             M_DemandMilitaryAccessAccept_Player.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_IMPROVE_RELATIONS_REQUEST:
/* 752 */             M_ImproveRelations.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_IMPROVE_RELATIONS_COMMANDS:
/* 756 */             M_ImproveRelations.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_IMPROVE_RELATIONS_REMOVE_COMMAND:
/* 760 */             M_ImproveRelationsRemove.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_DAMAGE_RELATIONS_REQUEST:
/* 765 */             M_DamageRelations.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DAMAGE_RELATIONS_COMMANDS:
/* 769 */             M_DamageRelations.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DAMAGE_RELATIONS_REMOVE_COMMAND:
/* 773 */             M_DamageRelationsRemove.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_SEND_INSULT_REQUEST:
/* 778 */             M_SendInsult.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_SEND_INSULT_COMMANDS:
/* 782 */             M_SendInsult.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case DIPLOMACY_DECLARE_WAR_REQUEST:
/* 787 */             M_DeclareWarRequest.readDeclareWarRequestData(buffer);
/*     */             break;
/*     */
/*     */           case DIPLOMACY_DECLARE_WAR_COMMAND:
/* 791 */             M_DeclareWar.readDeclareWarData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case BATTLE_RESULT:
/* 719 */             M_BattleResult.readBattleData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case BATTLE_RESULT_ARMY:
/* 724 */             M_BattleResult.readBattleData_Army(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case LEGACY_UNLOCK_REQUEST:
/* 729 */             M_LegacyUnlock.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case LEGACY_UNLOCK_COMMAND:
/* 733 */             M_LegacyUnlock.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ADVANTAGE_UNLOCK_REQUEST:
/* 738 */             M_AdvantageUnlock.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case ADVANTAGE_UNLOCK_COMMAND:
/* 742 */             M_AdvantageUnlock.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case TECHNOLOGY_UNLOCK_COMMAND:
/* 747 */             M_Research.readCommandAll(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case RESEARCH_CHOOSE_TECHNOLOGY_REQUEST:
/* 752 */             M_Research.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case RESEARCH_CHOOSE_TECHNOLOGY_COMMAND:
/* 756 */             M_Research.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ARMY_MERGE_REQUEST:
/* 761 */             M_Army_Merge.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case ARMY_MERGE_COMMANDS:
/* 765 */             M_Army_Merge.readCommands(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case ARMY_REMOVE:
/* 770 */             M_Army_Remove.readData(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PEACE_TREATY_COMMAND:
/* 775 */             M_PeaceTreaty.readCommand(buffer, false);
/*     */             break;
/*     */
/*     */           case PEACE_TREATY_REQUEST:
/* 779 */             M_PeaceTreaty.readCommand(buffer, true);
/*     */             break;
/*     */
/*     */
/*     */           case PEACE_TREATY_WHITE_COMMAND:
/* 784 */             M_WhitePeace.readCommand(buffer, false);
/*     */             break;
/*     */
/*     */           case PEACE_TREATY_WHITE_REQUEST:
/* 788 */             M_WhitePeace.readCommand(buffer, true);
/*     */             break;
/*     */
/*     */
/*     */           case JOIN_WAR_REQUEST:
/* 793 */             M_JoinWar.readRequest(buffer);
/*     */             break;
/*     */
/*     */           case JOIN_WAR_COMMAND:
/* 797 */             M_JoinWar.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case RECRUIT_GENERAL_COMMANDS_AI:
/* 802 */             M_General_Recruit_AI.readCommands(buffer);
/*     */             break;
/*     */
/*     */           case RECRUIT_GENERAL_COMMAND_PLAYER:
/* 806 */             M_General_Recruit_Player.readCommands(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case GENERAL_DIED_NOT_ASSIGNED_COMMAND:
/* 811 */             M_GeneralDied_NotAssigned.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case GENERAL_DIED_COMMAND:
/* 815 */             M_GeneralDied.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case GENERAL_ASSIGN_COMMAND:
/* 820 */             M_GeneralAssign.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case GENERAL_ASSIGN_COMMAND_2:
/* 824 */             M_GeneralAssign_2.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case VASSAL_TRIBUTE_COMMAND:
/* 829 */             M_Vassal_Tribute.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case VASSAL_MANPOWER_COMMAND:
/* 833 */             M_Vassal_Manpower.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case VASSAL_DECLARE_WAR_COMMAND:
/* 837 */             M_Vassal_DeclareWar.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case CIV_LAW_REQUEST:
/* 842 */             M_Laws.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case CIV_LAW_COMMAND:
/* 846 */             M_Laws.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_REQUEST:
/* 851 */             M_DecreaseRevolutionaryRisk.readRequestHost(buffer);
/*     */             break;
/*     */
/*     */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_COMMAND:
/* 855 */             M_DecreaseRevolutionaryRisk.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case CIV_GOLD_UPDATE:
/* 860 */             M_Gold.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case REBELS_START:
/* 865 */             M_RebelsStart.readCommand(buffer);
/*     */             break;
/*     */
/*     */
/*     */           case KICK_PLAYER:
/* 870 */             M_PlayersKick.readCommand(buffer);
/*     */             break;
/*     */
/*     */           case SYNC_REQUEST:
/*     */             M_GameState.readSyncRequest(buffer);
/*     */             break;
/*     */         }
/*     */
/*     */
/*     */
/* 876 */         buffer.clear();
/*     */       }
/* 878 */     } catch (Exception e) {
/*     */
/* 880 */       CFG.exceptionStack(e);
/*     */       return;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_ReadPacket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
