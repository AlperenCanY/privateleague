/*      */ package aoc.kingdoms.lukasz.map.map;
/*      */ 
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
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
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
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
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
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class MapModeManager
/*      */ {
/*      */   public static Color PROVINCE_GREEN = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/*      */   public static Color PROVINCE_RED = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*      */   public static Color PROVINCE_GRAY = new Color(0.8235294F, 0.8235294F, 0.78431374F, 1.0F);
/*      */   public static Color PROVINCE_BLUE = new Color(0.13725491F, 0.37254903F, 0.5882353F, 1.0F);
/*      */   public static Color PROVINCE_BLUE2 = new Color(0.0F, 0.23529412F, 0.92156863F, 1.0F);
/*      */   public static Color PROVINCE_BLUE2_ALLY = new Color(0.15686275F, 0.3529412F, 0.9019608F, 1.0F);
/*      */   public static Color PROVINCE_RED2 = new Color(0.84313726F, 0.0F, 0.0F, 1.0F);
/*      */   public static Color PROVINCE_RED2_ALLY = new Color(0.78431374F, 0.19607843F, 0.19607843F, 1.0F);
/*      */   public List<MapMode> lMapModes = new ArrayList<>();
/*      */   public int iActiveMapModeID = 0;
/*      */   public int MODE_DEFAULT = 0;
/*      */   public int MODE_DEFAULT_TERRAIN = -1;
/*      */   public int MODE_POPULATION = -1;
/*      */   public int MODE_ECONOMY = -1;
/*      */   public int MODE_PROVINCE_INCOME = -1;
/*      */   public int MODE_PROVINCE_INCOME_HOVER = -1;
/*      */   public int MODE_PROVINCE_EXPENSES_HOVER = -1;
/*      */   public int MODE_CIV_POPULATION_HOVER = -1;
/*      */   public int MODE_CIV_ECONOMY_HOVER = -1;
/*      */   public int MODE_PROVINCE_MANPOWER_HOVER_PLAYER = -1;
/*      */   public int MODE_PROVINCE_GROWTH_RATE_HOVER = -1;
/*      */   public int MODE_PROVINCE_MANPOWER_HOVER = -1;
/*      */   public int MODE_PROVINCE_ECONOMY_HOVER = -1;
/*      */   public int MODE_PROVINCE_TAX_EFFICIENCY_HOVER = -1;
/*      */   public int MODE_PROVINCE_POPULATION_HOVER = -1;
/*      */   public int MODE_PROVINCE_RELIGION_HOVER = -1;
/*      */   public int MODE_PROVINCE_FORTS_HOVER = -1;
/*      */   public int MODE_PROVINCE_PROVINCE_INCOME_HOVER = -1;
/*      */   public int MODE_PROVINCE_INFRASTRUCTURE_HOVER = -1;
/*      */   public int MODE_PROVINCE_LOOT_HOVER = -1;
/*      */   public int MODE_PROVINCE_PROVINCE_VALUE_HOVER = -1;
/*      */   public int MODE_PROVINCE_DEVASTATION_HOVER = -1;
/*      */   public int MODE_PROVINCE_UNREST_HOVER = -1;
/*      */   public int MODE_PROVINCE_TAX = -1;
/*      */   public int MODE_TERRAIN = -1;
/*      */   public int MODE_GOODS = -1;
/*      */   public int MODE_INFRASTRUCTURE = -1;
/*      */   public int MODE_WONDERS = -1;
/*      */   public int MODE_RELIGION = -1;
/*      */   public int MODE_GOVERNMENT = -1;
/*      */   public int MODE_DEVASTATION = -1;
/*      */   public int MODE_LOOT = -1;
/*      */   public int MODE_DEFENSE_LEVEL = -1;
/*      */   public int MODE_UNREST = -1;
/*      */   public int MODE_DISEASES = -1;
/*      */   public int MODE_WARS = -1;
/*      */   public int MODE_ALLIANCES = -1;
/*      */   public int MODE_DEFENSIVE_PACTS = -1;
/*      */   public int MODE_NON_AGGRESSION_PACTS = -1;
/*      */   public int MODE_RECRUIT_ARMY = -1;
/*      */   public int MODE_NEW_ARMY_CHOOSE_PROVINCE = -1;
/*      */   public int MODE_NUKE_CHOOSE_PROVINCE = -1;
/*      */   public int MODE_MERCENARIES_CHOOSE_PROVINCE = -1;
/*      */   public int MODE_INVEST_IN_ECONOMY = -1;
/*      */   public int MODE_INCREASE_TAX_EFFICIENCY = -1;
/*      */   public int MODE_INCREASE_MANPOWER = -1;
/*      */   public int MODE_MOVE_CAPITAL = -1;
/*      */   public int MODE_SELL_PROVINCES = -1;
/*      */   public int MODE_COLONIZE_CHOOSE_PROVINCE = -1;
/*      */   public int MODE_DEVELOP_INFRASTRUCTURE = -1;
/*      */   public int MODE_INCREASE_GROWTH_RATE = -1;
/*      */   public int MODE_CIV_STABILITY_HOVER = -1;
/*      */   public int MODE_BUILDING = -1;
/*      */   public int MODE_CONVERT_RELIGION = -1;
/*      */   public int MODE_CORE = -1;
/*      */   public int MODE_DIPLOMACY = -1;
/*      */   public int MODE_DIPLOMACY_IMPROVE_RELATIONS = -1;
/*      */   public int MODE_DIPLOMACY_DAMAGE_RELATIONS = -1;
/*      */   public int MODE_DECLARE_WAR = -1;
/*      */   public int MODE_FORM_CIV = -1;
/*      */   public int MODE_SPECIAL_ALLIANCE_VIEW = -1;
/*      */   public int MODE_WAR_VIEW = -1;
/*      */   public int MODE_PEACE_VIEW = -1;
/*      */   public int MODE_RELEASE_VASSAL = -1;
/*      */   public static long lTime = 0L;
/*      */   protected static final int ANIMATION_TIME = 500;
/*      */   public static float fAlphaAnimation = 1.0F;
/*      */   public int POPULATION_MAX = 1;
/*      */   public float ECONOMY_MAX = 1.0F;
/*      */   public float TAX_MAX = 1.0F;
/*      */   public float PROVINCE_MANPOWER_MAX = 0.0F;
/*      */   public float PROVINCE_INCOME_MAX = 0.0F;
/*      */   public static int diplomacyColorsPosX = -777777;
/*      */   public static int diplomacyColorsPosY = -777777;
/*      */   public static float diplomacyScale = -777.0F;
/*      */   public static int diplomacyActiveCivID = -777;
/*      */   
/*      */   public static final void updateRightMenu() {
/*      */     if (InGame_Right.stateVisible) {
/*      */       Game.menuManager.rebuildInGame_Right();
/*      */       InGame_Right.lTime = 0L;
/*      */     } else {
/*      */       Game.menuManager.setVisibleInGame_Right(false);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void updateAlpha() {
/*      */     if (lTime + 500L > CFG.currentTimeMillis) {
/*      */       fAlphaAnimation = Math.min(1.0F, 0.55F + 0.45F * (float)(CFG.currentTimeMillis - lTime) / 500.0F);
/*      */     } else {
/*      */       fAlphaAnimation = 1.0F;
/*      */     } 
/*      */   }
/*      */   
/*      */   public MapModeManager() {
/*      */     this.MODE_DEFAULT = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB) {
/*  193 */               if (Game.settingsManager.FBO_PROVINCES) {
/*  194 */                 ProvinceDraw.drawProvinces_Standard_FBO(oSB);
/*      */               } else {
/*      */                 
/*  197 */                 ProvinceDraw.drawProvinces_Standard_InGame(oSB);
/*      */               } 
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  205 */                 if (Game.iHoveredProvinceID >= 0) {
/*  206 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  207 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  209 */                   if (Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*  214 */                     Game.provinceHover_Informations = null;
/*      */                     return;
/*      */                   } 
/*  217 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == 0) {
/*  218 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  219 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  220 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  221 */                     nData.clear();
/*      */                     
/*  223 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/*  224 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  225 */                     nData.clear();
/*      */                     
/*  227 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UncolonizedLand"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  228 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/*  229 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  230 */                     nData.clear();
/*      */                   } else {
/*      */                     
/*  233 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  234 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  235 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  236 */                     nData.clear();
/*      */                     
/*  238 */                     if (Game.activeArmySize > 0 && Game.getProvince(Game.iHoveredProvinceID).getFortLevel() > 0) {
/*  239 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/*  240 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  241 */                       nData.clear();
/*      */                       
/*  243 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + Game.getProvince(Game.iHoveredProvinceID).getFortLevel(), Images.fort, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  244 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  245 */                       nData.clear();
/*      */                     } 
/*      */                   } 
/*      */                   
/*  249 */                   if (CFG.debugMode) {
/*  250 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("ID: ", "" + Game.iHoveredProvinceID, Images.provinces, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  251 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  252 */                     nData.clear();
/*      */                     
/*  254 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Civ ID: ", "" + Game.getProvince(Game.iHoveredProvinceID).getCivID(), Images.council, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  255 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  256 */                     nData.clear();
/*      */                   } 
/*      */ 
/*      */                   
/*  260 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/*  261 */                     boolean addOnce = true;
/*  262 */                     int days = 0;
/*      */                     
/*  264 */                     for (int i = 0; i < Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getArmyRecruitSize(); i++) {
/*  265 */                       for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).size(); j++) {
/*  266 */                         if (Game.iHoveredProvinceID == ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).provinceID) {
/*      */                           
/*  268 */                           if (addOnce) {
/*  269 */                             addOnce = false;
/*      */                             
/*  271 */                             nData.add(new MenuElement_HoverElement_Type_Line());
/*  272 */                             nElements.add(new MenuElement_HoverElement(nData));
/*  273 */                             nData.clear();
/*      */                             
/*  275 */                             nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), 0, CFG.PADDING));
/*  276 */                             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": ", CFG.FONT_REGULAR_SMALL));
/*  277 */                             nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  278 */                             nElements.add(new MenuElement_HoverElement(nData));
/*  279 */                             nData.clear();
/*      */                           } 
/*      */                           
/*  282 */                           nData.add(new MenuElement_HoverElement_Type_Text(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).armyID)).Name + ": ", CFG.FONT_REGULAR_SMALL));
/*  283 */                           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", days + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  284 */                           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/*  285 */                           nElements.add(new MenuElement_HoverElement(nData));
/*  286 */                           nData.clear();
/*      */                           
/*  288 */                           days += ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft;
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                   
/*  294 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/*  297 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  301 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  307 */             super.enableViewAction();
/*  308 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DIPLOMACY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  316 */               MapModeManager.updateDiplomacyProvinceColor(true);
/*  317 */               ProvinceDraw.drawProvinces_Diplomacy(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  324 */                 if (Game.iHoveredProvinceID >= 0) {
/*  325 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  326 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  328 */                   if (Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  329 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SeaProvince"), Colors.HOVER_GOLD));
/*  330 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  331 */                     nData.clear();
/*      */                   }
/*  333 */                   else if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == 0) {
/*  334 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  335 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  336 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  337 */                     nData.clear();
/*      */                     
/*  339 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/*  340 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  341 */                     nData.clear();
/*      */                     
/*  343 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UncolonizedLand"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  344 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/*  345 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  346 */                     nData.clear();
/*      */                   } else {
/*      */                     
/*  349 */                     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(Game.iHoveredProvinceID).getCivID(), Game.getProvince(Game.iHoveredProvinceID).getProvinceName()));
/*  350 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  351 */                     nData.clear();
/*      */                     
/*  353 */                     if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == MapModeManager.diplomacyActiveCivID) {
/*  354 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getNumOfProvinces()), Images.provinces, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  355 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  356 */                       nData.clear();
/*      */ 
/*      */                     
/*      */                     }
/*  360 */                     else if (DiplomacyManager.isAtWar(MapModeManager.diplomacyActiveCivID, Game.getProvince(Game.iHoveredProvinceID).getCivID())) {
/*  361 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AtWar"), "", Images.war, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  362 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  363 */                       nData.clear();
/*      */                     } else {
/*      */                       
/*  366 */                       int tempRelation = (int)(Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.iHoveredProvinceID).getCivID());
/*      */                       
/*  368 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", ((tempRelation > 0) ? "+" : "") + CFG.getPrecision2(tempRelation, 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color(tempRelation)));
/*  369 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  370 */                       nData.clear();
/*      */ 
/*      */                       
/*  373 */                       if (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getPuppetOfCivID() == MapModeManager.diplomacyActiveCivID) {
/*  374 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get(Game_Ages.getVassal()), "", Images.vassal, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  375 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  376 */                         nData.clear();
/*      */                       
/*      */                       }
/*  379 */                       else if (Game.getCiv(MapModeManager.diplomacyActiveCivID).getPuppetOfCivID() == Game.getProvince(Game.iHoveredProvinceID).getCivID()) {
/*  380 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get(Game_Ages.getLord()), "", Images.vassal, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  381 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  382 */                         nData.clear();
/*      */                       
/*      */                       }
/*  385 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.alliance.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  386 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Alliance"), "", Images.alliance, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  387 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  388 */                         nData.clear();
/*      */                       
/*      */                       }
/*  391 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.defensivePact.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  392 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefensivePact"), "", Images.defensivePact, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  393 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  394 */                         nData.clear();
/*      */                       
/*      */                       }
/*  397 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.truce.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  398 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Truce"), "", Images.truce, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  399 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  400 */                         nData.clear();
/*      */                       
/*      */                       }
/*  403 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.guarantee.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  404 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GuaranteeIndependence"), "", Images.guaranteeIndependence, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  405 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  406 */                         nData.clear();
/*      */                       
/*      */                       }
/*  409 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.guaranteeByCivID.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  410 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GuaranteeTheirIndependence"), "", Images.guaranteeIndependence, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  411 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  412 */                         nData.clear();
/*      */                       
/*      */                       }
/*  415 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  416 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("NonAggressionPact"), "", Images.nonAggression, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  417 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  418 */                         nData.clear();
/*      */                       
/*      */                       }
/*  421 */                       else if ((Game.getCiv(MapModeManager.diplomacyActiveCivID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(Game.iHoveredProvinceID).getCivID()))) {
/*  422 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryAccess"), "", Images.militaryAccess, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  423 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  424 */                         nData.clear();
/*      */                       
/*      */                       }
/*  427 */                       else if ((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.militaryAccess.containsKey(Integer.valueOf(MapModeManager.diplomacyActiveCivID))) {
/*  428 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GivesMilitaryAccess"), "", Images.militaryAccess2, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  429 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  430 */                         nData.clear();
/*      */                       } 
/*      */                     } 
/*      */ 
/*      */                     
/*  435 */                     if ((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).inAllianceSize > 0) {
/*  436 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/*  437 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  438 */                       nData.clear();
/*      */                       
/*  440 */                       for (int i = 0; i < (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).inAllianceSize; i++) {
/*  441 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).inAlliance.get(i)).intValue())).Name_Alliance), Colors.HOVER_GOLD));
/*  442 */                         nElements.add(new MenuElement_HoverElement(nData));
/*  443 */                         nData.clear();
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                   
/*  448 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/*  451 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  455 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  461 */             super.enableViewAction();
/*      */             
/*  463 */             MapModeManager.diplomacyColorsPosX = -777777;
/*  464 */             MapModeManager.diplomacyColorsPosY = -777777;
/*  465 */             MapModeManager.diplomacyScale = -777.0F;
/*  466 */             MapModeManager.diplomacyActiveCivID = -777;
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  471 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DIPLOMACY_IMPROVE_RELATIONS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  479 */               ProvinceDraw.drawProvinces_DiplomacyRelations(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  486 */                 if (Game.iHoveredProvinceID >= 0) {
/*  487 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && Game.getProvince(Game.iHoveredProvinceID).getCivID() != Game.player.iCivID) {
/*  488 */                     Game.provinceHover_Informations = InGame_Civ.getHoverBetweenCivilizations(Game.getProvince(Game.iHoveredProvinceID).getCivID(), Game.player.iCivID, true, false);
/*      */                     
/*      */                     return;
/*      */                   } 
/*  492 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  493 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  495 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  496 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  497 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  498 */                   nData.clear();
/*      */                   
/*  500 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/*  504 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  508 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  514 */             super.enableViewAction();
/*  515 */             Game.mapCities.updateCapitalCityName();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  520 */             super.disableViewAction();
/*  521 */             Game.mapCities.updateCapitalCityName();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DIPLOMACY_DAMAGE_RELATIONS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  529 */               ProvinceDraw.drawProvinces_DiplomacyRelations(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  536 */                 if (Game.iHoveredProvinceID >= 0) {
/*  537 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && Game.getProvince(Game.iHoveredProvinceID).getCivID() != Game.player.iCivID) {
/*  538 */                     Game.provinceHover_Informations = InGame_Civ.getHoverBetweenCivilizations(Game.getProvince(Game.iHoveredProvinceID).getCivID(), Game.player.iCivID, true, false);
/*      */                     
/*      */                     return;
/*      */                   } 
/*  542 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  543 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  545 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  546 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  547 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  548 */                   nData.clear();
/*      */                   
/*  550 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/*  554 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  558 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  564 */             super.enableViewAction();
/*  565 */             Game.mapCities.updateCapitalCityName();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  570 */             super.disableViewAction();
/*  571 */             Game.mapCities.updateCapitalCityName();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DECLARE_WAR = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  579 */               ProvinceDraw.drawProvinces_DeclareWar(oSB);
/*      */               
/*  581 */               if (!Game.menuManager.getVisibleDeclareWar()) {
/*  582 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*  589 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  595 */             super.enableViewAction();
/*  596 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */             
/*  598 */             ProvinceDraw.buildBiggestCitiesLines_Province(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(InGame_DeclareWar.iCivID).getCapitalProvinceID());
/*      */             
/*      */             try {
/*  601 */               List<Integer> alliesLeft = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, InGame_DeclareWar.iCivID);
/*  602 */               List<Integer> alliesRight = DiplomacyManager.declareWar_AlliesDefender(InGame_DeclareWar.iCivID, Game.player.iCivID);
/*      */               int i;
/*  604 */               for (i = 0; i < Game.getCivsSize(); i++) {
/*  605 */                 (Game.getCiv(i)).warView_ParticipatesInWar = false;
/*  606 */                 (Game.getCiv(i)).warView_IsAggressor = false;
/*      */               } 
/*      */               
/*  609 */               for (i = alliesLeft.size() - 1; i >= 0; i--) {
/*  610 */                 (Game.getCiv(((Integer)alliesLeft.get(i)).intValue())).warView_IsAggressor = true;
/*      */               }
/*      */               
/*  613 */               for (i = alliesRight.size() - 1; i >= 0; i--) {
/*  614 */                 (Game.getCiv(((Integer)alliesRight.get(i)).intValue())).warView_ParticipatesInWar = true;
/*      */               }
/*  616 */             } catch (Exception exception) {}
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  623 */             super.disableViewAction();
/*      */             
/*  625 */             if (!Game.menuManager.getVisibleInGame_Civ()) {
/*  626 */               ProvinceDraw.clearBiggestCities();
/*      */             }
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_WARS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  635 */               ProvinceDraw.drawProvinces_CurrentWars(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*  641 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  647 */             super.enableViewAction();
/*  648 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  654 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_ALLIANCES = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  662 */               ProvinceDraw.drawProvinces_Alliances(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  669 */                 if (Game.iHoveredProvinceID >= 0) {
/*  670 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  671 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  673 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0) {
/*  674 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName(), Colors.HOVER_GOLD));
/*      */                   } else {
/*  676 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*      */                   } 
/*  678 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  679 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  680 */                   nData.clear();
/*      */                   
/*  682 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && 
/*  683 */                     !(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.alliance.isEmpty()) {
/*  684 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/*  685 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  686 */                     nData.clear();
/*      */                     
/*  688 */                     Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.alliance.entrySet().iterator();
/*      */ 
/*      */                     
/*  691 */                     while (it.hasNext()) {
/*  692 */                       Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */                       
/*  694 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(tData.iCivID).getCivName(), Colors.HOVER_GOLD));
/*  695 */                       nData.add(new MenuElement_HoverElement_Type_Flag(tData.iCivID, CFG.PADDING, 0));
/*  696 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  697 */                       nData.clear();
/*      */                     } 
/*      */                   } 
/*      */ 
/*      */ 
/*      */                   
/*  703 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/*  706 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  710 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  716 */             super.enableViewAction();
/*  717 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  722 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DEFENSIVE_PACTS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  730 */               ProvinceDraw.drawProvinces_DefensivePacts(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  737 */                 if (Game.iHoveredProvinceID >= 0) {
/*  738 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  739 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  741 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0) {
/*  742 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName(), Colors.HOVER_GOLD));
/*      */                   } else {
/*  744 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*      */                   } 
/*  746 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  747 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  748 */                   nData.clear();
/*      */                   
/*  750 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && 
/*  751 */                     !(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.defensivePact.isEmpty()) {
/*  752 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/*  753 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  754 */                     nData.clear();
/*      */                     
/*  756 */                     Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.defensivePact.entrySet().iterator();
/*      */ 
/*      */                     
/*  759 */                     while (it.hasNext()) {
/*  760 */                       Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */                       
/*  762 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(tData.iCivID).getCivName(), Colors.HOVER_GOLD));
/*  763 */                       nData.add(new MenuElement_HoverElement_Type_Flag(tData.iCivID, CFG.PADDING, 0));
/*  764 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  765 */                       nData.clear();
/*      */                     } 
/*      */                   } 
/*      */ 
/*      */ 
/*      */                   
/*  771 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/*  774 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  778 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  784 */             super.enableViewAction();
/*  785 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  790 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_NON_AGGRESSION_PACTS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  798 */               ProvinceDraw.drawProvinces_NonAggressionPacts(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/*  805 */                 if (Game.iHoveredProvinceID >= 0) {
/*  806 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  807 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  809 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0) {
/*  810 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName(), Colors.HOVER_GOLD));
/*      */                   } else {
/*  812 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*      */                   } 
/*  814 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  815 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  816 */                   nData.clear();
/*      */                   
/*  818 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() > 0 && 
/*  819 */                     !(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.nonAggressionPact.isEmpty()) {
/*  820 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/*  821 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  822 */                     nData.clear();
/*      */                     
/*  824 */                     Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).diplomacy.nonAggressionPact.entrySet().iterator();
/*      */ 
/*      */                     
/*  827 */                     while (it.hasNext()) {
/*  828 */                       Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */                       
/*  830 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(tData.iCivID).getCivName(), Colors.HOVER_GOLD));
/*  831 */                       nData.add(new MenuElement_HoverElement_Type_Flag(tData.iCivID, CFG.PADDING, 0));
/*  832 */                       nElements.add(new MenuElement_HoverElement(nData));
/*  833 */                       nData.clear();
/*      */                     } 
/*      */                   } 
/*      */ 
/*      */ 
/*      */                   
/*  839 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/*  842 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/*  846 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  852 */             super.enableViewAction();
/*  853 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  858 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_NUKE_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  866 */               ProvinceDraw.drawProvinces_Nuke(oSB);
/*      */               
/*  868 */               if (!Game.menuManager.getVisibleInGame_Nukes()) {
/*  869 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*  876 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  882 */             super.enableViewAction();
/*  883 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */             
/*  885 */             Game.setCursorNuke();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  890 */             super.disableViewAction();
/*      */             
/*  892 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_SELL_PROVINCES = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  900 */               if (Game.settingsManager.FBO_PROVINCES) {
/*  901 */                 ProvinceDraw.drawProvinces_Standard_FBO(oSB);
/*      */               } else {
/*      */                 
/*  904 */                 ProvinceDraw.drawProvinces_Standard_InGame(oSB);
/*      */               } 
/*      */               
/*  907 */               if (!Game.menuManager.getVisibleSellProvince()) {
/*  908 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*  915 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  921 */             super.enableViewAction();
/*  922 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  927 */             super.disableViewAction();
/*      */             
/*  929 */             Game.player.fog.buildFogOfWar(Game.player.iCivID);
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_COLONIZE_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  937 */               ProvinceDraw.drawProvinces_Colonize(oSB);
/*      */               
/*  939 */               if (!Game.menuManager.getVisibleInGame_Court()) {
/*  940 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*  947 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  953 */             super.enableViewAction();
/*  954 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */             
/*  956 */             Game.setCursorPopulationGrowth();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/*  961 */             super.disableViewAction();
/*      */             
/*  963 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_FORM_CIV = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*  971 */               ProvinceDraw.drawProvinces_FormCiv(oSB);
/*      */               
/*  973 */               if (!Game.menuManager.getVisibleFormCiv()) {
/*  974 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*  981 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/*  987 */             super.enableViewAction();
/*      */             
/*      */             try {
/*  990 */               for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  991 */                 (Game.getProvince(i)).drawInMapMode = ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(InGame_FormCiv.formCivID)).Provinces.contains(Integer.valueOf(i));
/*      */               }
/*  993 */             } catch (Exception ex) {
/*  994 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  997 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1002 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_SPECIAL_ALLIANCE_VIEW = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1010 */               ProvinceDraw.drawProvinces_SpecialAlliance_View(oSB);
/*      */               
/* 1012 */               if (!Game.menuManager.getVisible_SpecialAlliance()) {
/* 1013 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 1020 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1026 */             super.enableViewAction();
/* 1027 */             ProvinceDraw.updateDrawProvinces_Standard();
/* 1028 */             MapModeManager.this.updateSpecialAllianceView();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1033 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_WAR_VIEW = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1041 */               ProvinceDraw.drawProvinces_WarView(oSB);
/*      */               
/* 1043 */               if (!Game.menuManager.getVisibleInGame_War()) {
/* 1044 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 1051 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1057 */             super.enableViewAction();
/* 1058 */             ProvinceDraw.updateDrawProvinces_Standard();
/* 1059 */             MapModeManager.this.updateWarView(InGame_War.key);
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1064 */             super.disableViewAction();
/*      */             
/* 1066 */             if (!Game.menuManager.getVisibleInGame_Civ()) {
/* 1067 */               ProvinceDraw.clearBiggestCities();
/*      */             }
/*      */             
/* 1070 */             if (Game.menuManager.getVisibleInGame_War()) {
/* 1071 */               Game.menuManager.setVisibleInGame_War(false);
/*      */             }
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PEACE_VIEW = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1080 */               ProvinceDraw.drawProvinces_Peace(oSB);
/*      */               
/* 1082 */               if (!Game.menuManager.getVisibleInGame_Peace()) {
/* 1083 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               }
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1091 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1092 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1093 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1095 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1096 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1097 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1098 */                   nData.clear();
/*      */                   
/* 1100 */                   if ((Game.getProvince(Game.iHoveredProvinceID)).peaceTreatyIsToTake) {
/* 1101 */                     if (Game.getProvince(Game.iHoveredProvinceID).getResourceID() >= 0) {
/* 1102 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(Game.getProvince(Game.iHoveredProvinceID).getResourceID()), "", Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1103 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 1104 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 1107 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue <= Game.player.peaceTreaty.fScore) ? Colors.HOVER_GOLD : Colors.HOVER_NEGATIVE));
/* 1108 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 1109 */                     nData.clear();
/*      */                     
/* 1111 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.iHoveredProvinceID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 1112 */                     nElements.add(new MenuElement_HoverElement(nData, false));
/* 1113 */                     nData.clear();
/*      */                     
/* 1115 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1116 */                     nElements.add(new MenuElement_HoverElement(nData, false));
/* 1117 */                     nData.clear();
/*      */                   } 
/*      */                   
/* 1120 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1123 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1127 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1133 */             super.enableViewAction();
/* 1134 */             ProvinceDraw.updateDrawProvinces_Standard();
/* 1135 */             MapModeManager.this.updatePeaceView(InGame_War.key);
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1140 */             super.disableViewAction();
/*      */             
/* 1142 */             CFG.brushTool = false;
/* 1143 */             Renderer.drawArmyInProvince = true;
/*      */             
/* 1145 */             if (Game.menuManager.getVisibleInGame_Peace()) {
/* 1146 */               Game.menuManager.setVisibleInGame_Peace(false);
/*      */             }
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_RELEASE_VASSAL = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1155 */               ProvinceDraw.drawProvinces_ReleaseVassal(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 1161 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1167 */             super.enableViewAction();
/* 1168 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1173 */             super.disableViewAction();
/*      */             
/* 1175 */             CFG.brushTool = false;
/* 1176 */             Renderer.drawArmyInProvince = true;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DEFAULT_TERRAIN = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1184 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1191 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1192 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1193 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1195 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1196 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1197 */                   nData.add(new MenuElement_HoverElement_Type_Terrain(Game.getProvince(Game.iHoveredProvinceID).getTerrainID(), Game.iHoveredProvinceID, CFG.PADDING, 0));
/* 1198 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1199 */                   nData.clear();
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/* 1204 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 1205 */                     boolean addOnce = true;
/* 1206 */                     int days = 0;
/*      */                     
/* 1208 */                     for (int i = 0; i < Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getArmyRecruitSize(); i++) {
/* 1209 */                       for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).size(); j++) {
/* 1210 */                         if (Game.iHoveredProvinceID == ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).provinceID) {
/*      */                           
/* 1212 */                           if (addOnce) {
/* 1213 */                             addOnce = false;
/*      */                             
/* 1215 */                             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1216 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 1217 */                             nData.clear();
/*      */                             
/* 1219 */                             nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), 0, CFG.PADDING));
/* 1220 */                             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1221 */                             nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1222 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 1223 */                             nData.clear();
/*      */                           } 
/*      */                           
/* 1226 */                           nData.add(new MenuElement_HoverElement_Type_Text(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).armyID)).Name + ": ", CFG.FONT_REGULAR_SMALL));
/* 1227 */                           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", days + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1228 */                           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 1229 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 1230 */                           nData.clear();
/*      */                           
/* 1232 */                           days += ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft;
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                   
/* 1238 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1241 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1245 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1251 */             super.enableViewAction();
/* 1252 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_POPULATION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1260 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/*      */               
/* 1262 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1264 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1265 */                 (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1266 */                 oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 1267 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1270 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1271 */                 (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1272 */                 oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 1273 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1276 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1283 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1284 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1285 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1287 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1288 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1289 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1290 */                   nData.clear();
/*      */                   
/* 1292 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1293 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1294 */                   nData.clear();
/*      */                   
/* 1296 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": "));
/* 1297 */                   nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getProvince(Game.iHoveredProvinceID).getPopulationTotal()), Colors.COLOR_POPULATION));
/* 1298 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0));
/* 1299 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1300 */                   nData.clear();
/*      */                   
/* 1302 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1305 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1309 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1315 */             super.enableViewAction();
/*      */             
/* 1317 */             MapModeManager.this.updateMaxPopulation();
/*      */             
/* 1319 */             for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1320 */               if (!Game.getProvince(i).getSeaProvince()) {
/* 1321 */                 (Game.getProvince(i)).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(i).getPopulationTotal() / MapModeManager.this.POPULATION_MAX * 100.0F), 1.0F);
/*      */               }
/*      */             } 
/*      */             
/* 1325 */             Game.menuManager.rebuildInGame_RightPopulation();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1330 */             super.disableViewAction();
/* 1331 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_ECONOMY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1339 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/*      */               
/* 1341 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1343 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1344 */                 (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1345 */                 oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 1346 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1349 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1350 */                 (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1351 */                 oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 1352 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1355 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1362 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1363 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1364 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1366 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1367 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1368 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1369 */                   nData.clear();
/*      */                   
/* 1371 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1372 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1373 */                   nData.clear();
/*      */                   
/* 1375 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": "));
/* 1376 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getEconomyWithBonuses(), 100), Colors.COLOR_TEXT_ECONOMY));
/* 1377 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1378 */                   nData.clear();
/*      */                   
/* 1380 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1383 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1387 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1393 */             super.enableViewAction();
/* 1394 */             MapModeManager.this.updateMaxEconomy();
/*      */             
/* 1396 */             for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1397 */               if (!Game.getProvince(i).getSeaProvince()) {
/* 1398 */                 (Game.getProvince(i)).provinceColor = Colors.getEconomyColor((int)(Game.getProvince(i).getEconomyWithBonuses() / MapModeManager.this.ECONOMY_MAX * 100.0F), 1.0F);
/*      */               }
/*      */             } 
/*      */             
/* 1402 */             Game.menuManager.rebuildInGame_RightEconomy();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1407 */             super.disableViewAction();
/* 1408 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_UNREST = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1416 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/*      */               
/* 1418 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1420 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1421 */                 (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1422 */                 oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 1423 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1426 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1427 */                 (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1428 */                 oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 1429 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1432 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1439 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1440 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1441 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1443 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1444 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1445 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1446 */                   nData.clear();
/*      */                   
/* 1448 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1449 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1450 */                   nData.clear();
/*      */                   
/* 1452 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Unrest") + ": "));
/* 1453 */                   nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getRevulutionaryRisk(), 100) + "%", (Game.getProvince(Game.iHoveredProvinceID).getRevulutionaryRisk() == 0.0F) ? Colors.HOVER_NEUTRAL : Colors.HOVER_NEGATIVE));
/* 1454 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.revolutionRisk, CFG.PADDING, 0));
/* 1455 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1456 */                   nData.clear();
/*      */                   
/* 1458 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1461 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1465 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1471 */             super.enableViewAction();
/*      */             
/* 1473 */             for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1474 */               if (!Game.getProvince(i).getSeaProvince()) {
/* 1475 */                 if (Game.getProvince(i).getRevulutionaryRisk() < 0.5F) {
/* 1476 */                   (Game.getProvince(i)).provinceColor = MapModeManager.PROVINCE_GRAY;
/*      */                 } else {
/*      */                   
/* 1479 */                   (Game.getProvince(i)).provinceColor = Colors.getProvinceRedColor((int)(Game.getProvince(i).getRevulutionaryRisk() / 50.0F * 100.0F), 1.0F);
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1489 */             super.disableViewAction();
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*      */     this.MODE_PROVINCE_TAX = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1498 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/*      */               
/* 1500 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1502 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1503 */                 (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1504 */                 oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 1505 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1508 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1509 */                 (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 1510 */                 oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 1511 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1514 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1521 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1522 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1523 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1525 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1526 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1527 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1528 */                   nData.clear();
/*      */                   
/* 1530 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1531 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1532 */                   nData.clear();
/*      */                   
/* 1534 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": "));
/* 1535 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getTaxEfficiencyWithBonuses(), 100) + "%", Colors.COLOR_TEXT_ECONOMY));
/* 1536 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1537 */                   nData.clear();
/*      */                   
/* 1539 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1542 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1546 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1552 */             super.enableViewAction();
/* 1553 */             MapModeManager.this.updateMaxTax();
/*      */             
/* 1555 */             for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1556 */               if (!Game.getProvince(i).getSeaProvince()) {
/* 1557 */                 (Game.getProvince(i)).provinceColor = Colors.getProvinceTaxColor((int)(Game.getProvince(i).getTaxEfficiencyWithBonuses() / MapModeManager.this.TAX_MAX * 100.0F), 1.0F);
/*      */               }
/*      */             } 
/*      */             
/* 1561 */             Game.menuManager.rebuildInGame_RightTaxEfficiency();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1566 */             super.disableViewAction();
/* 1567 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DEVASTATION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1575 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 1577 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1579 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1580 */                 oSB.setColor(Colors.getProvinceDevastationColor((int)(Game.getProvince(Game.getProvinceInViewID(i)).getDevastation() / GameValues.siege.DEVASTATION_MAX * 100.0F), fProvinceAlpha));
/* 1581 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1584 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1585 */                 oSB.setColor(Colors.getProvinceDevastationColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i)).getDevastation() / GameValues.siege.DEVASTATION_MAX * 100.0F), fProvinceAlpha));
/* 1586 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1589 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1596 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1597 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1598 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1600 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1601 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1602 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1603 */                   nData.clear();
/*      */                   
/* 1605 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1606 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1607 */                   nData.clear();
/*      */                   
/* 1609 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": "));
/* 1610 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getDevastation() * 100.0F, 100) + "%", Colors.HOVER_GOLD));
/* 1611 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, 0));
/* 1612 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1613 */                   nData.clear();
/*      */                   
/* 1615 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1618 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1622 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1628 */             super.enableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_LOOT = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1636 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 1638 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1640 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1641 */                 oSB.setColor(Colors.getProvinceLootColor((int)(Game.getProvince(Game.getProvinceInViewID(i)).getLoot() * 100.0F), fProvinceAlpha));
/* 1642 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1645 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1646 */                 oSB.setColor(Colors.getProvinceLootColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i)).getLoot() * 100.0F), fProvinceAlpha));
/* 1647 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1650 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1657 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1658 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1659 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1661 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1662 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1663 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1664 */                   nData.clear();
/*      */                   
/* 1666 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1667 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1668 */                   nData.clear();
/*      */                   
/* 1670 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Loot") + ": "));
/* 1671 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getLoot() * 100.0F, 100) + "%", Colors.HOVER_GOLD));
/* 1672 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.loot, CFG.PADDING, 0));
/* 1673 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1674 */                   nData.clear();
/*      */                   
/* 1676 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Gold") + ": "));
/* 1677 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getLootValue(Game.iHoveredProvinceID), 100), Colors.HOVER_GOLD));
/* 1678 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1679 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1680 */                   nData.clear();
/*      */                   
/* 1682 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1685 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1689 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1695 */             super.enableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DEFENSE_LEVEL = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1703 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 1705 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1707 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1708 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getFortLevel() == 0) {
/* 1709 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } else {
/* 1711 */                   oSB.setColor(new Color(Colors.COLOR_PROVINCE_DEFENSE.r, Colors.COLOR_PROVINCE_DEFENSE.g, Colors.COLOR_PROVINCE_DEFENSE.b, fProvinceAlpha));
/*      */                 } 
/* 1713 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1716 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1717 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getFortLevel() == 0) {
/* 1718 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } else {
/* 1720 */                   oSB.setColor(new Color(Colors.COLOR_PROVINCE_DEFENSE.r, Colors.COLOR_PROVINCE_DEFENSE.g, Colors.COLOR_PROVINCE_DEFENSE.b, fProvinceAlpha));
/*      */                 } 
/* 1722 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1725 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1732 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1733 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1734 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1736 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1737 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1738 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1739 */                   nData.clear();
/*      */                   
/* 1741 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1742 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1743 */                   nData.clear();
/*      */                   
/* 1745 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + Game.getProvince(Game.iHoveredProvinceID).getFortLevel(), Images.fort, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 1746 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1747 */                   nData.clear();
/*      */                   
/* 1749 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1752 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1756 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1762 */             super.enableViewAction();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_DISEASES = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*      */               try {
/* 1771 */                 float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */                 
/* 1773 */                 ProvinceDraw.drawWastelandProvinces(oSB);
/*      */                 int i;
/* 1775 */                 for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1776 */                   if ((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague != null) {
/* 1777 */                     oSB.setColor(new Color(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague.id)).fR, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague.id)).fG, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getProvinceInViewID(i))).provincePlague.id)).fB, fProvinceAlpha));
/* 1778 */                     Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                   } 
/*      */                 } 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/* 1785 */                 for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1786 */                   if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague != null) {
/* 1787 */                     oSB.setColor(new Color(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague.id)).fR, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague.id)).fG, ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.getExtraProvinceInViewID(i))).provincePlague.id)).fB, fProvinceAlpha));
/* 1788 */                     Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                   } 
/*      */                 } 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/* 1795 */                 ProvinceDraw.drawOccupiedProvinces(oSB);
/* 1796 */               } catch (Exception ex) {
/* 1797 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1805 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1806 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1807 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1809 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1810 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1811 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1812 */                   nData.clear();
/*      */                   
/* 1814 */                   if ((Game.getProvince(Game.iHoveredProvinceID)).provincePlague != null) {
/* 1815 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1816 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 1817 */                     nData.clear();
/*      */                     
/* 1819 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Disease") + ": "));
/* 1820 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.iHoveredProvinceID)).provincePlague.id)).sName, Colors.HOVER_GOLD));
/* 1821 */                     nData.add(new MenuElement_HoverElement_Type_Disease(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.iHoveredProvinceID)).provincePlague.id)).iImageID, CFG.PADDING, 0));
/* 1822 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 1823 */                     nData.clear();
/*      */                     
/* 1825 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Deaths") + ": "));
/* 1826 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (Game.getProvince(Game.iHoveredProvinceID)).provincePlague.deaths), Colors.HOVER_GOLD));
/* 1827 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/* 1828 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 1829 */                     nData.clear();
/*      */                   } 
/*      */                   
/* 1832 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1835 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1839 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1845 */             super.enableViewAction();
/*      */             
/* 1847 */             Game.mapBG.updateActiveMapBGShader();
/*      */             
/* 1849 */             Renderer.drawArmyInProvince = false;
/* 1850 */             ProvinceDrawDetails.updateDrawProvinceDetails_Diseases();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1855 */             super.disableViewAction();
/*      */             
/* 1857 */             Game.mapBG.updateActiveMapBGShader();
/*      */             
/* 1859 */             Renderer.drawArmyInProvince = true;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_INFRASTRUCTURE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1867 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/*      */               
/* 1869 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1871 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1872 */                 oSB.setColor(Colors.getEconomyColor((int)(Game.getProvince(Game.getProvinceInViewID(i)).getInfrastructure() / GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL * 100.0F), fProvinceAlpha));
/* 1873 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 1876 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1877 */                 oSB.setColor(Colors.getEconomyColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i)).getInfrastructure() / GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL * 100.0F), fProvinceAlpha));
/* 1878 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 1881 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1888 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1889 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1890 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1892 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1893 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1894 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1895 */                   nData.clear();
/*      */                   
/* 1897 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1898 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1899 */                   nData.clear();
/*      */                   
/* 1901 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Infrastructure") + ": "));
/* 1902 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getInfrastructure() + " / " + (Game.getProvince(Game.iHoveredProvinceID)).iInfrastructureMax, Colors.HOVER_GOLD));
/* 1903 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0));
/* 1904 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1905 */                   nData.clear();
/*      */                   
/* 1907 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1910 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1914 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1920 */             super.enableViewAction();
/*      */             
/* 1922 */             Game.menuManager.rebuildInGame_RightInfrastructure();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1927 */             super.disableViewAction();
/* 1928 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_GOVERNMENT = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 1936 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 1938 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 1940 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1941 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1942 */                   oSB.setColor(new Color((Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[0], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[1], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[2], fProvinceAlpha));
/* 1943 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/* 1947 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1948 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1949 */                   oSB.setColor(new Color((Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[0], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[1], (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getIdeologyID())).Color[2], fProvinceAlpha));
/* 1950 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 1959 */                 if (Game.iHoveredProvinceID >= 0) {
/* 1960 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1961 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1963 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1964 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1965 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1966 */                   nData.clear();
/*      */                   
/* 1968 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1969 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1970 */                   nData.clear();
/*      */                   
/* 1972 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": "));
/* 1973 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.ideologiesManager.getIdeology(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getIdeologyID())).Name, Colors.HOVER_GOLD));
/* 1974 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1975 */                   nData.clear();
/*      */                   
/* 1977 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 1980 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 1984 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 1990 */             super.enableViewAction();
/*      */             
/* 1992 */             InGame_RightGovernment.iGovID = -1;
/* 1993 */             Game.menuManager.rebuildInGame_RightGovernment();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 1998 */             super.disableViewAction();
/* 1999 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_RELIGION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2007 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 2009 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 2011 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2012 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 2013 */                   oSB.setColor(new Color((Game.religionManager.getReligion(Game.getProvince(Game.getProvinceInViewID(i)).getReligion())).Color[0], (Game.religionManager.getReligion(Game.getProvince(Game.getProvinceInViewID(i)).getReligion())).Color[1], (Game.religionManager.getReligion(Game.getProvince(Game.getProvinceInViewID(i)).getReligion())).Color[2], fProvinceAlpha));
/* 2014 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/* 2018 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2019 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 2020 */                   oSB.setColor(new Color((Game.religionManager.getReligion(Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion())).Color[0], (Game.religionManager.getReligion(Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion())).Color[1], (Game.religionManager.getReligion(Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion())).Color[2], fProvinceAlpha));
/* 2021 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */ 
/*      */               
/* 2026 */               oSB.setShader(Renderer.shaderAlpha_Pattern);
/* 2027 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2028 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 2029 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);
/*      */                 }
/*      */               } 
/*      */               
/* 2033 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2034 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 2035 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);
/*      */                 }
/*      */               } 
/* 2038 */               oSB.setShader(Renderer.shaderDefault);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 2045 */                 if (Game.iHoveredProvinceID >= 0) {
/* 2046 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2047 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 2049 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 2050 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 2051 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2052 */                   nData.clear();
/*      */                   
/* 2054 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 2055 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2056 */                   nData.clear();
/*      */                   
/* 2058 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": "));
/* 2059 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, Colors.HOVER_GOLD));
/* 2060 */                   nData.add(new MenuElement_HoverElement_Type_Religion(Game.getProvince(Game.iHoveredProvinceID).getReligion(), CFG.PADDING, 0));
/* 2061 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2062 */                   nData.clear();
/*      */                   
/* 2064 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 2067 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 2071 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2077 */             super.enableViewAction();
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 2082 */             InGame_RightReligion.iReligionID = -1;
/* 2083 */             Game.menuManager.rebuildInGame_RightReligion();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2088 */             super.disableViewAction();
/* 2089 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_INCOME_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2097 */               MapModeManager.drawProvinces_DefaultHover_Player(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2103 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2109 */             super.enableViewAction();
/* 2110 */             MapModeManager.this.PROVINCE_INCOME_MAX = 0.15F;
/*      */             int i;
/* 2112 */             for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2113 */               if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceIncome() > MapModeManager.this.PROVINCE_INCOME_MAX) {
/* 2114 */                 MapModeManager.this.PROVINCE_INCOME_MAX = Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceIncome();
/*      */               }
/*      */             } 
/*      */             
/* 2118 */             MapModeManager.this.PROVINCE_INCOME_MAX *= 0.95F;
/*      */             
/* 2120 */             for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2121 */               (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.getProvinceIncomeColor((int)(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceIncome() / MapModeManager.this.PROVINCE_INCOME_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2127 */             super.disableViewAction();
/* 2128 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_EXPENSES_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2136 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2142 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2148 */             super.enableViewAction();
/* 2149 */             MapModeManager.this.PROVINCE_INCOME_MAX = 0.025F;
/*      */             int i;
/* 2151 */             for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2152 */               if ((Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).fProvinceMaintenance > MapModeManager.this.PROVINCE_INCOME_MAX) {
/* 2153 */                 MapModeManager.this.PROVINCE_INCOME_MAX = (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).fProvinceMaintenance;
/*      */               }
/*      */             } 
/*      */             
/* 2157 */             MapModeManager.this.PROVINCE_INCOME_MAX *= 0.95F;
/*      */             
/* 2159 */             for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2160 */               (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.getProvinceRedColor((int)((Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).fProvinceMaintenance / MapModeManager.this.PROVINCE_INCOME_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2166 */             super.disableViewAction();
/* 2167 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_CIV_POPULATION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2175 */               MapModeManager.updateDiplomacyProvinceColor(false);
/* 2176 */               ProvinceDraw.drawProvinces_Diplomacy_Hover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2182 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2188 */             super.enableViewAction();
/* 2189 */             MapModeManager.this.POPULATION_MAX = 1;
/*      */             
/* 2191 */             int civID = MapModeManager.diplomacyActiveCivID;
/*      */             int i;
/* 2193 */             for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 2194 */               if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal() > MapModeManager.this.POPULATION_MAX) {
/* 2195 */                 MapModeManager.this.POPULATION_MAX = Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal();
/*      */               }
/*      */             } 
/*      */             
/* 2199 */             MapModeManager.this.POPULATION_MAX = (int)(MapModeManager.this.POPULATION_MAX * 0.95F);
/*      */             
/* 2201 */             for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 2202 */               (Game.getProvince(Game.getCiv(civID).getProvinceID(i))).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal() / MapModeManager.this.POPULATION_MAX * 100.0F), 1.0F);
/*      */             }
/*      */             
/* 2205 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2210 */             super.disableViewAction();
/* 2211 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_CIV_ECONOMY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2219 */               MapModeManager.updateDiplomacyProvinceColor(false);
/* 2220 */               ProvinceDraw.drawProvinces_Diplomacy_Hover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2226 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2232 */             super.enableViewAction();
/* 2233 */             MapModeManager.this.ECONOMY_MAX = 1.0F;
/*      */             
/* 2235 */             int civID = MapModeManager.diplomacyActiveCivID;
/*      */             int i;
/* 2237 */             for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 2238 */               if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getEconomyWithBonuses() > MapModeManager.this.ECONOMY_MAX) {
/* 2239 */                 MapModeManager.this.ECONOMY_MAX = Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getEconomyWithBonuses();
/*      */               }
/*      */             } 
/*      */             
/* 2243 */             MapModeManager.this.ECONOMY_MAX *= 0.95F;
/*      */             
/* 2245 */             for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 2246 */               (Game.getProvince(Game.getCiv(civID).getProvinceID(i))).provinceColor = Colors.getEconomyColor((int)(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getEconomyWithBonuses() / MapModeManager.this.ECONOMY_MAX * 100.0F), 1.0F);
/*      */             }
/*      */             
/* 2249 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2254 */             super.disableViewAction();
/* 2255 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_MANPOWER_HOVER_PLAYER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2263 */               MapModeManager.drawProvinces_DefaultHover_Player(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2269 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2275 */             super.enableViewAction();
/* 2276 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F;
/*      */             int i;
/* 2278 */             for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2279 */               if (Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(Game.player.iCivID).getProvinceID(i)) > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2280 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*      */               }
/*      */             } 
/*      */             
/* 2284 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2286 */             for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2287 */               (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.getProvinceManpowerColor((int)(Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(Game.player.iCivID).getProvinceID(i)) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2293 */             super.disableViewAction();
/* 2294 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_CIV_STABILITY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2302 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2308 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2314 */             super.enableViewAction();
/*      */             
/* 2316 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 2317 */               if (!(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).haveACore || Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getCivID()).getReligionID()) {
/* 2318 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = Colors.HOVER_NEGATIVE;
/*      */               } else {
/*      */                 
/* 2321 */                 (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).provinceColor = (Game.getCiv(Game.player.iCivID)).civColorMap;
/*      */               } 
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2328 */             super.disableViewAction();
/* 2329 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_UNREST_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2337 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2343 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2349 */             super.enableViewAction();
/*      */             
/* 2351 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             
/* 2353 */             for (int i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2354 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getRevulutionaryRisk() < 0.5F) {
/* 2355 */                 (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = MapModeManager.PROVINCE_GRAY;
/*      */               } else {
/*      */                 
/* 2358 */                 (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceRedColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getRevulutionaryRisk() / 50.0F * 100.0F), 1.0F);
/*      */               } 
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2365 */             super.disableViewAction();
/* 2366 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_MANPOWER_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2374 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2380 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2386 */             super.enableViewAction();
/* 2387 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F;
/*      */             
/* 2389 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2391 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2392 */               if (Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(activeCivID).getProvinceID(i)) > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2393 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(activeCivID).getProvinceID(i));
/*      */               }
/*      */             } 
/*      */             
/* 2397 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2399 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2400 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceManpowerColor((int)(Game.getManpowerMaxFromProvinceManpowerLvl(Game.getCiv(activeCivID).getProvinceID(i)) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2406 */             super.disableViewAction();
/* 2407 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_TAX_EFFICIENCY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2415 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2421 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2427 */             super.enableViewAction();
/* 2428 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F;
/*      */             
/* 2430 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2432 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2433 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2434 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses();
/*      */               }
/*      */             } 
/*      */             
/* 2438 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2440 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2441 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceTaxColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getTaxEfficiencyWithBonuses() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2447 */             super.disableViewAction();
/* 2448 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_ECONOMY_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2456 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2462 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2468 */             super.enableViewAction();
/* 2469 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.15F;
/*      */             
/* 2471 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2473 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2474 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getEconomyWithBonuses() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2475 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getEconomyWithBonuses();
/*      */               }
/*      */             } 
/*      */             
/* 2479 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2481 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2482 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceEconomyColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getEconomyWithBonuses() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2488 */             super.disableViewAction();
/* 2489 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_FORTS_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2497 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2503 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2509 */             super.enableViewAction();
/* 2510 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2512 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2514 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2515 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getFortLevel() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2516 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getFortLevel();
/*      */               }
/*      */             } 
/*      */             
/* 2520 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2522 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2523 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceFortColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getFortLevel() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2529 */             super.disableViewAction();
/* 2530 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_PROVINCE_INCOME_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2538 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2544 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2550 */             super.enableViewAction();
/* 2551 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2553 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2555 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2556 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getProvinceIncome() - (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceMaintenance > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2557 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getProvinceIncome() - (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceMaintenance;
/*      */               }
/*      */             } 
/*      */             
/* 2561 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2563 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2564 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceIncomeColor((int)((Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getProvinceIncome() - (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceMaintenance) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2570 */             super.disableViewAction();
/* 2571 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_INFRASTRUCTURE_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2579 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2585 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2591 */             super.enableViewAction();
/* 2592 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2594 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2596 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2597 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getInfrastructure() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2598 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getInfrastructure();
/*      */               }
/*      */             } 
/*      */             
/* 2602 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2604 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2605 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceInfrastructureColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getInfrastructure() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2611 */             super.disableViewAction();
/* 2612 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_PROVINCE_VALUE_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2620 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2626 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2632 */             super.enableViewAction();
/* 2633 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2635 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2637 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2638 */               if ((Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceValue > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2639 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceValue;
/*      */               }
/*      */             } 
/*      */             
/* 2643 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2645 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2646 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceProvinceValueColor((int)((Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).fProvinceValue / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2652 */             super.disableViewAction();
/* 2653 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_LOOT_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2661 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2667 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2673 */             super.enableViewAction();
/* 2674 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2676 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2678 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2679 */               if (Game.getLootValue(Game.getCiv(activeCivID).getProvinceID(i)) > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2680 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getLootValue(Game.getCiv(activeCivID).getProvinceID(i));
/*      */               }
/*      */             } 
/*      */             
/* 2684 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2686 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2687 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceLootColor((int)(Game.getLootValue(Game.getCiv(activeCivID).getProvinceID(i)) / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2693 */             super.disableViewAction();
/* 2694 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_DEVASTATION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2702 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2708 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2714 */             super.enableViewAction();
/* 2715 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2717 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2719 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2720 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getDevastation() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2721 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getDevastation();
/*      */               }
/*      */             } 
/*      */             
/* 2725 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2727 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2728 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getProvinceDevastationColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getDevastation() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2734 */             super.disableViewAction();
/* 2735 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_GROWTH_RATE_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2743 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2749 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2755 */             super.enableViewAction();
/* 2756 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 0.1F;
/*      */             
/* 2758 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2760 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2761 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getGrowthRateWithBonuses() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2762 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getGrowthRateWithBonuses();
/*      */               }
/*      */             } 
/*      */             
/* 2766 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2768 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2769 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getGrowthRateWithBonuses() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2775 */             super.disableViewAction();
/* 2776 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_POPULATION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2784 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */             }
/*      */           },  new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2790 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2796 */             super.enableViewAction();
/* 2797 */             MapModeManager.this.PROVINCE_MANPOWER_MAX = 1.0F;
/*      */             
/* 2799 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             int i;
/* 2801 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2802 */               if (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getPopulationTotal() > MapModeManager.this.PROVINCE_MANPOWER_MAX) {
/* 2803 */                 MapModeManager.this.PROVINCE_MANPOWER_MAX = Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getPopulationTotal();
/*      */               }
/*      */             } 
/*      */             
/* 2807 */             MapModeManager.this.PROVINCE_MANPOWER_MAX *= 0.95F;
/*      */             
/* 2809 */             for (i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2810 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = Colors.getPopulationColor((int)(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getPopulationTotal() / MapModeManager.this.PROVINCE_MANPOWER_MAX * 100.0F), 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2816 */             super.disableViewAction();
/* 2817 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_PROVINCE_RELIGION_HOVER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2825 */               int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */               
/* 2827 */               MapModeManager.drawProvinces_DefaultHover(oSB);
/*      */               
/* 2829 */               oSB.setShader(Renderer.shaderAlpha_Pattern); int i;
/* 2830 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2831 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0 && 
/* 2832 */                   Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == activeCivID && 
/* 2833 */                   Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 2834 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);
/*      */                 }
/*      */               } 
/*      */ 
/*      */ 
/*      */               
/* 2840 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2841 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0 && 
/* 2842 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == activeCivID && 
/* 2843 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 2844 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);
/*      */                 }
/*      */               } 
/*      */ 
/*      */               
/* 2849 */               oSB.setShader(Renderer.shaderDefault);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/* 2855 */               Game.provinceHover_Informations = MapModeManager.getProvinceHover_Default();
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2861 */             super.enableViewAction();
/*      */             
/* 2863 */             int activeCivID = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */             
/* 2865 */             for (int i = 0; i < Game.getCiv(activeCivID).getNumOfProvinces(); i++) {
/* 2866 */               (Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i))).provinceColor = new Color((Game.religionManager.getReligion(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getReligion())).Color[0], (Game.religionManager.getReligion(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getReligion())).Color[1], (Game.religionManager.getReligion(Game.getProvince(Game.getCiv(activeCivID).getProvinceID(i)).getReligion())).Color[2], 1.0F);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2872 */             super.disableViewAction();
/* 2873 */             MapModeManager.lTime = 0L;
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*      */     this.MODE_PROVINCE_INCOME = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2882 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/*      */               
/* 2884 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 2886 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2887 */                 (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 2888 */                 oSB.setColor((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor);
/* 2889 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 2892 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2893 */                 (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a = fProvinceAlpha;
/* 2894 */                 oSB.setColor((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor);
/* 2895 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 2898 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 2905 */                 if (Game.iHoveredProvinceID >= 0) {
/* 2906 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2907 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 2909 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 2910 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 2911 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2912 */                   nData.clear();
/*      */                   
/* 2914 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 2915 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2916 */                   nData.clear();
/*      */                   
/* 2918 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceIncome") + ": "));
/* 2919 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getProvinceIncome(), 100), Colors.COLOR_TEXT_GOLD));
/* 2920 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2921 */                   nData.clear();
/*      */                   
/* 2923 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 2926 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 2930 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 2936 */             super.enableViewAction();
/* 2937 */             MapModeManager.this.updateMaxProvinceIncome();
/*      */             
/* 2939 */             for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 2940 */               if (!Game.getProvince(i).getSeaProvince()) {
/* 2941 */                 (Game.getProvince(i)).provinceColor = Colors.getProvinceIncomeColor((int)(Game.getProvince(i).getProvinceIncome() / MapModeManager.this.PROVINCE_INCOME_MAX * 100.0F), 1.0F);
/*      */               }
/*      */             } 
/*      */             
/* 2945 */             Game.menuManager.rebuildInGame_RightProvinceIncome();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 2950 */             super.disableViewAction();
/* 2951 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_NEW_ARMY_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 2959 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 2961 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               
/*      */               int i;
/*      */               
/* 2965 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2966 */                 Province province = Game.getProvince(Game.getProvinceInViewID(i));
/*      */                 
/* 2968 */                 if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 2969 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                 } else {
/*      */                   
/* 2972 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 2975 */                 province.drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 2978 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2979 */                 Province province = Game.getProvince(Game.getExtraProvinceInViewID(i));
/*      */                 
/* 2981 */                 if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 2982 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                 } else {
/*      */                   
/* 2985 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 2988 */                 province.drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 2991 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 2998 */                 if (Game.iHoveredProvinceID >= 0) {
/* 2999 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3000 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3002 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3003 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3004 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3005 */                   nData.clear();
/*      */                   
/* 3007 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 3008 */                     Game.setCursorRecruit();
/*      */                   } else {
/*      */                     
/* 3011 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 3014 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 3018 */                 Game.setCursorX();
/*      */               }
/* 3020 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3024 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 3030 */             super.enableViewAction();
/*      */             
/* 3032 */             Game.setCursorRecruit();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3037 */             super.disableViewAction();
/*      */             
/* 3039 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_MERCENARIES_CHOOSE_PROVINCE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3047 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3049 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 3051 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3052 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3053 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                 } else {
/*      */                   
/* 3056 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3059 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3062 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3063 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3064 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                 } else {
/*      */                   
/* 3067 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3070 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 3073 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3080 */                 if (Game.iHoveredProvinceID >= 0) {
/* 3081 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3082 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3084 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3085 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3086 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3087 */                   nData.clear();
/*      */                   
/* 3089 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 3090 */                     Game.setCursorRecruit();
/*      */                   } else {
/*      */                     
/* 3093 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 3096 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 3100 */                 Game.setCursorX();
/*      */               }
/* 3102 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3106 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 3112 */             super.enableViewAction();
/*      */             
/* 3114 */             Game.setCursorRecruit();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3119 */             super.disableViewAction();
/*      */             
/* 3121 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_RECRUIT_ARMY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3129 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3131 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               
/* 3133 */               boolean canRecruit = ((Game.getCiv(Game.player.iCivID)).fGold >= Game.armyRecruit.cost);
/*      */               int i;
/* 3135 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3136 */                 Province province = Game.getProvince(Game.getProvinceInViewID(i));
/*      */                 
/* 3138 */                 if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 3139 */                   if (province.isOccupied() || !canRecruit) {
/* 3140 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3142 */                   else if (province.provBonuses.RecruitArmyCostInProvince != 0.0F) {
/* 3143 */                     float fArmyCost = province.provBonuses.RecruitArmyCostInProvince / 35.0F;
/*      */                     
/* 3145 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r + MapModeManager.PROVINCE_GREEN.r * fArmyCost, MapModeManager.PROVINCE_GREEN.g + MapModeManager.PROVINCE_GREEN.g * fArmyCost, MapModeManager.PROVINCE_GREEN.b + MapModeManager.PROVINCE_GREEN.b * fArmyCost, fProvinceAlpha));
/*      */                   
/*      */                   }
/*      */                   else {
/*      */ 
/*      */                     
/* 3151 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3155 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3158 */                 province.drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3161 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3162 */                 Province province = Game.getProvince(Game.getExtraProvinceInViewID(i));
/*      */                 
/* 3164 */                 if (province.getCivID() == Game.player.iCivID || Game.getCiv(province.getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 3165 */                   if (province.isOccupied() || !canRecruit) {
/* 3166 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3168 */                   else if (province.provBonuses.RecruitArmyCostInProvince != 0.0F) {
/* 3169 */                     float fArmyCost = province.provBonuses.RecruitArmyCostInProvince / 35.0F;
/*      */                     
/* 3171 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r + MapModeManager.PROVINCE_GREEN.r * fArmyCost, MapModeManager.PROVINCE_GREEN.g + MapModeManager.PROVINCE_GREEN.g * fArmyCost, MapModeManager.PROVINCE_GREEN.b + MapModeManager.PROVINCE_GREEN.b * fArmyCost, fProvinceAlpha));
/*      */                   
/*      */                   }
/*      */                   else {
/*      */ 
/*      */                     
/* 3177 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3181 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3184 */                 province.drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 3187 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3194 */                 if (Game.iHoveredProvinceID >= 0) {
/* 3195 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3196 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3198 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 3199 */                     float fCost = ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iHoveredProvinceID, Game.armyRecruit.unitID, Game.armyRecruit.armyID);
/* 3200 */                     int iTime = ArmyManager.getRecruitmentTime(Game.player.iCivID, Game.iHoveredProvinceID, Game.armyRecruit.unitID, Game.armyRecruit.armyID);
/*      */                     
/* 3202 */                     if ((Game.getCiv(Game.player.iCivID)).fGold >= fCost) {
/* 3203 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToRecruit") + ": "));
/* 3204 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(Game.armyRecruit.unitID)).get(Game.armyRecruit.armyID)).Name, Colors.COLOR_TEXT_GOLD));
/* 3205 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3206 */                       nData.clear();
/*      */                     } else {
/*      */                       
/* 3209 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 3210 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.armyRecruit.cost, Colors.COLOR_TEXT_GOLD));
/* 3211 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3212 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3213 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3216 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3217 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3218 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3219 */                     nData.clear();
/*      */                     
/* 3221 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3222 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fCost, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3223 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3224 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3225 */                     nData.clear();
/*      */                     
/* 3227 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3228 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + iTime, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3229 */                     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 3230 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3231 */                     nData.clear();
/*      */                     
/* 3233 */                     if (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total >= (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) {
/* 3234 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3235 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total) + " / " + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 3236 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/* 3237 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3238 */                       nData.clear();
/*      */                       
/* 3240 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyRecruitmentCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3241 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 3242 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3243 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3244 */                       nData.clear();
/*      */                     } else {
/*      */                       
/* 3247 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3248 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total) + " / " + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3249 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/* 3250 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3251 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3254 */                     if ((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince != 0.0F) {
/* 3255 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyRecruitmentCostInProvince") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3256 */                       nData.add(new MenuElement_HoverElement_Type_Text((((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince, 100) + "%", CFG.FONT_BOLD_SMALL, ((Game.getProvince(Game.iHoveredProvinceID)).provBonuses.RecruitArmyCostInProvince > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 3257 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3258 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3259 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3262 */                     if (CFG.isDesktop()) {
/* 3263 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3264 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3265 */                       nData.clear();
/*      */                       
/* 3267 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToRecruitXRegiments", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3268 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3269 */                       nData.clear();
/*      */                       
/* 3271 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CtrlClickToRecruitXRegimentsInASingleProvince", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3272 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3273 */                       nData.clear();
/*      */                     } 
/*      */ 
/*      */                     
/* 3277 */                     Game.setCursorRecruit();
/*      */                   } else {
/*      */                     
/* 3280 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3281 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3282 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3283 */                     nData.clear();
/*      */                     
/* 3285 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 3288 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 3289 */                     boolean addOnce = true;
/* 3290 */                     int days = 0;
/*      */                     
/* 3292 */                     for (int i = 0; i < Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getArmyRecruitSize(); i++) {
/* 3293 */                       for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).size(); j++) {
/* 3294 */                         if (Game.iHoveredProvinceID == ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).provinceID) {
/*      */                           
/* 3296 */                           if (addOnce) {
/* 3297 */                             addOnce = false;
/*      */                             
/* 3299 */                             nData.add(new MenuElement_HoverElement_Type_Line());
/* 3300 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 3301 */                             nData.clear();
/*      */                             
/* 3303 */                             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3304 */                             nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3305 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 3306 */                             nData.clear();
/*      */                           } 
/*      */                           
/* 3309 */                           nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), 0, CFG.PADDING));
/* 3310 */                           nData.add(new MenuElement_HoverElement_Type_Text(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).armyID)).Name + ": ", CFG.FONT_REGULAR_SMALL));
/* 3311 */                           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", days + ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3312 */                           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 3313 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 3314 */                           nData.clear();
/*      */                           
/* 3316 */                           days += ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).lArmyRecruit.get(i)).get(j)).timeLeft;
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                   
/* 3322 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 3326 */                 Game.setCursorX();
/*      */               }
/* 3328 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3332 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 3338 */             super.enableViewAction();
/*      */             
/* 3340 */             Game.setCursorRecruit();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3345 */             super.disableViewAction();
/*      */             
/* 3347 */             Game.setCursorDefault();
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void playSFX_ProvinceClick() {}
/*      */         });
/*      */     this.MODE_TERRAIN = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB) {
/* 3360 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * 1.5F * MapModeManager.fAlphaAnimation;
/*      */               
/* 3362 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 3364 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3365 */                 oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[0], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[1], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[2], fProvinceAlpha));
/* 3366 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3369 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3370 */                 oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[0], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[1], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[2], fProvinceAlpha));
/* 3371 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 3374 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3381 */                 if (Game.iHoveredProvinceID >= 0) {
/* 3382 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3383 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3385 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 3386 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3387 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3388 */                   nData.clear();
/*      */                   
/* 3390 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 3391 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3392 */                   nData.clear();
/*      */                   
/* 3394 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": "));
/* 3395 */                   nData.add(new MenuElement_HoverElement_Type_Text(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.iHoveredProvinceID).getTerrainID())).Name, Colors.COLOR_TEXT_GOLD));
/* 3396 */                   nData.add(new MenuElement_HoverElement_Type_Terrain(Game.getProvince(Game.iHoveredProvinceID).getTerrainID(), Game.iHoveredProvinceID, CFG.PADDING, 0));
/* 3397 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3398 */                   nData.clear();
/*      */                   
/* 3400 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   return;
/*      */                 } 
/* 3403 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3407 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           }));
/*      */ 
/*      */ 
/*      */     
/*      */     this.MODE_GOODS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3417 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3419 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */ 
/*      */               
/* 3422 */               if ((Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getResourceID() >= 0) || InGame_RightGoods.iActiveResID >= 0) {
/* 3423 */                 int resID = 0;
/* 3424 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getResourceID() >= 0) {
/* 3425 */                   resID = Game.getProvince(Game.iActiveProvince).getResourceID();
/*      */                 } else {
/*      */                   
/* 3428 */                   resID = InGame_RightGoods.iActiveResID;
/*      */                 } 
/*      */                 int i;
/* 3431 */                 for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3432 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).getResourceID() == resID) {
/*      */                     
/* 3434 */                     oSB.setColor(new Color(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[0], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[1], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[2], fProvinceAlpha));
/* 3435 */                     Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                   } 
/*      */                 } 
/*      */                 
/* 3439 */                 for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3440 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID() == resID) {
/*      */                     
/* 3442 */                     oSB.setColor(new Color(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[0], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[1], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[2], fProvinceAlpha));
/* 3443 */                     Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                   } 
/*      */                 } 
/*      */               } else {
/*      */                 int i;
/* 3448 */                 for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3449 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getProvinceInViewID(i)).getResourceID() >= 0) {
/* 3450 */                     oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */                     
/* 3452 */                     Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                   } 
/*      */                 } 
/*      */                 
/* 3456 */                 for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3457 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0 && Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID() >= 0) {
/* 3458 */                     oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */                     
/* 3460 */                     Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */               
/* 3465 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3472 */                 if (Game.iHoveredProvinceID >= 0) {
/* 3473 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3474 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3476 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 3477 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3478 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3479 */                   nData.clear();
/*      */                   
/* 3481 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 3482 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3483 */                   nData.clear();
/*      */                   
/* 3485 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 3486 */                   nData.add(new MenuElement_HoverElement_Type_Text(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.iHoveredProvinceID).getResourceID())).Name, Colors.COLOR_TEXT_GOLD));
/* 3487 */                   nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.PADDING, 0));
/* 3488 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3489 */                   nData.clear();
/*      */                   
/* 3491 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 3495 */                 Game.setCursorX();
/*      */               }
/* 3497 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3501 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 3507 */             super.enableViewAction();
/*      */             
/* 3509 */             InGame_RightGoods.iActiveResID = -1;
/* 3510 */             Game.menuManager.rebuildInGame_RightGoods();
/*      */             
/* 3512 */             Renderer.drawArmyInProvince = false;
/* 3513 */             ProvinceDrawDetails.updateDrawProvinceDetails_Goods();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3518 */             super.disableViewAction();
/*      */             
/* 3520 */             Renderer.drawArmyInProvince = true;
/*      */             
/* 3522 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*      */     this.MODE_WONDERS = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3531 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3533 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               
/*      */               int i;
/* 3536 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3537 */                 if ((Game.getProvince(Game.getProvinceInViewID(i))).wonderID >= 0) {
/* 3538 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).getWonderBuilt()) {
/* 3539 */                     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha));
/*      */                   } else {
/* 3541 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fProvinceAlpha));
/*      */                   } 
/*      */                   
/* 3544 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/* 3548 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3549 */                 if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).wonderID >= 0) {
/* 3550 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getWonderBuilt()) {
/* 3551 */                     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha));
/*      */                   } else {
/* 3553 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fProvinceAlpha));
/*      */                   } 
/*      */                   
/* 3556 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/* 3560 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3567 */                 if (Game.iHoveredProvinceID >= 0 && (Game.getProvince(Game.iHoveredProvinceID)).wonderID >= 0) {
/* 3568 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3569 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3571 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 3572 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3573 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3574 */                   nData.clear();
/*      */                   
/* 3576 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 3577 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3578 */                   nData.clear();
/*      */                   
/* 3580 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Wonder") + ": "));
/* 3581 */                   nData.add(new MenuElement_HoverElement_Type_Text(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(Game.iHoveredProvinceID)).wonderID)).Name, Colors.COLOR_TEXT_GOLD));
/* 3582 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3583 */                   nData.clear();
/*      */ 
/*      */ 
/*      */                   
/* 3587 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 3591 */                 Game.setCursorX();
/*      */               }
/* 3593 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3597 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 3603 */             super.enableViewAction();
/*      */             
/* 3605 */             Renderer.drawArmyInProvince = false;
/* 3606 */             ProvinceDrawDetails.updateDrawProvinceDetails_Wonders();
/*      */             
/* 3608 */             Game.menuManager.rebuildInGame_RightWonders();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3613 */             super.disableViewAction();
/*      */             
/* 3615 */             Renderer.drawArmyInProvince = true;
/*      */             
/* 3617 */             if (Game.menuManager.getVisibleInGame_Wonder()) {
/* 3618 */               Game.menuManager.setVisibleInGame_Wonder(false);
/*      */             }
/*      */             
/* 3621 */             MapModeManager.updateRightMenu();
/*      */           }
/*      */         });
/*      */ 
/*      */ 
/*      */     
/*      */     this.MODE_INVEST_IN_ECONOMY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3631 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3633 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 3635 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3636 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3637 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getInvestCost(Game.getProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getProvinceInViewID(i)) || Game.canInvestInEconomy(Game.getProvinceInViewID(i))) {
/* 3638 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3640 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceInvestSize == 1) {
/* 3641 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 3643 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceInvestSize > 0) {
/* 3644 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceInvestSize - 1), fProvinceAlpha));
/*      */                   }
/*      */                   else {
/*      */                     
/* 3648 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3652 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3655 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3658 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3659 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3660 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getInvestCost(Game.getExtraProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getExtraProvinceInViewID(i)) || Game.canInvestInEconomy(Game.getExtraProvinceInViewID(i))) {
/* 3661 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3663 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceInvestSize == 1) {
/* 3664 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceInvestDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 3666 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceInvestSize > 0) {
/* 3667 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceInvestSize - 1), fProvinceAlpha));
/*      */                   }
/*      */                   else {
/*      */                     
/* 3671 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3675 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3678 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3681 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */ 
/*      */             
/*      */             public void build() {}
/*      */           })
/*      */         {
/*      */           
/*      */           public void enableViewAction()
/*      */           {
/* 3693 */             super.enableViewAction();
/*      */ 
/*      */ 
/*      */             
/* 3697 */             Renderer.drawArmyInProvince = false;
/* 3698 */             ProvinceDrawDetails.updateDrawProvinceDetails_Goods_InvestInEconomy();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3703 */             super.disableViewAction();
/*      */             
/* 3705 */             Renderer.drawArmyInProvince = true;
/*      */             
/* 3707 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*      */     this.MODE_DEVELOP_INFRASTRUCTURE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3716 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3718 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 3720 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3721 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3722 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getDevelopInfrastructureCost(Game.getProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getDevelopInfrastructureCostLegacy(Game.getProvinceInViewID(i))) {
/* 3723 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3725 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceDevelopInfrastructureSize == 1) {
/* 3726 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 3728 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceDevelopInfrastructureSize > 0) {
/* 3729 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceDevelopInfrastructureSize - 1), fProvinceAlpha));
/*      */                   }
/*      */                   else {
/*      */                     
/* 3733 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3737 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3740 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3743 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3744 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3745 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getDevelopInfrastructureCost(Game.getExtraProvinceInViewID(i)) || (Game.getCiv(Game.player.iCivID)).fLegacy < Game.getDevelopInfrastructureCostLegacy(Game.getExtraProvinceInViewID(i))) {
/* 3746 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3748 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceDevelopInfrastructureSize == 1) {
/* 3749 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceDevelopInfrastructureDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 3751 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceDevelopInfrastructureSize > 0) {
/* 3752 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceDevelopInfrastructureSize - 1), fProvinceAlpha));
/*      */                   }
/*      */                   else {
/*      */                     
/* 3756 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3760 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3763 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3766 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3773 */                 if (Game.iHoveredProvinceID >= 0) {
/* 3774 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3775 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3777 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 3778 */                     if ((Game.getProvince(Game.iHoveredProvinceID)).iInfrastructureMax > Game.getProvince(Game.iHoveredProvinceID).getInfrastructure() + (Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize) {
/* 3779 */                       if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getDevelopInfrastructureCost(Game.iHoveredProvinceID)) {
/* 3780 */                         if ((Game.getCiv(Game.player.iCivID)).fLegacy >= Game.getDevelopInfrastructureCostLegacy(Game.iHoveredProvinceID)) {
/* 3781 */                           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToDevelopInfrastructure"), Colors.HOVER_GOLD));
/* 3782 */                           nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.infrastructureUp, CFG.PADDING, 0));
/* 3783 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 3784 */                           nData.clear();
/*      */                           
/* 3786 */                           Game.setCursorInfrastructure();
/*      */                         } else {
/*      */                           
/* 3789 */                           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientLegacy") + ": ", Colors.HOVER_NEGATIVE));
/* 3790 */                           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDevelopInfrastructureCostLegacy(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 3791 */                           nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 3792 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 3793 */                           nData.clear();
/*      */                           
/* 3795 */                           Game.setCursorX();
/*      */                         } 
/*      */                       } else {
/*      */                         
/* 3799 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 3800 */                         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDevelopInfrastructureCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 3801 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3802 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3803 */                         nData.clear();
/*      */                         
/* 3805 */                         Game.setCursorX();
/*      */                       } 
/*      */                     }
/*      */                     
/* 3809 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3810 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3811 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3812 */                     nData.clear();
/*      */                     
/* 3814 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Infrastructure") + ": "));
/* 3815 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getInfrastructure() + " / " + (Game.getProvince(Game.iHoveredProvinceID)).iInfrastructureMax, Colors.HOVER_GOLD));
/* 3816 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0));
/* 3817 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3818 */                     nData.clear();
/*      */                     
/* 3820 */                     if ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize > 1) {
/* 3821 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3822 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3823 */                       nData.clear();
/*      */                       
/* 3825 */                       int tDays = 0;
/*      */                       
/* 3827 */                       for (int i = 0; i < (Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize; i++) {
/* 3828 */                         tDays += ((ProvinceInvest)(Game.getProvince(Game.iHoveredProvinceID)).provinceDevelopInfrastructureDaysLeft.get(i)).daysLeft;
/*      */                       }
/*      */                       
/* 3831 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3832 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceDevelopInfrastructureSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */                       
/* 3834 */                       nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3835 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 3836 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3837 */                       nData.clear();
/*      */                     } 
/*      */                   } else {
/*      */                     
/* 3841 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3842 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3843 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3844 */                     nData.clear();
/*      */                     
/* 3846 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 3849 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 3853 */                 Game.setCursorX();
/*      */               }
/* 3855 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 3859 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 3865 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 3872 */             super.disableViewAction();
/*      */             
/* 3874 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_INCREASE_TAX_EFFICIENCY = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 3882 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 3884 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 3886 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 3887 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3888 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseTaxEfficiencyCost(Game.getProvinceInViewID(i))) {
/* 3889 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3891 */                   else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getProvinceInViewID(i))) {
/* 3892 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3894 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize == 1) {
/* 3895 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 3897 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize > 0) {
/* 3898 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize - 1), fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 3901 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3905 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3908 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3911 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 3912 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 3913 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseTaxEfficiencyCost(Game.getExtraProvinceInViewID(i))) {
/* 3914 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3916 */                   else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getExtraProvinceInViewID(i))) {
/* 3917 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 3919 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize == 1) {
/* 3920 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 3922 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize > 0) {
/* 3923 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseTaxEfficiencySize - 1), fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 3926 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 3930 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 3933 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 3936 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 3943 */                 if (Game.iHoveredProvinceID >= 0) {
/* 3944 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3945 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3947 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 3948 */                     if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getIncreaseTaxEfficiencyCost(Game.iHoveredProvinceID)) {
/* 3949 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreaseLocalTaxEfficiency"), Colors.HOVER_GOLD));
/* 3950 */                       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 3951 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3952 */                       nData.clear();
/*      */                     } else {
/*      */                       
/* 3955 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 3956 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 3957 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3958 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3959 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3962 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 3963 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 3964 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3965 */                     nData.clear();
/*      */                     
/* 3967 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": "));
/* 3968 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getTaxEfficiencyWithBonuses(), 100) + "%", Colors.HOVER_GOLD));
/* 3969 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, 0));
/* 3970 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3971 */                     nData.clear();
/*      */                     
/* 3973 */                     if ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceIncreaseTaxEfficiencySize > 1) {
/* 3974 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3975 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3976 */                       nData.clear();
/*      */                       
/* 3978 */                       int tDays = 0;
/*      */                       
/* 3980 */                       for (int i = 0; i < (Game.getProvince(Game.iHoveredProvinceID)).iProvinceIncreaseTaxEfficiencySize; i++) {
/* 3981 */                         tDays += ((ProvinceInvest)(Game.getProvince(Game.iHoveredProvinceID)).provinceIncreasTaxEfficiencyDaysLeft.get(i)).daysLeft;
/*      */                       }
/*      */                       
/* 3984 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3985 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceIncreaseTaxEfficiencySize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */                       
/* 3987 */                       nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3988 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 3989 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3990 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3993 */                     if (CFG.isDesktop()) {
/* 3994 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3995 */                       nElements.add(new MenuElement_HoverElement(nData, false));
/* 3996 */                       nData.clear();
/*      */                       
/* 3998 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToIncreaseTaxationEfficiencyXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3999 */                       nElements.add(new MenuElement_HoverElement(nData, false));
/* 4000 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 4003 */                     Game.setCursorTax();
/*      */                   } else {
/*      */                     
/* 4006 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4007 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4008 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4009 */                     nData.clear();
/*      */                     
/* 4011 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4014 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4018 */                 Game.setCursorX();
/*      */               }
/* 4020 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 4024 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4030 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4037 */             super.disableViewAction();
/*      */             
/* 4039 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_INCREASE_GROWTH_RATE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 4047 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 4049 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 4051 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4052 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4053 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseGrowthRateCost(Game.getProvinceInViewID(i))) {
/* 4054 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 4056 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize == 1) {
/* 4057 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4059 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize > 0) {
/* 4060 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize - 1), fProvinceAlpha));
/*      */                   }
/*      */                   else {
/*      */                     
/* 4064 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4068 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4071 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 4074 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4075 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4076 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseGrowthRateCost(Game.getExtraProvinceInViewID(i))) {
/* 4077 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 4079 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize == 1) {
/* 4080 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseGrowthRateDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4082 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize > 0) {
/* 4083 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseGrowthRateSize - 1), fProvinceAlpha));
/*      */                   }
/*      */                   else {
/*      */                     
/* 4087 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4091 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4094 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 4097 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 4104 */                 if (Game.iHoveredProvinceID >= 0) {
/* 4105 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4106 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4108 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 4109 */                     if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getIncreaseGrowthRateCost(Game.iHoveredProvinceID)) {
/* 4110 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreasePopulationGrowthRate"), Colors.HOVER_GOLD));
/* 4111 */                       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationGrowth, CFG.PADDING, 0));
/* 4112 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4113 */                       nData.clear();
/*      */                       
/* 4115 */                       Game.setCursorPopulationGrowth();
/*      */                     } else {
/*      */                       
/* 4118 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 4119 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseGrowthRateCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 4120 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4121 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4122 */                       nData.clear();
/*      */                       
/* 4124 */                       Game.setCursorX();
/*      */                     } 
/*      */                     
/* 4127 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4128 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4129 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4130 */                     nData.clear();
/*      */                     
/* 4132 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": "));
/* 4133 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getGrowthRateWithBonuses(), 10) + "%", Colors.HOVER_GOLD));
/* 4134 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 4135 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4136 */                     nData.clear();
/*      */                     
/* 4138 */                     if (CFG.isDesktop()) {
/* 4139 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4140 */                       nElements.add(new MenuElement_HoverElement(nData, false));
/* 4141 */                       nData.clear();
/*      */                       
/* 4143 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToIncreaseGrowthRateXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 4144 */                       nElements.add(new MenuElement_HoverElement(nData, false));
/* 4145 */                       nData.clear();
/*      */                     } 
/*      */                   } else {
/*      */                     
/* 4149 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4150 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4151 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4152 */                     nData.clear();
/*      */                     
/* 4154 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4157 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4161 */                 Game.setCursorX();
/*      */               }
/* 4163 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 4167 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4173 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4180 */             super.disableViewAction();
/*      */             
/* 4182 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_INCREASE_MANPOWER = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 4190 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 4192 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 4194 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4195 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4196 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied()) {
/* 4197 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 4199 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseManpowerSize == 1) {
/* 4200 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4202 */                   else if ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseManpowerSize > 0) {
/* 4203 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getProvinceInViewID(i))).iProvinceIncreaseManpowerSize - 1), fProvinceAlpha));
/*      */ 
/*      */                   
/*      */                   }
/*      */                   else {
/*      */ 
/*      */                     
/* 4210 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4214 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4217 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 4220 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4221 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4222 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied()) {
/* 4223 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   }
/* 4225 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseManpowerSize == 1) {
/* 4226 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(1.0F), (int)(100.0F - ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceIncreaseManpowerDaysLeft.get(0)).investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4228 */                   else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseManpowerSize > 0) {
/* 4229 */                     oSB.setColor(CFG.getLighter(new Color(ProvinceDraw.progressBar2.r, ProvinceDraw.progressBar2.g, ProvinceDraw.progressBar2.b, fProvinceAlpha), 7 * ((Game.getProvince(Game.getExtraProvinceInViewID(i))).iProvinceIncreaseManpowerSize - 1), fProvinceAlpha));
/*      */ 
/*      */                   
/*      */                   }
/*      */                   else {
/*      */ 
/*      */                     
/* 4236 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4240 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4243 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 4246 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 4253 */                 if (Game.iHoveredProvinceID >= 0) {
/* 4254 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4255 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4257 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 4258 */                     if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getIncreaseManpowerCost(Game.iHoveredProvinceID)) {
/* 4259 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 4260 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseManpowerCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 4261 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4262 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4263 */                       nData.clear();
/*      */                     }
/* 4265 */                     else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.iHoveredProvinceID)) {
/* 4266 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientLegacy") + ": ", Colors.HOVER_NEGATIVE));
/* 4267 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 4268 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 4269 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4270 */                       nData.clear();
/*      */                     } else {
/*      */                       
/* 4273 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreaseManpower"), Colors.HOVER_GOLD));
/* 4274 */                       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 4275 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4276 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 4279 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4280 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4281 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4282 */                     nData.clear();
/*      */                     
/* 4284 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalManpowerLevel") + ": "));
/* 4285 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getManpower(), 100), Colors.HOVER_GOLD));
/* 4286 */                     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 4287 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4288 */                     nData.clear();
/*      */                     
/* 4290 */                     if (CFG.isDesktop()) {
/* 4291 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4292 */                       nElements.add(new MenuElement_HoverElement(nData, false));
/* 4293 */                       nData.clear();
/*      */                       
/* 4295 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToIncreaseManpowerXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 4296 */                       nElements.add(new MenuElement_HoverElement(nData, false));
/* 4297 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 4300 */                     Game.setCursorRecruit();
/*      */                   } else {
/*      */                     
/* 4303 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4304 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4305 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4306 */                     nData.clear();
/*      */                     
/* 4308 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4311 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4315 */                 Game.setCursorX();
/*      */               }
/* 4317 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 4321 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4327 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4334 */             super.disableViewAction();
/*      */             
/* 4336 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_MOVE_CAPITAL = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 4344 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 4346 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 4348 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4349 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4350 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || Game.getProvinceInViewID(i) == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) {
/* 4351 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 4354 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4358 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4361 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 4364 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4365 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4366 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || Game.getExtraProvinceInViewID(i) == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) {
/* 4367 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 4370 */                     oSB.setColor(new Color(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getB(), fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4374 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4377 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 4380 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 4387 */                 if (Game.iHoveredProvinceID >= 0) {
/* 4388 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4389 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4391 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 4392 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MoveCapitalTo") + ": "));
/* 4393 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), (Game.iHoveredProvinceID == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_GOLD));
/* 4394 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/* 4395 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4396 */                     nData.clear();
/*      */                     
/* 4398 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4399 */                     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.capital.MOVE_CAPITAL_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 4400 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4401 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4402 */                     nData.clear();
/*      */                     
/* 4404 */                     Game.setCursorPlus();
/*      */                   } else {
/*      */                     
/* 4407 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4408 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4409 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4410 */                     nData.clear();
/*      */                     
/* 4412 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4415 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4419 */                 Game.setCursorX();
/*      */               }
/* 4421 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 4425 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4431 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4436 */             super.disableViewAction();
/*      */             
/* 4438 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */     
/*      */     this.MODE_CONVERT_RELIGION = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 4446 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 4448 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 4450 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4451 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4452 */                   if ((Game.getProvince(Game.getProvinceInViewID(i))).religionConversion != null) {
/*      */                     
/* 4454 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getProvinceInViewID(i))).religionConversion.daysLeft / (Game.getProvince(Game.getProvinceInViewID(i))).religionConversion.investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4456 */                   else if (Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 4457 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 4460 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4464 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4467 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 4470 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4471 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4472 */                   if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).religionConversion != null) {
/*      */                     
/* 4474 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getExtraProvinceInViewID(i))).religionConversion.daysLeft / (Game.getProvince(Game.getExtraProvinceInViewID(i))).religionConversion.investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4476 */                   else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 4477 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 4480 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4484 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4487 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 4490 */               oSB.setShader(Renderer.shaderAlpha_Pattern);
/* 4491 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4492 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID && Game.getProvince(Game.getProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 4493 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);
/*      */                 }
/*      */               } 
/*      */               
/* 4497 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4498 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID && Game.getProvince(Game.getExtraProvinceInViewID(i)).getReligion() != Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getReligionID()) {
/* 4499 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince_Religion(oSB);
/*      */                 }
/*      */               } 
/* 4502 */               oSB.setShader(Renderer.shaderDefault);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 4509 */                 if (Game.iHoveredProvinceID >= 0) {
/* 4510 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4511 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4513 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 4514 */                     if ((Game.getProvince(Game.iHoveredProvinceID)).religionConversion != null) {
/* 4515 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ReligionConversionProgress") + ": ", CFG.FONT_BOLD));
/* 4516 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(((Game.getProvince(Game.iHoveredProvinceID)).religionConversion.investTime - (Game.getProvince(Game.iHoveredProvinceID)).religionConversion.daysLeft) / (Game.getProvince(Game.iHoveredProvinceID)).religionConversion.investTime * 100.0F, 10) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4517 */                       nData.add(new MenuElement_HoverElement_Type_ReligionTitle(Game.getCiv(Game.player.iCivID).getReligionID(), CFG.PADDING, 0));
/* 4518 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4519 */                       nData.clear();
/*      */                       
/* 4521 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4522 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4523 */                       nData.clear();
/*      */                       
/* 4525 */                       Game.setCursorReligion();
/*      */                     
/*      */                     }
/* 4528 */                     else if (Game.getProvince(Game.iHoveredProvinceID).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) {
/* 4529 */                       if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.religionManager.getReligionConversionCost(Game.iHoveredProvinceID)) {
/* 4530 */                         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConvertReligion"), Colors.HOVER_GOLD));
/* 4531 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4532 */                         nData.clear();
/*      */                         
/* 4534 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4535 */                         nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 4536 */                         nData.add(new MenuElement_HoverElement_Type_Religion(Game.getCiv(Game.player.iCivID).getReligionID(), CFG.PADDING, 0));
/* 4537 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4538 */                         nData.clear();
/*      */                         
/* 4540 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4541 */                         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.iHoveredProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4542 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4543 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4544 */                         nData.clear();
/*      */                         
/* 4546 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ReligionConversionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4547 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", Game.religionManager.getReligionConversionTime(Game.iHoveredProvinceID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4548 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 4549 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4550 */                         nData.clear();
/*      */                         
/* 4552 */                         Game.setCursorReligion();
/*      */                       } else {
/*      */                         
/* 4555 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 4556 */                         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 4557 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4558 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4559 */                         nData.clear();
/*      */                         
/* 4561 */                         Game.setCursorX();
/*      */                       } 
/*      */                       
/* 4564 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4565 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4566 */                       nData.clear();
/*      */                     } 
/*      */ 
/*      */                     
/* 4570 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4571 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4572 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4573 */                     nData.clear();
/*      */                     
/* 4575 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": "));
/* 4576 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, Colors.HOVER_GOLD));
/* 4577 */                     nData.add(new MenuElement_HoverElement_Type_Religion(Game.getProvince(Game.iHoveredProvinceID).getReligion(), CFG.PADDING, 0));
/* 4578 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4579 */                     nData.clear();
/*      */                   } else {
/*      */                     
/* 4582 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4583 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4584 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4585 */                     nData.clear();
/*      */                     
/* 4587 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4590 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4594 */                 Game.setCursorX();
/*      */               }
/* 4596 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 4600 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4606 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4611 */             super.disableViewAction();
/*      */             
/* 4613 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*      */     this.MODE_CORE = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/* 4622 */               float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */               
/* 4624 */               ProvinceDraw.drawWastelandProvinces(oSB);
/*      */               int i;
/* 4626 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4627 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4628 */                   if ((Game.getProvince(Game.getProvinceInViewID(i))).coreCreation != null) {
/*      */                     
/* 4630 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getProvinceInViewID(i))).coreCreation.daysLeft / (Game.getProvince(Game.getProvinceInViewID(i))).coreCreation.investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4632 */                   else if (!Game.getProvince(Game.getProvinceInViewID(i)).haveACore(Game.player.iCivID)) {
/* 4633 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 4636 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4640 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4643 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/* 4646 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4647 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4648 */                   if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation != null) {
/*      */                     
/* 4650 */                     oSB.setColor(CFG.getColorStep(ProvinceDraw.progressBar2, MapModeManager.PROVINCE_GREEN, (int)(100.0F - (Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation.daysLeft / (Game.getProvince(Game.getExtraProvinceInViewID(i))).coreCreation.investTime * 100.0F), 100, fProvinceAlpha));
/*      */                   }
/* 4652 */                   else if (!Game.getProvince(Game.getExtraProvinceInViewID(i)).haveACore(Game.player.iCivID)) {
/* 4653 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                   } else {
/*      */                     
/* 4656 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                   } 
/*      */                 } else {
/*      */                   
/* 4660 */                   oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                 } 
/*      */                 
/* 4663 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */               
/* 4666 */               ProvinceDraw.drawOccupiedProvinces(oSB);
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 4673 */                 if (Game.iHoveredProvinceID >= 0) {
/* 4674 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4675 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4677 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 4678 */                     if ((Game.getProvince(Game.iHoveredProvinceID)).coreCreation != null) {
/* 4679 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_BOLD));
/* 4680 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(((Game.getProvince(Game.iHoveredProvinceID)).coreCreation.investTime - (Game.getProvince(Game.iHoveredProvinceID)).coreCreation.daysLeft) / (Game.getProvince(Game.iHoveredProvinceID)).coreCreation.investTime * 100.0F, 10) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4681 */                       nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.core, CFG.PADDING, 0));
/* 4682 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4683 */                       nData.clear();
/*      */                       
/* 4685 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4686 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4687 */                       nData.clear();
/*      */                       
/* 4689 */                       Game.setCursorCore();
/*      */                     
/*      */                     }
/* 4692 */                     else if (!Game.getProvince(Game.iHoveredProvinceID).haveACore(Game.player.iCivID)) {
/* 4693 */                       if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getCoreCreationCost(Game.iHoveredProvinceID)) {
/* 4694 */                         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AddCore"), Colors.HOVER_GOLD));
/* 4695 */                         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0));
/* 4696 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4697 */                         nData.clear();
/*      */                         
/* 4699 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4700 */                         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCoreCreationCost(Game.iHoveredProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4701 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4702 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4703 */                         nData.clear();
/*      */                         
/* 4705 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4706 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", Game.getCoreCreationTime(Game.iHoveredProvinceID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4707 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 4708 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4709 */                         nData.clear();
/*      */                         
/* 4711 */                         Game.setCursorCore();
/*      */                       } else {
/*      */                         
/* 4714 */                         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 4715 */                         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCoreCreationCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 4716 */                         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4717 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4718 */                         nData.clear();
/*      */                         
/* 4720 */                         Game.setCursorX();
/*      */                       } 
/*      */                       
/* 4723 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4724 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4725 */                       nData.clear();
/*      */                     } 
/*      */ 
/*      */                     
/* 4729 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4730 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4731 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4732 */                     nData.clear();
/*      */                   
/*      */                   }
/*      */                   else {
/*      */                     
/* 4737 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4738 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4739 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4740 */                     nData.clear();
/*      */                     
/* 4742 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4745 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4749 */                 Game.setCursorX();
/*      */               }
/* 4751 */               catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 4755 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4761 */             super.enableViewAction();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4766 */             super.disableViewAction();
/*      */             
/* 4768 */             Game.setCursorDefault();
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*      */     this.MODE_BUILDING = addMapMode(new MapMode(new ProvinceDraw.DrawProvinces()
/*      */           {
/*      */             public void draw(SpriteBatch oSB)
/*      */             {
/*      */               try {
/* 4778 */                 float fProvinceAlpha = ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */                 
/* 4780 */                 ProvinceDraw.drawWastelandProvinces(oSB);
/*      */                 int i;
/* 4782 */                 for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 4783 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4784 */                     if (Game.getProvince(Game.getProvinceInViewID(i)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4785 */                       oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha));
/*      */                     }
/* 4787 */                     else if (Game.getProvince(Game.getProvinceInViewID(i)).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4788 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE.r, MapModeManager.PROVINCE_BLUE.g, MapModeManager.PROVINCE_BLUE.b, fProvinceAlpha));
/*      */                     }
/* 4790 */                     else if (Game.getProvince(Game.getProvinceInViewID(i)).getBuildingsLimit_FreeSlots() <= 0) {
/* 4791 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     }
/* 4793 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(Game.getProvinceInViewID(i)).getLevelOfPort() < 0) {
/* 4794 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     }
/* 4796 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.getProvinceInViewID(i)).getResourceID()) {
/* 4797 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     }
/* 4799 */                     else if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getBuildingConstructionCost(Game.player.iCivID, Game.getProvinceInViewID(i), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4800 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     } else {
/*      */                       
/* 4803 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                     } 
/*      */                   } else {
/*      */                     
/* 4807 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                   } 
/*      */                   
/* 4810 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */                 
/* 4813 */                 for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 4814 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 4815 */                     if (Game.getProvince(Game.getExtraProvinceInViewID(i)).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4816 */                       oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha));
/*      */                     }
/* 4818 */                     else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4819 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE.r, MapModeManager.PROVINCE_BLUE.g, MapModeManager.PROVINCE_BLUE.b, fProvinceAlpha));
/*      */                     }
/* 4821 */                     else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getBuildingsLimit_FreeSlots() <= 0) {
/* 4822 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     }
/* 4824 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(Game.getExtraProvinceInViewID(i)).getLevelOfPort() < 0) {
/* 4825 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     }
/* 4827 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID()) {
/* 4828 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     }
/* 4830 */                     else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied() || (Game.getCiv(Game.player.iCivID)).fGold < Game.getBuildingConstructionCost(Game.player.iCivID, Game.getExtraProvinceInViewID(i), InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4831 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_RED.r, MapModeManager.PROVINCE_RED.g, MapModeManager.PROVINCE_RED.b, fProvinceAlpha));
/*      */                     } else {
/* 4833 */                       oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlpha));
/*      */                     } 
/*      */                   } else {
/*      */                     
/* 4837 */                     oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlpha));
/*      */                   } 
/*      */                   
/* 4840 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */                 } 
/*      */                 
/* 4843 */                 ProvinceDraw.drawOccupiedProvinces(oSB);
/* 4844 */               } catch (Exception ex) {
/*      */                 
/* 4846 */                 MapModeManager.this.setActiveViewID(MapModeManager.this.MODE_DEFAULT);
/*      */               } 
/*      */             }
/*      */           }new ProvinceHover.ProvinceHoverBuild()
/*      */           {
/*      */             public void build()
/*      */             {
/*      */               try {
/* 4854 */                 if (Game.iHoveredProvinceID >= 0) {
/* 4855 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4856 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4858 */                   if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 4859 */                     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.iHoveredProvinceID).getResourceID()) {
/* 4860 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": "));
/* 4861 */                       nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource), Colors.HOVER_GOLD));
/* 4862 */                       nData.add(new MenuElement_HoverElement_Type_Resource(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource, CFG.PADDING, 0));
/* 4863 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4864 */                       nData.clear();
/*      */                     }
/* 4866 */                     else if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).SeaAccessRequired && Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort() < 0) {
/* 4867 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoAccessToTheSea")));
/* 4868 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.ship, CFG.PADDING, 0));
/* 4869 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4870 */                       nData.clear();
/*      */                     }
/* 4872 */                     else if (Game.getProvince(Game.iHoveredProvinceID).isUnderConstruction(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4873 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnderConstruction") + ": "));
/* 4874 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], Colors.COLOR_TEXT_GOLD));
/* 4875 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4876 */                       nData.clear();
/*      */                     }
/* 4878 */                     else if (Game.getProvince(Game.iHoveredProvinceID).buildingBuilt(InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4879 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BuildingConstructed") + ": "));
/* 4880 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], Colors.COLOR_TEXT_GOLD));
/* 4881 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4882 */                       nData.clear();
/*      */                     }
/* 4884 */                     else if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getBuildingConstructionCost(Game.player.iCivID, Game.iHoveredProvinceID, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY())) {
/* 4885 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Build") + ": "));
/* 4886 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).Name[InGame_Court_Buildings2.oBuildingID.getPosY()], Colors.COLOR_TEXT_GOLD));
/* 4887 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4888 */                       nData.clear();
/*      */                     }
/* 4890 */                     else if (Game.getProvince(Game.iHoveredProvinceID).getUsedBuildingsSlots() >= (Game.getProvince(Game.iHoveredProvinceID)).iBuildingsLimit) {
/* 4891 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": "));
/* 4892 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(Game.iHoveredProvinceID)).iBuildingsLimit, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 4893 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 4894 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4895 */                       nData.clear();
/*      */                       
/* 4897 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseEconomyInAProvinceToUnlockMoreBuildingSlots"), Colors.HOVER_GOLD));
/* 4898 */                       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 4899 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4900 */                       nData.clear();
/*      */                     } else {
/*      */                       
/* 4903 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 4904 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getBuildingConstructionCost(Game.player.iCivID, Game.iHoveredProvinceID, InGame_Court_Buildings2.oBuildingID.getPosX(), InGame_Court_Buildings2.oBuildingID.getPosY()), Colors.COLOR_TEXT_GOLD));
/* 4905 */                       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 4906 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4907 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 4910 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4911 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4912 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4913 */                     nData.clear();
/*      */                     
/* 4915 */                     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints[InGame_Court_Buildings2.oBuildingID.getPosY()] > 0.0F) {
/* 4916 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 4917 */                       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).ResearchPoints[InGame_Court_Buildings2.oBuildingID.getPosY()] * Game.getProvince(Game.iHoveredProvinceID).getGrowthRateWithBonuses() / 100.0F, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 4918 */                       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 4919 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4920 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 4923 */                     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource >= 0) {
/* 4924 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4925 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4926 */                       nData.clear();
/*      */                       
/* 4928 */                       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": "));
/* 4929 */                       nData.add(new MenuElement_HoverElement_Type_Text("" + ((ResourcesManager.Resources)ResourcesManager.lResources.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource)).Name, (((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource != Game.getProvince(Game.iHoveredProvinceID).getResourceID()) ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD));
/* 4930 */                       nData.add(new MenuElement_HoverElement_Type_Resource(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Court_Buildings2.oBuildingID.getPosX())).RequiredResource, CFG.PADDING, 0));
/* 4931 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4932 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 4935 */                     Game.setCursorBuild();
/*      */                   } else {
/*      */                     
/* 4938 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 4939 */                     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 4940 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 4941 */                     nData.clear();
/*      */                     
/* 4943 */                     Game.setCursorX();
/*      */                   } 
/*      */                   
/* 4946 */                   Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*      */                   
/*      */                   return;
/*      */                 } 
/* 4950 */                 Game.setCursorX();
/*      */               }
/* 4952 */               catch (Exception ex) {
/* 4953 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */               
/* 4956 */               Game.provinceHover_Informations = null;
/*      */             }
/*      */           })
/*      */         {
/*      */           public void enableViewAction()
/*      */           {
/* 4962 */             super.enableViewAction();
/*      */             
/* 4964 */             Game.setCursorBuild();
/*      */           }
/*      */ 
/*      */           
/*      */           public void disableViewAction() {
/* 4969 */             super.disableViewAction();
/*      */             
/* 4971 */             Game.setCursorDefault();
/*      */             
/* 4973 */             InGame_Court_Buildings2.oBuildingID = null;
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   private final int addMapMode(MapMode paramMapMode) {
/*      */     this.lMapModes.add(paramMapMode);
/*      */     return this.lMapModes.size() - 1;
/*      */   }
/*      */   
/*      */   public final void updateMaxPopulation() {
/*      */     this.POPULATION_MAX = 1;
/*      */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*      */       if (!Game.getProvince(b).getSeaProvince() && Game.getProvince(b).getPopulationTotal() > this.POPULATION_MAX)
/*      */         this.POPULATION_MAX = Game.getProvince(b).getPopulationTotal(); 
/*      */     } 
/*      */     this.POPULATION_MAX = (int)(this.POPULATION_MAX * 0.95F);
/*      */   }
/*      */   
/*      */   public final void updateMaxEconomy() {
/*      */     this.ECONOMY_MAX = 1.0F;
/*      */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*      */       if (!Game.getProvince(b).getSeaProvince() && Game.getProvince(b).getEconomyWithBonuses() > this.ECONOMY_MAX)
/*      */         this.ECONOMY_MAX = Game.getProvince(b).getEconomyWithBonuses(); 
/*      */     } 
/*      */     this.ECONOMY_MAX *= 0.95F;
/*      */   }
/*      */   
/*      */   public final void updateMaxTax() {
/*      */     this.TAX_MAX = 1.0F;
/*      */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*      */       if (!Game.getProvince(b).getSeaProvince() && Game.getProvince(b).getTaxEfficiencyWithBonuses() > this.TAX_MAX)
/*      */         this.TAX_MAX = (int)Game.getProvince(b).getTaxEfficiencyWithBonuses(); 
/*      */     } 
/*      */     this.TAX_MAX = (int)(this.TAX_MAX * 0.95F);
/*      */   }
/*      */   
/*      */   public final void updateMaxProvinceIncome() {
/*      */     this.PROVINCE_INCOME_MAX = 0.15F;
/*      */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*      */       if (!Game.getProvince(b).getSeaProvince() && Game.getProvince(b).getProvinceIncome() > this.PROVINCE_INCOME_MAX)
/*      */         this.PROVINCE_INCOME_MAX = Game.getProvince(b).getProvinceIncome(); 
/*      */     } 
/*      */     this.PROVINCE_INCOME_MAX *= 0.95F;
/*      */   }
/*      */   
/*      */   public final void updateSpecialAllianceView() {
/*      */     int i;
/*      */     for (i = 0; i < Game.getCivsSize(); i++) {
/*      */       (Game.getCiv(i)).warView_ParticipatesInWar = false;
/*      */       (Game.getCiv(i)).warView_IsAggressor = false;
/*      */     } 
/*      */     try {
/*      */       (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID)).warView_ParticipatesInWar = true;
/*      */       (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID)).warView_IsAggressor = true;
/*      */       for (i = ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).firstTier.size() - 1; i >= 0; i--)
/*      */         (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).firstTier.get(i)).intValue())).warView_ParticipatesInWar = true; 
/*      */       for (i = ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).secondTier.size() - 1; i >= 0; i--)
/*      */         (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).secondTier.get(i)).intValue())).warView_ParticipatesInWar = true; 
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateCurrentWarsView() {
/*      */     (Game.getCiv(0)).warView_ParticipatesInWar = false;
/*      */     for (byte b = 1; b < Game.getCivsSize(); b++)
/*      */       (Game.getCiv(b)).warView_ParticipatesInWar = (Game.getCiv(b)).diplomacy.isAtWar(); 
/*      */   }
/*      */   
/*      */   public final void updateWarView(String paramString) {
/*      */     byte b;
/*      */     for (b = 0; b < Game.getCivsSize(); b++)
/*      */       (Game.getCiv(b)).warView_ParticipatesInWar = false; 
/*      */     try {
/*      */       if (WarManager.lWars.containsKey(paramString)) {
/*      */         ProvinceDraw.buildBiggestCitiesLines_Province(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(paramString)).lAggressors.get(0)).iCivID).getCapitalProvinceID(), Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(paramString)).lDefenders.get(0)).iCivID).getCapitalProvinceID());
/*      */         if (((War)WarManager.lWars.get(paramString)).isDefender(Game.player.iCivID)) {
/*      */           for (b = 1; b < Game.getCivsSize(); b++) {
/*      */             if (((War)WarManager.lWars.get(paramString)).isAggressor(b)) {
/*      */               (Game.getCiv(b)).warView_ParticipatesInWar = true;
/*      */               (Game.getCiv(b)).warView_IsAggressor = false;
/*      */             } else if (((War)WarManager.lWars.get(paramString)).isDefender(b)) {
/*      */               (Game.getCiv(b)).warView_ParticipatesInWar = true;
/*      */               (Game.getCiv(b)).warView_IsAggressor = true;
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           for (b = 1; b < Game.getCivsSize(); b++) {
/*      */             if (((War)WarManager.lWars.get(paramString)).isAggressor(b)) {
/*      */               (Game.getCiv(b)).warView_ParticipatesInWar = true;
/*      */               (Game.getCiv(b)).warView_IsAggressor = true;
/*      */             } else if (((War)WarManager.lWars.get(paramString)).isDefender(b)) {
/*      */               (Game.getCiv(b)).warView_ParticipatesInWar = true;
/*      */               (Game.getCiv(b)).warView_IsAggressor = false;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updatePeaceView(String paramString) {
/*      */     PeaceViewHelper.updatePeaceView(paramString);
/*      */   }
/*      */   
/*      */   public final void setActiveViewID(int paramInt) {
/*      */     try {
/*      */       if (this.iActiveMapModeID == 0 && paramInt == 0)
/*      */         return; 
/*      */       if (this.iActiveMapModeID == paramInt) {
/*      */         int i = this.iActiveMapModeID;
/*      */         this.iActiveMapModeID = 0;
/*      */         ((MapMode)this.lMapModes.get(i)).disableViewAction();
/*      */       } else {
/*      */         int i = this.iActiveMapModeID;
/*      */         this.iActiveMapModeID = paramInt;
/*      */         lTime = CFG.currentTimeMillis;
/*      */         ((MapMode)this.lMapModes.get(i)).disableViewAction();
/*      */         ((MapMode)this.lMapModes.get(paramInt)).enableViewAction();
/*      */       } 
/*      */       InGame.updateDrawOver();
/*      */       ProvinceDraw.updateDrawExtraDetails();
/*      */       ProvinceTouchExtraAction.updateExtraAction();
/*      */     } catch (Exception exception) {
/*      */       this.iActiveMapModeID = 0;
/*      */     } 
/*      */     updateViews();
/*      */   }
/*      */   
/*      */   public final void disableAllViews() {
/*      */     if (this.iActiveMapModeID != 0) {
/*      */       int i = this.iActiveMapModeID;
/*      */       this.iActiveMapModeID = 0;
/*      */       ((MapMode)this.lMapModes.get(i)).disableViewAction();
/*      */     } 
/*      */     updateViews();
/*      */   }
/*      */   
/*      */   public final void updateViews() {
/*      */     ProvinceDraw.updateDrawProvinces();
/*      */     ProvinceHover.updateProvinceHoverBuild();
/*      */   }
/*      */   
/*      */   public static final void updateDiplomacyProvinceColor(boolean paramBoolean) {
/*      */     if (Game.mapScale.getCurrentScale() != diplomacyScale || diplomacyColorsPosX != Game.mapCoords.getPosX() || diplomacyColorsPosY != Game.mapCoords.getPosY() || diplomacyActiveCivID != InGame_Civ.iActiveCivID) {
/*      */       diplomacyColorsPosX = Game.mapCoords.getPosX();
/*      */       diplomacyColorsPosY = Game.mapCoords.getPosY();
/*      */       diplomacyScale = Game.mapScale.getCurrentScale();
/*      */       diplomacyActiveCivID = InGame_Civ.iActiveCivID;
/*      */       byte b;
/*      */       for (b = 0; b < Game.NUM_OF_PROVINCES_IN_VIEW; b++) {
/*      */         if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() > 0)
/*      */           if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() == diplomacyActiveCivID) {
/*      */             if (paramBoolean)
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = Game.getCiv(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()).getColor(1.0F); 
/*      */           } else if (DiplomacyManager.isAtWar(diplomacyActiveCivID, Game.getProvince(Game.getProvinceInViewID(b)).getCivID())) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_AT_WAR;
/*      */           } else if (Game.getCiv(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()).getPuppetOfCivID() == diplomacyActiveCivID) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           } else if (Game.getCiv(diplomacyActiveCivID).getPuppetOfCivID() == Game.getProvince(Game.getProvinceInViewID(b)).getCivID()) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.alliance.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_ALLIANCE;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.defensivePact.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_DEFENSIVE_PACT;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.truce.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_TRUCE;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guarantee.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guaranteeByCivID.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE2;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_PACT;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(Game.getProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           } else if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(b)).getCivID())).diplomacy.militaryAccess.containsKey(Integer.valueOf(diplomacyActiveCivID))) {
/*      */             (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           } else {
/*      */             int i = (int)(Game.getCiv(diplomacyActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.getProvinceInViewID(b)).getCivID());
/*      */             if (i == 0) {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN;
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor.a = 0.33F;
/*      */             } else if (i > 0) {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_GREEN, ProvinceDraw.PROVINCE_DIPLOMACY_GREEN2, -i, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, 1.0F);
/*      */             } else {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_RED, ProvinceDraw.PROVINCE_DIPLOMACY_RED2, -i, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, 1.0F);
/*      */             } 
/*      */           }  
/*      */       } 
/*      */       for (b = 0; b < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; b++) {
/*      */         if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() > 0)
/*      */           if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() == diplomacyActiveCivID) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()).getColor(1.0F);
/*      */           } else if (DiplomacyManager.isAtWar(diplomacyActiveCivID, Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID())) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_AT_WAR;
/*      */           } else if (Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()).getPuppetOfCivID() == diplomacyActiveCivID) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           } else if (Game.getCiv(diplomacyActiveCivID).getPuppetOfCivID() == Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_VASSAL;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.alliance.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_ALLIANCE;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.defensivePact.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_DEFENSIVE_PACT;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.truce.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_TRUCE;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guarantee.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.guaranteeByCivID.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_INDEPENDENCE2;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_PACT;
/*      */           } else if ((Game.getCiv(diplomacyActiveCivID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID()))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           } else if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID())).diplomacy.militaryAccess.containsKey(Integer.valueOf(diplomacyActiveCivID))) {
/*      */             (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_MILITARY_ACCESS;
/*      */           } else {
/*      */             int i = (int)(Game.getCiv(diplomacyActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID());
/*      */             if (i == 0) {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN;
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor.a = 0.33F;
/*      */             } else if (i > 0) {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_GREEN, ProvinceDraw.PROVINCE_DIPLOMACY_GREEN2, -i, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, 1.0F);
/*      */             } else {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor = CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_RED, ProvinceDraw.PROVINCE_DIPLOMACY_RED2, -i, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, 1.0F);
/*      */             } 
/*      */           }  
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void drawProvinces_DefaultHover(SpriteBatch paramSpriteBatch) {
/*      */     try {
/*      */       float f = ProvinceDraw.getProvinceAlpha();
/*      */       ProvinceDraw.drawWastelandProvinces(paramSpriteBatch);
/*      */       int i = (Game.iActiveProvince >= 0) ? ((Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : Game.player.iCivID) : Game.player.iCivID;
/*      */       if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/*      */         byte b;
/*      */         for (b = 0; b < Game.NUM_OF_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).fog_drawLandProvince.drawLandProvinceFog(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */         for (b = 0; b < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getExtraProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).fog_drawLandProvince.drawLandProvinceFog(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */       } else {
/*      */         byte b;
/*      */         for (b = 0; b < Game.NUM_OF_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               Game.getProvince(Game.getProvinceInViewID(b)).drawLandProvince(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */         for (b = 0; b < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getExtraProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               Game.getProvince(Game.getExtraProvinceInViewID(b)).drawLandProvince(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */       } 
/*      */       ProvinceDraw.drawOccupiedProvinces(paramSpriteBatch);
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void drawProvinces_DefaultHover_Player(SpriteBatch paramSpriteBatch) {
/*      */     try {
/*      */       float f = ProvinceDraw.getProvinceAlpha();
/*      */       ProvinceDraw.drawWastelandProvinces(paramSpriteBatch);
/*      */       int i = Game.player.iCivID;
/*      */       if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/*      */         byte b;
/*      */         for (b = 0; b < Game.NUM_OF_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).fog_drawLandProvince.drawLandProvinceFog(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */         for (b = 0; b < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getExtraProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).fog_drawLandProvince.drawLandProvinceFog(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */       } else {
/*      */         byte b;
/*      */         for (b = 0; b < Game.NUM_OF_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               Game.getProvince(Game.getProvinceInViewID(b)).drawLandProvince(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */         for (b = 0; b < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; b++) {
/*      */           if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() != 0)
/*      */             if (Game.getProvince(Game.getExtraProvinceInViewID(b)).getCivID() == i) {
/*      */               (Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor.a = f * fAlphaAnimation;
/*      */               paramSpriteBatch.setColor((Game.getProvince(Game.getExtraProvinceInViewID(b))).provinceColor);
/*      */               Game.getProvince(Game.getExtraProvinceInViewID(b)).drawLandProvince(paramSpriteBatch);
/*      */             } else {
/*      */               Game.getProvince(Game.getExtraProvinceInViewID(b)).drawLandProvince(paramSpriteBatch, f);
/*      */             }  
/*      */         } 
/*      */       } 
/*      */       ProvinceDraw.drawOccupiedProvinces(paramSpriteBatch);
/*      */     } catch (Exception exception) {
/*      */       CFG.exceptionStack(exception);
/*      */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getProvinceHover_Default() {
/*      */     try {
/*      */       if (Game.iHoveredProvinceID >= 0) {
/*      */         ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/*      */         ArrayList<MenuElement_HoverElement_Type_Text> arrayList1 = new ArrayList();
/*      */         arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*      */         arrayList1.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*      */         arrayList.add(new MenuElement_HoverElement(arrayList1));
/*      */         arrayList1.clear();
/*      */         return new MenuElement_Hover(arrayList);
/*      */       } 
/*      */     } catch (Exception exception) {}
/*      */     return null;
/*      */   }
/*      */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\map\MapModeManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */