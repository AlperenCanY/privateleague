/*      */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Split;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Update;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleResult;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorDied;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorFire;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorPromote;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorRecruit;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetMilitary;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetResearch;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetTaxation;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Canals.M_StrategicCanal;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_DropAtomicBomb;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_MoveCapital;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeCapitalCity;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademyForGenerals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeNuclearReactor;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeSupremeCourt;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanRepay;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanTake;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_BattleTactics;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeGovernment;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeReligion;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_FormCiv;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Gold;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Laws;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_LegacyUnlock;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Annex;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Manpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_OilTransfer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerOffer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerResponse;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Tribute;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccessAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_MeetingRequest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_RivalsEnd_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SellProvince;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign_2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied_NotAssigned;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Cancel;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Moved;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.OLD.M_MoveUnitsReceiver;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_Occupy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_OccupyRetake;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_PeaceTreaty;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_WhitePeace;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuildingCancel;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildingDestroy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_DecreaseRevolutionaryRisk;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_PuppetBuildBuilding;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Rebels.M_RebelsStart;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncAlliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncDefensivePacts;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncGuarantee;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncNonAggression;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncTruces;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Advisors;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Generals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameStateTurn;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncArmies;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWarRequest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_JoinWar;
/*      */ import com.codedisaster.steamworks.SteamID;
/*      */ import java.nio.ByteBuffer;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class M_ReadPacket
/*      */ {
/*  135 */   public static int BUFFER_SIZE_GAME_STATE = 256;
/*      */   
/*  137 */   public static int BUFFER_SIZE = 256072;
/*  138 */   public static int BUFFER_SIZE_MEDIUM = 256072;
/*  139 */   public static int BUFFER_SIZE_LARGE = 256072;
/*      */   
/*  141 */   public static int BUFFER_SIZE_COMMANDS = 256072;
/*  142 */   public static int BUFFER_SIZE_COMMANDS_LARGE = 256072;
/*      */   
/*  144 */   public static int channelsNumber = 3;
/*      */   
/*  146 */   public static int channelGameState = 0;
/*  147 */   public static int channelMain = 1;
/*  148 */   public static int channelLarge = 2;
/*  149 */   public static int channelCommands = 2;
/*  150 */   public static int channelCommandsLarge = 2;
/*      */   
/*      */   public static void processIncomingP2PPacket(int paramInt1, int paramInt2) {
/*  153 */     int[] arrayOfInt = new int[1];
/*  154 */     boolean bool = SteamMultiManager.steamNetworking.isP2PPacketAvailable(paramInt2, arrayOfInt);
/*      */     
/*  156 */     if (!bool || arrayOfInt[0] <= 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  161 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(paramInt1);
/*      */ 
/*      */     
/*  164 */     SteamID steamID = new SteamID();
/*      */     
/*      */     try {
/*      */       while (true) {
/*      */         M_MoveUnitsReceiver m_MoveUnitsReceiver;
/*  169 */         int i = SteamMultiManager.steamNetworking.readP2PPacket(steamID, byteBuffer, paramInt2);
/*      */         
/*  171 */         if (i <= 0) {
/*      */           return;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  178 */         byteBuffer.limit(i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  202 */         int j = byteBuffer.getInt();
/*      */         
/*  204 */         M_MessageType m_MessageType = M_MessageType.values()[j];
/*  205 */         HotJoinManager.update();
/*  206 */         if (HotJoinManager.shouldBlockIncomingMessage(m_MessageType, steamID)) {
/*  207 */           byteBuffer.clear();
/*      */ 
/*      */           
/*      */           continue;
/*      */         } 
/*      */ 
/*      */         
/*  214 */         switch (m_MessageType) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case BATTLE_STARTED_COMMANDS:
/*  220 */             M_BattleStart.readCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case NEW_GAME_SELECT_CIV_TO_HOST:
/*  225 */             M_Players.readCivToHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case NEW_GAME_SELECT_CIV_TO_ALL:
/*  229 */             M_Players.readCivToAll(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GAME_STATE:
/*  234 */             M_GameState.readGameState(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_COMMAND:
/*  239 */             M_GameStateTurn.readGameState(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_CHANNELS:
/*  243 */             M_GameState.readChannelsTurnID(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_TO_HOST:
/*  247 */             M_GameStateTurn.readInTurnID_ToHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME:
/*  252 */             M_SyncTechnologiesInitGame.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_PROVINCES:
/*  257 */             M_SyncProvinces.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_CIVS:
/*  261 */             M_SyncProvincesCivs.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_CORES:
/*  265 */             M_SyncProvincesCores.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_POPULATION:
/*  269 */             M_SyncProvincesPopulation.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_ADD:
/*  274 */             M_Army_Add.readArmyData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_UPDATE:
/*  278 */             M_Army_Update.readArmyData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_SPLIT_REQUEST:
/*  282 */             M_Army_Split.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_ARMIES:
/*  287 */             M_SyncArmies.readArmyData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GENERALS_NOT_ASSIGNED:
/*  292 */             M_SyncGeneralsNotAssigned.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_CIVILIZATIONS_DATA:
/*  297 */             M_SyncCivilizationsData.reconstructCivilizationsData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GV_ADVISORS:
/*  302 */             M_GV_Advisors.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GV_GENERALS:
/*  306 */             M_GV_Generals.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_RELATIONS_CLEAR:
/*  311 */             M_SyncRelations.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_RELATIONS:
/*  315 */             M_SyncRelations.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_TRUCES_CLEAR:
/*  320 */             M_SyncTruces.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_TRUCES:
/*  324 */             M_SyncTruces.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_RIVALS_CLEAR:
/*  329 */             M_SyncRivals.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_RIVALS:
/*  333 */             M_SyncRivals.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_ALLIANCES_CLEAR:
/*  338 */             M_SyncAlliance.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_ALLIANCES:
/*  342 */             M_SyncAlliance.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_NON_AGGRESSION_CLEAR:
/*  347 */             M_SyncNonAggression.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_NON_AGGRESSION:
/*  351 */             M_SyncNonAggression.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS_CLEAR:
/*  356 */             M_SyncDefensivePacts.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS:
/*  360 */             M_SyncDefensivePacts.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_GUARANTEE_CLEAR:
/*  365 */             M_SyncGuarantee.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_GUARANTEE:
/*  369 */             M_SyncGuarantee.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_MILITARY_ACCESS_CLEAR:
/*  374 */             M_SyncMilitaryAccess.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_MILITARY_ACCESS:
/*  378 */             M_SyncMilitaryAccess.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS:
/*  383 */             m_MoveUnitsReceiver = new M_MoveUnitsReceiver();
/*      */             
/*  385 */             m_MoveUnitsReceiver.deserializeArmyMovementData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_UNITS_REQUEST:
/*  389 */             M_MoveUnits_Command_2.readMoveUnits_Request(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_UNITS_COMMANDS:
/*  393 */             M_MoveUnits_Command_2.readMoveUnitsCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS_MOVED_COMMANDS:
/*  398 */             M_MoveUnits_Moved.readMovedArmiesCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS_CANCEL_COMMAND:
/*  403 */             M_MoveUnits_Cancel.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_OCCUPIED_COMMAND:
/*  408 */             M_Occupy.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_OCCUPIED_RETAKE_COMMAND:
/*  412 */             M_OccupyRetake.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INVEST_REQUEST:
/*  417 */             M_Invest.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INVEST_COMMANDS:
/*  421 */             M_Invest.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_TAX_REQUEST:
/*  426 */             M_TaxEfficiency.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_TAX_COMMANDS:
/*  430 */             M_TaxEfficiency.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_MANPOWER_REQUEST:
/*  435 */             M_IncreaseManpower.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_MANPOWER_COMMANDS:
/*  439 */             M_IncreaseManpower.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_GROWTH_RATE_REQUEST:
/*  444 */             M_GrowthRate.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_GROWTH_RATE_COMMANDS:
/*  448 */             M_GrowthRate.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_INFRASTRUCTURE_REQUEST:
/*  453 */             M_Infrastructure.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_INFRASTRUCTURE_COMMANDS:
/*  457 */             M_Infrastructure.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_CONVERT_RELIGION_REQUEST:
/*  462 */             M_ConvertReligion.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_CONVERT_RELIGION_COMMANDS:
/*  466 */             M_ConvertReligion.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_CREATE_CORE_REQUEST:
/*  471 */             M_CreateCore.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_CREATE_CORE_COMMANDS:
/*  475 */             M_CreateCore.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_REQUEST:
/*  480 */             M_BuildBuilding.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_COMMANDS:
/*  484 */             M_BuildBuilding.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_CANCEL_COMMAND:
/*  489 */             M_BuildBuildingCancel.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_WONDER_REQUEST:
/*  494 */             M_Wonder.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_WONDER_COMMANDS:
/*  498 */             M_Wonder.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILDING_DESTROY_REQUEST:
/*  503 */             M_BuildingDestroy.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_BUILDING_DESTROY_COMMANDS:
/*  507 */             M_BuildingDestroy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RULER:
/*  512 */             M_Ruler.readRulerData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RULERS_LARGE:
/*  516 */             M_Ruler.reaRulersData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_RECRUIT:
/*  521 */             M_AdvisorRecruit.readAdvisorData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_RECRUIT_LARGE:
/*  525 */             M_Advisor.readAdvisorsData_All(byteBuffer, true);
/*      */             break;
/*      */           
/*      */           case ADVISOR_LARGE:
/*  529 */             M_Advisor.readAdvisorsData_All(byteBuffer, false);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_FIRE_REQUEST:
/*  534 */             M_AdvisorFire.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_FIRE_COMMAND:
/*  538 */             M_AdvisorFire.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_PROMOTE_REQUEST:
/*  543 */             M_AdvisorPromote.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_PROMOTE_COMMAND:
/*  547 */             M_AdvisorPromote.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_DIED_COMMAND:
/*  552 */             M_AdvisorDied.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BUDGET_TAXATION:
/*  557 */             M_BudgetTaxation.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case BUDGET_RESEARCH:
/*  561 */             M_BudgetResearch.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case BUDGET_MILITARY:
/*  565 */             M_BudgetMilitary.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LOAN_TAKE_REQUEST:
/*  570 */             M_LoanTake.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LOAN_TAKE_COMMAND:
/*  574 */             M_LoanTake.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LOAN_REPAY_REQUEST:
/*  579 */             M_LoanRepay.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LOAN_REPAY_COMMAND:
/*  583 */             M_LoanRepay.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_CAPITAL_CITY_REQUEST:
/*  588 */             M_UpgradeCapitalCity.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_CAPITAL_CITY_COMMAND:
/*  592 */             M_UpgradeCapitalCity.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_REQUEST:
/*  597 */             M_UpgradeMilitaryAcademy.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_COMMAND:
/*  601 */             M_UpgradeMilitaryAcademy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_GENERALS_REQUEST:
/*  606 */             M_UpgradeMilitaryAcademyForGenerals.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_GENERALS_COMMAND:
/*  610 */             M_UpgradeMilitaryAcademyForGenerals.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_SUPREME_COURT_REQUEST:
/*  615 */             M_UpgradeSupremeCourt.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_SUPREME_COURT_COMMAND:
/*  619 */             M_UpgradeSupremeCourt.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_NUCLEAR_REACTOR_REQUEST:
/*  624 */             M_UpgradeNuclearReactor.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_NUCLEAR_REACTOR_COMMAND:
/*  628 */             M_UpgradeNuclearReactor.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_CAPITAL_REQUEST:
/*  633 */             M_MoveCapital.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_CAPITAL_COMMAND:
/*  637 */             M_MoveCapital.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_TACTICS:
/*  642 */             M_BattleTactics.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CHANGE_GOVERNMENT_REQUEST:
/*  647 */             M_ChangeGovernment.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_GOVERNMENT_COMMAND:
/*  651 */             M_ChangeGovernment.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_ARMY_REQUEST:
/*  656 */             M_ArmyRecruit.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RECRUIT_ARMY_COMMANDS:
/*  660 */             M_ArmyRecruit.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_CREATE_NEW_ARMY_COMMAND:
/*  665 */             M_CreateNewArmy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case AI_CREATE_NEW_ARMY_COMMAND:
/*  670 */             M_CreateNewArmy_AI.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_RIVALS_REQUEST:
/*  675 */             M_Rivals.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_RIVALS_COMMANDS:
/*  679 */             M_Rivals.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_RIVALS_END_COMMAND:
/*  684 */             M_RivalsEnd_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_PLAYER:
/*  689 */             M_AllianceOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_REQUEST:
/*  694 */             M_Alliance.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_COMMANDS:
/*  698 */             M_Alliance.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_ACCEPT_PLAYER:
/*  702 */             M_AllianceAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_REQUEST:
/*  707 */             M_DefensivePact.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_COMMANDS:
/*  711 */             M_DefensivePact.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_PLAYER:
/*  715 */             M_DefensivePactOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_ACCEPT_PLAYER:
/*  720 */             M_DefensivePactAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_REQUEST:
/*  724 */             M_NonAggressionPact.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS:
/*  728 */             M_NonAggressionPact.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_PLAYER:
/*  733 */             M_NonAggressionPactOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_ACCEPT_PLAYER:
/*  737 */             M_NonAggressionPactAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_REQUEST:
/*  742 */             M_Guarantee.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_COMMANDS:
/*  746 */             M_Guarantee.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_PLAYER:
/*  750 */             M_GuaranteeOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_ACCEPT_PLAYER:
/*  754 */             M_GuaranteeAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_OFFER_MILITARY_ACCESS_REQUEST:
/*  759 */             M_OfferMilitaryAccess.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MILITARY_ACCESS_COMMANDS:
/*  763 */             M_OfferMilitaryAccess.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_OFFER_MILITARY_ACCESS_PLAYER:
/*  767 */             M_OfferMilitaryAccess_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_REQUEST:
/*  771 */             M_DemandMilitaryAccess.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_PLAYER:
/*  775 */             M_DemandMilitaryAccess_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER:
/*  779 */             M_DemandMilitaryAccessAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_REQUEST:
/*  784 */             M_ImproveRelations.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_COMMANDS:
/*  788 */             M_ImproveRelations.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_REMOVE_COMMAND:
/*  792 */             M_ImproveRelationsRemove.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_REQUEST:
/*  797 */             M_DamageRelations.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_COMMANDS:
/*  801 */             M_DamageRelations.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_REMOVE_COMMAND:
/*  805 */             M_DamageRelationsRemove.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_SEND_INSULT_REQUEST:
/*  810 */             M_SendInsult.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SEND_INSULT_COMMANDS:
/*  814 */             M_SendInsult.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DECLARE_WAR_REQUEST:
/*  819 */             M_DeclareWarRequest.readDeclareWarRequestData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DECLARE_WAR_COMMAND:
/*  823 */             M_DeclareWar.readDeclareWarData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_RESULT:
/*  828 */             M_BattleResult.readBattleData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_RESULT_ARMY:
/*  833 */             M_BattleResult.readBattleData_Army(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LEGACY_UNLOCK_REQUEST:
/*  838 */             M_LegacyUnlock.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEGACY_UNLOCK_COMMAND:
/*  842 */             M_LegacyUnlock.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVANTAGE_UNLOCK_REQUEST:
/*  847 */             M_AdvantageUnlock.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVANTAGE_UNLOCK_COMMAND:
/*  851 */             M_AdvantageUnlock.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case TECHNOLOGY_UNLOCK_COMMAND:
/*  856 */             M_Research.readCommandAll(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RESEARCH_CHOOSE_TECHNOLOGY_REQUEST:
/*  861 */             M_Research.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RESEARCH_CHOOSE_TECHNOLOGY_COMMAND:
/*  865 */             M_Research.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_MERGE_REQUEST:
/*  870 */             M_Army_Merge.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_MERGE_COMMANDS:
/*  874 */             M_Army_Merge.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_REMOVE:
/*  879 */             M_Army_Remove.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PEACE_TREATY_COMMAND:
/*  884 */             M_PeaceTreaty.readCommand(byteBuffer, false);
/*      */             break;
/*      */           
/*      */           case PEACE_TREATY_REQUEST:
/*  888 */             M_PeaceTreaty.readCommand(byteBuffer, true);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PEACE_TREATY_WHITE_COMMAND:
/*  893 */             M_WhitePeace.readCommand(byteBuffer, false);
/*      */             break;
/*      */           
/*      */           case PEACE_TREATY_WHITE_REQUEST:
/*  897 */             M_WhitePeace.readCommand(byteBuffer, true);
/*      */             break;
/*      */ 
/*      */           
/*      */           case JOIN_WAR_REQUEST:
/*  902 */             M_JoinWar.readRequest(byteBuffer);
/*      */             break;
/*      */           
/*      */           case JOIN_WAR_COMMAND:
/*  906 */             M_JoinWar.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_GENERAL_COMMANDS_AI:
/*  911 */             M_General_Recruit_AI.readCommands(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RECRUIT_GENERAL_COMMAND_PLAYER:
/*  915 */             M_General_Recruit_Player.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case GENERAL_DIED_NOT_ASSIGNED_COMMAND:
/*  920 */             M_GeneralDied_NotAssigned.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case GENERAL_DIED_COMMAND:
/*  924 */             M_GeneralDied.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case GENERAL_ASSIGN_COMMAND:
/*  929 */             M_GeneralAssign.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case GENERAL_ASSIGN_COMMAND_2:
/*  933 */             M_GeneralAssign_2.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case VASSAL_TRIBUTE_COMMAND:
/*  938 */             M_Vassal_Tribute.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_MANPOWER_COMMAND:
/*  942 */             M_Vassal_Manpower.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_DECLARE_WAR_COMMAND:
/*  946 */             M_Vassal_DeclareWar.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_OIL_TRANSFER_COMMAND:
/*  950 */             M_Vassal_OilTransfer.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_ANNEX_REQUEST:
/*  954 */             M_Vassal_Annex.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_ANNEX_COMMAND:
/*  958 */             M_Vassal_Annex.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_SELL_REQUEST:
/*  962 */             M_Vassal_Sell.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_SELL_COMMAND:
/*  966 */             M_Vassal_Sell.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_SELL_PLAYER_OFFER:
/*  970 */             M_Vassal_Sell_PlayerOffer.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_SELL_PLAYER_RESPONSE:
/*  974 */             M_Vassal_Sell_PlayerResponse.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case STRATEGIC_CANAL_REQUEST:
/*  978 */             M_StrategicCanal.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case STRATEGIC_CANAL_COMMAND:
/*  982 */             M_StrategicCanal.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_PUPPET_BUILD_BUILDING_REQUEST:
/*  986 */             M_PuppetBuildBuilding.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_PUPPET_BUILD_BUILDING_COMMANDS:
/*  990 */             M_PuppetBuildBuilding.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CIV_LAW_REQUEST:
/*  995 */             M_Laws.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CIV_LAW_COMMAND:
/*  999 */             M_Laws.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_REQUEST:
/* 1004 */             M_DecreaseRevolutionaryRisk.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_COMMAND:
/* 1008 */             M_DecreaseRevolutionaryRisk.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CIV_GOLD_UPDATE:
/* 1013 */             M_Gold.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case REBELS_START:
/* 1018 */             M_RebelsStart.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_SELL_PROVINCE_REQUEST:
/* 1023 */             M_SellProvince.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SELL_PROVINCE_COMMAND:
/* 1027 */             M_SellProvince.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case FORM_CIV_REQUEST:
/* 1031 */             M_FormCiv.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case FORM_CIV_COMMAND:
/* 1035 */             M_FormCiv.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_RELIGION_REQUEST:
/* 1039 */             M_ChangeReligion.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_RELIGION_COMMAND:
/* 1043 */             M_ChangeReligion.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MEETING_REQUEST:
/* 1047 */             M_MeetingRequest.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MEETING_COMMAND:
/* 1051 */             M_MeetingRequest.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case KICK_PLAYER:
/* 1055 */             M_PlayersKick.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DROP_ATOMIC_BOMB_REQUEST:
/* 1059 */             M_DropAtomicBomb.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DROP_ATOMIC_BOMB_COMMAND:
/* 1063 */             M_DropAtomicBomb.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_ACCEPTED:
/* 1067 */             HotJoinManager.readAccepted(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_REQUEST:
/* 1071 */             HotJoinManager.readRequest(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_REJECTED:
/* 1075 */             HotJoinManager.readRejected(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_STARTED:
/* 1079 */             HotJoinManager.readStarted(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_BEGIN:
/* 1083 */             HotJoinManager.readSnapshotBegin(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_CHUNK:
/* 1087 */             HotJoinManager.readSnapshotChunk(byteBuffer);
/*      */             break;
/*      */           case HOT_JOIN_SNAPSHOT_ACK:
/* 1090 */             HotJoinManager.readSnapshotAck(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_END:
/* 1094 */             HotJoinManager.readSnapshotEnd(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_READY:
/* 1098 */             HotJoinManager.readSnapshotReady(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_AVAILABLE_COUNTRIES:
/* 1102 */             HotJoinManager.readAvailableCountries(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SELECT_COUNTRY:
/* 1106 */             HotJoinManager.readSelectCountry(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_COUNTRY_SELECTION_RESULT:
/* 1110 */             HotJoinManager.readCountrySelectionResult(byteBuffer);
/*      */             break;
/*      */           case HOT_JOIN_PROGRESS:
/* 1113 */             HotJoinManager.readProgress(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_READY:
/* 1117 */             HotJoinManager.readReady(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_COMPLETED:
/* 1121 */             HotJoinManager.readCompleted(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_CANCELLED:
/* 1125 */             HotJoinManager.readCancelled(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_RESUME_GAME:
/* 1129 */             HotJoinManager.readResume(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DESYNC_CHECK_REQUEST:
/* 1133 */             DesyncDetector.readCheckRequest(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DESYNC_CHECK_RESPONSE:
/* 1137 */             DesyncDetector.readCheckResponse(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case DESYNC_WARNING:
/* 1141 */             DesyncDetector.readWarning(byteBuffer);
/*      */             break;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 1147 */         byteBuffer.clear();
/*      */       } 
/* 1149 */     } catch (Exception exception) {
/*      */       
/* 1151 */       CFG.exceptionStack(exception);
/*      */       return;
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_ReadPacket.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */