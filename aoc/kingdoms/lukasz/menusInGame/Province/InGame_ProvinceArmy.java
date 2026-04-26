/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyID;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus_Perc;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Siege;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_ProvinceArmy
/*     */   extends Menu
/*     */ {
/*     */   public static int nTranslateX;
/*     */   public static int nTranslateY;
/*     */   public static final int ANIMATION_TIME = 60;
/*  50 */   public static long lTime = 0L;
/*     */   
/*  52 */   public static String key = "";
/*  53 */   public static int iCivFlagID = 0;
/*  54 */   public static int iProvinceID = 0;
/*  55 */   public static int iActiveID = 0;
/*  56 */   public static String sActiveKEY = "";
/*     */   
/*     */   public static final int ANIMATION_TIME_MOVE = 150;
/*  59 */   public static long lTimeMOVE = 0L;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  67 */   public int imageOverID = 0;
/*     */   
/*     */   public static boolean besiegesProvince = false;
/*     */   
/*     */   public InGame_ProvinceArmy() {
/*  72 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  74 */     int paddingLeft = CFG.PADDING * 2;
/*  75 */     int titleHeight = ImageManager.getImage(Images.title530).getHeight();
/*     */     
/*  77 */     int menuWidth = ImageManager.getImage(Images.title530).getWidth() - Images.boxTitleBORDERWIDTH;
/*  78 */     int menuMinHeight = ImageManager.getImage(Images.armyCampOver0).getHeight();
/*  79 */     int menuHeight = 240;
/*     */     
/*  81 */     int menuX = 0;
/*  82 */     int menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/*  84 */     int buttonYPadding = CFG.PADDING * 2;
/*  85 */     int generalPadding = CFG.PADDING * 2;
/*  86 */     int buttonY = buttonYPadding;
/*     */     
/*  88 */     int defaultXArmyPos = ImageManager.getImage(Images.generalFrame).getWidth() + generalPadding * 2;
/*     */     
/*  90 */     int buttonX = defaultXArmyPos;
/*     */     
/*  92 */     String sArmyStatus = "";
/*     */     
/*  94 */     besiegesProvince = false;
/*     */     
/*     */     try {
/*  97 */       if (Game.activeArmySize > 0) {
/*     */         
/*     */         try {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 108 */           if (iActiveID >= Game.activeArmySize) {
/* 109 */             iActiveID = 0;
/* 110 */             sActiveKEY = ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).key;
/*     */           } 
/*     */           
/* 113 */           int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).key);
/*     */           
/* 115 */           InGame_ProvinceArmyUnits.iActiveID = iActiveID;
/* 116 */           InGame_ProvinceArmyUnits.tDivID = tDivID;
/*     */           
/* 118 */           InGame_ProvinceArmyUnits.key = ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).key;
/*     */           
/* 120 */           iCivFlagID = ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iCivID;
/* 121 */           iProvinceID = ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID;
/* 122 */           if (tDivID >= 0) {
/* 123 */             key = (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).key;
/*     */           } else {
/*     */             
/* 126 */             key = "";
/*     */           } 
/*     */           
/* 129 */           buttonX = generalPadding;
/*     */           
/* 131 */           buttonY = ButtonArmyID.getButtonHeight() + buttonYPadding + CFG.PADDING;
/*     */           
/* 133 */           if (tDivID >= 0) {
/* 134 */             if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral == null) {
/* 135 */               menuElements.add(new ButtonArmyNoGeneral(Game.lang.get("NoGeneral"), iCivFlagID, generalPadding, buttonY)
/*     */                   {
/*     */                     public void actionElementPPM() {
/* 138 */                       InGame_ProvinceArmy.centerToArmy();
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public void actionElement() {
/* 143 */                       if (Game.menuManager.getVisibleInGame_Generals()) {
/* 144 */                         Game.menuManager.setVisibleInGame_Generals(false);
/*     */                       } else {
/*     */                         
/* 147 */                         int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(InGame_ProvinceArmy.key);
/*     */                         
/* 149 */                         if (tDivID >= 0) {
/* 150 */                           InGame_Generals.assignProvinceID = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID;
/* 151 */                           InGame_Generals.assignArmyKey = InGame_ProvinceArmy.key;
/*     */                         } else {
/*     */                           
/* 154 */                           InGame_Generals.assignProvinceID = -1;
/* 155 */                           Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */                         } 
/*     */                         
/* 158 */                         if (Game.getCiv(Game.player.iCivID).getGeneralsNotAssignedSize() == 0 && (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(tDivID)).civID == Game.player.iCivID) {
/* 159 */                           if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 160 */                             Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */                           } else {
/*     */                             
/* 163 */                             Game.menuManager.rebuildInGame_GeneralRecruit();
/*     */                           } 
/*     */                         } else {
/*     */                           
/* 167 */                           InGame_Generals.backButton = false;
/* 168 */                           Game.menuManager.rebuildInGame_Generals();
/* 169 */                           Game.menuManager.setVisibleInGame_Generals(true);
/*     */                         } 
/*     */                       } 
/*     */                     }
/*     */                   });
/*     */             } else {
/*     */               
/* 176 */               menuElements.add(new ButtonArmyGeneral((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.n, iCivFlagID, 
/*     */                     
/* 178 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.getAttack(), 
/* 179 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.getDefense(), generalPadding, buttonY, 
/*     */                     
/* 181 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.g, 
/* 182 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.d, 
/* 183 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.m, 
/* 184 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.y, 
/* 185 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.sI, 
/* 186 */                     (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).armyGeneral.getCombatExperience())
/*     */                   {
/*     */                     public void actionElementPPM() {
/* 189 */                       InGame_ProvinceArmy.centerToArmy();
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public void actionElement() {
/* 194 */                       if (Game.menuManager.getVisibleInGame_Generals()) {
/* 195 */                         Game.menuManager.setVisibleInGame_Generals(false);
/*     */                       } else {
/*     */                         
/* 198 */                         int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(InGame_ProvinceArmy.key);
/*     */                         
/* 200 */                         if (tDivID >= 0) {
/* 201 */                           InGame_Generals.assignProvinceID = ((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID;
/* 202 */                           InGame_Generals.assignArmyKey = InGame_ProvinceArmy.key;
/*     */                         } else {
/*     */                           
/* 205 */                           InGame_Generals.assignProvinceID = -1;
/* 206 */                           Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */                         } 
/*     */                         
/* 209 */                         InGame_Generals.backButton = false;
/* 210 */                         Game.menuManager.rebuildInGame_Generals();
/* 211 */                         Game.menuManager.setVisibleInGame_Generals(true);
/*     */                       } 
/*     */                     }
/*     */                   });
/*     */             } 
/* 216 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */             
/* 219 */             int maxIconWidth = ImageManager.getImage(Images.morale).getWidth();
/* 220 */             if (maxIconWidth < ImageManager.getImage(Images.gold).getWidth()) {
/* 221 */               maxIconWidth = ImageManager.getImage(Images.gold).getWidth();
/*     */             }
/*     */             
/* 224 */             if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).inMovement) {
/* 225 */               int toProvinceID = -1;
/*     */               
/* 227 */               for (int j = 0; j < Game.getCiv((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID).getMoveUnitsSize(); j++) {
/* 228 */                 if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).key.equals((Game.getCiv((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID).getMoveUnits(j)).key)) {
/* 229 */                   toProvinceID = Game.getCiv((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID).getMoveUnits(j).getToProvinceLastID();
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 234 */               if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).inBattle) {
/* 235 */                 sArmyStatus = Game.lang.get("ArmyIsFightingInABattle");
/*     */               }
/* 237 */               else if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).inRetreat) {
/* 238 */                 if (toProvinceID >= 0) {
/* 239 */                   sArmyStatus = Game.lang.get("ArmyIsRetreating") + ": " + Game.getProvince(toProvinceID).getProvinceName();
/*     */                 } else {
/*     */                   
/* 242 */                   sArmyStatus = Game.lang.get("ArmyIsRetreating");
/*     */                 }
/*     */               
/*     */               }
/* 246 */               else if (toProvinceID >= 0) {
/* 247 */                 sArmyStatus = Game.lang.get("MovingTo") + ": " + Game.getProvince(toProvinceID).getProvinceName();
/*     */               } else {
/*     */                 
/* 250 */                 sArmyStatus = Game.lang.get("Moving");
/*     */               } 
/*     */ 
/*     */               
/* 254 */               if (Game.getProvince(iProvinceID).getSeaProvince()) {
/* 255 */                 if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 0) {
/* 256 */                   this.imageOverID = Images.armyAtSea0;
/* 257 */                 } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 1) {
/* 258 */                   this.imageOverID = Images.armyAtSea1;
/* 259 */                 } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 2) {
/* 260 */                   this.imageOverID = Images.armyAtSea2;
/*     */                 } else {
/* 262 */                   this.imageOverID = Images.armyAtSea3;
/*     */                 }
/*     */               
/*     */               }
/* 266 */               else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 0) {
/* 267 */                 this.imageOverID = Images.armyMove0;
/* 268 */               } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 1) {
/* 269 */                 this.imageOverID = Images.armyMove1;
/* 270 */               } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 2) {
/* 271 */                 this.imageOverID = Images.armyMove2;
/*     */               } else {
/* 273 */                 this.imageOverID = Images.armyMove3;
/*     */               }
/*     */             
/*     */             } else {
/*     */               
/* 278 */               if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).inBattle) {
/* 279 */                 sArmyStatus = Game.lang.get("ArmyIsFightingInABattle");
/*     */               }
/* 281 */               else if ((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).inRetreat) {
/* 282 */                 sArmyStatus = Game.lang.get("ArmyIsRetreating");
/*     */               }
/* 284 */               else if (Game.getProvinceData4(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).isUnderSiege() && (
/* 285 */                 DiplomacyManager.isAtWar(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getCivID(), ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iCivID) || DiplomacyManager.isAtWar(Game.getProvinceData(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getOccupiedByCivID(), ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iCivID))) {
/*     */                 
/* 287 */                 sArmyStatus = Game.lang.get("ArmyBesiegesProvince");
/* 288 */                 besiegesProvince = true;
/*     */               } else {
/*     */                 
/* 291 */                 sArmyStatus = Game.lang.get("WaitingForOrders");
/*     */               } 
/*     */               
/* 294 */               if (Game.getProvince(iProvinceID).getSeaProvince()) {
/* 295 */                 if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 0) {
/* 296 */                   this.imageOverID = Images.armyAtSea0;
/* 297 */                 } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 1) {
/* 298 */                   this.imageOverID = Images.armyAtSea1;
/* 299 */                 } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 2) {
/* 300 */                   this.imageOverID = Images.armyAtSea2;
/*     */                 } else {
/* 302 */                   this.imageOverID = Images.armyAtSea3;
/*     */                 }
/*     */               
/*     */               }
/* 306 */               else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 0) {
/* 307 */                 this.imageOverID = Images.armyCampOver0;
/* 308 */               } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 1) {
/* 309 */                 this.imageOverID = Images.armyCampOver1;
/* 310 */               } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).OVER_IMAGE_ID == 2) {
/* 311 */                 this.imageOverID = Images.armyCampOver2;
/*     */               } else {
/* 313 */                 this.imageOverID = Images.armyCampOver3;
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 318 */             menuElements.add(new TextIcon_Siege("", iProvinceID, Images.siege, generalPadding, buttonY, ImageManager.getImage(Images.generalFrame).getWidth(), (CFG.TEXT_HEIGHT + CFG.PADDING * 4) * 2 + CFG.PADDING, ImageManager.getImage(Images.siege).getWidth())
/*     */                 {
/*     */                   public void buildElementHover() {
/* 321 */                     this.menuElementHover = InGame_ProvinceSiege.getHoverSiege(this.iProvinceID);
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public boolean getVisible() {
/* 326 */                     return InGame_ProvinceArmy.besiegesProvince;
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void actionElement() {
/* 331 */                     Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/* 332 */                     if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 333 */                       Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */                     }
/*     */                     
/* 336 */                     InGame_ProvinceSiege.iProvinceID = this.iProvinceID;
/* 337 */                     Game.menuManager.rebuildInGame_Siege();
/*     */                     
/* 339 */                     Game.clearActiveArmy();
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public int getSFX() {
/* 344 */                     return SoundsManager.SIEGE;
/*     */                   }
/*     */ 
/*     */                   
/*     */                   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 349 */                     DiplomacyManager.updateInAnimation();
/* 350 */                     super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */                   }
/*     */                 });
/*     */ 
/*     */             
/* 355 */             int checkCivID = (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).civID;
/*     */             
/* 357 */             if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 358 */               menuElements.add(new ButtonStatsRectIMG(CFG.getPrecision2((Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).fMorale * 100.0F, 1) + "%", Images.morale, generalPadding, buttonY, ImageManager.getImage(Images.generalFrame).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconWidth)
/*     */                   {
/*     */                     public void actionElement() {
/*     */                       try {
/* 362 */                         if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 363 */                           Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                         } else {
/*     */                           
/* 366 */                           InGame_Battlefield.armyDivision = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmy(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key);
/*     */                           
/* 368 */                           if (InGame_Battlefield.armyDivision != null) {
/* 369 */                             Game.menuManager.rebuildInGame_Battlefield();
/*     */                           } else {
/* 371 */                             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                           } 
/*     */                         } 
/* 374 */                       } catch (Exception ex) {
/* 375 */                         CFG.exceptionStack(ex);
/*     */                       } 
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public void buildElementHover() {
/* 381 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 382 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                       
/* 384 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 385 */                       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battleWidth, CFG.PADDING, 0));
/* 386 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 387 */                       nData.clear();
/*     */                       
/* 389 */                       ArmyDivision armyDivision = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKey(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key);
/* 390 */                       float perc = 1.0F;
/*     */                       
/* 392 */                       if (armyDivision != null) {
/* 393 */                         if (armyDivision.civID > 0) {
/* 394 */                           perc = armyDivision.fMorale / Game.getCiv(armyDivision.civID).getMaxMorale();
/*     */                         } else {
/*     */                           
/* 397 */                           perc = Math.min(1.0F, armyDivision.fMorale / 1.0F);
/*     */                         } 
/*     */                       }
/*     */                       
/* 401 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("Morale") + ": ", getText() + " / " + CFG.getPrecision2(Game.getCiv(InGame_ProvinceArmy.iCivFlagID).getMaxMorale() * 100.0F, 1) + "%", Images.morale, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, perc));
/* 402 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 403 */                       nData.clear();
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
/* 434 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public boolean getVisible() {
/* 439 */                       return !InGame_ProvinceArmy.besiegesProvince;
/*     */                     }
/*     */                   });
/* 442 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */             } else {
/*     */               
/* 445 */               menuElements.add(new ButtonStatsRectIMG(GameValues.fog.TEXT_UNKNOWN_MANPOWER, Images.gold, generalPadding, buttonY, ImageManager.getImage(Images.generalFrame).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconWidth)
/*     */                   {
/*     */                     public void buildElementHover() {
/* 448 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 449 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                       
/* 451 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", Game.lang.get("XPerYear", GameValues.fog.TEXT_UNKNOWN_MANPOWER), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 452 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 453 */                       nData.clear();
/*     */                       
/* 455 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public boolean getVisible() {
/* 460 */                       return !InGame_ProvinceArmy.besiegesProvince;
/*     */                     }
/*     */                   });
/* 463 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */             } 
/*     */             
/* 466 */             menuElements.add(new ButtonStatsRectIMG(CFG.getPrecision2(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID).getArmyMovementSpeed(), 100), Images.movementSpeed, generalPadding, buttonY, ImageManager.getImage(Images.generalFrame).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconWidth)
/*     */                 {
/*     */                   public void buildElementHover() {
/* 469 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 470 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                     
/* 472 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", getText(), Images.movementSpeed, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 473 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 474 */                     nData.clear();
/*     */                     
/* 476 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public boolean getVisible() {
/* 481 */                     return !InGame_ProvinceArmy.besiegesProvince;
/*     */                   }
/*     */                 });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 499 */         catch (Exception ex) {
/* 500 */           CFG.exceptionStack(ex);
/*     */         }
/*     */       
/*     */       }
/* 504 */     } catch (Exception ex) {
/* 505 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 510 */     buttonY = 0;
/*     */     
/* 512 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 513 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 514 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 519 */     menuHeight = Math.max(menuMinHeight, buttonY);
/* 520 */     menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/* 522 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 524 */     InGame_ProvinceArmyUnits.mPosX = defaultXArmyPos - CFG.PADDING;
/* 525 */     InGame_ProvinceArmyUnits.mPosY = menuY + ButtonArmyID.getButtonHeight() + buttonYPadding;
/*     */     
/* 527 */     InGame_ProvinceArmyUnits.mWidth = menuWidth - InGame_ProvinceArmyUnits.mPosX;
/*     */     
/* 529 */     InGame_ProvinceArmyTopBar.mPosX = menuX;
/* 530 */     InGame_ProvinceArmyTopBar.mPosY = menuY;
/* 531 */     InGame_ProvinceArmyTopBar.mWidth = menuWidth;
/*     */ 
/*     */     
/* 534 */     initMenu((MenuTitle)new MenuTitleIMG_Flag(Game.getProvince(iProvinceID).getProvinceName() + " " + key, sArmyStatus, false, false, Images.title530)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 537 */             super.draw(oSB, nPosX, nPosY, nWidth + Images.boxTitleBORDERWIDTH, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 542 */             return InGame_ProvinceArmy.iCivFlagID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 547 */             return InGame_ProvinceArmy.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onHovered() {
/* 552 */             Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void action() {}
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 564 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 565 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/* 566 */       iTranslateY += (int)(CFG.BUTTON_HEIGHT / 2.0F - (CFG.BUTTON_HEIGHT / 2) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     } 
/*     */     
/* 569 */     if (Game.chooseProvinceMode && 
/* 570 */       chooseProvinceExtraY < getHeight()) {
/* 571 */       chooseProvinceExtraY = (int)Math.min(getHeight(), getHeight() * (float)(CFG.currentTimeMillis - lTimeMOVE) / 150.0F);
/*     */     }
/*     */ 
/*     */     
/* 575 */     nTranslateX = iTranslateX;
/* 576 */     nTranslateY = iTranslateY;
/*     */     
/* 578 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 579 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + CFG.PADDING, false, Images.insideTop530, Images.insideBot530);
/* 580 */     ImageManager.getImage(this.imageOverID).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(this.imageOverID).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 585 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 587 */     if (besiegesProvince && 
/* 588 */       !Game.getProvinceData4(iProvinceID).isUnderSiege()) {
/* 589 */       getTitle().setText(Game.lang.get("WaitingForOrders"));
/* 590 */       besiegesProvince = false;
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 595 */       if (Game.activeArmySize == 0) {
/* 596 */         Game.addSimpleTask(new Game.SimpleTask("setVisibleInGame_ProvinceArmy")
/*     */             {
/*     */               public void update() {
/* 599 */                 Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */               }
/*     */             });
/*     */       
/*     */       }
/* 604 */       else if (iActiveID >= Game.activeArmySize) {
/* 605 */         iActiveID = 0;
/*     */         
/* 607 */         Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_ProvinceArmy")
/*     */             {
/*     */               public void update() {
/* 610 */                 Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/* 615 */         int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).key);
/*     */         
/* 617 */         if (tDivID >= 0 && (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID).getArmy(tDivID)).inBattle) {
/* 618 */           InGame_Battle.iProvinceID = ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID;
/* 619 */           InGame_Battle.key = Game.battleManager.getArmyBattleKey(((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).iProvinceID, ((Game.HoveredArmy)Game.activeArmy.get(iActiveID)).key);
/*     */           
/* 621 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Battle")
/*     */               {
/*     */                 public void update() {
/* 624 */                   Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/* 625 */                   Game.menuManager.rebuildInGame_Battle();
/*     */                 }
/*     */               });
/*     */         }
/*     */       
/*     */       } 
/* 631 */     } catch (Exception ex) {
/* 632 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 635 */     if (Game.checkActiveArmy_Fog()) {
/* 636 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_ProvinceArmy")
/*     */           {
/*     */             public void update() {
/* 639 */               Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 647 */     if (!getVisible()) {
/* 648 */       lTime = CFG.currentTimeMillis;
/*     */     }
/*     */     
/* 651 */     if (!visible) {
/* 652 */       if (Game.invasionArmyMode) {
/* 653 */         Game.invasionArmyMode = false;
/*     */       }
/*     */       
/* 656 */       if (Game.regroupArmyMode) {
/* 657 */         Game.regroupArmyMode = false;
/*     */       }
/*     */       
/* 660 */       if (CFG.brushTool) {
/* 661 */         CFG.brushTool = false;
/*     */       }
/*     */     } 
/*     */     
/* 665 */     super.setVisible(visible);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 670 */     super.actionCloseMenu();
/*     */     
/* 672 */     Game.clearActiveArmy();
/* 673 */     Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 678 */     super.onHovered();
/*     */     
/* 680 */     Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */   }
/*     */   
/* 683 */   public static int chooseProvinceExtraY = 0;
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 687 */     if (!Game.chooseProvinceMode) {
/* 688 */       chooseProvinceExtraY = 0;
/*     */     }
/*     */     
/* 691 */     return super.getPosY() + chooseProvinceExtraY;
/*     */   }
/*     */   
/*     */   public static void centerToArmy() {
/* 695 */     int nArmyID = Game.getProvince(iProvinceID).getArmyKeyID(key);
/*     */     
/* 697 */     if (nArmyID < 0) {
/* 698 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 699 */         int outID = Game.getProvince(i).getArmyKeyID(key, iCivFlagID);
/*     */         
/* 701 */         if (outID >= 0) {
/* 702 */           iProvinceID = i;
/* 703 */           nArmyID = outID;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/* 709 */     if (nArmyID >= 0)
/* 710 */       Game.mapCoords.centerToProvinceID(iProvinceID); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */