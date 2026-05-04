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
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Annex;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Manpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_OilTransfer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerOffer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerResponse;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Tribute;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Canals.M_StrategicCanal;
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
/*  126 */   public static int BUFFER_SIZE_GAME_STATE = 256;
/*      */   
/*  128 */   public static int BUFFER_SIZE = 256072;
/*  129 */   public static int BUFFER_SIZE_MEDIUM = 256072;
/*  130 */   public static int BUFFER_SIZE_LARGE = 256072;
/*      */   
/*  132 */   public static int BUFFER_SIZE_COMMANDS = 256072;
/*  133 */   public static int BUFFER_SIZE_COMMANDS_LARGE = 256072;
/*      */   
/*  135 */   public static int channelsNumber = 3;
/*      */   
/*  137 */   public static int channelGameState = 0;
/*  138 */   public static int channelMain = 1;
/*  139 */   public static int channelLarge = 2;
/*  140 */   public static int channelCommands = 2;
/*  141 */   public static int channelCommandsLarge = 2;
/*      */   
/*      */   public static void processIncomingP2PPacket(int paramInt1, int paramInt2) {
/*  144 */     int[] arrayOfInt = new int[1];
/*  145 */     boolean bool = SteamMultiManager.steamNetworking.isP2PPacketAvailable(paramInt2, arrayOfInt);
/*      */     
/*  147 */     if (!bool || arrayOfInt[0] <= 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  152 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(paramInt1);
/*      */ 
/*      */     
/*  155 */     SteamID steamID = new SteamID();
/*      */     
/*      */     try {
/*      */       while (true) {
/*      */         M_MoveUnitsReceiver m_MoveUnitsReceiver;
/*  160 */         int i = SteamMultiManager.steamNetworking.readP2PPacket(steamID, byteBuffer, paramInt2);
/*      */         
/*  162 */         if (i <= 0) {
/*      */           return;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  169 */         byteBuffer.limit(i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  193 */         int j = byteBuffer.getInt();
/*      */         
/*  195 */         M_MessageType m_MessageType = M_MessageType.values()[j];
/*  196 */         HotJoinManager.update();
/*  197 */         if (HotJoinManager.shouldBlockIncomingMessage(m_MessageType, steamID)) {
/*  198 */           byteBuffer.clear();
/*      */           continue;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  200 */         switch (m_MessageType) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case BATTLE_STARTED_COMMANDS:
/*  206 */             M_BattleStart.readCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case NEW_GAME_SELECT_CIV_TO_HOST:
/*  211 */             M_Players.readCivToHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case NEW_GAME_SELECT_CIV_TO_ALL:
/*  215 */             M_Players.readCivToAll(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GAME_STATE:
/*  220 */             M_GameState.readGameState(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_COMMAND:
/*  225 */             M_GameStateTurn.readGameState(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_CHANNELS:
/*  229 */             M_GameState.readChannelsTurnID(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_TO_HOST:
/*  233 */             M_GameStateTurn.readInTurnID_ToHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME:
/*  238 */             M_SyncTechnologiesInitGame.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_PROVINCES:
/*  243 */             M_SyncProvinces.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_CIVS:
/*  247 */             M_SyncProvincesCivs.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_CORES:
/*  251 */             M_SyncProvincesCores.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_POPULATION:
/*  255 */             M_SyncProvincesPopulation.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_ADD:
/*  260 */             M_Army_Add.readArmyData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_UPDATE:
/*  264 */             M_Army_Update.readArmyData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_SPLIT_REQUEST:
/*  268 */             M_Army_Split.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_ARMIES:
/*  273 */             M_SyncArmies.readArmyData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GENERALS_NOT_ASSIGNED:
/*  278 */             M_SyncGeneralsNotAssigned.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_CIVILIZATIONS_DATA:
/*  283 */             M_SyncCivilizationsData.reconstructCivilizationsData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GV_ADVISORS:
/*  288 */             M_GV_Advisors.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GV_GENERALS:
/*  292 */             M_GV_Generals.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_RELATIONS_CLEAR:
/*  297 */             M_SyncRelations.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_RELATIONS:
/*  301 */             M_SyncRelations.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_TRUCES_CLEAR:
/*  306 */             M_SyncTruces.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_TRUCES:
/*  310 */             M_SyncTruces.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_RIVALS_CLEAR:
/*  315 */             M_SyncRivals.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_RIVALS:
/*  319 */             M_SyncRivals.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_ALLIANCES_CLEAR:
/*  324 */             M_SyncAlliance.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_ALLIANCES:
/*  328 */             M_SyncAlliance.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_NON_AGGRESSION_CLEAR:
/*  333 */             M_SyncNonAggression.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_NON_AGGRESSION:
/*  337 */             M_SyncNonAggression.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS_CLEAR:
/*  342 */             M_SyncDefensivePacts.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS:
/*  346 */             M_SyncDefensivePacts.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_GUARANTEE_CLEAR:
/*  351 */             M_SyncGuarantee.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_GUARANTEE:
/*  355 */             M_SyncGuarantee.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_MILITARY_ACCESS_CLEAR:
/*  360 */             M_SyncMilitaryAccess.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_MILITARY_ACCESS:
/*  364 */             M_SyncMilitaryAccess.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS:
/*  369 */             m_MoveUnitsReceiver = new M_MoveUnitsReceiver();
/*      */             
/*  371 */             m_MoveUnitsReceiver.deserializeArmyMovementData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_UNITS_REQUEST:
/*  375 */             M_MoveUnits_Command_2.readMoveUnits_Request(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_UNITS_COMMANDS:
/*  379 */             M_MoveUnits_Command_2.readMoveUnitsCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS_MOVED_COMMANDS:
/*  384 */             M_MoveUnits_Moved.readMovedArmiesCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS_CANCEL_COMMAND:
/*  389 */             M_MoveUnits_Cancel.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_OCCUPIED_COMMAND:
/*  394 */             M_Occupy.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_OCCUPIED_RETAKE_COMMAND:
/*  398 */             M_OccupyRetake.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INVEST_REQUEST:
/*  403 */             M_Invest.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INVEST_COMMANDS:
/*  407 */             M_Invest.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_TAX_REQUEST:
/*  412 */             M_TaxEfficiency.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_TAX_COMMANDS:
/*  416 */             M_TaxEfficiency.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_MANPOWER_REQUEST:
/*  421 */             M_IncreaseManpower.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_MANPOWER_COMMANDS:
/*  425 */             M_IncreaseManpower.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_GROWTH_RATE_REQUEST:
/*  430 */             M_GrowthRate.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_GROWTH_RATE_COMMANDS:
/*  434 */             M_GrowthRate.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_INFRASTRUCTURE_REQUEST:
/*  439 */             M_Infrastructure.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_INFRASTRUCTURE_COMMANDS:
/*  443 */             M_Infrastructure.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_CONVERT_RELIGION_REQUEST:
/*  448 */             M_ConvertReligion.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_CONVERT_RELIGION_COMMANDS:
/*  452 */             M_ConvertReligion.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_CREATE_CORE_REQUEST:
/*  457 */             M_CreateCore.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_CREATE_CORE_COMMANDS:
/*  461 */             M_CreateCore.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_REQUEST:
/*  466 */             M_BuildBuilding.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_COMMANDS:
/*  470 */             M_BuildBuilding.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_CANCEL_COMMAND:
/*  475 */             M_BuildBuildingCancel.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_WONDER_REQUEST:
/*  480 */             M_Wonder.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_WONDER_COMMANDS:
/*  484 */             M_Wonder.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILDING_DESTROY_REQUEST:
/*  489 */             M_BuildingDestroy.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_BUILDING_DESTROY_COMMANDS:
/*  493 */             M_BuildingDestroy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RULER:
/*  498 */             M_Ruler.readRulerData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RULERS_LARGE:
/*  502 */             M_Ruler.reaRulersData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_RECRUIT:
/*  507 */             M_AdvisorRecruit.readAdvisorData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_RECRUIT_LARGE:
/*  511 */             M_Advisor.readAdvisorsData_All(byteBuffer, true);
/*      */             break;
/*      */           
/*      */           case ADVISOR_LARGE:
/*  515 */             M_Advisor.readAdvisorsData_All(byteBuffer, false);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_FIRE_REQUEST:
/*  520 */             M_AdvisorFire.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_FIRE_COMMAND:
/*  524 */             M_AdvisorFire.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_PROMOTE_REQUEST:
/*  529 */             M_AdvisorPromote.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_PROMOTE_COMMAND:
/*  533 */             M_AdvisorPromote.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_DIED_COMMAND:
/*  538 */             M_AdvisorDied.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BUDGET_TAXATION:
/*  543 */             M_BudgetTaxation.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case BUDGET_RESEARCH:
/*  547 */             M_BudgetResearch.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case BUDGET_MILITARY:
/*  551 */             M_BudgetMilitary.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LOAN_TAKE_REQUEST:
/*  556 */             M_LoanTake.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LOAN_TAKE_COMMAND:
/*  560 */             M_LoanTake.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LOAN_REPAY_REQUEST:
/*  565 */             M_LoanRepay.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LOAN_REPAY_COMMAND:
/*  569 */             M_LoanRepay.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_CAPITAL_CITY_REQUEST:
/*  574 */             M_UpgradeCapitalCity.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_CAPITAL_CITY_COMMAND:
/*  578 */             M_UpgradeCapitalCity.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_REQUEST:
/*  583 */             M_UpgradeMilitaryAcademy.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_COMMAND:
/*  587 */             M_UpgradeMilitaryAcademy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_GENERALS_REQUEST:
/*  592 */             M_UpgradeMilitaryAcademyForGenerals.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_GENERALS_COMMAND:
/*  596 */             M_UpgradeMilitaryAcademyForGenerals.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_SUPREME_COURT_REQUEST:
/*  601 */             M_UpgradeSupremeCourt.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_SUPREME_COURT_COMMAND:
/*  605 */             M_UpgradeSupremeCourt.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_NUCLEAR_REACTOR_REQUEST:
/*  610 */             M_UpgradeNuclearReactor.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_NUCLEAR_REACTOR_COMMAND:
/*  614 */             M_UpgradeNuclearReactor.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_CAPITAL_REQUEST:
/*  619 */             M_MoveCapital.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_CAPITAL_COMMAND:
/*  623 */             M_MoveCapital.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_TACTICS:
/*  628 */             M_BattleTactics.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CHANGE_GOVERNMENT_REQUEST:
/*  633 */             M_ChangeGovernment.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_GOVERNMENT_COMMAND:
/*  637 */             M_ChangeGovernment.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_ARMY_REQUEST:
/*  642 */             M_ArmyRecruit.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RECRUIT_ARMY_COMMANDS:
/*  646 */             M_ArmyRecruit.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_CREATE_NEW_ARMY_COMMAND:
/*  651 */             M_CreateNewArmy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case AI_CREATE_NEW_ARMY_COMMAND:
/*  656 */             M_CreateNewArmy_AI.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_RIVALS_REQUEST:
/*  661 */             M_Rivals.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_RIVALS_COMMANDS:
/*  665 */             M_Rivals.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_RIVALS_END_COMMAND:
/*  670 */             M_RivalsEnd_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_PLAYER:
/*  675 */             M_AllianceOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_REQUEST:
/*  680 */             M_Alliance.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_COMMANDS:
/*  684 */             M_Alliance.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_ACCEPT_PLAYER:
/*  688 */             M_AllianceAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_REQUEST:
/*  693 */             M_DefensivePact.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_COMMANDS:
/*  697 */             M_DefensivePact.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_PLAYER:
/*  701 */             M_DefensivePactOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_ACCEPT_PLAYER:
/*  706 */             M_DefensivePactAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_REQUEST:
/*  710 */             M_NonAggressionPact.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS:
/*  714 */             M_NonAggressionPact.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_PLAYER:
/*  719 */             M_NonAggressionPactOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_ACCEPT_PLAYER:
/*  723 */             M_NonAggressionPactAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_REQUEST:
/*  728 */             M_Guarantee.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_COMMANDS:
/*  732 */             M_Guarantee.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_PLAYER:
/*  736 */             M_GuaranteeOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_ACCEPT_PLAYER:
/*  740 */             M_GuaranteeAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_OFFER_MILITARY_ACCESS_REQUEST:
/*  745 */             M_OfferMilitaryAccess.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MILITARY_ACCESS_COMMANDS:
/*  749 */             M_OfferMilitaryAccess.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_OFFER_MILITARY_ACCESS_PLAYER:
/*  753 */             M_OfferMilitaryAccess_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_REQUEST:
/*  757 */             M_DemandMilitaryAccess.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_PLAYER:
/*  761 */             M_DemandMilitaryAccess_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER:
/*  765 */             M_DemandMilitaryAccessAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_REQUEST:
/*  770 */             M_ImproveRelations.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_COMMANDS:
/*  774 */             M_ImproveRelations.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_REMOVE_COMMAND:
/*  778 */             M_ImproveRelationsRemove.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_REQUEST:
/*  783 */             M_DamageRelations.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_COMMANDS:
/*  787 */             M_DamageRelations.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_REMOVE_COMMAND:
/*  791 */             M_DamageRelationsRemove.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_SEND_INSULT_REQUEST:
/*  796 */             M_SendInsult.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SEND_INSULT_COMMANDS:
/*  800 */             M_SendInsult.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DECLARE_WAR_REQUEST:
/*  805 */             M_DeclareWarRequest.readDeclareWarRequestData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DECLARE_WAR_COMMAND:
/*  809 */             M_DeclareWar.readDeclareWarData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_RESULT:
/*  814 */             M_BattleResult.readBattleData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_RESULT_ARMY:
/*  819 */             M_BattleResult.readBattleData_Army(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LEGACY_UNLOCK_REQUEST:
/*  824 */             M_LegacyUnlock.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEGACY_UNLOCK_COMMAND:
/*  828 */             M_LegacyUnlock.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVANTAGE_UNLOCK_REQUEST:
/*  833 */             M_AdvantageUnlock.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVANTAGE_UNLOCK_COMMAND:
/*  837 */             M_AdvantageUnlock.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case TECHNOLOGY_UNLOCK_COMMAND:
/*  842 */             M_Research.readCommandAll(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RESEARCH_CHOOSE_TECHNOLOGY_REQUEST:
/*  847 */             M_Research.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RESEARCH_CHOOSE_TECHNOLOGY_COMMAND:
/*  851 */             M_Research.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_MERGE_REQUEST:
/*  856 */             M_Army_Merge.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_MERGE_COMMANDS:
/*  860 */             M_Army_Merge.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_REMOVE:
/*  865 */             M_Army_Remove.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PEACE_TREATY_COMMAND:
/*  870 */             M_PeaceTreaty.readCommand(byteBuffer, false);
/*      */             break;
/*      */           
/*      */           case PEACE_TREATY_REQUEST:
/*  874 */             M_PeaceTreaty.readCommand(byteBuffer, true);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PEACE_TREATY_WHITE_COMMAND:
/*  879 */             M_WhitePeace.readCommand(byteBuffer, false);
/*      */             break;
/*      */           
/*      */           case PEACE_TREATY_WHITE_REQUEST:
/*  883 */             M_WhitePeace.readCommand(byteBuffer, true);
/*      */             break;
/*      */ 
/*      */           
/*      */           case JOIN_WAR_REQUEST:
/*  888 */             M_JoinWar.readRequest(byteBuffer);
/*      */             break;
/*      */           
/*      */           case JOIN_WAR_COMMAND:
/*  892 */             M_JoinWar.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_GENERAL_COMMANDS_AI:
/*  897 */             M_General_Recruit_AI.readCommands(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RECRUIT_GENERAL_COMMAND_PLAYER:
/*  901 */             M_General_Recruit_Player.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case GENERAL_DIED_NOT_ASSIGNED_COMMAND:
/*  906 */             M_GeneralDied_NotAssigned.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case GENERAL_DIED_COMMAND:
/*  910 */             M_GeneralDied.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case GENERAL_ASSIGN_COMMAND:
/*  915 */             M_GeneralAssign.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case GENERAL_ASSIGN_COMMAND_2:
/*  919 */             M_GeneralAssign_2.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case VASSAL_TRIBUTE_COMMAND:
/*  924 */             M_Vassal_Tribute.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_MANPOWER_COMMAND:
/*  928 */             M_Vassal_Manpower.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_DECLARE_WAR_COMMAND:
/*  932 */             M_Vassal_DeclareWar.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_OIL_TRANSFER_COMMAND:
/*  936 */             M_Vassal_OilTransfer.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_ANNEX_REQUEST:
/*  938 */             M_Vassal_Annex.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_ANNEX_COMMAND:
/*  941 */             M_Vassal_Annex.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_SELL_REQUEST:
/*  944 */             M_Vassal_Sell.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_SELL_COMMAND:
/*  947 */             M_Vassal_Sell.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_SELL_PLAYER_OFFER:
/*  950 */             M_Vassal_Sell_PlayerOffer.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case VASSAL_SELL_PLAYER_RESPONSE:
/*  953 */             M_Vassal_Sell_PlayerResponse.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case STRATEGIC_CANAL_REQUEST:
/*  955 */             M_StrategicCanal.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case STRATEGIC_CANAL_COMMAND:
/*  958 */             M_StrategicCanal.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case PROVINCE_PUPPET_BUILD_BUILDING_REQUEST:
/*  961 */             M_PuppetBuildBuilding.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           case PROVINCE_PUPPET_BUILD_BUILDING_COMMANDS:
/*  964 */             M_PuppetBuildBuilding.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CIV_LAW_REQUEST:
/*  945 */             M_Laws.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CIV_LAW_COMMAND:
/*  941 */             M_Laws.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_REQUEST:
/*  946 */             M_DecreaseRevolutionaryRisk.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_COMMAND:
/*  950 */             M_DecreaseRevolutionaryRisk.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CIV_GOLD_UPDATE:
/*  955 */             M_Gold.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case REBELS_START:
/*  960 */             M_RebelsStart.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_SELL_PROVINCE_REQUEST:
/*  965 */             M_SellProvince.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SELL_PROVINCE_COMMAND:
/*  969 */             M_SellProvince.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case FORM_CIV_REQUEST:
/*  973 */             M_FormCiv.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case FORM_CIV_COMMAND:
/*  977 */             M_FormCiv.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_RELIGION_REQUEST:
/*  981 */             M_ChangeReligion.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_RELIGION_COMMAND:
/*  985 */             M_ChangeReligion.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MEETING_REQUEST:
/*  989 */             M_MeetingRequest.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MEETING_COMMAND:
/*  993 */             M_MeetingRequest.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case KICK_PLAYER:
/*  997 */             M_PlayersKick.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DROP_ATOMIC_BOMB_REQUEST:
/* 1001 */             M_DropAtomicBomb.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DROP_ATOMIC_BOMB_COMMAND:
/* 1005 */             M_DropAtomicBomb.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_ACCEPTED:
/* 1007 */             HotJoinManager.readAccepted(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_REQUEST:
/* 1009 */             HotJoinManager.readRequest(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_REJECTED:
/* 1011 */             HotJoinManager.readRejected(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_STARTED:
/* 1015 */             HotJoinManager.readStarted(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_BEGIN:
/* 1019 */             HotJoinManager.readSnapshotBegin(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_CHUNK:
/* 1023 */             HotJoinManager.readSnapshotChunk(byteBuffer);
/*      */             break;
/*      */           case HOT_JOIN_SNAPSHOT_ACK:
/* 1025 */             HotJoinManager.readSnapshotAck(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_END:
/* 1027 */             HotJoinManager.readSnapshotEnd(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SNAPSHOT_READY:
/* 1030 */             HotJoinManager.readSnapshotReady(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_AVAILABLE_COUNTRIES:
/* 1034 */             HotJoinManager.readAvailableCountries(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_SELECT_COUNTRY:
/* 1035 */             HotJoinManager.readSelectCountry(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_COUNTRY_SELECTION_RESULT:
/* 1039 */             HotJoinManager.readCountrySelectionResult(byteBuffer);
/*      */             break;
/*      */           case HOT_JOIN_PROGRESS:
/* 1041 */             HotJoinManager.readProgress(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_READY:
/* 1043 */             HotJoinManager.readReady(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_COMPLETED:
/* 1047 */             HotJoinManager.readCompleted(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_CANCELLED:
/* 1051 */             HotJoinManager.readCancelled(byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOT_JOIN_RESUME_GAME:
/* 1055 */             HotJoinManager.readResume(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DESYNC_CHECK_REQUEST:
/* 1056 */             DesyncDetector.readCheckRequest(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DESYNC_CHECK_RESPONSE:
/* 1057 */             DesyncDetector.readCheckResponse(byteBuffer, steamID);
/*      */             break;
/*      */           
/*      */           case DESYNC_WARNING:
/* 1058 */             DesyncDetector.readWarning(byteBuffer);
/*      */             break;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 1003 */         byteBuffer.clear();
/*      */       } 
/* 1005 */     } catch (Exception exception) {
/*      */       
/* 1007 */       CFG.exceptionStack(exception);
/*      */       return;
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_ReadPacket.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
