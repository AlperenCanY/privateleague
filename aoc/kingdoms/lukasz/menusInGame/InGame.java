/*      */ package aoc.kingdoms.lukasz.menusInGame;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketAssets;
/*      */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.HoverManager;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button32Padd;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_CurrentSituation;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopDate;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopFlag;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopOutliner;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopSpeed;
/*      */ import aoc.kingdoms.lukasz.menu_element.graph.Graph;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus_Perc;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Graph;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Space;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Gold;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Legacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Manpower;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Nukes;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Oil;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Technology;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop;
/*      */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_OngoingBattles;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_Budget;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Compare;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_List;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DrawOver.InGameDrawOver;
/*      */ import aoc.kingdoms.lukasz.menusInGame.DrawOver.InGameDrawOver_RecruitArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_Right;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame extends Menu {
/*   87 */   public static InGameDrawOver drawOver = new InGameDrawOver();
/*      */   
/*      */   public static boolean ONLY_MAP_MODE = false;
/*      */   
/*   91 */   public static int rankPosXW = 0;
/*      */   
/*      */   public static final void updateDrawOver() {
/*   94 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_SELL_PROVINCES || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MOVE_CAPITAL || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  111 */       drawOver = (InGameDrawOver)new InGameDrawOver_RecruitArmy();
/*      */     } else {
/*      */       
/*  114 */       drawOver = new InGameDrawOver();
/*      */     } 
/*      */   }
/*      */   
/*  118 */   public static int topStatsPadding = 0;
/*  119 */   public static int topRightPadding = 0;
/*  120 */   public static int topStatsHeight = 0;
/*  121 */   public static int topBar2PosY = 0;
/*  122 */   public static int leftSideBarPadding = 0;
/*  123 */   public static int leftSideBarInnerWidth = 0;
/*      */   
/*  125 */   public static int outlinerExtraX = 0;
/*  126 */   public static int outlinerExtraClassic = 0;
/*  127 */   public static int outlinerExtraUQ = 0;
/*      */   
/*      */   public static void initInGame() {
/*      */     try {
/*  131 */       FileHandle tempFileT = FileManager.loadFile("ui/" + CFG.getRescouresPath() + "top/" + "topStatsAndRightPadding.txt");
/*  132 */       String[] tempSplit = tempFileT.readString().split(";");
/*      */       
/*  134 */       topStatsPadding = Integer.parseInt(tempSplit[0]);
/*  135 */       topRightPadding = Integer.parseInt(tempSplit[1]);
/*  136 */       topStatsHeight = Integer.parseInt(tempSplit[2]);
/*  137 */       topBar2PosY = ImageManager.getImage(Images.topStats).getHeight() - Integer.parseInt(tempSplit[2]);
/*  138 */       leftSideBarPadding = Integer.parseInt(tempSplit[4]);
/*  139 */       leftSideBarInnerWidth = Integer.parseInt(tempSplit[5]);
/*      */       
/*  141 */       outlinerExtraClassic = Integer.parseInt(tempSplit[6]);
/*  142 */       outlinerExtraUQ = Integer.parseInt(tempSplit[7]);
/*      */     }
/*  144 */     catch (GdxRuntimeException ex) {
/*  145 */       CFG.exceptionStack((Throwable)ex);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InGame() {
/* 1364 */     this.minimapTime = 0L;
/* 1365 */     this.minimapAnimationTime = 275;
/*      */ 
/*      */ 
/*      */     
/* 1369 */     this.lastStatElementID = 0;
/* 1370 */     this.lastStatElementID2 = 0;
/* 1371 */     this.dateElementID = 0;
/* 1372 */     this.plusElementID = 0;
/* 1373 */     this.minusElementID = 0;
/* 1374 */     this.outlinerElementID = 0;
/* 1375 */     this.minimapElementID = 0; List<MenuElement> menuElements = new ArrayList<>(); int initMinimapPosY = iMinimapPosY; iMinimapPosY = 0; menuElements.add(new ButtonTopFlag(0, 0, true) { public int getSFX() { return SoundsManager.FLAG_CLICK; } public void actionElement() { InGame.action1(); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, CivilizationRanking.getCivilizationRank_Name((Game.getCiv(Game.player.iCivID)).iCivRankID))); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getCiv(Game.player.iCivID)).ruler != null) { nData.add(new MenuElement_HoverElement_Type_Text((Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).RulerTitle + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text((Game.getCiv(Game.player.iCivID)).ruler.Name)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Space()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("F1", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } }
/*      */       ); int elemPosX = ImageManager.getImage(Images.flagBG).getWidth() + CFG.PADDING + CFG.PADDING / 2; menuElements.add(new TextTop_Gold(Images.gold, "", "", elemPosX, CFG.PADDING) { public int getSFX() { return getIsActiveButton() ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.BUDGET_CLICK; } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.TOP_HOVER_BUDGET && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_INCOME_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.TOP_HOVER_BUDGET && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_INCOME_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Budget"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); float fVal = (Game.getCiv(Game.player.iCivID)).fGold; nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("Treasury") + ": ", "" + CFG.getPrecision2(fVal, 100), Images.gold, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE), fVal / Game.getMaxAmountOfGold(Game.player.iCivID))); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumAmountOfGold") + ": ", "" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getMaxAmountOfGold(Game.player.iCivID), 1)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getMaxAmountOfGold(Game.player.iCivID)) ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome; nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TotalIncome") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100), CFG.FONT_BOLD_SMALL, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE))); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth; nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TotalExpenses") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(((fVal > 0.0F) ? "-" : "+") + CFG.getPrecision2(fVal, 100), CFG.FONT_BOLD_SMALL, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE))); nData.add(new MenuElement_HoverElement_Type_Image(Images.goldNegative, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(Game.player.iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth; nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Balance") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100), CFG.FONT_BOLD_SMALL, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE))); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); try { nData.add(new MenuElement_HoverElement_Type_Empty()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Graph(Game.lang.get("Income"), Graph.GraphType.PLAYER_INCOME, true)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Empty()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); } catch (Exception ex) { CFG.exceptionStack(ex); }  if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Space()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("F2", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } public void actionElement() { InGame.action2(); } public void actionElementPPM() { InGame_Budget.actionTakeLoan(); } }
/*      */       ); menuElements.add(new TextTop(LeagueResourceMarketAssets.getMarketButtonImage(), "", "", elemPosX, CFG.PADDING) { { setWidthOfButton(); } public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public int getPosX() { return InGame.this.getMenuElement(1).getPosX() + InGame.this.getMenuElement(1).getWidth() + InGame.this.getStatsPadding(); } public void actionElement() { if (Game.menuManager.getVisibleInGame_GoodsMarket()) { Game.menuManager.setVisibleInGame_GoodsMarket(false); } else { Game.menuManager.rebuildInGame_LeagueResourceMarket(); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Kaynak Pazari", CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(LeagueResourceMarketAssets.getMarketButtonImage(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text_Desc("Aylik petrol ve gelir tekliflerini yonet.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements); } }); menuElements.add(new TextTop_Manpower(Game_Calendar.IMG_MANPOWER, "", "", elemPosX, CFG.PADDING) { public int getSFX() { return getIsActiveButton() ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.ARMY_CLICK; } public int getImageID() { return Game_Calendar.IMG_MANPOWER; } public int getPosX() { return InGame.this.getMenuElement(2).getPosX() + InGame.this.getMenuElement(1).getWidth() + InGame.this.getStatsPadding(); } public void actionElement() { if (Game.menuManager.getColorPicker().getVisible()) { Game.menuManager.getColorPicker().setVisible(false, null); }  if (Game.menuManager.getVisibleInGame_RecruitArmy()) { Game.menuManager.setVisibleInGame_RecruitArmy(false); } else { InGame.action3(); }  } public void actionElementPPM() { if (Game.menuManager.inCreateNewArmy && Game.menuManager.getVisibleInGame_RecruitArmy()) { Game.menuManager.setVisibleInGame_RecruitArmy(false); } else { aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy.actionCreateNewArmy(); Game.menuManager.hideMenus_RecruitArmy(true); }  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.TOP_HOVER_ARMY && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER_PLAYER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.TOP_HOVER_ARMY && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER_PLAYER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); Civilization playerCiv = Game.getCiv(Game.player.iCivID); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitRegiments"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); float manpowerPerc = (float)Math.min(1.0D, playerCiv.fManpower / playerCiv.fManpowerMax); int manpowerDays = (int)((1.0F - manpowerPerc) * GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS * 30.0F); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("Manpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)Math.floor(playerCiv.fManpower)) + " [" + (int)(manpowerPerc * 100.0F) + "%]", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, manpowerPerc)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)Math.floor(playerCiv.fManpowerMax)), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (manpowerPerc < 0.98F && Game_Calendar.getNumOfDays_ByTurnsPlayed_WithoutDays(manpowerDays).length() > 0) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus((int)(manpowerPerc * 100.0F) + "% -> 100%: ", Game_Calendar.getNumOfDays_ByTurnsPlayed_WithoutDays(manpowerDays), Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("0% -> 100%: ", "" + Game.lang.get("MonthsX", (int)GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS), Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); int armiesManpower = 0; int armiesManpowerFull = 0; try { for (int j = 0; j < playerCiv.iArmyPositionSize; j++) { ArmyDivision armyDivision = Game.getProvince(playerCiv.getArmyPosition(j)).getArmy(playerCiv.getArmyPositionKey(j)); if (armyDivision != null) for (int k = 0; k < armyDivision.iArmyRegimentSize; k++) { armiesManpower += ((ArmyRegiment)armyDivision.lArmyRegiment.get(k)).num; armiesManpowerFull++; }   }  armiesManpowerFull *= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE; nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Armies") + ", " + Game.lang.get("Strength") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(armiesManpower / armiesManpowerFull * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Armies") + ", " + Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + armiesManpower) + " / " + CFG.getNumberWithSpaces("" + armiesManpowerFull), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); } catch (Exception exception) {} nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyChange") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(playerCiv.fManpowerPerMonth, 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + GameValues.manpower.MANPOWER_MAX_BASE), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (int)Math.floor(Math.max(0.0F, playerCiv.getManpowerMax_Provinces_INFO()))), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); if (GameValues.civRank.CIV_RANK_MANPOWER_MAX[playerCiv.iCivRankID] != 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_MANPOWER_MAX[playerCiv.iCivRankID], 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationBonuses") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(playerCiv.civBonuses.MaxManpower, 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); float tNum = playerCiv.getManpowerMax_Vassals_INFO(); if (tNum > 0.0F) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getVassals()) + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (int)Math.floor(tNum)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  if (playerCiv.fManpowerMax_ToLord != 0.0D) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getLord()) + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(playerCiv.fManpowerMax_ToLord * -1.0D, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  for (int i = 0; i < playerCiv.inAllianceSize; i++) { if (((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).iLeaderCivID == Game.player.iCivID && ((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).typeOfAlliance == 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).Name_Alliance) + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(HREManager.getManpower_Emperor(((Integer)playerCiv.inAlliance.get(i)).intValue()), 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  }  if (playerCiv.civBonuses.MaxManpower_Percentage != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(((playerCiv.civBonuses.MaxManpower_Percentage > 0.0F) ? "+" : "") + CFG.getPrecision2(playerCiv.civBonuses.MaxManpower_Percentage * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Space()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("F3", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } }); menuElements.add(new aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Ships(aoc.kingdoms.lukasz.league.navy.LeagueNavyAssets.getShipButtonImage(), "", "", elemPosX, CFG.PADDING) { public int getSFX() { return getIsActiveButton() ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.ARMY_CLICK; } public int getPosX() { return InGame.this.getMenuElement(3).getPosX() + InGame.this.getMenuElement(2).getWidth() + InGame.this.getStatsPadding(); } public void actionElement() { if (Game.menuManager.getColorPicker().getVisible()) { Game.menuManager.getColorPicker().setVisible(false, null); }  if (Game.menuManager.getVisibleInGame_RecruitArmy()) { Game.menuManager.setVisibleInGame_RecruitArmy(false); } else { aoc.kingdoms.lukasz.league.navy.LeagueNavyRecruitBridge.showRecruitMenu(); }  } public void actionElementPPM() { if (Game.menuManager.inCreateNewArmy && Game.menuManager.getVisibleInGame_RecruitArmy()) { Game.menuManager.setVisibleInGame_RecruitArmy(false); } else { aoc.kingdoms.lukasz.league.navy.LeagueNavyRecruitBridge.showNewArmyMenu(); Game.menuManager.hideMenus_RecruitArmy(true); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Gemi Birlikleri", CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(aoc.kingdoms.lukasz.league.navy.LeagueNavyAssets.getShipButtonImage(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text_Desc("Gemi birliklerini acmak ve basmak icin tikla.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements); } }); menuElements.add(new TextTop_Technology(Game_Calendar.IMG_TECHNOLOGY, "", "", elemPosX, CFG.PADDING) { public int getSFX() { return getIsActiveButton() ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.TECHNOLOGY_CLICK; } public int getPosX() { return InGame.this.getMenuElement(4).getPosX() + InGame.this.getMenuElement(3).getWidth() + InGame.this.getStatsPadding(); } public void actionElement() { InGame.action4(); } public void actionElementPPM() { if (Game.menuManager.getVisibleInGame_TechnologyTree()) { Game.menuManager.setVisibleInGame_TechnologyTree(false); } else { Game.menuManager.setVisibleInGame_TechnologyChoose(false); InGame_TechnologyTree.centerToTechID = -1; Game.menuManager.rebuildInGame_TechnologyTree(false, true); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getCiv(Game.player.iCivID).getActiveTechResearch() >= 0) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Technology") + ": ", CFG.FONT_BOLD)); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(Game.getCiv(Game.player.iCivID).getActiveTechResearch())).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("ResearchProgress") + ": ", CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getResearchProgress(Game.getCiv(Game.player.iCivID).getActiveTechResearch()) * 100.0F, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, Game.getCiv(Game.player.iCivID).getResearchProgress(Game.getCiv(Game.player.iCivID).getActiveTechResearch()))); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChooseResearch"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("MonthlyChange") + ": ", "+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, 100) + " / " + CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, (Game.getCiv(Game.player.iCivID)).fResearchPerMonth / TechnologyTree.getMaxResearch(Game.player.iCivID))); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumResearch") + ": ", CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("MaximumResearch") + " = " + CFG.getPrecision2(GameValues.research.MAX_RESEARCH_BASE, 100) + " + " + Game.lang.get("Capital") + ", " + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.research.MAX_RESEARCH_PER_GROWTH_RATE_IN_CAPITAL, 100) + " + " + Game.lang.get("CapitalCity") + ", " + Game.lang.get("Level") + " * " + CFG.getPrecision2(GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.research.BASE_RESEARCH, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Buildings") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getResearchFromBuildings(), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); if ((Game.getCiv(Game.player.iCivID)).advisorTechnology.Research != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(GameValues.court.ADVISOR_NAME_INNOVATION) + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).advisorTechnology.Research, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  if (GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[(Game.getCiv(Game.player.iCivID)).iCivRankID] != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[(Game.getCiv(Game.player.iCivID)).iCivRankID], 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  if ((Game.getCiv(Game.player.iCivID)).civBonuses.ResearchPoints != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationBonuses") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.ResearchPoints, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  if ((Game.getCiv(Game.player.iCivID)).civBonuses.Research != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Research") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.Research, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Space()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("F4", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } }); menuElements.add(new TextTop_Legacy(Images.legacy, "", "", elemPosX, CFG.PADDING) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public int getPosX() { return InGame.this.getMenuElement(5).getPosX() + InGame.this.getMenuElement(4).getWidth() + InGame.this.getStatsPadding(); } public void actionElement() { InGame.action5(); } public void actionElementPPM() { if (Game.menuManager.getVisibleInGame_TechnologyChoose()) { Game.menuManager.setVisibleInGame_TechnologyChoose(false); } else { Game.menuManager.rebuildInGame_CivilizationAdvantages(Game.player.iCivID); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationLegacy"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.legacy, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("LegacyPoints") + ": ", "" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fLegacy, 100), Images.legacy, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, (Game.getCiv(Game.player.iCivID)).fLegacy / GameValues.legacy.MAX_LEGACY_POINTS)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyChange") + ": ", "" + ((Game.getCiv(Game.player.iCivID).getLegacyPerMonth() > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fLegacyPerMonth, 100), Images.legacy, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Legacy0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Max") + ": ", "" + CFG.getPrecision2(GameValues.legacy.MAX_LEGACY_POINTS, 100), Images.legacy, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Space()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("F5", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } }); menuElements.add(new TextTop_Diplomacy(Images.diplomacy, "", "", elemPosX, CFG.PADDING) { public int getSFX() { return getIsActiveButton() ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.DIPLOMACY1; } public int getPosX() { return InGame.this.getMenuElement(6).getPosX() + InGame.this.getMenuElement(5).getWidth() + InGame.this.getStatsPadding(); } public void actionElement() { InGame.action6(); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Diplomacy"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fDiplomacy, 100), Images.diplomacy, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, (Game.getCiv(Game.player.iCivID)).fDiplomacy / (Game.getCiv(Game.player.iCivID)).fDiplomacyMax)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumDiplomacyPoints") + ": ", "" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fDiplomacyMax, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyChange") + ": ", ((Game.getCiv(Game.player.iCivID).getDiplomacyPerMonth() > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getDiplomacyPerMonth(), 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_POINTS_MAX, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_POINTS_MAX_PER_PROVINCE * Game.getCiv(Game.player.iCivID).getNumOfProvinces(), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaxNumOfAlliances") + ": ", "" + DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID), Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Space()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("F6", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } public boolean getIsActiveButton() { return Game.menuManager.getVisibleInGame_Civ(); } }); menuElements.add(new TextTop_Oil(aoc.kingdoms.lukasz.league.oil.LeagueOilAssets.getOilBarImage(), "", "", elemPosX, CFG.PADDING) { public int getPosX() { return InGame.this.getMenuElement(7).getPosX() + InGame.this.getMenuElement(6).getWidth() + InGame.this.getStatsPadding(); } public boolean getClickable() { return false; } public void buildElementHover() { this.menuElementHover = null; } }); menuElements.add(new TextTop_Nukes(Images.nuke, "", "", elemPosX, CFG.PADDING) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public int getImageID() { return Images.nuke; } public int getPosX() { return getVisible() ? (InGame.this.getMenuElement(8).getPosX() + InGame.this.getMenuElement(8).getWidth() + InGame.this.getStatsPadding()) : (InGame.this.getMenuElement(7).getPosX() + InGame.this.getMenuElement(7).getWidth() + InGame.this.getStatsPadding()); } public boolean getVisible() { return (Game.getCiv(Game.player.iCivID)).canBuildNuke; } public void actionElement() { if (Game.menuManager.getVisibleInGame_Nukes()) { Game.menuManager.setVisibleInGame_Nukes(false); } else { Game.menuManager.rebuildInGame_Nukes(); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("NuclearWeapons"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nuke, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AtomicBombs") + ": ", "" + Game.getCiv(Game.player.iCivID).getNukes(), Images.nuke, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getCiv(Game.player.iCivID)).iNukesSize > 0) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtomicBombUnderConstruction") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).investTime) * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getCiv(Game.player.iCivID)).iNukesSize > 1) { int tDays = 0; for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).iNukesSize; i++) tDays += ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(i)).daysLeft;  nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getCiv(Game.player.iCivID)).iNukesSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  this.menuElementHover = new MenuElement_Hover(nElements); } }); this.lastStatElementID = menuElements.size() - 1; Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "999"); rankPosXW = (int)Renderer.glyphLayout.width + ImageManager.getImage(Images.victoryPoints).getWidth() + CFG.PADDING * 4; Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "99"); int rankPosXW2 = (int)Renderer.glyphLayout.width + ImageManager.getImage(Images.victoryPoints).getWidth() + CFG.PADDING * 4; int rankHeight = ImageManager.getImage(Images.topStats).getHeight() * 3 / 5; menuElements.add(new ButtonStatsRectIMG_Rank("" + (Game.getCiv(Game.player.iCivID)).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(Game.player.iCivID), elemPosX, ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING / 2, rankPosXW, rankHeight, ImageManager.getImage(Images.rankGold).getWidth()) { public String getTextToDraw() { if (this.iCurrent != (Game.getCiv(Game.player.iCivID)).iCivRankPosition) { this.iCurrent = (Game.getCiv(Game.player.iCivID)).iCivRankPosition; setText("" + (((Game.getCiv(Game.player.iCivID)).iCivRankPosition < 1) ? "---" : String.valueOf((Game.getCiv(Game.player.iCivID)).iCivRankPosition))); if ((Game.getCiv(Game.player.iCivID)).iCivRankPosition < 1) { this.imageID = Images.rankBlack; } else { this.imageID = CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(Game.player.iCivID); }  }  return super.getTextToDraw(); } public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public void actionElement() { InGame.actionRanking(); } public void actionElementPPM() { if (Game.player.iCivID > 0 && Game.getCiv(Game.player.iCivID).getNumOfProvinces() > 0) if (Game.menuManager.getVisibleInGame_Civ()) { Game.menuManager.setVisibleInGame_Civ(false); } else { InGame_Civ_List.civsList.clear(); InGame_Civ_List.civsListTitle = Game.lang.get("NeighbouringCivilizations"); InGame_Civ_List.civsListTitle2 = Game.getCiv(Game.player.iCivID).getCivName(); InGame_Civ_List.civsList.add(Integer.valueOf(Game.player.iCivID)); for (int a = 0; a < (Game.getCiv(Game.player.iCivID)).civNeighbors.civsSize; a++) { if (((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(Game.player.iCivID)).civNeighbors.civs.get(a)).byLand) InGame_Civ_List.civsList.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(Game.player.iCivID)).civNeighbors.civs.get(a)).civID));  }  Game.menuManager.rebuildInGame_Civ_List(); }   } public void buildElementHover() { this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(Game.player.iCivID, true, true); } protected Color getColor(boolean isActive) { return Colors.getColorTopStats(isActive, getIsHovered()); } }); menuElements.add(new ButtonStatsRectIMG_CurrentSituation("0", 0, elemPosX + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING, ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING / 2, rankPosXW2, rankHeight, ImageManager.getImage(Images.rankGold).getWidth()) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public void actionElement() { InGame.actionCurrent(); } protected Color getColor(boolean isActive) { return Colors.getColorTopStats(isActive, getIsHovered()); } }); this.lastStatElementID2 = menuElements.size() - 1; rankPosXW = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + topStatsPadding; menuElements.add(new ButtonTopSpeed(Images.plus, 0, topStatsHeight) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public void actionElement() { Game.gameThread.updateSpeedPlus(); Game.menuManager.TOAST_TIME = 0L; } public int getPosX() { return InGame.this.getMenuElement(InGame.this.dateElementID).getPosX() - getWidth(); } }); this.plusElementID = menuElements.size() - 1; menuElements.add(new ButtonTopDate(Game_Calendar.getCurrentDate(), 0, topStatsHeight) { public int getSFX() { return Game.gameThread.play ? SoundsManager.SOUND_CLICK_TOP : SoundsManager.PLAY; } public void actionElement() { if (SteamMultiManager.isHost()) { Game.gameThread.play = !Game.gameThread.play; M_GameState.updateGameState(); } else { M_GameState.nonHostPlayPauseAction(); }  } public int getPosX() { return CFG.GAME_WIDTH - InGame.getDatePadding() - getWidth(); } }); this.dateElementID = menuElements.size() - 1; menuElements.add(new ButtonTopSpeed(Images.minus, 0, topStatsHeight) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public void actionElement() { Game.gameThread.updateSpeedMinus(); Game.menuManager.TOAST_TIME = 0L; } public int getPosX() { return InGame.this.getMenuElement(InGame.this.plusElementID).getPosX() - getWidth(); } }); this.minusElementID = menuElements.size() - 1; menuElements.add(new ButtonTopOutliner(0, topStatsHeight) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public void actionElement() { if (!CFG.isDesktop()) { Touch.selectArmiesMode = !Touch.selectArmiesMode; } else { InGame_Right.outlinerInView = !InGame_Right.outlinerInView; Game.menuManager.rebuildInGame_Right(); }  } public int getPosX() { return InGame.this.getMenuElement(InGame.this.minusElementID).getPosX() - InGame.topRightPadding - getWidth(); } }); this.outlinerElementID = menuElements.size() - 1; menuElements.add(new Minimap(0, 0) { public int getPosX() { return CFG.GAME_WIDTH - getWidth(); } public int getPosY() { return CFG.GAME_HEIGHT - getHeight() + InGame.iMinimapPosY; } public boolean getVisible() { return (super.getVisible() && Game.mapBG.getHideMenuZoomOut()); } }); this.minimapElementID = menuElements.size() - 1; menuElements.add(new Button32Padd(Images.arrowUpDown) { public int getSFX() { return SoundsManager.SOUND_CLICK_TOP; } public void actionElement() { if (!InGame.inAnimation) InGame.this.minimapTime = CFG.currentTimeMillis;  InGame.inAnimation = true; InGame.hideAnimation = !InGame.hideAnimation; this.menuElementHover = null; Game.mapBG.requestToDisposeMinimap = true; } public int getPosX() { return CFG.GAME_WIDTH - getWidth() - CFG.PADDING; } public int getPosY() { return InGame.this.getMenuElement(InGame.this.minimapElementID).getPosY() - getHeight() - CFG.PADDING; } public boolean getFlipY() { return (InGame.iMinimapPosY == 0); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get((InGame.iMinimapPosY == 0) ? "HideMinimap" : "ShowMinimap"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements, true); } public boolean getVisible() { return (super.getVisible() && Game.mapBG.getHideMenuZoomOut()); } protected Color getColor(boolean isActive) { if (isActive) return Colors.COLOR_TOP_STATS_ACTIVE;  if (getIsHovered()) return Colors.COLOR_TOP_STATS_HOVER;  return buttonColor; } public int getWidth() { return ImageManager.getImage(this.iconImageID).getWidth() + CFG.PADDING * 2; } }); initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true); iMinimapPosY = initMinimapPosY; if (!CFG.isDesktop() && GameValues.value.MOBILE_HIDE_MINIMAP) { iMinimapPosY = getMenuElement(this.minimapElementID).getHeight(); inAnimation = false; hideAnimation = true; } 
/* 1378 */   } public static int iMinimapPosY = 0; public static boolean inAnimation = false; public static boolean hideAnimation = false; public long minimapTime; public int minimapAnimationTime; public int lastStatElementID; public final int getRightButtonsPadding() { return 0; }
/*      */   
/*      */   public int lastStatElementID2; public int dateElementID; public int plusElementID; public int minusElementID; public int outlinerElementID; public int minimapElementID;
/*      */   public final int getStatsPadding() {
/* 1382 */     return CFG.PADDING * 2;
/*      */   }
/*      */   
/*      */   public static final int getDatePadding() {
/* 1386 */     return CFG.PADDING;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void minimapAnimation() {
/* 1392 */     if (inAnimation) {
/* 1393 */       if (hideAnimation) {
/* 1394 */         if (iMinimapPosY < getMenuElement(this.minimapElementID).getHeight()) {
/* 1395 */           iMinimapPosY = (int)(getMenuElement(this.minimapElementID).getHeight() * (float)(CFG.currentTimeMillis - this.minimapTime) / this.minimapAnimationTime);
/*      */           
/* 1397 */           if (iMinimapPosY > getMenuElement(this.minimapElementID).getHeight()) {
/* 1398 */             iMinimapPosY = getMenuElement(this.minimapElementID).getHeight();
/* 1399 */             inAnimation = false;
/*      */           } 
/*      */         } else {
/*      */           
/* 1403 */           iMinimapPosY = getMenuElement(this.minimapElementID).getHeight();
/* 1404 */           inAnimation = false;
/*      */         }
/*      */       
/*      */       }
/* 1408 */       else if (iMinimapPosY > 0) {
/* 1409 */         iMinimapPosY = (int)(getMenuElement(this.minimapElementID).getHeight() - getMenuElement(this.minimapElementID).getHeight() * (float)(CFG.currentTimeMillis - this.minimapTime) / this.minimapAnimationTime);
/*      */         
/* 1411 */         if (iMinimapPosY < 0) {
/* 1412 */           iMinimapPosY = 0;
/* 1413 */           inAnimation = false;
/*      */         } 
/*      */       } else {
/*      */         
/* 1417 */         iMinimapPosY = 0;
/* 1418 */         inAnimation = false;
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1426 */     minimapAnimation();
/*      */     
/* 1428 */     Image topStats = ImageManager.getImage(Images.topStats);
/*      */     
/* 1430 */     oSB.setColor(Color.WHITE);
/* 1431 */     if (!Game.settingsManager.enableHideSideMenu || Game.menuManager.getVisibleInGame_Court()) {
/* 1432 */       ImageManager.getImage(Images.leftSideBar).draw2(oSB, iTranslateX + Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA, iTranslateY, 
/*      */           
/* 1434 */           ImageManager.getImage(Images.leftSideBar).getWidth(), InGame_CourtOptions2.HEIGHT, false, true);
/*      */     }
/*      */ 
/*      */     
/* 1438 */     topStats.draw2(oSB, ImageManager.getImage(Images.flagBG).getWidth() / 2 + iTranslateX, topBar2PosY + 
/* 1439 */         getMenuElement(this.lastStatElementID2).getHeight() + CFG.PADDING + iTranslateY, 
/* 1440 */         getMenuElement(this.lastStatElementID2).getPosX() + getMenuElement(this.lastStatElementID2).getWidth() + topStatsPadding - ImageManager.getImage(Images.flagBG).getWidth() / 2, topStats
/* 1441 */         .getHeight(), true, false);
/*      */     
/* 1443 */     topStats.draw2(oSB, ImageManager.getImage(Images.flagBG).getWidth() / 2 + iTranslateX, iTranslateY, (getMenuElement(this.lastStatElementID).getVisible() ? (getMenuElement(this.lastStatElementID).getPosX() + getMenuElement(this.lastStatElementID).getWidth()) : (getMenuElement(this.lastStatElementID - 1).getPosX() + getMenuElement(this.lastStatElementID - 1).getWidth())) + topStatsPadding - ImageManager.getImage(Images.flagBG).getWidth() / 2, topStats.getHeight(), true, false);
/*      */ 
/*      */     
/* 1446 */     topStats.draw2(oSB, getMenuElement(this.outlinerElementID).getPosX() - topRightPadding + iTranslateX, iTranslateY, CFG.GAME_WIDTH - getMenuElement(this.outlinerElementID).getPosX() - topRightPadding, topStats.getHeight());
/*      */     
/* 1448 */     int rightBG_X = getMenuElement(this.minusElementID).getPosX() + CFG.PADDING - getDatePadding() - topRightPadding;
/* 1449 */     ImageManager.getImage(Images.topStats2).draw2(oSB, rightBG_X + iTranslateX, iTranslateY, CFG.GAME_WIDTH - rightBG_X, topStats.getHeight());
/*      */     
/* 1451 */     if (Game.gameThread.play) {
/* 1452 */       oSB.setColor(new Color(Colors.COLOR_TEXT_MODIFIER_NEGATIVE.r, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.g, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.b, 0.175F));
/*      */     } else {
/* 1454 */       oSB.setColor(new Color(Colors.COLOR_TEXT_MODIFIER_NEGATIVE.r, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.g, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.b, 0.05F));
/*      */     } 
/*      */     
/* 1457 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, rightBG_X + iTranslateX, iTranslateY, CFG.GAME_WIDTH - rightBG_X, topStats.getHeight(), true, false);
/* 1458 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, rightBG_X + iTranslateX, iTranslateY, CFG.GAME_WIDTH - rightBG_X, topStats.getHeight(), true, false);
/* 1459 */     oSB.setColor(Color.WHITE);
/*      */ 
/*      */     
/* 1462 */     if (getMenuElement(this.minimapElementID).getVisible()) {
/* 1463 */       MenuElement minimap = getMenuElement(this.minimapElementID);
/*      */       
/* 1465 */       Renderer.drawBoxCorner(oSB, minimap.getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, Game.menuManager.getInGame_MapModesPosY() + iTranslateY, CFG.GAME_WIDTH - minimap.getPosX() + Images.boxTitleBORDERWIDTH, CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + Images.boxTitleBORDERWIDTH);
/*      */       
/* 1467 */       ImageManager.getImage(Images.boxBIG_Red).draw2(oSB, minimap.getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, Game.menuManager.getInGame_MapModesPosY() + iTranslateY, minimap.getWidth() + Images.boxTitleBORDERWIDTH, CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + Images.boxTitleBORDERWIDTH);
/*      */       
/* 1469 */       oSB.setColor(new Color(Colors.COLOR_TITLE.r, Colors.COLOR_TITLE.g, Colors.COLOR_TITLE.b, 0.15F));
/* 1470 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, minimap.getPosX() + iTranslateX, minimap.getPosY() - CFG.PADDING * 2 + iTranslateY, minimap.getWidth(), CFG.PADDING * 2, false, true);
/* 1471 */       Images.gradientXY.draw(oSB, minimap.getPosX() + iTranslateX, minimap.getPosY() - CFG.PADDING * 4 + iTranslateY, minimap.getWidth(), CFG.PADDING * 4);
/*      */       
/* 1473 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 1474 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, minimap.getPosX() + iTranslateX, minimap.getPosY() - CFG.PADDING + iTranslateY, minimap.getWidth(), CFG.PADDING, false, true);
/*      */       
/* 1476 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 1477 */       Images.gradientFull.draw(oSB, minimap.getPosX() + iTranslateX, minimap.getPosY() - 2 + iTranslateY, minimap.getWidth(), 1);
/* 1478 */       oSB.setColor(Color.WHITE);
/*      */       
/* 1480 */       ImageManager.getImage(Images.boxBIG).draw2(oSB, minimap.getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, minimap.getPosY() + iTranslateY, minimap.getWidth() + Images.boxTitleBORDERWIDTH, CFG.GAME_HEIGHT - minimap.getPosY(), 0, Images.boxTitleBORDERWIDTH * 2);
/*      */     } 
/*      */     
/* 1483 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */     
/* 1485 */     InGame_OngoingBattles.draw(oSB, iTranslateX, iTranslateY);
/*      */     
/* 1487 */     drawOver.draw(oSB, iTranslateX, iTranslateY);
/*      */     
/* 1489 */     Game.soundsManager.playRandomSounds();
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/* 1494 */     super.onHovered();
/*      */     
/* 1496 */     Game.menuManager.setOrderOfMenu_InGame();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void action1() {
/* 1502 */     CFG.brushTool = false;
/*      */     
/* 1504 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 1505 */       Game.menuManager.getColorPicker().setVisible(false, null);
/*      */     }
/*      */     
/* 1508 */     if (Game.menuManager.getVisibleInGame_Court()) {
/* 1509 */       Game.menuManager.setVisibleInGame_Court(false);
/*      */     } else {
/*      */       
/* 1512 */       InGame_CourtOptions.iActiveID = InGame_CourtOptions2.idCourt;
/* 1513 */       InGame_Court.modeID = 0;
/*      */       
/* 1515 */       InGame_Court.iActiveCivID = Game.player.iCivID;
/* 1516 */       Game.menuManager.rebuildInGame_Court();
/* 1517 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */       
/* 1519 */       Game.setRegroupArmyMode(false);
/*      */       
/* 1521 */       if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35) {
/* 1522 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void action2() {
/* 1528 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 1529 */       Game.menuManager.getColorPicker().setVisible(false, null);
/*      */     }
/*      */     
/* 1532 */     if (Game.menuManager.getVisibleInGame_Budget()) {
/* 1533 */       Game.menuManager.setVisibleInGame_Budget(false);
/*      */     } else {
/*      */       
/* 1536 */       Game.menuManager.rebuildInGame_Budget();
/* 1537 */       Game.menuManager.setVisibleInGame_Budget(true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void action3() {
/* 1542 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 1543 */       Game.menuManager.getColorPicker().setVisible(false, null);
/*      */     }
/*      */     
/* 1546 */     if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 1547 */       Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */     } else {
/*      */       
/* 1550 */       if (Game.menuManager.getVisibleInGame_Armies()) {
/* 1551 */         Game.menuManager.setVisibleInGame_Armies(false);
/*      */       }
/*      */       
/* 1554 */       Game.menuManager.rebuildInGame_RecruitArmy();
/* 1555 */       Game.menuManager.setVisibleInGame_RecruitArmy(true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void action4() {
/* 1560 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 1561 */       Game.menuManager.getColorPicker().setVisible(false, null);
/*      */     }
/*      */     
/* 1564 */     if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 1565 */       Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */     }
/* 1567 */     else if (Game.menuManager.getVisibleInGame_TechnologyChoose() && InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE) {
/* 1568 */       Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */     } else {
/*      */       
/* 1571 */       Game.menuManager.rebuildInGame_TechnologyChoose(false, true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void action5() {
/* 1576 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 1577 */       Game.menuManager.getColorPicker().setVisible(false, null);
/*      */     }
/*      */     
/* 1580 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1581 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/*      */     
/* 1584 */     InGame_Legacies.iActiveCivID = Game.player.iCivID;
/*      */     
/* 1586 */     MainMenu.bgTIME = System.currentTimeMillis();
/* 1587 */     MainMenu.bgTIME_CHANGE = System.currentTimeMillis();
/* 1588 */     MainMenu.bgAlpha = 0.0F;
/*      */     
/* 1590 */     Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME_LEGACIES);
/* 1591 */     Game.menuManager.setOrderOfMenu_InGameLegacies();
/*      */   }
/*      */   
/*      */   public static void action6() {
/* 1595 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 1596 */       Game.menuManager.getColorPicker().setVisible(false, null);
/*      */     }
/*      */     
/* 1599 */     if (Game.menuManager.getVisibleInGame_Civ()) {
/* 1600 */       Game.menuManager.setVisibleInGame_Civ(false);
/*      */     } else {
/*      */       
/* 1603 */       Game.menuManager.rebuildInGame_Civ();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void actionRanking() {
/* 1608 */     if (Game.menuManager.getVisibleInGame_CurrentSituation() && !MenuManager.currentSituationMode) {
/* 1609 */       Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */     } else {
/*      */       
/* 1612 */       InGame_Civ_Compare.civLeft_Rank = -1;
/* 1613 */       InGame_Civ_Compare.civRight_Rank = -1;
/*      */       
/* 1615 */       InGame_Ranking.sSearch = "";
/* 1616 */       Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void actionCurrent() {
/* 1621 */     if ((Game.menuManager.getVisibleInGame_CurrentSituation() && MenuManager.currentSituationMode) || Game.player.currSituation.currentSituationNum == 0) {
/* 1622 */       Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */     } else {
/*      */       
/* 1625 */       Game.menuManager.rebuildInGame_CurrentSituation();
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */



