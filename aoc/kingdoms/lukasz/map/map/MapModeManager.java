/*      */ package aoc.kingdoms.lukasz.map.map;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.plague.Plague;
/*      */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*      */ import aoc.kingdoms.lukasz.map.province.Province;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceHover;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Disease;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Religion;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Terrain;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menusInGame.AllianceSpecial.InGame_AllianceSpecial;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Buildings2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_FormCiv;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_Right;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGoods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGovernment;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightReligion;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ public class MapModeManager {
/*   68 */   public static Color PROVINCE_GREEN = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/*   69 */   public static Color PROVINCE_RED = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*   70 */   public static Color PROVINCE_GRAY = new Color(0.8235294F, 0.8235294F, 0.78431374F, 1.0F);
/*      */   
/*   72 */   public static Color PROVINCE_BLUE = new Color(0.13725491F, 0.37254903F, 0.5882353F, 1.0F);
/*      */   
/*   74 */   public static Color PROVINCE_BLUE2 = new Color(0.0F, 0.23529412F, 0.92156863F, 1.0F);
/*   75 */   public static Color PROVINCE_BLUE2_ALLY = new Color(0.15686275F, 0.3529412F, 0.9019608F, 1.0F);
/*      */   
/*   77 */   public static Color PROVINCE_RED2 = new Color(0.84313726F, 0.0F, 0.0F, 1.0F);
/*   78 */   public static Color PROVINCE_RED2_ALLY = new Color(0.78431374F, 0.19607843F, 0.19607843F, 1.0F);
/*      */   
/*      */   public List<MapMode> lMapModes;
/*   81 */   public int iActiveMapModeID = 0;
/*      */   
/*   83 */   public int MODE_DEFAULT = 0;
/*   84 */   public int MODE_DEFAULT_TERRAIN = -1;
/*   85 */   public int MODE_POPULATION = -1;
/*   86 */   public int MODE_ECONOMY = -1;
/*   87 */   public int MODE_PROVINCE_INCOME = -1;
/*   88 */   public int MODE_PROVINCE_INCOME_HOVER = -1;
/*   89 */   public int MODE_PROVINCE_EXPENSES_HOVER = -1;
/*   90 */   public int MODE_CIV_POPULATION_HOVER = -1;
/*   91 */   public int MODE_CIV_ECONOMY_HOVER = -1;
/*   92 */   public int MODE_PROVINCE_MANPOWER_HOVER_PLAYER = -1;
/*   93 */   public int MODE_PROVINCE_GROWTH_RATE_HOVER = -1;
/*   94 */   public int MODE_PROVINCE_MANPOWER_HOVER = -1;
/*   95 */   public int MODE_PROVINCE_ECONOMY_HOVER = -1;
/*   96 */   public int MODE_PROVINCE_TAX_EFFICIENCY_HOVER = -1;
/*   97 */   public int MODE_PROVINCE_POPULATION_HOVER = -1;
/*   98 */   public int MODE_PROVINCE_RELIGION_HOVER = -1;
/*   99 */   public int MODE_PROVINCE_FORTS_HOVER = -1;
/*  100 */   public int MODE_PROVINCE_PROVINCE_INCOME_HOVER = -1;
/*  101 */   public int MODE_PROVINCE_INFRASTRUCTURE_HOVER = -1;
/*  102 */   public int MODE_PROVINCE_LOOT_HOVER = -1;
/*  103 */   public int MODE_PROVINCE_PROVINCE_VALUE_HOVER = -1;
/*  104 */   public int MODE_PROVINCE_DEVASTATION_HOVER = -1;
/*  105 */   public int MODE_PROVINCE_UNREST_HOVER = -1;
/*  106 */   public int MODE_PROVINCE_TAX = -1;
/*  107 */   public int MODE_TERRAIN = -1;
/*  108 */   public int MODE_GOODS = -1;
/*  109 */   public int MODE_INFRASTRUCTURE = -1;
/*  110 */   public int MODE_WONDERS = -1;
/*  111 */   public int MODE_RELIGION = -1;
/*  112 */   public int MODE_GOVERNMENT = -1;
/*  113 */   public int MODE_DEVASTATION = -1;
/*  114 */   public int MODE_LOOT = -1;
/*  115 */   public int MODE_DEFENSE_LEVEL = -1;
/*  116 */   public int MODE_UNREST = -1;
/*  117 */   public int MODE_DISEASES = -1;
/*      */   
/*  119 */   public int MODE_WARS = -1;
/*  120 */   public int MODE_ALLIANCES = -1;
/*  121 */   public int MODE_DEFENSIVE_PACTS = -1;
/*  122 */   public int MODE_NON_AGGRESSION_PACTS = -1;
/*      */   
/*  124 */   public int MODE_RECRUIT_ARMY = -1;
/*  125 */   public int MODE_NEW_ARMY_CHOOSE_PROVINCE = -1;
/*  126 */   public int MODE_NUKE_CHOOSE_PROVINCE = -1;
/*  127 */   public int MODE_MERCENARIES_CHOOSE_PROVINCE = -1;
/*  128 */   public int MODE_INVEST_IN_ECONOMY = -1;
/*  129 */   public int MODE_INCREASE_TAX_EFFICIENCY = -1;
/*  130 */   public int MODE_INCREASE_MANPOWER = -1;
/*  131 */   public int MODE_MOVE_CAPITAL = -1;
/*      */   
/*  133 */   public int MODE_SELL_PROVINCES = -1;
/*      */   
/*  135 */   public int MODE_COLONIZE_CHOOSE_PROVINCE = -1;
/*      */   
/*  137 */   public int MODE_DEVELOP_INFRASTRUCTURE = -1;
/*      */   
/*  139 */   public int MODE_INCREASE_GROWTH_RATE = -1;
/*      */   
/*  141 */   public int MODE_CIV_STABILITY_HOVER = -1;
/*      */   
/*  143 */   public int MODE_BUILDING = -1;
/*  144 */   public int MODE_CONVERT_RELIGION = -1;
/*  145 */   public int MODE_CORE = -1;
/*      */   
/*  147 */   public int MODE_DIPLOMACY = -1;
/*  148 */   public int MODE_DIPLOMACY_IMPROVE_RELATIONS = -1;
/*  149 */   public int MODE_DIPLOMACY_DAMAGE_RELATIONS = -1;
/*  150 */   public int MODE_DECLARE_WAR = -1;
/*      */   
/*  152 */   public int MODE_FORM_CIV = -1;
/*      */   
/*  154 */   public int MODE_SPECIAL_ALLIANCE_VIEW = -1;
/*      */   
/*  156 */   public int MODE_WAR_VIEW = -1;
/*  157 */   public int MODE_PEACE_VIEW = -1;
/*  158 */   public int MODE_RELEASE_VASSAL = -1;
/*      */ 
/*      */   
/*      */   public static final void updateRightMenu() {
/*  162 */     if (InGame_Right.stateVisible) {
/*  163 */       Game.menuManager.rebuildInGame_Right();
/*  164 */       InGame_Right.lTime = 0L;
/*      */     } else {
/*      */       
/*  167 */       Game.menuManager.setVisibleInGame_Right(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  173 */   public static long lTime = 0L;
/*      */   protected static final int ANIMATION_TIME = 500;
/*  175 */   public static float fAlphaAnimation = 1.0F; public int POPULATION_MAX; public float ECONOMY_MAX; public float TAX_MAX; public float PROVINCE_MANPOWER_MAX; public float PROVINCE_INCOME_MAX;
/*      */   
/*      */   public static final void updateAlpha() {
/*  178 */     if (lTime + 500L > CFG.currentTimeMillis) {
/*  179 */       fAlphaAnimation = Math.min(1.0F, 0.55F + 0.45F * (float)(CFG.currentTimeMillis - lTime) / 500.0F);
/*      */     } else {
/*      */       
/*  182 */       fAlphaAnimation = 1.0F;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final int addMapMode(MapMode nMapMode) {
/* 4979 */     this.lMapModes.add(nMapMode);
/* 4980 */     return this.lMapModes.size() - 1;
/*      */   }
/*      */   
/*      */   public MapModeManager()
/*      */   {
/* 4985 */     this.POPULATION_MAX = 1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4999 */     this.ECONOMY_MAX = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5013 */     this.TAX_MAX = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5027 */     this.PROVINCE_MANPOWER_MAX = 0.0F;
/*      */     
/* 5029 */     this.PROVINCE_INCOME_MAX = 0.0F; this.lMapModes = new ArrayList<>(); this.MODE_DEFAULT = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { if (Game.settingsManager.FBO_PROVINCES) { ProvinceDraw.drawProvinces_Standard_FBO(oSB); } else { ProvinceDraw.drawProvinces_Standard_InGame(oSB); }  }
/*      */           },  new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) { Game.provinceHover_Informations = null; return; }  if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UncolonizedLand"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.activeArmySize > 0 && Game.getProvince(Game.iHoveredProvinceID).getFortLevel() > 0) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + Game.getProvince(Game.iHoveredProvinceID).getFortLevel(), Images.fort, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  if (CFG.debugMode) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("ID: ", "" + Game.iHoveredProvinceID, Images.provinces, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Civ ID: ", "" + Game.getProvince(Game.iHoveredProvinceID).getCivID(), Images.council, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { boolean addOnce = true; int days = 0; for (int i = 0; i < Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getArmyRecruitSize(); i++) { for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).size(); j++) { if (Game.iHoveredProvinceID == ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).provinceID) { if (addOnce) { addOnce = false; nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), 0, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).armyID)).Name + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", days + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); days += ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft; }  }  }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }
/*      */         ) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } }
/* 5032 */       ); this.MODE_DIPLOMACY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.updateDiplomacyProvinceColor(true); ProvinceDraw.drawProvinces_Diplomacy(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SeaProvince"), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UncolonizedLand"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(Game.iHoveredProvinceID).getCivID(), Game.getProvince(Game.iHoveredProvinceID).getProvinceName())); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == MapModeManager.diplomacyActiveCivID) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getNumOfProvinces()), Images.provinces, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (DiplomacyManager.isAtWar(MapModeManager.diplomacyActiveCivID, Game.getProvince(Game.iHoveredProvinceID).getCivID())) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AtWar"), "", Images.war, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { int tempRelation = (int)(Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.iHoveredProvinceID).getCivID()); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", ((tempRelation > 0) ? "+" : "") + CFG.getPrecision2(tempRelation, 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color(tempRelation))); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getPuppetOfCivID() == MapModeManager.diplomacyActiveCivID) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get(Game_Ages.getVassal()), "", Images.vassal, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (Game.getCiv(MapModeManager.diplomacyActiveCivID).getPuppetOfCivID() == Game.getProvince(Game.iHoveredProvinceID).getCivID()) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get(Game_Ages.getLord()), "", Images.vassal, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.alliance.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Alliance"), "", Images.alliance, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.defensivePact.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefensivePact"), "", Images.defensivePact, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.truce.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Truce"), "", Images.truce, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.guarantee.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GuaranteeIndependence"), "", Images.guaranteeIndependence, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.guaranteeByCivID.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GuaranteeTheirIndependence"), "", Images.guaranteeIndependence, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("NonAggressionPact"), "", Images.nonAggression, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryAccess"), "", Images.militaryAccess, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.militaryAccess.containsKey(Integer.valueOf(MapModeManager.diplomacyActiveCivID))) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GivesMilitaryAccess"), "", Images.militaryAccess2, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  if ((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).inAllianceSize > 0) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); for (int i = 0; i < (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).inAllianceSize; i++) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).inAlliance.get(i)).intValue())).Name_Alliance), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.diplomacyColorsPosX = -777777; MapModeManager.diplomacyColorsPosY = -777777; MapModeManager.diplomacyScale = -777.0F; MapModeManager.diplomacyActiveCivID = -777; } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_DIPLOMACY_IMPROVE_RELATIONS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_DiplomacyRelations(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && Game.getProvince(Game.iHoveredProvinceID).getCivID() != Game.player.iCivID) { Game.provinceHover_Informations = InGame_Civ.getHoverBetweenCivilizations(Game.getProvince(Game.iHoveredProvinceID).getCivID(), Game.player.iCivID, true, false); return; }  List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.mapCities.updateCapitalCityName(); } public void disableViewAction() { super.disableViewAction(); Game.mapCities.updateCapitalCityName(); } }); this.MODE_DIPLOMACY_DAMAGE_RELATIONS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_DiplomacyRelations(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && Game.getProvince(Game.iHoveredProvinceID).getCivID() != Game.player.iCivID) { Game.provinceHover_Informations = InGame_Civ.getHoverBetweenCivilizations(Game.getProvince(Game.iHoveredProvinceID).getCivID(), Game.player.iCivID, true, false); return; }  List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.mapCities.updateCapitalCityName(); } public void disableViewAction() { super.disableViewAction(); Game.mapCities.updateCapitalCityName(); } }); this.MODE_DECLARE_WAR = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_DeclareWar(oSB); if (!Game.menuManager.getVisibleDeclareWar()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); ProvinceDraw.buildBiggestCitiesLines_Province(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(InGame_DeclareWar.iCivID).getCapitalProvinceID()); try { List<Integer> alliesLeft = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, InGame_DeclareWar.iCivID); List<Integer> alliesRight = DiplomacyManager.declareWar_AlliesDefender(InGame_DeclareWar.iCivID, Game.player.iCivID); int i; for (i = 0; i < Game.getCivsSize(); i++) { (Game.getCiv(i)).warView_ParticipatesInWar = false; (Game.getCiv(i)).warView_IsAggressor = false; }  for (i = alliesLeft.size() - 1; i >= 0; i--) (Game.getCiv(((Integer)alliesLeft.get(i)).intValue())).warView_IsAggressor = true;  for (i = alliesRight.size() - 1; i >= 0; i--) (Game.getCiv(((Integer)alliesRight.get(i)).intValue())).warView_ParticipatesInWar = true;  } catch (Exception exception) {} } public void disableViewAction() { super.disableViewAction(); if (!Game.menuManager.getVisibleInGame_Civ()) ProvinceDraw.clearBiggestCities();  } }); this.MODE_WARS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_CurrentWars(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_ALLIANCES = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_Alliances(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName(), Colors.HOVER_GOLD)); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); }  nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && !(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.alliance.isEmpty()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.alliance.entrySet().iterator(); while (it.hasNext()) { Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(tData.iCivID).getCivName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(tData.iCivID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_DEFENSIVE_PACTS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_DefensivePacts(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName(), Colors.HOVER_GOLD)); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); }  nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && !(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.defensivePact.isEmpty()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.defensivePact.entrySet().iterator(); while (it.hasNext()) { Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(tData.iCivID).getCivName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(tData.iCivID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_NON_AGGRESSION_PACTS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_NonAggressionPacts(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName(), Colors.HOVER_GOLD)); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); }  nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && !(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.nonAggressionPact.isEmpty()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.nonAggressionPact.entrySet().iterator(); while (it.hasNext()) { Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(tData.iCivID).getCivName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(tData.iCivID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_NUKE_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_Nuke(oSB); if (!Game.menuManager.getVisibleInGame_Nukes()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); Game.setCursorNuke(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_SELL_PROVINCES = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { if (Game.settingsManager.FBO_PROVINCES) { ProvinceDraw.drawProvinces_Standard_FBO(oSB); } else { ProvinceDraw.drawProvinces_Standard_InGame(oSB); }  if (!Game.menuManager.getVisibleSellProvince()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); Game.player.fog.buildFogOfWar(Game.player.iCivID); } }); this.MODE_COLONIZE_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_Colonize(oSB); if (!Game.menuManager.getVisibleInGame_Court()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); Game.setCursorPopulationGrowth(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_FORM_CIV = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_FormCiv(oSB); if (!Game.menuManager.getVisibleFormCiv()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); try { for (int i = 0; i < Game.getProvincesSize(); i++) (Game.getProvince(i)).drawInMapMode = ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(InGame_FormCiv.formCivID)).Provinces.contains(Integer.valueOf(i));  } catch (Exception ex) { CFG.exceptionStack(ex); }  ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_SPECIAL_ALLIANCE_VIEW = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_SpecialAlliance_View(oSB); if (!Game.menuManager.getVisible_SpecialAlliance()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); MapModeManager.this.updateSpecialAllianceView(); } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_WAR_VIEW = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_WarView(oSB); if (!Game.menuManager.getVisibleInGame_War()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); MapModeManager.this.updateWarView(InGame_War.key); } public void disableViewAction() { super.disableViewAction(); if (!Game.menuManager.getVisibleInGame_Civ()) ProvinceDraw.clearBiggestCities();  if (Game.menuManager.getVisibleInGame_War()) Game.menuManager.setVisibleInGame_War(false);  } }); this.MODE_PEACE_VIEW = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_Peace(oSB); if (!Game.menuManager.getVisibleInGame_Peace()) MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);  } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getProvince(Game.iHoveredProvinceID)).peaceTreatyIsToTake) { if (Game.getProvince(Game.iHoveredProvinceID).getResourceID() >= 0) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(Game.getProvince(Game.iHoveredProvinceID).getResourceID()), "", Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue <= Game.player.peaceTreaty.fScore) ? Colors.HOVER_GOLD : Colors.HOVER_NEGATIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.iHoveredProvinceID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); MapModeManager.this.updatePeaceView(InGame_War.key); } public void disableViewAction() { super.disableViewAction(); CFG.brushTool = false; Renderer.drawArmyInProvince = true; if (Game.menuManager.getVisibleInGame_Peace()) Game.menuManager.setVisibleInGame_Peace(false);  } }); this.MODE_RELEASE_VASSAL = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawProvinces_ReleaseVassal(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } public void disableViewAction() { super.disableViewAction(); CFG.brushTool = false; Renderer.drawArmyInProvince = true; } }); this.MODE_DEFAULT_TERRAIN = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { ProvinceDraw.drawOccupiedProvinces(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nData.add(new MenuElement_HoverElement_Type_Terrain(Game.getProvince(Game.iHoveredProvinceID).getTerrainID(), Game.iHoveredProvinceID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { boolean addOnce = true; int days = 0; for (int i = 0; i < Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getArmyRecruitSize(); i++) { for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).size(); j++) { if (Game.iHoveredProvinceID == ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).provinceID) { if (addOnce) { addOnce = false; nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), 0, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).armyID)).Name + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", days + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); days += ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft; }  }  }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); ProvinceDraw.updateDrawProvinces_Standard(); } }); this.MODE_POPULATION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getProvince(Game.iHoveredProvinceID).getPopulationTotal()), Colors.COLOR_POPULATION)); nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.updateMaxPopulation(); for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince()) (Game.getProvince(i)).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(i).getPopulationTotal() / MapModeManager.this.POPULATION_MAX * 100.0F), 1.0F);  }  Game.menuManager.rebuildInGame_RightPopulation(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_ECONOMY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getEconomyWithBonuses(), 100), Colors.COLOR_TEXT_ECONOMY)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.updateMaxEconomy(); for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince()) (Game.getProvince(i)).provinceColor = Colors.getEconomyColor((int)(Game.getProvince(i).getEconomyWithBonuses() / MapModeManager.this.ECONOMY_MAX * 100.0F), 1.0F);  }  Game.menuManager.rebuildInGame_RightEconomy(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_UNREST = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Unrest") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getRevulutionaryRisk(), 100) + "%", (Game.getProvince(Game.iHoveredProvinceID).getRevulutionaryRisk() == 0.0F) ? Colors.HOVER_NEUTRAL : Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.revolutionRisk, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince()) if (Game.getProvince(i).getRevulutionaryRisk() < 0.5F) { (Game.getProvince(i)).provinceColor = MapModeManager.PROVINCE_GRAY; } else { (Game.getProvince(i)).provinceColor = Colors.getProvinceRedColor((int)(Game.getProvince(i).getRevulutionaryRisk() / 50.0F * 100.0F), 1.0F); }   }  } public void disableViewAction() { super.disableViewAction(); } }); this.MODE_PROVINCE_TAX = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getTaxEfficiencyWithBonuses(), 100) + "%", Colors.COLOR_TEXT_ECONOMY)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.updateMaxTax(); for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince()) (Game.getProvince(i)).provinceColor = Colors.getProvinceTaxColor((int)(Game.getProvince(i).getTaxEfficiencyWithBonuses() / MapModeManager.this.TAX_MAX * 100.0F), 1.0F);  }  Game.menuManager.rebuildInGame_RightTaxEfficiency(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_DEVASTATION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { oSB.setColor(Colors.getProvinceDevastationColor((int)(Game.getProvince(Game.getProvinceInViewID(i)).getDevastation() / GameValues.siege.DEVASTATION_MAX * 100.0F), fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { oSB.setColor(Colors.getProvinceDevastationColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i)).getDevastation() / GameValues.siege.DEVASTATION_MAX * 100.0F), fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getDevastation() * 100.0F, 100) + "%", Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } }); this.MODE_LOOT = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { oSB.setColor(Colors.getProvinceLootColor((int)(Game.getProvince(Game.getProvinceInViewID(i)).getLoot() * 100.0F), fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { oSB.setColor(Colors.getProvinceLootColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i)).getLoot() * 100.0F), fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Loot") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getLoot() * 100.0F, 100) + "%", Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.loot, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Gold") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getLootValue(Game.iHoveredProvinceID), 100), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } }); this.MODE_DEFENSE_LEVEL = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getFortLevel() == 0) { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); } else { oSB.setColor(new Color(Colors.COLOR_PROVINCE_DEFENSE.r, Colors.COLOR_PROVINCE_DEFENSE.g, Colors.COLOR_PROVINCE_DEFENSE.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getFortLevel() == 0) { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); } else { oSB.setColor(new Color(Colors.COLOR_PROVINCE_DEFENSE.r, Colors.COLOR_PROVINCE_DEFENSE.g, Colors.COLOR_PROVINCE_DEFENSE.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + Game.getProvince(Game.iHoveredProvinceID).getFortLevel(), Images.fort, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } }); this.MODE_DISEASES = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { try { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if ((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague != null) { oSB.setColor(new Color(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague.id)).fR, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague.id)).fG, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague.id)).fB, fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague != null) { oSB.setColor(new Color(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague.id)).fR, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague.id)).fG, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague.id)).fB, fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  }  ProvinceDraw.drawOccupiedProvinces(oSB); } catch (Exception ex) { CFG.exceptionStack(ex); }  } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getProvince(Game.iHoveredProvinceID)).provincePlague != null) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Disease") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.iHoveredProvinceID)).provincePlague.id)).sName, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Disease(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.iHoveredProvinceID)).provincePlague.id)).iImageID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Deaths") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (Game.getProvince(Game.iHoveredProvinceID)).provincePlague.deaths), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.mapBG.updateActiveMapBGShader(); Renderer.drawArmyInProvince = false; ProvinceDrawDetails.updateDrawProvinceDetails_Diseases(); } public void disableViewAction() { super.disableViewAction(); Game.mapBG.updateActiveMapBGShader(); Renderer.drawArmyInProvince = true; } }); this.MODE_INFRASTRUCTURE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { oSB.setColor(Colors.getEconomyColor((int)(Game.getProvince(Game.getProvinceInViewID(i)).getInfrastructure() / GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL * 100.0F), fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { oSB.setColor(Colors.getEconomyColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i)).getInfrastructure() / GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL * 100.0F), fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Infrastructure") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getInfrastructure() + " / " + (Game.getProvince(Game.iHoveredProvinceID)).iInfrastructureMax, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.menuManager.rebuildInGame_RightInfrastructure(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_GOVERNMENT = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) { oSB.setColor(new Color((Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[0], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[1], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) { oSB.setColor(new Color((Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[0], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[1], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  }  } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getIdeologyID())).Name, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); InGame_RightGovernment.iGovID = -1; Game.menuManager.rebuildInGame_RightGovernment(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_RELIGION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) { oSB.setColor(new Color((Game.religionManager.getReligion(Game.getProvince(Game.getProvinceInViewID(i)).getReligion())).Color[0], (Game.religionManager.getReligion(Game.getProvince(Game.getProvinceInViewID(i)).getReligion())).Color[1], (Game.religionManager.getReligion(Game.getProvince(Game.getProvinceInViewID(i)).getReligion())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) { oSB.setColor(new Color((Game.religionManager.getReligion(Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion())).Color[0], (Game.religionManager.getReligion(Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion())).Color[1], (Game.religionManager.getReligion(Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  }  oSB.setShader(Renderer.shaderAlpha_Pattern); for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);  }  oSB.setShader(Renderer.shaderDefault); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Religion(Game.getProvince(Game.iHoveredProvinceID).getReligion(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); InGame_RightReligion.iReligionID = -1; Game.menuManager.rebuildInGame_RightReligion(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_PROVINCE_INCOME_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover_Player(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_INCOME_MAX = 0.15F; int i; for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceIncome() > MapModeManager.this.PROVINCE_INCOME_MAX) MapModeManager.this.PROVINCE_INCOME_MAX = Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceIncome();  }  MapModeManager.this.PROVINCE_INCOME_MAX *= 0.95F; for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.getProvinceIncomeColor((int)(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceIncome() / MapModeManager.this.PROVINCE_INCOME_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_EXPENSES_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_INCOME_MAX = 0.025F; int i; for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) { if ((Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).fProvinceMaintenance > MapModeManager.this.PROVINCE_INCOME_MAX) MapModeManager.this.PROVINCE_INCOME_MAX = (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).fProvinceMaintenance;  }  MapModeManager.this.PROVINCE_INCOME_MAX *= 0.95F; for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.getProvinceRedColor((int)((Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).fProvinceMaintenance / MapModeManager.this.PROVINCE_INCOME_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_CIV_POPULATION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.updateDiplomacyProvinceColor(false); ProvinceDraw.drawProvinces_Diplomacy_Hover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.POPULATION_MAX = 1; int civID = MapModeManager.diplomacyActiveCivID; int i; for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal() > MapModeManager.this.POPULATION_MAX) MapModeManager.this.POPULATION_MAX = Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal();  }  MapModeManager.this.POPULATION_MAX = (int)(MapModeManager.this.POPULATION_MAX * 0.95F); for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(civID).getProvinceID(i))).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal() / MapModeManager.this.POPULATION_MAX * 100.0F), 1.0F);  MapModeManager.lTime = 0L; } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_CIV_ECONOMY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.updateDiplomacyProvinceColor(false); ProvinceDraw.drawProvinces_Diplomacy_Hover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.ECONOMY_MAX = 1.0F; int civID = MapModeManager.diplomacyActiveCivID; int i; for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getEconomyWithBonuses() > MapModeManager.this.ECONOMY_MAX) MapModeManager.this.ECONOMY_MAX = Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getEconomyWithBonuses();  }  MapModeManager.this.ECONOMY_MAX *= 0.95F; for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(civID).getProvinceID(i))).provinceColor = Colors.getEconomyColor((int)(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getEconomyWithBonuses() / MapModeManager.this.ECONOMY_MAX * 100.0F), 1.0F);  MapModeManager.lTime = 0L; } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_MANPOWER_HOVER_PLAYER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover_Player(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F; int i; for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) { if (Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(Game.player.iCivID).getProvinceID(i)) > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(Game.player.iCivID).getProvinceID(i));  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.getProvinceManpowerColor((int)(Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(Game.player.iCivID).getProvinceID(i)) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_CIV_STABILITY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) { if (!(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).haveACore || Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getCivID()).getReligionID()) { (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.HOVER_NEGATIVE; } else { (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = (Game.getCiv(Game.player.iCivID)).civColorMap; }  }  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_UNREST_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; for (int i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getRevulutionaryRisk() < 0.5F) { (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = MapModeManager.PROVINCE_GRAY; } else { (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceRedColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getRevulutionaryRisk() / 50.0F * 100.0F), 1.0F); }  }  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_MANPOWER_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(activeCivID).getProvinceID(i)) > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(activeCivID).getProvinceID(i));  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceManpowerColor((int)(Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(activeCivID).getProvinceID(i)) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_TAX_EFFICIENCY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceTaxColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_ECONOMY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getEconomyWithBonuses() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getEconomyWithBonuses();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceEconomyColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getEconomyWithBonuses() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_FORTS_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getFortLevel() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getFortLevel();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceFortColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getFortLevel() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_PROVINCE_INCOME_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getProvinceIncome() - (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceMaintenance > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getProvinceIncome() - (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceMaintenance;  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceIncomeColor((int)((Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getProvinceIncome() - (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceMaintenance) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_INFRASTRUCTURE_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getInfrastructure() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getInfrastructure();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceInfrastructureColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getInfrastructure() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_PROVINCE_VALUE_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if ((Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceValue > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceValue;  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceProvinceValueColor((int)((Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceValue / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_LOOT_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getLootValue(Game.getCiv(activeCivID).getProvinceID(i)) > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getLootValue(Game.getCiv(activeCivID).getProvinceID(i));  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceLootColor((int)(Game.getLootValue(Game.getCiv(activeCivID).getProvinceID(i)) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_DEVASTATION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getDevastation() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getDevastation();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceDevastationColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getDevastation() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_GROWTH_RATE_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getGrowthRateWithBonuses() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getGrowthRateWithBonuses();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getGrowthRateWithBonuses() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_POPULATION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { MapModeManager.drawProvinces_DefaultHover(oSB); } }, new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.PROVINCE_MANPOWER_MAX = 1.0F; int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; int i; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) { if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getPopulationTotal() > MapModeManager.this.PROVINCE_MANPOWER_MAX) MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getPopulationTotal();  }  MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F; for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getPopulationTotal() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_RELIGION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; MapModeManager.drawProvinces_DefaultHover(oSB); oSB.setShader(Renderer.shaderAlpha_Pattern); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0 && Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == activeCivID && Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0 && Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == activeCivID && Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);  }  oSB.setShader(Renderer.shaderDefault); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default(); } }) { public void enableViewAction() { super.enableViewAction(); int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID; for (int i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = new Color((Game.religionManager.getReligion(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getReligion())).Color[0], (Game.religionManager.getReligion(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getReligion())).Color[1], (Game.religionManager.getReligion(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getReligion())).Color[2], 1.0F);  } public void disableViewAction() { super.disableViewAction(); MapModeManager.lTime = 0L; } }); this.MODE_PROVINCE_INCOME = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha; oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceIncome") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getProvinceIncome(), 100), Colors.COLOR_TEXT_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); MapModeManager.this.updateMaxProvinceIncome(); for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince()) (Game.getProvince(i)).provinceColor = Colors.getProvinceIncomeColor((int)(Game.getProvince(i).getProvinceIncome() / MapModeManager.this.PROVINCE_INCOME_MAX * 100.0F), 1.0F);  }  Game.menuManager.rebuildInGame_RightProvinceIncome(); } public void disableViewAction() { super.disableViewAction(); MapModeManager.updateRightMenu(); } }); this.MODE_NEW_ARMY_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { Province province = Game.getProvince(Game.getProvinceInViewID(i)); if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  province.drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { Province province = Game.getProvince(Game.getExtraProvinceInViewID(i)); if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  province.drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) { Game.setCursorRecruit(); } else { Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.setCursorRecruit(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_MERCENARIES_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { Game.setCursorRecruit(); } else { Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.setCursorRecruit(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_RECRUIT_ARMY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); boolean canRecruit = ((Game.getCiv(Game.player.iCivID)).fGold >= Game.armyRecruit.cost); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { Province province = Game.getProvince(Game.getProvinceInViewID(i)); if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) { if (province.isOccupied() || !canRecruit) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (province.provBonuses.RecruitArmyCostInProvince != 0.0F) { float fArmyCost = province.provBonuses.RecruitArmyCostInProvince / 35.0F; oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r + MapModeManager.PROVINCE_GREEN.r * fArmyCost, MapModeManager.PROVINCE_GREEN.g + MapModeManager.PROVINCE_GREEN.g * fArmyCost, MapModeManager.PROVINCE_GREEN.b + MapModeManager.PROVINCE_GREEN.b * fArmyCost, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  province.drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { Province province = Game.getProvince(Game.getExtraProvinceInViewID(i)); if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) { if (province.isOccupied() || !canRecruit) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (province.provBonuses.RecruitArmyCostInProvince != 0.0F) { float fArmyCost = province.provBonuses.RecruitArmyCostInProvince / 35.0F; oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r + MapModeManager.PROVINCE_GREEN.r * fArmyCost, MapModeManager.PROVINCE_GREEN.g + MapModeManager.PROVINCE_GREEN.g * fArmyCost, MapModeManager.PROVINCE_GREEN.b + MapModeManager.PROVINCE_GREEN.b * fArmyCost, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  province.drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) { float fCost = ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iHoveredProvinceID, Game.armyRecruit.unitID, Game.armyRecruit.armyID); int iTime = ArmyManager.getRecruitmentTime(Game.player.iCivID, Game.iHoveredProvinceID, Game.armyRecruit.unitID, Game.armyRecruit.armyID); if ((Game.getCiv(Game.player.iCivID)).fGold >= fCost) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToRecruit") + ": ")); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(Game.armyRecruit.unitID)).get(Game.armyRecruit.armyID)).Name, Colors.COLOR_TEXT_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + Game.armyRecruit.cost, Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fCost, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + iTime, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total >= (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total) + " / " + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyRecruitmentCost") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total) + " / " + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if ((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyRecruitmentCostInProvince") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text((((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince, 100) + "%", CFG.FONT_BOLD_SMALL, ((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToRecruitXRegiments", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CtrlClickToRecruitXRegimentsInASingleProvince", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  Game.setCursorRecruit(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { boolean addOnce = true; int days = 0; for (int i = 0; i < Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getArmyRecruitSize(); i++) { for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).size(); j++) { if (Game.iHoveredProvinceID == ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).provinceID) { if (addOnce) { addOnce = false; nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), 0, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).armyID)).Name + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", days + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); days += ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft; }  }  }  }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.setCursorRecruit(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } public void playSFX_ProvinceClick() {} }); this.MODE_TERRAIN = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * 1.5F * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[0], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[1], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[0], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[1], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.iHoveredProvinceID).getTerrainID())).Name, Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Terrain(Game.getProvince(Game.iHoveredProvinceID).getTerrainID(), Game.iHoveredProvinceID, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  } catch (Exception exception) {} Game.provinceHover_Informations = null; } })); this.MODE_GOODS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); if ((Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getResourceID() >= 0) || InGame_RightGoods.iActiveResID >= 0) { int resID = 0; if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getResourceID() >= 0) { resID = Game.getProvince(Game.iActiveProvince).getResourceID(); } else { resID = InGame_RightGoods.iActiveResID; }  int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getResourceID() == resID) { oSB.setColor(new Color(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[0], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[1], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID() == resID) { oSB.setColor(new Color(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[0], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[1], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[2], fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  }  } else { int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getProvinceInViewID(i)).getResourceID() >= 0) { oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha)); Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID() >= 0) { oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha)); Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  }  }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.iHoveredProvinceID).getResourceID())).Name, Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); InGame_RightGoods.iActiveResID = -1; Game.menuManager.rebuildInGame_RightGoods(); Renderer.drawArmyInProvince = false; ProvinceDrawDetails.updateDrawProvinceDetails_Goods(); } public void disableViewAction() { super.disableViewAction(); Renderer.drawArmyInProvince = true; MapModeManager.updateRightMenu(); } }); this.MODE_WONDERS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if ((Game.getProvince(Game.getProvinceInViewID(i))).wonderID >= 0) { if (Game.getProvince(Game.getProvinceInViewID(i)).getWonderBuilt()) { oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha)); } else { oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).wonderID >= 0) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getWonderBuilt()) { oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha)); } else { oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0 && (Game.getProvince(Game.iHoveredProvinceID)).wonderID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID())); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Wonder") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(Game.iHoveredProvinceID)).wonderID)).Name, Colors.COLOR_TEXT_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Renderer.drawArmyInProvince = false; ProvinceDrawDetails.updateDrawProvinceDetails_Wonders(); Game.menuManager.rebuildInGame_RightWonders(); } public void disableViewAction() { super.disableViewAction(); Renderer.drawArmyInProvince = true; if (Game.menuManager.getVisibleInGame_Wonder()) Game.menuManager.setVisibleInGame_Wonder(false);  MapModeManager.updateRightMenu(); } }); this.MODE_INVEST_IN_ECONOMY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getInvestCost(Game.getProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getProvinceInViewID(i)) || Game.canInvestInEconomy(Game.getProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceInvestSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceInvestSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceInvestSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getInvestCost(Game.getExtraProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getExtraProvinceInViewID(i)) || Game.canInvestInEconomy(Game.getExtraProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceInvestSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceInvestSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceInvestSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() {} }) { public void enableViewAction() { super.enableViewAction(); Renderer.drawArmyInProvince = false; ProvinceDrawDetails.updateDrawProvinceDetails_Goods_InvestInEconomy(); } public void disableViewAction() { super.disableViewAction(); Renderer.drawArmyInProvince = true; Game.setCursorDefault(); } }); this.MODE_DEVELOP_INFRASTRUCTURE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getDevelopInfrastructureCost(Game.getProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getDevelopInfrastructureCostLegacy(Game.getProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceDevelopInfrastructureSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceDevelopInfrastructureSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceDevelopInfrastructureSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getDevelopInfrastructureCost(Game.getExtraProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getDevelopInfrastructureCostLegacy(Game.getExtraProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceDevelopInfrastructureSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceDevelopInfrastructureSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceDevelopInfrastructureSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.iHoveredProvinceID)).iInfrastructureMax > Game.getProvince(Game.iHoveredProvinceID).getInfrastructure() + (Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize) if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getDevelopInfrastructureCost(Game.iHoveredProvinceID)) { if ((Game.getCiv(Game.player.iCivID)).fLegacy >= Game.getDevelopInfrastructureCostLegacy(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToDevelopInfrastructure"), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.infrastructureUp, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorInfrastructure(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientLegacy") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDevelopInfrastructureCostLegacy(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDevelopInfrastructureCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Infrastructure") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getInfrastructure() + " / " + (Game.getProvince(Game.iHoveredProvinceID)).iInfrastructureMax, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize > 1) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); int tDays = 0; for (int i = 0; i < (Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize; i++) tDays += ((ProvinceInvest)(Game.getProvince(Game.iHoveredProvinceID)).provinceDevelopInfrastructureDaysLeft.get(i)).daysLeft;  nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_INCREASE_TAX_EFFICIENCY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseTaxEfficiencyCost(Game.getProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseTaxEfficiencyCost(Game.getExtraProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getExtraProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getIncreaseTaxEfficiencyCost(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreaseLocalTaxEfficiency"), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getTaxEfficiencyWithBonuses(), 100) + "%", Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceIncreaseTaxEfficiencySize > 1) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); int tDays = 0; for (int i = 0; i < (Game.getProvince(Game.iHoveredProvinceID)).iProvinceIncreaseTaxEfficiencySize; i++) tDays += ((ProvinceInvest)(Game.getProvince(Game.iHoveredProvinceID)).provinceIncreasTaxEfficiencyDaysLeft.get(i)).daysLeft;  nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceIncreaseTaxEfficiencySize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToIncreaseTaxationEfficiencyXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  Game.setCursorTax(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_INCREASE_GROWTH_RATE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseGrowthRateCost(Game.getProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseGrowthRateCost(Game.getExtraProvinceInViewID(i))) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getIncreaseGrowthRateCost(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreasePopulationGrowthRate"), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationGrowth, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorPopulationGrowth(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getGrowthRateWithBonuses(), 10) + "%", Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToIncreaseGrowthRateXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_INCREASE_MANPOWER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseManpowerSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseManpowerSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseManpowerSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseManpowerSize == 1) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha)); } else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseManpowerSize > 0) { oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseManpowerSize - 1), fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseManpowerCost(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientLegacy") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreaseManpower"), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalManpowerLevel") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getManpower(), 100), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (CFG.isDesktop()) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToIncreaseManpowerXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); }  Game.setCursorRecruit(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_MOVE_CAPITAL = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || Game.getProvinceInViewID(i) == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || Game.getExtraProvinceInViewID(i) == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MoveCapitalTo") + ": ")); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), (Game.iHoveredProvinceID == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.capital.MOVE_CAPITAL_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorPlus(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_CONVERT_RELIGION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.getProvinceInViewID(i))).religionConversion != null) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getProvinceInViewID(i))).religionConversion.daysLeft / (Game.getProvince(Game.getProvinceInViewID(i))).religionConversion.investTime * 100.0F), 100, fProvinceAlpha)); } else if (Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).religionConversion != null) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getExtraProvinceInViewID(i))).religionConversion.daysLeft / (Game.getProvince(Game.getExtraProvinceInViewID(i))).religionConversion.investTime * 100.0F), 100, fProvinceAlpha)); } else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  oSB.setShader(Renderer.shaderAlpha_Pattern); for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);  }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);  }  oSB.setShader(Renderer.shaderDefault); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.iHoveredProvinceID)).religionConversion != null) { nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ReligionConversionProgress") + ": ", CFG.FONT_BOLD)); nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(((Game.getProvince(Game.iHoveredProvinceID)).religionConversion.investTime - (Game.getProvince(Game.iHoveredProvinceID)).religionConversion.daysLeft) / (Game.getProvince(Game.iHoveredProvinceID)).religionConversion.investTime * 100.0F, 10) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ReligionTitle(Game.getCiv(Game.player.iCivID).getReligionID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorReligion(); } else if (Game.getProvince(Game.iHoveredProvinceID).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) { if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.religionManager.getReligionConversionCost(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConvertReligion"), Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Religion(Game.getCiv(Game.player.iCivID).getReligionID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.iHoveredProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ReligionConversionTime") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", Game.religionManager.getReligionConversionTime(Game.iHoveredProvinceID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorReligion(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Religion(Game.getProvince(Game.iHoveredProvinceID).getReligion(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_CORE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.getProvinceInViewID(i))).coreCreation != null) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getProvinceInViewID(i))).coreCreation.daysLeft / (Game.getProvince(Game.getProvinceInViewID(i))).coreCreation.investTime * 100.0F), 100, fProvinceAlpha)); } else if (!Game.getProvince(Game.getProvinceInViewID(i)).haveACore(Game.player.iCivID)) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation != null) { oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation.daysLeft / (Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation.investTime * 100.0F), 100, fProvinceAlpha)); } else if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).haveACore(Game.player.iCivID)) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if ((Game.getProvince(Game.iHoveredProvinceID)).coreCreation != null) { nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_BOLD)); nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(((Game.getProvince(Game.iHoveredProvinceID)).coreCreation.investTime - (Game.getProvince(Game.iHoveredProvinceID)).coreCreation.daysLeft) / (Game.getProvince(Game.iHoveredProvinceID)).coreCreation.investTime * 100.0F, 10) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.core, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorCore(); } else if (!Game.getProvince(Game.iHoveredProvinceID).haveACore(Game.player.iCivID)) { if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getCoreCreationCost(Game.iHoveredProvinceID)) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AddCore"), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCoreCreationCost(Game.iHoveredProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", Game.getCoreCreationTime(Game.iHoveredProvinceID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorCore(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCoreCreationCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception exception) {} Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); } }); this.MODE_BUILDING = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces() { public void draw(SpriteBatch oSB) { try { float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation; ProvinceDraw.drawWastelandProvinces(oSB); int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getProvinceInViewID(i)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha)); } else if (Game.getProvince(Game.getProvinceInViewID(i)).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE.r, MapModeManager.PROVINCE_BLUE.g, MapModeManager.PROVINCE_BLUE.b, fProvinceAlpha)); } else if (Game.getProvince(Game.getProvinceInViewID(i)).getBuildingsLimit_FreeSlots() <= 0) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(Game.getProvinceInViewID(i)).getLevelOfPort() < 0) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.getProvinceInViewID(i)).getResourceID()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getBuildingConstructionCost(Game.player.iCivID, Game.getProvinceInViewID(i), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB); }  for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) { if (Game.getProvince(Game.getExtraProvinceInViewID(i)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha)); } else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE.r, MapModeManager.PROVINCE_BLUE.g, MapModeManager.PROVINCE_BLUE.b, fProvinceAlpha)); } else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getBuildingsLimit_FreeSlots() <= 0) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(Game.getExtraProvinceInViewID(i)).getLevelOfPort() < 0) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID()) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getBuildingConstructionCost(Game.player.iCivID, Game.getExtraProvinceInViewID(i), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha)); } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha)); }  } else { oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha)); }  Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB); }  ProvinceDraw.drawOccupiedProvinces(oSB); } catch (Exception ex) { MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT); }  } }new ProvinceHover.ProvinceHoverBuild() { public void build() { try { if (Game.iHoveredProvinceID >= 0) { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) { if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.iHoveredProvinceID).getResourceID()) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Resource(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort() < 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoAccessToTheSea"))); nData.add(new MenuElement_HoverElement_Type_Image(Images.ship, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (Game.getProvince(Game.iHoveredProvinceID).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnderConstruction") + ": ")); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], Colors.COLOR_TEXT_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (Game.getProvince(Game.iHoveredProvinceID).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BuildingConstructed") + ": ")); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], Colors.COLOR_TEXT_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getBuildingConstructionCost(Game.player.iCivID, Game.iHoveredProvinceID, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) { nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Build") + ": ")); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], Colors.COLOR_TEXT_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (Game.getProvince(Game.iHoveredProvinceID).getUsedBuildingsSlots() >= (Game.getProvince(Game.iHoveredProvinceID)).iBuildingsLimit) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(Game.iHoveredProvinceID)).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getBuildingConstructionCost(Game.player.iCivID, Game.iHoveredProvinceID, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()), Colors.COLOR_TEXT_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints[InGame_Court_Buildings2.oBuildingID.getPosY()] > 0.0F) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT)); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints[InGame_Court_Buildings2.oBuildingID.getPosY()] * Game.getProvince(Game.iHoveredProvinceID).getGrowthRateWithBonuses() / 100.0F, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": ")); nData.add(new MenuElement_HoverElement_Type_Text("" + ((ResourcesManager.Resources)ResourcesManager.lResources.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource)).Name, (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.iHoveredProvinceID).getResourceID()) ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Resource(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  Game.setCursorBuild(); } else { nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); Game.setCursorX(); }  Game.provinceHover_Informations = new MenuElement_Hover(nElements); return; }  Game.setCursorX(); } catch (Exception ex) { CFG.exceptionStack(ex); }  Game.provinceHover_Informations = null; } }) { public void enableViewAction() { super.enableViewAction(); Game.setCursorBuild(); } public void disableViewAction() { super.disableViewAction(); Game.setCursorDefault(); InGame_Court_Buildings2.oBuildingID = null; } }); } public final void updateMaxPopulation() { this.POPULATION_MAX = 1; for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getPopulationTotal() > this.POPULATION_MAX) this.POPULATION_MAX = Game.getProvince(i).getPopulationTotal();  }  this.POPULATION_MAX = (int)(this.POPULATION_MAX * 0.95F); } public final void updateMaxProvinceIncome() { this.PROVINCE_INCOME_MAX = 0.15F;
/*      */     
/* 5034 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 5035 */       if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getProvinceIncome() > this.PROVINCE_INCOME_MAX) {
/* 5036 */         this.PROVINCE_INCOME_MAX = Game.getProvince(i).getProvinceIncome();
/*      */       }
/*      */     } 
/*      */     
/* 5040 */     this.PROVINCE_INCOME_MAX *= 0.95F; }
/*      */   public final void updateMaxEconomy() { this.ECONOMY_MAX = 1.0F; for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getEconomyWithBonuses() > this.ECONOMY_MAX)
/*      */         this.ECONOMY_MAX = Game.getProvince(i).getEconomyWithBonuses();  }  this.ECONOMY_MAX *= 0.95F; }
/*      */   public final void updateMaxTax() { this.TAX_MAX = 1.0F; for (int i = 0; i < Game.getProvincesSize(); i++) { if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getTaxEfficiencyWithBonuses() > this.TAX_MAX)
/* 5044 */         this.TAX_MAX = (int)Game.getProvince(i).getTaxEfficiencyWithBonuses();  }  this.TAX_MAX = (int)(this.TAX_MAX * 0.95F); } public final void updateSpecialAllianceView() { int i; for (i = 0; i < Game.getCivsSize(); i++) {
/* 5045 */       (Game.getCiv(i)).warView_ParticipatesInWar = false;
/* 5046 */       (Game.getCiv(i)).warView_IsAggressor = false;
/*      */     } 
/*      */     
/*      */     try {
/* 5050 */       (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID)).warView_ParticipatesInWar = true;
/* 5051 */       (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID)).warView_IsAggressor = true;
/*      */       
/* 5053 */       for (i = ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).firstTier.size() - 1; i >= 0; i--) {
/* 5054 */         (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).firstTier.get(i)).intValue())).warView_ParticipatesInWar = true;
/*      */       }
/*      */       
/* 5057 */       for (i = ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).secondTier.size() - 1; i >= 0; i--) {
/* 5058 */         (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).secondTier.get(i)).intValue())).warView_ParticipatesInWar = true;
/*      */       }
/* 5060 */     } catch (Exception ex) {
/* 5061 */       CFG.exceptionStack(ex);
/*      */     }  }
/*      */ 
/*      */   
/*      */   public final void updateCurrentWarsView() {
/* 5066 */     (Game.getCiv(0)).warView_ParticipatesInWar = false;
/*      */     
/* 5068 */     for (int i = 1; i < Game.getCivsSize(); i++)
/* 5069 */       (Game.getCiv(i)).warView_ParticipatesInWar = (Game.getCiv(i)).diplomacy.isAtWar(); 
/*      */   }
/*      */   
/*      */   public final void updateWarView(String nKey) {
/*      */     int i;
/* 5074 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 5075 */       (Game.getCiv(i)).warView_ParticipatesInWar = false;
/*      */     }
/*      */     
/*      */     try {
/* 5079 */       if (WarManager.lWars.containsKey(nKey)) {
/* 5080 */         ProvinceDraw.buildBiggestCitiesLines_Province(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(nKey)).lAggressors.get(0)).iCivID).getCapitalProvinceID(), Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(nKey)).lDefenders.get(0)).iCivID).getCapitalProvinceID());
/*      */         
/* 5082 */         if (((War)WarManager.lWars.get(nKey)).isDefender(Game.player.iCivID)) {
/* 5083 */           for (i = 1; i < Game.getCivsSize(); i++) {
/* 5084 */             if (((War)WarManager.lWars.get(nKey)).isAggressor(i)) {
/* 5085 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/* 5086 */               (Game.getCiv(i)).warView_IsAggressor = false;
/*      */             }
/* 5088 */             else if (((War)WarManager.lWars.get(nKey)).isDefender(i)) {
/* 5089 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/* 5090 */               (Game.getCiv(i)).warView_IsAggressor = true;
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           
/* 5095 */           for (i = 1; i < Game.getCivsSize(); i++) {
/* 5096 */             if (((War)WarManager.lWars.get(nKey)).isAggressor(i)) {
/* 5097 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/* 5098 */               (Game.getCiv(i)).warView_IsAggressor = true;
/*      */             }
/* 5100 */             else if (((War)WarManager.lWars.get(nKey)).isDefender(i)) {
/* 5101 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/* 5102 */               (Game.getCiv(i)).warView_IsAggressor = false;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 5107 */     } catch (Exception ex) {
/* 5108 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   public final void updatePeaceView(String nKey) {
/*      */     int i;
/* 5113 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 5114 */       (Game.getCiv(i)).warView_ParticipatesInWar = false;
/*      */     }
/*      */     
/*      */     try {
/* 5118 */       if (WarManager.lWars.containsKey(nKey)) {
/*      */ 
/*      */         
/* 5121 */         if (((War)WarManager.lWars.get(nKey)).isDefender(Game.player.iCivID)) {
/* 5122 */           for (i = 1; i < Game.getCivsSize(); i++) {
/* 5123 */             if (((War)WarManager.lWars.get(nKey)).isAggressor(i)) {
/* 5124 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/*      */               
/* 5126 */               if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
/* 5127 */                 (Game.getCiv(i)).warView_IsAggressor = !((War)WarManager.lWars.get(nKey)).isAggressor(i);
/*      */               } else {
/*      */                 
/* 5130 */                 (Game.getCiv(i)).warView_IsAggressor = (((WarCivilization)((War)WarManager.lWars.get(nKey)).lAggressors.get(0)).iCivID != i);
/*      */               }
/*      */             
/* 5133 */             } else if (((War)WarManager.lWars.get(nKey)).isDefender(i)) {
/* 5134 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/* 5135 */               (Game.getCiv(i)).warView_IsAggressor = true;
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           
/* 5140 */           for (i = 1; i < Game.getCivsSize(); i++) {
/* 5141 */             if (((War)WarManager.lWars.get(nKey)).isAggressor(i)) {
/* 5142 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/* 5143 */               (Game.getCiv(i)).warView_IsAggressor = true;
/*      */             }
/* 5145 */             else if (((War)WarManager.lWars.get(nKey)).isDefender(i)) {
/* 5146 */               (Game.getCiv(i)).warView_ParticipatesInWar = true;
/*      */               
/* 5148 */               if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
/* 5149 */                 (Game.getCiv(i)).warView_IsAggressor = !((War)WarManager.lWars.get(nKey)).isDefender(i);
/*      */               } else {
/*      */                 
/* 5152 */                 (Game.getCiv(i)).warView_IsAggressor = (((WarCivilization)((War)WarManager.lWars.get(nKey)).lDefenders.get(0)).iCivID != i);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/* 5158 */         if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
/* 5159 */           for (i = 0; i < Game.getProvincesSize(); i++) {
/* 5160 */             if (Game.getProvince(i).getCivID() > 0 && 
/* 5161 */               (Game.getCiv(Game.getProvince(i).getCivID())).warView_ParticipatesInWar && 
/* 5162 */               !(Game.getCiv(Game.getProvince(i).getCivID())).warView_IsAggressor)
/*      */             {
/* 5164 */               (Game.getProvince(i)).peaceTreatyIsToTake = true;
/*      */             }
/*      */           } 
/*      */         } else {
/*      */           
/* 5169 */           int aggressor = ((WarCivilization)((War)WarManager.lWars.get(nKey)).lAggressors.get(0)).iCivID;
/* 5170 */           int defender = ((WarCivilization)((War)WarManager.lWars.get(nKey)).lDefenders.get(0)).iCivID;
/*      */           
/* 5172 */           for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 5173 */             if (Game.getProvince(j).getCivID() > 0 && 
/* 5174 */               (Game.getCiv(Game.getProvince(j).getCivID())).warView_ParticipatesInWar && 
/* 5175 */               !(Game.getCiv(Game.getProvince(j).getCivID())).warView_IsAggressor)
/*      */             {
/* 5177 */               if (Game.getProvince(j).getCivID() == aggressor || Game.getProvince(j).getCivID() == defender) {
/* 5178 */                 (Game.getProvince(j)).peaceTreatyIsToTake = true;
/*      */               }
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/* 5184 */     } catch (Exception ex) {
/* 5185 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setActiveViewID(int iID) {
/*      */     try {
/* 5193 */       if (this.iActiveMapModeID == 0 && iID == 0) {
/*      */         return;
/*      */       }
/* 5196 */       if (this.iActiveMapModeID == iID) {
/* 5197 */         int tempActive = this.iActiveMapModeID;
/* 5198 */         this.iActiveMapModeID = 0;
/*      */ 
/*      */         
/* 5201 */         ((MapMode)this.lMapModes.get(tempActive)).disableViewAction();
/*      */       } else {
/*      */         
/* 5204 */         int tempActive = this.iActiveMapModeID;
/* 5205 */         this.iActiveMapModeID = iID;
/*      */         
/* 5207 */         lTime = CFG.currentTimeMillis;
/*      */ 
/*      */         
/* 5210 */         ((MapMode)this.lMapModes.get(tempActive)).disableViewAction();
/*      */         
/* 5212 */         ((MapMode)this.lMapModes.get(iID)).enableViewAction();
/*      */       } 
/*      */       
/* 5215 */       InGame.updateDrawOver();
/* 5216 */       ProvinceDraw.updateDrawExtraDetails();
/* 5217 */       ProvinceTouchExtraAction.updateExtraAction();
/* 5218 */     } catch (Exception ex) {
/* 5219 */       this.iActiveMapModeID = 0;
/*      */     } 
/*      */     
/* 5222 */     updateViews();
/*      */   }
/*      */   
/*      */   public final void disableAllViews() {
/* 5226 */     if (this.iActiveMapModeID != 0) {
/* 5227 */       int tempActive = this.iActiveMapModeID;
/* 5228 */       this.iActiveMapModeID = 0;
/*      */       
/* 5230 */       ((MapMode)this.lMapModes.get(tempActive)).disableViewAction();
/*      */     } 
/*      */     
/* 5233 */     updateViews();
/*      */   }
/*      */   
/*      */   public final void updateViews() {
/* 5237 */     ProvinceDraw.updateDrawProvinces();
/* 5238 */     ProvinceHover.updateProvinceHoverBuild();
/*      */   }
/*      */   
/* 5241 */   public static int diplomacyColorsPosX = -777777;
/* 5242 */   public static int diplomacyColorsPosY = -777777;
/* 5243 */   public static float diplomacyScale = -777.0F;
/* 5244 */   public static int diplomacyActiveCivID = -777;
/*      */   
/*      */   public static final void updateDiplomacyProvinceColor(boolean updateActive) {
/* 5247 */     if (Game.mapScale.getCurrentScale() != diplomacyScale || diplomacyColorsPosX != Game.mapCoords.getPosX() || diplomacyColorsPosY != Game.mapCoords.getPosY() || diplomacyActiveCivID != InGame_Civ.iActiveCivID) {
/* 5248 */       diplomacyColorsPosX = Game.mapCoords.getPosX();
/* 5249 */       diplomacyColorsPosY = Game.mapCoords.getPosY();
/* 5250 */       diplomacyScale = Game.mapScale.getCurrentScale();
/*      */       
/* 5252 */       diplomacyActiveCivID = InGame_Civ.iActiveCivID;
/*      */       int i;
/* 5254 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 5255 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0)
/*      */         {
/* 5257 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == diplomacyActiveCivID) {
/* 5258 */             if (updateActive) {
/* 5259 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F);
/*      */             
/*      */             }
/*      */           
/*      */           }
/* 5264 */           else if (DiplomacyManager.isAtWar(diplomacyActiveCivID, Game.getProvince(Game.getProvinceInViewID(i)).getCivID())) {
/* 5265 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_AT_WAR;
/*      */ 
/*      */           
/*      */           }
/* 5269 */           else if (Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getPuppetOfCivID() == diplomacyActiveCivID) {
/* 5270 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           
/*      */           }
/* 5273 */           else if (Game.getCiv(diplomacyActiveCivID).getPuppetOfCivID() == Game.getProvince(Game.getProvinceInViewID(i)).getCivID()) {
/* 5274 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           
/*      */           }
/* 5277 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.alliance.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5278 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_ALLIANCE;
/*      */           
/*      */           }
/* 5281 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.defensivePact.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5282 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_DEFENSIVE_PACT;
/*      */           
/*      */           }
/* 5285 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.truce.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5286 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_TRUCE;
/*      */           
/*      */           }
/* 5289 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guarantee.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5290 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE;
/*      */           
/*      */           }
/* 5293 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guaranteeByCivID.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5294 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE2;
/*      */           
/*      */           }
/* 5297 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5298 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_PACT;
/*      */           
/*      */           }
/* 5301 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()))) {
/* 5302 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           
/*      */           }
/* 5305 */           else if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.militaryAccess.containsKey(Integer.valueOf(diplomacyActiveCivID))) {
/* 5306 */             (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           }
/*      */           else {
/*      */             
/* 5310 */             int tempRelation = (int)(Game.getCiv(diplomacyActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.getProvinceInViewID(i)).getCivID());
/*      */             
/* 5312 */             if (tempRelation == 0) {
/* 5313 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN;
/* 5314 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = 0.33F;
/*      */             }
/* 5316 */             else if (tempRelation > 0) {
/* 5317 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_GREEN, ProvinceDraw.PROVINCE_DIPLOMACY_GREEN2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, 1.0F);
/*      */             } else {
/*      */               
/* 5320 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_RED, ProvinceDraw.PROVINCE_DIPLOMACY_RED2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, 1.0F);
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 5327 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 5328 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0)
/*      */         {
/* 5330 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == diplomacyActiveCivID) {
/* 5331 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F);
/*      */ 
/*      */           
/*      */           }
/* 5335 */           else if (DiplomacyManager.isAtWar(diplomacyActiveCivID, Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())) {
/* 5336 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_AT_WAR;
/*      */ 
/*      */           
/*      */           }
/* 5340 */           else if (Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getPuppetOfCivID() == diplomacyActiveCivID) {
/* 5341 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           
/*      */           }
/* 5344 */           else if (Game.getCiv(diplomacyActiveCivID).getPuppetOfCivID() == Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()) {
/* 5345 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           
/*      */           }
/* 5348 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.alliance.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5349 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_ALLIANCE;
/*      */           
/*      */           }
/* 5352 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.defensivePact.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5353 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_DEFENSIVE_PACT;
/*      */           
/*      */           }
/* 5356 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.truce.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5357 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_TRUCE;
/*      */           
/*      */           }
/* 5360 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guarantee.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5361 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE;
/*      */           
/*      */           }
/* 5364 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guaranteeByCivID.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5365 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE2;
/*      */           
/*      */           }
/* 5368 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5369 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_PACT;
/*      */           
/*      */           }
/* 5372 */           else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()))) {
/* 5373 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           
/*      */           }
/* 5376 */           else if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.militaryAccess.containsKey(Integer.valueOf(diplomacyActiveCivID))) {
/* 5377 */             (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           }
/*      */           else {
/*      */             
/* 5381 */             int tempRelation = (int)(Game.getCiv(diplomacyActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID());
/*      */             
/* 5383 */             if (tempRelation == 0) {
/* 5384 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN;
/* 5385 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = 0.33F;
/*      */             }
/* 5387 */             else if (tempRelation > 0) {
/* 5388 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_GREEN, ProvinceDraw.PROVINCE_DIPLOMACY_GREEN2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, 1.0F);
/*      */             } else {
/*      */               
/* 5391 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_RED, ProvinceDraw.PROVINCE_DIPLOMACY_RED2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, 1.0F);
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void drawProvinces_DefaultHover(SpriteBatch oSB) {
/*      */     try {
/* 5402 */       float fProvinceAlpha = ProvinceDraw.getProvinceAlpha();
/*      */       
/* 5404 */       ProvinceDraw.drawWastelandProvinces(oSB);
/*      */       
/* 5406 */       int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */       
/* 5408 */       if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 5409 */         int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 5410 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 5411 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5412 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5413 */               oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 5414 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5417 */               (Game.getProvince(Game.getProvinceInViewID(i))).fog_drawLandProvince.drawLandProvinceFog(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */         
/* 5422 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 5423 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 5424 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5425 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5426 */               oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 5427 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5430 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).fog_drawLandProvince.drawLandProvinceFog(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } else {
/*      */         int i;
/*      */ 
/*      */         
/* 5438 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 5439 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 5440 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5441 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5442 */               oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 5443 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5446 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */         
/* 5451 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 5452 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 5453 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5454 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5455 */               oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 5456 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5459 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 5465 */       ProvinceDraw.drawOccupiedProvinces(oSB);
/* 5466 */     } catch (Exception ex) {
/* 5467 */       CFG.exceptionStack(ex);
/*      */       
/* 5469 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void drawProvinces_DefaultHover_Player(SpriteBatch oSB) {
/*      */     try {
/* 5475 */       float fProvinceAlpha = ProvinceDraw.getProvinceAlpha();
/*      */       
/* 5477 */       ProvinceDraw.drawWastelandProvinces(oSB);
/*      */       
/* 5479 */       int activeCivID = Game.player.iCivID;
/*      */       
/* 5481 */       if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 5482 */         int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 5483 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 5484 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5485 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5486 */               oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 5487 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5490 */               (Game.getProvince(Game.getProvinceInViewID(i))).fog_drawLandProvince.drawLandProvinceFog(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */         
/* 5495 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 5496 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 5497 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5498 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5499 */               oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 5500 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5503 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).fog_drawLandProvince.drawLandProvinceFog(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } else {
/*      */         int i;
/*      */ 
/*      */         
/* 5511 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 5512 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 5513 */             if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5514 */               (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5515 */               oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 5516 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5519 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */         
/* 5524 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 5525 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 5526 */             if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == activeCivID) {
/* 5527 */               (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha * fAlphaAnimation;
/* 5528 */               oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 5529 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } else {
/*      */               
/* 5532 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha);
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 5538 */       ProvinceDraw.drawOccupiedProvinces(oSB);
/* 5539 */     } catch (Exception ex) {
/* 5540 */       CFG.exceptionStack(ex);
/*      */       
/* 5542 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getProvinceHover_Default() {
/*      */     try {
/* 5548 */       if (Game.iHoveredProvinceID >= 0) {
/* 5549 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5550 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 5552 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 5553 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 5554 */         nElements.add(new MenuElement_HoverElement(nData));
/* 5555 */         nData.clear();
/*      */         
/* 5557 */         return new MenuElement_Hover(nElements);
/*      */       } 
/* 5559 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/* 5563 */     return null;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapModeManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */