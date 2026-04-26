/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Style_NewArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonUnit_02;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDiplomacy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenarioArmies_List
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioArmies_List() {
/*  34 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  36 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  37 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  39 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  41 */     int menuX = CFG.PADDING * 2;
/*  42 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  44 */     int buttonYPadding = CFG.PADDING * 2;
/*  45 */     int buttonY = CFG.PADDING;
/*  46 */     int buttonX = paddingLeft;
/*     */     
/*  48 */     int textTitleH = Math.max(ImageManager.getImage(Images.battleArmy0).getHeight() * 2 + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*     */     
/*  50 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  51 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3.0F);
/*     */ 
/*     */     
/*  54 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  56 */     menuElements.add(new Text_StaticBG(Game.lang.get("Clear"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void actionElement() {
/*  59 */             Game.getProvince(Game.iActiveProvince).clearArmies_ScenarioEditor();
/*     */             
/*  61 */             if (ScenarioDiplomacy.goBackTo == View.IN_GAME && 
/*  62 */               Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  63 */               Game.gameThread.addCivUpdateArmyMaintenance(Game.getProvince(Game.iActiveProvince).getCivID());
/*  64 */               Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/*  69 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  72 */     menuElements.add(InGame_RecruitArmy.getTitleFirstLine(buttonY, menuWidth, textTitleH));
/*  73 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/*  76 */     int tempAdded = 0;
/*     */     
/*  78 */     int nCivID = 0;
/*     */     
/*  80 */     if (Game.iActiveProvince >= 0) {
/*  81 */       nCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*     */     int i;
/*  84 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/*  85 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/*  86 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(i)).Line == 0 && 
/*  87 */           Game.getCiv(nCivID).isUnitBest(i, j)) {
/*  88 */           tempAdded++;
/*     */           
/*  90 */           menuElements.add(new ButtonUnit_02(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  93 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                   
/*     */                   try {
/*  96 */                     int tNum = 0;
/*     */                     
/*  98 */                     if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/*  99 */                       for (int i = (Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize - 1; i >= 0; i--) {
/* 100 */                         if (((ArmyRegiment)(Game.getProvince(Game.iActiveProvince).getArmy(0)).lArmyRegiment.get(i)).uID == getValue1() && ((ArmyRegiment)(Game.getProvince(Game.iActiveProvince).getArmy(0)).lArmyRegiment.get(i)).aID == getValue2()) {
/* 101 */                           tNum++;
/*     */                         }
/*     */                       } 
/*     */                     }
/*     */                     
/* 106 */                     if (tNum > 0) {
/* 107 */                       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "" + tNum);
/* 108 */                       int tTextWidth = (int)Renderer.glyphLayout.width;
/*     */                       
/* 110 */                       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 111 */                       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, tTextWidth + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 112 */                       oSB.setColor(Color.WHITE);
/* 113 */                       Renderer.drawText(oSB, CFG.FONT_BOLD, "" + tNum, 
/* 114 */                           getPosX() + CFG.PADDING * 3 + iTranslateX, 
/* 115 */                           getPosY() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */                     } 
/* 117 */                   } catch (Exception ex) {
/* 118 */                     CFG.exceptionStack(ex);
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElement() {
/* 123 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 124 */                     for (int i = 0; i < 5; i++) {
/* 125 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 126 */                         List<ArmyRegiment> nArmies = new ArrayList<>();
/* 127 */                         nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 128 */                         Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                       } else {
/*     */                         
/* 131 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                       }
/*     */                     
/*     */                     } 
/* 135 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 136 */                     List<ArmyRegiment> nArmies = new ArrayList<>();
/* 137 */                     nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 138 */                     Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                   } else {
/*     */                     
/* 141 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                   } 
/*     */ 
/*     */                   
/* 145 */                   if (ScenarioDiplomacy.goBackTo == View.IN_GAME && 
/* 146 */                     Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 147 */                     Game.gameThread.addCivUpdateArmyMaintenance(Game.getProvince(Game.iActiveProvince).getCivID());
/* 148 */                     Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElementPPM() {
/* 153 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 154 */                     for (int i = 0; i < 5; i++) {
/* 155 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 156 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                         
/* 158 */                         if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 159 */                           Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                         }
/*     */                       }
/*     */                     
/*     */                     } 
/* 164 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 165 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                     
/* 167 */                     if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 168 */                       Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                     }
/*     */                   } 
/*     */ 
/*     */                   
/* 173 */                   if (ScenarioDiplomacy.goBackTo == View.IN_GAME && 
/* 174 */                     Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 175 */                     Game.gameThread.addCivUpdateArmyMaintenance(Game.getProvince(Game.iActiveProvince).getCivID());
/* 176 */                     Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */                   } 
/*     */                 }
/*     */               });
/*     */ 
/*     */           
/* 182 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, true, "+", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY, CFG.BUTTON_HEIGHT - CFG.PADDING, (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 184 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 185 */                     for (int i = 0; i < 5; i++) {
/* 186 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 187 */                         List<ArmyRegiment> nArmies = new ArrayList<>();
/* 188 */                         nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 189 */                         Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                       } else {
/*     */                         
/* 192 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                       }
/*     */                     
/*     */                     } 
/* 196 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 197 */                     List<ArmyRegiment> nArmies = new ArrayList<>();
/* 198 */                     nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 199 */                     Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                   } else {
/*     */                     
/* 202 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                   } 
/*     */ 
/*     */                   
/* 206 */                   if (ScenarioDiplomacy.goBackTo == View.IN_GAME && 
/* 207 */                     Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 208 */                     Game.gameThread.addCivUpdateArmyMaintenance(Game.getProvince(Game.iActiveProvince).getCivID());
/* 209 */                     Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */                   } 
/*     */                 }
/*     */               });
/* 213 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, false, "-", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY + (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT - CFG.PADDING, (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 215 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 216 */                     for (int i = 0; i < 5; i++) {
/* 217 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 218 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                         
/* 220 */                         if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 221 */                           Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                         }
/*     */                       }
/*     */                     
/*     */                     } 
/* 226 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 227 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                     
/* 229 */                     if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 230 */                       Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                     }
/*     */                   } 
/*     */ 
/*     */                   
/* 235 */                   if (ScenarioDiplomacy.goBackTo == View.IN_GAME && 
/* 236 */                     Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 237 */                     Game.gameThread.addCivUpdateArmyMaintenance(Game.getProvince(Game.iActiveProvince).getCivID());
/* 238 */                     Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */                   } 
/*     */                 }
/*     */               });
/*     */           
/* 243 */           buttonY += ImageManager.getImage(Images.unitsFrame).getHeight() + buttonYPadding;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 249 */     if (tempAdded == 0) {
/* 250 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 251 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/* 253 */     tempAdded = 0;
/*     */ 
/*     */     
/* 256 */     menuElements.add(InGame_RecruitArmy.getTitleFirstLineSide(buttonY, menuWidth, textTitleH));
/* 257 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 259 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/* 260 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 261 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(i)).Line == 1 && 
/* 262 */           Game.getCiv(nCivID).isUnitBest(i, j)) {
/* 263 */           tempAdded++;
/*     */           
/* 265 */           menuElements.add(new ButtonUnit_02(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 268 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                   
/*     */                   try {
/* 271 */                     int tNum = 0;
/*     */                     
/* 273 */                     if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 274 */                       for (int i = (Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize - 1; i >= 0; i--) {
/* 275 */                         if (((ArmyRegiment)(Game.getProvince(Game.iActiveProvince).getArmy(0)).lArmyRegiment.get(i)).uID == getValue1() && ((ArmyRegiment)(Game.getProvince(Game.iActiveProvince).getArmy(0)).lArmyRegiment.get(i)).aID == getValue2()) {
/* 276 */                           tNum++;
/*     */                         }
/*     */                       } 
/*     */                     }
/*     */                     
/* 281 */                     if (tNum > 0) {
/* 282 */                       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "" + tNum);
/* 283 */                       int tTextWidth = (int)Renderer.glyphLayout.width;
/*     */                       
/* 285 */                       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 286 */                       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, tTextWidth + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 287 */                       oSB.setColor(Color.WHITE);
/* 288 */                       Renderer.drawText(oSB, CFG.FONT_BOLD, "" + tNum, 
/* 289 */                           getPosX() + CFG.PADDING * 3 + iTranslateX, 
/* 290 */                           getPosY() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */                     } 
/* 292 */                   } catch (Exception ex) {
/* 293 */                     CFG.exceptionStack(ex);
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElement() {
/* 298 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 299 */                     for (int i = 0; i < 5; i++) {
/* 300 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 301 */                         List<ArmyRegiment> nArmies = new ArrayList<>();
/* 302 */                         nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 303 */                         Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                       } else {
/*     */                         
/* 306 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                       }
/*     */                     
/*     */                     } 
/* 310 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 311 */                     List<ArmyRegiment> nArmies = new ArrayList<>();
/* 312 */                     nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 313 */                     Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                   } else {
/*     */                     
/* 316 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElementPPM() {
/* 321 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 322 */                     for (int i = 0; i < 5; i++) {
/* 323 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 324 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                         
/* 326 */                         if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 327 */                           Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                         }
/*     */                       }
/*     */                     
/*     */                     } 
/* 332 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 333 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                     
/* 335 */                     if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 336 */                       Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               });
/*     */ 
/*     */           
/* 343 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, true, "+", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY, CFG.BUTTON_HEIGHT - CFG.PADDING, (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 345 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 346 */                     for (int i = 0; i < 5; i++) {
/* 347 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 348 */                         List<ArmyRegiment> nArmies = new ArrayList<>();
/* 349 */                         nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 350 */                         Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                       } else {
/*     */                         
/* 353 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                       }
/*     */                     
/*     */                     } 
/* 357 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 358 */                     List<ArmyRegiment> nArmies = new ArrayList<>();
/* 359 */                     nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 360 */                     Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                   } else {
/*     */                     
/* 363 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                   } 
/*     */                 }
/*     */               });
/* 367 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, false, "-", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY + (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT - CFG.PADDING, (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 369 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 370 */                     for (int i = 0; i < 5; i++) {
/* 371 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 372 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                         
/* 374 */                         if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 375 */                           Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                         }
/*     */                       }
/*     */                     
/*     */                     } 
/* 380 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 381 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                     
/* 383 */                     if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 384 */                       Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               });
/*     */           
/* 390 */           buttonY += ImageManager.getImage(Images.unitsFrame).getHeight() + buttonYPadding;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 396 */     if (tempAdded == 0) {
/* 397 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 398 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/* 400 */     tempAdded = 0;
/*     */ 
/*     */     
/* 403 */     menuElements.add(InGame_RecruitArmy.getTitleSecondLine(buttonY, menuWidth, textTitleH));
/* 404 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 406 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/* 407 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 408 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(i)).Line > 1 && 
/* 409 */           Game.getCiv(nCivID).isUnitBest(i, j)) {
/* 410 */           tempAdded++;
/*     */           
/* 412 */           menuElements.add(new ButtonUnit_02(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 415 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */                   
/*     */                   try {
/* 418 */                     int tNum = 0;
/*     */                     
/* 420 */                     if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 421 */                       for (int i = (Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize - 1; i >= 0; i--) {
/* 422 */                         if (((ArmyRegiment)(Game.getProvince(Game.iActiveProvince).getArmy(0)).lArmyRegiment.get(i)).uID == getValue1() && ((ArmyRegiment)(Game.getProvince(Game.iActiveProvince).getArmy(0)).lArmyRegiment.get(i)).aID == getValue2()) {
/* 423 */                           tNum++;
/*     */                         }
/*     */                       } 
/*     */                     }
/*     */                     
/* 428 */                     if (tNum > 0) {
/* 429 */                       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "" + tNum);
/* 430 */                       int tTextWidth = (int)Renderer.glyphLayout.width;
/*     */                       
/* 432 */                       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 433 */                       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, tTextWidth + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 434 */                       oSB.setColor(Color.WHITE);
/* 435 */                       Renderer.drawText(oSB, CFG.FONT_BOLD, "" + tNum, 
/* 436 */                           getPosX() + CFG.PADDING * 3 + iTranslateX, 
/* 437 */                           getPosY() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */                     } 
/* 439 */                   } catch (Exception ex) {
/* 440 */                     CFG.exceptionStack(ex);
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElement() {
/* 445 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 446 */                     for (int i = 0; i < 5; i++) {
/* 447 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 448 */                         List<ArmyRegiment> nArmies = new ArrayList<>();
/* 449 */                         nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 450 */                         Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                       } else {
/*     */                         
/* 453 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                       }
/*     */                     
/*     */                     } 
/* 457 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 458 */                     List<ArmyRegiment> nArmies = new ArrayList<>();
/* 459 */                     nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 460 */                     Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                   } else {
/*     */                     
/* 463 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElementPPM() {
/* 468 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 469 */                     for (int i = 0; i < 5; i++) {
/* 470 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 471 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                         
/* 473 */                         if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 474 */                           Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                         }
/*     */                       }
/*     */                     
/*     */                     } 
/* 479 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 480 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                     
/* 482 */                     if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 483 */                       Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               });
/*     */ 
/*     */           
/* 490 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, true, "+", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY, CFG.BUTTON_HEIGHT - CFG.PADDING, (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 492 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 493 */                     for (int i = 0; i < 5; i++) {
/* 494 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 495 */                         List<ArmyRegiment> nArmies = new ArrayList<>();
/* 496 */                         nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 497 */                         Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                       } else {
/*     */                         
/* 500 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                       }
/*     */                     
/*     */                     } 
/* 504 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() == 0) {
/* 505 */                     List<ArmyRegiment> nArmies = new ArrayList<>();
/* 506 */                     nArmies.add(new ArmyRegiment(getValue1(), getValue2()));
/* 507 */                     Game.getProvince(Game.iActiveProvince).addArmy(new ArmyDivision(Game.getProvince(Game.iActiveProvince).getCivID(), Game.iActiveProvince, nArmies));
/*     */                   } else {
/*     */                     
/* 510 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).addRegiment(new ArmyRegiment(getValue1(), getValue2()));
/*     */                   } 
/*     */                 }
/*     */               });
/* 514 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, false, "-", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY + (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT - CFG.PADDING, (ImageManager.getImage(Images.unitsFrame).getHeight() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 516 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 517 */                     for (int i = 0; i < 5; i++) {
/* 518 */                       if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 519 */                         Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                         
/* 521 */                         if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 522 */                           Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                         }
/*     */                       }
/*     */                     
/*     */                     } 
/* 527 */                   } else if (Game.getProvince(Game.iActiveProvince).getArmySize() > 0) {
/* 528 */                     Game.getProvince(Game.iActiveProvince).getArmy(0).removeRegiment_ScenarioEditor(getValue1(), getValue2());
/*     */                     
/* 530 */                     if ((Game.getProvince(Game.iActiveProvince).getArmy(0)).iArmyRegimentSize == 0) {
/* 531 */                       Game.getProvince(Game.iActiveProvince).removeArmy(0);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               });
/*     */           
/* 537 */           buttonY += ImageManager.getImage(Images.unitsFrame).getHeight() + buttonYPadding;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 543 */     if (tempAdded == 0) {
/* 544 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 545 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/* 547 */     tempAdded = 0;
/*     */     
/* 549 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 551 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 553 */     initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title1Red), menuX, menuY, menuWidth, menuHeight, menuElements, true, true);
/*     */     
/* 555 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 560 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 561 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 562 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 564 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 569 */     super.updateLanguage();
/*     */     
/* 571 */     getTitle().setText((Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) ? Game.getProvince(Game.iActiveProvince).getProvinceName() : Game.lang.get("LandUnits"));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 576 */     return (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioArmies_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */