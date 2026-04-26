/*     */ package aoc.kingdoms.lukasz.menusInGame.RecruitArmy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextArmies;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RecruitSameType extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  44 */   public static long lTime = 0L;
/*     */   
/*  46 */   public static int firstLineElemID = 0;
/*  47 */   public static int flankLineElemID = 0;
/*  48 */   public static int supportLineElemID = 0;
/*     */   
/*     */   public InGame_RecruitSameType() {
/*  51 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  53 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  54 */     int titleHeight = ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  56 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  58 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  59 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  61 */     int buttonYPadding = CFG.PADDING * 2;
/*     */     
/*  63 */     int buttonY = CFG.PADDING;
/*  64 */     int buttonX = paddingLeft;
/*     */     
/*  66 */     int textTitleH = Math.max(ImageManager.getImage(Images.battleArmy0).getHeight() * 2 + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*     */     
/*  68 */     firstLineUnits = 0;
/*  69 */     flankLineUnits = 0;
/*  70 */     supportLineUnits = 0;
/*     */     
/*  72 */     firstLineElemID = 0;
/*  73 */     flankLineUnits = 0;
/*  74 */     supportLineUnits = 0;
/*     */     
/*  76 */     Game.ArmyPos tArmy = Game.findArmy(Game.player.iCivID, InGame_RecruitArmy.key);
/*     */     
/*  78 */     if (tArmy != null) {
/*  79 */       int tTitleY = buttonY;
/*  80 */       buttonY += CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*  81 */       int extraX = Images.boxTitleBORDERWIDTH;
/*     */ 
/*     */       
/*  84 */       if ((Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral == null) {
/*  85 */         menuElements.add(new ButtonArmyNoGeneral2_Armies(Game.lang.get("NoGeneral"), Game.player.iCivID, buttonX + extraX, buttonY, 
/*  86 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).key, (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).civID, tArmy.iProvinceID));
/*     */       } else {
/*     */         
/*  89 */         menuElements.add(new ButtonArmyGeneral2_Armies((Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.n, 
/*  90 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).civID, 
/*  91 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.getAttack(), 
/*  92 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.getDefense(), buttonX + extraX, buttonY, 
/*     */               
/*  94 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.g, 
/*  95 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.d, 
/*  96 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.m, 
/*  97 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.y, 
/*  98 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).key, (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).civID, tArmy.iProvinceID, 
/*  99 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.sI, 
/* 100 */               (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).armyGeneral.getCombatExperience()));
/*     */       } 
/* 102 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 104 */       for (int k = 0; k < (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).iArmyRegimentSize; ) {
/* 105 */         int tUnits = ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(k)).num;
/* 106 */         int numOfRegiments = 1;
/*     */         
/* 108 */         for (int o = k + 1; o < (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).iArmyRegimentSize && 
/* 109 */           ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(k)).uID == ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(o)).uID && 
/* 110 */           ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(k)).aID == ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(o)).aID; o++) {
/* 111 */           k++;
/* 112 */           numOfRegiments++;
/* 113 */           tUnits += ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(k)).num;
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 120 */         if (buttonX + ButtonArmyBattle.getButtonWidth() < menuWidth - paddingLeft) {
/* 121 */           menuElements.add(new ButtonArmyBattle("" + tUnits, numOfRegiments, (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).civID, buttonX + extraX, buttonY, ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).lArmyRegiment.get(k)).aID, false));
/* 122 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */           
/*     */           k++;
/*     */         } 
/*     */       } 
/*     */       
/* 129 */       buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding + CFG.PADDING;
/*     */       
/* 131 */       menuElements.add(new TextArmies(Game.getProvince((Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).iArmyOfProvinceID).getProvinceName(), 
/* 132 */             CFG.getNumberWithSpaces("" + (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).iArmy), paddingLeft + CFG.PADDING + menuWidth * 3 / 10, tTitleY, 
/*     */             
/* 134 */             Math.max(buttonX, menuWidth - paddingLeft * 2) - menuWidth * 3 / 10 - CFG.PADDING, CFG.TEXT_HEIGHT + CFG.PADDING * 5, 
/* 135 */             (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).key, (Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).civID, tArmy.iProvinceID, menuWidth - paddingLeft * 2));
/*     */ 
/*     */       
/* 138 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ArmyDeployment"), Images.battleWidth, paddingLeft + extraX, tTitleY, menuWidth * 3 / 10, CFG.TEXT_HEIGHT + CFG.PADDING * 5, ImageManager.getImage(Images.battleWidth).getWidth(), tArmy.iProvinceID, true)
/*     */           {
/*     */             String key;
/*     */             
/*     */             public void setText2(String sText) {
/* 143 */               this.key = sText;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 148 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 151 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BattleWidth") + ": "));
/* 152 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + BattleManager.getBattleWidth(Game.player.iCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Colors.HOVER_GOLD));
/* 153 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.battleWidth, CFG.PADDING, 0));
/* 154 */               nElements.add(new MenuElement_HoverElement(nData));
/* 155 */               nData.clear();
/*     */               
/* 157 */               nData.add(new MenuElement_HoverElement_Type_Empty());
/* 158 */               nElements.add(new MenuElement_HoverElement(nData));
/* 159 */               nData.clear();
/*     */               
/* 161 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/* 162 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battleWidth, CFG.PADDING, 0));
/* 163 */               nElements.add(new MenuElement_HoverElement(nData));
/* 164 */               nData.clear();
/*     */               
/* 166 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 171 */               if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*     */                 try {
/* 173 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 174 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } else {
/*     */                     
/* 177 */                     int nArmyID = Game.getProvince(this.id).getArmyKeyID(this.key);
/*     */                     
/* 179 */                     if (nArmyID < 0) {
/* 180 */                       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 181 */                         int outID = Game.getProvince(i).getArmyKeyID(this.key, Game.player.iCivID);
/*     */                         
/* 183 */                         if (outID >= 0) {
/* 184 */                           this.id = i;
/* 185 */                           nArmyID = outID;
/*     */                           
/*     */                           break;
/*     */                         } 
/*     */                       } 
/*     */                     }
/* 191 */                     if (nArmyID >= 0) {
/* 192 */                       InGame_Battlefield.armyDivision = Game.getProvince(this.id).getArmy(nArmyID);
/* 193 */                       if (InGame_Battlefield.armyDivision != null) {
/* 194 */                         Game.menuManager.rebuildInGame_Battlefield();
/*     */                       } else {
/* 196 */                         Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                       } 
/*     */                     } 
/*     */                   } 
/* 200 */                 } catch (Exception ex) {
/* 201 */                   CFG.exceptionStack(ex);
/*     */                 } 
/*     */               }
/*     */             }
/*     */           });
/* 206 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setText2((Game.getProvince(tArmy.iProvinceID).getArmy(tArmy.iID)).key);
/*     */       
/* 208 */       buttonX = paddingLeft;
/*     */       
/* 210 */       buttonY = 0;
/*     */       
/* 212 */       for (int j = 0, m = menuElements.size(); j < m; j++) {
/* 213 */         if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING) {
/* 214 */           buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING;
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     int extraElements = menuElements.size();
/*     */     
/* 225 */     List<MenuElement> tElements = InGame_RecruitArmy.getRecruitMenuElements(buttonY, menuWidth, paddingLeft, CFG.PADDING, textTitleH);
/*     */     int i, iSize;
/* 227 */     for (i = 0, iSize = tElements.size(); i < iSize; i++) {
/* 228 */       menuElements.add(tElements.get(i));
/*     */       
/* 230 */       buttonY = Math.max(buttonY, ((MenuElement)tElements.get(i)).getPosY() + ((MenuElement)tElements.get(i)).getHeight() + CFG.PADDING);
/*     */     } 
/*     */     
/* 233 */     firstLineElemID += extraElements;
/* 234 */     flankLineElemID += extraElements;
/* 235 */     supportLineElemID += extraElements;
/*     */     
/* 237 */     buttonY = 0;
/*     */     
/* 239 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 240 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 241 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 245 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 247 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 249 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("RecruitAndAssignToTheArmy"), Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(Game.player.iCivID), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 252 */             return InGame_RecruitSameType.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 256 */     this.drawScrollPositionAlways = false;
/*     */     
/* 258 */     updateLanguage();
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 263 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 264 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 267 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 268 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop, Images.insideBot);
/* 269 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar()) {
/* 276 */       oSB.setColor(InGame_RecruitArmy.sparksColor);
/* 277 */       InGame_RecruitArmy.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Images.sparkHeight, false, true);
/* 278 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 281 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 286 */     super.setVisible(visible);
/* 287 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 289 */     if (!visible && 
/* 290 */       Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/* 291 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/* 296 */   public static int firstLineUnits = 0;
/* 297 */   public static int flankLineUnits = 0;
/* 298 */   public static int supportLineUnits = 0;
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/*     */     try {
/* 303 */       firstLineUnits = 0;
/* 304 */       flankLineUnits = 0;
/* 305 */       supportLineUnits = 0;
/*     */       
/* 307 */       Game.ArmyPos tArmy = Game.findArmy(Game.player.iCivID, InGame_RecruitArmy.key);
/*     */       
/* 309 */       if (tArmy != null) {
/* 310 */         ArmyDivision armyDivision = Game.getProvince(tArmy.iProvinceID).getArmy(InGame_RecruitArmy.key);
/*     */         
/* 312 */         for (int i = 0; i < armyDivision.iArmyRegimentSize; i++) {
/* 313 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line == 0) {
/* 314 */             firstLineUnits++;
/*     */           }
/* 316 */           else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line == 1) {
/* 317 */             flankLineUnits++;
/*     */           } else {
/*     */             
/* 320 */             supportLineUnits++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 325 */       for (int a = 0; a < Game.getCiv(Game.player.iCivID).getArmyRecruitSize(); a++) {
/* 326 */         for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(a)).size(); j++) {
/* 327 */           if (InGame_RecruitArmy.key.equals(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(a)).get(j)).toArmyKey)) {
/* 328 */             if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(a)).get(j)).unitID)).Line == 0) {
/* 329 */               firstLineUnits++;
/*     */             }
/* 331 */             else if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(a)).get(j)).unitID)).Line == 1) {
/* 332 */               flankLineUnits++;
/*     */             } else {
/*     */               
/* 335 */               supportLineUnits++;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 341 */       getMenuElement(firstLineElemID).setText(Game.lang.get("FirstLine") + ": " + firstLineUnits);
/* 342 */       getMenuElement(flankLineElemID).setText(Game.lang.get("Flank") + ": " + flankLineUnits);
/* 343 */       getMenuElement(supportLineElemID).setText(Game.lang.get("Support") + ": " + supportLineUnits);
/* 344 */     } catch (Exception exception) {}
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\RecruitArmy\InGame_RecruitSameType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */