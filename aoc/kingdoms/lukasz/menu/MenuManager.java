/*      */ package aoc.kingdoms.lukasz.menu;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.events.Event;
/*      */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.RendererGame;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*      */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceHover;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menus.CloudsMenu;
/*      */ import aoc.kingdoms.lukasz.menus.Dialog;
/*      */ import aoc.kingdoms.lukasz.menus.EmptyMenu;
/*      */ import aoc.kingdoms.lukasz.menus.InitGame;
/*      */ import aoc.kingdoms.lukasz.menus.Init_SelectLanguage;
/*      */ import aoc.kingdoms.lukasz.menus.Init_SelectMap;
/*      */ import aoc.kingdoms.lukasz.menus.Init_SelectMap2;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSaveScenario;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSavedGame;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSavingGame;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_Load_Workshop;
/*      */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*      */ import aoc.kingdoms.lukasz.menus.MainMenu_Stats;
/*      */ import aoc.kingdoms.lukasz.menus.MainMenu_StatsEmpty;
/*      */ import aoc.kingdoms.lukasz.menus.Menu_LoadGames_List;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobby;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobbyCreate;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiPassword;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.NewGameCiv;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.NewGameFlags;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame_Settings;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.Scenarios.Scenarios;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.Scenarios.ScenariosList_NewGame;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.Scenarios.ScenariosList_NewGame_Buttons;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.Scenarios.Scenarios_Campaign_Buttons;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.Scenarios.Scenarios_Campaign_Vertical;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.Scenarios.Scenarios_Campaign_VerticalScenarios;
/*      */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Menu;
/*      */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Resolution;
/*      */ import aoc.kingdoms.lukasz.menus.Settings.Settings_UIScale;
/*      */ import aoc.kingdoms.lukasz.menus.WorkshopMenu;
/*      */ import aoc.kingdoms.lukasz.menusEditor.CreateCiv;
/*      */ import aoc.kingdoms.lukasz.menusEditor.CreateCivGroup;
/*      */ import aoc.kingdoms.lukasz.menusEditor.CreateCivReligion;
/*      */ import aoc.kingdoms.lukasz.menusEditor.CreateCiv_Flag;
/*      */ import aoc.kingdoms.lukasz.menusEditor.Editor;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivsAlphabet;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEdit;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEditGroup;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEditReligion;
/*      */ import aoc.kingdoms.lukasz.menusEditor.ManageMods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.AllianceSpecial.InGame_AllianceSpecial;
/*      */ import aoc.kingdoms.lukasz.menusInGame.AllianceSpecial.InGame_AllianceSpecialReformHRE;
/*      */ import aoc.kingdoms.lukasz.menusInGame.AtomicNukes.InGame_BuildAtomicBomb;
/*      */ import aoc.kingdoms.lukasz.menusInGame.AtomicNukes.InGame_Nukes;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_BattleArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_BattleArmyDefenders;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_BattleReport;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle_Full;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle_FullEmpty;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_Budget;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetBalanceProvinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetExpensesBuildingsMaintenance;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetExpensesMaintenance;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetIncomeBuildings;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetIncomeEconomy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetIncomeProduction;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetIncomeProvinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_BudgetIncomeTaxation;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_BuildingsGroup;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_BuildingsGroupID;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_Destroy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_CivRank;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_AggressiveExpansion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_ArmiesRegiments;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_CapitalCity;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Compare;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Economy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Government;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_List;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_MilitaryAcademy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Population;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Provinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Religion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_UnlockedTechnologies;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion.InGame_ChangeIdeology;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion.InGame_ChangeIdeology2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion.InGame_ChangeReligion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion.InGame_ChangeReligion2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Build;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Buildings2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Core;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_DevelopInfrastructure;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Espionage;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_ExploitEconomy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_GoldenAges;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseGrowthRate;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseManpower;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseTaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_InvestInEconomy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Law;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Missions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Multi;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Provinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Religion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Stats;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldAlliances;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldCivs;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldDefensive;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldNonAggression;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldSearch;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldTruces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldVassals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldWars;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Alliance;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_AllianceList;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_CallAllies;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DefensivePact;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DemandMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_FormCiv;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Guarantee;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Intervene;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_LiberateCivilization;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_NonAggression;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_OfferMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_RivalsList;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals_End;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SellProvince;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendGift;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendInsult;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendSpy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_ShareTechnology;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageAlliance;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageCallToWar;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageDefensivePact;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageDemandsMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageGift;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageGuarantee;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageInsult;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageNonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsEmpty;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket_Resource;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_LeagueResourceMarket;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods_LargestProducers;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods_Provinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Graph.InGame_GraphPopulation;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_AdvisorRecruit;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Armies;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ArmyCustomize;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Audio;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_BattleTactics;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivilizationAdvantages;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivilizationAdvantages2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CurrentSituation;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Disband;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Encyclopedia;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Escape;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_EscapeEmpty;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Event;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_GameLost;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_GeneralRecruit;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_HideUI;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Legacies;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_LegaciesEmpty;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ListOfBuildings;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ListOfUnits;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Loan;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_LoanRepay;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MapModes;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Messages;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MessagesWars;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MissionTree;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Missions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MoveCapital_PopUp;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Notifications;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Ranking;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReleaseAVassal;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReorganizeUnits;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Revolutions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_SaveGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonders;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info_2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Laws.InGame_LawReform;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Laws.InGame_Laws;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Peace.InGame_Peace;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmyTopBar;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmyUnits;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy_Invasion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy_Move;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy_Regroup;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfoBuildings;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo_Army;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceSiege;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy_NewArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy_NewArmy_Battlefield;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitMercenaries;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitSameType;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_Right;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightEconomy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGoods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGoodsProvinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGovernment;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightInfrastructure;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightPopulation;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightProvinceIncome;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightQueue;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightReligion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightTaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightWonders;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTreeEmpty;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeCapital;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeMilitaryAcademy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeMilitaryAcademyForGenerals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeNuclearReactor;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Upgrade.InGame_UpgradeSupremeCourt;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapArmyPosition;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapContinents;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapContinentsList;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapEconomy;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapEconomy_Random;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapEdit;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapGeoRegions;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapGeoRegionsList;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapGrowthRate;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapGrowthRate_Random;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapLines;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapLinesWaves;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapOptimizationRegions;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapPortPosition;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceConnections;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceConnectionsList;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceNamePoints;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapResources;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapResourcesList;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapSeaProvinces;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapTerrainType;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapTerrainTypeList;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_CivSelect;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_FormableCiv;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_FormableCivClaimants;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_FormableCivFormable;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_FormableCivs;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_GenerateSuggestedCivilizations;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_PrintMap;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMaps;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioAlliances;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioAlliancesList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDeclareWar;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDeclareWarList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDefensive;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDefensiveList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioGuarantee;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioGuaranteeList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioMilitaryAccessList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioNonAggression;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioNonAggressionList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioRelations;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioRelationsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioTruces;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioTrucesList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioVassals;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioVassalsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioArmies;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioArmies_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssignCivs;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssignList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign_InGame;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign_InGameCivs;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioAssign_InGameList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioBuildings;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioBuildings_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCivilizations;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCivilizationsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCores;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCores_InProvinces;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCores_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCreateAlliance;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCreateAllianceList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCreateAlliance_Alliances;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCreateAlliance_AlliancesList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioEconomy;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioEconomy_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioGeneratePreview;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioGovernment;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioGovernment_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioPopulation;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioPopulation_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioReligion;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioReligion_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioSettings;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Scenario_Calendar;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenariosList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Technology.ScenarioTechnologyCivs;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Technology.ScenarioTechnologyCivs_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Technology.ScenarioTechnology_Default;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Technology.ScenarioTechnology_Default_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWasteland;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWastelandContinents;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWastelandContinentsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWastelandOptions;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ public class MenuManager
/*      */ {
/*  364 */   private List<List<Menu>> menus = new ArrayList<>();
/*  365 */   private List<List<Integer>> orderOfMenu = new ArrayList<>();
/*      */   
/*  367 */   public Menu dialogMenu = (Menu)new Dialog();
/*      */   
/*  369 */   private List<Toast> lToast = new ArrayList<>();
/*  370 */   private int iToastSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  374 */   private int viewID = 0;
/*      */   
/*      */   private ColorPicker colorPicker;
/*  377 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*  378 */   public static SparksAnimation sparksAnimationHover = new SparksAnimation();
/*  379 */   public static SparksAnimation sparksAnimationSidebar = new SparksAnimation();
/*  380 */   public static SparksAnimation sparksAnimationSidebarActive = new SparksAnimation();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  385 */   public int INIT_GAME_MENU = -1;
/*  386 */   public int INIT_GAME_MENU_SELECT_MAP = -1;
/*  387 */   public int INIT_GAME_MENU_LANGUAGE = -1;
/*      */   
/*  389 */   public int MAINMENU = -1;
/*  390 */   public int MAINMENU_STATS = -1;
/*  391 */   public int LOAD_GAMES_LIST = -1;
/*      */   
/*  393 */   public int CLOUDS_MENU = -1;
/*      */   
/*  395 */   public int IN_GAME = -1;
/*  396 */   public int IN_GAME_MAPMODES = -1;
/*  397 */   public int IN_GAME_PROVINCE_ARMY = -1;
/*  398 */   public int IN_GAME_PROVINCE_ARMY_UNITS = -1;
/*  399 */   public int IN_GAME_PROVINCE_ARMY_TOP_BAR = -1;
/*  400 */   public int IN_GAME_PROVINCE_ARMY_MOVE = -1;
/*  401 */   public int IN_GAME_ESCAPE = -1;
/*  402 */   public int IN_GAME_ESCAPE_EMPTY = -1;
/*  403 */   public int IN_GAME_RECRUIT_ARMY = -1;
/*  404 */   public int IN_GAME_RECRUIT_ARMY_BATTLEFIELD = -1;
/*  405 */   public int IN_GAME_GENERALS = -1;
/*  406 */   public int IN_GAME_GENERAL_RECRUIT = -1;
/*  407 */   public int IN_GAME_BUILDINGS = -1;
/*  408 */   public int IN_GAME_BUILDINGS_GROUP_0 = -1;
/*  409 */   public int IN_GAME_BUILDINGS_GROUP_1 = -1;
/*  410 */   public int IN_GAME_BUILDINGS_GROUP_2 = -1;
/*  411 */   public int IN_GAME_BUILDINGS_GROUP_3 = -1;
/*  412 */   public int IN_GAME_ARMIES = -1;
/*  413 */   public int IN_GAME_CIV = -1;
/*  414 */   public int IN_GAME_COURT = -1;
/*  415 */   public int IN_GAME_COURT_OPTIONS = -1;
/*  416 */   public int IN_GAME_COURT_OPTIONS2 = -1;
/*  417 */   public int IN_GAME_RIGHT = -1;
/*  418 */   public int IN_GAME_RIGHT_QUEUE = -1;
/*  419 */   public int IN_GAME_NOTIFICATION = -1;
/*  420 */   public int IN_GAME_ADVISOR_RECRUIT = -1;
/*  421 */   public int IN_GAME_CHOOSE_TECHNOLOGY = -1;
/*  422 */   public int IN_GAME_NUKES = -1;
/*  423 */   public int IN_GAME_TECHNOLOGY_TREE = -1;
/*  424 */   public int IN_GAME_TECHNOLOGY_TREE_EMPTY = -1;
/*      */   
/*  426 */   public int IN_GAME_BATTLE_FULL = -1;
/*  427 */   public int IN_GAME_BATTLE_FULL_EMPTY = -1;
/*  428 */   public int IN_GAME_BUDGET = -1;
/*  429 */   public int IN_GAME_TAKE_LOAN = -1;
/*  430 */   public int IN_GAME_TAKE_LOAN_REPAY = -1;
/*  431 */   public int IN_GAME_EVENT = -1;
/*  432 */   public int IN_GAME_CURRENT_SITUATION = -1;
/*      */   
/*  434 */   public int IN_GAME_MESSAGES = -1;
/*  435 */   public int IN_GAME_WARS = -1;
/*  436 */   public int IN_GAME_CONSOLE = -1;
/*  437 */   public int IN_GAME_SAVE_GAME = -1;
/*      */   
/*  439 */   public int IN_GAME_POP_UP = -1;
/*      */   
/*  441 */   public int IN_GAME_CIV_BONUSES = -1;
/*  442 */   public int IN_GAME_PROVINCE_BONUSES = -1;
/*      */   
/*  444 */   public int IN_GAME_GOODS_CIV = -1;
/*      */   
/*  446 */   public int IN_GAME_GOODS = -1;
/*  447 */   public int IN_GAME_GOODS_EMPTY = -1;
/*  448 */   public int IN_GAME_WONDER = -1;
/*      */   
/*  450 */   public int IN_GAME_LEGACIES = -1;
/*  451 */   public int IN_GAME_LEGACIES_EMPTY = -1;
/*  452 */   public int IN_GAME_LEGACIES_INFO = -1;
/*      */   
/*  454 */   public int IN_GAME_HIDE_UI = -1;
/*      */   
/*  456 */   public int IN_GAME_INFO = -1;
/*      */   
/*  458 */   public int IN_GAME_PROVINCE_INFO = -1;
/*  459 */   public int IN_GAME_PROVINCE_INFO_BUILDINGS = -1;
/*  460 */   public int IN_GAME_PROVINCE_INFO_ARMY = -1;
/*  461 */   public int IN_GAME_REORGANIZE_UNITS = -1;
/*  462 */   public int IN_GAME_DISBAND_UNITS = -1;
/*  463 */   public int IN_GAME_BATTLE = -1;
/*  464 */   public int IN_GAME_BATTLE_ARMY = -1;
/*  465 */   public int IN_GAME_BATTLE_ARMY_DEFENDERS = -1;
/*      */   
/*  467 */   public int IN_GAME_SIEGE = -1;
/*  468 */   public int IN_GAME_WAR = -1;
/*  469 */   public int IN_GAME_PEACE = -1;
/*      */   
/*  471 */   public int NEW_GAME = -1;
/*  472 */   public int NEW_GAME_CIV = -1;
/*  473 */   public int NEW_GAME_SETTINGS = -1;
/*  474 */   public int NEW_GAME_FLAGS = -1;
/*  475 */   public int SCENARIOS = -1;
/*  476 */   public int SCENARIOS_CAMPAIGN = -1;
/*      */   
/*  478 */   public int MULTIPLAYER = -1;
/*  479 */   public int MULTIPLAYER_LOBBY = -1;
/*  480 */   public int MULTIPLAYER_LOBBY_CIV = -1;
/*  481 */   public int MULTIPLAYER_CREATE_LOBBY = -1;
/*  482 */   public int MULTIPLAYER_PASSWORD = -1;
/*      */   
/*  484 */   public int GAME_LOST = -1;
/*      */   
/*  486 */   public int EDITOR = -1;
/*  487 */   public int EDITOR_GAMECIVS = -1;
/*  488 */   public int EDITOR_GAMECIVS_EDIT = -1;
/*  489 */   public int EDITOR_GAMECIVS_EDIT_RELIGION = -1;
/*  490 */   public int EDITOR_GAMECIVS_EDIT_GROUP = -1;
/*      */ 
/*      */   
/*  493 */   public int CREATE_CIV = -1;
/*  494 */   public int CREATE_CIV_RELIGION = -1;
/*  495 */   public int CREATE_CIV_GROUP = -1;
/*  496 */   public int CREATE_CIV_FLAG = -1;
/*      */   
/*  498 */   public int EDITOR_MAPS = -1;
/*  499 */   public int EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS = -1;
/*  500 */   public int EDITOR_MAPS_EDIT = -1;
/*  501 */   public int EDITOR_MAPS_EDIT_SEA_PROVINCES = -1;
/*  502 */   public int EDITOR_MAPS_EDIT_ARMY_POSITION = -1;
/*  503 */   public int EDITOR_MAPS_EDIT_PORT_POSITION = -1;
/*  504 */   public int EDITOR_MAPS_EDIT_TERRAIN = -1;
/*  505 */   public int EDITOR_MAPS_EDIT_RESOURCE = -1;
/*  506 */   public int EDITOR_SELECT_PROVINCES = -1;
/*  507 */   public int EDITOR_MAPS_EDIT_CONTINENTS = -1;
/*  508 */   public int EDITOR_MAPS_EDIT_GEO_REGION = -1;
/*  509 */   public int EDITOR_MAPS_EDIT_OPTIMIZATION_REGIONS = -1;
/*  510 */   public int EDITOR_MAPS_EDIT_GROWTH_RATE = -1;
/*  511 */   public int EDITOR_MAPS_EDIT_FORMABLE_CIVS = -1;
/*  512 */   public int EDITOR_MAPS_EDIT_FORMABLE_CIV = -1;
/*  513 */   public int EDITOR_MAPS_EDIT_CIV_SELECT = -1;
/*  514 */   public int EDITOR_MAPS_EDIT_ECONOMY = -1;
/*  515 */   public int EDITOR_MAPS_EDIT_PROVINCE_NAMES = -1;
/*  516 */   public int EDITOR_MAPS_EDIT_LINES = -1;
/*  517 */   public int EDITOR_MAPS_EDIT_WAVES = -1;
/*  518 */   public int EDITOR_MAPS_EDIT_SUGGESTED_CIVILIZATIONS = -1;
/*      */   
/*  520 */   public int PRINT_A_MAP = -1;
/*      */   
/*  522 */   public int SETTINGS = -1;
/*  523 */   public int SETTINGS_RESOLUTION = -1;
/*  524 */   public int SETTINGS_UI = -1;
/*      */   
/*  526 */   public int EDITOR_SCENARIOS_LIST = -1;
/*      */   
/*  528 */   public int SCENARIO_WASTELAND_CONTINENTS = -1;
/*  529 */   public int SCENARIO_WASTELAND = -1;
/*  530 */   public int SCENARIO_CIVILIZATIONS = -1;
/*  531 */   public int SCENARIO_CIVILIZATIONS_LIST = -1;
/*  532 */   public int SCENARIO_ASSIGN = -1;
/*  533 */   public int SCENARIO_ASSIGN_CIVS = -1;
/*  534 */   public int SCENARIO_TECHNOLOGIES = -1;
/*  535 */   public int SCENARIO_TECHNOLOGIES_CIVS = -1;
/*  536 */   public int SCENARIO_SETTINGS = -1;
/*  537 */   public int SCENARIO_CALENDAR = -1;
/*  538 */   public int SCENARIO_ARMIES = -1;
/*  539 */   public int SCENARIO_POPULATION = -1;
/*  540 */   public int SCENARIO_ECONOMY = -1;
/*  541 */   public int SCENARIO_GOVERNMENT = -1;
/*  542 */   public int SCENARIO_BUILDINGS = -1;
/*  543 */   public int SCENARIO_CORES = -1;
/*  544 */   public int SCENARIO_CORES_LIST = -1;
/*  545 */   public int SCENARIO_CORES_LIST_IN_PROVINCE = -1;
/*  546 */   public int SCENARIO_RELIGION = -1;
/*  547 */   public int SCENARIO_RELIGION_LIST = -1;
/*      */   
/*  549 */   public int SCENARIO_ASSIGN_IN_GAME = -1;
/*  550 */   public int SCENARIO_ASSIGN_IN_GAME_CIVS = -1;
/*      */   
/*  552 */   public int SCENARIO_PREVIEW = -1;
/*      */ 
/*      */   
/*  555 */   public int SCENARIO_RELATIONS = -1;
/*  556 */   public int SCENARIO_VASSALS = -1;
/*  557 */   public int SCENARIO_TRUCES = -1;
/*  558 */   public int SCENARIO_DECLARE_WAR = -1;
/*  559 */   public int SCENARIO_ALLIANCES = -1;
/*  560 */   public int SCENARIO_NON_AGGRESSION = -1;
/*  561 */   public int SCENARIO_GUARANTEE = -1;
/*  562 */   public int SCENARIO_DEFENSIVE = -1;
/*  563 */   public int SCENARIO_MILITARY_ACCESS = -1;
/*      */   
/*  565 */   public int SCENARIO_CREATE_ALLIANCE = -1;
/*  566 */   public int SCENARIO_CREATE_ALLIANCE_EDIT = -1;
/*      */   
/*  568 */   public int WORKSHOP = -1;
/*  569 */   public int MANAGE_MODS = -1;
/*      */   
/*  571 */   public int LOAD_STUFF = -1; private int activeSliderMenuID; private int activeMenuElementID; private boolean menu_MoveInnerElements; private int iSliderMenuStartPosY; private int iSliderMenuActionDownPosY; private boolean updateSliderMenuPosY; private int iSliderMenuStartPosX; private int iSliderMenuActionDownPosX; private boolean updateSliderMenuPosX; private boolean menu_MoveByTitleMode; private boolean menuResizeMode; private boolean menuResizeLEFT; private boolean closeMenuMode; private boolean colorPickerMode; private boolean pieChartMode; private boolean textScrollableMode; private boolean sliderMode; public boolean graphVertical_ScrollMode_Y; public boolean graphVertical_ScrollMode_X; private int fromViewID; private int toViewID; private boolean backAnimation;
/*      */   private float animationChangeViewPosX;
/*      */   private int animationStepID;
/*      */   
/*      */   public final int getViewID(View eView) {
/*      */     try {
/*  577 */       switch (eView) {
/*      */         case SLIDER:
/*  579 */           if (this.INIT_GAME_MENU == -1) {
/*  580 */             this.INIT_GAME_MENU = addMenu((Menu)new InitGame());
/*      */           }
/*      */           
/*  583 */           return this.INIT_GAME_MENU;
/*      */         
/*      */         case PIECHART_WITH_STATS:
/*  586 */           if (this.INIT_GAME_MENU_SELECT_MAP == -1) {
/*  587 */             if (CFG.isDesktop()) {
/*  588 */               this.INIT_GAME_MENU_SELECT_MAP = addMenu((Menu)new Init_SelectMap());
/*      */             } else {
/*      */               
/*  591 */               this.INIT_GAME_MENU_SELECT_MAP = addMenu((Menu)new Init_SelectMap2());
/*      */             } 
/*      */           }
/*      */           
/*  595 */           return this.INIT_GAME_MENU_SELECT_MAP;
/*      */         
/*      */         case TEXT_SCROLLABLE:
/*  598 */           if (this.INIT_GAME_MENU_LANGUAGE == -1) {
/*  599 */             this.INIT_GAME_MENU_LANGUAGE = addMenu((Menu)new Init_SelectLanguage());
/*      */           }
/*      */           
/*  602 */           return this.INIT_GAME_MENU_LANGUAGE;
/*      */         
/*      */         case GRAPH_VERTICAL:
/*  605 */           if (this.LOAD_STUFF == -1) {
/*  606 */             this.LOAD_STUFF = addMenu((Menu)new Menu_LoadScenario());
/*      */           } else {
/*      */             
/*  609 */             ((List<Menu_LoadScenario>)this.menus.get(this.LOAD_STUFF)).set(0, new Menu_LoadScenario());
/*      */           } 
/*      */           
/*  612 */           return this.LOAD_STUFF;
/*      */         
/*      */         case null:
/*  615 */           if (this.LOAD_STUFF == -1) {
/*  616 */             this.LOAD_STUFF = addMenu((Menu)new Menu_LoadSaveScenario());
/*      */           } else {
/*      */             
/*  619 */             ((List<Menu_LoadSaveScenario>)this.menus.get(this.LOAD_STUFF)).set(0, new Menu_LoadSaveScenario());
/*      */           } 
/*      */           
/*  622 */           return this.LOAD_STUFF;
/*      */         
/*      */         case null:
/*  625 */           if (this.LOAD_STUFF == -1) {
/*  626 */             this.LOAD_STUFF = addMenu((Menu)new Menu_LoadSavingGame());
/*      */           } else {
/*      */             
/*  629 */             ((List<Menu_LoadSavingGame>)this.menus.get(this.LOAD_STUFF)).set(0, new Menu_LoadSavingGame());
/*      */           } 
/*      */           
/*  632 */           return this.LOAD_STUFF;
/*      */         
/*      */         case null:
/*  635 */           if (this.LOAD_STUFF == -1) {
/*  636 */             this.LOAD_STUFF = addMenu((Menu)new Menu_LoadSavedGame());
/*      */           } else {
/*      */             
/*  639 */             ((List<Menu_LoadSavedGame>)this.menus.get(this.LOAD_STUFF)).set(0, new Menu_LoadSavedGame());
/*      */           } 
/*      */           
/*  642 */           return this.LOAD_STUFF;
/*      */         
/*      */         case null:
/*  645 */           if (this.LOAD_STUFF == -1) {
/*  646 */             this.LOAD_STUFF = addMenu((Menu)new Menu_Load_Workshop());
/*      */           } else {
/*      */             
/*  649 */             ((List<Menu_Load_Workshop>)this.menus.get(this.LOAD_STUFF)).set(0, new Menu_Load_Workshop());
/*      */           } 
/*      */           
/*  652 */           return this.LOAD_STUFF;
/*      */         
/*      */         case null:
/*  655 */           if (this.MAINMENU == -1) {
/*  656 */             this.MAINMENU = addMenu((Menu)new MainMenu());
/*      */           } else {
/*      */             
/*  659 */             ((Menu)((List<Menu>)this.menus.get(this.MAINMENU)).get(0)).setVisible(false);
/*  660 */             ((List<MainMenu>)this.menus.get(this.MAINMENU)).set(0, new MainMenu());
/*      */           } 
/*      */           
/*  663 */           return this.MAINMENU;
/*      */         
/*      */         case null:
/*  666 */           if (this.MAINMENU_STATS == -1) {
/*  667 */             this.MAINMENU_STATS = addMenu((Menu)new MainMenu_Stats());
/*  668 */             addNextMenuToView(this.MAINMENU_STATS, (Menu)new MainMenu_StatsEmpty());
/*      */           } else {
/*      */             
/*  671 */             ((Menu)((List<Menu>)this.menus.get(this.MAINMENU_STATS)).get(0)).setVisible(false);
/*  672 */             ((List<MainMenu_Stats>)this.menus.get(this.MAINMENU_STATS)).set(0, new MainMenu_Stats());
/*      */           } 
/*      */           
/*  675 */           return this.MAINMENU_STATS;
/*      */         
/*      */         case null:
/*  678 */           if (this.LOAD_GAMES_LIST == -1) {
/*  679 */             this.LOAD_GAMES_LIST = addMenu((Menu)new Menu_LoadGames_List());
/*      */           } else {
/*      */             
/*  682 */             ((Menu)((List<Menu>)this.menus.get(this.LOAD_GAMES_LIST)).get(0)).setVisible(false);
/*  683 */             ((List<Menu_LoadGames_List>)this.menus.get(this.LOAD_GAMES_LIST)).set(0, new Menu_LoadGames_List());
/*      */           } 
/*      */           
/*  686 */           return this.LOAD_GAMES_LIST;
/*      */ 
/*      */         
/*      */         case null:
/*  690 */           if (this.MULTIPLAYER == -1) {
/*  691 */             this.MULTIPLAYER = addMenu((Menu)new MultiGames());
/*      */           } else {
/*      */             
/*  694 */             ((List<MultiGames>)this.menus.get(this.MULTIPLAYER)).set(0, new MultiGames());
/*      */           } 
/*      */           
/*  697 */           return this.MULTIPLAYER;
/*      */ 
/*      */         
/*      */         case null:
/*  701 */           if (this.MULTIPLAYER_CREATE_LOBBY == -1) {
/*  702 */             this.MULTIPLAYER_CREATE_LOBBY = addMenu((Menu)new MultiLobbyCreate(true));
/*      */           } else {
/*      */             
/*  705 */             ((List<MultiLobbyCreate>)this.menus.get(this.MULTIPLAYER_CREATE_LOBBY)).set(0, new MultiLobbyCreate(true));
/*      */           } 
/*      */           
/*  708 */           return this.MULTIPLAYER_CREATE_LOBBY;
/*      */ 
/*      */         
/*      */         case null:
/*  712 */           if (this.MULTIPLAYER_LOBBY == -1) {
/*  713 */             this.MULTIPLAYER_LOBBY = addMenu((Menu)new MultiLobby());
/*  714 */             this.MULTIPLAYER_LOBBY_CIV = addNextMenuToView(this.MULTIPLAYER_LOBBY, (Menu)new NewGameCiv());
/*      */           } else {
/*      */             
/*  717 */             ((List<MultiLobby>)this.menus.get(this.MULTIPLAYER_LOBBY)).set(0, new MultiLobby());
/*  718 */             ((List<NewGameCiv>)this.menus.get(this.MULTIPLAYER_LOBBY)).set(this.MULTIPLAYER_LOBBY_CIV, new NewGameCiv());
/*      */           } 
/*      */           
/*  721 */           return this.MULTIPLAYER_LOBBY;
/*      */ 
/*      */         
/*      */         case null:
/*  725 */           if (this.MULTIPLAYER_PASSWORD == -1) {
/*  726 */             this.MULTIPLAYER_PASSWORD = addMenu((Menu)new MultiPassword());
/*      */           } else {
/*      */             
/*  729 */             ((List<MultiPassword>)this.menus.get(this.MULTIPLAYER_PASSWORD)).set(0, new MultiPassword());
/*      */           } 
/*      */           
/*  732 */           return this.MULTIPLAYER_PASSWORD;
/*      */ 
/*      */         
/*      */         case null:
/*  736 */           if (this.NEW_GAME == -1) {
/*  737 */             this.NEW_GAME = addMenu((Menu)new NewGame());
/*  738 */             this.NEW_GAME_CIV = addNextMenuToView(this.NEW_GAME, (Menu)new NewGameCiv());
/*  739 */             this.NEW_GAME_SETTINGS = addNextMenuToView(this.NEW_GAME, (Menu)new NewGame_Settings());
/*  740 */             this.NEW_GAME_FLAGS = addNextMenuToView(this.NEW_GAME, (Menu)new NewGameFlags());
/*      */           } else {
/*      */             
/*  743 */             NewGame.lTime = CFG.currentTimeMillis;
/*  744 */             rebuildNewGameCiv();
/*      */             
/*  746 */             ((List<NewGameFlags>)this.menus.get(this.NEW_GAME)).set(this.NEW_GAME_FLAGS, new NewGameFlags());
/*      */           } 
/*      */           
/*  749 */           return this.NEW_GAME;
/*      */ 
/*      */         
/*      */         case null:
/*  753 */           if (this.GAME_LOST == -1) {
/*  754 */             this.GAME_LOST = addMenu((Menu)new InGame_GameLost());
/*      */           } else {
/*      */             
/*  757 */             ((List<InGame_GameLost>)this.menus.get(this.GAME_LOST)).set(0, new InGame_GameLost());
/*      */           } 
/*      */           
/*  760 */           return this.GAME_LOST;
/*      */ 
/*      */         
/*      */         case null:
/*  764 */           if (this.CLOUDS_MENU == -1) {
/*  765 */             this.CLOUDS_MENU = addMenu((Menu)new CloudsMenu());
/*      */           } else {
/*      */             
/*  768 */             ((List<CloudsMenu>)this.menus.get(this.CLOUDS_MENU)).set(0, new CloudsMenu());
/*      */           } 
/*      */           
/*  771 */           return this.CLOUDS_MENU;
/*      */         
/*      */         case null:
/*  774 */           if (this.WORKSHOP == -1) {
/*  775 */             this.WORKSHOP = addMenu((Menu)new WorkshopMenu());
/*      */           } else {
/*      */             
/*  778 */             ((List<WorkshopMenu>)this.menus.get(this.WORKSHOP)).set(0, new WorkshopMenu());
/*      */           } 
/*      */           
/*  781 */           return this.WORKSHOP;
/*      */ 
/*      */         
/*      */         case null:
/*  785 */           if (this.MANAGE_MODS == -1) {
/*  786 */             this.MANAGE_MODS = addMenu((Menu)new ManageMods());
/*      */           } else {
/*      */             
/*  789 */             ((List<ManageMods>)this.menus.get(this.MANAGE_MODS)).set(0, new ManageMods());
/*      */           } 
/*      */           
/*  792 */           return this.MANAGE_MODS;
/*      */ 
/*      */         
/*      */         case null:
/*  796 */           if (this.SCENARIOS == -1) {
/*  797 */             this.SCENARIOS = addMenu((Menu)new Scenarios());
/*      */             
/*  799 */             if (Scenarios.SCENARIOS_DEFAULT_MODE) {
/*  800 */               addNextMenuToView(this.SCENARIOS, (Menu)new ScenariosList_NewGame());
/*      */             } else {
/*  802 */               addNextMenuToView(this.SCENARIOS, (Menu)new ScenariosList_NewGame_Buttons());
/*      */             } 
/*      */           } else {
/*      */             
/*  806 */             ((List<Scenarios>)this.menus.get(this.SCENARIOS)).set(0, new Scenarios());
/*      */             
/*  808 */             if (Scenarios.SCENARIOS_DEFAULT_MODE) {
/*  809 */               ((List<ScenariosList_NewGame>)this.menus.get(this.SCENARIOS)).set(1, new ScenariosList_NewGame());
/*      */             } else {
/*  811 */               ((List<ScenariosList_NewGame_Buttons>)this.menus.get(this.SCENARIOS)).set(1, new ScenariosList_NewGame_Buttons());
/*      */             } 
/*      */           } 
/*      */           
/*  815 */           return this.SCENARIOS;
/*      */ 
/*      */         
/*      */         case null:
/*  819 */           if (this.SCENARIOS_CAMPAIGN == -1) {
/*  820 */             this.SCENARIOS_CAMPAIGN = addMenu((Menu)new Scenarios_Campaign_Vertical());
/*      */             
/*  822 */             if (Scenarios.SCENARIOS_DEFAULT_MODE) {
/*  823 */               addNextMenuToView(this.SCENARIOS_CAMPAIGN, (Menu)new Scenarios_Campaign_VerticalScenarios());
/*      */             } else {
/*  825 */               addNextMenuToView(this.SCENARIOS_CAMPAIGN, (Menu)new Scenarios_Campaign_Buttons());
/*      */             } 
/*      */           } else {
/*      */             
/*  829 */             ((List<Scenarios_Campaign_Vertical>)this.menus.get(this.SCENARIOS_CAMPAIGN)).set(0, new Scenarios_Campaign_Vertical());
/*      */             
/*  831 */             if (Scenarios.SCENARIOS_DEFAULT_MODE) {
/*  832 */               ((List<Scenarios_Campaign_VerticalScenarios>)this.menus.get(this.SCENARIOS_CAMPAIGN)).set(1, new Scenarios_Campaign_VerticalScenarios());
/*      */             } else {
/*  834 */               ((List<Scenarios_Campaign_Buttons>)this.menus.get(this.SCENARIOS_CAMPAIGN)).set(1, new Scenarios_Campaign_Buttons());
/*      */             } 
/*      */           } 
/*      */           
/*  838 */           return this.SCENARIOS_CAMPAIGN;
/*      */ 
/*      */         
/*      */         case null:
/*  842 */           if (this.SETTINGS == -1) {
/*  843 */             this.SETTINGS = addMenu((Menu)new Settings_Menu());
/*  844 */             addNextMenuToView(this.SETTINGS, (Menu)new EmptyMenu());
/*      */           } else {
/*      */             
/*  847 */             ((List<Settings_Menu>)this.menus.get(this.SETTINGS)).set(0, new Settings_Menu());
/*  848 */             ((List<EmptyMenu>)this.menus.get(this.SETTINGS)).set(1, new EmptyMenu());
/*      */           } 
/*      */           
/*  851 */           return this.SETTINGS;
/*      */ 
/*      */         
/*      */         case null:
/*  855 */           if (this.SETTINGS_RESOLUTION == -1) {
/*  856 */             this.SETTINGS_RESOLUTION = addMenu((Menu)new Settings_Resolution());
/*  857 */             addNextMenuToView(this.SETTINGS_RESOLUTION, (Menu)new EmptyMenu());
/*      */           } else {
/*      */             
/*  860 */             ((List<Settings_Resolution>)this.menus.get(this.SETTINGS_RESOLUTION)).set(0, new Settings_Resolution());
/*  861 */             ((List<EmptyMenu>)this.menus.get(this.SETTINGS_RESOLUTION)).set(1, new EmptyMenu());
/*      */           } 
/*      */           
/*  864 */           return this.SETTINGS_RESOLUTION;
/*      */ 
/*      */         
/*      */         case null:
/*  868 */           if (this.SETTINGS_UI == -1) {
/*  869 */             this.SETTINGS_UI = addMenu((Menu)new Settings_UIScale());
/*  870 */             addNextMenuToView(this.SETTINGS_UI, (Menu)new EmptyMenu());
/*      */           } else {
/*      */             
/*  873 */             ((List<Settings_UIScale>)this.menus.get(this.SETTINGS_UI)).set(0, new Settings_UIScale());
/*  874 */             ((List<EmptyMenu>)this.menus.get(this.SETTINGS_UI)).set(1, new EmptyMenu());
/*      */           } 
/*      */           
/*  877 */           return this.SETTINGS_UI;
/*      */ 
/*      */         
/*      */         case null:
/*  881 */           if (this.IN_GAME_LEGACIES == -1) {
/*  882 */             this.IN_GAME_LEGACIES = addMenu((Menu)new InGame_Legacies());
/*  883 */             this.IN_GAME_LEGACIES_EMPTY = addNextMenuToView(this.IN_GAME_LEGACIES, (Menu)new InGame_LegaciesEmpty());
/*  884 */             this.IN_GAME_LEGACIES_INFO = addNextMenuToView(this.IN_GAME_LEGACIES, (Menu)new EmptyMenu());
/*      */           } else {
/*      */             
/*  887 */             rebuildInGame_Legacies();
/*      */           } 
/*      */           
/*  890 */           return this.IN_GAME_LEGACIES;
/*      */ 
/*      */         
/*      */         case null:
/*  894 */           if (this.IN_GAME_HIDE_UI == -1) {
/*  895 */             this.IN_GAME_HIDE_UI = addMenu((Menu)new InGame_HideUI());
/*      */           } else {
/*      */             
/*  898 */             ((List<InGame_HideUI>)this.menus.get(this.IN_GAME_HIDE_UI)).set(0, new InGame_HideUI());
/*      */           } 
/*      */           
/*  901 */           return this.IN_GAME_HIDE_UI;
/*      */ 
/*      */         
/*      */         case null:
/*  905 */           if (this.IN_GAME == -1) {
/*  906 */             this.IN_GAME = addMenu((Menu)new InGame());
/*  907 */             this.IN_GAME_MAPMODES = addNextMenuToView(this.IN_GAME, (Menu)new InGame_MapModes());
/*      */             
/*  909 */             this.IN_GAME_CIV_BONUSES = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  911 */             this.IN_GAME_PROVINCE_ARMY = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  912 */             this.IN_GAME_PROVINCE_ARMY_UNITS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  913 */             this.IN_GAME_PROVINCE_ARMY_TOP_BAR = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  914 */             this.IN_GAME_PROVINCE_ARMY_MOVE = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  915 */             this.IN_GAME_ESCAPE = addNextMenuToView(this.IN_GAME, (Menu)new InGame_Escape());
/*  916 */             this.IN_GAME_ESCAPE_EMPTY = addNextMenuToView(this.IN_GAME, (Menu)new InGame_EscapeEmpty());
/*  917 */             this.IN_GAME_RECRUIT_ARMY = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  918 */             this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */ 
/*      */             
/*  921 */             this.IN_GAME_BUILDINGS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  922 */             this.IN_GAME_BUILDINGS_GROUP_0 = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  923 */             this.IN_GAME_BUILDINGS_GROUP_1 = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  924 */             this.IN_GAME_BUILDINGS_GROUP_2 = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  925 */             this.IN_GAME_BUILDINGS_GROUP_3 = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  927 */             this.IN_GAME_GOODS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  928 */             this.IN_GAME_GOODS_EMPTY = addNextMenuToView(this.IN_GAME, (Menu)new InGame_GoodsEmpty());
/*  929 */             this.IN_GAME_GOODS_CIV = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  930 */             this.IN_GAME_WONDER = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  932 */             this.IN_GAME_INFO = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  934 */             this.IN_GAME_PROVINCE_INFO = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  935 */             this.IN_GAME_PROVINCE_INFO_BUILDINGS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  936 */             this.IN_GAME_PROVINCE_INFO_ARMY = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  937 */             this.IN_GAME_REORGANIZE_UNITS = addNextMenuToView(this.IN_GAME, (Menu)new InGame_ReorganizeUnits());
/*  938 */             this.IN_GAME_DISBAND_UNITS = addNextMenuToView(this.IN_GAME, (Menu)new InGame_Disband());
/*      */             
/*  940 */             this.IN_GAME_BATTLE = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  941 */             this.IN_GAME_BATTLE_ARMY = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  942 */             this.IN_GAME_BATTLE_ARMY_DEFENDERS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  944 */             this.IN_GAME_SIEGE = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  945 */             this.IN_GAME_WAR = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  946 */             this.IN_GAME_PEACE = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  948 */             this.IN_GAME_GENERALS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  949 */             this.IN_GAME_GENERAL_RECRUIT = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  950 */             this.IN_GAME_ARMIES = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  951 */             this.IN_GAME_RIGHT = addNextMenuToView(this.IN_GAME, (Menu)new InGame_Right());
/*  952 */             this.IN_GAME_RIGHT_QUEUE = addNextMenuToView(this.IN_GAME, (Menu)new InGame_RightQueue());
/*  953 */             this.IN_GAME_NOTIFICATION = addNextMenuToView(this.IN_GAME, (Menu)new InGame_Notifications());
/*      */             
/*  955 */             this.IN_GAME_PROVINCE_BONUSES = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  957 */             this.IN_GAME_CIV = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  959 */             this.IN_GAME_COURT = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  960 */             this.IN_GAME_COURT_OPTIONS = addNextMenuToView(this.IN_GAME, (Menu)new InGame_CourtOptions());
/*  961 */             this.IN_GAME_COURT_OPTIONS2 = addNextMenuToView(this.IN_GAME, (Menu)new InGame_CourtOptions2());
/*      */             
/*  963 */             this.IN_GAME_ADVISOR_RECRUIT = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  965 */             this.IN_GAME_CHOOSE_TECHNOLOGY = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  966 */             this.IN_GAME_TECHNOLOGY_TREE = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  967 */             this.IN_GAME_TECHNOLOGY_TREE_EMPTY = addNextMenuToView(this.IN_GAME, (Menu)new InGame_TechnologyTreeEmpty());
/*  968 */             this.IN_GAME_BATTLE_FULL = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  969 */             this.IN_GAME_BATTLE_FULL_EMPTY = addNextMenuToView(this.IN_GAME, (Menu)new InGame_Battle_FullEmpty());
/*  970 */             this.IN_GAME_NUKES = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  972 */             this.IN_GAME_TAKE_LOAN = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  973 */             this.IN_GAME_TAKE_LOAN_REPAY = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  975 */             this.IN_GAME_CONSOLE = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  976 */             this.IN_GAME_SAVE_GAME = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  978 */             this.IN_GAME_POP_UP = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  980 */             this.IN_GAME_BUDGET = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  981 */             this.IN_GAME_EVENT = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*  982 */             this.IN_GAME_CURRENT_SITUATION = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  984 */             this.IN_GAME_MESSAGES = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */             
/*  986 */             this.IN_GAME_WARS = addNextMenuToView(this.IN_GAME, (Menu)new EmptyMenu());
/*      */           } else {
/*      */             
/*  989 */             ((List<InGame_CourtOptions2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT_OPTIONS2, new InGame_CourtOptions2());
/*      */           } 
/*      */           
/*  992 */           InGame.updateDrawOver();
/*      */           
/*  994 */           return this.IN_GAME;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         case null:
/* 1002 */           if (this.EDITOR == -1) {
/* 1003 */             this.EDITOR = addMenu((Menu)new Editor());
/*      */           }
/*      */           
/* 1006 */           return this.EDITOR;
/*      */ 
/*      */         
/*      */         case null:
/* 1010 */           if (this.EDITOR_GAMECIVS == -1) {
/* 1011 */             this.EDITOR_GAMECIVS = addMenu((Menu)new GameCivs());
/* 1012 */             addNextMenuToView(this.EDITOR_GAMECIVS, (Menu)new GameCivsAlphabet());
/*      */           } else {
/*      */             
/* 1015 */             ((Menu)((List<Menu>)this.menus.get(this.EDITOR_GAMECIVS)).get(0)).setVisible(false);
/*      */             
/* 1017 */             ((List<GameCivs>)this.menus.get(this.EDITOR_GAMECIVS)).set(0, new GameCivs());
/* 1018 */             ((List<GameCivsAlphabet>)this.menus.get(this.EDITOR_GAMECIVS)).set(1, new GameCivsAlphabet());
/*      */           } 
/*      */           
/* 1021 */           return this.EDITOR_GAMECIVS;
/*      */         
/*      */         case null:
/* 1024 */           if (this.CREATE_CIV == -1) {
/* 1025 */             this.CREATE_CIV = addMenu((Menu)new CreateCiv());
/* 1026 */             this.CREATE_CIV_RELIGION = addNextMenuToView(this.CREATE_CIV, (Menu)new CreateCivReligion());
/* 1027 */             this.CREATE_CIV_GROUP = addNextMenuToView(this.CREATE_CIV, (Menu)new CreateCivGroup());
/* 1028 */             this.CREATE_CIV_FLAG = addNextMenuToView(this.CREATE_CIV, (Menu)new CreateCiv_Flag());
/*      */           } else {
/*      */             
/* 1031 */             ((List<CreateCiv>)this.menus.get(this.CREATE_CIV)).set(0, new CreateCiv());
/* 1032 */             ((List<CreateCivReligion>)this.menus.get(this.CREATE_CIV)).set(this.CREATE_CIV_RELIGION, new CreateCivReligion());
/* 1033 */             ((List<CreateCivGroup>)this.menus.get(this.CREATE_CIV)).set(this.CREATE_CIV_GROUP, new CreateCivGroup());
/* 1034 */             ((List<CreateCiv_Flag>)this.menus.get(this.CREATE_CIV)).set(this.CREATE_CIV_FLAG, new CreateCiv_Flag());
/*      */           } 
/*      */           
/* 1037 */           return this.CREATE_CIV;
/*      */         
/*      */         case null:
/* 1040 */           if (this.EDITOR_GAMECIVS_EDIT == -1) {
/* 1041 */             this.EDITOR_GAMECIVS_EDIT = addMenu((Menu)new GameCivsEdit());
/* 1042 */             this.EDITOR_GAMECIVS_EDIT_RELIGION = addNextMenuToView(this.EDITOR_GAMECIVS_EDIT, (Menu)new GameCivsEditReligion());
/* 1043 */             this.EDITOR_GAMECIVS_EDIT_GROUP = addNextMenuToView(this.EDITOR_GAMECIVS_EDIT, (Menu)new GameCivsEditGroup());
/*      */           } else {
/*      */             
/* 1046 */             ((List<GameCivsEdit>)this.menus.get(this.EDITOR_GAMECIVS_EDIT)).set(0, new GameCivsEdit());
/*      */           } 
/*      */           
/* 1049 */           return this.EDITOR_GAMECIVS_EDIT;
/*      */ 
/*      */         
/*      */         case null:
/* 1053 */           if (this.EDITOR_MAPS == -1) {
/* 1054 */             this.EDITOR_MAPS = addMenu((Menu)new EditorMaps());
/*      */           }
/*      */           
/* 1057 */           return this.EDITOR_MAPS;
/*      */ 
/*      */         
/*      */         case null:
/* 1061 */           if (this.EDITOR_MAPS_EDIT == -1) {
/* 1062 */             this.EDITOR_MAPS_EDIT = addMenu((Menu)new EditorMapEdit());
/*      */           }
/*      */           
/* 1065 */           return this.EDITOR_MAPS_EDIT;
/*      */ 
/*      */         
/*      */         case null:
/* 1069 */           if (this.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS == -1) {
/* 1070 */             this.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS = addMenu((Menu)new EditorMapProvinceConnections());
/* 1071 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS, (Menu)new EditorMapProvinceConnectionsList());
/*      */           } 
/*      */           
/* 1074 */           return this.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS;
/*      */ 
/*      */         
/*      */         case null:
/* 1078 */           if (this.EDITOR_MAPS_EDIT_GROWTH_RATE == -1) {
/* 1079 */             this.EDITOR_MAPS_EDIT_GROWTH_RATE = addMenu((Menu)new EditorMapGrowthRate());
/* 1080 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_GROWTH_RATE, (Menu)new EditorMapGrowthRate_Random());
/*      */           } 
/*      */           
/* 1083 */           return this.EDITOR_MAPS_EDIT_GROWTH_RATE;
/*      */ 
/*      */         
/*      */         case null:
/* 1087 */           if (this.EDITOR_MAPS_EDIT_FORMABLE_CIVS == -1) {
/* 1088 */             this.EDITOR_MAPS_EDIT_FORMABLE_CIVS = addMenu((Menu)new EditorMap_FormableCivs());
/*      */           } else {
/*      */             
/* 1091 */             ((List<EditorMap_FormableCivs>)this.menus.get(this.EDITOR_MAPS_EDIT_FORMABLE_CIVS)).set(0, new EditorMap_FormableCivs());
/*      */           } 
/*      */           
/* 1094 */           return this.EDITOR_MAPS_EDIT_FORMABLE_CIVS;
/*      */ 
/*      */         
/*      */         case null:
/* 1098 */           if (this.EDITOR_MAPS_EDIT_FORMABLE_CIV == -1) {
/* 1099 */             this.EDITOR_MAPS_EDIT_FORMABLE_CIV = addMenu((Menu)new EditorMap_FormableCiv());
/* 1100 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_FORMABLE_CIV, (Menu)new EditorMap_FormableCivClaimants());
/* 1101 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_FORMABLE_CIV, (Menu)new EditorMap_FormableCivFormable());
/*      */           } else {
/*      */             
/* 1104 */             ((List<EditorMap_FormableCiv>)this.menus.get(this.EDITOR_MAPS_EDIT_FORMABLE_CIV)).set(0, new EditorMap_FormableCiv());
/* 1105 */             ((List<EditorMap_FormableCivClaimants>)this.menus.get(this.EDITOR_MAPS_EDIT_FORMABLE_CIV)).set(1, new EditorMap_FormableCivClaimants());
/* 1106 */             ((List<EditorMap_FormableCivFormable>)this.menus.get(this.EDITOR_MAPS_EDIT_FORMABLE_CIV)).set(2, new EditorMap_FormableCivFormable());
/*      */           } 
/*      */           
/* 1109 */           return this.EDITOR_MAPS_EDIT_FORMABLE_CIV;
/*      */ 
/*      */         
/*      */         case null:
/* 1113 */           if (this.EDITOR_MAPS_EDIT_CIV_SELECT == -1) {
/* 1114 */             this.EDITOR_MAPS_EDIT_CIV_SELECT = addMenu((Menu)new EditorMap_CivSelect());
/*      */           } else {
/*      */             
/* 1117 */             ((List<EditorMap_CivSelect>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).set(0, new EditorMap_CivSelect());
/*      */           } 
/*      */           
/* 1120 */           return this.EDITOR_MAPS_EDIT_CIV_SELECT;
/*      */ 
/*      */         
/*      */         case null:
/* 1124 */           if (this.EDITOR_MAPS_EDIT_ECONOMY == -1) {
/* 1125 */             this.EDITOR_MAPS_EDIT_ECONOMY = addMenu((Menu)new EditorMapEconomy());
/* 1126 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_ECONOMY, (Menu)new EditorMapEconomy_Random());
/*      */           } 
/*      */           
/* 1129 */           return this.EDITOR_MAPS_EDIT_ECONOMY;
/*      */ 
/*      */         
/*      */         case null:
/* 1133 */           if (this.EDITOR_MAPS_EDIT_SEA_PROVINCES == -1) {
/* 1134 */             this.EDITOR_MAPS_EDIT_SEA_PROVINCES = addMenu((Menu)new EditorMapSeaProvinces());
/*      */           }
/*      */           
/* 1137 */           return this.EDITOR_MAPS_EDIT_SEA_PROVINCES;
/*      */ 
/*      */         
/*      */         case null:
/* 1141 */           if (this.EDITOR_MAPS_EDIT_ARMY_POSITION == -1) {
/* 1142 */             this.EDITOR_MAPS_EDIT_ARMY_POSITION = addMenu((Menu)new EditorMapArmyPosition());
/*      */           }
/*      */           
/* 1145 */           return this.EDITOR_MAPS_EDIT_ARMY_POSITION;
/*      */ 
/*      */         
/*      */         case null:
/* 1149 */           if (this.EDITOR_MAPS_EDIT_PROVINCE_NAMES == -1) {
/* 1150 */             this.EDITOR_MAPS_EDIT_PROVINCE_NAMES = addMenu((Menu)new EditorMapProvinceNamePoints());
/*      */           }
/*      */           
/* 1153 */           return this.EDITOR_MAPS_EDIT_PROVINCE_NAMES;
/*      */ 
/*      */         
/*      */         case null:
/* 1157 */           if (this.EDITOR_MAPS_EDIT_LINES == -1) {
/* 1158 */             this.EDITOR_MAPS_EDIT_LINES = addMenu((Menu)new EditorMapLines());
/*      */           }
/*      */           
/* 1161 */           return this.EDITOR_MAPS_EDIT_LINES;
/*      */ 
/*      */         
/*      */         case null:
/* 1165 */           if (this.EDITOR_MAPS_EDIT_WAVES == -1) {
/* 1166 */             this.EDITOR_MAPS_EDIT_WAVES = addMenu((Menu)new EditorMapLinesWaves());
/*      */           }
/*      */           
/* 1169 */           return this.EDITOR_MAPS_EDIT_WAVES;
/*      */ 
/*      */         
/*      */         case null:
/* 1173 */           if (this.EDITOR_MAPS_EDIT_SUGGESTED_CIVILIZATIONS == -1) {
/* 1174 */             this.EDITOR_MAPS_EDIT_SUGGESTED_CIVILIZATIONS = addMenu((Menu)new EditorMap_GenerateSuggestedCivilizations());
/*      */           } else {
/*      */             
/* 1177 */             ((List<EditorMap_GenerateSuggestedCivilizations>)this.menus.get(this.EDITOR_MAPS_EDIT_SUGGESTED_CIVILIZATIONS)).set(0, new EditorMap_GenerateSuggestedCivilizations());
/*      */           } 
/*      */           
/* 1180 */           return this.EDITOR_MAPS_EDIT_SUGGESTED_CIVILIZATIONS;
/*      */ 
/*      */         
/*      */         case null:
/* 1184 */           if (this.PRINT_A_MAP == -1) {
/* 1185 */             this.PRINT_A_MAP = addMenu((Menu)new EditorMap_PrintMap());
/*      */           } else {
/*      */             
/* 1188 */             ((List<EditorMap_PrintMap>)this.menus.get(this.PRINT_A_MAP)).set(0, new EditorMap_PrintMap());
/*      */           } 
/*      */           
/* 1191 */           return this.PRINT_A_MAP;
/*      */ 
/*      */         
/*      */         case null:
/* 1195 */           if (this.EDITOR_MAPS_EDIT_PORT_POSITION == -1) {
/* 1196 */             this.EDITOR_MAPS_EDIT_PORT_POSITION = addMenu((Menu)new EditorMapPortPosition());
/*      */           }
/*      */           
/* 1199 */           return this.EDITOR_MAPS_EDIT_PORT_POSITION;
/*      */ 
/*      */         
/*      */         case null:
/* 1203 */           if (this.EDITOR_MAPS_EDIT_TERRAIN == -1) {
/* 1204 */             this.EDITOR_MAPS_EDIT_TERRAIN = addMenu((Menu)new EditorMapTerrainType());
/* 1205 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_TERRAIN, (Menu)new EditorMapTerrainTypeList());
/*      */           } 
/*      */           
/* 1208 */           return this.EDITOR_MAPS_EDIT_TERRAIN;
/*      */ 
/*      */         
/*      */         case null:
/* 1212 */           if (this.EDITOR_MAPS_EDIT_RESOURCE == -1) {
/* 1213 */             this.EDITOR_MAPS_EDIT_RESOURCE = addMenu((Menu)new EditorMapResources());
/* 1214 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_RESOURCE, (Menu)new EditorMapResourcesList());
/*      */           } 
/*      */           
/* 1217 */           return this.EDITOR_MAPS_EDIT_RESOURCE;
/*      */ 
/*      */         
/*      */         case null:
/* 1221 */           if (this.EDITOR_SELECT_PROVINCES == -1) {
/* 1222 */             this.EDITOR_SELECT_PROVINCES = addMenu((Menu)new EditorSelectProvinces());
/*      */           }
/*      */           
/* 1225 */           return this.EDITOR_SELECT_PROVINCES;
/*      */ 
/*      */         
/*      */         case null:
/* 1229 */           if (this.EDITOR_MAPS_EDIT_CONTINENTS == -1) {
/* 1230 */             this.EDITOR_MAPS_EDIT_CONTINENTS = addMenu((Menu)new EditorMapContinents());
/* 1231 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_CONTINENTS, (Menu)new EditorMapContinentsList());
/*      */           } 
/*      */           
/* 1234 */           return this.EDITOR_MAPS_EDIT_CONTINENTS;
/*      */ 
/*      */         
/*      */         case null:
/* 1238 */           if (this.EDITOR_MAPS_EDIT_GEO_REGION == -1) {
/* 1239 */             this.EDITOR_MAPS_EDIT_GEO_REGION = addMenu((Menu)new EditorMapGeoRegions());
/* 1240 */             addNextMenuToView(this.EDITOR_MAPS_EDIT_GEO_REGION, (Menu)new EditorMapGeoRegionsList());
/*      */           } 
/*      */           
/* 1243 */           return this.EDITOR_MAPS_EDIT_GEO_REGION;
/*      */ 
/*      */         
/*      */         case null:
/* 1247 */           if (this.EDITOR_MAPS_EDIT_OPTIMIZATION_REGIONS == -1) {
/* 1248 */             this.EDITOR_MAPS_EDIT_OPTIMIZATION_REGIONS = addMenu((Menu)new EditorMapOptimizationRegions());
/*      */           }
/*      */           
/* 1251 */           return this.EDITOR_MAPS_EDIT_OPTIMIZATION_REGIONS;
/*      */ 
/*      */         
/*      */         case null:
/* 1255 */           if (this.EDITOR_SCENARIOS_LIST == -1) {
/* 1256 */             this.EDITOR_SCENARIOS_LIST = addMenu((Menu)new ScenariosList());
/*      */           } else {
/*      */             
/* 1259 */             ((List<ScenariosList>)this.menus.get(this.EDITOR_SCENARIOS_LIST)).set(0, new ScenariosList());
/*      */           } 
/*      */           
/* 1262 */           ScenarioWasteland.lUndo.clear();
/*      */           
/* 1264 */           return this.EDITOR_SCENARIOS_LIST;
/*      */ 
/*      */         
/*      */         case null:
/* 1268 */           if (this.SCENARIO_WASTELAND_CONTINENTS == -1) {
/* 1269 */             this.SCENARIO_WASTELAND_CONTINENTS = addMenu((Menu)new ScenarioWastelandContinents());
/* 1270 */             addNextMenuToView(this.SCENARIO_WASTELAND_CONTINENTS, (Menu)new ScenarioWastelandContinentsList());
/*      */           } 
/*      */           
/* 1273 */           return this.SCENARIO_WASTELAND_CONTINENTS;
/*      */ 
/*      */         
/*      */         case null:
/* 1277 */           if (this.SCENARIO_WASTELAND == -1) {
/* 1278 */             this.SCENARIO_WASTELAND = addMenu((Menu)new ScenarioWasteland());
/* 1279 */             addNextMenuToView(this.SCENARIO_WASTELAND, (Menu)new ScenarioWastelandOptions());
/*      */           } 
/*      */           
/* 1282 */           return this.SCENARIO_WASTELAND;
/*      */ 
/*      */         
/*      */         case null:
/* 1286 */           if (this.SCENARIO_CIVILIZATIONS == -1) {
/* 1287 */             this.SCENARIO_CIVILIZATIONS = addMenu((Menu)new ScenarioCivilizations());
/* 1288 */             this.SCENARIO_CIVILIZATIONS_LIST = addNextMenuToView(this.SCENARIO_CIVILIZATIONS, (Menu)new ScenarioCivilizationsList());
/*      */           } else {
/*      */             
/* 1291 */             ((List<ScenarioCivilizationsList>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).set(this.SCENARIO_CIVILIZATIONS_LIST, new ScenarioCivilizationsList());
/*      */           } 
/*      */           
/*      */           try {
/* 1295 */             ProvinceBorderManager.clearProvinceBorder();
/* 1296 */           } catch (Exception ex) {
/* 1297 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */           
/* 1300 */           return this.SCENARIO_CIVILIZATIONS;
/*      */         
/*      */         case null:
/* 1303 */           if (this.SCENARIO_ASSIGN == -1) {
/* 1304 */             this.SCENARIO_ASSIGN = addMenu((Menu)new ScenarioAssign());
/* 1305 */             addNextMenuToView(this.SCENARIO_ASSIGN, (Menu)new ScenarioAssignList());
/* 1306 */             this.SCENARIO_ASSIGN_CIVS = addNextMenuToView(this.SCENARIO_ASSIGN, (Menu)new ScenarioAssignCivs());
/*      */           } else {
/*      */             
/* 1309 */             ((List<ScenarioAssignCivs>)this.menus.get(this.SCENARIO_ASSIGN)).set(this.SCENARIO_ASSIGN_CIVS, new ScenarioAssignCivs());
/*      */           } 
/*      */ 
/*      */           
/* 1313 */           return this.SCENARIO_ASSIGN;
/*      */         
/*      */         case null:
/* 1316 */           if (this.SCENARIO_ASSIGN_IN_GAME == -1) {
/* 1317 */             this.SCENARIO_ASSIGN_IN_GAME = addMenu((Menu)new ScenarioAssign_InGame());
/* 1318 */             addNextMenuToView(this.SCENARIO_ASSIGN_IN_GAME, (Menu)new ScenarioAssign_InGameList());
/* 1319 */             this.SCENARIO_ASSIGN_IN_GAME_CIVS = addNextMenuToView(this.SCENARIO_ASSIGN_IN_GAME, (Menu)new ScenarioAssign_InGameCivs());
/*      */           } else {
/*      */             
/* 1322 */             ((List<ScenarioAssign_InGameCivs>)this.menus.get(this.SCENARIO_ASSIGN_IN_GAME)).set(this.SCENARIO_ASSIGN_IN_GAME_CIVS, new ScenarioAssign_InGameCivs());
/*      */           } 
/*      */ 
/*      */           
/* 1326 */           return this.SCENARIO_ASSIGN_IN_GAME;
/*      */         
/*      */         case null:
/* 1329 */           if (this.SCENARIO_TECHNOLOGIES == -1) {
/* 1330 */             this.SCENARIO_TECHNOLOGIES = addMenu((Menu)new ScenarioTechnology_Default());
/* 1331 */             addNextMenuToView(this.SCENARIO_TECHNOLOGIES, (Menu)new ScenarioTechnology_Default_List());
/*      */           } else {
/*      */             
/* 1334 */             ((List<ScenarioTechnology_Default>)this.menus.get(this.SCENARIO_TECHNOLOGIES)).set(0, new ScenarioTechnology_Default());
/*      */           } 
/*      */ 
/*      */           
/* 1338 */           return this.SCENARIO_TECHNOLOGIES;
/*      */         
/*      */         case null:
/* 1341 */           if (this.SCENARIO_TECHNOLOGIES_CIVS == -1) {
/* 1342 */             this.SCENARIO_TECHNOLOGIES_CIVS = addMenu((Menu)new ScenarioTechnologyCivs());
/* 1343 */             addNextMenuToView(this.SCENARIO_TECHNOLOGIES_CIVS, (Menu)new ScenarioTechnologyCivs_List());
/*      */           } else {
/*      */             
/* 1346 */             ((List<ScenarioTechnologyCivs>)this.menus.get(this.SCENARIO_TECHNOLOGIES_CIVS)).set(0, new ScenarioTechnologyCivs());
/* 1347 */             ((List<ScenarioTechnologyCivs_List>)this.menus.get(this.SCENARIO_TECHNOLOGIES_CIVS)).set(1, new ScenarioTechnologyCivs_List());
/*      */           } 
/*      */ 
/*      */           
/* 1351 */           return this.SCENARIO_TECHNOLOGIES_CIVS;
/*      */ 
/*      */         
/*      */         case null:
/* 1355 */           if (this.SCENARIO_ARMIES == -1) {
/* 1356 */             this.SCENARIO_ARMIES = addMenu((Menu)new ScenarioArmies());
/* 1357 */             addNextMenuToView(this.SCENARIO_ARMIES, (Menu)new ScenarioArmies_List());
/*      */           } 
/*      */ 
/*      */           
/* 1361 */           return this.SCENARIO_ARMIES;
/*      */ 
/*      */         
/*      */         case null:
/* 1365 */           if (this.SCENARIO_POPULATION == -1) {
/* 1366 */             this.SCENARIO_POPULATION = addMenu((Menu)new ScenarioPopulation());
/* 1367 */             addNextMenuToView(this.SCENARIO_POPULATION, (Menu)new ScenarioPopulation_List());
/*      */           } else {
/*      */             
/* 1370 */             ((List<ScenarioPopulation_List>)this.menus.get(this.SCENARIO_POPULATION)).set(1, new ScenarioPopulation_List());
/*      */           } 
/*      */           
/* 1373 */           return this.SCENARIO_POPULATION;
/*      */ 
/*      */         
/*      */         case null:
/* 1377 */           if (this.SCENARIO_ECONOMY == -1) {
/* 1378 */             this.SCENARIO_ECONOMY = addMenu((Menu)new ScenarioEconomy());
/* 1379 */             addNextMenuToView(this.SCENARIO_ECONOMY, (Menu)new ScenarioEconomy_List());
/*      */           } else {
/*      */             
/* 1382 */             ((List<ScenarioEconomy>)this.menus.get(this.SCENARIO_ECONOMY)).set(0, new ScenarioEconomy());
/* 1383 */             ((List<ScenarioEconomy_List>)this.menus.get(this.SCENARIO_ECONOMY)).set(1, new ScenarioEconomy_List());
/*      */           } 
/*      */           
/* 1386 */           return this.SCENARIO_ECONOMY;
/*      */ 
/*      */         
/*      */         case null:
/* 1390 */           if (this.SCENARIO_GOVERNMENT == -1) {
/* 1391 */             this.SCENARIO_GOVERNMENT = addMenu((Menu)new ScenarioGovernment());
/* 1392 */             addNextMenuToView(this.SCENARIO_GOVERNMENT, (Menu)new ScenarioGovernment_List());
/*      */           } else {
/*      */             
/* 1395 */             ((List<ScenarioGovernment>)this.menus.get(this.SCENARIO_GOVERNMENT)).set(0, new ScenarioGovernment());
/* 1396 */             ((List<ScenarioGovernment_List>)this.menus.get(this.SCENARIO_GOVERNMENT)).set(1, new ScenarioGovernment_List());
/*      */           } 
/*      */           
/* 1399 */           return this.SCENARIO_GOVERNMENT;
/*      */ 
/*      */         
/*      */         case null:
/* 1403 */           if (this.SCENARIO_BUILDINGS == -1) {
/* 1404 */             this.SCENARIO_BUILDINGS = addMenu((Menu)new ScenarioBuildings());
/* 1405 */             addNextMenuToView(this.SCENARIO_BUILDINGS, (Menu)new ScenarioBuildings_List());
/*      */           }
/*      */           else {
/*      */             
/* 1409 */             ((List<ScenarioBuildings_List>)this.menus.get(this.SCENARIO_BUILDINGS)).set(1, new ScenarioBuildings_List());
/*      */           } 
/*      */           
/* 1412 */           return this.SCENARIO_BUILDINGS;
/*      */ 
/*      */         
/*      */         case null:
/* 1416 */           if (this.SCENARIO_CORES == -1) {
/* 1417 */             this.SCENARIO_CORES = addMenu((Menu)new ScenarioCores());
/* 1418 */             this.SCENARIO_CORES_LIST = addNextMenuToView(this.SCENARIO_CORES, (Menu)new ScenarioCores_List());
/* 1419 */             this.SCENARIO_CORES_LIST_IN_PROVINCE = addNextMenuToView(this.SCENARIO_CORES, (Menu)new ScenarioCores_InProvinces());
/*      */           } else {
/*      */             
/* 1422 */             ((List<ScenarioCores_List>)this.menus.get(this.SCENARIO_CORES)).set(this.SCENARIO_CORES_LIST, new ScenarioCores_List());
/* 1423 */             ((List<ScenarioCores_InProvinces>)this.menus.get(this.SCENARIO_CORES)).set(this.SCENARIO_CORES_LIST_IN_PROVINCE, new ScenarioCores_InProvinces());
/*      */           } 
/*      */           
/* 1426 */           return this.SCENARIO_CORES;
/*      */ 
/*      */         
/*      */         case null:
/* 1430 */           if (this.SCENARIO_RELIGION == -1) {
/* 1431 */             this.SCENARIO_RELIGION = addMenu((Menu)new ScenarioReligion());
/* 1432 */             this.SCENARIO_RELIGION_LIST = addNextMenuToView(this.SCENARIO_RELIGION, (Menu)new ScenarioReligion_List());
/*      */           } else {
/*      */             
/* 1435 */             ((List<ScenarioReligion_List>)this.menus.get(this.SCENARIO_RELIGION)).set(this.SCENARIO_RELIGION_LIST, new ScenarioReligion_List());
/*      */           } 
/*      */           
/* 1438 */           return this.SCENARIO_RELIGION;
/*      */ 
/*      */         
/*      */         case null:
/* 1442 */           if (this.SCENARIO_RELATIONS == -1) {
/* 1443 */             this.SCENARIO_RELATIONS = addMenu((Menu)new ScenarioRelations());
/* 1444 */             addNextMenuToView(this.SCENARIO_RELATIONS, (Menu)new ScenarioRelationsList());
/*      */           } else {
/*      */             
/* 1447 */             ((List<ScenarioRelationsList>)this.menus.get(this.SCENARIO_RELATIONS)).set(1, new ScenarioRelationsList());
/*      */           } 
/*      */           
/* 1450 */           return this.SCENARIO_RELATIONS;
/*      */ 
/*      */         
/*      */         case null:
/* 1454 */           if (this.SCENARIO_ALLIANCES == -1) {
/* 1455 */             this.SCENARIO_ALLIANCES = addMenu((Menu)new ScenarioAlliances());
/* 1456 */             addNextMenuToView(this.SCENARIO_ALLIANCES, (Menu)new ScenarioAlliancesList());
/*      */           } else {
/*      */             
/* 1459 */             ((List<ScenarioAlliancesList>)this.menus.get(this.SCENARIO_ALLIANCES)).set(1, new ScenarioAlliancesList());
/*      */           } 
/*      */           
/* 1462 */           return this.SCENARIO_ALLIANCES;
/*      */         
/*      */         case null:
/* 1465 */           if (this.SCENARIO_VASSALS == -1) {
/* 1466 */             this.SCENARIO_VASSALS = addMenu((Menu)new ScenarioVassals());
/* 1467 */             addNextMenuToView(this.SCENARIO_VASSALS, (Menu)new ScenarioVassalsList());
/*      */           } else {
/*      */             
/* 1470 */             ((List<ScenarioVassalsList>)this.menus.get(this.SCENARIO_VASSALS)).set(1, new ScenarioVassalsList());
/*      */           } 
/*      */           
/* 1473 */           return this.SCENARIO_VASSALS;
/*      */         
/*      */         case null:
/* 1476 */           if (this.SCENARIO_TRUCES == -1) {
/* 1477 */             this.SCENARIO_TRUCES = addMenu((Menu)new ScenarioTruces());
/* 1478 */             addNextMenuToView(this.SCENARIO_TRUCES, (Menu)new ScenarioTrucesList());
/*      */           } else {
/*      */             
/* 1481 */             ((List<ScenarioTrucesList>)this.menus.get(this.SCENARIO_TRUCES)).set(1, new ScenarioTrucesList());
/*      */           } 
/*      */           
/* 1484 */           return this.SCENARIO_TRUCES;
/*      */         
/*      */         case null:
/* 1487 */           if (this.SCENARIO_DECLARE_WAR == -1) {
/* 1488 */             this.SCENARIO_DECLARE_WAR = addMenu((Menu)new ScenarioDeclareWar());
/* 1489 */             addNextMenuToView(this.SCENARIO_DECLARE_WAR, (Menu)new ScenarioDeclareWarList());
/*      */           } else {
/*      */             
/* 1492 */             ((List<ScenarioDeclareWarList>)this.menus.get(this.SCENARIO_DECLARE_WAR)).set(1, new ScenarioDeclareWarList());
/*      */           } 
/*      */           
/* 1495 */           return this.SCENARIO_DECLARE_WAR;
/*      */         
/*      */         case null:
/* 1498 */           if (this.SCENARIO_NON_AGGRESSION == -1) {
/* 1499 */             this.SCENARIO_NON_AGGRESSION = addMenu((Menu)new ScenarioNonAggression());
/* 1500 */             addNextMenuToView(this.SCENARIO_NON_AGGRESSION, (Menu)new ScenarioNonAggressionList());
/*      */           } else {
/*      */             
/* 1503 */             ((List<ScenarioNonAggressionList>)this.menus.get(this.SCENARIO_NON_AGGRESSION)).set(1, new ScenarioNonAggressionList());
/*      */           } 
/*      */           
/* 1506 */           return this.SCENARIO_NON_AGGRESSION;
/*      */         
/*      */         case null:
/* 1509 */           if (this.SCENARIO_MILITARY_ACCESS == -1) {
/* 1510 */             this.SCENARIO_MILITARY_ACCESS = addMenu((Menu)new ScenarioMilitaryAccess());
/* 1511 */             addNextMenuToView(this.SCENARIO_MILITARY_ACCESS, (Menu)new ScenarioMilitaryAccessList());
/*      */           } else {
/*      */             
/* 1514 */             ((List<ScenarioMilitaryAccessList>)this.menus.get(this.SCENARIO_MILITARY_ACCESS)).set(1, new ScenarioMilitaryAccessList());
/*      */           } 
/*      */           
/* 1517 */           return this.SCENARIO_MILITARY_ACCESS;
/*      */         
/*      */         case null:
/* 1520 */           if (this.SCENARIO_CREATE_ALLIANCE == -1) {
/* 1521 */             this.SCENARIO_CREATE_ALLIANCE = addMenu((Menu)new ScenarioCreateAlliance_Alliances());
/* 1522 */             addNextMenuToView(this.SCENARIO_CREATE_ALLIANCE, (Menu)new ScenarioCreateAlliance_AlliancesList());
/*      */           } else {
/*      */             
/* 1525 */             ((List<ScenarioCreateAlliance_AlliancesList>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE)).set(1, new ScenarioCreateAlliance_AlliancesList());
/*      */           } 
/*      */           
/* 1528 */           return this.SCENARIO_CREATE_ALLIANCE;
/*      */         
/*      */         case null:
/* 1531 */           if (this.SCENARIO_CREATE_ALLIANCE_EDIT == -1) {
/* 1532 */             this.SCENARIO_CREATE_ALLIANCE_EDIT = addMenu((Menu)new ScenarioCreateAlliance());
/* 1533 */             addNextMenuToView(this.SCENARIO_CREATE_ALLIANCE_EDIT, (Menu)new ScenarioCreateAllianceList());
/*      */           } else {
/*      */             
/* 1536 */             ((List<ScenarioCreateAllianceList>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).set(1, new ScenarioCreateAllianceList());
/*      */           } 
/*      */           
/* 1539 */           return this.SCENARIO_CREATE_ALLIANCE_EDIT;
/*      */         
/*      */         case null:
/* 1542 */           if (this.SCENARIO_DEFENSIVE == -1) {
/* 1543 */             this.SCENARIO_DEFENSIVE = addMenu((Menu)new ScenarioDefensive());
/* 1544 */             addNextMenuToView(this.SCENARIO_DEFENSIVE, (Menu)new ScenarioDefensiveList());
/*      */           } else {
/*      */             
/* 1547 */             ((List<ScenarioDefensiveList>)this.menus.get(this.SCENARIO_DEFENSIVE)).set(1, new ScenarioDefensiveList());
/*      */           } 
/*      */           
/* 1550 */           return this.SCENARIO_DEFENSIVE;
/*      */         
/*      */         case null:
/* 1553 */           if (this.SCENARIO_GUARANTEE == -1) {
/* 1554 */             this.SCENARIO_GUARANTEE = addMenu((Menu)new ScenarioGuarantee());
/* 1555 */             addNextMenuToView(this.SCENARIO_GUARANTEE, (Menu)new ScenarioGuaranteeList());
/*      */           } else {
/*      */             
/* 1558 */             ((List<ScenarioGuaranteeList>)this.menus.get(this.SCENARIO_GUARANTEE)).set(1, new ScenarioGuaranteeList());
/*      */           } 
/*      */           
/* 1561 */           return this.SCENARIO_GUARANTEE;
/*      */ 
/*      */         
/*      */         case null:
/* 1565 */           if (this.SCENARIO_PREVIEW == -1) {
/* 1566 */             this.SCENARIO_PREVIEW = addMenu((Menu)new ScenarioGeneratePreview());
/*      */           } else {
/*      */             
/* 1569 */             ((List<ScenarioGeneratePreview>)this.menus.get(this.SCENARIO_PREVIEW)).set(0, new ScenarioGeneratePreview());
/*      */           } 
/*      */ 
/*      */           
/* 1573 */           return this.SCENARIO_PREVIEW;
/*      */ 
/*      */ 
/*      */         
/*      */         case null:
/* 1578 */           if (this.SCENARIO_SETTINGS == -1) {
/* 1579 */             this.SCENARIO_SETTINGS = addMenu((Menu)new ScenarioSettings());
/* 1580 */             this.SCENARIO_CALENDAR = addNextMenuToView(this.SCENARIO_SETTINGS, (Menu)new Scenario_Calendar(false));
/*      */           } else {
/*      */             
/* 1583 */             ((List<ScenarioSettings>)this.menus.get(this.SCENARIO_SETTINGS)).set(0, new ScenarioSettings());
/*      */           } 
/*      */           
/* 1586 */           return this.SCENARIO_SETTINGS;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1591 */       return this.MAINMENU;
/*      */     }
/* 1593 */     catch (Exception ex) {
/* 1594 */       CFG.exceptionStack(ex);
/*      */       
/* 1596 */       return this.MAINMENU;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final int getViewID() {
/* 1601 */     return this.viewID;
/*      */   }
/*      */   
/*      */   public final void setViewID(View eView) {
/* 1605 */     Game.hoverManager.resetHoverActive_Menu();
/*      */ 
/*      */     
/* 1608 */     this.fromViewID = this.viewID;
/* 1609 */     this.viewID = getViewID(eView);
/* 1610 */     this.toViewID = this.viewID;
/*      */ 
/*      */     
/* 1613 */     updateDrawProvinces();
/* 1614 */     ProvinceTouchExtraAction.updateExtraAction();
/* 1615 */     AA_KeyManager.updateKeyExtraAction();
/* 1616 */     ProvinceBorderManager.updateAction();
/* 1617 */     ProvinceDraw.updateDrawMoveUnits();
/*      */     
/* 1619 */     Game.mapBG.updateWorldMap();
/*      */   }
/*      */   
/*      */   public final void setViewIDWithoutAnimation(View eView) {
/* 1623 */     Game.hoverManager.resetHoverActive_Menu();
/*      */ 
/*      */     
/* 1626 */     this.viewID = getViewID(eView);
/*      */     
/* 1628 */     updateDrawProvinces();
/* 1629 */     ProvinceTouchExtraAction.updateExtraAction();
/* 1630 */     AA_KeyManager.updateKeyExtraAction();
/* 1631 */     ProvinceBorderManager.updateAction();
/* 1632 */     ProvinceDraw.updateDrawMoveUnits();
/*      */     
/* 1634 */     Game.mapBG.updateWorldMap();
/*      */   }
/*      */   
/*      */   protected final void updateLanguage() {
/* 1638 */     for (int i = 0; i < this.menus.size(); i++) {
/* 1639 */       for (int j = 0; j < ((List)this.menus.get(i)).size(); j++) {
/* 1640 */         ((Menu)((List<Menu>)this.menus.get(i)).get(j)).updateLanguage();
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1645 */     this.dialogMenu.updateLanguage();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void updateDrawProvinces() {
/* 1656 */     if (this.viewID > 0) {
/* 1657 */       RendererGame.updateRenderer();
/* 1658 */       ProvinceDraw.updateDrawProvinces();
/* 1659 */       CivilizationRegionsManager.updateRenderer_CivNames();
/*      */       
/*      */       try {
/* 1662 */         ProvinceHover.updateProvinceHoverBuild();
/* 1663 */       } catch (Exception ex) {
/* 1664 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */     
/* 1668 */     Game.mapCoords.updateMinMaxPosY();
/*      */   }
/*      */   
/*      */   private final void resetChangeViewMode() {
/* 1672 */     this.fromViewID = this.toViewID = -1;
/* 1673 */     this.animationChangeViewPosX = 0.0F;
/* 1674 */     this.backAnimation = false;
/* 1675 */     this.animationStepID = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void initColorPicker() {
/* 1683 */     this.colorPicker = new ColorPicker();
/*      */     
/* 1685 */     getColorPicker().buildColors();
/* 1686 */     getColorPicker().setHueWidth((int)(CFG.BUTTON_WIDTH * 0.35F * CFG.GUI_SCALE));
/* 1687 */     getColorPicker().setSVHeight((int)((ImageManager.getImage(Images.pickerSV).getHeight() * 2) * CFG.GUI_SCALE));
/* 1688 */     getColorPicker().setResizeHeight((int)(30.0F * CFG.GUI_SCALE));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public MenuManager() {
/* 1694 */     this.activeSliderMenuID = -1;
/* 1695 */     this.activeMenuElementID = -1;
/*      */     
/* 1697 */     this.menu_MoveInnerElements = false;
/*      */     
/* 1699 */     this.iSliderMenuStartPosY = 0;
/* 1700 */     this.iSliderMenuActionDownPosY = 0;
/*      */     
/* 1702 */     this.updateSliderMenuPosY = false;
/*      */     
/* 1704 */     this.iSliderMenuStartPosX = 0;
/* 1705 */     this.iSliderMenuActionDownPosX = 0;
/*      */     
/* 1707 */     this.updateSliderMenuPosX = false;
/*      */ 
/*      */ 
/*      */     
/* 1711 */     this.menu_MoveByTitleMode = false;
/*      */ 
/*      */ 
/*      */     
/* 1715 */     this.menuResizeMode = false;
/*      */     
/* 1717 */     this.menuResizeLEFT = false;
/*      */ 
/*      */ 
/*      */     
/* 1721 */     this.closeMenuMode = false;
/*      */     
/* 1723 */     this.colorPickerMode = false;
/*      */     
/* 1725 */     this.pieChartMode = false;
/* 1726 */     this.textScrollableMode = false;
/* 1727 */     this.sliderMode = false;
/*      */     
/* 1729 */     this.graphVertical_ScrollMode_Y = false;
/* 1730 */     this.graphVertical_ScrollMode_X = false;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1735 */     this.fromViewID = -1;
/* 1736 */     this.toViewID = -1;
/*      */ 
/*      */     
/* 1739 */     this.backAnimation = false;
/*      */ 
/*      */     
/* 1742 */     this.animationChangeViewPosX = 0.0F;
/*      */ 
/*      */     
/* 1745 */     this.animationStepID = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1986 */     this.ANIMATION_TIME = 1000;
/* 1987 */     this.TOAST_TIME = 0L;
/*      */     
/* 1989 */     this.WAR_ANIMATION_TIME = 3000;
/* 1990 */     this.WAR_TIME = 0L;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4166 */     this.inCreateNewArmy = false;
/*      */   }
/*      */   private final int addMenu(Menu menu) { List<Menu> nMenus = new ArrayList<>(); nMenus.add(menu); this.menus.add(nMenus); List<Integer> order = new ArrayList<>(); order.add(Integer.valueOf(((List)this.menus.get(this.menus.size() - 1)).size() - 1)); this.orderOfMenu.add(order); return this.menus.size() - 1; }
/* 4169 */   public final int addNextMenuToView(int toView, Menu menu) { ((List<Menu>)this.menus.get(toView)).add(menu); addMenuToOrderAtTheTop(toView); return ((List)this.menus.get(toView)).size() - 1; } public final void addMenuToOrderAtTheTop(int toView) { try { ((List<Integer>)this.orderOfMenu.get(toView)).add(Integer.valueOf(((List)this.menus.get(toView)).size() - 1)); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public static boolean orderOfMenuInGame = false; public int ANIMATION_TIME; public long TOAST_TIME; public int WAR_ANIMATION_TIME; public long WAR_TIME; public final void setOrderOfMenu(int menuID) { try { orderOfMenuInGame = false; boolean found = false; for (int i = 0; i < ((List)this.orderOfMenu.get(this.viewID)).size(); i++) { if (((Integer)((List<Integer>)this.orderOfMenu.get(this.viewID)).get(i)).intValue() == menuID) { menuID = ((Integer)((List<Integer>)this.orderOfMenu.get(this.viewID)).get(i)).intValue(); if (i == 0) return;  found = true; break; }  }  if (found) { List<Integer> lOrder = new ArrayList<>(); lOrder.add(Integer.valueOf(menuID)); for (int j = 0; j < ((List)this.orderOfMenu.get(this.viewID)).size(); j++) { if (((Integer)((List<Integer>)this.orderOfMenu.get(this.viewID)).get(j)).intValue() != menuID) lOrder.add(((List<Integer>)this.orderOfMenu.get(this.viewID)).get(j));  }  this.orderOfMenu.set(this.viewID, lOrder); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void addToast(String sText) { addToast(new Toast(sText, 0)); } public final void addToast(String sText, int iFontID) { addToast(new Toast(sText, iFontID)); } public final void addToast_Error(String sText) { addToast(new Toast(sText, 0, 6000, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); } public final void addToast_Error(String sText, int imageID) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(sText, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(imageID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 6000)); } public final void addToastGold(String s1, int img) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(s1, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 6000)); } public final void addToastBonus(String s1, String s2, int img, int civID) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Flag(civID, 0, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text(s1, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT)); nData.add(new MenuElement_HoverElement_Type_Text(s2, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 6000)); } public final void addToastGold(String s1, int img, int time) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(s1, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, time)); } public final void addToastGold_Short(String s1, int img) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(s1, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 1750)); } public final void addToastInsufficient(String s1, String s2, int img) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(s1)); nData.add(new MenuElement_HoverElement_Type_Text(s2, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 6000)); } public final void addToastPositive(String s1, String s2, int img) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(s1)); nData.add(new MenuElement_HoverElement_Type_Text(s2, Colors.HOVER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 2500)); } public final void addToastNegative(String s1, String s2, int img) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(s1)); nData.add(new MenuElement_HoverElement_Type_Text(s2, Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(img, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, 2500)); } public final void addToast_Error(String sText, int imageID, int time) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(sText, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(imageID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); addToast(new Toast(nElements, 0, time)); } public final void addToast(String sText, int iFontID, int nTimeInView) { addToast(new Toast(sText, iFontID, nTimeInView)); } public final void addToast(Toast nToast) { this.lToast.add(nToast); if (this.lToast.size() > GameValues.notifications.TOAST_MAX_SIZE) for (int i = 0; i < this.lToast.size() - GameValues.notifications.TOAST_MAX_SIZE; i++) this.lToast.remove(i);   this.iToastSize = this.lToast.size(); this.TOAST_TIME = CFG.currentTimeMillis; } private final void clearToast() { this.lToast.clear(); this.iToastSize = 0; } public final void update() { try { if (this.fromViewID >= 0) { this.animationChangeViewPosX = CFG.changeAnimationPos(this.animationStepID++, this.animationChangeViewPosX, this.backAnimation, CFG.GAME_WIDTH); if (Math.abs(this.animationChangeViewPosX) >= CFG.GAME_WIDTH || Renderer.uFPS.iNumOfFPS < 22) resetChangeViewMode();  }  Game.hoverManager.udpateMobile(); for (int i = 0; i < getActiveMenu().size(); i++) { if (((Menu)getActiveMenu().get(i)).getScrollableY() || ((Menu)getActiveMenu().get(i)).getScrollableX()) ((Menu)getActiveMenu().get(i)).update();  }  Game.hoverManager.updateHoveredElement(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public static List<ClickAnimation> clickAnimations = new ArrayList<>(); public static int clickAnimationsSize = 0; public static final void addClickAnimation(ClickAnimation nClick) { try { if (GameValues.clickAnim.ENABLE_ACTION_DOTS_ANIMATION) { clickAnimations.add(nClick); clickAnimationsSize = clickAnimations.size(); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void draw(SpriteBatch oSB) { try { if (getInGame() && InGame.ONLY_MAP_MODE) return;  if (this.TOAST_TIME + this.ANIMATION_TIME >= CFG.currentTimeMillis) { float fAlpha = 0.8F - 0.8F * (float)(CFG.currentTimeMillis - this.TOAST_TIME) / this.ANIMATION_TIME; oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, fAlpha)); Images.gradientXY.draw(oSB, CFG.GAME_WIDTH / 4, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 2, CFG.GAME_WIDTH / 2, CFG.BUTTON_HEIGHT * 2); oSB.setColor(Color.WHITE); }  if (this.WAR_TIME + this.WAR_ANIMATION_TIME >= CFG.currentTimeMillis) { float fAlpha = 0.4F - 0.4F * (float)(CFG.currentTimeMillis - this.WAR_TIME) / this.WAR_ANIMATION_TIME; oSB.setColor(new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, fAlpha)); Images.gradientXY.draw(oSB, 0, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT); Images.gradientXY.draw(oSB, CFG.GAME_WIDTH / 4, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT / 2, CFG.GAME_WIDTH / 2, CFG.BUTTON_HEIGHT / 2); oSB.setColor(Color.WHITE); }  if (this.fromViewID < 0) { draw(oSB, this.viewID, 0, 0); } else { draw(oSB, this.fromViewID, (int)this.animationChangeViewPosX, 0); draw(oSB, this.toViewID, (int)this.animationChangeViewPosX + CFG.GAME_WIDTH * (this.backAnimation ? -1 : 1), 0); }  if (clickAnimationsSize > 0) { try { oSB.setColor(Color.WHITE); Renderer.oSBBorder.end(); Renderer.oSBBorder.begin(); } catch (Exception ex) { CFG.exceptionStack(ex); }  try { try { for (int j = clickAnimationsSize - 1; j >= 0; j--) { try { if (((ClickAnimation)clickAnimations.get(j)).draw(oSB)) clickAnimations.remove(j);  } catch (Exception ex) { CFG.exceptionStack(ex); }  }  clickAnimationsSize = clickAnimations.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  try { Renderer.oSBBorder.end(); Renderer.oSBBorder.begin(); } catch (Exception ex) { CFG.exceptionStack(ex); }  }  drawToast(oSB); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void drawToast(SpriteBatch oSB) { int i; for (i = this.iToastSize - 1; i >= 0; i--) { if (!((Toast)this.lToast.get(i)).inView) { this.lToast.remove(i); this.iToastSize = this.lToast.size(); }  }  int tY; for (i = this.iToastSize - 1, tY = 0; i >= 0; i--) { ((Toast)this.lToast.get(i)).draw(oSB, 0, tY); if (((Toast)this.lToast.get(i)).iPosX == -1) tY += ((Toast)this.lToast.get(i)).iHeight + CFG.PADDING;  }  } public final Status getTitleStatus(int menuID, int i) { try { if (this.fromViewID < 0) if (this.menu_MoveByTitleMode) { if (this.activeSliderMenuID == ((Integer)((List<Integer>)this.orderOfMenu.get(menuID)).get(i)).intValue()) return Status.ACTIVE;  } else if (Game.hoverManager.hoverActiveMenuTitleID == ((Integer)((List<Integer>)this.orderOfMenu.get(menuID)).get(i)).intValue()) { if (Game.hoverManager.hoverActiveMenuTitleCloseHovered) return Status.CLOSE_HOVERED;  return Status.HOVERED; }   } catch (Exception exception) {} return Status.DEFAULT; } public final void draw(SpriteBatch oSB, int menuID, int iTranslateX, int iTranslateY) { try { for (int i = ((List)this.menus.get(menuID)).size() - 1; i >= 0; i--) { try { if (((Menu)((List<Menu>)this.menus.get(menuID)).get(((Integer)((List<Integer>)this.orderOfMenu.get(menuID)).get(i)).intValue())).getVisible()) { ((Menu)((List<Menu>)this.menus.get(menuID)).get(((Integer)((List<Integer>)this.orderOfMenu.get(menuID)).get(i)).intValue())).draw(oSB, iTranslateX, iTranslateY, this.dialogMenu.getVisible() ? false : ((((Integer)((List<Integer>)this.orderOfMenu.get(menuID)).get(i)).intValue() == this.activeSliderMenuID)), getTitleStatus(menuID, i)); Renderer.clearUnclearedScissors(oSB); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  try { if (Game.hoverManager.hoverActiveSliderMenuID >= 0 && Game.hoverManager.hoverActiveMenuElementID >= 0) { Game.hoverManager.updateElementHover_Animation(); ((Menu)getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).drawHover(oSB, iTranslateX, 0, Game.hoverManager.hoverActiveMenuElementID); } else if (Game.provinceHover_Informations != null) { Game.hoverManager.updateElementHover_Animation(); Game.provinceHover_Informations.drawProvinceInfo(oSB, Touch.getMousePosX() + Renderer.getHover_ExtraPosX(), Touch.getMousePosY() + Renderer.getHover_ExtraPosY()); }  if (this.colorPicker.getVisible()) this.colorPicker.draw(oSB, iTranslateX);  if (this.dialogMenu.getVisible()) this.dialogMenu.draw(oSB, iTranslateX, iTranslateY, true, Status.DEFAULT);  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final List<Menu> getActiveMenu() { try { return this.menus.get(this.viewID); } catch (Exception ex) { CFG.exceptionStack(ex); return this.menus.get(0); }  } public final MenuElement getActiveMenuElement() { try { return ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID); } catch (IndexOutOfBoundsException ex) { CFG.exceptionStack(ex); return ((Menu)((List<Menu>)this.menus.get(0)).get(0)).getMenuElement(0); } catch (Exception ex) { CFG.exceptionStack(ex); return (MenuElement)new Button(); }  } public final MenuElement getMenuElement(int nSliderMenuID, int nMenuElementID) { return ((Menu)getActiveMenu().get(nSliderMenuID)).getMenuElement(nMenuElementID); } public final int getActiveOrder(int i) { try { return ((Integer)((List<Integer>)this.orderOfMenu.get(this.viewID)).get(i)).intValue(); } catch (Exception ex) { CFG.exceptionStack(ex); return 0; }  } protected final void actionElement(int sliderMenuID, int nMenuElementID, boolean PPM) { Game.keyboard.hideKeyboard(); if (PPM) { ((Menu)getActiveMenu().get(sliderMenuID)).actionElementPPM(nMenuElementID); } else { ((Menu)getActiveMenu().get(sliderMenuID)).actionElement(nMenuElementID); }  } protected final void onBackPressed() { if (this.dialogMenu.getVisible()) this.dialogMenu.onBackPressed();  try { ((Menu)getActiveMenu().get(0)).onBackPressed(); } catch (IndexOutOfBoundsException indexOutOfBoundsException) {} Touch.resetAllModes(); } public final boolean actionDown(int nPosX, int nPosY) { if (getInGame() && InGame.ONLY_MAP_MODE) return false;  try { if (this.dialogMenu.getVisible()) { for (int i = 0; i < this.dialogMenu.getMenuElementsSize(); i++) { if (nPosX >= this.dialogMenu.getPosX() + this.dialogMenu.getMenuElement(i).getPosX() && nPosX <= this.dialogMenu.getPosX() + this.dialogMenu.getMenuElement(i).getPosX() + this.dialogMenu.getMenuElement(i).getWidth() && nPosY >= this.dialogMenu.getPosY() + this.dialogMenu.getMenuElement(i).getPosY() && nPosY <= this.dialogMenu.getPosY() + this.dialogMenu.getMenuElement(i).getPosY() + this.dialogMenu.getMenuElement(i).getHeight()) { this.activeMenuElementID = i; return true; }  }  return true; }  if (this.colorPickerMode) { this.colorPicker.touch(nPosX, nPosY); return true; }  if (this.colorPicker.getVisible() && nPosX >= this.colorPicker.getPosX() && nPosX <= this.colorPicker.getPosX() + this.colorPicker.getWidth() && nPosY >= this.colorPicker.getPosY() && nPosY <= this.colorPicker.getPosY() + this.colorPicker.getHeight()) { this.colorPickerMode = true; this.colorPicker.touch(nPosX, nPosY); return true; }  if (actionDown_CloseMenu(nPosX, nPosY)) return true;  if (actionDown_ResizeMenu(nPosX, nPosY)) return true;  if (actionDown_MenuTitle(nPosX, nPosY)) { try { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getTitle().onHovered(); } catch (Exception ex) { CFG.exceptionStack(ex); }  return true; }  } catch (Exception ex) { CFG.exceptionStack(ex); }  try { for (int i = 0; i < getActiveMenu().size(); i++) { if (((Menu)getActiveMenu().get(getActiveOrder(i))).getVisible() && nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getWidth() && nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getHeight()) { this.activeSliderMenuID = getActiveOrder(i); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).stopScrolling(); if (((Menu)getActiveMenu().get(getActiveOrder(i))).getScrollableY() || ((Menu)getActiveMenu().get(getActiveOrder(i))).getScrollableX()) { this.menu_MoveInnerElements = true; this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuPosY() - nPosY; this.iSliderMenuActionDownPosY = nPosY; this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuPosX() - nPosX; this.iSliderMenuActionDownPosX = nPosX; }  for (int j = 0; j < ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElementsSize(); j++) { if (((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getVisible() && nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuPosX() && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getWidth() && nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuPosY() && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuElement(j).getHeight() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getMenuPosY()) { this.activeMenuElementID = j; if (CFG.isAndroid) if (Game.hoverManager.hoverActiveSliderMenuID != this.activeSliderMenuID || Game.hoverManager.hoverActiveMenuElementID != j) { if (Game.hoverManager.hoverActiveMenuElementID >= 0 && Game.hoverManager.hoverActiveSliderMenuID >= 0) Game.hoverManager.resetHoverActive_Menu();  Game.hoverManager.hoverActiveSliderMenuID = this.activeSliderMenuID; Game.hoverManager.hoverActiveMenuElementID = this.activeMenuElementID; HoverManager.hoverTime = CFG.currentTimeMillis; ((Menu)getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuElement(Game.hoverManager.hoverActiveMenuElementID).setIsHovered(true); ((Menu)getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuElement(Game.hoverManager.hoverActiveMenuElementID).buildElementHover(); Game.hoverManager.updateHoveredFlag(); HoverManager.hoverMobileTime = CFG.currentTimeMillis; } else { HoverManager.hoverMobileTime = CFG.currentTimeMillis; }   setOrderOfMenu(getActiveOrder(i)); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).onHovered(); switch (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getTypeOfElement()) { case SLIDER: if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getClickable()) { this.sliderMode = true; ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).updateSlider(nPosX - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX()); }  break;case PIECHART_WITH_STATS: this.pieChartMode = true; if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollable()) { this.menu_MoveInnerElements = false; this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollPosY() - nPosY; this.iSliderMenuActionDownPosX = nPosX; this.iSliderMenuActionDownPosY = nPosY; }  break;case TEXT_SCROLLABLE: if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollable()) { this.textScrollableMode = true; this.menu_MoveInnerElements = false; this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollPosX() - nPosX; this.iSliderMenuActionDownPosX = nPosX; this.iSliderMenuActionDownPosY = nPosY; }  break;case GRAPH_VERTICAL: if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getMoveable()) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getInStatisticsMode()) { this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getCurrent() - nPosY; this.graphVertical_ScrollMode_Y = true; } else { this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getCurrent() - nPosX; this.graphVertical_ScrollMode_X = true; }  ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).stopScrolling(); } else { this.graphVertical_ScrollMode_X = true; }  this.iSliderMenuActionDownPosY = nPosY; this.iSliderMenuActionDownPosX = nPosX; this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getCurrent() - nPosX; this.iSliderMenuActionDownPosX = nPosX; this.menu_MoveInnerElements = false; break; }  return true; }  }  }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return false; } public final boolean actionMove(int nPosX, int nPosY) { try { if (this.dialogMenu.getVisible()) return true;  if (this.colorPickerMode) { this.colorPicker.touch(nPosX, nPosY); return true; }  if (this.menuResizeMode) { actionMove_ResizeMenu(nPosX, nPosY); return true; }  if (this.menu_MoveByTitleMode) { actionMove_MenuTitle(nPosX, nPosY); return true; }  if (this.menu_MoveInnerElements) { actionMove_MenuInnerElements(nPosX, nPosY); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setScrollPosY(nPosY); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setScrollPosX(nPosX); return true; }  if (this.pieChartMode) { actionMove_ScrollPosY(nPosX, nPosY); return true; }  if (this.textScrollableMode) { actionMove_ScrollPosX(nPosX, nPosY); return true; }  if (this.sliderMode) { actionMoveSlider(nPosX, nPosY); return true; }  if (this.graphVertical_ScrollMode_Y) { if (this.activeSliderMenuID >= 0 && this.activeMenuElementID >= 0) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getMoveable()) { actionMove_MenuInnerElements(nPosX, nPosY); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setScrollPosY(nPosY); if (this.updateSliderMenuPosY) { this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getCurrent() - nPosY; this.updateSliderMenuPosY = false; } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setCurrent(this.iSliderMenuStartPosY + nPosY); }  }  return true; }  } else if (this.graphVertical_ScrollMode_X) { if (this.activeSliderMenuID >= 0 && this.activeMenuElementID >= 0) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getMoveable()) { actionMove_MenuInnerElements(nPosX, nPosY); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setScrollPosY(nPosX); if (this.updateSliderMenuPosX) { this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getCurrent() - nPosX; this.updateSliderMenuPosX = false; } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setCurrent(this.iSliderMenuStartPosX + nPosX); }  }  return true; }  } else { if (this.activeMenuElementID >= 0) return true;  if (this.closeMenuMode) return true;  }  } catch (IndexOutOfBoundsException ex) { CFG.exceptionStack(ex); } catch (NullPointerException ex) { CFG.exceptionStack(ex); }  return false; } public final boolean actionUp(int nPosX, int nPosY, int nPointer, int button) { try { if (this.dialogMenu.getVisible()) if (this.activeMenuElementID >= 0) { if (this.dialogMenu.getMenuElement(this.activeMenuElementID).getClickable() && nPosX >= this.dialogMenu.getPosX() + this.dialogMenu.getMenuElement(this.activeMenuElementID).getPosX() && nPosX <= this.dialogMenu.getPosX() + this.dialogMenu.getMenuElement(this.activeMenuElementID).getPosX() + this.dialogMenu.getMenuElement(this.activeMenuElementID).getWidth() && nPosY >= this.dialogMenu.getPosY() + this.dialogMenu.getMenuElement(this.activeMenuElementID).getPosY() && nPosY <= this.dialogMenu.getPosY() + this.dialogMenu.getMenuElement(this.activeMenuElementID).getPosY() + this.dialogMenu.getMenuElement(this.activeMenuElementID).getHeight()) { Game.soundsManager.playSound(SoundsManager.SOUND_CLICK2); this.dialogMenu.actionElement(this.activeMenuElementID); return true; }  } else { this.dialogMenu.disableButtons(); Dialog.dialogFalse(); this.dialogMenu.closeMenu(); }   if (this.colorPickerMode) { this.colorPicker.touch(nPosX, nPosY); this.colorPicker.touchUp(); Game.soundsManager.playSound(Game.soundsManager.getClickMain()); return true; }  if (this.menuResizeMode) return true;  if (this.menu_MoveByTitleMode) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getTitle() != null && nPosX >= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX() && nPosX <= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getWidth() && nPosY >= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosY() - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getTitle().getHeight() && nPosY <= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosY()) ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getTitle().action();  return true; }  if (this.sliderMode) { this.sliderMode = false; if (getActiveMenuElement().getClickable()) actionElement(this.activeSliderMenuID, this.activeMenuElementID, (button == 1));  return true; }  if (this.closeMenuMode) { actionUp_CloseMenu(nPosX, nPosY); return true; }  if (this.activeMenuElementID >= 0 && this.activeSliderMenuID >= 0) { if (this.pieChartMode) { if (this.iSliderMenuActionDownPosY >= nPosY - CFG.PADDING && this.iSliderMenuActionDownPosY <= nPosY + CFG.PADDING && this.iSliderMenuActionDownPosX >= nPosX - CFG.PADDING && this.iSliderMenuActionDownPosX <= nPosX + CFG.PADDING) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setDescription(!((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getDescription()); Game.soundsManager.playSound(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getSFX()); }  if (getActiveMenuElement().getClickable()) actionElement(this.activeSliderMenuID, this.activeMenuElementID, (button == 1));  return true; }  if (this.graphVertical_ScrollMode_X || this.graphVertical_ScrollMode_Y) { if (this.iSliderMenuActionDownPosY >= nPosY - CFG.PADDING * CFG.GUI_SCALE && this.iSliderMenuActionDownPosY <= nPosY + CFG.PADDING * CFG.GUI_SCALE && this.iSliderMenuActionDownPosX >= nPosX - CFG.PADDING * CFG.GUI_SCALE && this.iSliderMenuActionDownPosX <= nPosX + CFG.PADDING * CFG.GUI_SCALE) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setInStatisticsMode(!((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getInStatisticsMode()); } else if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getMoveable()) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).scrollTheMenu(); }  actionElement(this.activeSliderMenuID, this.activeMenuElementID, (button == 1)); return true; }  if (!this.menu_MoveInnerElements || (this.iSliderMenuActionDownPosY >= nPosY - CFG.PADDING && this.iSliderMenuActionDownPosY <= nPosY + CFG.PADDING && this.iSliderMenuActionDownPosX >= nPosX - CFG.PADDING && this.iSliderMenuActionDownPosX <= nPosX + CFG.PADDING)) if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getClickable() && nPosX >= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosX() && nPosX <= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getWidth() && nPosY >= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getPosY() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosY() && nPosY <= ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getPosY() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getHeight() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosY()) { try { Game.soundsManager.playSound(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getSFX()); } catch (IndexOutOfBoundsException ex) { Game.soundsManager.playSound(Game.soundsManager.getClickMain()); }  actionElement(this.activeSliderMenuID, this.activeMenuElementID, (button == 1)); return true; }   }  if (this.menu_MoveInnerElements) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).scrollTheMenu(); return true; }  } catch (IndexOutOfBoundsException indexOutOfBoundsException) {  } catch (Exception exception) {} return false; } private final void actionMove_MenuInnerElements(int nPosX, int nPosY) { try { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getScrollableY()) if (this.updateSliderMenuPosY) { this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosY() - nPosY; this.updateSliderMenuPosY = false; } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setMenuPosY(this.iSliderMenuStartPosY + nPosY); }   if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getScrollableX()) if (this.updateSliderMenuPosX) { this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosX() - nPosX; this.updateSliderMenuPosX = false; } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setMenuPosX(this.iSliderMenuStartPosX + nPosX); }   } catch (IndexOutOfBoundsException ex) { CFG.exceptionStack(ex); } catch (NullPointerException ex) { CFG.exceptionStack(ex); }  } private final boolean actionDown_ResizeMenu(int nPosX, int nPosY) { try { for (int i = 0; i < getActiveMenu().size(); i++) { if (((Menu)getActiveMenu().get(getActiveOrder(i))).getVisible() && ((Menu)getActiveMenu().get(getActiveOrder(i))).getResizable()) { if (nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getWidth() - CFG.PADDING * 6 && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getWidth() && nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getHeight() - CFG.PADDING * 6 && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getHeight()) { startMenuResizeMode(getActiveOrder(i), nPosX, nPosY, false); setOrderOfMenu(getActiveOrder(i)); return true; }  if (nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() + CFG.PADDING * 6 && nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getHeight() - CFG.PADDING * 6 && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getHeight()) { startMenuResizeMode(getActiveOrder(i), nPosX, nPosY, true); this.iSliderMenuActionDownPosX = nPosX; setOrderOfMenu(getActiveOrder(i)); return true; }  }  }  } catch (IndexOutOfBoundsException ex) { CFG.exceptionStack(ex); } catch (NullPointerException ex) { CFG.exceptionStack(ex); }  return false; } protected final void startMenuResizeMode(int i, int nPosX, int nPosY, boolean sliderMenuResizeLEFT) { this.menuResizeMode = true; this.activeSliderMenuID = i; this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getWidth() - nPosX; this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getHeight() - nPosY; this.menuResizeLEFT = sliderMenuResizeLEFT; } private final void actionMove_ResizeMenu(int nPosX, int nPosY) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setHeight(nPosY + this.iSliderMenuStartPosY); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setMenuPosY(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosY()); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).updateScrollable(); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).updateMenuElements_IsInView(); if (this.menuResizeLEFT) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).setWidth_Resize(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getWidth() - nPosX - this.iSliderMenuActionDownPosX)) { this.iSliderMenuActionDownPosX = nPosX; } else { this.iSliderMenuActionDownPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX(); }  if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX() < 0) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setWidth(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getWidth() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX()); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setPosX(0); }  } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setWidth(nPosX + this.iSliderMenuStartPosX); if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getWidth() > CFG.GAME_WIDTH) ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setWidth(CFG.GAME_WIDTH - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX());  }  } private final boolean actionDown_MenuTitle(int nPosX, int nPosY) { try { for (int i = 0; i < getActiveMenu().size(); i++) { if (((Menu)getActiveMenu().get(getActiveOrder(i))).getVisible() && ((Menu)getActiveMenu().get(getActiveOrder(i))).getTitle() != null) if (nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).getWidth() && nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY() - ((Menu)getActiveMenu().get(getActiveOrder(i))).getTitle().getHeight() && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(i))).getPosY()) { this.menu_MoveByTitleMode = true; this.activeSliderMenuID = getActiveOrder(i); this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX() - nPosX; this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosY() - nPosY; this.iSliderMenuActionDownPosX = nPosX; this.iSliderMenuActionDownPosY = nPosY; setOrderOfMenu(getActiveOrder(i)); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).stopScrolling(); return true; }   }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return false; } private final void actionMove_MenuTitle(int nPosX, int nPosY) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMoveable()) { if (nPosX + this.iSliderMenuStartPosX + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getWidth() - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMinWidth() > 0 && nPosX + this.iSliderMenuStartPosX < CFG.GAME_WIDTH - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMinWidth()) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setPosX(nPosX + this.iSliderMenuStartPosX); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).updateMenuPosX(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosX() + nPosX - this.iSliderMenuActionDownPosX); this.iSliderMenuActionDownPosX = nPosX; }  if (nPosY + this.iSliderMenuStartPosY > ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMinHeight() && nPosY + this.iSliderMenuStartPosY < CFG.GAME_HEIGHT - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMinHeight()) { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).setPosY(nPosY + this.iSliderMenuStartPosY); ((Menu)getActiveMenu().get(this.activeSliderMenuID)).updateMenuPosY(((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuPosY() + nPosY - this.iSliderMenuActionDownPosY); this.iSliderMenuActionDownPosY = nPosY; }  }  } private final void actionMove_ScrollPosX(int nPosX, int nPosY) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollable()) if (this.updateSliderMenuPosX) { this.iSliderMenuStartPosX = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollPosX() - nPosX; this.updateSliderMenuPosX = false; } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setScrollPosX(this.iSliderMenuStartPosX + nPosX); }   } private final void actionMove_ScrollPosY(int nPosX, int nPosY) { if (((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollable()) if (this.updateSliderMenuPosY) { this.iSliderMenuStartPosY = ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).getScrollPosY() - nPosY; this.updateSliderMenuPosY = false; } else { ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getMenuElement(this.activeMenuElementID).setScrollPosY(this.iSliderMenuStartPosY + nPosY); }   } private final boolean actionDown_CloseMenu(int nPosX, int nPosY) { try { for (int i = 0; i < getActiveMenu().size(); i++) { if (((Menu)getActiveMenu().get(getActiveOrder(i))).getVisible() && ((Menu)getActiveMenu().get(getActiveOrder(i))).getCloseable()) if (nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(i))).menuClose.getCloseMenu_PosX() && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(i))).menuClose.getCloseMenu_PosX() + ((Menu)getActiveMenu().get(getActiveOrder(i))).menuClose.getCloseMenu_Width()) if (nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(i))).menuClose.getCloseMenu_PosY() && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(i))).menuClose.getCloseMenu_PosY() + ((Menu)getActiveMenu().get(getActiveOrder(i))).menuClose.getCloseMenu_Height()) { this.activeSliderMenuID = i; this.closeMenuMode = true; return true; }    }  } catch (IndexOutOfBoundsException ex) { CFG.exceptionStack(ex); } catch (NullPointerException ex) { CFG.exceptionStack(ex); }  return false; } private final void actionUp_CloseMenu(int nPosX, int nPosY) { if (((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).getVisible() && ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).getCloseable()) if (nPosX >= ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).menuClose.getCloseMenu_PosX() && nPosX <= ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).menuClose.getCloseMenu_PosX() + ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).menuClose.getCloseMenu_Width()) if (nPosY >= ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).menuClose.getCloseMenu_PosY() && nPosY <= ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).menuClose.getCloseMenu_PosY() + ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).menuClose.getCloseMenu_Height()) ((Menu)getActiveMenu().get(getActiveOrder(this.activeSliderMenuID))).actionCloseMenu();    } private final void actionMoveSlider(int nPosX, int nPosY) { if (getActiveMenuElement().getClickable()) { if (nPosX >= getActiveMenuElement().getPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX() && nPosX <= getActiveMenuElement().getPosX() + getActiveMenuElement().getWidth() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX()) { getActiveMenuElement().updateSlider(nPosX - ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX()); } else if (nPosX < getActiveMenuElement().getPosX() + ((Menu)getActiveMenu().get(this.activeSliderMenuID)).getPosX()) { getActiveMenuElement().updateSlider(getActiveMenuElement().getPosX()); } else { getActiveMenuElement().updateSlider(getActiveMenuElement().getPosX() + getActiveMenuElement().getWidth()); }  ((Menu)getActiveMenu().get(this.activeSliderMenuID)).actionElement(this.activeMenuElementID); }  } public final void setOrderOfMenu_InGame() { setOrderOfMenu(0); setOrderOfMenu(this.IN_GAME_MAPMODES); setOrderOfMenu(this.IN_GAME_COURT_OPTIONS2); orderOfMenuInGame = true; } public final void setOrderOfMenu_InGameBattle() { setOrderOfMenu(this.IN_GAME_BATTLE); setOrderOfMenu(this.IN_GAME_BATTLE_ARMY); setOrderOfMenu(this.IN_GAME_BATTLE_ARMY_DEFENDERS); } public final void setOrderOfMenu_Scenarios() { setOrderOfMenu(0); setOrderOfMenu(1); } public final void setOrderOfMenu_InGameProvinceInfo() { setOrderOfMenu(this.IN_GAME_PROVINCE_INFO); setOrderOfMenu(this.IN_GAME_PROVINCE_INFO_BUILDINGS); setOrderOfMenu(this.IN_GAME_PROVINCE_INFO_ARMY); } public final void setOrderOfMenu_InGameCourt() { setOrderOfMenu(this.IN_GAME_COURT); setOrderOfMenu(this.IN_GAME_COURT_OPTIONS); setOrderOfMenu(this.IN_GAME_COURT_OPTIONS2); } public final void setOrderOfMenu_InGameProvinceArmy() { setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY_UNITS); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY_TOP_BAR); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY_MOVE); } public final void setOrderOfMenu_InGameBuildings() { setOrderOfMenu(this.IN_GAME_BUILDINGS); setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_0); setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_1); setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_2); setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_3); } public final void setOrderOfMenu_InGameLegacies() { setOrderOfMenu(this.IN_GAME_LEGACIES_EMPTY); setOrderOfMenu(0); setOrderOfMenu(this.IN_GAME_LEGACIES_INFO); } public final void setOrderOfMenu_MainMenu_Stats() { setOrderOfMenu(1); setOrderOfMenu(0); } public final void setOrderOfMenu_InGameEscape() { setOrderOfMenu(this.IN_GAME_ESCAPE_EMPTY); setOrderOfMenu(this.IN_GAME_ESCAPE); } public final void setOrderOfMenu_InGameGoods() { setOrderOfMenu(this.IN_GAME_GOODS_EMPTY); setOrderOfMenu(this.IN_GAME_GOODS); } public final int getActiveMenuElementID() { return this.activeMenuElementID; } public final int getActiveSliderMenuID() { return this.activeSliderMenuID; } public final void setActiveSliderMenuID(int activeSliderMenuID) { this.activeSliderMenuID = activeSliderMenuID; } public final void setActiveMenuElementID(int activeMenuElementID) { this.activeMenuElementID = activeMenuElementID; } public final void setUpdateSliderMenuPosY(boolean updateSliderMenuPosY) { this.updateSliderMenuPosY = updateSliderMenuPosY; } public final void setUpdateSliderMenuPosX(boolean updateSliderMenuPosX) { this.updateSliderMenuPosX = updateSliderMenuPosX; } public final void setPieChartMode(boolean pieChartMode) { this.pieChartMode = pieChartMode; } public final boolean getTextScrollableMode() { return this.textScrollableMode; } public final void setTextScrollableMode(boolean textScrollableMode) { this.textScrollableMode = textScrollableMode; } public final boolean getMenu_MoveInnerElements() { return this.menu_MoveInnerElements; } public final void setMenu_MoveInnerElements(boolean menu_MoveInnerElements) { this.menu_MoveInnerElements = menu_MoveInnerElements; } public final void setBackAnimation(boolean backAnimation) { this.backAnimation = backAnimation; } public final boolean getMoveMenu_ByTitleMode() { return this.menu_MoveByTitleMode; } public final void setMenu_MoveByTitleMode(boolean menu_MoveByTitleMode) { this.menu_MoveByTitleMode = menu_MoveByTitleMode; } public final boolean getMenuResizeLEFT() { return this.menuResizeLEFT; } public final boolean getCloseMenuMode() { return this.closeMenuMode; } public final void setCloseMenuMode(boolean closeMenuMode) { this.closeMenuMode = closeMenuMode; } public final int getFromViewID() { return this.fromViewID; } public final ColorPicker getColorPicker() { return this.colorPicker; } public final boolean getMenuResizeMode() { return this.menuResizeMode; } public final void setMenu_ResizeMode(boolean menuResizeMode) { this.menuResizeMode = menuResizeMode; } public final boolean getColorPickerMode() { return this.colorPickerMode; } public final void setColorPickerMode(boolean colorPickerMode) { this.colorPickerMode = colorPickerMode; } public final boolean getInGame() { return (this.viewID == this.IN_GAME || getInGameHideUI()); } public final boolean getInMultiLobby() { return (this.viewID == this.MULTIPLAYER_LOBBY); } public final boolean getInMultiGames() { return (this.viewID == this.MULTIPLAYER); } public final boolean getInGameLegacies() { return (this.viewID == this.IN_GAME_LEGACIES); } public final boolean getInGameHideUI() { return (this.viewID == this.IN_GAME_HIDE_UI); } public final boolean getInInitGameMenu() { return (this.viewID == this.INIT_GAME_MENU); } public final boolean getInInitGame_Menus() { return (this.viewID == this.INIT_GAME_MENU_SELECT_MAP || this.viewID == this.INIT_GAME_MENU_LANGUAGE); } public final boolean getInLoadScenario() { return (this.viewID == this.LOAD_STUFF); } public final boolean getInMainMenu() { return (this.viewID == this.MAINMENU || this.viewID == this.MAINMENU_STATS); } public final boolean getInLoadGamesList() { return (this.viewID == this.LOAD_GAMES_LIST); } public final boolean getInSettingsMenu() { return (this.viewID == this.SETTINGS); } public final boolean getInScenarios_NewGame() { return (this.viewID == this.SCENARIOS); } public final boolean getInEditorGameCivsEdit() { return (this.viewID == this.EDITOR_GAMECIVS_EDIT); } public final boolean getInEditorCreateCiv() { return (this.viewID == this.CREATE_CIV); } public final boolean getInMapEditorGrowthRate() { return (this.viewID == this.EDITOR_MAPS_EDIT_GROWTH_RATE); } public final boolean getInNewGame_Scenarios() { return (this.viewID == this.SCENARIOS); } public final boolean getInNewGame_ScenariosCampaign() { return (this.viewID == this.SCENARIOS_CAMPAIGN); } public final boolean getInMapEditorEconomy() { return (this.viewID == this.EDITOR_MAPS_EDIT_ECONOMY); } public final boolean getInMapEditorLines() { return (this.viewID == this.EDITOR_MAPS_EDIT_LINES); } public final boolean getInMapEditorWaves() { return (this.viewID == this.EDITOR_MAPS_EDIT_WAVES); } public final boolean getInMapEditorSeaProvinces() { return (this.viewID == this.EDITOR_MAPS_EDIT_SEA_PROVINCES); } public final void rebuildInGame_RecruitArmy_NewArmy() { this.inCreateNewArmy = true;
/* 4170 */     InGame_RecruitArmy.key = null;
/* 4171 */     ((List<InGame_RecruitArmy_NewArmy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY, new InGame_RecruitArmy_NewArmy());
/*      */     
/* 4173 */     if (InGame_RecruitArmy_NewArmy_Battlefield.autoVisible) {
/* 4174 */       ((List<InGame_RecruitArmy_NewArmy_Battlefield>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new InGame_RecruitArmy_NewArmy_Battlefield());
/* 4175 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(true);
/*      */     } else {
/*      */       
/* 4178 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false);
/*      */     } 
/*      */     
/* 4181 */     setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
/* 4182 */     setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); }
/*      */   public final void rebuildInGame_RecruitNavy_NewArmy() { this.inCreateNewArmy = true; aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy.key = null; ((java.util.List)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY, new aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy()); if (aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy_Battlefield.autoVisible) { ((java.util.List)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy_Battlefield()); ((Menu)((java.util.List)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(true); } else { ((Menu)((java.util.List)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false); } setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD); setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); }
/*      */   public final void rebuildInGame_RecruitNavy_NewArmy_Battlefield() { ((java.util.List)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy_NewArmy_Battlefield()); ((Menu)((java.util.List)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(true); setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD); setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); }
/*      */   public final boolean getInMapEditorArmyPosition() { return (this.viewID == this.EDITOR_MAPS_EDIT_ARMY_POSITION); }
/*      */   public final boolean getInMapEditorProvinceNamePoints() { return (this.viewID == this.EDITOR_MAPS_EDIT_PROVINCE_NAMES); }
/*      */   public final boolean getInScenarioEditor_CreateAllianceEdit() { return (this.viewID == this.SCENARIO_CREATE_ALLIANCE_EDIT); }
/* 4186 */   public static boolean mapEditorDrawProvinces = true; public boolean inCreateNewArmy; public final boolean getInMapEditorTerrain() { return (this.viewID == this.EDITOR_MAPS_EDIT_TERRAIN); } public final boolean getInScenarioEditorTechnologiesCivs() { return (this.viewID == this.SCENARIO_TECHNOLOGIES_CIVS); } public final boolean getInScenarioEditorArmies() { return (this.viewID == this.SCENARIO_ARMIES); } public final boolean getInScenarioEditorGovernment() { return (this.viewID == this.SCENARIO_GOVERNMENT); } public final boolean getInScenarioEditorBuildings() { return (this.viewID == this.SCENARIO_BUILDINGS); } public final boolean getInScenarioEditorRelations() { return (this.viewID == this.SCENARIO_RELATIONS); } public final boolean getInScenarioEditorAlliances() { return (this.viewID == this.SCENARIO_ALLIANCES); } public final boolean getInScenarioEditorVassals() { return (this.viewID == this.SCENARIO_VASSALS); } public final boolean getInScenarioEditorTruces() { return (this.viewID == this.SCENARIO_TRUCES); } public final boolean getInScenarioEditorDeclareWar() { return (this.viewID == this.SCENARIO_DECLARE_WAR); } public final boolean getInScenarioEditorNonAggression() { return (this.viewID == this.SCENARIO_NON_AGGRESSION); } public final boolean getInScenarioEditorMilitaryAccess() { return (this.viewID == this.SCENARIO_MILITARY_ACCESS); } public final boolean getInScenarioEditorDefensive() { return (this.viewID == this.SCENARIO_DEFENSIVE); } public final boolean getInScenarioEditorGuarantee() { return (this.viewID == this.SCENARIO_GUARANTEE); } public final boolean getInMapEditorResource() { return (this.viewID == this.EDITOR_MAPS_EDIT_RESOURCE); } public final boolean getInEditorSelectProvinces() { return (this.viewID == this.EDITOR_SELECT_PROVINCES); } public final boolean getInMapEditorContinents() { return (this.viewID == this.EDITOR_MAPS_EDIT_CONTINENTS); } public final boolean getInMapEditorOptimizationRegions() { return (this.viewID == this.EDITOR_MAPS_EDIT_OPTIMIZATION_REGIONS); } public final boolean getInMapEditorGeoRegions() { return (this.viewID == this.EDITOR_MAPS_EDIT_GEO_REGION); } public final boolean getInMapEditorPortPosition() { return (this.viewID == this.EDITOR_MAPS_EDIT_PORT_POSITION); } public final boolean getInMapEditorProvinceConnections() { return (this.viewID == this.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS); } public final boolean getInNewGame() { return (this.viewID == this.NEW_GAME); } public final boolean getInGameLost() { return (this.viewID == this.GAME_LOST); } public final boolean getInCloudsMenu() { return (this.viewID == this.CLOUDS_MENU); } public final boolean getInScenariosList() { return (this.viewID == this.EDITOR_SCENARIOS_LIST); } public final boolean getInScenarioWasteland() { return (this.viewID == this.SCENARIO_WASTELAND); } public final boolean getInScenarioWastelandContinents() { return (this.viewID == this.SCENARIO_WASTELAND_CONTINENTS); } public final boolean getInPrintMap() { return (this.viewID == this.PRINT_A_MAP); } public final boolean getInScenarioCivilizations() { return (this.viewID == this.SCENARIO_CIVILIZATIONS); } public final boolean getInScenarioAssign() { return (this.viewID == this.SCENARIO_ASSIGN); } public final boolean getInScenarioAssignInGame() { return (this.viewID == this.SCENARIO_ASSIGN_IN_GAME); } public final boolean getInScenarioCores() { return (this.viewID == this.SCENARIO_CORES); } public final boolean getInScenarioReligion() { return (this.viewID == this.SCENARIO_RELIGION); } public final boolean getInScenarioSettings() { return (this.viewID == this.SCENARIO_SETTINGS); } public final boolean getInEditorFormableCiv() { return (this.viewID == this.EDITOR_MAPS_EDIT_FORMABLE_CIV); } public final void rebuildScenarioReligionList() { int nX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).getMenuPosY(); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).setVisible(false); ((List<ScenarioReligion_List>)this.menus.get(this.SCENARIO_RELIGION)).set(this.SCENARIO_RELIGION_LIST, new ScenarioReligion_List()); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_RELIGION)).get(this.SCENARIO_RELIGION_LIST)).setMenuPosY(mY); } public final void rebuildScenarioCoresList() { int nX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).getMenuPosY(); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).setVisible(false); ((List<ScenarioCores_List>)this.menus.get(this.SCENARIO_CORES)).set(this.SCENARIO_CORES_LIST, new ScenarioCores_List()); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST)).setMenuPosY(mY); } public final void rebuildScenarioCoresList_InProvince() { int nX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).getMenuPosY(); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).setVisible(false); ((List<ScenarioCores_InProvinces>)this.menus.get(this.SCENARIO_CORES)).set(this.SCENARIO_CORES_LIST_IN_PROVINCE, new ScenarioCores_InProvinces()); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CORES)).get(this.SCENARIO_CORES_LIST_IN_PROVINCE)).setMenuPosY(mY); } public final void rebuildScenarioCivilizationsList() { int nX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).getMenuPosY(); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).setVisible(false); ((List<ScenarioCivilizationsList>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).set(this.SCENARIO_CIVILIZATIONS_LIST, new ScenarioCivilizationsList()); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CIVILIZATIONS)).get(this.SCENARIO_CIVILIZATIONS_LIST)).setMenuPosY(mY); } public final void rebuildEditorCivSelect() { int nX = ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).getMenuPosY(); ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).setVisible(false); ((List<EditorMap_CivSelect>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).set(0, new EditorMap_CivSelect()); ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.EDITOR_MAPS_EDIT_CIV_SELECT)).get(0)).setMenuPosY(mY); } public final Menu rebuildEditorMapProvinceConnectionsList() { return (Menu)((List)this.menus.get(this.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS)).set(1, new EditorMapProvinceConnectionsList()); } public final void rebuildSettingsAudio() { ((List<InGame_Audio>)this.menus.get(this.SETTINGS)).set(1, new InGame_Audio()); ((Menu)((List<Menu>)this.menus.get(this.SETTINGS)).get(1)).setVisible(true); setOrderOfMenu(1); } public final boolean getVisibleSettingsAudio() { return ((Menu)((List<Menu>)this.menus.get(this.SETTINGS)).get(1)).getVisible(); } public final void setVisibleSettingsAudio(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.SETTINGS)).get(1)).setVisible(visible); } public final int getInGame_MapModesPosY() { return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MAPMODES)).getPosY(); } public final boolean getVisibleInGame_Escape() { return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ESCAPE)).getVisible(); } public final void setVisibleInGame_Escape(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ESCAPE_EMPTY)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ESCAPE)).setVisible(visible); if (visible) { if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  setOrderOfMenu_InGameEscape(); }  Game.mapBG.updateActiveMapBGShader(); } public final void setVisibleInGame_ProvinceArmy(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_MOVE)).setVisible(visible); if (visible) { hideCourtCiv(); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY_UNITS); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY_TOP_BAR); setOrderOfMenu(this.IN_GAME_PROVINCE_ARMY_MOVE); }  } public final void rebuildInGame_ProvinceArmy_HideMenus() { if (getVisibleInGame_ProvinceInfo()) setVisibleInGame_ProvinceInfo(false);  if (getVisibleInGame_RecruitArmy()) setVisibleInGame_RecruitArmy(false);  if (getVisibleInGame_Armies()) setVisibleInGame_Armies(false);  if (getVisibleInGame_Buildings()) setVisibleInGame_Buildings(false, false);  if (getVisibleInGame_Battle()) setVisibleInGame_Battle(false);  if (getVisibleInGame_Siege()) setVisibleInGame_Siege(false);  if (getVisibleInGame_War()) setVisibleInGame_War(false);  if (getVisibleInGame_Peace()) setVisibleInGame_Peace(false);  if (getVisibleInGame_DisbandArmy()) setVisibleInGame_DisbandUnits(false);  if (getVisibleInGame_ReorganizeUnits()) setVisibleInGame_ReorganizeUnits(false);  setOrderOfMenu_InGameProvinceArmy(); if (getVisibleInGame_TechnologyChoose()) setVisibleInGame_TechnologyChoose(false);  if (getVisibleDeclareWar()) setVisibleInGame_PopUp(false);  if (getVisible_SpecialAlliance()) setVisibleInGame_PopUp(false);  if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) setVisibleInGame_PopUp(false);  if (getVisibleInGame_Nukes()) setVisibleInGame_Nukes(false);  if (getVisibleInGame_TechnologyTree()) setVisibleInGame_TechnologyTree(false);  if (getVisibleInGame_CurrentSituation()) setVisibleInGame_CurrentSituation(false);  } public final void rebuildInGame_ProvinceArmy() { rebuildInGame_ProvinceArmy(false, true); } public final void rebuildInGame_ProvinceArmy_RegroupArmy() { if (Game.regroupArmyMode) { ((List<InGame_ProvinceArmy_Regroup>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY_UNITS, new InGame_ProvinceArmy_Regroup()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setVisible(true); } else { ((List<InGame_ProvinceArmyUnits>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY_UNITS, new InGame_ProvinceArmyUnits()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setVisible(true); }  } public final void rebuildInGame_ProvinceArmy_InvasionArmy() { if (Game.invasionArmyMode) { ((List<InGame_ProvinceArmy_Invasion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY_UNITS, new InGame_ProvinceArmy_Invasion()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setVisible(true); } else { ((List<InGame_ProvinceArmyUnits>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY_UNITS, new InGame_ProvinceArmyUnits()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setVisible(true); }  } public final void rebuildInGame_ProvinceArmy(boolean keepMenuPos, boolean updateOrder) { if (Game.activeArmySize > 0) { boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).getVisible(); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).dispose(); int nX = 0, nY = 0, mX = 0, mY = 0; int nX2 = 0, nY2 = 0, mX2 = 0, mY2 = 0; int nX3 = 0, nY3 = 0, mX3 = 0, mY3 = 0; if (keepMenuPos && odlVisible) { nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).getPosX(); mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).getMenuPosX(); mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).getMenuPosY(); nX2 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).getPosX(); mX2 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).getMenuPosX(); mY2 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).getMenuPosY(); nX3 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).getPosX(); mX3 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).getMenuPosX(); mY3 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).getMenuPosY(); }  ((List<InGame_ProvinceArmy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY, new InGame_ProvinceArmy()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).setVisible(true); if (Game.invasionArmyMode) { rebuildInGame_ProvinceArmy_InvasionArmy(); } else { rebuildInGame_ProvinceArmy_RegroupArmy(); }  ((List<InGame_ProvinceArmyTopBar>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY_TOP_BAR, new InGame_ProvinceArmyTopBar()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).setVisible(true); ((List<InGame_ProvinceArmy_Move>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_ARMY_MOVE, new InGame_ProvinceArmy_Move()); Game.hoverManager.rebuildHoverAfterRebuildMenu(); if (keepMenuPos && odlVisible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).setMenuPosY(mY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setPosX(nX2); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setMenuPosX(mX2); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setMenuPosY(mY2); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).setPosX(nX3); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).setMenuPosX(mX3); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).setMenuPosY(mY3); }  if (odlVisible) InGame_ProvinceArmy.lTime = 0L;  if (updateOrder) { hideCourtCiv(); setOrderOfMenu_InGameProvinceArmy(); if (getVisibleInGame_GoodsMarket()) setVisibleInGame_GoodsMarket(false);  }  } else { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).setVisible(false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_UNITS)).setVisible(false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_TOP_BAR)).setVisible(false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY_MOVE)).setVisible(false); }  } public final void rebuildInGame() { if (this.IN_GAME >= 0) ((List<InGame>)this.menus.get(this.IN_GAME)).set(0, new InGame());  } public final boolean getVisibleInGame_Battle() { return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).getVisible(); } public final boolean getVisibleInGame_Siege() { return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SIEGE)).getVisible(); } public final boolean getVisibleInGame_War() { return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WAR)).getVisible(); } public final boolean getVisibleInGame_Peace() { return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PEACE)).getVisible(); } public final void hideCourtCiv() { setVisibleInGame_Court(false); setVisibleInGame_Civ(false); setVisibleInGame_Budget(false); } public final void setVisibleInGame_Battle(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY_DEFENDERS)).setVisible(visible); if (visible) { hideCourtCiv(); setOrderOfMenu(this.IN_GAME_BATTLE); setOrderOfMenu(this.IN_GAME_BATTLE_ARMY); setOrderOfMenu(this.IN_GAME_BATTLE_ARMY_DEFENDERS); }  } public final void setVisibleInGame_Siege(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SIEGE)).setVisible(visible); if (visible) { hideCourtCiv(); setOrderOfMenu(this.IN_GAME_SIEGE); }  } public final void setVisibleInGame_War(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WAR)).setVisible(visible); if (visible) { hideCourtCiv(); setOrderOfMenu(this.IN_GAME_WAR); }  } public final void setVisibleInGame_Peace(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PEACE)).setVisible(visible); if (visible) { hideCourtCiv(); setOrderOfMenu(this.IN_GAME_PEACE); }  } public final void showInGame_Battle_HideMenus() { if (getVisibleInGame_ProvinceInfo()) setVisibleInGame_ProvinceInfo(false);  if (getVisibleInGame_RecruitArmy()) setVisibleInGame_RecruitArmy(false);  if (getVisibleInGame_Buildings()) setVisibleInGame_Buildings(false, false);  if (getVisibleInGame_ProvinceArmy()) setVisibleInGame_ProvinceArmy(false);  if (getVisibleInGame_DisbandArmy()) setVisibleInGame_DisbandUnits(false);  if (getVisibleInGame_ReorganizeUnits()) setVisibleInGame_ReorganizeUnits(false);  if (getVisibleInGame_TechnologyChoose()) setVisibleInGame_TechnologyChoose(false);  if (getVisibleInGame_TechnologyTree()) setVisibleInGame_TechnologyTree(false);  if (getVisibleDeclareWar()) setVisibleInGame_PopUp(false);  if (getVisible_SpecialAlliance()) setVisibleInGame_PopUp(false);  if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) setVisibleInGame_PopUp(false);  if (getVisibleInGame_Nukes()) setVisibleInGame_Nukes(false);  if (getVisibleInGame_CurrentSituation()) setVisibleInGame_CurrentSituation(false);  if (getVisibleInGame_Armies()) setVisibleInGame_Armies(false);  } public final void rebuildInGame_Siege() { boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SIEGE)).getVisible(); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SIEGE)).dispose(); ((List<InGame_ProvinceSiege>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_SIEGE, new InGame_ProvinceSiege()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SIEGE)).setVisible(true); Game.hoverManager.rebuildHoverAfterRebuildMenu(); setOrderOfMenu(this.IN_GAME_SIEGE); if (odlVisible) InGame_ProvinceSiege.lTime = 0L;  hideCourtCiv(); if (getVisibleInGame_GoodsMarket()) setVisibleInGame_GoodsMarket(false);  } public final void rebuildInGame_War() { boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WAR)).getVisible(); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WAR)).dispose(); ((List<InGame_War>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_WAR, new InGame_War()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WAR)).setVisible(true); Game.hoverManager.rebuildHoverAfterRebuildMenu(); setOrderOfMenu(this.IN_GAME_WAR); if (odlVisible) InGame_War.lTime = 0L;  hideCourtCiv(); showInGame_Battle_HideMenus(); if (getVisibleInGame_GoodsMarket()) setVisibleInGame_GoodsMarket(false);  if (getVisibleInGame_Battle()) setVisibleInGame_Battle(false);  if (getVisibleInGame_Siege()) setVisibleInGame_Siege(false);  if (getVisibleInGame_Peace()) setVisibleInGame_Peace(false);  } public final void rebuildInGame_Peace() { boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PEACE)).getVisible(); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PEACE)).dispose(); ((List<InGame_Peace>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PEACE, new InGame_Peace()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PEACE)).setVisible(true); Game.hoverManager.rebuildHoverAfterRebuildMenu(); setOrderOfMenu(this.IN_GAME_PEACE); if (odlVisible) InGame_War.lTime = 0L;  hideCourtCiv(); showInGame_Battle_HideMenus(); if (getVisibleInGame_GoodsMarket()) setVisibleInGame_GoodsMarket(false);  if (getVisibleInGame_Battle()) setVisibleInGame_Battle(false);  if (getVisibleInGame_Siege()) setVisibleInGame_Siege(false);  } public final void rebuildInGame_Battle() { boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).getVisible(); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).dispose(); try { ((List<InGame_Battle>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BATTLE, new InGame_Battle()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).setVisible((InGame_Battle.battleID >= 0)); } catch (Exception ex) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).setVisible(false); }  if (InGame_Battle.battleID >= 0) { try { ((List<InGame_BattleArmy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BATTLE_ARMY, new InGame_BattleArmy()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY)).setVisible(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).getVisible()); ((List<InGame_BattleArmyDefenders>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BATTLE_ARMY_DEFENDERS, new InGame_BattleArmyDefenders()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY_DEFENDERS)).setVisible(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE)).getVisible()); } catch (Exception ex) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY)).setVisible(false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY_DEFENDERS)).setVisible(false); }  } else { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY)).setVisible(false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_ARMY_DEFENDERS)).setVisible(false); }  Game.hoverManager.rebuildHoverAfterRebuildMenu(); setOrderOfMenu(this.IN_GAME_BATTLE); setOrderOfMenu(this.IN_GAME_BATTLE_ARMY); setOrderOfMenu(this.IN_GAME_BATTLE_ARMY_DEFENDERS); if (odlVisible) InGame_Battle.lTime = 0L;  hideCourtCiv(); if (getVisibleInGame_GoodsMarket()) setVisibleInGame_GoodsMarket(false);  } public final void setVisibleInGame_ProvinceInfo(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO_BUILDINGS)).setVisible(visible); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO_ARMY)).setVisible(visible); if (visible) { hideCourtCiv(); setOrderOfMenu(this.IN_GAME_PROVINCE_INFO); setOrderOfMenu(this.IN_GAME_PROVINCE_INFO_BUILDINGS); setOrderOfMenu(this.IN_GAME_PROVINCE_INFO_ARMY); } else { if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE) Game.keyboard.hideKeyboard();  setVisibleInGame_Buildings(false, false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_BONUSES)).setVisible(false); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO_ARMY)).setVisible(false); }  } public final void rebuildInGame_ProvinceInfo(boolean updateOrder) { boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO)).getVisible(); if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE) Game.keyboard.hideKeyboard();  ((List<InGame_ProvinceInfo>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_INFO, new InGame_ProvinceInfo()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO)).setVisible(true); ((List<InGame_ProvinceInfoBuildings>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_INFO_BUILDINGS, new InGame_ProvinceInfoBuildings()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO_BUILDINGS)).setVisible((Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() > 0)); ((List<InGame_ProvinceInfo_Army>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_INFO_ARMY, new InGame_ProvinceInfo_Army()); Game.hoverManager.rebuildHoverAfterRebuildMenu(); if (updateOrder) setOrderOfMenu_InGameProvinceInfo();  if (odlVisible) InGame_ProvinceInfo.lTime = 0L;  } public final void rebuildInGame_ScenarioEditorArmies() { ((List<ScenarioArmies_List>)this.menus.get(this.SCENARIO_ARMIES)).set(1, new ScenarioArmies_List()); } public final void rebuildInGame_ScenarioEditorGovernment() { ((List<ScenarioGovernment_List>)this.menus.get(this.SCENARIO_GOVERNMENT)).set(1, new ScenarioGovernment_List()); } public final void rebuildInGame_ScenarioEditorBuildings() { ((List<ScenarioBuildings_List>)this.menus.get(this.SCENARIO_BUILDINGS)).set(1, new ScenarioBuildings_List()); } public final void rebuildInGame_ScenarioEditorRelations() { ((List<ScenarioRelationsList>)this.menus.get(this.SCENARIO_RELATIONS)).set(1, new ScenarioRelationsList()); } public final void rebuildInGame_ScenarioEditorAlliances() { ((List<ScenarioAlliancesList>)this.menus.get(this.SCENARIO_ALLIANCES)).set(1, new ScenarioAlliancesList()); } public final void rebuildInGame_ScenarioEditorCreateAlliance_Edit() { ((List<ScenarioCreateAllianceList>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).set(1, new ScenarioCreateAllianceList()); } public final void rebuildInGame_ScenarioEditorCreateAlliance_Edit_SavePos() { int nX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).getMenuPosY(); ((List<ScenarioCreateAllianceList>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).set(1, new ScenarioCreateAllianceList()); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_CREATE_ALLIANCE_EDIT)).get(1)).setMenuPosY(mY); } public final void rebuildInGame_ScenarioEditorVassals() { ((List<ScenarioVassalsList>)this.menus.get(this.SCENARIO_VASSALS)).set(1, new ScenarioVassalsList()); } public final void rebuildInGame_ScenarioEditorTruces() { ((List<ScenarioTrucesList>)this.menus.get(this.SCENARIO_TRUCES)).set(1, new ScenarioTrucesList()); } public final void rebuildInGame_ScenarioEditorDeclareWar() { ((List<ScenarioDeclareWarList>)this.menus.get(this.SCENARIO_DECLARE_WAR)).set(1, new ScenarioDeclareWarList()); } public final void rebuildInGame_ScenarioEditorNonAggression() { ((List<ScenarioNonAggressionList>)this.menus.get(this.SCENARIO_NON_AGGRESSION)).set(1, new ScenarioNonAggressionList()); } public final void rebuildInGame_ScenarioEditorMilitaryAccess() { ((List<ScenarioMilitaryAccessList>)this.menus.get(this.SCENARIO_MILITARY_ACCESS)).set(1, new ScenarioMilitaryAccessList()); } public final void rebuildInGame_ScenarioEditorDefensive() { ((List<ScenarioDefensiveList>)this.menus.get(this.SCENARIO_DEFENSIVE)).set(1, new ScenarioDefensiveList()); } public final void rebuildInGame_ScenarioEditorGuarantee() { ((List<ScenarioGuaranteeList>)this.menus.get(this.SCENARIO_GUARANTEE)).set(1, new ScenarioGuaranteeList()); } public final void rebuildInGame_ProvinceInfo_Army() { ((List<InGame_ProvinceInfo_Army>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_INFO_ARMY, new InGame_ProvinceInfo_Army()); Game.hoverManager.rebuildHoverAfterRebuildMenu(); } public final void setVisibleInGame_ReorganizeUnits(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).setVisible(visible); if (visible) setOrderOfMenu(this.IN_GAME_REORGANIZE_UNITS);  } public final void rebuildInGame_ReorganizeUnits() { int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).getMenuPosY(); InGame_ReorganizeUnits.restartAnimation = !((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).getVisible(); ((List<InGame_ReorganizeUnits>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_REORGANIZE_UNITS, new InGame_ReorganizeUnits()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).setMenuPosY(mY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).setVisible(true); setOrderOfMenu(this.IN_GAME_REORGANIZE_UNITS); } public final void setVisibleInGame_DisbandUnits(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).setVisible(visible); if (visible) setOrderOfMenu(this.IN_GAME_DISBAND_UNITS);  } public final void rebuildInGame_DisbandUnits() { int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).getPosX(); int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).getPosY(); int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).getMenuPosX(); int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).getMenuPosY(); InGame_ReorganizeUnits.restartAnimation = !((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).getVisible(); ((List<InGame_Disband>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_DISBAND_UNITS, new InGame_Disband()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).setPosX(nX); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).setPosY(nY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).setMenuPosX(mX); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).setMenuPosY(mY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).setVisible(true); setOrderOfMenu(this.IN_GAME_DISBAND_UNITS); } public final void rebuildNewGameCiv() { ((List<NewGameCiv>)this.menus.get(this.NEW_GAME)).set(this.NEW_GAME_CIV, new NewGameCiv()); } public final void rebuildMultiGames() { ((List<MultiGames>)this.menus.get(this.MULTIPLAYER)).set(0, new MultiGames()); } public final void rebuildMultiCreateLobby() { ((List<MultiLobbyCreate>)this.menus.get(this.MULTIPLAYER_CREATE_LOBBY)).set(0, new MultiLobbyCreate(false)); } public final void rebuildMultiLobby() { ((List<MultiLobby>)this.menus.get(this.MULTIPLAYER_LOBBY)).set(0, new MultiLobby()); } public final void rebuildNewGameCiv_MultiLobby() { ((List<NewGameCiv>)this.menus.get(this.MULTIPLAYER_LOBBY)).set(this.MULTIPLAYER_LOBBY_CIV, new NewGameCiv()); } public final void rebuildNewGame_Settings() { ((List<NewGame_Settings>)this.menus.get(this.NEW_GAME)).set(this.NEW_GAME_SETTINGS, new NewGame_Settings()); setVisible_NewGame_Settings(true); } public final boolean getVisible_NewGame_Settings() { return ((Menu)((List<Menu>)this.menus.get(this.NEW_GAME)).get(this.NEW_GAME_SETTINGS)).getVisible(); } public final void setVisible_NewGame_Settings(boolean visible) { ((Menu)((List<Menu>)this.menus.get(this.NEW_GAME)).get(this.NEW_GAME_SETTINGS)).setVisible(visible); } public final void rebuild_NewGame_Settings() { ((List<NewGame_Settings>)this.menus.get(this.NEW_GAME)).set(this.NEW_GAME_SETTINGS, new NewGame_Settings()); ((Menu)((List<Menu>)this.menus.get(this.NEW_GAME)).get(this.NEW_GAME_SETTINGS)).setVisible(true); } public final void rebuild_NewGame_Encyclopedia() { ((List<InGame_Encyclopedia>)this.menus.get(this.NEW_GAME)).set(this.NEW_GAME_SETTINGS, new InGame_Encyclopedia()); ((Menu)((List<Menu>)this.menus.get(this.NEW_GAME)).get(this.NEW_GAME_SETTINGS)).setVisible(true); } public final void rebuildInGame_RecruitSameType() { this.inCreateNewArmy = false; ((List<InGame_RecruitSameType>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY, new InGame_RecruitSameType()); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY)).setVisible(true); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false); setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); } public final void getInGame_RecruitSameType_UpdateLanguage() { ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY)).updateLanguage(); } public final void rebuildInGame_RecruitArmy() { this.inCreateNewArmy = false; InGame_RecruitArmy.key = null; ((List<InGame_RecruitArmy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY, new InGame_RecruitArmy()); setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false); } public final void rebuildInGame_RecruitNavy() { this.inCreateNewArmy = false; aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy.key = null; ((java.util.List)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY, new aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy()); setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false); } public final void rebuildInGame_RecruitArmy_NewArmy_Battlefield() { ((List<InGame_RecruitArmy_NewArmy_Battlefield>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD, new InGame_RecruitArmy_NewArmy_Battlefield());
/* 4187 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(true);
/*      */     
/* 4189 */     setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
/* 4190 */     setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY); }
/*      */ 
/*      */   
/*      */   public final void rebuildInGame_Generals() {
/* 4194 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GENERALS)).dispose();
/* 4195 */     ((List<InGame_Generals>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GENERALS, new InGame_Generals());
/*      */     
/* 4197 */     if (getVisibleInGame_CurrentSituation()) {
/* 4198 */       setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Notifications() {
/*      */     try {
/* 4204 */       if (this.IN_GAME >= 0 && this.IN_GAME_NOTIFICATION >= 0) {
/* 4205 */         ((List<InGame_Notifications>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_NOTIFICATION, new InGame_Notifications());
/* 4206 */         ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_NOTIFICATION)).setVisible(true);
/*      */         
/* 4208 */         setOrderOfMenu(this.IN_GAME_NOTIFICATION);
/*      */       } 
/* 4210 */     } catch (Exception ex) {
/* 4211 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Right() {
/* 4216 */     ((List<InGame_Right>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_Right());
/* 4217 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4219 */     rebuildInGame_RightQueue();
/*      */     
/* 4221 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/* 4222 */     setOrderOfMenu(this.IN_GAME_RIGHT_QUEUE);
/*      */   }
/*      */   
/*      */   public final void addRebuildInGame_RightQueue() {
/* 4226 */     Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_RightQueue")
/*      */         {
/*      */           public void update() {
/* 4229 */             Game.menuManager.rebuildInGame_RightQueue();
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightQueue() {
/* 4235 */     ((List<InGame_RightQueue>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT_QUEUE, new InGame_RightQueue());
/* 4236 */     setOrderOfMenu(this.IN_GAME_RIGHT_QUEUE);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightPopulation() {
/* 4240 */     ((List<InGame_RightPopulation>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightPopulation());
/* 4241 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4243 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightGovernment() {
/* 4247 */     ((List<InGame_RightGovernment>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightGovernment());
/* 4248 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4250 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightReligion() {
/* 4254 */     ((List<InGame_RightReligion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightReligion());
/* 4255 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4257 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightWonders() {
/* 4261 */     ((List<InGame_RightWonders>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightWonders());
/* 4262 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4264 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightEconomy() {
/* 4268 */     ((List<InGame_RightEconomy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightEconomy());
/* 4269 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4271 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightInfrastructure() {
/* 4275 */     ((List<InGame_RightInfrastructure>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightInfrastructure());
/* 4276 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4278 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightGoods() {
/* 4282 */     ((List<InGame_RightGoods>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightGoods());
/* 4283 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4285 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightGoodsProvinces() {
/* 4289 */     ((List<InGame_RightGoodsProvinces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightGoodsProvinces());
/* 4290 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4292 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void rebuildInGame_RightProvinceIncome() {
/* 4297 */     ((List<InGame_RightProvinceIncome>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightProvinceIncome());
/* 4298 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4300 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RightTaxEfficiency() {
/* 4304 */     ((List<InGame_RightTaxEfficiency>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_RIGHT, new InGame_RightTaxEfficiency());
/* 4305 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(true);
/*      */     
/* 4307 */     setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Armies(boolean noGeneralsSort, boolean savePos) {
/* 4311 */     if (savePos) {
/* 4312 */       int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).getPosX();
/* 4313 */       int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).getPosY();
/* 4314 */       int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).getMenuPosX();
/* 4315 */       int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).getMenuPosY();
/*      */       
/* 4317 */       ((List<InGame_Armies>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_ARMIES, new InGame_Armies(noGeneralsSort));
/*      */       
/* 4319 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).setPosX(nX);
/* 4320 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).setPosY(nY);
/* 4321 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).setMenuPosX(mX);
/* 4322 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).setMenuPosY(mY);
/*      */       
/* 4324 */       InGame_Armies.lTime = 0L;
/*      */     } else {
/*      */       
/* 4327 */       ((List<InGame_Armies>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_ARMIES, new InGame_Armies(noGeneralsSort));
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Mercenaries() {
/* 4332 */     ((List<InGame_RecruitMercenaries>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_ARMIES, new InGame_RecruitMercenaries());
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Right() {
/* 4336 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Notifications() {
/* 4340 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_NOTIFICATION)).getVisible();
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CivBonuses() {
/* 4344 */     ((List<InGame_CivBonuses>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV_BONUSES, new InGame_CivBonuses());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Court() {
/* 4348 */     ((List<InGame_Court>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtSavePos() {
/* 4352 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4353 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4354 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4355 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4357 */     ((List<InGame_Court>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court());
/*      */     
/* 4359 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4360 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4361 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4362 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */     
/* 4364 */     setVisibleInGame_Court(true);
/* 4365 */     InGame_Court.lTime = 0L;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtOptions() {
/* 4369 */     if (this.IN_GAME >= 0 && this.IN_GAME_COURT_OPTIONS >= 0) {
/* 4370 */       boolean vis1 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS)).getVisible();
/* 4371 */       boolean vis2 = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS2)).getVisible();
/*      */       
/* 4373 */       ((List<InGame_CourtOptions>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT_OPTIONS, new InGame_CourtOptions());
/* 4374 */       ((List<InGame_CourtOptions2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT_OPTIONS2, new InGame_CourtOptions2());
/*      */       
/* 4376 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS)).setVisible(vis1);
/* 4377 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS2)).setVisible(vis2);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void rebuildInGame_ExploitEconomy() {
/* 4383 */     ((List<InGame_Court_ExploitEconomy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_ExploitEconomy());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ExploitEconomy_SavePos() {
/* 4387 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4388 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4389 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4390 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4392 */     ((List<InGame_Court_ExploitEconomy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_ExploitEconomy());
/*      */     
/* 4394 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4395 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4396 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4397 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */     
/* 4399 */     setVisibleInGame_Court(true);
/* 4400 */     InGame_Court.lTime = 0L;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_InvestInEconomy() {
/* 4404 */     ((List<InGame_Court_InvestInEconomy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_InvestInEconomy());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_IncreaseTaxEfficiency() {
/* 4408 */     ((List<InGame_Court_IncreaseTaxEfficiency>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_IncreaseTaxEfficiency());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Government() {
/* 4412 */     ((List<InGame_Court_Government>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Government());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Government_SavePos() {
/* 4416 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4417 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4418 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4419 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4421 */     ((List<InGame_Court_Government>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Government());
/*      */     
/* 4423 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4424 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4425 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4426 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */     
/* 4428 */     setVisibleInGame_Court(true);
/* 4429 */     InGame_Court.lTime = 0L;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_LawsCourt() {
/* 4433 */     ((List<InGame_Court_Law>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Law());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Court_Multi() {
/* 4437 */     ((List<InGame_Court_Multi>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Multi());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtProvinces() {
/* 4441 */     ((List<InGame_Court_Provinces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Provinces());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtWorld_Wars() {
/* 4445 */     ((List<InGame_Court_WorldWars>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldWars());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtStatistics() {
/* 4449 */     ((List<InGame_Court_Stats>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Stats());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtSearch() {
/* 4453 */     ((List<InGame_Court_WorldSearch>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldSearch());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtSearchCivs() {
/* 4457 */     ((List<InGame_Court_WorldCivs>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldCivs());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtMissions() {
/* 4461 */     ((List<InGame_Court_Missions>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Missions());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtGoldenAges() {
/* 4465 */     ((List<InGame_Court_GoldenAges>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_GoldenAges());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtWorld_Alliances() {
/* 4469 */     ((List<InGame_Court_WorldAlliances>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldAlliances());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtWorld_Truces() {
/* 4473 */     ((List<InGame_Court_WorldTruces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldTruces());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtWorld_Defensive() {
/* 4477 */     ((List<InGame_Court_WorldDefensive>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldDefensive());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtWorld_NonAggression() {
/* 4481 */     ((List<InGame_Court_WorldNonAggression>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldNonAggression());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CourtWorld_Vassals() {
/* 4485 */     ((List<InGame_Court_WorldVassals>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_WorldVassals());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_EspionageReportCourt(int iCivID, int iReportEndTurnID) {
/* 4489 */     ((List<InGame_Court_Espionage>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Espionage(iCivID, iReportEndTurnID));
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_IncreaseManpower() {
/* 4493 */     ((List<InGame_Court_IncreaseManpower>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_IncreaseManpower());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_IncreaseGrowthRate() {
/* 4497 */     ((List<InGame_Court_IncreaseGrowthRate>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_IncreaseGrowthRate());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_DevelopInfrastructure() {
/* 4501 */     ((List<InGame_Court_DevelopInfrastructure>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_DevelopInfrastructure());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Core() {
/* 4505 */     ((List<InGame_Court_Core>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Core());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CoreSavePos() {
/* 4509 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4510 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4511 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4512 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4514 */     ((List<InGame_Court_Core>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Core());
/*      */     
/* 4516 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4517 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4518 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4519 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Religion() {
/* 4523 */     ((List<InGame_Court_Religion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Religion());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ReligionSavePos() {
/* 4527 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4528 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4529 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4530 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4532 */     ((List<InGame_Court_Religion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Religion());
/*      */     
/* 4534 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4535 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4536 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4537 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Buildings2() {
/* 4541 */     ((List<InGame_Court_Buildings2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Buildings2());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Buildings2SavePos() {
/* 4545 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4546 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4547 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4548 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4550 */     ((List<InGame_Court_Buildings2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Buildings2());
/*      */     
/* 4552 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4553 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4554 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4555 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void savePosInGame_Buildings2() {
/* 4559 */     InGame_Court_Buildings2.savePos_X = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4560 */     InGame_Court_Buildings2.savePos_Y = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4561 */     InGame_Court_Buildings2.saveMenuPos_X = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4562 */     InGame_Court_Buildings2.saveMenuPos_Y = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Buildings2_Back() {
/* 4566 */     ((List<InGame_Court_Buildings2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Buildings2());
/*      */     
/* 4568 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(InGame_Court_Buildings2.savePos_X);
/* 4569 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(InGame_Court_Buildings2.savePos_Y);
/* 4570 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(InGame_Court_Buildings2.saveMenuPos_X);
/* 4571 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(InGame_Court_Buildings2.saveMenuPos_Y);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Build() {
/* 4575 */     ((List<InGame_Court_Build>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Build());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BuildSavePos() {
/* 4579 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosX();
/* 4580 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getPosY();
/* 4581 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosX();
/* 4582 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getMenuPosY();
/*      */     
/* 4584 */     ((List<InGame_Court_Build>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_COURT, new InGame_Court_Build());
/*      */     
/* 4586 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosX(nX);
/* 4587 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setPosY(nY);
/* 4588 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosX(mX);
/* 4589 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Budget() {
/* 4593 */     ((List<InGame_Budget>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_Budget());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Event(Event event, int eventType, int eventID) {
/* 4597 */     ((List<InGame_Event>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_EVENT, new InGame_Event(event, eventType, eventID));
/* 4598 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_EVENT)).setVisible(true);
/* 4599 */     setOrderOfMenu(this.IN_GAME_EVENT);
/*      */   }
/*      */   
/*      */   public static boolean currentSituationMode = false;
/*      */   
/*      */   public final boolean getVisibleInGame_CurrentSituation_Ranking() {
/* 4605 */     return (((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).getVisible() && !currentSituationMode);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CurrentSituation_Ranking() {
/* 4609 */     ((List<InGame_Ranking>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CURRENT_SITUATION, new InGame_Ranking());
/* 4610 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setVisible(true);
/* 4611 */     setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */     
/* 4613 */     currentSituationMode = false;
/*      */     
/* 4615 */     hideCourtCiv();
/*      */     
/* 4617 */     setVisibleInGame_Buildings(false, false);
/* 4618 */     setVisibleInGame_Wonder(false);
/* 4619 */     setVisibleInGame_Generals(false);
/* 4620 */     setVisibleInGame_ReorganizeUnits(false);
/* 4621 */     setVisibleInGame_DisbandUnits(false);
/* 4622 */     setVisibleInGame_RecruitArmy(false);
/*      */     
/* 4624 */     if (getVisibleInGame_GoodsMarket()) {
/* 4625 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 4628 */     if (getVisibleInGame_TechnologyChoose()) {
/* 4629 */       setVisibleInGame_TechnologyChoose(false);
/*      */     }
/* 4631 */     if (getVisibleDeclareWar()) {
/* 4632 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4634 */     if (getVisible_SpecialAlliance()) {
/* 4635 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4637 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 4638 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4640 */     if (getVisibleInGame_Nukes()) {
/* 4641 */       setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 4644 */     if (getVisibleInGame_Armies()) {
/* 4645 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */     
/* 4648 */     if (getVisibleInGame_War()) {
/* 4649 */       setVisibleInGame_War(false);
/*      */     }
/*      */     
/* 4652 */     if (getVisibleInGame_Peace()) {
/* 4653 */       setVisibleInGame_Peace(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CurrentSituation_Missions() {
/* 4658 */     ((List<InGame_Missions>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CURRENT_SITUATION, new InGame_Missions());
/* 4659 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setVisible(true);
/* 4660 */     setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */     
/* 4662 */     currentSituationMode = true;
/*      */     
/* 4664 */     hideCourtCiv();
/*      */     
/* 4666 */     setVisibleInGame_Buildings(false, false);
/* 4667 */     setVisibleInGame_Wonder(false);
/* 4668 */     setVisibleInGame_Generals(false);
/* 4669 */     setVisibleInGame_ReorganizeUnits(false);
/* 4670 */     setVisibleInGame_DisbandUnits(false);
/* 4671 */     setVisibleInGame_RecruitArmy(false);
/*      */     
/* 4673 */     if (getVisibleInGame_GoodsMarket()) {
/* 4674 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 4677 */     if (getVisibleInGame_TechnologyChoose()) {
/* 4678 */       setVisibleInGame_TechnologyChoose(false);
/*      */     }
/* 4680 */     if (getVisibleDeclareWar()) {
/* 4681 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4683 */     if (getVisible_SpecialAlliance()) {
/* 4684 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4686 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 4687 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4689 */     if (getVisibleInGame_Nukes()) {
/* 4690 */       setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 4693 */     if (getVisibleInGame_Armies()) {
/* 4694 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ReleaseAVassal() {
/* 4699 */     ((List<InGame_ReleaseAVassal>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CURRENT_SITUATION, new InGame_ReleaseAVassal());
/* 4700 */     setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */     
/* 4702 */     currentSituationMode = false;
/*      */     
/* 4704 */     rebuildInGame_CurrentSituation_HideMenus();
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ReleaseAVassal_SavePos() {
/* 4708 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).getPosX();
/* 4709 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).getPosY();
/* 4710 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).getMenuPosX();
/* 4711 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).getMenuPosY();
/*      */ 
/*      */     
/* 4714 */     ((List<InGame_ReleaseAVassal>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CURRENT_SITUATION, new InGame_ReleaseAVassal());
/* 4715 */     setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */     
/* 4717 */     currentSituationMode = false;
/*      */ 
/*      */     
/* 4720 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setPosX(nX);
/* 4721 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setPosY(nY);
/* 4722 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setMenuPosX(mX);
/* 4723 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CurrentSituation() {
/* 4727 */     ((List<InGame_CurrentSituation>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CURRENT_SITUATION, new InGame_CurrentSituation());
/* 4728 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setVisible(true);
/* 4729 */     setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */     
/* 4731 */     currentSituationMode = true;
/*      */     
/* 4733 */     rebuildInGame_CurrentSituation_HideMenus();
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CurrentSituation_HideMenus() {
/* 4737 */     hideCourtCiv();
/*      */     
/* 4739 */     setVisibleInGame_Buildings(false, false);
/* 4740 */     setVisibleInGame_Wonder(false);
/* 4741 */     setVisibleInGame_Generals(false);
/* 4742 */     setVisibleInGame_ReorganizeUnits(false);
/* 4743 */     setVisibleInGame_DisbandUnits(false);
/* 4744 */     setVisibleInGame_RecruitArmy(false);
/*      */     
/* 4746 */     if (getVisibleInGame_GoodsMarket()) {
/* 4747 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 4750 */     if (getVisibleInGame_TechnologyChoose()) {
/* 4751 */       setVisibleInGame_TechnologyChoose(false);
/*      */     }
/* 4753 */     if (getVisibleDeclareWar()) {
/* 4754 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4756 */     if (getVisible_SpecialAlliance()) {
/* 4757 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4759 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 4760 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 4762 */     if (getVisibleInGame_Nukes()) {
/* 4763 */       setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 4766 */     if (getVisibleInGame_Armies()) {
/* 4767 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CurrentSituation_Wonders() {
/* 4772 */     ((List<InGame_Wonders>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CURRENT_SITUATION, new InGame_Wonders());
/* 4773 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setVisible(true);
/* 4774 */     setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetIncomeTaxation() {
/* 4778 */     ((List<InGame_BudgetIncomeTaxation>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetIncomeTaxation());
/* 4779 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetIncomeProvinces() {
/* 4783 */     ((List<InGame_BudgetIncomeProvinces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetIncomeProvinces());
/* 4784 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetBalanceProvinces() {
/* 4788 */     ((List<InGame_BudgetBalanceProvinces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetBalanceProvinces());
/* 4789 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetIncomeEconomy() {
/* 4793 */     ((List<InGame_BudgetIncomeEconomy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetIncomeEconomy());
/* 4794 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetExpensesMaintenance() {
/* 4798 */     ((List<InGame_BudgetExpensesMaintenance>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetExpensesMaintenance());
/* 4799 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetExpensesBuildingsMaintenance() {
/* 4803 */     ((List<InGame_BudgetExpensesBuildingsMaintenance>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetExpensesBuildingsMaintenance());
/* 4804 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetIncomeProduction() {
/* 4808 */     ((List<InGame_BudgetIncomeProduction>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetIncomeProduction());
/* 4809 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BudgetIncomeBuildings() {
/* 4813 */     ((List<InGame_BudgetIncomeBuildings>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUDGET, new InGame_BudgetIncomeBuildings());
/* 4814 */     setVisibleInGame_Budget(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_SavePos() {
/* 4818 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4819 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */     
/* 4822 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).getPosX();
/* 4823 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).getPosY();
/* 4824 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).getMenuPosX();
/* 4825 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).getMenuPosY();
/*      */ 
/*      */     
/* 4828 */     ((List<InGame_Civ>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ());
/*      */     
/* 4830 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setVisible(true);
/*      */     
/* 4832 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setPosX(nX);
/* 4833 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setPosY(nY);
/* 4834 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setMenuPosX(mX);
/* 4835 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setMenuPosY(mY);
/*      */     
/* 4837 */     InGame_Civ.enabledByScaleOut = false;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ() {
/* 4841 */     rebuildInGame_Civ(false);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ(boolean rebuildMode) {
/* 4845 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4846 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */     
/* 4849 */     if (!rebuildMode && 
/* 4850 */       Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 4851 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */     }
/*      */ 
/*      */     
/* 4855 */     ((List<InGame_Civ>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ());
/* 4856 */     injectLeagueVassalOilButtons((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV));
/*      */     
/* 4857 */     if (rebuildMode) {
/* 4858 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setVisible(true);
/*      */     } else {
/*      */       
/* 4861 */       setVisibleInGame_Civ(true);
/* 4862 */       InGame_Civ.actionOnOpen();
/*      */     } 
/*      */     
/* 4865 */     InGame_Civ.enabledByScaleOut = false;
/*      */   }
/*      */   
/*      */   private void injectLeagueVassalOilButtons(Menu menu) {
/*      */     try {
/* 4869 */       final int lordCivID = Game.player.iCivID;
/* 4870 */       final int vassalCivID = InGame_Civ.iActiveCivID;
/* 4871 */       if (menu == null || lordCivID <= 0 || vassalCivID <= 0 || Game.getCiv(vassalCivID).getPuppetOfCivID() != lordCivID) {
/*      */         return;
/*      */       }
/* 4874 */       List<MenuElement> menuElements = getMutableMenuElements(menu);
/* 4875 */       if (menuElements == null || menuElements.isEmpty()) {
/*      */         return;
/*      */       }
/* 4878 */       int buttonY = 0;
/* 4879 */       for (int i = 0; i < menuElements.size(); i++) {
/* 4880 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight());
/*      */       }
/* 4882 */       final int iconID = aoc.kingdoms.lukasz.league.LeagueAssets.getOilBarImage();
/* 4883 */       int buttonX = CFG.PADDING * 2;
/* 4884 */       int buttonW = menu.getWidth() - CFG.PADDING * 4;
/* 4885 */       int buttonH = CFG.BUTTON_HEIGHT3;
/* 4886 */       int maxIconWidth = aoc.kingdoms.lukasz.textures.ImageManager.getImage(iconID).getWidth();
/* 4887 */       buttonY += CFG.PADDING;
/* 4888 */       menuElements.add(new aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click("Vasala Petrol Binasi Insaa Et", iconID, buttonX, buttonY, buttonW, buttonH, maxIconWidth, 0, true)
/*      */           {
/*      */             public void actionElement() {
/* 4891 */               aoc.kingdoms.lukasz.league.oil.LeagueOilManager.buildOilBuildingForVassal(lordCivID, vassalCivID);
/*      */             }
/*      */           });
/* 4894 */       buttonY += buttonH + CFG.PADDING;
/* 4895 */       menuElements.add(new aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click("", iconID, buttonX, buttonY, buttonW, buttonH, maxIconWidth, 0, true)
/*      */           {
/*      */             public String getTextToDraw() {
/* 4898 */               setText("Vasalin Petrolunu Cek: " + (aoc.kingdoms.lukasz.league.oil.LeagueOilManager.isOilSiphonActive(lordCivID, vassalCivID) ? "ON" : "OFF"));
/* 4899 */               return super.getTextToDraw();
/*      */             }
/*      */             
/*      */             public void actionElement() {
/* 4903 */               if (!aoc.kingdoms.lukasz.league.oil.LeagueOilManager.requestToggleOilSiphon(lordCivID, vassalCivID)) {
/*      */                 return;
/*      */               }
/* 4906 */               boolean active = aoc.kingdoms.lukasz.league.oil.LeagueOilManager.isOilSiphonActive(lordCivID, vassalCivID);
/* 4907 */               Game.menuManager.addToastPositive("Petrol Hatti: ", active ? "ON" : "OFF", aoc.kingdoms.lukasz.league.LeagueAssets.getOilBarImage());
/*      */             }
/*      */           });
/* 4910 */       setMenuElementsSize(menu, menuElements.size());
/* 4911 */       menu.setHeight(Math.max(menu.getHeight(), buttonY + buttonH + CFG.PADDING * 2));
/* 4912 */       menu.updateScrollable();
/*      */     } catch (Exception ex) {
/* 4914 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private List<MenuElement> getMutableMenuElements(Menu menu) {
/*      */     try {
/* 4919 */       java.lang.reflect.Field field = Menu.class.getDeclaredField("menuElements");
/* 4920 */       field.setAccessible(true);
/* 4921 */       return (List<MenuElement>)field.get(menu);
/*      */     } catch (Exception ex) {
/* 4923 */       CFG.exceptionStack(ex);
/* 4924 */       return null;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void setMenuElementsSize(Menu menu, int size) {
/*      */     try {
/* 4930 */       java.lang.reflect.Field field = Menu.class.getDeclaredField("iMenuElementsSize");
/* 4931 */       field.setAccessible(true);
/* 4932 */       field.setInt(menu, size);
/*      */     } catch (Exception ex) {
/* 4934 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Government() {
/* 4869 */     ((List<InGame_Civ_Government>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_Government());
/* 4870 */     setVisibleInGame_Civ(true);
/*      */     
/* 4872 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4874 */     if (getVisibleInGame_CivBonuses()) {
/* 4875 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Religion() {
/* 4880 */     ((List<InGame_Civ_Religion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_Religion());
/* 4881 */     setVisibleInGame_Civ(true);
/*      */     
/* 4883 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4885 */     if (getVisibleInGame_CivBonuses()) {
/* 4886 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_MilitaryAcademy() {
/* 4891 */     ((List<InGame_Civ_MilitaryAcademy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_MilitaryAcademy());
/* 4892 */     setVisibleInGame_Civ(true);
/*      */     
/* 4894 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4896 */     if (getVisibleInGame_CivBonuses()) {
/* 4897 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_CapitalCity() {
/* 4902 */     ((List<InGame_Civ_CapitalCity>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_CapitalCity());
/* 4903 */     setVisibleInGame_Civ(true);
/*      */     
/* 4905 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4907 */     if (getVisibleInGame_CivBonuses()) {
/* 4908 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Regiments() {
/* 4913 */     ((List<InGame_Civ_ArmiesRegiments>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_ArmiesRegiments());
/* 4914 */     setVisibleInGame_Civ(true);
/*      */     
/* 4916 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4918 */     if (getVisibleInGame_CivBonuses()) {
/* 4919 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_AggressiveExpansion() {
/* 4924 */     ((List<InGame_Civ_AggressiveExpansion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_AggressiveExpansion());
/* 4925 */     setVisibleInGame_Civ(true);
/*      */     
/* 4927 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4929 */     if (getVisibleInGame_CivBonuses()) {
/* 4930 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildMainMenu_Stats() {
/* 4935 */     ((List<MainMenu_Stats>)this.menus.get(this.MAINMENU_STATS)).set(0, new MainMenu_Stats());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Population() {
/* 4939 */     ((List<InGame_Civ_Population>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_Population());
/* 4940 */     setVisibleInGame_Civ(true);
/*      */     
/* 4942 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4944 */     if (getVisibleInGame_CivBonuses()) {
/* 4945 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_List() {
/* 4950 */     ((List<InGame_Civ_List>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_List());
/* 4951 */     setVisibleInGame_Civ(true);
/*      */     
/* 4953 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4955 */     if (getVisibleInGame_CivBonuses()) {
/* 4956 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Provinces() {
/* 4961 */     ((List<InGame_Civ_Provinces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_Provinces());
/* 4962 */     setVisibleInGame_Civ(true);
/*      */     
/* 4964 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4966 */     if (getVisibleInGame_CivBonuses()) {
/* 4967 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CivRank() {
/* 4972 */     ((List<InGame_CivRank>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_CivRank());
/* 4973 */     setVisibleInGame_Civ(true);
/*      */     
/* 4975 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4977 */     if (getVisibleInGame_CivBonuses()) {
/* 4978 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_UnlockedTechnologies() {
/* 4983 */     ((List<InGame_Civ_UnlockedTechnologies>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_UnlockedTechnologies());
/* 4984 */     setVisibleInGame_Civ(true);
/*      */     
/* 4986 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4988 */     if (getVisibleInGame_CivBonuses()) {
/* 4989 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_UnlockedAdvantages_2() {
/* 4994 */     ((List<InGame_CivilizationAdvantages2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_CivilizationAdvantages2());
/* 4995 */     setVisibleInGame_Civ(true);
/*      */     
/* 4997 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 4999 */     if (getVisibleInGame_CivBonuses()) {
/* 5000 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_UnlockedAdvantages() {
/* 5005 */     ((List<InGame_CivilizationAdvantages>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_CivilizationAdvantages(InGame_Civ.iActiveCivID));
/* 5006 */     setVisibleInGame_Civ(true);
/*      */     
/* 5008 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 5010 */     if (getVisibleInGame_CivBonuses()) {
/* 5011 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Economy() {
/* 5016 */     ((List<InGame_Civ_Economy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_Economy());
/* 5017 */     setVisibleInGame_Civ(true);
/*      */     
/* 5019 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 5021 */     if (getVisibleInGame_CivBonuses()) {
/* 5022 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Civ_Compare() {
/* 5027 */     ((List<InGame_Civ_Compare>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CIV, new InGame_Civ_Compare());
/* 5028 */     setVisibleInGame_Civ(true);
/*      */     
/* 5030 */     InGame_Civ.enabledByScaleOut = false;
/*      */     
/* 5032 */     if (getVisibleInGame_CivBonuses()) {
/* 5033 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ProvinceBonuses() {
/* 5038 */     ((List<InGame_ProvinceBonuses>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_PROVINCE_BONUSES, new InGame_ProvinceBonuses());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_GeneralRecruit() {
/* 5042 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GENERAL_RECRUIT)).dispose();
/* 5043 */     ((List<InGame_GeneralRecruit>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GENERAL_RECRUIT, new InGame_GeneralRecruit());
/* 5044 */     setVisibleInGame_GeneralRecruit(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_TakeLoan() {
/* 5048 */     ((List<InGame_Loan>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_TAKE_LOAN, new InGame_Loan());
/* 5049 */     setVisibleInGame_TakeLoan(true);
/*      */   }
/*      */   
/*      */   public final void rebuildEditor() {
/* 5053 */     ((List<Editor>)this.menus.get(this.EDITOR)).set(0, new Editor());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_SaveGame() {
/* 5057 */     ((List<InGame_SaveGame>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_SAVE_GAME, new InGame_SaveGame(true));
/* 5058 */     setOrderOfMenu(this.IN_GAME_SAVE_GAME);
/*      */   }
/*      */   
/*      */   public final void rebuildScenario_Calendar() {
/* 5062 */     ((List<Scenario_Calendar>)this.menus.get(this.SCENARIO_SETTINGS)).set(this.SCENARIO_CALENDAR, new Scenario_Calendar(true));
/* 5063 */     setOrderOfMenu(this.SCENARIO_CALENDAR);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_TakeLoanRepay() {
/* 5067 */     ((List<InGame_LoanRepay>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_TAKE_LOAN_REPAY, new InGame_LoanRepay());
/* 5068 */     setVisibleInGame_TakeLoanRepay(true);
/*      */   }
/*      */   
/* 5071 */   public static int IN_GAME_POP_UP_MENU_ID = 0;
/*      */   
/*      */   public final void rebuildInGame_Battlefield() {
/* 5074 */     ((List<InGame_Battlefield>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Battlefield());
/* 5075 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5076 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5078 */     IN_GAME_POP_UP_MENU_ID = 51;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ChangeReligion2() {
/* 5082 */     ((List<InGame_ChangeReligion2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_ChangeReligion2());
/* 5083 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5084 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5086 */     IN_GAME_POP_UP_MENU_ID = 50;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ChangeReligion() {
/* 5090 */     ((List<InGame_ChangeReligion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_ChangeReligion());
/* 5091 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5092 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5094 */     IN_GAME_POP_UP_MENU_ID = 49;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Intervene(int iCivID, int iCivID2) {
/* 5098 */     ((List<InGame_Intervene>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Intervene(iCivID, iCivID2));
/* 5099 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5100 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5102 */     IN_GAME_POP_UP_MENU_ID = 48;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_AllianceList() {
/* 5106 */     ((List<InGame_AllianceList>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_AllianceList());
/* 5107 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5108 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5110 */     IN_GAME_POP_UP_MENU_ID = 47;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_AllianceList_SavePos() {
/* 5114 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosX();
/* 5115 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosY();
/* 5116 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosX();
/* 5117 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosY();
/*      */     
/* 5119 */     ((List<InGame_AllianceList>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_AllianceList());
/* 5120 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5121 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5123 */     IN_GAME_POP_UP_MENU_ID = 47;
/*      */     
/* 5125 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosX(nX);
/* 5126 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosY(nY);
/* 5127 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosX(mX);
/* 5128 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageCallToWar(PMessage key) {
/* 5132 */     ((List<InGame_MessageCallToWar>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageCallToWar(key));
/* 5133 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5135 */     IN_GAME_POP_UP_MENU_ID = 46;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Revolutions() {
/* 5139 */     ((List<InGame_Revolutions>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Revolutions());
/* 5140 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5141 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5143 */     IN_GAME_POP_UP_MENU_ID = 45;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Revolutions_SavePos() {
/* 5147 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosX();
/* 5148 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosY();
/* 5149 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosX();
/* 5150 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosY();
/*      */     
/* 5152 */     ((List<InGame_Revolutions>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Revolutions());
/* 5153 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5154 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5156 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosX(nX);
/* 5157 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosY(nY);
/* 5158 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosX(mX);
/* 5159 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosY(mY);
/*      */     
/* 5161 */     InGame_Revolutions.lTime = 0L;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ShareTechnology(int iCivID) {
/* 5165 */     ((List<InGame_ShareTechnology>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_ShareTechnology(iCivID));
/* 5166 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5167 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5169 */     IN_GAME_POP_UP_MENU_ID = 44;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_LiberateCivilization(int iCivID) {
/* 5173 */     ((List<InGame_LiberateCivilization>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_LiberateCivilization(iCivID));
/* 5174 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5175 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5177 */     IN_GAME_POP_UP_MENU_ID = 43;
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
/*      */   public final boolean getVisibleSellProvince() {
/* 5189 */     return (getVisibleInGame_PopUp() && IN_GAME_POP_UP_MENU_ID == 41);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Rivals_End() {
/* 5193 */     ((List<InGame_Rivals_End>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Rivals_End());
/* 5194 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5195 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5197 */     IN_GAME_POP_UP_MENU_ID = 40;
/*      */   }
/*      */   
/*      */   public final boolean getVisibleFormCiv() {
/* 5201 */     return (getVisibleInGame_PopUp() && IN_GAME_POP_UP_MENU_ID == IN_GAME_POP_UP_MENU_FORM_CIV);
/*      */   }
/*      */   
/* 5204 */   public static int IN_GAME_POP_UP_MENU_FORM_CIV = 39;
/*      */   
/*      */   public final void rebuildInGame_FormCiv(int playerCivID) {
/* 5207 */     ((List<InGame_FormCiv>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_FormCiv(playerCivID));
/* 5208 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5209 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5211 */     IN_GAME_POP_UP_MENU_ID = IN_GAME_POP_UP_MENU_FORM_CIV;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RivalsList() {
/* 5215 */     ((List<InGame_RivalsList>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_RivalsList());
/* 5216 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5217 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5219 */     IN_GAME_POP_UP_MENU_ID = 38;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_RivalsList_SavePos() {
/* 5223 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosX();
/* 5224 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosY();
/* 5225 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosX();
/* 5226 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosY();
/*      */     
/* 5228 */     ((List<InGame_RivalsList>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_RivalsList());
/* 5229 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5230 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5232 */     IN_GAME_POP_UP_MENU_ID = 38;
/*      */     
/* 5234 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosX(nX);
/* 5235 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosY(nY);
/* 5236 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosX(mX);
/* 5237 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CallAllies(int iCivID) {
/* 5241 */     ((List<InGame_CallAllies>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_CallAllies(iCivID));
/* 5242 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5243 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5245 */     IN_GAME_POP_UP_MENU_ID = 37;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_AllianceSpecialReform(int allianceID, int reformID) {
/* 5249 */     ((List<InGame_AllianceSpecialReformHRE>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_AllianceSpecialReformHRE(allianceID, reformID));
/* 5250 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5251 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5253 */     IN_GAME_POP_UP_MENU_ID = 36;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_AllianceSpecial_SavePos(int allianceID) {
/* 5257 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosX();
/* 5258 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getPosY();
/* 5259 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosX();
/* 5260 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getMenuPosY();
/*      */     
/* 5262 */     ((List<InGame_AllianceSpecial>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_AllianceSpecial(allianceID));
/* 5263 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/*      */     
/* 5265 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosX(nX);
/* 5266 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setPosY(nY);
/* 5267 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosX(mX);
/* 5268 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setMenuPosY(mY);
/*      */     
/* 5270 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5272 */     IN_GAME_POP_UP_MENU_ID = 35;
/*      */   }
/*      */   
/*      */   public final boolean getVisible_SpecialAlliance() {
/* 5276 */     return (getVisibleInGame_PopUp() && (IN_GAME_POP_UP_MENU_ID == 35 || IN_GAME_POP_UP_MENU_ID == 36));
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_AllianceSpecial(int nAllianceID) {
/* 5280 */     ((List<InGame_AllianceSpecial>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_AllianceSpecial(nAllianceID));
/* 5281 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5283 */     IN_GAME_POP_UP_MENU_ID = 35;
/*      */     
/* 5285 */     if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_SPECIAL_ALLIANCE_VIEW) {
/* 5286 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_SPECIAL_ALLIANCE_VIEW);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageInsult(String key) {
/* 5291 */     ((List<InGame_MessageInsult>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageInsult(key));
/* 5292 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5294 */     IN_GAME_POP_UP_MENU_ID = 34;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageGuarantee(String key) {
/* 5298 */     ((List<InGame_MessageGuarantee>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageGuarantee(key));
/* 5299 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5301 */     IN_GAME_POP_UP_MENU_ID = 33;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageDemandsMilitaryAccess(String key) {
/* 5305 */     ((List<InGame_MessageDemandsMilitaryAccess>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageDemandsMilitaryAccess(key));
/* 5306 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5308 */     IN_GAME_POP_UP_MENU_ID = 32;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageNonAggressionPact(String key) {
/* 5312 */     ((List<InGame_MessageNonAggressionPact>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageNonAggressionPact(key));
/* 5313 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5315 */     IN_GAME_POP_UP_MENU_ID = 31;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageDefensivePact(String key) {
/* 5319 */     ((List<InGame_MessageDefensivePact>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageDefensivePact(key));
/* 5320 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5322 */     IN_GAME_POP_UP_MENU_ID = 30;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageAlliance(String key) {
/* 5326 */     ((List<InGame_MessageAlliance>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageAlliance(key));
/* 5327 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5329 */     IN_GAME_POP_UP_MENU_ID = 29;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessageGift(String key) {
/* 5333 */     ((List<InGame_MessageGift>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MessageGift(key));
/* 5334 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5336 */     IN_GAME_POP_UP_MENU_ID = 28;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_SendSpy(int iCivID) {
/* 5340 */     ((List<InGame_SendSpy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_SendSpy(iCivID));
/* 5341 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5342 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5344 */     IN_GAME_POP_UP_MENU_ID = 27;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BattleTactics() {
/* 5348 */     ((List<InGame_BattleTactics>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_BattleTactics());
/* 5349 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5350 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5352 */     IN_GAME_POP_UP_MENU_ID = 26;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Rivals() {
/* 5356 */     ((List<InGame_Rivals>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Rivals());
/* 5357 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5358 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5360 */     IN_GAME_POP_UP_MENU_ID = 25;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_LawReform(int lawID, int lawID2) {
/* 5364 */     ((List<InGame_LawReform>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_LawReform(lawID, lawID2));
/* 5365 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5366 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5368 */     IN_GAME_POP_UP_MENU_ID = 24;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Laws(int lawID) {
/* 5372 */     ((List<InGame_Laws>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Laws(lawID));
/* 5373 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5374 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5376 */     IN_GAME_POP_UP_MENU_ID = 23;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_SendGift(int iCivID) {
/* 5380 */     ((List<InGame_SendGift>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_SendGift(iCivID));
/* 5381 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5382 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5384 */     IN_GAME_POP_UP_MENU_ID = 22;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Guarantee(int iCivID) {
/* 5388 */     ((List<InGame_Guarantee>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Guarantee(iCivID));
/* 5389 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5390 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5392 */     IN_GAME_POP_UP_MENU_ID = 21;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_OfferMilitaryAccess(int iCivID) {
/* 5396 */     ((List<InGame_OfferMilitaryAccess>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_OfferMilitaryAccess(iCivID));
/* 5397 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5398 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5400 */     IN_GAME_POP_UP_MENU_ID = 20;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_DemandMilitaryAccess(int iCivID) {
/* 5404 */     ((List<InGame_DemandMilitaryAccess>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_DemandMilitaryAccess(iCivID));
/* 5405 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5406 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5408 */     IN_GAME_POP_UP_MENU_ID = 19;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Alliance(int iCivID) {
/* 5412 */     ((List<InGame_Alliance>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Alliance(iCivID));
/* 5413 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5414 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5416 */     IN_GAME_POP_UP_MENU_ID = 18;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_NonAggression(int iCivID) {
/* 5420 */     ((List<InGame_NonAggression>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_NonAggression(iCivID));
/* 5421 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5422 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5424 */     IN_GAME_POP_UP_MENU_ID = 17;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_DefensivePact(int iCivID) {
/* 5428 */     ((List<InGame_DefensivePact>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_DefensivePact(iCivID));
/* 5429 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5430 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5432 */     IN_GAME_POP_UP_MENU_ID = 16;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Encyclopedia() {
/* 5436 */     ((List<InGame_Encyclopedia>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Encyclopedia());
/* 5437 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5438 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5440 */     IN_GAME_POP_UP_MENU_ID = 15;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BattleReport(String key) {
/* 5444 */     int reportID = Game.player.getBattleReportID(key);
/*      */     
/* 5446 */     if (reportID >= 0) {
/* 5447 */       ((List<InGame_BattleReport>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_BattleReport(reportID));
/* 5448 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5449 */       setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */       
/* 5451 */       IN_GAME_POP_UP_MENU_ID = 14;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_SendInsult(int iCivID) {
/* 5456 */     ((List<InGame_SendInsult>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_SendInsult(iCivID));
/* 5457 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5458 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5460 */     IN_GAME_POP_UP_MENU_ID = 13;
/*      */   }
/*      */   
/*      */   public final boolean getVisibleRevolutions() {
/* 5464 */     return (getVisibleInGame_PopUp() && IN_GAME_POP_UP_MENU_ID == 45);
/*      */   }
/*      */   
/*      */   public final boolean getVisibleDeclareWar() {
/* 5468 */     return (getVisibleInGame_PopUp() && IN_GAME_POP_UP_MENU_ID == IN_GAME_POP_UP_MENU_ID_DECLARE_WAR);
/*      */   }
/*      */   
/* 5471 */   public static int IN_GAME_POP_UP_MENU_ID_DECLARE_WAR = 12;
/*      */   
/*      */   public final void rebuildInGame_DeclareWar(int iCivID) {
/* 5474 */     ((List<InGame_DeclareWar>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_DeclareWar(iCivID));
/* 5475 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5476 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5478 */     IN_GAME_POP_UP_MENU_ID = IN_GAME_POP_UP_MENU_ID_DECLARE_WAR;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ChangeIdeology2() {
/* 5482 */     ((List<InGame_ChangeIdeology2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_ChangeIdeology2());
/* 5483 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5484 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5486 */     IN_GAME_POP_UP_MENU_ID = 11;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ChangeIdeology() {
/* 5490 */     ((List<InGame_ChangeIdeology>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_ChangeIdeology());
/* 5491 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5492 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5494 */     IN_GAME_POP_UP_MENU_ID = 10;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Audio() {
/* 5498 */     ((List<InGame_Audio>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Audio());
/* 5499 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5500 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5502 */     IN_GAME_POP_UP_MENU_ID = 9;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_UpgradeCapital() {
/* 5506 */     ((List<InGame_UpgradeCapital>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_UpgradeCapital());
/* 5507 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5508 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5510 */     IN_GAME_POP_UP_MENU_ID = 8;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MoveCapital_PopUp() {
/* 5514 */     ((List<InGame_MoveCapital_PopUp>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_MoveCapital_PopUp());
/* 5515 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5516 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5518 */     IN_GAME_POP_UP_MENU_ID = 7;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BuildAtomicBomb() {
/* 5522 */     ((List<InGame_BuildAtomicBomb>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_BuildAtomicBomb());
/* 5523 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5524 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5526 */     IN_GAME_POP_UP_MENU_ID = 6;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_UpgradeNuclearReactor() {
/* 5530 */     ((List<InGame_UpgradeNuclearReactor>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_UpgradeNuclearReactor());
/* 5531 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5532 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5534 */     IN_GAME_POP_UP_MENU_ID = 5;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_UpgradeSupremeCourt() {
/* 5538 */     ((List<InGame_UpgradeSupremeCourt>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_UpgradeSupremeCourt());
/* 5539 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5540 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5542 */     IN_GAME_POP_UP_MENU_ID = 4;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_UpgradeMilitaryAcademyForGenerals() {
/* 5546 */     ((List<InGame_UpgradeMilitaryAcademyForGenerals>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_UpgradeMilitaryAcademyForGenerals());
/* 5547 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5548 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5550 */     IN_GAME_POP_UP_MENU_ID = 3;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_UpgradeMilitaryAcademy() {
/* 5554 */     ((List<InGame_UpgradeMilitaryAcademy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_UpgradeMilitaryAcademy());
/* 5555 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5556 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5558 */     IN_GAME_POP_UP_MENU_ID = 2;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Destroy() {
/* 5562 */     ((List<InGame_Destroy>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_Destroy());
/* 5563 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5564 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5566 */     IN_GAME_POP_UP_MENU_ID = 1;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ConvertReligion() {
/* 5570 */     ((List<InGame_ConvertReligion>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_ConvertReligion());
/* 5571 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/* 5572 */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     
/* 5574 */     IN_GAME_POP_UP_MENU_ID = 0;
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CustomizeArmy() {
/* 5578 */     ((List<InGame_ArmyCustomize>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_ADVISOR_RECRUIT, new InGame_ArmyCustomize());
/* 5579 */     setVisibleInGame_AdvisorRecruit(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_AdvisorRecruit() {
/* 5583 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ADVISOR_RECRUIT)).dispose();
/* 5584 */     ((List<InGame_AdvisorRecruit>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_ADVISOR_RECRUIT, new InGame_AdvisorRecruit());
/* 5585 */     setVisibleInGame_AdvisorRecruit(true);
/*      */   }
/*      */   
/*      */   public final void setOrderOfMenu_TechnologyTree() {
/* 5589 */     setOrderOfMenu(this.IN_GAME_TECHNOLOGY_TREE_EMPTY);
/* 5590 */     setOrderOfMenu(this.IN_GAME_TECHNOLOGY_TREE);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_TechnologyTree(boolean savePos, boolean updateOrder) {
/* 5594 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getPosX();
/* 5595 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getPosY();
/* 5596 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getMenuPosX();
/* 5597 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getMenuPosY();
/*      */     
/* 5599 */     ((List<InGame_TechnologyTree>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_TECHNOLOGY_TREE, new InGame_TechnologyTree());
/* 5600 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setVisible(true);
/* 5601 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE_EMPTY)).setVisible(true);
/*      */     
/* 5603 */     if (savePos) {
/* 5604 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setPosX(nX);
/* 5605 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setPosY(nY);
/* 5606 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setMenuPosX(mX);
/* 5607 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setMenuPosY(mY);
/*      */     } 
/*      */     
/* 5610 */     if (updateOrder) {
/* 5611 */       setOrderOfMenu_TechnologyTree();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MissionTree(boolean savePos, boolean updateOrder) {
/* 5616 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getPosX();
/* 5617 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getPosY();
/* 5618 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getMenuPosX();
/* 5619 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getMenuPosY();
/*      */     
/* 5621 */     ((List<InGame_MissionTree>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_TECHNOLOGY_TREE, new InGame_MissionTree());
/* 5622 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setVisible(true);
/* 5623 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE_EMPTY)).setVisible(true);
/*      */     
/* 5625 */     if (savePos) {
/* 5626 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setPosX(nX);
/* 5627 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setPosY(nY);
/* 5628 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setMenuPosX(mX);
/* 5629 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setMenuPosY(mY);
/*      */     } 
/*      */     
/* 5632 */     if (updateOrder) {
/* 5633 */       setOrderOfMenu_TechnologyTree();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setOrderOfMenu_BattleFull() {
/* 5638 */     setOrderOfMenu(this.IN_GAME_BATTLE_FULL_EMPTY);
/* 5639 */     setOrderOfMenu(this.IN_GAME_BATTLE_FULL);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_BattleFull() {
/* 5643 */     ((List<InGame_Battle_Full>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BATTLE_FULL, new InGame_Battle_Full());
/* 5644 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_FULL)).setVisible(true);
/* 5645 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_FULL_EMPTY)).setVisible(true);
/*      */     
/* 5647 */     setOrderOfMenu_BattleFull();
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_TechnologyChoose(boolean savePos, boolean updateOrder) {
/* 5651 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getPosX();
/* 5652 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getPosY();
/* 5653 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getMenuPosX();
/* 5654 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getMenuPosY();
/*      */     
/* 5656 */     ((List<InGame_TechnologyChoose>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_TechnologyChoose());
/* 5657 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5659 */     if (updateOrder) {
/* 5660 */       rebuildInGame_TechnologyChoose_HideMenus();
/*      */     }
/*      */     
/* 5663 */     if (savePos) {
/* 5664 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setPosX(nX);
/* 5665 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setPosY(nY);
/* 5666 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setMenuPosX(mX);
/* 5667 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setMenuPosY(mY);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_TechnologyChoose_HideMenus() {
/* 5672 */     hideCourtCiv();
/*      */     
/* 5674 */     setVisibleInGame_Buildings(false, false);
/* 5675 */     setVisibleInGame_Wonder(false);
/* 5676 */     setVisibleInGame_Generals(false);
/* 5677 */     setVisibleInGame_GeneralRecruit(false);
/* 5678 */     if (getVisibleInGame_ProvinceArmy()) {
/* 5679 */       setVisibleInGame_ProvinceArmy(false);
/*      */     }
/* 5681 */     if (getVisibleInGame_Battle()) {
/* 5682 */       setVisibleInGame_Battle(false);
/*      */     }
/* 5684 */     if (getVisibleInGame_Siege()) {
/* 5685 */       setVisibleInGame_Siege(false);
/*      */     }
/* 5687 */     if (getVisibleInGame_War()) {
/* 5688 */       setVisibleInGame_War(false);
/*      */     }
/* 5690 */     if (getVisibleInGame_Peace()) {
/* 5691 */       setVisibleInGame_Peace(false);
/*      */     }
/* 5693 */     setVisibleInGame_ReorganizeUnits(false);
/* 5694 */     setVisibleInGame_DisbandUnits(false);
/* 5695 */     setVisibleInGame_RecruitArmy(false);
/*      */     
/* 5697 */     if (getVisibleInGame_GoodsMarket()) {
/* 5698 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 5701 */     if (getVisibleDeclareWar()) {
/* 5702 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 5704 */     if (getVisible_SpecialAlliance()) {
/* 5705 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 5707 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 5708 */       setVisibleInGame_PopUp(false);
/*      */     }
/*      */     
/* 5711 */     if (getVisibleInGame_Nukes()) {
/* 5712 */       setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 5715 */     if (getVisibleInGame_CurrentSituation()) {
/* 5716 */       setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */     
/* 5719 */     if (getVisibleInGame_Armies()) {
/* 5720 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */     
/* 5723 */     setVisibleInGame_ProvinceInfo(false);
/* 5724 */     Game.gameActiveProvince.resetLastActiveProvince();
/* 5725 */     Game.setActiveProvinceID(-1);
/*      */     
/* 5727 */     Game.clearActiveArmy();
/*      */     
/* 5729 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ListOfBuildings() {
/* 5733 */     ((List<InGame_ListOfBuildings>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_ListOfBuildings());
/* 5734 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5736 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_ListOfUnits() {
/* 5740 */     ((List<InGame_ListOfUnits>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_ListOfUnits());
/* 5741 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5743 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CivilizationAdvantages_2() {
/* 5747 */     ((List<InGame_CivilizationAdvantages2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_CivilizationAdvantages2());
/* 5748 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5750 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CivilizationAdvantages(int nActiveCivID) {
/* 5754 */     ((List<InGame_CivilizationAdvantages>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_CivilizationAdvantages(nActiveCivID));
/* 5755 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5757 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CivilizationAdvantages_SavePos_2() {
/* 5761 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getPosX();
/* 5762 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getPosY();
/* 5763 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getMenuPosX();
/* 5764 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getMenuPosY();
/*      */     
/* 5766 */     ((List<InGame_CivilizationAdvantages2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_CivilizationAdvantages2());
/* 5767 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5769 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setPosX(nX);
/* 5770 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setPosY(nY);
/* 5771 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setMenuPosX(mX);
/* 5772 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setMenuPosY(mY);
/*      */     
/* 5774 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_CivilizationAdvantages_SavePos(int nActiveCivID) {
/* 5778 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getPosX();
/* 5779 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getPosY();
/* 5780 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getMenuPosX();
/* 5781 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getMenuPosY();
/*      */     
/* 5783 */     ((List<InGame_CivilizationAdvantages>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_CHOOSE_TECHNOLOGY, new InGame_CivilizationAdvantages(nActiveCivID));
/* 5784 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(true);
/*      */     
/* 5786 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setPosX(nX);
/* 5787 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setPosY(nY);
/* 5788 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setMenuPosX(mX);
/* 5789 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setMenuPosY(mY);
/*      */     
/* 5791 */     setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Nukes() {
/* 5795 */     ((List<InGame_Nukes>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_NUKES, new InGame_Nukes());
/* 5796 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_NUKES)).setVisible(true);
/*      */     
/* 5798 */     hideCourtCiv();
/*      */     
/* 5800 */     setVisibleInGame_Buildings(false, false);
/* 5801 */     setVisibleInGame_Wonder(false);
/* 5802 */     setVisibleInGame_Generals(false);
/* 5803 */     setVisibleInGame_GeneralRecruit(false);
/* 5804 */     setVisibleInGame_ProvinceArmy(false);
/* 5805 */     setVisibleInGame_Battle(false);
/* 5806 */     if (getVisibleInGame_Siege()) {
/* 5807 */       setVisibleInGame_Siege(false);
/*      */     }
/* 5809 */     if (getVisibleInGame_War()) {
/* 5810 */       setVisibleInGame_War(false);
/*      */     }
/* 5812 */     if (getVisibleInGame_Peace()) {
/* 5813 */       setVisibleInGame_Peace(false);
/*      */     }
/* 5815 */     setVisibleInGame_ReorganizeUnits(false);
/* 5816 */     setVisibleInGame_DisbandUnits(false);
/* 5817 */     setVisibleInGame_RecruitArmy(false);
/* 5818 */     setVisibleInGame_TechnologyChoose(false);
/*      */     
/* 5820 */     if (getVisibleInGame_GoodsMarket()) {
/* 5821 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 5824 */     if (getVisibleDeclareWar()) {
/* 5825 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 5827 */     if (getVisible_SpecialAlliance()) {
/* 5828 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 5830 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 5831 */       setVisibleInGame_PopUp(false);
/*      */     }
/*      */     
/* 5834 */     if (getVisibleInGame_CurrentSituation()) {
/* 5835 */       setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */     
/* 5838 */     if (getVisibleInGame_Armies()) {
/* 5839 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */     
/* 5842 */     setVisibleInGame_ProvinceInfo(false);
/* 5843 */     Game.gameActiveProvince.resetLastActiveProvince();
/* 5844 */     Game.setActiveProvinceID(-1);
/*      */     
/* 5846 */     Game.clearActiveArmy();
/*      */     
/* 5848 */     setOrderOfMenu(this.IN_GAME_NUKES);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void rebuildInGame_Legacies() {
/* 5853 */     ((List<InGame_Legacies>)this.menus.get(this.IN_GAME_LEGACIES)).set(0, new InGame_Legacies());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Goods_LargestProducers() {
/* 5857 */     ((List<InGame_Goods_LargestProducers>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS, new InGame_Goods_LargestProducers());
/* 5858 */     setVisibleInGame_Goods(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_GraphPopulation() {
/* 5862 */     ((List<InGame_GraphPopulation>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS, new InGame_GraphPopulation());
/* 5863 */     setVisibleInGame_Goods(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Goods_Provinces() {
/* 5867 */     ((List<InGame_Goods_Provinces>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS, new InGame_Goods_Provinces());
/* 5868 */     setVisibleInGame_Goods(true);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_GoodsMarket() {
/* 5872 */     setVisibleInGame_CivBonuses(false);
/*      */     
/* 5874 */     setVisibleInGame_Court(false);
/* 5875 */     setVisibleInGame_Budget(false);
/*      */     
/* 5877 */     hideCivCourt_Menus();
/*      */     
/* 5879 */     ((List<InGame_GoodsMarket>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS_CIV, new InGame_GoodsMarket());
/* 5880 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS_CIV)).setVisible(true);
/*      */     
/* 5882 */     setOrderOfMenu(this.IN_GAME_GOODS_CIV);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_GoodsMarketResource() {
/* 5886 */     ((List<InGame_GoodsMarket_Resource>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS_CIV, new InGame_GoodsMarket_Resource());
/* 5887 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS_CIV)).setVisible(true);
/*      */     
/* 5889 */     setOrderOfMenu(this.IN_GAME_GOODS_CIV);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_LeagueResourceMarket() {
/* 5893 */     setVisibleInGame_CivBonuses(false);
/* 5894 */     setVisibleInGame_Court(false);
/* 5895 */     setVisibleInGame_Budget(false);
/* 5896 */     hideCivCourt_Menus();
/* 5897 */     ((List<InGame_LeagueResourceMarket>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS_CIV, new InGame_LeagueResourceMarket());
/* 5898 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS_CIV)).setVisible(true);
/* 5899 */     setOrderOfMenu(this.IN_GAME_GOODS_CIV);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Goods() {
/* 5903 */     rebuildInGame_Goods(false);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Goods(boolean saveMenuPos) {
/* 5897 */     if (saveMenuPos) {
/* 5898 */       int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).getPosX();
/* 5899 */       int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).getPosY();
/* 5900 */       int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).getMenuPosX();
/* 5901 */       int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).getMenuPosY();
/*      */       
/* 5903 */       ((List<InGame_Goods>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS, new InGame_Goods());
/*      */       
/* 5905 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).setPosX(nX);
/* 5906 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).setPosY(nY);
/* 5907 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).setMenuPosX(mX);
/* 5908 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).setMenuPosY(mY);
/*      */     } else {
/*      */       
/* 5911 */       ((List<InGame_Goods>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_GOODS, new InGame_Goods());
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_MessagesSavePos() {
/* 5916 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).getPosX();
/* 5917 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).getPosY();
/* 5918 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).getMenuPosX();
/* 5919 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).getMenuPosY();
/*      */     
/* 5921 */     ((List<InGame_Messages>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_MESSAGES, new InGame_Messages());
/*      */     
/* 5923 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).setPosX(nX);
/* 5924 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).setPosY(nY);
/* 5925 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).setMenuPosX(mX);
/* 5926 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_MESSAGES)).setMenuPosY(mY);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Messages() {
/* 5930 */     ((List<InGame_Messages>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_MESSAGES, new InGame_Messages());
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Wars() {
/*      */     try {
/* 5935 */       ((List<InGame_MessagesWars>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_WARS, new InGame_MessagesWars());
/* 5936 */     } catch (Exception ex) {
/* 5937 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Wonder() {
/* 5942 */     ((List<InGame_Wonder>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_WONDER, new InGame_Wonder(true));
/*      */     
/* 5944 */     setVisibleInGame_Generals(false);
/* 5945 */     setVisibleInGame_Buildings(false, false);
/* 5946 */     setVisibleInGame_RecruitArmy(false);
/*      */     
/* 5948 */     if (getVisibleInGame_Armies()) {
/* 5949 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Info(String sText, String sText2) {
/* 5954 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID > 2) {
/* 5955 */       ((List<InGame_Info_2>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_INFO, new InGame_Info_2(sText, sText2));
/*      */     } else {
/*      */       
/* 5958 */       ((List<InGame_Info>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_INFO, new InGame_Info(sText, sText2));
/*      */     } 
/*      */     
/* 5961 */     setVisibleInGame_Info(true);
/* 5962 */     setOrderOfMenu(this.IN_GAME_INFO);
/*      */   }
/*      */   
/*      */   public final void rebuildInGameLegacies_Info(String sText, String sText2) {
/* 5966 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID > 2) {
/* 5967 */       ((List<InGame_Info_2>)this.menus.get(this.IN_GAME_LEGACIES)).set(this.IN_GAME_LEGACIES_INFO, new InGame_Info_2(sText, sText2));
/*      */     } else {
/*      */       
/* 5970 */       ((List<InGame_Info>)this.menus.get(this.IN_GAME_LEGACIES)).set(this.IN_GAME_LEGACIES_INFO, new InGame_Info(sText, sText2));
/*      */     } 
/*      */     
/* 5973 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME_LEGACIES)).get(this.IN_GAME_LEGACIES_INFO)).setVisible(true);
/* 5974 */     setOrderOfMenu(this.IN_GAME_LEGACIES_INFO);
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_Buildings(boolean updateOrder) {
/* 5978 */     boolean odlVisible = ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS)).getVisible();
/*      */     
/* 5980 */     List<Point_XY> lBuildings = new ArrayList<>();
/* 5981 */     List<Point_XY> lBuildingsMenu = new ArrayList<>();
/*      */     
/* 5983 */     if (odlVisible) {
/* 5984 */       lBuildings.add(new Point_XY(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).getPosX(), ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).getPosY()));
/* 5985 */       lBuildingsMenu.add(new Point_XY(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).getMenuPosX(), ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).getMenuPosY()));
/*      */       
/* 5987 */       lBuildings.add(new Point_XY(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).getPosX(), ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).getPosY()));
/* 5988 */       lBuildingsMenu.add(new Point_XY(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).getMenuPosX(), ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).getMenuPosY()));
/*      */       
/* 5990 */       lBuildings.add(new Point_XY(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).getPosX(), ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).getPosY()));
/* 5991 */       lBuildingsMenu.add(new Point_XY(((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).getMenuPosX(), ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).getMenuPosY()));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5997 */     ((List<InGame_BuildingsGroup>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUILDINGS, new InGame_BuildingsGroup());
/* 5998 */     ((List<InGame_BuildingsGroupID>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUILDINGS_GROUP_0, new InGame_BuildingsGroupID(0));
/* 5999 */     ((List<InGame_BuildingsGroupID>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUILDINGS_GROUP_1, new InGame_BuildingsGroupID(1));
/* 6000 */     ((List<InGame_BuildingsGroupID>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUILDINGS_GROUP_2, new InGame_BuildingsGroupID(2));
/*      */     
/* 6002 */     if (InGame_BuildingsGroup.isCapital) {
/* 6003 */       ((List<InGame_BuildingsGroupID>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_BUILDINGS_GROUP_3, new InGame_BuildingsGroupID(3));
/*      */     }
/*      */     
/* 6006 */     setVisibleInGame_Buildings(true, updateOrder);
/* 6007 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_3)).setVisible(InGame_BuildingsGroup.isCapital);
/*      */ 
/*      */     
/* 6010 */     setVisibleInGame_RecruitArmy(false);
/* 6011 */     setVisibleInGame_Wonder(false);
/* 6012 */     setVisibleInGame_Generals(false);
/*      */     
/* 6014 */     if (getVisibleInGame_GoodsMarket()) {
/* 6015 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 6018 */     if (getVisibleInGame_Armies()) {
/* 6019 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */     
/* 6022 */     if (odlVisible) {
/* 6023 */       InGame_BuildingsGroup.lTime = 0L;
/*      */       
/* 6025 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).setPosX(((Point_XY)lBuildings.get(0)).getPosX());
/* 6026 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).setPosY(((Point_XY)lBuildings.get(0)).getPosY());
/* 6027 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).setMenuPosX(((Point_XY)lBuildingsMenu.get(0)).getPosX());
/* 6028 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).setMenuPosY(((Point_XY)lBuildingsMenu.get(0)).getPosY());
/*      */       
/* 6030 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).setPosX(((Point_XY)lBuildings.get(1)).getPosX());
/* 6031 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).setPosY(((Point_XY)lBuildings.get(1)).getPosY());
/* 6032 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).setMenuPosX(((Point_XY)lBuildingsMenu.get(1)).getPosX());
/* 6033 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).setMenuPosY(((Point_XY)lBuildingsMenu.get(1)).getPosY());
/*      */       
/* 6035 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).setPosX(((Point_XY)lBuildings.get(2)).getPosX());
/* 6036 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).setPosY(((Point_XY)lBuildings.get(2)).getPosY());
/* 6037 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).setMenuPosX(((Point_XY)lBuildingsMenu.get(2)).getPosX());
/* 6038 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).setMenuPosY(((Point_XY)lBuildingsMenu.get(2)).getPosY());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 6045 */       lBuildings.clear();
/* 6046 */       lBuildingsMenu.clear();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildEditorGameCivs() {
/* 6051 */     ((Menu)((List<Menu>)this.menus.get(this.EDITOR_GAMECIVS)).get(0)).setVisible(false);
/*      */     
/* 6053 */     ((List<GameCivs>)this.menus.get(this.EDITOR_GAMECIVS)).set(0, new GameCivs());
/* 6054 */     ((List<GameCivsAlphabet>)this.menus.get(this.EDITOR_GAMECIVS)).set(1, new GameCivsAlphabet());
/*      */   }
/*      */   
/*      */   public final boolean getVisibleScenario_Calendar() {
/* 6058 */     return ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_SETTINGS)).get(this.SCENARIO_CALENDAR)).getVisible();
/*      */   }
/*      */   
/*      */   public final void setVisibleScenario_Calendar(boolean visible) {
/* 6062 */     ((Menu)((List<Menu>)this.menus.get(this.SCENARIO_SETTINGS)).get(this.SCENARIO_CALENDAR)).setVisible(visible);
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_ProvinceArmy() {
/* 6066 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_ARMY)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_ProvinceInfo() {
/* 6070 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_RecruitArmy() {
/* 6074 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_CurrentSituation() {
/* 6078 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).getVisible();
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean getVisibleInGame_Generals() {
/* 6083 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GENERALS)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Armies() {
/* 6087 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_CivBonuses() {
/* 6091 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV_BONUSES)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Court() {
/* 6095 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Budget() {
/* 6099 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUDGET)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Civ() {
/* 6103 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).getVisible();
/*      */   }
/*      */   
/*      */   public final void getInGame_Civ_updateLanguage() {
/* 6107 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).updateLanguage();
/*      */   }
/*      */   
/*      */   public final void getInGame_ProvinceInfo_updateLanguage() {
/* 6111 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_INFO)).updateLanguage();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_ProvinceBonuses() {
/* 6115 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_BONUSES)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_GeneralRecruit() {
/* 6119 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GENERAL_RECRUIT)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_TakeLoan() {
/* 6123 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TAKE_LOAN)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_TakeLoanRepay() {
/* 6127 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TAKE_LOAN_REPAY)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Console() {
/* 6131 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CONSOLE)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_SaveGame() {
/* 6135 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SAVE_GAME)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_PopUp() {
/* 6139 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_AdvisorRecruit() {
/* 6143 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ADVISOR_RECRUIT)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_TechnologyTree() {
/* 6147 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_BattleFull() {
/* 6151 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_FULL)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_TechnologyChoose() {
/* 6155 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Nukes() {
/* 6159 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_NUKES)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Goods() {
/* 6163 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_GoodsMarket() {
/* 6167 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS_CIV)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Wonder() {
/* 6171 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WONDER)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Info() {
/* 6175 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_INFO)).getVisible();
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean getVisibleInGame_Buildings() {
/* 6180 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_DisbandArmy() {
/* 6184 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_DISBAND_UNITS)).getVisible();
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_ReorganizeUnits() {
/* 6188 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_REORGANIZE_UNITS)).getVisible();
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_RecruitArmy(boolean visible) {
/* 6192 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY)).setVisible(visible);
/*      */     
/* 6194 */     if (visible) {
/* 6195 */       hideMenus_RecruitArmy(visible);
/*      */     } else {
/*      */       
/* 6198 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(false);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_RecruitArmy_Battlefield(boolean visible) {
/* 6203 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD)).setVisible(visible);
/*      */   }
/*      */   
/*      */   public final void hideMenus_RecruitArmy(boolean visible) {
/* 6207 */     hideCourtCiv();
/*      */     
/* 6209 */     setVisibleInGame_Buildings(false, false);
/* 6210 */     if (getVisibleInGame_Wonder()) {
/* 6211 */       setVisibleInGame_Wonder(false);
/*      */     }
/* 6213 */     if (getVisibleInGame_Generals()) {
/* 6214 */       setVisibleInGame_Generals(false);
/*      */     }
/* 6216 */     if (getVisibleInGame_GeneralRecruit()) {
/* 6217 */       setVisibleInGame_GeneralRecruit(false);
/*      */     }
/* 6219 */     if (getVisibleInGame_ProvinceArmy()) {
/* 6220 */       setVisibleInGame_ProvinceArmy(false);
/*      */     }
/* 6222 */     if (getVisibleInGame_Battle()) {
/* 6223 */       setVisibleInGame_Battle(false);
/*      */     }
/* 6225 */     if (getVisibleInGame_Siege()) {
/* 6226 */       setVisibleInGame_Siege(false);
/*      */     }
/* 6228 */     if (getVisibleInGame_War()) {
/* 6229 */       setVisibleInGame_War(false);
/*      */     }
/* 6231 */     if (getVisibleInGame_Peace()) {
/* 6232 */       setVisibleInGame_Peace(false);
/*      */     }
/* 6234 */     if (getVisibleInGame_ReorganizeUnits()) {
/* 6235 */       setVisibleInGame_ReorganizeUnits(false);
/*      */     }
/* 6237 */     if (getVisibleInGame_DisbandArmy()) {
/* 6238 */       setVisibleInGame_DisbandUnits(false);
/*      */     }
/* 6240 */     if (getVisibleInGame_TechnologyChoose()) {
/* 6241 */       setVisibleInGame_TechnologyChoose(false);
/*      */     }
/* 6243 */     if (getVisibleInGame_TechnologyTree()) {
/* 6244 */       setVisibleInGame_TechnologyTree(false);
/*      */     }
/* 6246 */     if (getVisibleDeclareWar()) {
/* 6247 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 6249 */     if (getVisible_SpecialAlliance()) {
/* 6250 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 6252 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 6253 */       setVisibleInGame_PopUp(false);
/*      */     }
/*      */     
/* 6256 */     if (getVisibleInGame_CurrentSituation()) {
/* 6257 */       setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */     
/* 6260 */     if (getVisibleInGame_GoodsMarket()) {
/* 6261 */       setVisibleInGame_GoodsMarket(false);
/*      */     }
/*      */     
/* 6264 */     if (getVisibleInGame_Nukes()) {
/* 6265 */       setVisibleInGame_Nukes(false);
/*      */     }
/* 6267 */     setVisibleInGame_ProvinceInfo(false);
/*      */     
/* 6269 */     if (visible) {
/* 6270 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 6271 */       Game.setActiveProvinceID(-1);
/*      */     } 
/*      */     
/* 6274 */     Game.clearActiveArmy();
/*      */     
/* 6276 */     setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY_BATTLEFIELD);
/* 6277 */     setOrderOfMenu(this.IN_GAME_RECRUIT_ARMY);
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Generals(boolean visible) {
/* 6281 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GENERALS)).setVisible(visible);
/*      */     
/* 6283 */     if (visible) {
/* 6284 */       hideCourtCiv();
/* 6285 */       setVisibleInGame_TechnologyChoose(false);
/* 6286 */       setVisibleInGame_TechnologyTree(false);
/* 6287 */       setVisibleInGame_Buildings(false, false);
/* 6288 */       setVisibleInGame_Wonder(false);
/* 6289 */       setVisibleInGame_RecruitArmy(false);
/*      */       
/* 6291 */       if (getVisibleInGame_GoodsMarket()) {
/* 6292 */         setVisibleInGame_GoodsMarket(false);
/*      */       }
/*      */       
/* 6295 */       setOrderOfMenu(this.IN_GAME_GENERALS);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setOrderInGame_Generals() {
/* 6300 */     setOrderOfMenu(this.IN_GAME_GENERALS);
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Armies(boolean visible) {
/* 6304 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ARMIES)).setVisible(visible);
/*      */     
/* 6306 */     if (visible) {
/* 6307 */       setOrderOfMenu(this.IN_GAME_ARMIES);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Right(boolean visible) {
/* 6312 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_RIGHT)).setVisible(visible);
/*      */     
/* 6314 */     if (visible) {
/* 6315 */       setOrderOfMenu(this.IN_GAME_RIGHT);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Notifications(boolean visible) {
/* 6320 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_NOTIFICATION)).setVisible(visible);
/*      */     
/* 6322 */     if (visible) {
/* 6323 */       setOrderOfMenu(this.IN_GAME_NOTIFICATION);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_CivBonuses(boolean visible) {
/* 6328 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV_BONUSES)).setVisible(visible);
/*      */     
/* 6330 */     if (visible) {
/* 6331 */       setOrderOfMenu(this.IN_GAME_CIV_BONUSES);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Court(boolean visible) {
/* 6336 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT)).setVisible(visible);
/* 6337 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS)).setVisible(visible);
/* 6338 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS2)).setVisible(Game.settingsManager.enableHideSideMenu ? visible : true);
/*      */     
/* 6340 */     if (visible) {
/* 6341 */       setVisibleInGame_Civ(false);
/* 6342 */       setVisibleInGame_Budget(false);
/*      */       
/* 6344 */       hideCivCourt_Menus();
/*      */       
/* 6346 */       if (getVisibleInGame_GoodsMarket()) {
/* 6347 */         setVisibleInGame_GoodsMarket(false);
/*      */       }
/*      */       
/* 6350 */       setOrderOfMenu_InGameCourt();
/*      */     } else {
/*      */       
/* 6353 */       InGame_CourtOptions.iActiveID = -1;
/*      */       
/* 6355 */       setVisibleInGame_AdvisorRecruit(false);
/*      */       
/* 6357 */       InGame_CourtOptions.disableAllViews();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setInGame_CivOptions_Title(String sText) {
/* 6362 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_COURT_OPTIONS)).getTitle().setText(sText);
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Budget(boolean visible) {
/* 6366 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUDGET)).setVisible(visible);
/*      */     
/* 6368 */     if (visible) {
/* 6369 */       setVisibleInGame_Civ(false);
/* 6370 */       setVisibleInGame_Court(false);
/*      */       
/* 6372 */       hideCivCourt_Menus();
/*      */       
/* 6374 */       if (getVisibleInGame_GoodsMarket()) {
/* 6375 */         setVisibleInGame_GoodsMarket(false);
/*      */       }
/*      */       
/* 6378 */       setOrderOfMenu(this.IN_GAME_BUDGET);
/*      */     } else {
/*      */       
/* 6381 */       setVisibleInGame_AdvisorRecruit(false);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void hideCivCourt_Menus() {
/* 6386 */     if (getVisibleInGame_ProvinceInfo()) {
/* 6387 */       setVisibleInGame_ProvinceInfo(false);
/* 6388 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 6389 */       Game.setActiveProvinceID(-1);
/*      */     } 
/*      */     
/* 6392 */     if (getVisibleInGame_ProvinceArmy()) {
/* 6393 */       Game.clearActiveArmy();
/* 6394 */       setVisibleInGame_ProvinceArmy(false);
/*      */     } 
/*      */     
/* 6397 */     if (getVisibleInGame_Battle()) {
/* 6398 */       setVisibleInGame_Battle(false);
/*      */     }
/*      */     
/* 6401 */     if (getVisibleInGame_Siege()) {
/* 6402 */       setVisibleInGame_Siege(false);
/*      */     }
/*      */     
/* 6405 */     if (getVisibleInGame_War()) {
/* 6406 */       setVisibleInGame_War(false);
/*      */     }
/*      */     
/* 6409 */     if (getVisibleInGame_Peace()) {
/* 6410 */       setVisibleInGame_Peace(false);
/*      */     }
/*      */     
/* 6413 */     if (getVisibleInGame_RecruitArmy()) {
/* 6414 */       setVisibleInGame_RecruitArmy(false);
/*      */     }
/*      */     
/* 6417 */     if (getVisibleInGame_Armies()) {
/* 6418 */       setVisibleInGame_Armies(false);
/*      */     }
/*      */     
/* 6421 */     if (getVisibleInGame_DisbandArmy()) {
/* 6422 */       setVisibleInGame_DisbandUnits(false);
/*      */     }
/*      */     
/* 6425 */     if (getVisibleInGame_ReorganizeUnits()) {
/* 6426 */       setVisibleInGame_ReorganizeUnits(false);
/*      */     }
/*      */     
/* 6429 */     if (getVisibleInGame_TechnologyChoose()) {
/* 6430 */       setVisibleInGame_TechnologyChoose(false);
/*      */     }
/* 6432 */     if (getVisibleDeclareWar()) {
/* 6433 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 6435 */     if (getVisible_SpecialAlliance()) {
/* 6436 */       setVisibleInGame_PopUp(false);
/*      */     }
/* 6438 */     if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 6439 */       setVisibleInGame_PopUp(false);
/*      */     }
/*      */     
/* 6442 */     if (getVisibleInGame_Nukes()) {
/* 6443 */       setVisibleInGame_Nukes(false);
/*      */     }
/*      */     
/* 6446 */     if (getVisibleInGame_CurrentSituation()) {
/* 6447 */       setVisibleInGame_CurrentSituation(false);
/*      */     }
/*      */     
/* 6450 */     if (getVisibleInGame_TechnologyTree()) {
/* 6451 */       setVisibleInGame_TechnologyTree(false);
/*      */     }
/*      */     
/* 6454 */     if (getVisibleInGame_Wonder()) {
/* 6455 */       setVisibleInGame_Wonder(false);
/*      */     }
/*      */     
/* 6458 */     if (getVisibleInGame_Generals()) {
/* 6459 */       setVisibleInGame_Generals(false);
/*      */     }
/*      */     
/* 6462 */     if (getVisibleInGame_GeneralRecruit()) {
/* 6463 */       setVisibleInGame_GeneralRecruit(false);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Civ(boolean visible) {
/* 6468 */     if (!visible && ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).getVisible()) {
/* 6469 */       InGame_Civ.actionOnClose();
/*      */     }
/*      */     
/* 6472 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CIV)).setVisible(visible);
/*      */     
/* 6474 */     if (!visible) {
/* 6475 */       setVisibleInGame_CivBonuses(false);
/*      */     }
/*      */     
/* 6478 */     if (visible) {
/* 6479 */       if (getVisibleInGame_Court()) {
/* 6480 */         setVisibleInGame_Court(false);
/*      */       }
/*      */       
/* 6483 */       if (getVisibleInGame_Budget()) {
/* 6484 */         setVisibleInGame_Budget(false);
/*      */       }
/*      */       
/* 6487 */       hideCivCourt_Menus();
/*      */       
/* 6489 */       if (getVisibleInGame_GoodsMarket()) {
/* 6490 */         setVisibleInGame_GoodsMarket(false);
/*      */       }
/*      */       
/* 6493 */       setOrderOfMenu(this.IN_GAME_CIV);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_ProvinceBonuses(boolean visible, boolean updateOrder) {
/* 6498 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_PROVINCE_BONUSES)).setVisible(visible);
/*      */     
/* 6500 */     if (visible && updateOrder) {
/* 6501 */       setOrderOfMenu(this.IN_GAME_PROVINCE_BONUSES);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_GeneralRecruit(boolean visible) {
/* 6506 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GENERAL_RECRUIT)).setVisible(visible);
/*      */     
/* 6508 */     if (visible) {
/* 6509 */       setOrderOfMenu(this.IN_GAME_GENERAL_RECRUIT);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_TakeLoan(boolean visible) {
/* 6514 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TAKE_LOAN)).setVisible(visible);
/*      */     
/* 6516 */     if (visible) {
/* 6517 */       setOrderOfMenu(this.IN_GAME_TAKE_LOAN);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_TakeLoanRepay(boolean visible) {
/* 6522 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TAKE_LOAN_REPAY)).setVisible(visible);
/*      */     
/* 6524 */     if (visible) {
/* 6525 */       setOrderOfMenu(this.IN_GAME_TAKE_LOAN_REPAY);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Console(boolean visible) {
/* 6530 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CONSOLE)).setVisible(visible);
/*      */     
/* 6532 */     if (visible) {
/* 6533 */       setOrderOfMenu(this.IN_GAME_CONSOLE);
/*      */     }
/*      */   }
/*      */   
/*      */   public final boolean getVisibleInGame_Event() {
/* 6538 */     return ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_EVENT)).getVisible();
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Event(boolean visible) {
/* 6542 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_EVENT)).setVisible(visible);
/*      */     
/* 6544 */     if (visible) {
/* 6545 */       setOrderOfMenu(this.IN_GAME_EVENT);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_CurrentSituation(boolean visible) {
/* 6550 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CURRENT_SITUATION)).setVisible(visible);
/*      */     
/* 6552 */     if (visible) {
/* 6553 */       setOrderOfMenu(this.IN_GAME_CURRENT_SITUATION);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_SaveGame(boolean visible) {
/* 6558 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_SAVE_GAME)).setVisible(visible);
/*      */     
/* 6560 */     if (visible) {
/* 6561 */       setOrderOfMenu(this.IN_GAME_SAVE_GAME);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_PopUp(boolean visible) {
/* 6566 */     if (!visible) {
/* 6567 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(visible);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_AdvisorRecruit(boolean visible) {
/* 6572 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_ADVISOR_RECRUIT)).setVisible(visible);
/*      */     
/* 6574 */     if (visible) {
/* 6575 */       setOrderOfMenu(this.IN_GAME_ADVISOR_RECRUIT);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_TechnologyTree(boolean visible) {
/* 6580 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setVisible(visible);
/* 6581 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE_EMPTY)).setVisible(visible);
/*      */     
/* 6583 */     if (visible) {
/* 6584 */       setOrderOfMenu_TechnologyTree();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_MissionTree(boolean visible) {
/* 6589 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE)).setVisible(visible);
/* 6590 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_TECHNOLOGY_TREE_EMPTY)).setVisible(visible);
/*      */     
/* 6592 */     if (visible) {
/* 6593 */       setOrderOfMenu_TechnologyTree();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_BattleFull(boolean visible) {
/* 6598 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_FULL)).setVisible(visible);
/* 6599 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BATTLE_FULL_EMPTY)).setVisible(visible);
/*      */     
/* 6601 */     if (visible) {
/* 6602 */       setOrderOfMenu_BattleFull();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_TechnologyChoose(boolean visible) {
/* 6607 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_CHOOSE_TECHNOLOGY)).setVisible(visible);
/*      */     
/* 6609 */     if (visible) {
/* 6610 */       setOrderOfMenu(this.IN_GAME_CHOOSE_TECHNOLOGY);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Nukes(boolean visible) {
/* 6615 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_NUKES)).setVisible(visible);
/*      */     
/* 6617 */     if (visible) {
/* 6618 */       setOrderOfMenu(this.IN_GAME_NUKES);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Goods(boolean visible) {
/* 6623 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS_EMPTY)).setVisible(visible);
/* 6624 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS)).setVisible(visible);
/*      */     
/* 6626 */     if (visible) {
/* 6627 */       setOrderOfMenu_InGameGoods();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_GoodsMarket(boolean visible) {
/* 6632 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_GOODS_CIV)).setVisible(visible);
/*      */     
/* 6634 */     setOrderOfMenu(this.IN_GAME_GOODS_CIV);
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Wonder(boolean visible) {
/* 6638 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_WONDER)).setVisible(visible);
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Info(boolean visible) {
/* 6642 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_INFO)).setVisible(visible);
/*      */   }
/*      */   
/*      */   public final void setVisibleInGame_Buildings(boolean visible, boolean updateOrder) {
/* 6646 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS)).setVisible(visible);
/* 6647 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_0)).setVisible(visible);
/* 6648 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_1)).setVisible(visible);
/* 6649 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_2)).setVisible(visible);
/* 6650 */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_BUILDINGS_GROUP_3)).setVisible(visible);
/*      */     
/* 6652 */     if (visible && updateOrder) {
/* 6653 */       setVisibleInGame_RecruitArmy(false);
/* 6654 */       setVisibleInGame_Generals(false);
/*      */       
/* 6656 */       if (getVisibleInGame_Armies()) {
/* 6657 */         setVisibleInGame_Armies(false);
/*      */       }
/*      */       
/* 6660 */       setVisibleInGame_TechnologyChoose(false);
/* 6661 */       setVisibleInGame_TechnologyTree(false);
/*      */       
/* 6663 */       if (getVisibleDeclareWar()) {
/* 6664 */         setVisibleInGame_PopUp(false);
/*      */       }
/* 6666 */       if (getVisible_SpecialAlliance()) {
/* 6667 */         setVisibleInGame_PopUp(false);
/*      */       }
/* 6669 */       if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 6670 */         setVisibleInGame_PopUp(false);
/*      */       }
/*      */       
/* 6673 */       if (getVisibleInGame_Nukes()) {
/* 6674 */         setVisibleInGame_Nukes(false);
/*      */       }
/*      */       
/* 6677 */       if (getVisibleInGame_CurrentSituation()) {
/* 6678 */         setVisibleInGame_CurrentSituation(false);
/*      */       }
/*      */       
/* 6681 */       setOrderInGame_Buildings();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setOrderInGame_Buildings() {
/* 6686 */     setOrderOfMenu(this.IN_GAME_BUILDINGS);
/* 6687 */     setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_0);
/* 6688 */     setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_1);
/* 6689 */     setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_2);
/* 6690 */     setOrderOfMenu(this.IN_GAME_BUILDINGS_GROUP_3);
/*      */   }
/*      */   
/*      */   public final void updateInGameFlag() {
/*      */     try {
/* 6695 */       ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(0)).getMenuElement(0).updateLanguage();
/* 6696 */     } catch (Exception ex) {
/* 6697 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Menu editorGameCivsEditReligion() {
/* 6706 */     return ((List<Menu>)this.menus.get(this.EDITOR_GAMECIVS_EDIT)).get(this.EDITOR_GAMECIVS_EDIT_RELIGION);
/*      */   }
/*      */   
/*      */   public final Menu editorGameCivsEditGroup() {
/* 6710 */     return ((List<Menu>)this.menus.get(this.EDITOR_GAMECIVS_EDIT)).get(this.EDITOR_GAMECIVS_EDIT_GROUP);
/*      */   }
/*      */   
/*      */   public final Menu createCivReligion() {
/* 6714 */     return ((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_RELIGION);
/*      */   }
/*      */   
/*      */   public final Menu createCivGroup() {
/* 6718 */     return ((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_GROUP);
/*      */   }
/*      */   
/*      */   public final Menu createCivFlag() {
/* 6722 */     return ((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG);
/*      */   }
/*      */   
/*      */   public final void rebuildCreateCivFlag() {
/* 6726 */     int nX = ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).getPosX();
/* 6727 */     int nY = ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).getPosY();
/* 6728 */     int mX = ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).getMenuPosX();
/* 6729 */     int mY = ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).getMenuPosY();
/*      */     
/* 6731 */     ((List<CreateCiv_Flag>)this.menus.get(this.CREATE_CIV)).set(this.CREATE_CIV_FLAG, new CreateCiv_Flag());
/* 6732 */     ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).setVisible(true);
/*      */     
/* 6734 */     ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).setPosX(nX);
/* 6735 */     ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).setPosY(nY);
/* 6736 */     ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).setMenuPosX(mX);
/* 6737 */     ((Menu)((List<Menu>)this.menus.get(this.CREATE_CIV)).get(this.CREATE_CIV_FLAG)).setMenuPosY(mY);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void hideInGameMenus() {
/*      */     try {
/* 6744 */       if (getVisibleInGame_Buildings()) {
/* 6745 */         setVisibleInGame_Buildings(false, false);
/*      */       }
/* 6747 */       if (getVisibleInGame_Court()) {
/* 6748 */         setVisibleInGame_Court(false);
/*      */       }
/* 6750 */       if (getVisibleInGame_Civ()) {
/* 6751 */         setVisibleInGame_Civ(false);
/*      */       }
/* 6753 */       if (getVisibleInGame_Budget()) {
/* 6754 */         setVisibleInGame_Budget(false);
/*      */       }
/* 6756 */       if (getVisibleInGame_CivBonuses()) {
/* 6757 */         setVisibleInGame_CivBonuses(false);
/*      */       }
/* 6759 */       if (getVisibleInGame_Wonder()) {
/* 6760 */         setVisibleInGame_Wonder(false);
/*      */       }
/* 6762 */       if (getVisibleInGame_GeneralRecruit()) {
/* 6763 */         setVisibleInGame_GeneralRecruit(false);
/*      */       }
/* 6765 */       if (getVisibleInGame_AdvisorRecruit()) {
/* 6766 */         setVisibleInGame_AdvisorRecruit(false);
/*      */       }
/* 6768 */       if (getVisibleInGame_RecruitArmy()) {
/* 6769 */         setVisibleInGame_RecruitArmy(false);
/*      */       }
/* 6771 */       if (getVisibleInGame_ProvinceBonuses()) {
/* 6772 */         setVisibleInGame_ProvinceBonuses(false, false);
/*      */       }
/* 6774 */       if (getVisibleInGame_Generals()) {
/* 6775 */         setVisibleInGame_Generals(false);
/*      */       }
/*      */       
/* 6778 */       if (getVisibleInGame_GoodsMarket()) {
/* 6779 */         setVisibleInGame_GoodsMarket(false);
/*      */       }
/*      */       
/* 6782 */       if (getVisibleInGame_Armies()) {
/* 6783 */         setVisibleInGame_Armies(false);
/*      */       }
/*      */       
/* 6786 */       if (getVisibleInGame_DisbandArmy()) {
/* 6787 */         setVisibleInGame_DisbandUnits(false);
/*      */       }
/* 6789 */       if (getVisibleInGame_ReorganizeUnits()) {
/* 6790 */         setVisibleInGame_ReorganizeUnits(false);
/*      */       }
/*      */       
/* 6793 */       if (getVisibleInGame_Battle()) {
/* 6794 */         setVisibleInGame_Battle(false);
/*      */       }
/*      */       
/* 6797 */       if (getVisibleInGame_Siege()) {
/* 6798 */         setVisibleInGame_Siege(false);
/*      */       }
/*      */       
/* 6801 */       if (getVisibleInGame_War()) {
/* 6802 */         setVisibleInGame_War(false);
/*      */       }
/*      */       
/* 6805 */       if (getVisibleInGame_Peace()) {
/* 6806 */         setVisibleInGame_Peace(false);
/*      */       }
/*      */       
/* 6809 */       if (getVisibleInGame_TechnologyChoose()) {
/* 6810 */         setVisibleInGame_TechnologyChoose(false);
/*      */       }
/* 6812 */       if (getVisibleInGame_TechnologyTree()) {
/* 6813 */         setVisibleInGame_TechnologyTree(false);
/*      */       }
/*      */       
/* 6816 */       if (getVisibleDeclareWar()) {
/* 6817 */         setVisibleInGame_PopUp(false);
/*      */       }
/* 6819 */       if (getVisible_SpecialAlliance()) {
/* 6820 */         setVisibleInGame_PopUp(false);
/*      */       }
/* 6822 */       if (getVisibleFormCiv() || getVisibleSellProvince() || getVisibleRevolutions()) {
/* 6823 */         setVisibleInGame_PopUp(false);
/*      */       }
/*      */       
/* 6826 */       if (getVisibleInGame_Nukes()) {
/* 6827 */         setVisibleInGame_Nukes(false);
/*      */       }
/*      */       
/* 6830 */       if (getVisibleInGame_CurrentSituation()) {
/* 6831 */         setVisibleInGame_CurrentSituation(false);
/*      */       }
/* 6833 */     } catch (Exception ex) {
/* 6834 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void rebuildInGame_SellProvince(int paramInt) {
/*      */     ((List<InGame_SellProvince>)this.menus.get(this.IN_GAME)).set(this.IN_GAME_POP_UP, new InGame_SellProvince(paramInt));
/*      */     ((Menu)((List<Menu>)this.menus.get(this.IN_GAME)).get(this.IN_GAME_POP_UP)).setVisible(true);
/*      */     setOrderOfMenu(this.IN_GAME_POP_UP);
/*      */     IN_GAME_POP_UP_MENU_ID = 41;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\MenuManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
