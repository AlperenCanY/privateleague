/*     */ package aoc.kingdoms.lukasz.menusInGame.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.RomanNumber;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyIcon_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegimentEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Army;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Battle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Battlefield
/*     */   extends Menu
/*     */ {
/*  58 */   public static ArmyDivision armyDivision = new ArmyDivision();
/*     */   
/*  60 */   public static List<BattleRegiment> firstLine = new ArrayList<>();
/*  61 */   public static List<BattleRegiment> secondLineReg = new ArrayList<>();
/*     */   
/*     */   public static int boxH;
/*     */   
/*     */   public InGame_Battlefield() {
/*  66 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  68 */     firstLine.clear();
/*  69 */     secondLineReg.clear();
/*     */ 
/*     */     
/*  72 */     int menuWidth = (ImageManager.getImage(Images.battleArmy0).getWidth() + 2) * GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + CFG.PADDING * 4;
/*  73 */     int menuHeight = (ImageManager.getImage(Images.battleArmy0).getHeight() + 2) * 2 + CFG.PADDING * 4;
/*     */     
/*  75 */     int menuX = CFG.GAME_WIDTH / 2 - menuWidth / 2;
/*  76 */     int menuY = CFG.GAME_HEIGHT / 5 - menuHeight / 2;
/*     */     
/*  78 */     int paddingLeft = CFG.PADDING * 2;
/*  79 */     int buttonYPadding = CFG.PADDING;
/*     */     
/*  81 */     int buttonX = paddingLeft;
/*  82 */     int buttonY = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  89 */       firstLine.add(null);
/*  90 */       secondLineReg.add(null);
/*     */     } 
/*     */     
/*  93 */     List<BattleRegiment> tempLine0 = new ArrayList<>();
/*  94 */     List<BattleRegiment> tempLine1 = new ArrayList<>();
/*  95 */     List<BattleRegiment> tempLine2 = new ArrayList<>();
/*     */     
/*  97 */     for (int j = 0; j < armyDivision.iArmyRegimentSize; j++) {
/*  98 */       switch (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(j)).uID)).Line) {
/*     */         case 0:
/* 100 */           tempLine0.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(j), armyDivision.key));
/*     */           break;
/*     */         case 1:
/* 103 */           tempLine1.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(j), armyDivision.key));
/*     */           break;
/*     */         default:
/* 106 */           tempLine2.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(j), armyDivision.key));
/*     */           break;
/*     */       } 
/*     */     
/*     */     } 
/* 111 */     int maxWidth = BattleManager.getBattleWidth(armyDivision.civID);
/*     */     
/* 113 */     List<ArmyDivision> sideArmyList = new ArrayList<>();
/* 114 */     sideArmyList.add(armyDivision);
/* 115 */     int sideArmyMin = Battle.getArmyInFirstLine(sideArmyList);
/* 116 */     sideArmyList.clear();
/*     */     
/* 118 */     int firstAdded = 0;
/* 119 */     int sideArmyWidth = Math.min(maxWidth - (int)(maxWidth * GameValues.battle.BATTLE_SIDES_RATIO), sideArmyMin);
/*     */     
/* 121 */     while (firstAdded < maxWidth && (tempLine0.size() > 0 || tempLine1.size() > 0)) {
/* 122 */       boolean sideArmy = (firstAdded >= sideArmyWidth);
/*     */       
/* 124 */       if (!sideArmy && tempLine0.size() > 0) {
/* 125 */         firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine0.get(0));
/* 126 */         tempLine0.remove(0); continue;
/*     */       } 
/* 128 */       if (tempLine1.size() > 0) {
/* 129 */         firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine1.get(0));
/* 130 */         tempLine1.remove(0); continue;
/*     */       } 
/* 132 */       if (tempLine0.size() > 0) {
/* 133 */         firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine0.get(0));
/* 134 */         tempLine0.remove(0);
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     int secondAdded = 0;
/*     */     
/* 140 */     while (secondAdded < maxWidth && tempLine2.size() > 0) {
/* 141 */       if (tempLine2.size() > 0) {
/* 142 */         if (firstLine.get(BattleManager.FILL_ORDER[secondAdded]) == null) {
/* 143 */           firstLine.set(BattleManager.FILL_ORDER[secondAdded], tempLine2.get(0));
/*     */         } else {
/*     */           
/* 146 */           secondLineReg.set(BattleManager.FILL_ORDER[secondAdded++], tempLine2.get(0));
/*     */         } 
/*     */         
/* 149 */         tempLine2.remove(0);
/*     */       } 
/*     */     } 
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
/* 163 */     int maxIconW = ImageManager.getImage(Images.battleWidth).getWidth();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 170 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("ArmyDeployment"), CFG.BUTTON_WIDTH / 4, 0, buttonY, menuWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "" + Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH)
/*     */         {
/*     */           public void buildElementHover() {
/* 173 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 174 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 176 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Battlefield.armyDivision.civID, Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(InGame_Battlefield.armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH));
/* 177 */             nElements.add(new MenuElement_HoverElement(nData));
/* 178 */             nData.clear();
/*     */             
/* 180 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleWidthRefersToTheNumberOfUnitsThatCanBeDeployedInAFormationOnTheBattlefield"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 181 */             nElements.add(new MenuElement_HoverElement(nData));
/* 182 */             nData.clear();
/*     */             
/* 184 */             nData.add(new MenuElement_HoverElement_Type_Empty());
/* 185 */             nElements.add(new MenuElement_HoverElement(nData));
/* 186 */             nData.clear();
/*     */             
/* 188 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 189 */             nElements.add(new MenuElement_HoverElement(nData));
/* 190 */             nData.clear();
/*     */             
/* 192 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 197 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 200 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 202 */     buttonY += CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 207 */       int extraX = 0;
/* 208 */       int tTitleY = buttonY;
/* 209 */       int pinH = (ButtonArmyBattle.getButtonHeight() - CFG.PADDING) / 2;
/*     */ 
/*     */       
/* 212 */       buttonX += CFG.PADDING;
/*     */       
/* 214 */       if (armyDivision.armyGeneral == null) {
/* 215 */         menuElements.add(new ButtonArmyNoGeneral2_Armies(Game.lang.get("NoGeneral"), Game.player.iCivID, buttonX + extraX, buttonY, armyDivision.key, armyDivision.civID, armyDivision.provinceID)
/*     */             {
/*     */               public void actionElement()
/*     */               {
/* 219 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 
/* 221 */                 super.actionElement();
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/* 226 */         menuElements.add(new ButtonArmyGeneral2_Armies(armyDivision.armyGeneral.n, armyDivision.civID, armyDivision.armyGeneral
/*     */               
/* 228 */               .getAttack(), armyDivision.armyGeneral
/* 229 */               .getDefense(), buttonX + extraX, buttonY, armyDivision.armyGeneral.g, armyDivision.armyGeneral.d, armyDivision.armyGeneral.m, armyDivision.armyGeneral.y, armyDivision.key, armyDivision.civID, armyDivision.provinceID, armyDivision.armyGeneral.sI, armyDivision.armyGeneral
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 237 */               .getCombatExperience())
/*     */             {
/*     */               public void actionElement() {
/* 240 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 
/* 242 */                 super.actionElement();
/*     */               }
/*     */             });
/*     */       } 
/* 246 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 249 */       if (armyDivision.civID == Game.player.iCivID) {
/* 250 */         menuElements.add(new ButtonArmyIcon_Special(Images.pin, buttonX, buttonY, Game.player.isPinned(armyDivision.key), armyDivision.key, pinH)
/*     */             {
/*     */               public int getImageID() {
/* 253 */                 return Images.pin;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 258 */                 this.checkbox = !this.checkbox;
/* 259 */                 Game.player.actionPinArmy(this.armyKey);
/*     */                 
/* 261 */                 Game.menuManager.rebuildInGame_Right();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 266 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 267 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 269 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Pin"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 270 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.pin, CFG.PADDING, 0));
/* 271 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 272 */                 nData.clear();
/*     */                 
/* 274 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */ 
/*     */               
/*     */               protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 279 */                 if (!this.checkbox) {
/* 280 */                   if (getIsHovered()) {
/* 281 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/*     */                   } else {
/* 283 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*     */                   } 
/*     */                 }
/*     */                 
/* 287 */                 super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/* 288 */                 oSB.setColor(Color.WHITE);
/*     */               }
/*     */             });
/* 291 */         menuElements.add(new ButtonArmyIcon_Special(Images.center, buttonX, buttonY + CFG.PADDING + pinH, Game.player.isPinned(armyDivision.key), armyDivision.key, pinH)
/*     */             {
/*     */               public int getImageID() {
/* 294 */                 return Images.center;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 299 */                 Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, this.armyKey);
/*     */                 
/* 301 */                 if (nArmyPos != null) {
/* 302 */                   Game.mapCoords.centerToProvinceID(nArmyPos.iProvinceID);
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 308 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 309 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 311 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CenterToProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 312 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.center, CFG.PADDING, 0));
/* 313 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 314 */                 nData.clear();
/*     */                 
/* 316 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 319 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       } 
/*     */       
/* 322 */       for (int m = 0; m < armyDivision.iArmyRegimentSize; m++) {
/* 323 */         int tUnits = ((ArmyRegiment)armyDivision.lArmyRegiment.get(m)).num;
/* 324 */         int numOfRegiments = 1;
/*     */         
/* 326 */         for (int o = m + 1; o < armyDivision.iArmyRegimentSize && 
/* 327 */           ((ArmyRegiment)armyDivision.lArmyRegiment.get(m)).uID == ((ArmyRegiment)armyDivision.lArmyRegiment.get(o)).uID && ((ArmyRegiment)armyDivision.lArmyRegiment
/* 328 */           .get(m)).aID == ((ArmyRegiment)armyDivision.lArmyRegiment.get(o)).aID; o++) {
/* 329 */           m++;
/* 330 */           numOfRegiments++;
/* 331 */           tUnits += ((ArmyRegiment)armyDivision.lArmyRegiment.get(m)).num;
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 338 */         menuElements.add(new ButtonArmyBattle("" + tUnits, numOfRegiments, armyDivision.civID, buttonX + extraX, buttonY, ((ArmyRegiment)armyDivision.lArmyRegiment.get(m)).uID, ((ArmyRegiment)armyDivision.lArmyRegiment.get(m)).aID, false)
/*     */             {
/*     */               public void actionElement() {
/* 341 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               }
/*     */             });
/*     */         
/* 345 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       } 
/*     */       
/* 348 */       buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 357 */       buttonX = paddingLeft;
/*     */ 
/*     */     
/*     */     }
/* 361 */     catch (Exception ex) {
/* 362 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 367 */     boxH = buttonY;
/*     */     
/* 369 */     buttonY += CFG.PADDING;
/*     */     
/* 371 */     menuElements.add(new Text_StaticBG_Battle(Game.lang.get("Enemies") + ": " + Game.lang.get("SecondLine"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover() {
/* 374 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 375 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 377 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 378 */             nElements.add(new MenuElement_HoverElement(nData));
/* 379 */             nData.clear();
/*     */             
/* 381 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 386 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 389 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 392 */     menuElements.add(new Text_StaticBG_Battle(Game.lang.get("Enemies") + ": " + Game.lang.get("FirstLine"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover() {
/* 395 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 396 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 398 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 399 */             nElements.add(new MenuElement_HoverElement(nData));
/* 400 */             nData.clear();
/*     */             
/* 402 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 407 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 410 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 442 */     buttonY += CFG.PADDING;
/*     */     
/* 444 */     int startBattleWidth = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2 - maxWidth / 2;
/*     */     int k;
/* 446 */     for (k = 0; k < firstLine.size(); k++) {
/* 447 */       if (firstLine.get(k) == null) {
/* 448 */         if (k >= startBattleWidth && k < startBattleWidth + maxWidth) {
/* 449 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 452 */                   oSB.setColor(Game.getCiv(InGame_Battlefield.armyDivision.civID).getRGB(0.25F));
/* 453 */                   Images.pix.draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 454 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 456 */                   oSB.setColor(new Color(0.0F, 0.0F, 0.0F, getIsHovered() ? 0.4F : 0.25F));
/* 457 */                   ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 458 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 460 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public float getImageAlpha(boolean isActive) {
/* 465 */                   return (getIsHovered() || isActive) ? 0.8F : 0.4F;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 470 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 475 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 476 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 478 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoUnits"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 479 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 480 */                   nData.clear();
/*     */                   
/* 482 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 487 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void actionElement() {
/* 490 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 495 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 496 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 498 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NotAvailable"), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 499 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 500 */                   nData.clear();
/*     */                   
/* 502 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 503 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 504 */                   nData.clear();
/*     */                   
/* 506 */                   nData.add(new MenuElement_HoverElement_Type_Flag(InGame_Battlefield.armyDivision.civID, 0, CFG.PADDING));
/* 507 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Battlefield.armyDivision.civID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 508 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 509 */                   nData.clear();
/*     */                   
/* 511 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 512 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(InGame_Battlefield.armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 513 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 514 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 515 */                   nData.clear();
/*     */                   
/* 517 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 518 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 519 */                   nData.clear();
/*     */                   
/* 521 */                   nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DeploymentPhase2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 522 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 523 */                   nData.clear();
/*     */                   
/* 525 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 532 */         menuElements.add(new ButtonBattleRegiment(armyDivision.civID, InGame_Battle.getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)firstLine.get(k)).aR.uID)).Line), buttonX, buttonY, k, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 533 */               .get(((BattleRegiment)firstLine.get(k)).aR.uID)).get(((BattleRegiment)firstLine.get(k)).aR.aID)).AttackRange, false, true)
/*     */             {
/*     */               public void actionElement() {
/* 536 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 541 */                 this.menuElementHover = InGame_Battlefield.this.getHover(InGame_Battlefield.firstLine.get(this.id));
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 546 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     } 
/* 548 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 549 */     buttonX = paddingLeft;
/*     */     
/* 551 */     for (k = 0; k < secondLineReg.size(); k++) {
/* 552 */       if (secondLineReg.get(k) == null) {
/* 553 */         if (k >= startBattleWidth && k < startBattleWidth + maxWidth) {
/* 554 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 557 */                   oSB.setColor(Game.getCiv(InGame_Battlefield.armyDivision.civID).getRGB(0.25F));
/* 558 */                   Images.pix.draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 559 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 561 */                   oSB.setColor(new Color(0.0F, 0.0F, 0.0F, getIsHovered() ? 0.4F : 0.25F));
/* 562 */                   ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 563 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 565 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public float getImageAlpha(boolean isActive) {
/* 570 */                   return (getIsHovered() || isActive) ? 0.8F : 0.4F;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 575 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 580 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 581 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 583 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoUnits"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 584 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 585 */                   nData.clear();
/*     */                   
/* 587 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 592 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void actionElement() {
/* 595 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 600 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 601 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 603 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NotAvailable"), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 604 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 605 */                   nData.clear();
/*     */                   
/* 607 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 608 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 609 */                   nData.clear();
/*     */                   
/* 611 */                   nData.add(new MenuElement_HoverElement_Type_Flag(InGame_Battlefield.armyDivision.civID, 0, CFG.PADDING));
/* 612 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Battlefield.armyDivision.civID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 613 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 614 */                   nData.clear();
/*     */                   
/* 616 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 617 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(InGame_Battlefield.armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 618 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 619 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 620 */                   nData.clear();
/*     */                   
/* 622 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 623 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 624 */                   nData.clear();
/*     */                   
/* 626 */                   nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DeploymentPhase2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 627 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 628 */                   nData.clear();
/*     */                   
/* 630 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } else {
/*     */         
/* 636 */         menuElements.add(new ButtonBattleRegiment(armyDivision.civID, InGame_Battle.getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)secondLineReg.get(k)).aR.uID)).Line), buttonX, buttonY, k, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 637 */               .get(((BattleRegiment)secondLineReg.get(k)).aR.uID)).get(((BattleRegiment)secondLineReg.get(k)).aR.aID)).AttackRange, true, true)
/*     */             {
/*     */               public void actionElement() {
/* 640 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 645 */                 this.menuElementHover = InGame_Battlefield.this.getHover(InGame_Battlefield.secondLineReg.get(this.id));
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 650 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     } 
/* 652 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 653 */     buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 659 */     tempLine0.clear();
/* 660 */     tempLine1.clear();
/* 661 */     tempLine2.clear();
/*     */     
/* 663 */     buttonY = 0;
/*     */     int iSize;
/* 665 */     for (k = 0, iSize = menuElements.size(); k < iSize; k++) {
/* 666 */       if (buttonY < ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING * 2) {
/* 667 */         buttonY = ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING * 3;
/*     */       }
/*     */     } 
/*     */     
/* 671 */     menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/* 672 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight))
/*     */         {
/*     */           public void actionElement() {
/* 675 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 678 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(true);
/*     */     
/* 680 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 685 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 687 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.85F));
/* 688 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 689 */     oSB.setColor(Color.WHITE);
/*     */     
/* 691 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 692 */     oSB.setColor(Color.WHITE);
/* 693 */     ImageManager.getImage(Images.battleOver).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.battleOver).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.battleOver).getHeight() / 2 + iTranslateY);
/*     */     
/* 695 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.7F));
/* 696 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), boxH, 1.0F);
/* 697 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.7F));
/* 698 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), boxH, false, true);
/* 699 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + boxH - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/* 700 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 703 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 704 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2, CFG.PADDING, false, true);
/* 705 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/* 706 */     oSB.setColor(Color.WHITE);
/*     */     
/* 708 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 709 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public MenuElement_Hover getHover(BattleRegiment battleRegiment) {
/* 713 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 714 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 716 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(battleRegiment.c, RomanNumber.getRoman(battleRegiment.rn) + "" + Game.lang.get("Regiment")));
/* 717 */     nElements.add(new MenuElement_HoverElement(nData));
/* 718 */     nData.clear();
/*     */     
/* 720 */     nData.add(new MenuElement_HoverElement_Type_Army("" + battleRegiment.aR.num, battleRegiment.aR.uID, battleRegiment.aR.aID, battleRegiment.c));
/* 721 */     nElements.add(new MenuElement_HoverElement(nData));
/* 722 */     nData.clear();
/*     */     
/* 724 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 725 */     nElements.add(new MenuElement_HoverElement(nData));
/* 726 */     nData.clear();
/*     */     
/* 728 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AttackRange") + ": ", CFG.FONT_REGULAR_SMALL));
/* 729 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(battleRegiment.aR.uID)).get(battleRegiment.aR.aID)).AttackRange, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 730 */     nElements.add(new MenuElement_HoverElement(nData));
/* 731 */     nData.clear();
/*     */     
/* 733 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeAbility") + ": ", CFG.FONT_REGULAR_SMALL));
/* 734 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(battleRegiment.aR.uID)).get(battleRegiment.aR.aID)).SiegeProgress, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 735 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 736 */     nElements.add(new MenuElement_HoverElement(nData));
/* 737 */     nData.clear();
/*     */     
/* 739 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_Battlefield.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */