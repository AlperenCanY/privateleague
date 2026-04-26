/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.ColonizationManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Vertical;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_ProvinceArmyUnits
/*     */   extends Menu
/*     */ {
/*  39 */   public static int mPosX = 0;
/*  40 */   public static int mPosY = 0;
/*  41 */   public static int mWidth = 0;
/*     */   
/*  43 */   public static String key = "";
/*  44 */   public static int iActiveID = 0;
/*  45 */   public static int tDivID = 0;
/*     */   
/*     */   public InGame_ProvinceArmyUnits() {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     int buttonX = CFG.PADDING;
/*  51 */     int buttonY = CFG.PADDING;
/*     */     
/*  53 */     int buttonX_StatsPos = CFG.PADDING;
/*     */     
/*  55 */     int generalPadding = CFG.PADDING * 3;
/*  56 */     int defaultXArmyPos = ImageManager.getImage(Images.generalFrame).getWidth() + generalPadding * 2;
/*     */     
/*  58 */     if (Game.activeArmySize > 0) {
/*     */       try {
/*  60 */         if (tDivID >= Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmySize()) {
/*  61 */           tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).key);
/*     */         }
/*     */         
/*  64 */         if (tDivID >= 0) {
/*     */           try {
/*  66 */             if (GameValues.info.ENABLE_PROVINCE_ARMY_COMPOSITION_INFO && Game_Calendar.TURN_ID < GameValues.info.ENABLE_PROVINCE_ARMY_COMPOSITION_INFO_UNTIL_TURN_ID) {
/*  67 */               int infoCivID = ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iCivID;
/*     */               
/*  69 */               if (infoCivID == Game.player.iCivID) {
/*  70 */                 int armyFirstLine = 0;
/*  71 */                 int armySecondLine = 0;
/*     */                 
/*  73 */                 for (int k = 0; k < (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize; k++) {
/*  74 */                   if (!((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(k)).uID)).get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(k)).aID)).isSettler) {
/*  75 */                     if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(k)).uID)).Line < 2) {
/*  76 */                       armyFirstLine++;
/*     */                     }
/*  78 */                     else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(k)).uID)).Line == 2) {
/*  79 */                       armySecondLine++;
/*     */                     } 
/*     */                   }
/*     */                 } 
/*     */                 
/*  84 */                 boolean addInformation = false;
/*  85 */                 int infoBattleWidth = BattleManager.getBattleWidth(infoCivID);
/*     */                 
/*  87 */                 if (armyFirstLine >= infoBattleWidth || armySecondLine >= infoBattleWidth) {
/*  88 */                   if (armyFirstLine >= infoBattleWidth && armySecondLine - 4 < infoBattleWidth) {
/*  89 */                     addInformation = true;
/*     */                   }
/*  91 */                   else if (armySecondLine >= infoBattleWidth && armyFirstLine - 4 < infoBattleWidth) {
/*  92 */                     addInformation = true;
/*     */                   }
/*     */                 
/*     */                 }
/*  96 */                 else if (armySecondLine > armyFirstLine + Math.max(3.0D, Math.ceil((Math.max(armyFirstLine, armySecondLine) * 0.2F)))) {
/*  97 */                   addInformation = true;
/*     */                 }
/*  99 */                 else if (armyFirstLine > armySecondLine + Math.max(3.0D, Math.ceil((Math.max(armyFirstLine, armySecondLine) * 0.2F)))) {
/* 100 */                   addInformation = true;
/*     */                 }
/* 102 */                 else if (armyFirstLine == 0 && armySecondLine > 3) {
/* 103 */                   addInformation = true;
/*     */                 }
/* 105 */                 else if (armySecondLine == 0 && armyFirstLine > 3) {
/* 106 */                   addInformation = true;
/*     */                 } 
/*     */ 
/*     */                 
/* 110 */                 if (addInformation) {
/* 111 */                   buttonX_StatsPos = 0;
/* 112 */                   buttonX = buttonX_StatsPos;
/*     */                   
/* 114 */                   int infoH = ButtonArmy.getButtonHeight() * 2 + CFG.PADDING;
/* 115 */                   int infoW = CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */                   
/* 117 */                   menuElements.add(new TextIcon_Vertical(Game.lang.get("ArmyComposition"), Images.information, 0, buttonX, buttonY, infoW, infoH)
/*     */                       {
/*     */                         public void actionElement() {
/*     */                           try {
/* 121 */                             if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 122 */                               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                             } else {
/*     */                               
/* 125 */                               InGame_Battlefield.armyDivision = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iProvinceID).getArmy(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).key);
/*     */                               
/* 127 */                               if (InGame_Battlefield.armyDivision != null) {
/* 128 */                                 Game.menuManager.rebuildInGame_Battlefield();
/*     */                               } else {
/* 130 */                                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                               } 
/*     */                             } 
/* 133 */                           } catch (Exception ex) {
/* 134 */                             CFG.exceptionStack(ex);
/*     */                           } 
/*     */                         }
/*     */ 
/*     */                         
/*     */                         public void buildElementHover() {
/* 140 */                           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 141 */                           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                           
/* 143 */                           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/* 144 */                           nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battle, CFG.PADDING, 0));
/* 145 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 146 */                           nData.clear();
/*     */                           
/*     */                           try {
/* 149 */                             int armyFirstLine = 0;
/* 150 */                             int armySecondLine = 0;
/*     */                             
/* 152 */                             for (int i = 0; i < (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iProvinceID).getArmy(InGame_ProvinceArmyUnits.tDivID)).iArmyRegimentSize; i++) {
/* 153 */                               if (!((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iProvinceID).getArmy(InGame_ProvinceArmyUnits.tDivID)).lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iProvinceID).getArmy(InGame_ProvinceArmyUnits.tDivID)).lArmyRegiment.get(i)).aID)).isSettler) {
/* 154 */                                 if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iProvinceID).getArmy(InGame_ProvinceArmyUnits.tDivID)).lArmyRegiment.get(i)).uID)).Line < 2) {
/* 155 */                                   armyFirstLine++;
/*     */                                 }
/* 157 */                                 else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iProvinceID).getArmy(InGame_ProvinceArmyUnits.tDivID)).lArmyRegiment.get(i)).uID)).Line == 2) {
/* 158 */                                   armySecondLine++;
/*     */                                 } 
/*     */                               }
/*     */                             } 
/*     */                             
/* 163 */                             int infoCivID = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmyUnits.iActiveID)).iCivID;
/* 164 */                             boolean negativeFirstLine = false;
/* 165 */                             int infoBattleWidth = BattleManager.getBattleWidth(infoCivID);
/*     */                             
/* 167 */                             if (armyFirstLine >= infoBattleWidth || armySecondLine >= infoBattleWidth) {
/* 168 */                               if (armyFirstLine >= infoBattleWidth && armySecondLine - 4 < infoBattleWidth) {
/* 169 */                                 negativeFirstLine = false;
/*     */                               }
/* 171 */                               else if (armySecondLine >= infoBattleWidth && armyFirstLine - 4 < infoBattleWidth) {
/* 172 */                                 negativeFirstLine = true;
/*     */                               }
/*     */                             
/*     */                             }
/* 176 */                             else if (armySecondLine > armyFirstLine - 3) {
/* 177 */                               negativeFirstLine = true;
/*     */                             }
/* 179 */                             else if (armyFirstLine == 0 && armySecondLine > 1) {
/* 180 */                               negativeFirstLine = true;
/*     */                             }
/* 182 */                             else if (armySecondLine == 0 && armyFirstLine > 4) {
/* 183 */                               negativeFirstLine = false;
/*     */                             } 
/*     */ 
/*     */                             
/* 187 */                             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("FirstLine") + ": ", "" + armyFirstLine, Game_Calendar.IMG_MANPOWER, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, negativeFirstLine ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD));
/* 188 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 189 */                             nData.clear();
/*     */                             
/* 191 */                             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SecondLine") + ": ", "" + armySecondLine, Game_Calendar.IMG_MANPOWER, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, !negativeFirstLine ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD));
/* 192 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 193 */                             nData.clear();
/*     */                             
/* 195 */                             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BattleWidth") + ": ", "" + BattleManager.getBattleWidth(infoCivID), Images.battleWidth, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 196 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */                             nData.clear();
/*     */                             
/* 199 */                             nData.add(new MenuElement_HoverElement_Type_Line());
/* 200 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 201 */                             nData.clear();
/* 202 */                           } catch (Exception exception) {}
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
/* 214 */                           nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 215 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 216 */                           nData.clear();
/*     */                           
/* 218 */                           nData.add(new MenuElement_HoverElement_Type_Line());
/* 219 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 220 */                           nData.clear();
/*     */                           
/* 222 */                           nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 223 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 224 */                           nData.clear();
/*     */                           
/* 226 */                           nData.add(new MenuElement_HoverElement_Type_Line());
/* 227 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 228 */                           nData.clear();
/*     */                           
/* 230 */                           nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine3"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 231 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 232 */                           nData.clear();
/*     */                           
/* 234 */                           this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                         }
/*     */                       });
/* 237 */                   buttonX_StatsPos += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */                   
/* 239 */                   buttonX = buttonX_StatsPos;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 243 */           } catch (Exception ex) {
/* 244 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */           
/*     */           int j;
/* 248 */           for (j = 0; j < (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize; j++) {
/* 249 */             if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).uID)).Line < 2) {
/*     */ 
/*     */               
/* 252 */               int tUnits = ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).num;
/* 253 */               int numOfRegiments = 1;
/*     */               
/* 255 */               for (int o = j + 1; o < (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize && 
/* 256 */                 ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).uID == ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(o)).uID && 
/* 257 */                 ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).aID == ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(o)).aID; o++) {
/* 258 */                 j++;
/* 259 */                 numOfRegiments++;
/* 260 */                 tUnits += ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).num;
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 267 */               int checkCivID = (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID;
/* 268 */               String textUnits = "";
/*     */               
/* 270 */               float fPerc = -1.0F;
/*     */               
/* 272 */               if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 273 */                 textUnits = "" + tUnits;
/* 274 */                 fPerc = tUnits / (numOfRegiments * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/*     */               } else {
/*     */                 
/* 277 */                 textUnits = GameValues.fog.TEXT_UNKNOWN_MANPOWER;
/*     */               } 
/*     */               
/* 280 */               menuElements.add(new ButtonArmy(textUnits, numOfRegiments, (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID, buttonX, buttonY, ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).uID, ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).aID, j, ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID, fPerc)
/*     */                   {
/*     */                     public void actionElement() {
/* 283 */                       if (this.iCivID == Game.player.iCivID) {
/* 284 */                         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).isSettler) {
/* 285 */                           int settlementEstablished = -1;
/*     */                           
/* 287 */                           for (int i = Game.activeArmySize - 1; i >= 0; i--) {
/* 288 */                             if (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getCivID() == 0) {
/* 289 */                               int armyID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */                               
/* 291 */                               if (armyID >= 0 && (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getArmy(armyID)).civID == Game.player.iCivID && 
/* 292 */                                 ColonizationManager.establishSettlement(Game.player.iCivID, ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID, 0)) {
/*     */                                 
/* 294 */                                 Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */                                 
/* 296 */                                 InGame_Info.iCivID = Game.player.iCivID;
/* 297 */                                 InGame_Info.iCivID2 = 0;
/*     */                                 
/* 299 */                                 Game.menuManager.rebuildInGame_Info(Game.lang.get("SettlementEstablished") + ": " + Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getProvinceName(), Game.lang.get("Population") + ": " + CFG.getNumberWithSpaces("" + Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getPopulationTotal()));
/* 300 */                                 InGame_Info.imgID = Images.infoCrown;
/*     */                                 
/* 302 */                                 settlementEstablished = ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID;
/*     */                               } 
/*     */                             } 
/*     */                           } 
/*     */ 
/*     */                           
/* 308 */                           if (settlementEstablished >= 0) {
/* 309 */                             Game.clearActiveArmy();
/*     */                             
/* 311 */                             Game.setActiveProvinceID(settlementEstablished);
/* 312 */                             Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                           
/*     */                           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                         
/*     */                         }
/*     */                         else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                           
/* 338 */                           Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(this.iCivID, InGame_ProvinceArmyUnits.key);
/*     */                           
/* 340 */                           if (nArmyPos != null) {
/*     */                             
/* 342 */                             InGame_RecruitArmy.key = InGame_ProvinceArmyUnits.key;
/*     */                             
/* 344 */                             Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/* 345 */                             Game.menuManager.rebuildInGame_RecruitSameType();
/*     */ 
/*     */                             
/*     */                             return;
/*     */                           } 
/*     */                         } 
/*     */                       }
/*     */                     }
/*     */                   });
/*     */               
/* 355 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */             } 
/*     */           } 
/*     */           
/* 359 */           buttonX = buttonX_StatsPos;
/* 360 */           buttonY += ButtonArmy.getButtonHeight() + CFG.PADDING;
/*     */ 
/*     */           
/* 363 */           for (j = 0; j < (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize; j++) {
/* 364 */             if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).uID)).Line >= 2) {
/*     */ 
/*     */               
/* 367 */               int tUnits = ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).num;
/* 368 */               int numOfRegiments = 1;
/*     */               
/* 370 */               for (int o = j + 1; o < (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).iArmyRegimentSize && 
/* 371 */                 ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).uID == ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(o)).uID && 
/* 372 */                 ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).aID == ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(o)).aID; o++) {
/* 373 */                 j++;
/* 374 */                 numOfRegiments++;
/* 375 */                 tUnits += ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).num;
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 382 */               int checkCivID = (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID;
/* 383 */               String textUnits = "";
/*     */               
/* 385 */               float fPerc = -1.0F;
/*     */               
/* 387 */               if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 388 */                 textUnits = "" + tUnits;
/* 389 */                 fPerc = tUnits / (numOfRegiments * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE);
/*     */               } else {
/*     */                 
/* 392 */                 textUnits = GameValues.fog.TEXT_UNKNOWN_MANPOWER;
/*     */               } 
/*     */               
/* 395 */               menuElements.add(new ButtonArmy(textUnits, numOfRegiments, (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID, buttonX, buttonY, ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).uID, ((ArmyRegiment)(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).lArmyRegiment.get(j)).aID, j, ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID, fPerc)
/*     */                   {
/*     */                     public void actionElement() {
/* 398 */                       if (this.iCivID == Game.player.iCivID) {
/* 399 */                         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).isSettler) {
/* 400 */                           int settlementEstablished = -1;
/*     */                           
/* 402 */                           for (int i = Game.activeArmySize - 1; i >= 0; i--) {
/* 403 */                             if (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getCivID() == 0) {
/* 404 */                               int armyID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */                               
/* 406 */                               if (armyID >= 0 && (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getArmy(armyID)).civID == Game.player.iCivID && 
/* 407 */                                 ColonizationManager.establishSettlement(Game.player.iCivID, ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID, 0)) {
/*     */                                 
/* 409 */                                 Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */                                 
/* 411 */                                 InGame_Info.iCivID = Game.player.iCivID;
/* 412 */                                 InGame_Info.iCivID2 = 0;
/*     */                                 
/* 414 */                                 Game.menuManager.rebuildInGame_Info(Game.lang.get("SettlementEstablished") + ": " + Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getProvinceName(), Game.lang.get("Population") + ": " + CFG.getNumberWithSpaces("" + Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getPopulationTotal()));
/* 415 */                                 InGame_Info.imgID = Images.infoCrown;
/*     */                                 
/* 417 */                                 settlementEstablished = ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID;
/*     */                               } 
/*     */                             } 
/*     */                           } 
/*     */ 
/*     */                           
/* 423 */                           if (settlementEstablished >= 0) {
/* 424 */                             Game.clearActiveArmy();
/*     */                             
/* 426 */                             Game.setActiveProvinceID(settlementEstablished);
/* 427 */                             Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*     */                           } 
/*     */                         } else {
/*     */                           
/* 431 */                           Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(this.iCivID, InGame_ProvinceArmyUnits.key);
/*     */                           
/* 433 */                           if (nArmyPos != null) {
/*     */                             
/* 435 */                             InGame_RecruitArmy.key = InGame_ProvinceArmyUnits.key;
/*     */                             
/* 437 */                             Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/* 438 */                             Game.menuManager.rebuildInGame_RecruitSameType();
/*     */ 
/*     */                             
/*     */                             return;
/*     */                           } 
/*     */                         } 
/*     */                       }
/*     */                     }
/*     */                   });
/*     */               
/* 448 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */             } 
/*     */           } 
/*     */         } 
/* 452 */       } catch (Exception ex) {
/* 453 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 458 */     buttonY = 0;
/*     */     
/* 460 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 461 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 462 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 466 */     int menuHeight = Math.max(CFG.PADDING, buttonY);
/*     */     
/* 468 */     initMenu(null, mPosX, mPosY, mWidth, menuHeight, menuElements, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 473 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 479 */     super.onHovered();
/*     */     
/* 481 */     Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 486 */     return super.getMenuPosY() + InGame_ProvinceArmy.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 491 */     return super.getPosY() + InGame_ProvinceArmy.nTranslateY + InGame_ProvinceArmy.chooseProvinceExtraY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 496 */     return super.getPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 501 */     return super.getMenuPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceArmyUnits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */