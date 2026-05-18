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
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Manpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Tribute;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_AnnexVassal;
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
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SellVassal;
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
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncBuildings;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilBuild;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilSiphon;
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
/*  132 */   public static int BUFFER_SIZE_GAME_STATE = 256;
/*      */   
/*  134 */   public static int BUFFER_SIZE = 256072;
/*  135 */   public static int BUFFER_SIZE_MEDIUM = 256072;
/*  136 */   public static int BUFFER_SIZE_LARGE = 256072;
/*      */   
/*  138 */   public static int BUFFER_SIZE_COMMANDS = 256072;
/*  139 */   public static int BUFFER_SIZE_COMMANDS_LARGE = 256072;
/*      */   
/*  141 */   public static int channelsNumber = 3;
/*      */   
/*  143 */   public static int channelGameState = 0;
/*  144 */   public static int channelMain = 1;
/*  145 */   public static int channelLarge = 2;
/*  146 */   public static int channelCommands = 2;
/*  147 */   public static int channelCommandsLarge = 2;
/*      */   
/*      */   public static void processIncomingP2PPacket(int paramInt1, int paramInt2) {
/*  150 */     int[] arrayOfInt = new int[1];
/*  151 */     boolean bool = VDSClient.isEnabled() ? VDSClient.hasIncomingPacket(paramInt2, arrayOfInt) : SteamMultiManager.steamNetworking.isP2PPacketAvailable(paramInt2, arrayOfInt);
/*      */     
/*  153 */     if (!bool || arrayOfInt[0] <= 0) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  158 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(Math.max(paramInt1, arrayOfInt[0]));
/*      */ 
/*      */     
/*  161 */     SteamID steamID = VDSClient.isEnabled() ? VDSClient.getHostSteamID() : new SteamID();
/*      */     
/*      */     try {
/*      */       while (true) {
/*      */         M_MoveUnitsReceiver m_MoveUnitsReceiver;
/*  166 */         int i;
/*      */         if (VDSClient.isEnabled()) {
/*      */           VDSClient.IncomingPacket incomingPacket = VDSClient.pollIncomingPacket(paramInt2);
/*      */           if (incomingPacket == null) {
/*      */             return;
/*      */           }
/*      */           steamID = incomingPacket.sender;
/*      */           if (incomingPacket.data.length > byteBuffer.capacity()) {
/*      */             byteBuffer = ByteBuffer.allocateDirect(incomingPacket.data.length);
/*      */           }
/*      */           byteBuffer.clear();
/*      */           byteBuffer.put(incomingPacket.data);
/*      */           i = incomingPacket.data.length;
/*      */           byteBuffer.flip();
/*      */         } else {
/*  166 */           i = SteamMultiManager.steamNetworking.readP2PPacket(steamID, byteBuffer, paramInt2);
/*      */         }
/*      */         
/*  168 */         if (i <= 0) {
/*      */           return;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  175 */         if (!VDSClient.isEnabled()) byteBuffer.limit(i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  199 */         int j = byteBuffer.getInt();
/*      */         
/*  201 */         if (j < 0 || j >= (M_MessageType.values()).length) {
/*  202 */           byteBuffer.clear();
/*      */           
/*      */           continue;
/*      */         } 
/*  206 */         M_MessageType m_MessageType = M_MessageType.values()[j];
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  211 */         switch (m_MessageType) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case BATTLE_STARTED_COMMANDS:
/*  217 */             M_BattleStart.readCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case HOTJOIN_SNAPSHOT_REQUEST:
/*  222 */             M_HotJoinSnapshot.readRequest(steamID, byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOTJOIN_SNAPSHOT_BEGIN:
/*  226 */             M_HotJoinSnapshot.readBegin(steamID, byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOTJOIN_SNAPSHOT_FILE_CHUNK:
/*  230 */             M_HotJoinSnapshot.readFileChunk(steamID, byteBuffer);
/*      */             break;
/*      */           
/*      */           case HOTJOIN_SNAPSHOT_COMPLETE:
/*  234 */             M_HotJoinSnapshot.readComplete(steamID, byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case NEW_GAME_SELECT_CIV_TO_HOST:
/*  239 */             M_Players.readCivToHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case NEW_GAME_SELECT_CIV_TO_ALL:
/*  243 */             M_Players.readCivToAll(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GAME_STATE:
/*  248 */             M_GameState.readGameState(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_COMMAND:
/*  253 */             M_GameStateTurn.readGameState(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_CHANNELS:
/*  257 */             M_GameState.readChannelsTurnID(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GAME_STATE_TURN_TO_HOST:
/*  261 */             M_GameStateTurn.readInTurnID_ToHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME:
/*  266 */             M_SyncTechnologiesInitGame.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_PROVINCES:
/*  271 */             M_SyncProvinces.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_CIVS:
/*  275 */             M_SyncProvincesCivs.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_CORES:
/*  279 */             M_SyncProvincesCores.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_PROVINCES_POPULATION:
/*  283 */             M_SyncProvincesPopulation.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_BUILDINGS:
/*  287 */             M_SyncBuildings.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_ADD:
/*  292 */             M_Army_Add.readArmyData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_UPDATE:
/*  296 */             M_Army_Update.readArmyData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_SPLIT_REQUEST:
/*  300 */             M_Army_Split.readRequestHost(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_ARMIES:
/*  305 */             M_SyncArmies.readArmyData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GENERALS_NOT_ASSIGNED:
/*  310 */             M_SyncGeneralsNotAssigned.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_CIVILIZATIONS_DATA:
/*  315 */             M_SyncCivilizationsData.reconstructCivilizationsData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_GV_ADVISORS:
/*  320 */             M_GV_Advisors.readData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case SYNC_GV_GENERALS:
/*  324 */             M_GV_Generals.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_RELATIONS_CLEAR:
/*  329 */             M_SyncRelations.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_RELATIONS:
/*  333 */             M_SyncRelations.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_TRUCES_CLEAR:
/*  338 */             M_SyncTruces.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_TRUCES:
/*  342 */             M_SyncTruces.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_RIVALS_CLEAR:
/*  347 */             M_SyncRivals.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_RIVALS:
/*  351 */             M_SyncRivals.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_ALLIANCES_CLEAR:
/*  356 */             M_SyncAlliance.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_ALLIANCES:
/*  360 */             M_SyncAlliance.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_NON_AGGRESSION_CLEAR:
/*  365 */             M_SyncNonAggression.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_NON_AGGRESSION:
/*  369 */             M_SyncNonAggression.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS_CLEAR:
/*  374 */             M_SyncDefensivePacts.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_DEFENSIVE_PACTS:
/*  378 */             M_SyncDefensivePacts.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_GUARANTEE_CLEAR:
/*  383 */             M_SyncGuarantee.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_GUARANTEE:
/*  387 */             M_SyncGuarantee.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case SYNC_DIPLOMACY_MILITARY_ACCESS_CLEAR:
/*  392 */             M_SyncMilitaryAccess.readCommandClear();
/*      */             break;
/*      */           
/*      */           case SYNC_DIPLOMACY_MILITARY_ACCESS:
/*  396 */             M_SyncMilitaryAccess.readObjData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS:
/*  401 */             m_MoveUnitsReceiver = new M_MoveUnitsReceiver();
/*      */             
/*  403 */             m_MoveUnitsReceiver.deserializeArmyMovementData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_UNITS_REQUEST:
/*  407 */             M_MoveUnits_Command_2.readMoveUnits_Request(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_UNITS_COMMANDS:
/*  411 */             M_MoveUnits_Command_2.readMoveUnitsCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS_MOVED_COMMANDS:
/*  416 */             M_MoveUnits_Moved.readMovedArmiesCommands_All(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_UNITS_CANCEL_COMMAND:
/*  421 */             M_MoveUnits_Cancel.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_OCCUPIED_COMMAND:
/*  426 */             M_Occupy.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_OCCUPIED_RETAKE_COMMAND:
/*  430 */             M_OccupyRetake.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INVEST_REQUEST:
/*  435 */             M_Invest.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INVEST_COMMANDS:
/*  439 */             M_Invest.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_TAX_REQUEST:
/*  444 */             M_TaxEfficiency.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_TAX_COMMANDS:
/*  448 */             M_TaxEfficiency.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_MANPOWER_REQUEST:
/*  453 */             M_IncreaseManpower.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_MANPOWER_COMMANDS:
/*  457 */             M_IncreaseManpower.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_GROWTH_RATE_REQUEST:
/*  462 */             M_GrowthRate.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_GROWTH_RATE_COMMANDS:
/*  466 */             M_GrowthRate.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_INC_INFRASTRUCTURE_REQUEST:
/*  471 */             M_Infrastructure.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_INC_INFRASTRUCTURE_COMMANDS:
/*  475 */             M_Infrastructure.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_CONVERT_RELIGION_REQUEST:
/*  480 */             M_ConvertReligion.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_CONVERT_RELIGION_COMMANDS:
/*  484 */             M_ConvertReligion.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_CREATE_CORE_REQUEST:
/*  489 */             M_CreateCore.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_CREATE_CORE_COMMANDS:
/*  493 */             M_CreateCore.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_REQUEST:
/*  498 */             M_BuildBuilding.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_COMMANDS:
/*  502 */             M_BuildBuilding.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILD_BUILDING_CANCEL_COMMAND:
/*  507 */             M_BuildBuildingCancel.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_WONDER_REQUEST:
/*  512 */             M_Wonder.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_WONDER_COMMANDS:
/*  516 */             M_Wonder.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_BUILDING_DESTROY_REQUEST:
/*  521 */             M_BuildingDestroy.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_BUILDING_DESTROY_COMMANDS:
/*  525 */             M_BuildingDestroy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RULER:
/*  530 */             M_Ruler.readRulerData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RULERS_LARGE:
/*  534 */             M_Ruler.reaRulersData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_RECRUIT:
/*  539 */             M_AdvisorRecruit.readAdvisorData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_RECRUIT_LARGE:
/*  543 */             M_Advisor.readAdvisorsData_All(byteBuffer, true);
/*      */             break;
/*      */           
/*      */           case ADVISOR_LARGE:
/*  547 */             M_Advisor.readAdvisorsData_All(byteBuffer, false);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_FIRE_REQUEST:
/*  552 */             M_AdvisorFire.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_FIRE_COMMAND:
/*  556 */             M_AdvisorFire.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_PROMOTE_REQUEST:
/*  561 */             M_AdvisorPromote.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVISOR_PROMOTE_COMMAND:
/*  565 */             M_AdvisorPromote.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVISOR_DIED_COMMAND:
/*  570 */             M_AdvisorDied.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BUDGET_TAXATION:
/*  575 */             M_BudgetTaxation.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case BUDGET_RESEARCH:
/*  579 */             M_BudgetResearch.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case BUDGET_MILITARY:
/*  583 */             M_BudgetMilitary.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LOAN_TAKE_REQUEST:
/*  588 */             M_LoanTake.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LOAN_TAKE_COMMAND:
/*  592 */             M_LoanTake.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LOAN_REPAY_REQUEST:
/*  597 */             M_LoanRepay.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LOAN_REPAY_COMMAND:
/*  601 */             M_LoanRepay.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_CAPITAL_CITY_REQUEST:
/*  606 */             M_UpgradeCapitalCity.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_CAPITAL_CITY_COMMAND:
/*  610 */             M_UpgradeCapitalCity.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_REQUEST:
/*  615 */             M_UpgradeMilitaryAcademy.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_COMMAND:
/*  619 */             M_UpgradeMilitaryAcademy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_GENERALS_REQUEST:
/*  624 */             M_UpgradeMilitaryAcademyForGenerals.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_MILITARY_ACADEMY_GENERALS_COMMAND:
/*  628 */             M_UpgradeMilitaryAcademyForGenerals.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_SUPREME_COURT_REQUEST:
/*  633 */             M_UpgradeSupremeCourt.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_SUPREME_COURT_COMMAND:
/*  637 */             M_UpgradeSupremeCourt.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case UPGRADE_NUCLEAR_REACTOR_REQUEST:
/*  642 */             M_UpgradeNuclearReactor.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case UPGRADE_NUCLEAR_REACTOR_COMMAND:
/*  646 */             M_UpgradeNuclearReactor.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case MOVE_CAPITAL_REQUEST:
/*  651 */             M_MoveCapital.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case MOVE_CAPITAL_COMMAND:
/*  655 */             M_MoveCapital.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_TACTICS:
/*  660 */             M_BattleTactics.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CHANGE_GOVERNMENT_REQUEST:
/*  665 */             M_ChangeGovernment.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_GOVERNMENT_COMMAND:
/*  669 */             M_ChangeGovernment.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_ARMY_REQUEST:
/*  674 */             M_ArmyRecruit.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RECRUIT_ARMY_COMMANDS:
/*  678 */             M_ArmyRecruit.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_CREATE_NEW_ARMY_COMMAND:
/*  683 */             M_CreateNewArmy.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case AI_CREATE_NEW_ARMY_COMMAND:
/*  688 */             M_CreateNewArmy_AI.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_RIVALS_REQUEST:
/*  693 */             M_Rivals.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_RIVALS_COMMANDS:
/*  697 */             M_Rivals.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_RIVALS_END_COMMAND:
/*  702 */             M_RivalsEnd_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_PLAYER:
/*  707 */             M_AllianceOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_REQUEST:
/*  712 */             M_Alliance.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_COMMANDS:
/*  716 */             M_Alliance.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ALLIANCE_ACCEPT_PLAYER:
/*  720 */             M_AllianceAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_REQUEST:
/*  725 */             M_DefensivePact.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_COMMANDS:
/*  729 */             M_DefensivePact.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_PLAYER:
/*  733 */             M_DefensivePactOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DEFENSIVE_PACT_ACCEPT_PLAYER:
/*  738 */             M_DefensivePactAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_REQUEST:
/*  742 */             M_NonAggressionPact.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS:
/*  746 */             M_NonAggressionPact.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_PLAYER:
/*  751 */             M_NonAggressionPactOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_NON_AGGRESSION_PACT_ACCEPT_PLAYER:
/*  755 */             M_NonAggressionPactAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_REQUEST:
/*  760 */             M_Guarantee.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_COMMANDS:
/*  764 */             M_Guarantee.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_PLAYER:
/*  768 */             M_GuaranteeOffer_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_GUARANTEE_ACCEPT_PLAYER:
/*  772 */             M_GuaranteeAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_OFFER_MILITARY_ACCESS_REQUEST:
/*  777 */             M_OfferMilitaryAccess.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MILITARY_ACCESS_COMMANDS:
/*  781 */             M_OfferMilitaryAccess.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_OFFER_MILITARY_ACCESS_PLAYER:
/*  785 */             M_OfferMilitaryAccess_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_REQUEST:
/*  789 */             M_DemandMilitaryAccess.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_PLAYER:
/*  793 */             M_DemandMilitaryAccess_Player.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER:
/*  797 */             M_DemandMilitaryAccessAccept_Player.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_REQUEST:
/*  802 */             M_ImproveRelations.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_COMMANDS:
/*  806 */             M_ImproveRelations.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_IMPROVE_RELATIONS_REMOVE_COMMAND:
/*  810 */             M_ImproveRelationsRemove.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_REQUEST:
/*  815 */             M_DamageRelations.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_COMMANDS:
/*  819 */             M_DamageRelations.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DAMAGE_RELATIONS_REMOVE_COMMAND:
/*  823 */             M_DamageRelationsRemove.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_SEND_INSULT_REQUEST:
/*  828 */             M_SendInsult.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SEND_INSULT_COMMANDS:
/*  832 */             M_SendInsult.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_DECLARE_WAR_REQUEST:
/*  837 */             M_DeclareWarRequest.readDeclareWarRequestData(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_DECLARE_WAR_COMMAND:
/*  841 */             M_DeclareWar.readDeclareWarData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_RESULT:
/*  846 */             M_BattleResult.readBattleData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case BATTLE_RESULT_ARMY:
/*  851 */             M_BattleResult.readBattleData_Army(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case LEGACY_UNLOCK_REQUEST:
/*  856 */             M_LegacyUnlock.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEGACY_UNLOCK_COMMAND:
/*  860 */             M_LegacyUnlock.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ADVANTAGE_UNLOCK_REQUEST:
/*  865 */             M_AdvantageUnlock.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ADVANTAGE_UNLOCK_COMMAND:
/*  869 */             M_AdvantageUnlock.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case TECHNOLOGY_UNLOCK_COMMAND:
/*  874 */             M_Research.readCommandAll(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RESEARCH_CHOOSE_TECHNOLOGY_REQUEST:
/*  879 */             M_Research.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RESEARCH_CHOOSE_TECHNOLOGY_COMMAND:
/*  883 */             M_Research.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_MERGE_REQUEST:
/*  888 */             M_Army_Merge.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case ARMY_MERGE_COMMANDS:
/*  892 */             M_Army_Merge.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case ARMY_REMOVE:
/*  897 */             M_Army_Remove.readData(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PEACE_TREATY_COMMAND:
/*  902 */             M_PeaceTreaty.readCommand(byteBuffer, false);
/*      */             break;
/*      */           
/*      */           case PEACE_TREATY_REQUEST:
/*  906 */             M_PeaceTreaty.readCommand(byteBuffer, true);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PEACE_TREATY_WHITE_COMMAND:
/*  911 */             M_WhitePeace.readCommand(byteBuffer, false);
/*      */             break;
/*      */           
/*      */           case PEACE_TREATY_WHITE_REQUEST:
/*  915 */             M_WhitePeace.readCommand(byteBuffer, true);
/*      */             break;
/*      */ 
/*      */           
/*      */           case JOIN_WAR_REQUEST:
/*  920 */             M_JoinWar.readRequest(byteBuffer);
/*      */             break;
/*      */           
/*      */           case JOIN_WAR_COMMAND:
/*  924 */             M_JoinWar.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case RECRUIT_GENERAL_COMMANDS_AI:
/*  929 */             M_General_Recruit_AI.readCommands(byteBuffer);
/*      */             break;
/*      */           
/*      */           case RECRUIT_GENERAL_COMMAND_PLAYER:
/*  933 */             M_General_Recruit_Player.readCommands(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case GENERAL_DIED_NOT_ASSIGNED_COMMAND:
/*  938 */             M_GeneralDied_NotAssigned.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case GENERAL_DIED_COMMAND:
/*  942 */             M_GeneralDied.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case GENERAL_ASSIGN_COMMAND:
/*  947 */             M_GeneralAssign.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case GENERAL_ASSIGN_COMMAND_2:
/*  951 */             M_GeneralAssign_2.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case VASSAL_TRIBUTE_COMMAND:
/*  956 */             M_Vassal_Tribute.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_MANPOWER_COMMAND:
/*  960 */             M_Vassal_Manpower.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case VASSAL_DECLARE_WAR_COMMAND:
/*  964 */             M_Vassal_DeclareWar.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CIV_LAW_REQUEST:
/*  969 */             M_Laws.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CIV_LAW_COMMAND:
/*  973 */             M_Laws.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_REQUEST:
/*  978 */             M_DecreaseRevolutionaryRisk.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case PROVINCE_DECREASE_REVOLUTIONARY_RISK_COMMAND:
/*  982 */             M_DecreaseRevolutionaryRisk.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case CIV_GOLD_UPDATE:
/*  987 */             M_Gold.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case REBELS_START:
/*  992 */             M_RebelsStart.readCommand(byteBuffer);
/*      */             break;
/*      */ 
/*      */           
/*      */           case DIPLOMACY_SELL_PROVINCE_REQUEST:
/*  997 */             M_SellProvince.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SELL_PROVINCE_COMMAND:
/* 1001 */             M_SellProvince.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SELL_VASSAL_REQUEST:
/* 1005 */             M_SellVassal.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_SELL_VASSAL_COMMAND:
/* 1009 */             M_SellVassal.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ANNEX_VASSAL_REQUEST:
/* 1013 */             M_AnnexVassal.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_ANNEX_VASSAL_COMMAND:
/* 1017 */             M_AnnexVassal.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case FORM_CIV_REQUEST:
/* 1021 */             M_FormCiv.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case FORM_CIV_COMMAND:
/* 1025 */             M_FormCiv.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_RELIGION_REQUEST:
/* 1029 */             M_ChangeReligion.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case CHANGE_RELIGION_COMMAND:
/* 1033 */             M_ChangeReligion.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MEETING_REQUEST:
/* 1037 */             M_MeetingRequest.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DIPLOMACY_MEETING_COMMAND:
/* 1041 */             M_MeetingRequest.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case KICK_PLAYER:
/* 1045 */             M_PlayersKick.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DROP_ATOMIC_BOMB_REQUEST:
/* 1049 */             M_DropAtomicBomb.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case DROP_ATOMIC_BOMB_COMMAND:
/* 1053 */             M_DropAtomicBomb.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEAGUE_VASSAL_OIL_BUILD_REQUEST:
/* 1057 */             M_VassalOilBuild.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEAGUE_VASSAL_OIL_BUILD_COMMAND:
/* 1061 */             M_VassalOilBuild.readCommand(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEAGUE_VASSAL_OIL_SIPHON_REQUEST:
/* 1065 */             M_VassalOilSiphon.readRequestHost(byteBuffer);
/*      */             break;
/*      */           
/*      */           case LEAGUE_VASSAL_OIL_SIPHON_COMMAND:
/* 1069 */             M_VassalOilSiphon.readCommand(byteBuffer);
/*      */             break;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 1075 */         byteBuffer.clear();
/*      */       } 
/* 1077 */     } catch (Exception exception) {
/*      */       
/* 1079 */       CFG.exceptionStack(exception);
/*      */       return;
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_ReadPacket.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */
