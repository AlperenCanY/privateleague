/*     */ package aoc.kingdoms.lukasz.map.province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import aoc.kingdoms.lukasz.map.map.MapMode;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.Ship2;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.ShipLine;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.ShipManager;
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_BattleArmyPerc;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Terrain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ProvinceHover
/*     */ {
/*  40 */   public static ProvinceHoverBuild provinceHoverBuild = new ProvinceHoverBuild()
/*     */     {
/*     */       public void build() {}
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateProvinceHoverBattle() {
/*  48 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  49 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  51 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BattleOf", Game.getProvince(Game.hoveredBattle.iProvinceID).getProvinceName()), Colors.HOVER_GOLD));
/*  52 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battle, CFG.PADDING, 0));
/*  53 */     nElements.add(new MenuElement_HoverElement(nData));
/*  54 */     nData.clear();
/*     */     
/*     */     try {
/*  57 */       int battleID = Game.battleManager.getBattleID(Game.hoveredBattle.iProvinceID, Game.hoveredBattle.key);
/*     */       
/*  59 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Soldiers") + ":", CFG.FONT_REGULAR_SMALL));
/*  60 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID < 0) {
/*  61 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, CFG.PADDING, CFG.PADDING));
/*     */       } else {
/*  63 */         nData.add(new MenuElement_HoverElement_Type_Flag((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, CFG.PADDING, CFG.PADDING));
/*     */       } 
/*  65 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).attackingArmy.numOfUnits) + " vs " + CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).defendingArmy.numOfUnits), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  66 */       if ((Game.battleManager.getBattle(battleID)).defendingArmy.iCivID < 0) {
/*  67 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, CFG.PADDING, 0));
/*     */       } else {
/*  69 */         nData.add(new MenuElement_HoverElement_Type_Flag((Game.battleManager.getBattle(battleID)).defendingArmy.iCivID, CFG.PADDING, 0));
/*     */       } 
/*     */       
/*  72 */       nElements.add(new MenuElement_HoverElement(nData));
/*  73 */       nData.clear();
/*  74 */     } catch (Exception ex) {
/*  75 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  78 */     Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateProvinceHoverSiege() {
/*  84 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  87 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SiegeOf", Game.getProvince(Game.hoveredSiegeID).getProvinceName()), Colors.HOVER_GOLD));
/*  88 */     nElements.add(new MenuElement_HoverElement(nData));
/*  89 */     nData.clear();
/*     */     
/*     */     try {
/*  92 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeProgress") + ": ", CFG.FONT_REGULAR_SMALL));
/*  93 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getProvince(Game.hoveredSiegeID).getSiegeProgress() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  94 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/*  95 */       nElements.add(new MenuElement_HoverElement(nData));
/*  96 */       nData.clear();
/*  97 */     } catch (Exception ex) {
/*  98 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 101 */     Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateProvinceHoverArmy() {
/*     */     try {
/* 110 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 111 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */       
/* 113 */       if ((Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID < 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 120 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title((Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID, ((Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).armyGeneral == null) ? Game.lang.get("NoGeneral") : (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).armyGeneral.n));
/* 121 */       nElements.add(new MenuElement_HoverElement(nData));
/* 122 */       nData.clear();
/*     */       
/*     */       try {
/*     */         int i;
/*     */         
/* 127 */         for (i = 0; i < (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).iArmyRegimentSize; i++) {
/* 128 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).uID)).Line < 2) {
/* 129 */             int tUnits = ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).num;
/* 130 */             int numOfRegiments = 1;
/*     */             
/* 132 */             for (int o = i + 1; o < (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).iArmyRegimentSize && 
/* 133 */               ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).uID == ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(o)).uID && 
/* 134 */               ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).aID == ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(o)).aID; o++) {
/* 135 */               i++;
/* 136 */               numOfRegiments++;
/* 137 */               tUnits += ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).num;
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 144 */             int j = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID;
/* 145 */             String textUnits = "";
/*     */             
/* 147 */             float fPerc = -1.0F;
/*     */             
/* 149 */             if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || j == Game.player.iCivID || DiplomacyManager.isAlly(j, Game.player.iCivID)) {
/* 150 */               textUnits = "" + tUnits;
/* 151 */               fPerc = tUnits / (numOfRegiments * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/*     */             } else {
/*     */               
/* 154 */               textUnits = GameValues.fog.TEXT_UNKNOWN_MANPOWER;
/*     */             } 
/*     */             
/* 157 */             nData.add(new MenuElement_HoverElement_Type_BattleArmyPerc(textUnits, ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).aID, (i > 0) ? CFG.PADDING : 0, fPerc));
/*     */           } 
/*     */         } 
/*     */         
/* 161 */         for (i = 0; i < (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).iArmyRegimentSize; i++) {
/* 162 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).uID)).Line >= 2) {
/* 163 */             int tUnits = ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).num;
/* 164 */             int numOfRegiments = 1;
/*     */             
/* 166 */             for (int o = i + 1; o < (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).iArmyRegimentSize && 
/* 167 */               ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).uID == ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(o)).uID && 
/* 168 */               ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).aID == ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(o)).aID; o++) {
/* 169 */               i++;
/* 170 */               numOfRegiments++;
/* 171 */               tUnits += ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).num;
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 178 */             int j = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID;
/* 179 */             String textUnits = "";
/*     */             
/* 181 */             float fPerc = -1.0F;
/*     */             
/* 183 */             if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || j == Game.player.iCivID || DiplomacyManager.isAlly(j, Game.player.iCivID)) {
/* 184 */               textUnits = "" + tUnits;
/* 185 */               fPerc = tUnits / (numOfRegiments * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/*     */             } else {
/*     */               
/* 188 */               textUnits = GameValues.fog.TEXT_UNKNOWN_MANPOWER;
/*     */             } 
/*     */             
/* 191 */             nData.add(new MenuElement_HoverElement_Type_BattleArmyPerc(textUnits, ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).aID, (i > 0) ? CFG.PADDING : 0, fPerc));
/*     */           } 
/*     */         } 
/* 194 */       } catch (Exception ex) {
/* 195 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 198 */       if (nData.size() > 0) {
/* 199 */         nElements.add(new MenuElement_HoverElement(nData));
/* 200 */         nData.clear();
/*     */       } 
/*     */       
/* 203 */       int checkCivID = (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).civID;
/* 204 */       if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 205 */         int armiesManpower = 0;
/* 206 */         int armiesManpowerFull = 0;
/*     */         
/*     */         try {
/* 209 */           for (int i = 0; i < (Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).iArmyRegimentSize; i++) {
/* 210 */             armiesManpower += ((ArmyRegiment)(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).lArmyRegiment.get(i)).num;
/* 211 */             armiesManpowerFull++;
/*     */           } 
/* 213 */         } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */         
/* 217 */         armiesManpowerFull *= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*     */         
/* 219 */         if (armiesManpowerFull != armiesManpower) {
/* 220 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 221 */           nElements.add(new MenuElement_HoverElement(nData));
/* 222 */           nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 230 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 231 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + armiesManpower) + " / " + CFG.getShortNumber(armiesManpowerFull), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 232 */           nData.add(new MenuElement_HoverElement_Type_Text(" - " + CFG.getPrecision2(armiesManpower / armiesManpowerFull * 100.0F, 10) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 233 */           nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 234 */           nElements.add(new MenuElement_HoverElement(nData));
/* 235 */           nData.clear();
/*     */         } 
/*     */       } 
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
/* 249 */       Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/* 250 */     } catch (Exception ex) {
/* 251 */       Game.provinceHover_Informations = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateShipHovered() {
/*     */     try {
/* 257 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 258 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */       
/* 260 */       if (((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID >= 0 && ((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID >= 0) {
/* 261 */         if (!((Ship2)ShipManager.ships.get(Game.hoveredShipID)).movingBack) {
/* 262 */           if (Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getCivID() == 0) {
/* 263 */             if (Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getCivID() > 0) {
/* 264 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getCivID(), Game.lang.get("Ship")));
/*     */             } else {
/* 266 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getCivID(), Game.lang.get("UnknownShip")));
/*     */             } 
/*     */           } else {
/*     */             
/* 270 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getCivID(), Game.lang.get("Ship")));
/*     */           } 
/* 272 */           nElements.add(new MenuElement_HoverElement(nData));
/* 273 */           nData.clear();
/*     */           
/* 275 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getProvinceName() + " - " + Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getProvinceName(), CFG.FONT_REGULAR_SMALL));
/* 276 */           nElements.add(new MenuElement_HoverElement(nData));
/* 277 */           nData.clear();
/*     */           
/* 279 */           if (Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getCivID() > 0 && Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getResourceID() >= 0) {
/* 280 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getResourceID())).Name, "", Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getResourceID(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 281 */             nElements.add(new MenuElement_HoverElement(nData));
/* 282 */             nData.clear();
/*     */           } 
/*     */         } else {
/*     */           
/* 286 */           if (Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getCivID() == 0) {
/* 287 */             if (Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getCivID() > 0) {
/* 288 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getCivID(), Game.lang.get("Ship")));
/*     */             } else {
/* 290 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getCivID(), Game.lang.get("UnknownShip")));
/*     */             } 
/*     */           } else {
/*     */             
/* 294 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getCivID(), Game.lang.get("Ship")));
/*     */           } 
/* 296 */           nElements.add(new MenuElement_HoverElement(nData));
/* 297 */           nData.clear();
/*     */           
/* 299 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getProvinceName() + " - " + Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).fromProvinceID).getProvinceName(), CFG.FONT_REGULAR_SMALL));
/* 300 */           nElements.add(new MenuElement_HoverElement(nData));
/* 301 */           nData.clear();
/*     */           
/* 303 */           if (Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getCivID() > 0 && Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getResourceID() >= 0) {
/* 304 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getResourceID())).Name, "", Game.getProvince(((ShipLine)ShipManager.shipLines.get(Game.hoveredShipID)).toProvinceID).getResourceID(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 305 */             nElements.add(new MenuElement_HoverElement(nData));
/* 306 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 311 */         nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(1).getCivID(), Game.lang.get("UnknownShip")));
/* 312 */         nElements.add(new MenuElement_HoverElement(nData));
/* 313 */         nData.clear();
/*     */         
/* 315 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Pirates"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE));
/* 316 */         nElements.add(new MenuElement_HoverElement(nData));
/* 317 */         nData.clear();
/*     */       } 
/*     */       
/* 320 */       Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/* 321 */     } catch (Exception ex) {
/* 322 */       Game.provinceHover_Informations = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateProvinceHoverCapitalFlag() {
/* 327 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 328 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 330 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID(), Game.getProvince(Game.iHoveredCapitalProvinceID).getProvinceName()));
/* 331 */     nElements.add(new MenuElement_HoverElement(nData));
/* 332 */     nData.clear();
/*     */     
/* 334 */     if (Game.menuManager.getInGame()) {
/* 335 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL));
/* 336 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID())).iCivRankPosition, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 337 */       nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()), CFG.PADDING, 0));
/* 338 */       nElements.add(new MenuElement_HoverElement(nData));
/* 339 */       nData.clear();
/*     */       
/* 341 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/*     */ 
/*     */       
/* 344 */       nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getCiv(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()).getReligionID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 345 */       nData.add(new MenuElement_HoverElement_Type_Religion(Game.getCiv(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()).getReligionID(), CFG.PADDING, 0));
/* 346 */       nElements.add(new MenuElement_HoverElement(nData));
/* 347 */       nData.clear();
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
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 375 */     else if (Game.menuManager.getInNewGame() || Game.menuManager.getInMultiLobby()) {
/* 376 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL));
/* 377 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID())).iCivRankPosition, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 378 */       nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(Game.getProvince(Game.iHoveredCapitalProvinceID).getCivID()), CFG.PADDING, 0));
/* 379 */       nElements.add(new MenuElement_HoverElement(nData));
/* 380 */       nData.clear();
/*     */     } 
/*     */     
/* 383 */     Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static final void updateProvinceHoverBuild() {
/* 387 */     if (Game.menuManager.getInMainMenu() || Game.menuManager.getInLoadGamesList() || Game.menuManager.getInScenarios_NewGame() || Game.menuManager.getInGameLegacies()) {
/* 388 */       provinceHoverBuild = new ProvinceHoverBuild()
/*     */         {
/*     */           public void build() {
/* 391 */             Game.provinceHover_Informations = null;
/*     */           }
/*     */         };
/*     */     }
/* 395 */     else if (Game.menuManager.getInScenarioWasteland() || Game.menuManager.getInScenarioCivilizations() || Game.menuManager.getInScenarioAssign()) {
/* 396 */       provinceHoverBuild = new ProvinceHoverBuild()
/*     */         {
/*     */           public void build() {
/* 399 */             if (Game.iHoveredProvinceID >= 0) {
/* 400 */               if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 401 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 402 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 404 */                 Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/* 405 */                 if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 406 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 407 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL));
/* 408 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 409 */                   nData.clear();
/*     */                   
/* 411 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 412 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 413 */                   nData.clear();
/*     */                 } 
/*     */                 
/* 416 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": ", CFG.FONT_REGULAR_SMALL));
/* 417 */                 nData.add(new MenuElement_HoverElement_Type_Text(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.iHoveredProvinceID).getTerrainID())).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 418 */                 nData.add(new MenuElement_HoverElement_Type_Terrain(Game.getProvince(Game.iHoveredProvinceID).getTerrainID(), Game.iHoveredProvinceID, CFG.PADDING, 0));
/* 419 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 420 */                 nData.clear();
/*     */                 
/* 422 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 423 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + (int)Game.getProvince(Game.iHoveredProvinceID).getGrowthRate() + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 424 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 425 */                 nData.clear();
/*     */                 
/* 427 */                 Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/* 430 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 431 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 433 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": ", CFG.FONT_BOLD_SMALL));
/* 434 */                 nData.add(new MenuElement_HoverElement_Type_Text(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.iHoveredProvinceID).getTerrainID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 435 */                 nData.add(new MenuElement_HoverElement_Type_Terrain(Game.getProvince(Game.iHoveredProvinceID).getTerrainID(), Game.iHoveredProvinceID, CFG.PADDING, 0));
/* 436 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 437 */                 nData.clear();
/*     */                 
/* 439 */                 Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*     */               }
/*     */             
/*     */             }
/*     */           }
/*     */         };
/* 445 */     } else if (Game.menuManager.getInScenarioWastelandContinents()) {
/* 446 */       provinceHoverBuild = new ProvinceHoverBuild()
/*     */         {
/*     */           public void build() {
/* 449 */             if (Game.iHoveredProvinceID >= 0 && !Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 450 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 451 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 453 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Continent") + ": ", CFG.FONT_BOLD_SMALL));
/* 454 */               nData.add(new MenuElement_HoverElement_Type_Text(((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.iHoveredProvinceID).getContinent())).sName, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 455 */               nElements.add(new MenuElement_HoverElement(nData));
/* 456 */               nData.clear();
/*     */               
/* 458 */               if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 459 */                 nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 460 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_REGULAR_SMALL));
/* 461 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */               } 
/*     */               
/* 464 */               Game.provinceHover_Informations = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/* 467 */               Game.provinceHover_Informations = null;
/*     */             }
/*     */           
/*     */           }
/*     */         };
/* 472 */     } else if (Game.menuManager.getInGame()) {
/* 473 */       provinceHoverBuild = ((MapMode)Game.mapModes.lMapModes.get(Game.mapModes.iActiveMapModeID)).provinceHoverBuild;
/*     */     } else {
/*     */       
/* 476 */       provinceHoverBuild = new ProvinceHoverBuild()
/*     */         {
/*     */           public void build() {
/* 479 */             Game.provinceHover_Informations = null;
/*     */           }
/*     */         };
/*     */     } 
/*     */     
/* 484 */     Game.provinceHover_Informations = null;
/*     */   }
/*     */   
/*     */   public static interface ProvinceHoverBuild {
/*     */     void build();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceHover.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */