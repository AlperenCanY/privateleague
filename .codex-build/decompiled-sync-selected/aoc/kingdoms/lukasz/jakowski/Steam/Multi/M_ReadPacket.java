package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Split;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Update;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_ArmyRecruit;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy_AI;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleResult;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_AdvantageUnlock;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_BattleTactics;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeGovernment;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeReligion;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_FormCiv;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Gold;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Laws;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_LegacyUnlock;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Research;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorDied;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorFire;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorPromote;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorRecruit;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetMilitary;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetResearch;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Budget.M_BudgetTaxation;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_MoveCapital;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeCapitalCity;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademy;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeMilitaryAcademyForGenerals;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeNuclearReactor;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_UpgradeSupremeCourt;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanRepay;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan.M_LoanTake;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_DeclareWar;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Manpower;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Tribute;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactAccept_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactOffer_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccessAccept_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeAccept_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeOffer_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_MeetingRequest;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactAccept_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactOffer_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_RivalsEnd_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SellProvince;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceAccept_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceOffer_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign_2;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied_NotAssigned;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_Player;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Cancel;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Moved;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.OLD.M_MoveUnitsReceiver;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_Occupy;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_OccupyRetake;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_PeaceTreaty;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_WhitePeace;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuildingCancel;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildingDestroy;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_DecreaseRevolutionaryRisk;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Rebels.M_RebelsStart;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameStateTurn;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncArmies;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncAlliance;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncDefensivePacts;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncGuarantee;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncMilitaryAccess;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncNonAggression;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRelations;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRivals;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncTruces;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Advisors;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Generals;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWar;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWarRequest;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_JoinWar;
import com.codedisaster.steamworks.SteamID;
import java.nio.ByteBuffer;

public class M_ReadPacket {
   public static int BUFFER_SIZE_GAME_STATE = 256;
   public static int BUFFER_SIZE = 256072;
   public static int BUFFER_SIZE_MEDIUM = 256072;
   public static int BUFFER_SIZE_LARGE = 256072;
   public static int BUFFER_SIZE_COMMANDS = 256072;
   public static int BUFFER_SIZE_COMMANDS_LARGE = 256072;
   public static int channelsNumber = 3;
   public static int channelGameState = 0;
   public static int channelMain = 1;
   public static int channelLarge = 2;
   public static int channelCommands = 2;
   public static int channelCommandsLarge = 2;

   public M_ReadPacket() {
   }

   public static void processIncomingP2PPacket(int var0, int var1) {
      int[] var2 = new int[1];
      boolean var3 = SteamMultiManager.steamNetworking.isP2PPacketAvailable(var1, var2);
      if (var3 && var2[0] > 0) {
         ByteBuffer var4 = ByteBuffer.allocateDirect(var0);
         SteamID var5 = new SteamID();

         try {
            while(true) {
               int var7 = SteamMultiManager.steamNetworking.readP2PPacket(var5, var4, var1);
               if (var7 <= 0) {
                  return;
               }

               var4.limit(var7);
               int var8 = var4.getInt();
               M_MessageType var9 = M_MessageType.values()[var8];
               switch (var9) {
                  case BATTLE_STARTED_COMMANDS:
                     M_BattleStart.readCommands_All(var4);
                     break;
                  case NEW_GAME_SELECT_CIV_TO_HOST:
                     M_Players.readCivToHost(var4);
                     break;
                  case NEW_GAME_SELECT_CIV_TO_ALL:
                     M_Players.readCivToAll(var4);
                     break;
                  case SYNC_GAME_STATE:
                     M_GameState.readGameState(var4);
                     break;
                  case SYNC_GAME_STATE_TURN_COMMAND:
                     M_GameStateTurn.readGameState(var4);
                     break;
                  case SYNC_GAME_STATE_TURN_CHANNELS:
                     M_GameState.readChannelsTurnID(var4);
                     break;
                  case SYNC_GAME_STATE_TURN_TO_HOST:
                     M_GameStateTurn.readInTurnID_ToHost(var4);
                     break;
                  case SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME:
                     M_SyncTechnologiesInitGame.readData(var4);
                     break;
                  case SYNC_PROVINCES:
                     M_SyncProvinces.readData(var4);
                     break;
                  case SYNC_PROVINCES_CIVS:
                     M_SyncProvincesCivs.readData(var4);
                     break;
                  case SYNC_PROVINCES_CORES:
                     M_SyncProvincesCores.readData(var4);
                     break;
                  case SYNC_PROVINCES_POPULATION:
                     M_SyncProvincesPopulation.readData(var4);
                     break;
                  case ARMY_ADD:
                     M_Army_Add.readArmyData(var4);
                     break;
                  case ARMY_UPDATE:
                     M_Army_Update.readArmyData(var4);
                     break;
                  case ARMY_SPLIT_REQUEST:
                     M_Army_Split.readRequestHost(var4);
                     break;
                  case SYNC_ARMIES:
                     M_SyncArmies.readArmyData(var4);
                     break;
                  case SYNC_GENERALS_NOT_ASSIGNED:
                     M_SyncGeneralsNotAssigned.readData(var4);
                     break;
                  case SYNC_CIVILIZATIONS_DATA:
                     M_SyncCivilizationsData.reconstructCivilizationsData(var4);
                     break;
                  case SYNC_GV_ADVISORS:
                     M_GV_Advisors.readData(var4);
                     break;
                  case SYNC_GV_GENERALS:
                     M_GV_Generals.readData(var4);
                     break;
                  case SYNC_DIPLOMACY_RELATIONS_CLEAR:
                     M_SyncRelations.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_RELATIONS:
                     M_SyncRelations.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_TRUCES_CLEAR:
                     M_SyncTruces.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_TRUCES:
                     M_SyncTruces.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_RIVALS_CLEAR:
                     M_SyncRivals.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_RIVALS:
                     M_SyncRivals.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_ALLIANCES_CLEAR:
                     M_SyncAlliance.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_ALLIANCES:
                     M_SyncAlliance.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_NON_AGGRESSION_CLEAR:
                     M_SyncNonAggression.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_NON_AGGRESSION:
                     M_SyncNonAggression.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_DEFENSIVE_PACTS_CLEAR:
                     M_SyncDefensivePacts.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_DEFENSIVE_PACTS:
                     M_SyncDefensivePacts.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_GUARANTEE_CLEAR:
                     M_SyncGuarantee.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_GUARANTEE:
                     M_SyncGuarantee.readObjData(var4);
                     break;
                  case SYNC_DIPLOMACY_MILITARY_ACCESS_CLEAR:
                     M_SyncMilitaryAccess.readCommandClear();
                     break;
                  case SYNC_DIPLOMACY_MILITARY_ACCESS:
                     M_SyncMilitaryAccess.readObjData(var4);
                     break;
                  case MOVE_UNITS:
                     M_MoveUnitsReceiver var6 = new M_MoveUnitsReceiver();
                     var6.deserializeArmyMovementData(var4);
                     break;
                  case MOVE_UNITS_REQUEST:
                     M_MoveUnits_Command_2.readMoveUnits_Request(var4);
                     break;
                  case MOVE_UNITS_COMMANDS:
                     M_MoveUnits_Command_2.readMoveUnitsCommands_All(var4);
                     break;
                  case MOVE_UNITS_MOVED_COMMANDS:
                     M_MoveUnits_Moved.readMovedArmiesCommands_All(var4);
                     break;
                  case MOVE_UNITS_CANCEL_COMMAND:
                     M_MoveUnits_Cancel.readCommand(var4);
                     break;
                  case PROVINCE_OCCUPIED_COMMAND:
                     M_Occupy.readCommand(var4);
                     break;
                  case PROVINCE_OCCUPIED_RETAKE_COMMAND:
                     M_OccupyRetake.readCommand(var4);
                     break;
                  case PROVINCE_INVEST_REQUEST:
                     M_Invest.readRequestHost(var4);
                     break;
                  case PROVINCE_INVEST_COMMANDS:
                     M_Invest.readCommand(var4);
                     break;
                  case PROVINCE_INC_TAX_REQUEST:
                     M_TaxEfficiency.readRequestHost(var4);
                     break;
                  case PROVINCE_INC_TAX_COMMANDS:
                     M_TaxEfficiency.readCommand(var4);
                     break;
                  case PROVINCE_INC_MANPOWER_REQUEST:
                     M_IncreaseManpower.readRequestHost(var4);
                     break;
                  case PROVINCE_INC_MANPOWER_COMMANDS:
                     M_IncreaseManpower.readCommand(var4);
                     break;
                  case PROVINCE_INC_GROWTH_RATE_REQUEST:
                     M_GrowthRate.readRequestHost(var4);
                     break;
                  case PROVINCE_INC_GROWTH_RATE_COMMANDS:
                     M_GrowthRate.readCommand(var4);
                     break;
                  case PROVINCE_INC_INFRASTRUCTURE_REQUEST:
                     M_Infrastructure.readRequestHost(var4);
                     break;
                  case PROVINCE_INC_INFRASTRUCTURE_COMMANDS:
                     M_Infrastructure.readCommand(var4);
                     break;
                  case PROVINCE_CONVERT_RELIGION_REQUEST:
                     M_ConvertReligion.readRequestHost(var4);
                     break;
                  case PROVINCE_CONVERT_RELIGION_COMMANDS:
                     M_ConvertReligion.readCommand(var4);
                     break;
                  case PROVINCE_CREATE_CORE_REQUEST:
                     M_CreateCore.readRequestHost(var4);
                     break;
                  case PROVINCE_CREATE_CORE_COMMANDS:
                     M_CreateCore.readCommand(var4);
                     break;
                  case PROVINCE_BUILD_BUILDING_REQUEST:
                     M_BuildBuilding.readRequestHost(var4);
                     break;
                  case PROVINCE_BUILD_BUILDING_COMMANDS:
                     M_BuildBuilding.readCommand(var4);
                     break;
                  case PROVINCE_BUILD_BUILDING_CANCEL_COMMAND:
                     M_BuildBuildingCancel.readCommand(var4);
                     break;
                  case PROVINCE_WONDER_REQUEST:
                     M_Wonder.readRequestHost(var4);
                     break;
                  case PROVINCE_WONDER_COMMANDS:
                     M_Wonder.readCommand(var4);
                     break;
                  case PROVINCE_BUILDING_DESTROY_REQUEST:
                     M_BuildingDestroy.readRequestHost(var4);
                     break;
                  case PROVINCE_BUILDING_DESTROY_COMMANDS:
                     M_BuildingDestroy.readCommand(var4);
                     break;
                  case RULER:
                     M_Ruler.readRulerData(var4);
                     break;
                  case RULERS_LARGE:
                     M_Ruler.reaRulersData(var4);
                     break;
                  case ADVISOR_RECRUIT:
                     M_AdvisorRecruit.readAdvisorData(var4);
                     break;
                  case ADVISOR_RECRUIT_LARGE:
                     M_Advisor.readAdvisorsData_All(var4, true);
                     break;
                  case ADVISOR_LARGE:
                     M_Advisor.readAdvisorsData_All(var4, false);
                     break;
                  case ADVISOR_FIRE_REQUEST:
                     M_AdvisorFire.readRequestHost(var4);
                     break;
                  case ADVISOR_FIRE_COMMAND:
                     M_AdvisorFire.readCommand(var4);
                     break;
                  case ADVISOR_PROMOTE_REQUEST:
                     M_AdvisorPromote.readRequestHost(var4);
                     break;
                  case ADVISOR_PROMOTE_COMMAND:
                     M_AdvisorPromote.readCommand(var4);
                     break;
                  case ADVISOR_DIED_COMMAND:
                     M_AdvisorDied.readCommand(var4);
                     break;
                  case BUDGET_TAXATION:
                     M_BudgetTaxation.readCommand(var4);
                     break;
                  case BUDGET_RESEARCH:
                     M_BudgetResearch.readCommand(var4);
                     break;
                  case BUDGET_MILITARY:
                     M_BudgetMilitary.readCommand(var4);
                     break;
                  case LOAN_TAKE_REQUEST:
                     M_LoanTake.readRequestHost(var4);
                     break;
                  case LOAN_TAKE_COMMAND:
                     M_LoanTake.readCommand(var4);
                     break;
                  case LOAN_REPAY_REQUEST:
                     M_LoanRepay.readRequestHost(var4);
                     break;
                  case LOAN_REPAY_COMMAND:
                     M_LoanRepay.readCommand(var4);
                     break;
                  case UPGRADE_CAPITAL_CITY_REQUEST:
                     M_UpgradeCapitalCity.readRequestHost(var4);
                     break;
                  case UPGRADE_CAPITAL_CITY_COMMAND:
                     M_UpgradeCapitalCity.readCommand(var4);
                     break;
                  case UPGRADE_MILITARY_ACADEMY_REQUEST:
                     M_UpgradeMilitaryAcademy.readRequestHost(var4);
                     break;
                  case UPGRADE_MILITARY_ACADEMY_COMMAND:
                     M_UpgradeMilitaryAcademy.readCommand(var4);
                     break;
                  case UPGRADE_MILITARY_ACADEMY_GENERALS_REQUEST:
                     M_UpgradeMilitaryAcademyForGenerals.readRequestHost(var4);
                     break;
                  case UPGRADE_MILITARY_ACADEMY_GENERALS_COMMAND:
                     M_UpgradeMilitaryAcademyForGenerals.readCommand(var4);
                     break;
                  case UPGRADE_SUPREME_COURT_REQUEST:
                     M_UpgradeSupremeCourt.readRequestHost(var4);
                     break;
                  case UPGRADE_SUPREME_COURT_COMMAND:
                     M_UpgradeSupremeCourt.readCommand(var4);
                     break;
                  case UPGRADE_NUCLEAR_REACTOR_REQUEST:
                     M_UpgradeNuclearReactor.readRequestHost(var4);
                     break;
                  case UPGRADE_NUCLEAR_REACTOR_COMMAND:
                     M_UpgradeNuclearReactor.readCommand(var4);
                     break;
                  case MOVE_CAPITAL_REQUEST:
                     M_MoveCapital.readRequestHost(var4);
                     break;
                  case MOVE_CAPITAL_COMMAND:
                     M_MoveCapital.readCommand(var4);
                     break;
                  case BATTLE_TACTICS:
                     M_BattleTactics.readCommand(var4);
                     break;
                  case CHANGE_GOVERNMENT_REQUEST:
                     M_ChangeGovernment.readRequestHost(var4);
                     break;
                  case CHANGE_GOVERNMENT_COMMAND:
                     M_ChangeGovernment.readCommand(var4);
                     break;
                  case RECRUIT_ARMY_REQUEST:
                     M_ArmyRecruit.readRequestHost(var4);
                     break;
                  case RECRUIT_ARMY_COMMANDS:
                     M_ArmyRecruit.readCommands(var4);
                     break;
                  case RECRUIT_CREATE_NEW_ARMY_COMMAND:
                     M_CreateNewArmy.readCommand(var4);
                     break;
                  case AI_CREATE_NEW_ARMY_COMMAND:
                     M_CreateNewArmy_AI.readCommands(var4);
                     break;
                  case DIPLOMACY_RIVALS_REQUEST:
                     M_Rivals.readRequestHost(var4);
                     break;
                  case DIPLOMACY_RIVALS_COMMANDS:
                     M_Rivals.readCommand(var4);
                     break;
                  case DIPLOMACY_RIVALS_END_COMMAND:
                     M_RivalsEnd_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_ALLIANCE_PLAYER:
                     M_AllianceOffer_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_ALLIANCE_REQUEST:
                     M_Alliance.readRequestHost(var4);
                     break;
                  case DIPLOMACY_ALLIANCE_COMMANDS:
                     M_Alliance.readCommand(var4);
                     break;
                  case DIPLOMACY_ALLIANCE_ACCEPT_PLAYER:
                     M_AllianceAccept_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_DEFENSIVE_PACT_REQUEST:
                     M_DefensivePact.readRequestHost(var4);
                     break;
                  case DIPLOMACY_DEFENSIVE_PACT_COMMANDS:
                     M_DefensivePact.readCommand(var4);
                     break;
                  case DIPLOMACY_DEFENSIVE_PACT_PLAYER:
                     M_DefensivePactOffer_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_DEFENSIVE_PACT_ACCEPT_PLAYER:
                     M_DefensivePactAccept_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_NON_AGGRESSION_PACT_REQUEST:
                     M_NonAggressionPact.readRequestHost(var4);
                     break;
                  case DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS:
                     M_NonAggressionPact.readCommand(var4);
                     break;
                  case DIPLOMACY_NON_AGGRESSION_PACT_PLAYER:
                     M_NonAggressionPactOffer_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_NON_AGGRESSION_PACT_ACCEPT_PLAYER:
                     M_NonAggressionPactAccept_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_GUARANTEE_REQUEST:
                     M_Guarantee.readRequestHost(var4);
                     break;
                  case DIPLOMACY_GUARANTEE_COMMANDS:
                     M_Guarantee.readCommand(var4);
                     break;
                  case DIPLOMACY_GUARANTEE_PLAYER:
                     M_GuaranteeOffer_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_GUARANTEE_ACCEPT_PLAYER:
                     M_GuaranteeAccept_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_OFFER_MILITARY_ACCESS_REQUEST:
                     M_OfferMilitaryAccess.readRequestHost(var4);
                     break;
                  case DIPLOMACY_MILITARY_ACCESS_COMMANDS:
                     M_OfferMilitaryAccess.readCommand(var4);
                     break;
                  case DIPLOMACY_OFFER_MILITARY_ACCESS_PLAYER:
                     M_OfferMilitaryAccess_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_DEMAND_MILITARY_ACCESS_REQUEST:
                     M_DemandMilitaryAccess.readRequestHost(var4);
                     break;
                  case DIPLOMACY_DEMAND_MILITARY_ACCESS_PLAYER:
                     M_DemandMilitaryAccess_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER:
                     M_DemandMilitaryAccessAccept_Player.readCommand(var4);
                     break;
                  case DIPLOMACY_IMPROVE_RELATIONS_REQUEST:
                     M_ImproveRelations.readRequestHost(var4);
                     break;
                  case DIPLOMACY_IMPROVE_RELATIONS_COMMANDS:
                     M_ImproveRelations.readCommand(var4);
                     break;
                  case DIPLOMACY_IMPROVE_RELATIONS_REMOVE_COMMAND:
                     M_ImproveRelationsRemove.readCommand(var4);
                     break;
                  case DIPLOMACY_DAMAGE_RELATIONS_REQUEST:
                     M_DamageRelations.readRequestHost(var4);
                     break;
                  case DIPLOMACY_DAMAGE_RELATIONS_COMMANDS:
                     M_DamageRelations.readCommand(var4);
                     break;
                  case DIPLOMACY_DAMAGE_RELATIONS_REMOVE_COMMAND:
                     M_DamageRelationsRemove.readCommand(var4);
                     break;
                  case DIPLOMACY_SEND_INSULT_REQUEST:
                     M_SendInsult.readRequestHost(var4);
                     break;
                  case DIPLOMACY_SEND_INSULT_COMMANDS:
                     M_SendInsult.readCommand(var4);
                     break;
                  case DIPLOMACY_DECLARE_WAR_REQUEST:
                     M_DeclareWarRequest.readDeclareWarRequestData(var4);
                     break;
                  case DIPLOMACY_DECLARE_WAR_COMMAND:
                     M_DeclareWar.readDeclareWarData(var4);
                     break;
                  case BATTLE_RESULT:
                     M_BattleResult.readBattleData(var4);
                     break;
                  case BATTLE_RESULT_ARMY:
                     M_BattleResult.readBattleData_Army(var4);
                     break;
                  case LEGACY_UNLOCK_REQUEST:
                     M_LegacyUnlock.readRequestHost(var4);
                     break;
                  case LEGACY_UNLOCK_COMMAND:
                     M_LegacyUnlock.readCommand(var4);
                     break;
                  case ADVANTAGE_UNLOCK_REQUEST:
                     M_AdvantageUnlock.readRequestHost(var4);
                     break;
                  case ADVANTAGE_UNLOCK_COMMAND:
                     M_AdvantageUnlock.readCommand(var4);
                     break;
                  case TECHNOLOGY_UNLOCK_COMMAND:
                     M_Research.readCommandAll(var4);
                     break;
                  case RESEARCH_CHOOSE_TECHNOLOGY_REQUEST:
                     M_Research.readRequestHost(var4);
                     break;
                  case RESEARCH_CHOOSE_TECHNOLOGY_COMMAND:
                     M_Research.readCommand(var4);
                     break;
                  case ARMY_MERGE_REQUEST:
                     M_Army_Merge.readRequestHost(var4);
                     break;
                  case ARMY_MERGE_COMMANDS:
                     M_Army_Merge.readCommands(var4);
                     break;
                  case ARMY_REMOVE:
                     M_Army_Remove.readData(var4);
                     break;
                  case PEACE_TREATY_COMMAND:
                     M_PeaceTreaty.readCommand(var4, false);
                     break;
                  case PEACE_TREATY_REQUEST:
                     M_PeaceTreaty.readCommand(var4, true);
                     break;
                  case PEACE_TREATY_WHITE_COMMAND:
                     M_WhitePeace.readCommand(var4, false);
                     break;
                  case PEACE_TREATY_WHITE_REQUEST:
                     M_WhitePeace.readCommand(var4, true);
                     break;
                  case JOIN_WAR_REQUEST:
                     M_JoinWar.readRequest(var4);
                     break;
                  case JOIN_WAR_COMMAND:
                     M_JoinWar.readCommand(var4);
                     break;
                  case RECRUIT_GENERAL_COMMANDS_AI:
                     M_General_Recruit_AI.readCommands(var4);
                     break;
                  case RECRUIT_GENERAL_COMMAND_PLAYER:
                     M_General_Recruit_Player.readCommands(var4);
                     break;
                  case GENERAL_DIED_NOT_ASSIGNED_COMMAND:
                     M_GeneralDied_NotAssigned.readCommand(var4);
                     break;
                  case GENERAL_DIED_COMMAND:
                     M_GeneralDied.readCommand(var4);
                     break;
                  case GENERAL_ASSIGN_COMMAND:
                     M_GeneralAssign.readCommand(var4);
                     break;
                  case GENERAL_ASSIGN_COMMAND_2:
                     M_GeneralAssign_2.readCommand(var4);
                     break;
                  case VASSAL_TRIBUTE_COMMAND:
                     M_Vassal_Tribute.readCommand(var4);
                     break;
                  case VASSAL_MANPOWER_COMMAND:
                     M_Vassal_Manpower.readCommand(var4);
                     break;
                  case VASSAL_DECLARE_WAR_COMMAND:
                     M_Vassal_DeclareWar.readCommand(var4);
                     break;
                  case CIV_LAW_REQUEST:
                     M_Laws.readRequestHost(var4);
                     break;
                  case CIV_LAW_COMMAND:
                     M_Laws.readCommand(var4);
                     break;
                  case PROVINCE_DECREASE_REVOLUTIONARY_RISK_REQUEST:
                     M_DecreaseRevolutionaryRisk.readRequestHost(var4);
                     break;
                  case PROVINCE_DECREASE_REVOLUTIONARY_RISK_COMMAND:
                     M_DecreaseRevolutionaryRisk.readCommand(var4);
                     break;
                  case CIV_GOLD_UPDATE:
                     M_Gold.readCommand(var4);
                     break;
                  case REBELS_START:
                     M_RebelsStart.readCommand(var4);
                     break;
                  case DIPLOMACY_SELL_PROVINCE_REQUEST:
                     M_SellProvince.readRequestHost(var4);
                     break;
                  case DIPLOMACY_SELL_PROVINCE_COMMAND:
                     M_SellProvince.readCommand(var4);
                     break;
                  case FORM_CIV_REQUEST:
                     M_FormCiv.readRequestHost(var4);
                     break;
                  case FORM_CIV_COMMAND:
                     M_FormCiv.readCommand(var4);
                     break;
                  case CHANGE_RELIGION_REQUEST:
                     M_ChangeReligion.readRequestHost(var4);
                     break;
                  case CHANGE_RELIGION_COMMAND:
                     M_ChangeReligion.readCommand(var4);
                     break;
                  case DIPLOMACY_MEETING_REQUEST:
                     M_MeetingRequest.readRequestHost(var4);
                     break;
                  case DIPLOMACY_MEETING_COMMAND:
                     M_MeetingRequest.readCommand(var4);
                     break;
                  case KICK_PLAYER:
                     M_PlayersKick.readCommand(var4);
               }

               var4.clear();
            }
         } catch (Exception var10) {
            CFG.exceptionStack(var10);
         }
      }
   }
}
