/*     */ package aoc.kingdoms.lukasz.menusInGame.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_Terrain;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegimentDefeated;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegimentEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextFlags;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextFlagsCasualties;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIconScaled;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Battle
/*     */   extends Menu {
/*     */   public static int nTranslateX;
/*     */   public static int nTranslateY;
/*  48 */   public static int HOVER_POSX = 0;
/*  49 */   public static int HOVER_POSY = 0;
/*     */   
/*     */   public static final int ANIMATION_TIME = 60;
/*  52 */   public static long lTime = 0L;
/*     */   
/*  54 */   public static String key = "";
/*  55 */   public static int iProvinceID = 0;
/*     */   
/*  57 */   public int regimentElementID = 0;
/*     */   
/*     */   public static boolean enableAnimation = true;
/*     */   
/*  61 */   public static List<Integer> battlePosY = new ArrayList<>();
/*  62 */   public static List<Integer> offsetDefY = new ArrayList<>();
/*  63 */   public static List<Integer> offsetAttY = new ArrayList<>();
/*     */   
/*  65 */   public int topY = 0;
/*  66 */   public int bottomY = 0;
/*     */   
/*  68 */   public static int battleID = -1;
/*  69 */   public static int TURN_ID = 0;
/*     */   
/*  71 */   public static String sDay = "";
/*     */   public static int iDayWidth;
/*     */   
/*     */   public InGame_Battle() {
/*  75 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  77 */     int paddingLeft = CFG.PADDING * 2;
/*  78 */     int titleHeight = ImageManager.getImage(Images.title630).getHeight();
/*     */     
/*  80 */     int menuWidth = ImageManager.getImage(Images.title630).getWidth() - Images.boxTitleBORDERWIDTH;
/*  81 */     int menuMinHeight = ImageManager.getImage(Images.battleOver).getHeight();
/*  82 */     int menuHeight = 240;
/*     */     
/*  84 */     int menuX = 0;
/*  85 */     int menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/*  87 */     int buttonYPadding = CFG.PADDING * 2;
/*  88 */     int generalPadding = CFG.PADDING * 3;
/*     */     
/*  90 */     int buttonX = 0;
/*  91 */     int buttonY = buttonYPadding;
/*     */     
/*  93 */     battleID = Game.battleManager.getBattleID(key);
/*  94 */     TURN_ID = Game_Calendar.TURN_ID;
/*     */     
/*  96 */     if (battleID >= 0) {
/*  97 */       sDay = Game_Calendar.getNumOfDates_ByTurnID(Game_Calendar.TURN_ID - (Game.battleManager.getBattle(battleID)).roundID - 1) + (((Game.battleManager.getBattle(battleID)).roundID == 0) ? (" - " + Game.lang.get("ArmyDeployment")) : "");
/*     */ 
/*     */       
/* 100 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sDay);
/* 101 */       iDayWidth = (int)Renderer.glyphLayout.width;
/*     */       
/* 103 */       if (offsetDefY.size() == 0) {
/* 104 */         for (int i2 = 0; i2 < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i2++) {
/* 105 */           offsetDefY.add(Integer.valueOf(0));
/* 106 */           offsetAttY.add(Integer.valueOf(0));
/*     */         } 
/*     */       }
/*     */       
/* 110 */       battlePosY.clear();
/* 111 */       for (int k = 0; k < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; k++) {
/* 112 */         if ((Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(k) != null && (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(k) != null) {
/* 113 */           if (((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(k)).aR.num > ((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(k)).aR.num) {
/* 114 */             battlePosY.add(Integer.valueOf((int)(getMiddleHeight() / 2.0F + getMiddleHeight() / 2.0F * (1.0F - ((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(k)).aR.num / ((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(k)).aR.num))));
/*     */           } else {
/*     */             
/* 117 */             battlePosY.add(Integer.valueOf((int)((getMiddleHeight() / 2) + getMiddleHeight() / 2.0F * -(1.0F - ((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(k)).aR.num / ((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(k)).aR.num))));
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 122 */           battlePosY.add(Integer.valueOf((int)(getMiddleHeight() * 0.5F)));
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 127 */       buttonX = generalPadding;
/*     */       
/* 129 */       menuElements.add(new ButtonFlag2((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, buttonX, buttonY, true)
/*     */           {
/*     */             public void buildElementHover() {
/* 132 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 133 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 135 */               if (getFlagCivID() < 0) {
/* 136 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, 0, CFG.PADDING));
/* 137 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rebels"), Colors.HOVER_GOLD));
/*     */               } else {
/*     */                 
/* 140 */                 nData.add(new MenuElement_HoverElement_Type_Flag(getFlagCivID(), 0, CFG.PADDING));
/* 141 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(getFlagCivID()).getCivName(), Colors.HOVER_GOLD));
/*     */               } 
/* 143 */               nElements.add(new MenuElement_HoverElement(nData));
/* 144 */               nData.clear();
/*     */               
/* 146 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": "));
/* 147 */               nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(getFlagCivID()), Colors.HOVER_GOLD));
/* 148 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 149 */               nElements.add(new MenuElement_HoverElement(nData));
/* 150 */               nData.clear();
/*     */               
/* 152 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 156 */       menuElements.add(new TextIconScaled(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).attackingArmy.numOfUnits), Game_Calendar.IMG_MANPOWER, buttonX, buttonY + CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getHeight(), ImageManager.getImage(Images.flagOverDefault).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - ImageManager.getImage(Images.flagOverDefault).getHeight() - CFG.PADDING)
/*     */           {
/*     */             public void buildElementHover() {
/* 159 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 160 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 162 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NumberOfUnits") + ": ", CFG.FONT_BOLD_SMALL));
/* 163 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 164 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 165 */               nElements.add(new MenuElement_HoverElement(nData));
/* 166 */               nData.clear();
/*     */               
/* 168 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 171 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 173 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral == null) {
/* 174 */         menuElements.add(new ButtonArmyNoGeneral2(Game.lang.get("NoGeneral"), (Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, buttonX, buttonY, false)
/*     */             {
/*     */               public void actionElement() {
/* 177 */                 InGame_Battle.this.battleFull();
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/* 182 */         menuElements.add(new ButtonArmyGeneral2((Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.n, 
/* 183 */               (Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, 
/* 184 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.getAttack(), 
/* 185 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.getDefense(), buttonX, buttonY, 
/*     */               
/* 187 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.g, 
/* 188 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.d, 
/* 189 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.m, 
/* 190 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.y, 
/* 191 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.sI, 
/* 192 */               (Game.battleManager.getBattle(battleID)).attackingArmy.armyGeneral.getCombatExperience())
/*     */             {
/*     */               public void buildElementHover()
/*     */               {
/* 196 */                 buildElementHover2();
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 201 */                 InGame_Battle.this.battleFull();
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 206 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 208 */       menuElements.add(new TextIconScaled("" + (Game.battleManager.getBattle(battleID)).attackingArmy.diceRollGeneral, Images.dice, buttonX, buttonY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), (ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - CFG.PADDING) / 2)
/*     */           {
/*     */             public void buildElementHover() {
/* 211 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 212 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 214 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiceRoll") + ": ", CFG.FONT_BOLD_SMALL));
/* 215 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 216 */               nData.add(new MenuElement_HoverElement_Type_Text(" / " + GameValues.battle.BATTLE_MAX_DICE_ROLL, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 217 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.dice, CFG.PADDING, 0));
/* 218 */               nElements.add(new MenuElement_HoverElement(nData));
/* 219 */               nData.clear();
/*     */               
/* 221 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */ 
/*     */       
/* 226 */       menuElements.add(new TextIconScaled(CFG.getPrecision2((Game.battleManager.getBattle(battleID)).attackingArmy.fMorale * 100.0F, 1) + "%", Images.morale, buttonX, buttonY + CFG.PADDING + (ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - CFG.PADDING) / 2, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), (ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - CFG.PADDING) / 2)
/*     */           {
/*     */             public void buildElementHover() {
/* 229 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 230 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 232 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMoraleOnTheBattlefield") + ": ", CFG.FONT_BOLD_SMALL));
/* 233 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 234 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.morale, CFG.PADDING, 0));
/* 235 */               nElements.add(new MenuElement_HoverElement(nData));
/* 236 */               nData.clear();
/*     */               
/* 238 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 244 */       buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 246 */       buttonX = generalPadding;
/*     */       
/* 248 */       List<Integer> tAttackingCivs = new ArrayList<>();
/*     */       
/* 250 */       for (int j = 0, jSize = (Game.battleManager.getBattle(battleID)).attackingArmy.lCivs.size(); j < jSize; j++) {
/* 251 */         tAttackingCivs.add((Game.battleManager.getBattle(battleID)).attackingArmy.lCivs.get(j));
/*     */       }
/*     */       
/* 254 */       menuElements.add(new TextFlags(Game.lang.get("Attackers") + ":", tAttackingCivs, buttonX, buttonY, 50, CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */           {
/*     */             public void setWidth(int iWidth)
/*     */             {
/* 258 */               super.setWidth(Math.max(ImageManager.getImage(Images.unitsFrameBattle).getWidth() + ImageManager.getImage(Images.generalFrameBattle).getWidth() + CFG.PADDING * 2 + ImageManager.getImage(Images.flagOverDefault).getWidth(), iWidth));
/*     */             }
/*     */           });
/*     */       
/* 262 */       int nXExtra = ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */       
/* 266 */       menuElements.add(new TextFlagsCasualties(
/* 267 */             CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).attackingArmy.numOfUnitsOnBattlefield), 
/* 268 */             CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).attackingArmy.inReserve), 
/* 269 */             CFG.getNumberWithSpaces("" + ((Game.battleManager.getBattle(battleID)).attackingArmy.iCasualties + (Game.battleManager.getBattle(battleID)).attackingArmy.iRetreated)), buttonX + nXExtra, buttonY, menuWidth - buttonX * 2 - nXExtra, CFG.TEXT_HEIGHT + CFG.PADDING * 2, false));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 274 */       this.topY = buttonY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 275 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/* 276 */       buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/*     */       
/*     */       int m;
/* 279 */       for (m = 0; m < (Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.size(); m++) {
/* 280 */         if ((Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(m) != null) {
/* 281 */           menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(m)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(m)).aR.uID)).Line), buttonX, buttonY, m, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 282 */                 .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(m)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(m)).aR.aID)).AttackRange, true, false)
/*     */               {
/*     */                 public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 285 */                   return (Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(id);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 290 */                   InGame_Battle.this.updateAnimationStatus();
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 295 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void actionElement() {
/* 298 */                   InGame_Battle.this.updateAnimationStatus();
/*     */                 }
/*     */               });
/*     */         } 
/*     */         
/* 303 */         buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */       } 
/*     */       
/* 306 */       buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/* 307 */       buttonY += ImageManager.getImage(Images.battleArmy0).getHeight() + 2;
/*     */       
/* 309 */       this.regimentElementID = menuElements.size();
/*     */ 
/*     */ 
/*     */       
/* 313 */       for (m = 0; m < (Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.size(); m++) {
/* 314 */         if ((Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m) != null) {
/* 315 */           if (((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).aR.num > 0) {
/* 316 */             menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).aR.uID)).Line), buttonX, buttonY, m, enableAnimation ? ((Integer)offsetAttY.get(m)).intValue() : 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 317 */                   .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).aR.aID)).AttackRange, false, false)
/*     */                 {
/*     */                   public void actionElement() {
/* 320 */                     InGame_Battle.this.updateAnimationStatus();
/*     */                   }
/*     */                 });
/*     */           } else {
/*     */             
/* 325 */             menuElements.add(new ButtonBattleRegimentDefeated(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(m)).aR.uID)).Line), buttonX, buttonY, m, enableAnimation ? ((Integer)offsetAttY.get(m)).intValue() : 0)
/*     */                 {
/*     */                   public void actionElement() {
/* 328 */                     InGame_Battle.this.updateAnimationStatus();
/*     */                   }
/*     */                 });
/*     */           } 
/*     */         } else {
/*     */           
/* 334 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy0, buttonX, buttonY));
/*     */         } 
/*     */         
/* 337 */         buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */       } 
/*     */ 
/*     */       
/* 341 */       buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/* 342 */       buttonY += getMiddleHeight() + ImageManager.getImage(Images.battleArmy0).getHeight() + 1;
/*     */ 
/*     */ 
/*     */       
/* 346 */       for (m = 0; m < (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.size(); m++) {
/* 347 */         if ((Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m) != null) {
/* 348 */           if (((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).aR.num > 0) {
/* 349 */             menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).aR.uID)).Line), buttonX, buttonY, m, enableAnimation ? ((Integer)offsetDefY.get(m)).intValue() : 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 350 */                   .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).aR.aID)).AttackRange, false, true)
/*     */                 {
/*     */                   public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 353 */                     return (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(id);
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void actionElement() {
/* 358 */                     InGame_Battle.this.updateAnimationStatus();
/*     */                   }
/*     */                 });
/*     */           } else {
/*     */             
/* 363 */             menuElements.add(new ButtonBattleRegimentDefeated(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(m)).aR.uID)).Line), buttonX, buttonY, m, enableAnimation ? ((Integer)offsetDefY.get(m)).intValue() : 0)
/*     */                 {
/*     */                   public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 366 */                     return (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(id);
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void actionElement() {
/* 371 */                     InGame_Battle.this.updateAnimationStatus();
/*     */                   }
/*     */                 });
/*     */           } 
/*     */         } else {
/*     */           
/* 377 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy0, buttonX, buttonY));
/*     */         } 
/*     */         
/* 380 */         buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */       } 
/*     */       
/* 383 */       buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/* 384 */       buttonY += ImageManager.getImage(Images.battleArmy0).getHeight() + 2;
/*     */       
/* 386 */       for (m = 0; m < (Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.size(); m++) {
/* 387 */         if ((Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(m) != null) {
/* 388 */           menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(m)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(m)).aR.uID)).Line), buttonX, buttonY, m, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 389 */                 .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(m)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(m)).aR.aID)).AttackRange, true, true)
/*     */               {
/*     */                 public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 392 */                   return (Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(id);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 397 */                   InGame_Battle.this.updateAnimationStatus();
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 402 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void actionElement() {
/* 405 */                   InGame_Battle.this.updateAnimationStatus();
/*     */                 }
/*     */               });
/*     */         } 
/*     */         
/* 410 */         buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */       } 
/*     */ 
/*     */       
/* 414 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */ 
/*     */ 
/*     */       
/* 418 */       buttonX = generalPadding;
/*     */       
/* 420 */       List<Integer> tDefendingCivs = new ArrayList<>();
/*     */       
/* 422 */       for (int n = 0, i1 = (Game.battleManager.getBattle(battleID)).defendingArmy.lCivs.size(); n < i1; n++) {
/* 423 */         tDefendingCivs.add((Game.battleManager.getBattle(battleID)).defendingArmy.lCivs.get(n));
/*     */       }
/*     */       
/* 426 */       menuElements.add(new TextFlags(Game.lang.get("Defenders") + ":", tDefendingCivs, buttonX, buttonY, 50, CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */           {
/*     */             public void setWidth(int iWidth)
/*     */             {
/* 430 */               super.setWidth(Math.max(ImageManager.getImage(Images.unitsFrameBattle).getWidth() + ImageManager.getImage(Images.generalFrameBattle).getWidth() + CFG.PADDING * 2 + ImageManager.getImage(Images.flagOverDefault).getWidth(), iWidth));
/*     */             }
/*     */           });
/*     */       
/* 434 */       nXExtra = ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 443 */       menuElements.add(new TextFlagsCasualties(
/* 444 */             CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).defendingArmy.numOfUnitsOnBattlefield), 
/* 445 */             CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).defendingArmy.inReserve), 
/* 446 */             CFG.getNumberWithSpaces("" + ((Game.battleManager.getBattle(battleID)).defendingArmy.iCasualties + (Game.battleManager.getBattle(battleID)).defendingArmy.iRetreated)), buttonX + nXExtra, buttonY, menuWidth - buttonX * 2 - nXExtra, CFG.TEXT_HEIGHT + CFG.PADDING * 2, true));
/*     */ 
/*     */       
/* 449 */       this.bottomY = buttonY - CFG.PADDING;
/*     */       
/* 451 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 453 */       buttonX = generalPadding;
/*     */       
/* 455 */       menuElements.add(new ButtonFlag2((Game.battleManager.getBattle(battleID)).defendingArmy.iCivID, buttonX, buttonY, true)
/*     */           {
/*     */             public void buildElementHover() {
/* 458 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 459 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 461 */               if (getFlagCivID() < 0) {
/* 462 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, 0, CFG.PADDING));
/* 463 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rebels"), Colors.HOVER_GOLD));
/*     */               } else {
/*     */                 
/* 466 */                 nData.add(new MenuElement_HoverElement_Type_Flag(getFlagCivID(), 0, CFG.PADDING));
/* 467 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(getFlagCivID()).getCivName(), Colors.HOVER_GOLD));
/*     */               } 
/* 469 */               nElements.add(new MenuElement_HoverElement(nData));
/* 470 */               nData.clear();
/*     */               
/* 472 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": "));
/* 473 */               nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(getFlagCivID()), Colors.HOVER_GOLD));
/* 474 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 475 */               nElements.add(new MenuElement_HoverElement(nData));
/* 476 */               nData.clear();
/*     */               
/* 478 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 482 */       menuElements.add(new TextIconScaled(CFG.getNumberWithSpaces("" + (Game.battleManager.getBattle(battleID)).defendingArmy.numOfUnits), Game_Calendar.IMG_MANPOWER, buttonX, buttonY + CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getHeight(), ImageManager.getImage(Images.flagOverDefault).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - ImageManager.getImage(Images.flagOverDefault).getHeight() - CFG.PADDING)
/*     */           {
/*     */             public void buildElementHover() {
/* 485 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 486 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 488 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NumberOfUnits") + ": ", CFG.FONT_BOLD_SMALL));
/* 489 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 490 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 491 */               nElements.add(new MenuElement_HoverElement(nData));
/* 492 */               nData.clear();
/*     */               
/* 494 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 497 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 499 */       if ((Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral == null) {
/* 500 */         menuElements.add(new ButtonArmyNoGeneral2(Game.lang.get("NoGeneral"), (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID, buttonX, buttonY, false)
/*     */             {
/*     */               public void actionElement() {
/* 503 */                 InGame_Battle.this.battleFull();
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/* 508 */         menuElements.add(new ButtonArmyGeneral2((Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.n, 
/* 509 */               (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID, 
/* 510 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.getAttack(), 
/* 511 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.getDefense(), buttonX, buttonY, 
/*     */               
/* 513 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.g, 
/* 514 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.d, 
/* 515 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.m, 
/* 516 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.y, 
/* 517 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.sI, 
/* 518 */               (Game.battleManager.getBattle(battleID)).defendingArmy.armyGeneral.getCombatExperience())
/*     */             {
/*     */               public void buildElementHover()
/*     */               {
/* 522 */                 buildElementHover2();
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 527 */                 InGame_Battle.this.battleFull();
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 532 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 534 */       menuElements.add(new TextIconScaled("" + (Game.battleManager.getBattle(battleID)).defendingArmy.diceRollGeneral, Images.dice, buttonX, buttonY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), (ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - CFG.PADDING) / 2)
/*     */           {
/*     */             public void buildElementHover() {
/* 537 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 538 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 540 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiceRoll") + ": ", CFG.FONT_BOLD_SMALL));
/* 541 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 542 */               nData.add(new MenuElement_HoverElement_Type_Text(" / " + GameValues.battle.BATTLE_MAX_DICE_ROLL, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 543 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.dice, CFG.PADDING, 0));
/* 544 */               nElements.add(new MenuElement_HoverElement(nData));
/* 545 */               nData.clear();
/*     */               
/* 547 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */ 
/*     */       
/* 552 */       menuElements.add(new TextIconScaled(CFG.getPrecision2((Game.battleManager.getBattle(battleID)).defendingArmy.fMorale * 100.0F, 1) + "%", Images.morale, buttonX, buttonY + CFG.PADDING + (ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - CFG.PADDING) / 2, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), (ImageManager.getImage(Images.generalFrameBattle).getHeight() + ButtonArmyGeneral2.getStatsHeight() - CFG.PADDING) / 2)
/*     */           {
/*     */             public void buildElementHover() {
/* 555 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 556 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 558 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMoraleOnTheBattlefield") + ": ", CFG.FONT_BOLD_SMALL));
/* 559 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 560 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.morale, CFG.PADDING, 0));
/* 561 */               nElements.add(new MenuElement_HoverElement(nData));
/* 562 */               nData.clear();
/*     */               
/* 564 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 568 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 570 */       InGame_BattleArmy.mPosX = buttonX;
/* 571 */       InGame_BattleArmy.mPosY = buttonY;
/* 572 */       InGame_BattleArmy.mWidth = menuWidth - buttonX - generalPadding;
/*     */       
/* 574 */       InGame_BattleArmyDefenders.mPosX = buttonX;
/* 575 */       InGame_BattleArmyDefenders.mPosY = CFG.PADDING;
/* 576 */       InGame_BattleArmyDefenders.mWidth = menuWidth - buttonX - generalPadding;
/*     */     
/*     */     }
/* 579 */     else if (Game.activeArmySize > 0) {
/* 580 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_ProvinceArmy")
/*     */           {
/*     */             public void update() {
/* 583 */               Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */             }
/*     */           });
/*     */     } 
/*     */ 
/*     */     
/* 589 */     buttonY = 0;
/*     */     
/* 591 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 592 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 593 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 597 */     menuHeight = Math.max(menuMinHeight, buttonY);
/* 598 */     menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/* 600 */     InGame_BattleArmy.mPosY += menuY;
/* 601 */     InGame_BattleArmyDefenders.mPosY += menuY;
/*     */ 
/*     */     
/* 604 */     HOVER_POSX = menuX + menuWidth + Images.boxTitleBORDERWIDTH + CFG.PADDING;
/* 605 */     HOVER_POSY = menuY;
/*     */     
/* 607 */     menuElements.add(new Empty(0, 0, menuWidth, menuHeight));
/*     */     
/* 609 */     initMenu((MenuTitle)new MenuTitleIMG_Terrain(Game.lang.get("BattleOf", Game.getProvince(iProvinceID).getProvinceName()), 
/* 610 */           (Battle.getDefendersProvinceBonuses(iProvinceID) != 0) ? (Game.lang.get("Defense") + ": +" + Battle.getDefendersProvinceBonuses(iProvinceID)) : ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(iProvinceID).getTerrainID())).Name, false, false, Images.title630, Game.getProvince(iProvinceID).getTerrainID(), iProvinceID)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus)
/*     */           {
/* 614 */             super.draw(oSB, nPosX, nPosY, nWidth + Images.boxTitleBORDERWIDTH, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 619 */             return InGame_Battle.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onHovered() {
/* 624 */             Game.menuManager.setOrderOfMenu_InGameBattle();
/*     */           }
/*     */ 
/*     */           
/*     */           public void action() {
/* 629 */             Game.menuManager.setOrderOfMenu_InGameBattle();
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 636 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 637 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/* 638 */       iTranslateY += (int)(CFG.BUTTON_HEIGHT / 2.0F - (CFG.BUTTON_HEIGHT / 2) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */       
/* 640 */       if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).BATTLE_SOUND_2) {
/* 641 */         Game.soundsManager.playSound(SoundsManager.SOUND_BATTLE2, Game.soundsManager.getSoundsVolumeMaster());
/*     */       } else {
/*     */         
/* 644 */         Game.soundsManager.playSound(SoundsManager.SOUND_BATTLE, Game.soundsManager.getSoundsVolumeMaster());
/*     */       } 
/*     */     } 
/*     */     
/* 648 */     nTranslateX = iTranslateX;
/* 649 */     nTranslateY = iTranslateY;
/*     */     
/* 651 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 652 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + CFG.PADDING, false, Images.insideTop630, Images.insideBot630);
/* 653 */     ImageManager.getImage(Game.terrainManager.getBattleTerrain(Game.getProvince(iProvinceID).getTerrainID())).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.battleOver).getHeight() / 2 + iTranslateY);
/*     */     
/* 655 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
/* 656 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), this.topY, false, true);
/* 657 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + this.bottomY + iTranslateY, getWidth(), getHeight() - this.bottomY);
/* 658 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 659 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + this.topY - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 660 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + this.bottomY + iTranslateY, getWidth(), CFG.PADDING * 2);
/* 661 */     oSB.setColor(Color.WHITE);
/*     */     
/* 663 */     Renderer.drawLine(oSB, getPosX() + iTranslateX, getPosY() + this.bottomY + iTranslateY, getWidth());
/* 664 */     Renderer.drawLine(oSB, getPosX() + iTranslateX, getPosY() + this.topY - 2 + iTranslateY, getWidth());
/*     */     
/* 666 */     if (enableAnimation) {
/* 667 */       drawAnimation();
/*     */     }
/*     */     
/* 670 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 672 */     if (TURN_ID != Game_Calendar.TURN_ID) {
/* 673 */       TURN_ID = Game_Calendar.TURN_ID;
/*     */       
/* 675 */       Game.addSimpleTask(new Game.SimpleTask("rebuildBattleView")
/*     */           {
/*     */             public void update() {
/* 678 */               if (Game.menuManager.getInGame() && Game.menuManager.getVisibleInGame_Battle()) {
/* 679 */                 Game.menuManager.rebuildInGame_Battle();
/*     */               }
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void drawAnimation() {
/* 687 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 692 */       offsetAttY.set(i, Integer.valueOf(((Integer)offsetAttY.get(i)).intValue() + ((((Integer)offsetAttY.get(i)).intValue() > ((Integer)battlePosY.get(i)).intValue()) ? -1 : 1)));
/* 693 */       offsetDefY.set(i, Integer.valueOf(((Integer)offsetDefY.get(i)).intValue() + ((Math.abs(((Integer)offsetDefY.get(i)).intValue()) > getMiddleHeight() - ((Integer)battlePosY.get(i)).intValue()) ? 1 : -1)));
/*     */       
/* 695 */       if (getMenuElement(this.regimentElementID + i).getCurrent() != ((Integer)battlePosY.get(i)).intValue()) {
/* 696 */         getMenuElement(this.regimentElementID + i).setCurrent(((Integer)offsetAttY.get(i)).intValue());
/*     */       }
/*     */       
/* 699 */       if (Math.abs(getMenuElement(this.regimentElementID + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + i).getCurrent()) != getMiddleHeight() - ((Integer)battlePosY.get(i)).intValue()) {
/* 700 */         getMenuElement(this.regimentElementID + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + i).setCurrent(((Integer)offsetDefY.get(i)).intValue());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 712 */     if (!getVisible()) {
/* 713 */       lTime = CFG.currentTimeMillis;
/*     */     }
/*     */     
/* 716 */     super.setVisible(visible);
/*     */   }
/*     */   
/*     */   public static int getImageRegimentID(int iLine) {
/* 720 */     switch (iLine) {
/*     */       case 1:
/* 722 */         return Images.battleArmy1;
/*     */       case 2:
/* 724 */         return Images.battleArmy2;
/*     */     } 
/* 726 */     return Images.battleArmy0;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMiddleHeight() {
/* 731 */     return ImageManager.getImage(Images.battleArmy0).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 736 */     super.onHovered();
/*     */     
/* 738 */     Game.menuManager.setOrderOfMenu_InGameBattle();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 743 */     super.actionCloseMenu();
/* 744 */     Game.menuManager.setVisibleInGame_Battle(false);
/*     */   }
/*     */   
/*     */   public void updateAnimationStatus() {
/* 748 */     enableAnimation = !enableAnimation;
/*     */     
/* 750 */     if (!enableAnimation) {
/* 751 */       for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/* 752 */         getMenuElement(this.regimentElementID + i).setCurrent(0);
/* 753 */         getMenuElement(this.regimentElementID + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + i).setCurrent(0);
/*     */       } 
/*     */     } else {
/*     */       
/* 757 */       for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/* 758 */         offsetDefY.set(i, Integer.valueOf(0));
/* 759 */         offsetAttY.set(i, Integer.valueOf(0));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void battleFull() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_Battle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */