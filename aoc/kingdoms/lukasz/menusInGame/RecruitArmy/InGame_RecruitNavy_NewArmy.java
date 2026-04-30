/*     */ package aoc.kingdoms.lukasz.menusInGame.RecruitArmy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_Army_Composition;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit.M_CreateNewArmy;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Style_NewArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsOnlyIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonNavalUnit_03;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.league.navy.LeagueNavyRecruitBridge;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_RecruitNavy_NewArmy
/*     */   extends Menu
/*     */ {
/*  67 */   public static int HOVER_POSX = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  70 */   public static long lTime = 0L;
/*     */   
/*  72 */   public static String key = "";
/*     */   
/*  74 */   public static int iCost = 0;
/*  75 */   public static int iRegiments = 0;
/*  76 */   public static float fMaintenance = 0.0F;
/*     */   
/*  78 */   public static int iProvinceID = -1;
/*     */   
/*     */   public static class CreateNewArmy
/*     */   {
/*     */     public int iUnitID;
/*     */     public int iArmyID;
/*  84 */     public int numOfRegiments = 1;
/*  85 */     public int textWidth = 0;
/*     */     
/*     */     public CreateNewArmy(int iUnitID, int iArmyID) {
/*  88 */       this.iUnitID = iUnitID;
/*  89 */       this.iArmyID = iArmyID;
/*     */       
/*  91 */       updateTextWidth();
/*     */     }
/*     */     
/*     */     public void updateTextWidth() {
/*  95 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "" + this.numOfRegiments);
/*  96 */       this.textWidth = (int)Renderer.glyphLayout.width;
/*     */     }
/*     */   }
/*     */   
/* 100 */   public static List<CreateNewArmy> createNewArmy = new ArrayList<>();
/*     */   
/*     */   public final void updateCreateNewArmy(int iUnitID, int iArmyID, boolean addUnit) {
/* 103 */     if (addUnit) {
/* 104 */       addUnit(iUnitID, iArmyID);
/*     */     } else {
/*     */       
/* 107 */       removeUnit(iUnitID, iArmyID);
/*     */     } 
/*     */     
/* 110 */     updateCost();
/*     */   }
/*     */   
/*     */   public final void addUnit(int iUnitID, int iArmyID) {
/* 114 */     if ((Game.getCiv(Game.player.iCivID)).fManpower < ((iRegiments + 1) * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE)) {
/* 115 */       Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + ((iRegiments + 1) * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), Game_Calendar.IMG_MANPOWER);
/*     */       return;
/*     */     } 
/* 118 */     if ((Game.getCiv(Game.player.iCivID)).fGold < iCost + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(iUnitID)).get(iArmyID)).Cost * ((Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total + iRegiments >= (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 1.0F)) {
/* 119 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", "" + CFG.getPrecision2(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(iUnitID)).get(iArmyID)).Cost * ((Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total + iRegiments >= (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 1.0F), 10), Images.gold);
/*     */       
/*     */       return;
/*     */     } 
/* 123 */     for (int i = createNewArmy.size() - 1; i >= 0; i--) {
/* 124 */       if (((CreateNewArmy)createNewArmy.get(i)).iUnitID == iUnitID && ((CreateNewArmy)createNewArmy.get(i)).iArmyID == iArmyID) {
/* 125 */         ((CreateNewArmy)createNewArmy.get(i)).numOfRegiments++;
/* 126 */         ((CreateNewArmy)createNewArmy.get(i)).updateTextWidth();
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 131 */     createNewArmy.add(new CreateNewArmy(iUnitID, iArmyID));
/*     */   }
/*     */   
/*     */   public final void removeUnit(int iUnitID, int iArmyID) {
/* 135 */     for (int i = createNewArmy.size() - 1; i >= 0; i--) {
/* 136 */       if (((CreateNewArmy)createNewArmy.get(i)).iUnitID == iUnitID && ((CreateNewArmy)createNewArmy.get(i)).iArmyID == iArmyID) {
/* 137 */         ((CreateNewArmy)createNewArmy.get(i)).numOfRegiments--;
/*     */         
/* 139 */         if (((CreateNewArmy)createNewArmy.get(i)).numOfRegiments == 0) {
/* 140 */           createNewArmy.remove(i);
/*     */         } else {
/* 142 */           ((CreateNewArmy)createNewArmy.get(i)).updateTextWidth();
/*     */         } 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateCost() {
/* 150 */     iCost = 0;
/* 151 */     fMaintenance = 0.0F;
/* 152 */     iRegiments = 0;
/*     */     
/* 154 */     for (int i = createNewArmy.size() - 1; i >= 0; i--) {
/* 155 */       for (int j = 0; j < ((CreateNewArmy)createNewArmy.get(i)).numOfRegiments; j++) {
/* 156 */         iCost = (int)(iCost + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(((CreateNewArmy)createNewArmy.get(i)).iUnitID)).get(((CreateNewArmy)createNewArmy.get(i)).iArmyID)).Cost * ((Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total + iRegiments >= (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 1.0F));
/* 157 */         fMaintenance += ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(((CreateNewArmy)createNewArmy.get(i)).iUnitID)).get(((CreateNewArmy)createNewArmy.get(i)).iArmyID)).MaintenanceCost;
/* 158 */         iRegiments++;
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     getMenuElement(1).setText("" + iRegiments);
/* 163 */     getMenuElement(4).setText(CFG.getNumberWithSpaces("" + iCost));
/*     */   }
/*     */   
/*     */   public void updateArmyComposition(int change) {
/* 167 */     int numOfRegiments = Math.min(0, iRegiments + change);
/*     */     
/* 169 */     AI_Army_Composition armyComposition = new AI_Army_Composition(Game.player.iCivID, numOfRegiments);
/*     */     
/* 171 */     iCost = 0;
/* 172 */     iRegiments = 0;
/* 173 */     fMaintenance = 0.0F;
/* 174 */     createNewArmy.clear();
/*     */     int i;
/* 176 */     for (i = 0; i < armyComposition.numFirstLine; i++) {
/* 177 */       addUnit(((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_FirstLine.get(0)).unitID, ((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_FirstLine.get(0)).armyID);
/*     */     }
/*     */     
/* 180 */     for (i = 0; i < armyComposition.numFlank; i++) {
/* 181 */       addUnit(((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_Flank.get(0)).unitID, ((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_Flank.get(0)).armyID);
/*     */     }
/*     */     
/* 184 */     for (i = 0; i < armyComposition.numSupport; i++) {
/* 185 */       addUnit(((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_Support.get(0)).unitID, ((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_Support.get(0)).armyID);
/*     */     }
/*     */     
/* 188 */     for (i = 0; i < armyComposition.numSiege; i++) {
/* 189 */       addUnit(((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_Siege.get(0)).unitID, ((TechnologyTree.Unit)(Game.getCiv(Game.player.iCivID)).unitsBest_Siege.get(0)).armyID);
/*     */     }
/*     */   }
/*     */   
/*     */   public InGame_RecruitNavy_NewArmy() { NavalArmyManager.ensureLoaded();
/* 194 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/* 196 */     iCost = 0;
/* 197 */     iRegiments = 0;
/* 198 */     fMaintenance = 0.0F;
/*     */     
/* 200 */     createNewArmy.clear();
/* 201 */     iProvinceID = -1;
/*     */     
/* 203 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/* 204 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/* 206 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/* 208 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/* 209 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/* 211 */     int buttonYPadding = CFG.PADDING;
/* 212 */     int buttonY = CFG.PADDING;
/* 213 */     int buttonX = paddingLeft;
/*     */     
/* 215 */     int textTitleH = Math.max(ImageManager.getImage(Images.battleArmy0).getHeight() * 2 + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*     */     
/* 217 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 218 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3.0F);
/*     */ 
/*     */     
/* 221 */     int leftW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 5;
/* 222 */     int rightW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 2 / 5;
/*     */ 
/*     */     
/* 225 */     int maxIconWidth = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth();
/*     */     
/* 227 */     int backW = maxIconWidth + CFG.PADDING * 3;
/*     */     
/* 229 */     menuElements.add(new TextIcon_Vertical(Game.lang.get("Back"), Game_Calendar.IMG_MANPOWER, 0, buttonX, buttonY, backW, buttonH * 2 + CFG.PADDING)
/*     */         {
/*     */           public void actionElement() {
/* 232 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/* 233 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/*     */             
/* 236 */             LeagueNavyRecruitBridge.showRecruitMenu();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 242 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 243 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 245 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back") + ": ", Colors.HOVER_GOLD));
/* 246 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 247 */             nElements.add(new MenuElement_HoverElement(nData));
/* 248 */             nData.clear();
/*     */             
/* 250 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */     
/* 254 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("0", Game_Calendar.IMG_MANPOWER, buttonX + backW + CFG.PADDING, buttonY, rightW - backW + CFG.PADDING, buttonH, maxIconWidth, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 262 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 263 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 265 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Cost"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 266 */             nElements.add(new MenuElement_HoverElement(nData));
/* 267 */             nData.clear();
/*     */             
/* 269 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitRegiments") + ": ", getText(), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 270 */             nElements.add(new MenuElement_HoverElement(nData));
/* 271 */             nData.clear();
/*     */             
/* 273 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ", " + Game.lang.get("Manpower") + ": ", CFG.getNumberWithSpaces("" + (InGame_RecruitNavy_NewArmy.iRegiments * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE)), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 274 */             nElements.add(new MenuElement_HoverElement(nData));
/* 275 */             nData.clear();
/*     */             
/* 277 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 278 */             nElements.add(new MenuElement_HoverElement(nData));
/* 279 */             nData.clear();
/*     */             
/* 281 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(Game.player.iCivID).getCivName(), Game.player.iCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 282 */             nElements.add(new MenuElement_HoverElement(nData));
/* 283 */             nData.clear();
/*     */             
/* 285 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpower), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 286 */             nElements.add(new MenuElement_HoverElement(nData));
/* 287 */             nData.clear();
/*     */             
/* 289 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 293 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ChooseAProvince"), Images.provinces, buttonX + CFG.PADDING + rightW, buttonY, leftW - buttonH - CFG.PADDING, buttonH, maxIconWidth, iProvinceID, true)
/*     */         {
/*     */           public void actionElement() {
/* 296 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/* 297 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             } else {
/*     */               
/* 300 */               Game.gameActiveProvince.resetLastActiveProvince();
/* 301 */               Game.setActiveProvinceID(-1);
/* 302 */               Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */               
/* 304 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 310 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 311 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 313 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChooseAProvince"), Colors.HOVER_GOLD));
/* 314 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 315 */             nElements.add(new MenuElement_HoverElement(nData));
/* 316 */             nData.clear();
/*     */             
/* 318 */             if (InGame_RecruitNavy_NewArmy.iProvinceID >= 0) {
/* 319 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Province") + ": ", Game.getProvince(InGame_RecruitNavy_NewArmy.iProvinceID).getProvinceName(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 320 */               nElements.add(new MenuElement_HoverElement(nData));
/* 321 */               nData.clear();
/*     */               
/* 323 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 324 */               nElements.add(new MenuElement_HoverElement(nData));
/* 325 */               nData.clear();
/*     */             } 
/*     */             
/* 328 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ProvinceInWhichTheArmyWillBeStationed"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 329 */             nElements.add(new MenuElement_HoverElement(nData));
/* 330 */             nData.clear();
/*     */             
/* 332 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 337 */             if (InGame_RecruitNavy_NewArmy.iProvinceID != this.id && InGame_RecruitNavy_NewArmy.iProvinceID >= 0) {
/* 338 */               setText(Game.getProvince(InGame_RecruitNavy_NewArmy.iProvinceID).getProvinceName());
/* 339 */               this.id = InGame_RecruitNavy_NewArmy.iProvinceID;
/*     */             } 
/*     */             
/* 342 */             return super.getTextToDraw();
/*     */           }
/*     */ 
/*     */           
/*     */           public void setText(String sText) {
/* 347 */             super.setText(sText);
/*     */             
/*     */             try {
/* 350 */               int tWMax = 0;
/* 351 */               while (this.iTextWidth >= getWidth() - CFG.PADDING * 2 + this.maxIconWidth && getText().length() > 5 && ++tWMax < 100) {
/* 352 */                 setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */               }
/* 354 */             } catch (Exception ex) {
/* 355 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 361 */             if (this.id < 0) {
/* 362 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 365 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/*     */     
/* 369 */     menuElements.add(new ButtonStatsOnlyIMG(Images.information, buttonX + CFG.PADDING * 2 + rightW + leftW - buttonH - CFG.PADDING, buttonY, buttonH, buttonH)
/*     */         {
/*     */           public void actionElement() {
/* 372 */             InGame_RecruitNavy_NewArmy_Battlefield.hideShowMenu();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 377 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 378 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 380 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/* 381 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battle, CFG.PADDING, 0));
/* 382 */             nElements.add(new MenuElement_HoverElement(nData));
/* 383 */             nData.clear();
/*     */ 
/*     */             
/* 386 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ArmyComposition0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 387 */             nElements.add(new MenuElement_HoverElement(nData));
/* 388 */             nData.clear();
/*     */             
/* 390 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 391 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 392 */             nData.clear();
/*     */             
/* 394 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 395 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 396 */             nData.clear();
/*     */             
/* 398 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 399 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 400 */             nData.clear();
/*     */             
/* 402 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 403 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 404 */             nData.clear();
/*     */             
/* 406 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 407 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 408 */             nData.clear();
/*     */             
/* 410 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("SecondLine3"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 411 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 412 */             nData.clear();
/*     */             
/* 414 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 417 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 422 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("0", Images.gold, buttonX + backW + CFG.PADDING, buttonY, rightW - backW + CFG.PADDING, buttonH, maxIconWidth, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 430 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 431 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 433 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Cost"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 434 */             nElements.add(new MenuElement_HoverElement(nData));
/* 435 */             nData.clear();
/*     */             
/* 437 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitRegiments") + ": ", "" + InGame_RecruitNavy_NewArmy.iRegiments, Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 438 */             nElements.add(new MenuElement_HoverElement(nData));
/* 439 */             nData.clear();
/*     */             
/* 441 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", getText(), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 442 */             nElements.add(new MenuElement_HoverElement(nData));
/* 443 */             nData.clear();
/*     */             
/* 445 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 446 */             nElements.add(new MenuElement_HoverElement(nData));
/* 447 */             nData.clear();
/*     */             
/* 449 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(Game.player.iCivID).getCivName(), Game.player.iCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 450 */             nElements.add(new MenuElement_HoverElement(nData));
/* 451 */             nData.clear();
/*     */             
/* 453 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Treasury") + ": ", CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fGold), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 454 */             nElements.add(new MenuElement_HoverElement(nData));
/* 455 */             nData.clear();
/*     */             
/* 457 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 460 */     menuElements.add(new ButtonGame(Game.lang.get("CreateArmy"), CFG.FONT_REGULAR, -1, buttonX + CFG.PADDING + rightW, buttonY, leftW, buttonH, true)
/*     */         {
/*     */           public int getSFX() {
/* 463 */             return SoundsManager.SOUND_CREATE_ARMY;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 468 */             if (InGame_RecruitNavy_NewArmy.actionCreateNewArmy()) {
/* 469 */               MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_RecruitNavy_NewArmy.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_RecruitNavy_NewArmy.this.getMenuPosY(), getWidth(), getHeight())
/*     */                   {
/*     */                     public Color getColor() {
/* 472 */                       return DiplomacyManager.COLOR_WAR;
/*     */                     }
/*     */                   });
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 480 */             super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */             
/* 482 */             if (getIsHovered() || isActive) {
/* 483 */               oSB.setColor(MainMenu.sparksColors);
/* 484 */               MenuManager.sparksAnimationHover.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 485 */               oSB.setColor(Color.WHITE);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 491 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 492 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */             
/* 495 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Confirm"), Colors.HOVER_GOLD));
/* 496 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.regimentsLimit, CFG.PADDING, 0));
/* 497 */             nElements.add(new MenuElement_HoverElement(nData));
/* 498 */             nData.clear();
/*     */             
/* 500 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitRegiments") + ": ", "" + InGame_RecruitNavy_NewArmy.iRegiments, Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 501 */             nElements.add(new MenuElement_HoverElement(nData));
/* 502 */             nData.clear();
/*     */             
/* 504 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 505 */             nElements.add(new MenuElement_HoverElement(nData));
/* 506 */             nData.clear();
/*     */             
/* 508 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", "" + InGame_RecruitNavy_NewArmy.iCost, Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 509 */             nElements.add(new MenuElement_HoverElement(nData));
/* 510 */             nData.clear();
/*     */             
/* 512 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ", " + Game.lang.get("Manpower") + ": ", CFG.getNumberWithSpaces("" + (InGame_RecruitNavy_NewArmy.iRegiments * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE)), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 513 */             nElements.add(new MenuElement_HoverElement(nData));
/* 514 */             nData.clear();
/*     */             
/* 516 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", "" + CFG.getPrecision2(InGame_RecruitNavy_NewArmy.fMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 517 */             nElements.add(new MenuElement_HoverElement(nData));
/* 518 */             nData.clear();
/*     */             
/* 520 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 521 */             nElements.add(new MenuElement_HoverElement(nData));
/* 522 */             nData.clear();
/*     */             
/* 524 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(Game.player.iCivID).getCivName(), Game.player.iCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 525 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 526 */             nData.clear();
/*     */             
/* 528 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Treasury") + ": ", CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fGold), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 529 */             nElements.add(new MenuElement_HoverElement(nData));
/* 530 */             nData.clear();
/*     */             
/* 532 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpower), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 533 */             nElements.add(new MenuElement_HoverElement(nData));
/* 534 */             nData.clear();
/*     */             
/* 536 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 539 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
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
/* 584 */     buttonX = Images.boxTitleBORDERWIDTH;
/* 585 */     menuElements.add(InGame_RecruitNavy.getTitleFirstLine(buttonY, menuWidth, textTitleH));
/* 586 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 589 */     int tempAdded = 0;
/*     */     int i;
/* 591 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 592 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 593 */         if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(i)).Line == 0 && 
/* 594 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 595 */           tempAdded++;
/*     */           
/* 597 */           menuElements.add(new ButtonNavalUnit_03(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 600 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/* 601 */                   for (int i = InGame_RecruitNavy_NewArmy.createNewArmy.size() - 1; i >= 0; i--) {
/* 602 */                     if (((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).iUnitID == this.unitTypeID && ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).iArmyID == this.armyID) {
/* 603 */                       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 604 */                       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getPaddingIMG() + CFG.PADDING + iTranslateY, ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).textWidth + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 605 */                       oSB.setColor(Color.WHITE);
/* 606 */                       Renderer.drawText(oSB, CFG.FONT_BOLD, "" + ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).numOfRegiments, 
/* 607 */                           getPosX() + CFG.PADDING * 3 + iTranslateX, 
/* 608 */                           getPosY() + getPaddingIMG() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElement() {
/* 615 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 616 */                     for (int i = 0; i < 5; i++) {
/* 617 */                       InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 0));
/*     */                     }
/*     */                   } else {
/* 620 */                     InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 0));
/*     */                   } 
/* 622 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */                 public void actionElementPPM() {
/* 625 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 626 */                     for (int i = 0; i < 5; i++) {
/* 627 */                       InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/*     */                     }
/*     */                   } else {
/* 630 */                     InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/*     */                   } 
/* 632 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */               });
/*     */           
/* 636 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, true, "+", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY, CFG.BUTTON_HEIGHT - CFG.PADDING, (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 638 */                   InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/* 639 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible(); }
/*     */               });
/* 641 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, false, "-", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY + (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT - CFG.PADDING, (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 643 */                   InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/* 644 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */               });
/* 647 */           buttonY += ButtonNavalUnit_03.getTopH() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 653 */     if (tempAdded == 0) {
/* 654 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 655 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/* 657 */     tempAdded = 0;
/*     */ 
/*     */     
/* 660 */     menuElements.add(InGame_RecruitNavy.getTitleFirstLineSide(buttonY, menuWidth, textTitleH));
/* 661 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 663 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 664 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 665 */         if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(i)).Line == 1 && 
/* 666 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 667 */           tempAdded++;
/*     */           
/* 669 */           menuElements.add(new ButtonNavalUnit_03(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 672 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/* 673 */                   for (int i = InGame_RecruitNavy_NewArmy.createNewArmy.size() - 1; i >= 0; i--) {
/* 674 */                     if (((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).iUnitID == this.unitTypeID && ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).iArmyID == this.armyID) {
/* 675 */                       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 676 */                       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getPaddingIMG() + CFG.PADDING + iTranslateY, ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).textWidth + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 677 */                       oSB.setColor(Color.WHITE);
/* 678 */                       Renderer.drawText(oSB, CFG.FONT_BOLD, "" + ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).numOfRegiments, 
/* 679 */                           getPosX() + CFG.PADDING * 3 + iTranslateX, 
/* 680 */                           getPosY() + getPaddingIMG() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElement() {
/* 687 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 688 */                     for (int i = 0; i < 5; i++) {
/* 689 */                       InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 0));
/*     */                     }
/*     */                   } else {
/* 692 */                     InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 0));
/*     */                   } 
/* 694 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */                 public void actionElementPPM() {
/* 697 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 698 */                     for (int i = 0; i < 5; i++) {
/* 699 */                       InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/*     */                     }
/*     */                   } else {
/* 702 */                     InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/*     */                   } 
/* 704 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */               });
/*     */           
/* 708 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, true, "+", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY, CFG.BUTTON_HEIGHT - CFG.PADDING, (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 710 */                   InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/* 711 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible(); }
/*     */               });
/* 713 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, false, "-", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY + (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT - CFG.PADDING, (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 715 */                   InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/* 716 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */               });
/* 719 */           buttonY += ButtonNavalUnit_03.getTopH() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 725 */     if (tempAdded == 0) {
/* 726 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 727 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/* 729 */     tempAdded = 0;
/*     */ 
/*     */     
/* 732 */     menuElements.add(InGame_RecruitNavy.getTitleSecondLine(buttonY, menuWidth, textTitleH));
/* 733 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 735 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 736 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 737 */         if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(i)).Line > 1 && 
/* 738 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 739 */           tempAdded++;
/*     */           
/* 741 */           menuElements.add(new ButtonNavalUnit_03(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT, true)
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 744 */                   super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/* 745 */                   for (int i = InGame_RecruitNavy_NewArmy.createNewArmy.size() - 1; i >= 0; i--) {
/* 746 */                     if (((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).iUnitID == this.unitTypeID && ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).iArmyID == this.armyID) {
/* 747 */                       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.75F));
/* 748 */                       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getPaddingIMG() + CFG.PADDING + iTranslateY, ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).textWidth + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 749 */                       oSB.setColor(Color.WHITE);
/* 750 */                       Renderer.drawText(oSB, CFG.FONT_BOLD, "" + ((InGame_RecruitNavy_NewArmy.CreateNewArmy)InGame_RecruitNavy_NewArmy.createNewArmy.get(i)).numOfRegiments, 
/* 751 */                           getPosX() + CFG.PADDING * 3 + iTranslateX, 
/* 752 */                           getPosY() + getPaddingIMG() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */                 
/*     */                 public void actionElement() {
/* 759 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 760 */                     for (int i = 0; i < 5; i++) {
/* 761 */                       InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 0));
/*     */                     }
/*     */                   } else {
/* 764 */                     InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 0));
/*     */                   } 
/* 766 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */                 public void actionElementPPM() {
/* 769 */                   if (AA_KeyManager.CTRL_HOLD || AA_KeyManager.SHIFT_HOLD) {
/* 770 */                     for (int i = 0; i < 5; i++) {
/* 771 */                       InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/*     */                     }
/*     */                   } else {
/* 774 */                     InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/*     */                   } 
/* 776 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */               });
/*     */           
/* 780 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, true, "+", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY, CFG.BUTTON_HEIGHT - CFG.PADDING, (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 782 */                   InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/* 783 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible(); }
/*     */               });
/* 785 */           menuElements.add(new ButtonGame_Style_NewArmy(i, j, false, "-", CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT + CFG.PADDING, buttonY + (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2 + CFG.PADDING, CFG.BUTTON_HEIGHT - CFG.PADDING, (ButtonNavalUnit_03.getTopH() - CFG.PADDING) / 2, true) {
/*     */                 public void actionElement() {
/* 787 */                   InGame_RecruitNavy_NewArmy.this.updateCreateNewArmy(getValue1(), getValue2(), (getCurrent() == 1));
/* 788 */                   InGame_RecruitNavy_NewArmy_Battlefield.rebuildMenuIfVisible();
/*     */                 }
/*     */               });
/* 791 */           buttonY += ButtonNavalUnit_03.getTopH() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 797 */     if (tempAdded == 0) {
/* 798 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 799 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/* 801 */     tempAdded = 0;
/*     */ 
/*     */     
/* 804 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 806 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 808 */     HOVER_POSX = menuX + menuWidth + CFG.PADDING;
/*     */     
/* 810 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("CreateNewArmy"), Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(Game.player.iCivID), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 813 */             return InGame_RecruitNavy_NewArmy.lTime;
/*     */           }
/*     */         }, menuX, menuY, menuWidth, menuHeight, menuElements, true, true);
/*     */     
/* 817 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 822 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 823 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 826 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 827 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 828 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 830 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar()) {
/* 831 */       oSB.setColor(InGame_RecruitNavy.sparksColor);
/* 832 */       InGame_RecruitNavy.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Images.sparkHeight, false, true);
/* 833 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 836 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 841 */     super.setVisible(visible);
/* 842 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 844 */     if (!visible) {
/* 845 */       Game.menuManager.setVisibleInGame_RecruitArmy_Battlefield(false);
/*     */       
/* 847 */       if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/* 848 */         Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 855 */     super.actionCloseMenu();
/*     */     
/* 857 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NEW_ARMY_CHOOSE_PROVINCE) {
/* 858 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final boolean actionCreateNewArmy() {
/* 863 */     boolean out = false;
/*     */     
/* 865 */     if (createNewArmy.size() > 0) {
/* 866 */       if (iProvinceID >= 0) {
/* 867 */         if (!NavalArmyManager.isCoastalOrSeaProvince(iProvinceID)) {
/* 868 */           Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/* 869 */           return false;
/*     */         }
/*     */         
/* 872 */         if (Game.getCiv(Game.player.iCivID).getNumOfProvinces() > 0) {
/* 873 */           String sKey = CFG.extraRandomTag();
/*     */           
/* 875 */           (Game.getCiv(Game.player.iCivID)).lCreateNewArmy.put(sKey, Integer.valueOf(iProvinceID));
/*     */           
/* 877 */           M_CreateNewArmy.serializeCommand(Game.player.iCivID, iProvinceID, sKey);
/*     */           
/* 879 */           List<Integer> tProvinces = new ArrayList<>();
/* 880 */           for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 881 */             int provinceID = Game.getCiv(Game.player.iCivID).getProvinceID(i);
/* 882 */             if (!Game.getProvince(provinceID).isOccupied() && NavalArmyManager.isCoastalOrSeaProvince(provinceID)) {
/* 883 */               tProvinces.add(Integer.valueOf(provinceID));
/*     */             }
/*     */           } 
/* 886 */           int tProvincesSize = tProvinces.size();
/*     */           
/* 888 */           if (tProvincesSize > 0) {
/* 889 */             for (int j = 0, iSize = createNewArmy.size(); j < iSize; j++) {
/* 890 */               for (int k = 0; k < ((CreateNewArmy)createNewArmy.get(j)).numOfRegiments; k++) {
/* 891 */                 Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(((Integer)tProvinces.get(Game.oR.nextInt(tProvincesSize))).intValue(), NavalArmyManager.getArmyManagerUnitTypeID(((CreateNewArmy)createNewArmy.get(j)).iUnitID), ((CreateNewArmy)createNewArmy.get(j)).iArmyID, sKey));
/*     */               }
/*     */             } 
/*     */             
/* 895 */             Game.menuManager.addToastGold(Game.lang.get("Done"), Game_Calendar.IMG_MANPOWER);
/* 896 */             out = true;
/*     */           } else {
/*     */             
/* 899 */             Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince") + ": " + Game.lang.get("PortCity"), Images.provinces);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 898 */         Game.menuManager.addToast_Error(Game.lang.get("ChooseAProvince"), Images.provinces);
/*     */       } 
/*     */     } else {
/*     */       
/* 902 */       Game.menuManager.addToast_Error(Game.lang.get("Army") + ": " + iRegiments, Game_Calendar.IMG_MANPOWER);
/*     */     } 
/*     */     
/* 905 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\RecruitArmy\InGame_RecruitNavy_NewArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
