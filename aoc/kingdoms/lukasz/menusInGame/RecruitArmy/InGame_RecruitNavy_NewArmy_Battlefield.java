/*     */ package aoc.kingdoms.lukasz.menusInGame.RecruitArmy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.RomanNumber;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Battle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_RecruitNavy_NewArmy_Battlefield
/*     */   extends Menu
/*     */ {
/*  49 */   public static ArmyDivision armyDivision = new ArmyDivision();
/*     */   
/*  51 */   public static List<BattleRegiment> firstLine = new ArrayList<>();
/*  52 */   public static List<BattleRegiment> secondLineReg = new ArrayList<>();
/*     */   
/*     */   public static int boxH;
/*     */   
/*     */   public static boolean autoVisible = true;
/*     */   
/*     */   public InGame_RecruitNavy_NewArmy_Battlefield() { NavalArmyManager.ensureLoaded();
/*  59 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  61 */     rebuildMenuArmy();
/*     */     
/*  63 */     firstLine.clear();
/*  64 */     secondLineReg.clear();
/*     */     
/*  66 */     int menuWidth = (ImageManager.getImage(Images.battleArmy0).getWidth() + 2) * GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + CFG.PADDING * 4;
/*  67 */     int menuHeight = (ImageManager.getImage(Images.battleArmy0).getHeight() + 2) * 2 + CFG.PADDING * 4;
/*     */     
/*  69 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2() + ImageManager.getImage(Images.insideTop).getWidth() + CFG.PADDING * 2;
/*  70 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  72 */     int paddingLeft = CFG.PADDING * 2;
/*  73 */     int buttonYPadding = CFG.PADDING;
/*     */     
/*  75 */     int buttonX = paddingLeft;
/*  76 */     int buttonY = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     for (int i = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i++) {
/*  83 */       firstLine.add(null);
/*  84 */       secondLineReg.add(null);
/*     */     } 
/*     */     
/*  87 */     List<BattleRegiment> tempLine0 = new ArrayList<>();
/*  88 */     List<BattleRegiment> tempLine1 = new ArrayList<>();
/*  89 */     List<BattleRegiment> tempLine2 = new ArrayList<>();
/*     */     
/*  91 */     for (int j = 0; j < armyDivision.iArmyRegimentSize; j++) {
/*  92 */       switch (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(j)).uID)).Line) {
/*     */         case 0:
/*  94 */           tempLine0.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(j), armyDivision.key));
/*     */           break;
/*     */         case 1:
/*  97 */           tempLine1.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(j), armyDivision.key));
/*     */           break;
/*     */         default:
/* 100 */           tempLine2.add(new BattleRegiment(armyDivision.civID, armyDivision.lArmyRegiment.get(j), armyDivision.key));
/*     */           break;
/*     */       } 
/*     */     
/*     */     } 
/* 105 */     int maxWidth = BattleManager.getBattleWidth(armyDivision.civID);
/*     */     
/* 107 */     List<ArmyDivision> sideArmyList = new ArrayList<>();
/* 108 */     sideArmyList.add(armyDivision);
/* 109 */     int sideArmyMin = Battle.getArmyInFirstLine(sideArmyList);
/* 110 */     sideArmyList.clear();
/*     */     
/* 112 */     int firstAdded = 0;
/* 113 */     int sideArmyWidth = Math.min(maxWidth - (int)(maxWidth * GameValues.battle.BATTLE_SIDES_RATIO), sideArmyMin);
/*     */     
/* 115 */     while (firstAdded < maxWidth && (tempLine0.size() > 0 || tempLine1.size() > 0)) {
/* 116 */       boolean sideArmy = (firstAdded >= sideArmyWidth);
/*     */       
/* 118 */       if (!sideArmy && tempLine0.size() > 0) {
/* 119 */         firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine0.get(0));
/* 120 */         tempLine0.remove(0); continue;
/*     */       } 
/* 122 */       if (tempLine1.size() > 0) {
/* 123 */         firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine1.get(0));
/* 124 */         tempLine1.remove(0); continue;
/*     */       } 
/* 126 */       if (tempLine0.size() > 0) {
/* 127 */         firstLine.set(BattleManager.FILL_ORDER[firstAdded++], tempLine0.get(0));
/* 128 */         tempLine0.remove(0);
/*     */       } 
/*     */     } 
/*     */     
/* 132 */     int secondAdded = 0;
/*     */     
/* 134 */     while (secondAdded < maxWidth && tempLine2.size() > 0) {
/* 135 */       if (tempLine2.size() > 0) {
/* 136 */         if (firstLine.get(BattleManager.FILL_ORDER[secondAdded]) == null) {
/* 137 */           firstLine.set(BattleManager.FILL_ORDER[secondAdded], tempLine2.get(0));
/*     */         } else {
/*     */           
/* 140 */           secondLineReg.set(BattleManager.FILL_ORDER[secondAdded++], tempLine2.get(0));
/*     */         } 
/*     */         
/* 143 */         tempLine2.remove(0);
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
/* 157 */     int maxIconW = ImageManager.getImage(Images.battleWidth).getWidth();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("ArmyDeployment"), CFG.BUTTON_WIDTH / 4, 0, buttonY, menuWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "" + Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH)
/*     */         {
/*     */           public void buildElementHover() {
/* 167 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 168 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 170 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID, Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH));
/* 171 */             nElements.add(new MenuElement_HoverElement(nData));
/* 172 */             nData.clear();
/*     */             
/* 174 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleWidthRefersToTheNumberOfUnitsThatCanBeDeployedInAFormationOnTheBattlefield"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 175 */             nElements.add(new MenuElement_HoverElement(nData));
/* 176 */             nData.clear();
/*     */             
/* 178 */             nData.add(new MenuElement_HoverElement_Type_Empty());
/* 179 */             nElements.add(new MenuElement_HoverElement(nData));
/* 180 */             nData.clear();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */             
/* 186 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 191 */             InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */           }
/*     */         });
/* 194 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 196 */     buttonY += CFG.PADDING;
/*     */     
/* 198 */     menuElements.add(new Text_StaticBG_Battle(Game.lang.get("Enemies") + ": " + Game.lang.get("SecondLine"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover() {
/* 201 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 202 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 204 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 205 */             nElements.add(new MenuElement_HoverElement(nData));
/* 206 */             nData.clear();
/*     */             
/* 208 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ArmyComposition0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 209 */             nElements.add(new MenuElement_HoverElement(nData));
/* 210 */             nData.clear();
/*     */             
/* 212 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 213 */             nElements.add(new MenuElement_HoverElement(nData));
/* 214 */             nData.clear();
/*     */             
/* 216 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 217 */             nElements.add(new MenuElement_HoverElement(nData));
/* 218 */             nData.clear();
/*     */             
/* 220 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 221 */             nElements.add(new MenuElement_HoverElement(nData));
/* 222 */             nData.clear();
/*     */             
/* 224 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 225 */             nElements.add(new MenuElement_HoverElement(nData));
/* 226 */             nData.clear();
/*     */             
/* 228 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 229 */             nElements.add(new MenuElement_HoverElement(nData));
/* 230 */             nData.clear();
/*     */             
/* 232 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine3"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 233 */             nElements.add(new MenuElement_HoverElement(nData));
/* 234 */             nData.clear();
/*     */             
/* 236 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 241 */             InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */           }
/*     */         });
/* 244 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 247 */     menuElements.add(new Text_StaticBG_Battle(Game.lang.get("Enemies") + ": " + Game.lang.get("FirstLine"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover() {
/* 250 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 251 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 253 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Close"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 254 */             nElements.add(new MenuElement_HoverElement(nData));
/* 255 */             nData.clear();
/*     */             
/* 257 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ArmyComposition0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 258 */             nElements.add(new MenuElement_HoverElement(nData));
/* 259 */             nData.clear();
/*     */             
/* 261 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 262 */             nElements.add(new MenuElement_HoverElement(nData));
/* 263 */             nData.clear();
/*     */             
/* 265 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 266 */             nElements.add(new MenuElement_HoverElement(nData));
/* 267 */             nData.clear();
/*     */             
/* 269 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 270 */             nElements.add(new MenuElement_HoverElement(nData));
/* 271 */             nData.clear();
/*     */             
/* 273 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 274 */             nElements.add(new MenuElement_HoverElement(nData));
/* 275 */             nData.clear();
/*     */             
/* 277 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 278 */             nElements.add(new MenuElement_HoverElement(nData));
/* 279 */             nData.clear();
/*     */             
/* 281 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine3"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 282 */             nElements.add(new MenuElement_HoverElement(nData));
/* 283 */             nData.clear();
/*     */             
/* 285 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 290 */             InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */           }
/*     */         });
/* 293 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 295 */     int startBattleWidth = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2 - maxWidth / 2;
/*     */     int k;
/* 297 */     for (k = 0; k < firstLine.size(); k++) {
/* 298 */       if (firstLine.get(k) == null) {
/* 299 */         if (k >= startBattleWidth && k < startBattleWidth + maxWidth) {
/* 300 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 303 */                   oSB.setColor(Game.getCiv(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID).getRGB(0.25F));
/* 304 */                   Images.pix.draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 305 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 307 */                   oSB.setColor(new Color(0.0F, 0.0F, 0.0F, getIsHovered() ? 0.4F : 0.25F));
/* 308 */                   ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 309 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 311 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public float getImageAlpha(boolean isActive) {
/* 316 */                   return (getIsHovered() || isActive) ? 0.8F : 0.4F;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 321 */                   InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 326 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 327 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 329 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoUnits"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 330 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 331 */                   nData.clear();
/*     */                   
/* 333 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 338 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void actionElement() {
/* 341 */                   InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 346 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 347 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 349 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NotAvailable"), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 350 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 351 */                   nData.clear();
/*     */                   
/* 353 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 354 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 355 */                   nData.clear();
/*     */                   
/* 357 */                   nData.add(new MenuElement_HoverElement_Type_Flag(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID, 0, CFG.PADDING));
/* 358 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 359 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 360 */                   nData.clear();
/*     */                   
/* 362 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 363 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 364 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 365 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 366 */                   nData.clear();
/*     */                   
/* 368 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 369 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 370 */                   nData.clear();
/*     */                   
/* 372 */                   nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DeploymentPhase2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 373 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 374 */                   nData.clear();
/*     */                   
/* 376 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 383 */         menuElements.add(new ButtonBattleRegiment(armyDivision.civID, InGame_Battle.getImageRegimentID(((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(((BattleRegiment)firstLine.get(k)).aR.uID)).Line), buttonX, buttonY, k, 0, ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy
/* 384 */               .get(((BattleRegiment)firstLine.get(k)).aR.uID)).get(((BattleRegiment)firstLine.get(k)).aR.aID)).AttackRange, false, true)
/*     */             {
/*     */               public void actionElement() {
/* 387 */                 InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 392 */                 this.menuElementHover = InGame_RecruitNavy_NewArmy_Battlefield.this.getHover(InGame_RecruitNavy_NewArmy_Battlefield.firstLine.get(this.id));
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 397 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     } 
/* 399 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 400 */     buttonX = paddingLeft;
/*     */     
/* 402 */     for (k = 0; k < secondLineReg.size(); k++) {
/* 403 */       if (secondLineReg.get(k) == null) {
/* 404 */         if (k >= startBattleWidth && k < startBattleWidth + maxWidth) {
/* 405 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 408 */                   oSB.setColor(Game.getCiv(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID).getRGB(0.25F));
/* 409 */                   Images.pix.draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 410 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 412 */                   oSB.setColor(new Color(0.0F, 0.0F, 0.0F, getIsHovered() ? 0.4F : 0.25F));
/* 413 */                   ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/* 414 */                   oSB.setColor(Color.WHITE);
/*     */                   
/* 416 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public float getImageAlpha(boolean isActive) {
/* 421 */                   return (getIsHovered() || isActive) ? 0.8F : 0.4F;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 426 */                   InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 431 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 432 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 434 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoUnits"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 435 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 436 */                   nData.clear();
/*     */                   
/* 438 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 443 */           menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */               {
/*     */                 public void actionElement() {
/* 446 */                   InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 451 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 452 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 454 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NotAvailable"), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 455 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 456 */                   nData.clear();
/*     */                   
/* 458 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 459 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 460 */                   nData.clear();
/*     */                   
/* 462 */                   nData.add(new MenuElement_HoverElement_Type_Flag(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID, 0, CFG.PADDING));
/* 463 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 464 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 465 */                   nData.clear();
/*     */                   
/* 467 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 468 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(InGame_RecruitNavy_NewArmy_Battlefield.armyDivision.civID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 469 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 470 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 471 */                   nData.clear();
/*     */                   
/* 473 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 474 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 475 */                   nData.clear();
/*     */                   
/* 477 */                   nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DeploymentPhase2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 478 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 479 */                   nData.clear();
/*     */                   
/* 481 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } else {
/*     */         
/* 487 */         menuElements.add(new ButtonBattleRegiment(armyDivision.civID, InGame_Battle.getImageRegimentID(((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(((BattleRegiment)secondLineReg.get(k)).aR.uID)).Line), buttonX, buttonY, k, 0, ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy
/* 488 */               .get(((BattleRegiment)secondLineReg.get(k)).aR.uID)).get(((BattleRegiment)secondLineReg.get(k)).aR.aID)).AttackRange, true, true)
/*     */             {
/*     */               public void actionElement() {
/* 491 */                 InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 496 */                 this.menuElementHover = InGame_RecruitNavy_NewArmy_Battlefield.this.getHover(InGame_RecruitNavy_NewArmy_Battlefield.secondLineReg.get(this.id));
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/* 501 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     } 
/* 503 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 504 */     buttonX = paddingLeft;
/*     */     
/* 506 */     tempLine0.clear();
/* 507 */     tempLine1.clear();
/* 508 */     tempLine2.clear();
/*     */     
/* 510 */     buttonY = 0;
/*     */     int iSize;
/* 512 */     for (k = 0, iSize = menuElements.size(); k < iSize; k++) {
/* 513 */       if (buttonY < ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING * 2) {
/* 514 */         buttonY = ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING * 3;
/*     */       }
/*     */     } 
/*     */     
/* 518 */     menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/* 519 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight))
/*     */         {
/*     */           public void actionElement() {
/* 522 */             InGame_RecruitNavy_NewArmy_Battlefield.hideMenu();
/*     */           }
/*     */         });
/* 525 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setClickable(true);
/*     */     
/* 527 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, autoVisible);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 532 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 534 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.85F));
/* 535 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 536 */     oSB.setColor(Color.WHITE);
/*     */     
/* 538 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 539 */     oSB.setColor(Color.WHITE);
/* 540 */     ImageManager.getImage(Images.battleOver).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.battleOver).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.battleOver).getHeight() / 2 + iTranslateY);
/*     */     
/* 542 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.7F));
/* 543 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), boxH, 1.0F);
/* 544 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.7F));
/* 545 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), boxH, false, true);
/* 546 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + boxH - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/* 547 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 550 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 551 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2, CFG.PADDING, false, true);
/* 552 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/* 553 */     oSB.setColor(Color.WHITE);
/*     */     
/* 555 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 556 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public MenuElement_Hover getHover(BattleRegiment battleRegiment) {
/* 560 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 561 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 563 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(battleRegiment.c, RomanNumber.getRoman(battleRegiment.rn) + "" + Game.lang.get("Regiment")));
/* 564 */     nElements.add(new MenuElement_HoverElement(nData));
/* 565 */     nData.clear();
/*     */     
/* 567 */     nData.add(new MenuElement_HoverElement_Type_Army("" + battleRegiment.aR.num, battleRegiment.aR.uID, battleRegiment.aR.aID, battleRegiment.c));
/* 568 */     nElements.add(new MenuElement_HoverElement(nData));
/* 569 */     nData.clear();
/*     */     
/* 571 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 572 */     nElements.add(new MenuElement_HoverElement(nData));
/* 573 */     nData.clear();
/*     */     
/* 575 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AttackRange") + ": ", CFG.FONT_REGULAR_SMALL));
/* 576 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(battleRegiment.aR.uID)).get(battleRegiment.aR.aID)).AttackRange, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 577 */     nElements.add(new MenuElement_HoverElement(nData));
/* 578 */     nData.clear();
/*     */     
/* 580 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeAbility") + ": ", CFG.FONT_REGULAR_SMALL));
/* 581 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(battleRegiment.aR.uID)).get(battleRegiment.aR.aID)).SiegeProgress, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 582 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 583 */     nElements.add(new MenuElement_HoverElement(nData));
/* 584 */     nData.clear();
/*     */     
/* 586 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static void rebuildMenuArmy() {
/* 590 */     armyDivision = new ArmyDivision();
/* 591 */     armyDivision.civID = Game.player.iCivID;
/* 592 */     armyDivision.provinceID = (InGame_RecruitNavy_NewArmy.iProvinceID >= 0) ? InGame_RecruitNavy_NewArmy.iProvinceID : Game.getCiv(Game.player.iCivID).getCapitalProvinceID();
/* 593 */     armyDivision.iArmyOfProvinceID = armyDivision.provinceID;
/* 594 */     armyDivision.key = CFG.extraRandomTag();
/* 595 */     armyDivision.lArmyRegiment.clear();
/* 596 */     for (int i = 0, iSize = InGame_RecruitNavy_NewArmy.createNewArmy.size(); i < iSize; i++) {
/* 597 */       InGame_RecruitNavy_NewArmy.CreateNewArmy regiment = (InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i);
/* 598 */       for (int j = 0; j < regiment.numOfRegiments; j++) {
/* 599 */         armyDivision.lArmyRegiment.add(new ArmyRegiment(regiment.iUnitID, regiment.iArmyID));
/*     */       }
/*     */     }
/* 602 */     armyDivision.iArmyRegimentSize = armyDivision.lArmyRegiment.size();
/*     */   }
/*     */   
/*     */   public static void rebuildMenuIfVisible() {
/* 594 */     if (autoVisible) {
/* 595 */       aoc.kingdoms.lukasz.league.navy.LeagueNavyRecruitBridge.rebuildNewArmyBattlefield();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void hideShowMenu() {
/* 600 */     autoVisible = !autoVisible;
/*     */     
/* 602 */     if (autoVisible) {
/* 603 */       aoc.kingdoms.lukasz.league.navy.LeagueNavyRecruitBridge.rebuildNewArmyBattlefield();
/*     */     } else {
/*     */       
/* 606 */       Game.menuManager.setVisibleInGame_RecruitArmy_Battlefield(autoVisible);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void hideMenu() {
/* 611 */     autoVisible = false;
/* 612 */     Game.menuManager.setVisibleInGame_RecruitArmy_Battlefield(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\RecruitArmy\InGame_RecruitNavy_NewArmy_Battlefield.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
