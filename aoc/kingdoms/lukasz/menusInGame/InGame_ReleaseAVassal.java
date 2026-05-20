/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_ReleaseVassal;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ReleaseAVassal
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  45 */   public static long lTime = 0L;
/*     */ 
/*     */ 
/*     */   
/*  49 */   public static ReleaseVassalData releaseVassalData = new ReleaseVassalData();
/*     */   
/*     */   public static class ReleaseVassalData {
/*     */     public int iLordID;
/*     */     public int iCivID;
/*  54 */     public List<Integer> lProvinces = new ArrayList<>();
/*     */     
/*     */     public boolean playAsVassal = false;
/*     */     public boolean changeGovernment = true;
/*     */     public boolean changeReligion = true;
/*     */     public boolean liberateVassal = false;
/*     */     
/*     */     public ReleaseVassalData() {}
/*     */     
/*     */     public ReleaseVassalData(int iLordID, int iCivID) {
/*  64 */       this.iLordID = iLordID;
/*  65 */       this.iCivID = iCivID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void buildData(int lordCivID, int vassalCivID) {
/*  70 */     releaseVassalData = new ReleaseVassalData(lordCivID, vassalCivID);
/*  71 */     releaseVassalData.lProvinces = Game.getVassalsToRelease_Provinces(lordCivID, vassalCivID);
/*     */   }
/*     */   public static void buildData_MapMode(int lordCivID, int vassalCivID) {
/*     */     int i;
/*  75 */     for (i = 0; i < Game.getCiv(lordCivID).getNumOfProvinces(); i++) {
/*  76 */       (Game.getProvince(Game.getCiv(lordCivID).getProvinceID(i))).peaceTreatyIsTaken = false;
/*     */     }
/*     */     
/*  79 */     for (i = 0; i < releaseVassalData.lProvinces.size(); i++) {
/*  80 */       (Game.getProvince(((Integer)releaseVassalData.lProvinces.get(i)).intValue())).peaceTreatyIsTaken = true;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void addProvince(int provinceID) {
/*  85 */     if (Game.getProvince(provinceID).getCivID() == releaseVassalData.iLordID) {
/*  86 */       for (int i = 0; i < releaseVassalData.lProvinces.size(); i++) {
/*  87 */         if (((Integer)releaseVassalData.lProvinces.get(i)).intValue() == provinceID) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  92 */       releaseVassalData.lProvinces.add(Integer.valueOf(provinceID));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void removeProvince(int provinceID) {
/*  97 */     for (int i = 0; i < releaseVassalData.lProvinces.size(); i++) {
/*  98 */       if (((Integer)releaseVassalData.lProvinces.get(i)).intValue() == provinceID) {
/*  99 */         releaseVassalData.lProvinces.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InGame_ReleaseAVassal() {
/* 109 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/* 111 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/* 112 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/* 114 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/* 116 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/* 117 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/* 119 */     int buttonY = 0;
/* 120 */     int buttonX = paddingLeft;
/* 121 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT;
/*     */     
/* 123 */     menuElements.add(new Text_Title_v2Center(Game.getCiv(releaseVassalData.iCivID).getCivName(), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 124 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 126 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/* 128 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 129 */           .get("Provinces") + ": ", 
/* 130 */           CFG.getNumberWithSpaces("" + releaseVassalData.lProvinces.size()), Images.provinces, buttonX, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 136 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */         });
/* 139 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 141 */     long tPop = 0L;
/* 142 */     for (int i = 0; i < releaseVassalData.lProvinces.size(); i++) {
/* 143 */       tPop += Game.getProvince(((Integer)releaseVassalData.lProvinces.get(i)).intValue()).getPopulationTotal();
/*     */     }
/* 145 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 146 */           .get("Population") + ": ", 
/* 147 */           CFG.getNumberWithSpaces("" + tPop), Images.population, buttonX, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 153 */             return Colors.COLOR_POPULATION;
/*     */           }
/*     */         });
/* 156 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 158 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("GovernmentChange"), releaseVassalData.changeGovernment ? Images.v : Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 2, 0)
/*     */         {
/*     */           public void actionElement() {
/* 161 */             InGame_ReleaseAVassal.releaseVassalData.changeGovernment = !InGame_ReleaseAVassal.releaseVassalData.changeGovernment;
/*     */             
/* 163 */             setImageID(InGame_ReleaseAVassal.releaseVassalData.changeGovernment ? Images.v : Images.x);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 168 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 169 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 171 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("GovernmentChange"), Colors.HOVER_GOLD));
/* 172 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/* 173 */             nElements.add(new MenuElement_HoverElement(nData));
/* 174 */             nData.clear();
/*     */             
/* 176 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 179 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 181 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("DemandReligionConversion"), releaseVassalData.changeReligion ? Images.v : Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 2, 0)
/*     */         {
/*     */           public void actionElement() {
/* 184 */             InGame_ReleaseAVassal.releaseVassalData.changeReligion = !InGame_ReleaseAVassal.releaseVassalData.changeReligion;
/*     */             
/* 186 */             setImageID(InGame_ReleaseAVassal.releaseVassalData.changeReligion ? Images.v : Images.x);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 191 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 192 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 194 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DemandReligionConversion"), Colors.HOVER_GOLD));
/* 195 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */             nData.clear();
/*     */             
/* 199 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 202 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 204 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get(Game_Ages.getLiberateAVassal()), releaseVassalData.liberateVassal ? Images.v : Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 2, 0)
/*     */         {
/*     */           public void actionElement() {
/* 207 */             InGame_ReleaseAVassal.releaseVassalData.liberateVassal = !InGame_ReleaseAVassal.releaseVassalData.liberateVassal;
/*     */             
/* 209 */             setImageID(InGame_ReleaseAVassal.releaseVassalData.liberateVassal ? Images.v : Images.x);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 214 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 215 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 217 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getLiberateAVassal()), Colors.HOVER_GOLD));
/* 218 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 219 */             nElements.add(new MenuElement_HoverElement(nData));
/* 220 */             nData.clear();
/*     */             
/* 222 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 225 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 227 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get(Game_Ages.getPlayAsAReleasedVassal()), releaseVassalData.playAsVassal ? Images.v : Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 2, 0)
/*     */         {
/*     */           public void actionElement() {
/* 230 */             InGame_ReleaseAVassal.releaseVassalData.playAsVassal = !InGame_ReleaseAVassal.releaseVassalData.playAsVassal;
/*     */             
/* 232 */             setImageID(InGame_ReleaseAVassal.releaseVassalData.playAsVassal ? Images.v : Images.x);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 237 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 238 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 240 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getPlayAsAReleasedVassal()), Colors.HOVER_GOLD));
/* 241 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 242 */             nElements.add(new MenuElement_HoverElement(nData));
/* 243 */             nData.clear();
/*     */             
/* 245 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 248 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 250 */     menuElements.add(new ButtonGame_Image(Game.lang.get(Game_Ages.getReleaseAVassal()), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2, true, Images.vassal)
/*     */         {
/*     */           public void actionElement() {
/*     */             if (M_ReleaseVassal.applyReleaseVassal(InGame_ReleaseAVassal.releaseVassalData, false)) {
/*     */               return;
/*     */             }
/* 253 */             if (InGame_ReleaseAVassal.releaseVassalData.lProvinces.size() > 0) {
/* 254 */               if (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getNumOfProvinces() > 0) {
/* 255 */                 Game.menuManager.addToast_Error(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCivName() + ": " + Game.lang.get("Provinces") + ": " + Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getNumOfProvinces(), Images.provinces);
/*     */                 return;
/*     */               } 
/*     */               int i;
/* 259 */               for (i = InGame_ReleaseAVassal.releaseVassalData.lProvinces.size() - 1; i >= 0; i--) {
/* 260 */                 if (Game.getProvince(((Integer)InGame_ReleaseAVassal.releaseVassalData.lProvinces.get(i)).intValue()).getCivID() == InGame_ReleaseAVassal.releaseVassalData.iLordID) {
/* 261 */                   Game.getProvince(((Integer)InGame_ReleaseAVassal.releaseVassalData.lProvinces.get(i)).intValue()).setCivID(InGame_ReleaseAVassal.releaseVassalData.iCivID);
/*     */                 }
/*     */               } 
/*     */               
/* 265 */               if (InGame_ReleaseAVassal.releaseVassalData.liberateVassal) {
/* 266 */                 Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).setPuppetOfCivID(InGame_ReleaseAVassal.releaseVassalData.iCivID);
/*     */               } else {
/*     */                 
/* 269 */                 Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).setPuppetOfCivID(InGame_ReleaseAVassal.releaseVassalData.iLordID);
/*     */               } 
/*     */               
/* 272 */               if ((Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID)).fGold < 25.0F) {
/* 273 */                 (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID)).fGold = 25.0F;
/*     */               }
/*     */               
/* 276 */               if ((Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID)).fLegacy < 25.0F) {
/* 277 */                 (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID)).fLegacy = 25.0F;
/*     */               }
/*     */               
/* 280 */               if ((Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID)).fDiplomacy < 25.0F) {
/* 281 */                 (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID)).fDiplomacy = 25.0F;
/*     */               }
/*     */               
/*     */               try {
/* 285 */                 for (i = 0; i < (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID)).lTechResearched.size(); i++) {
/* 286 */                   if (((Boolean)(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID)).lTechResearched.get(i)).booleanValue() && 
/* 287 */                     !Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getTechResearched(i)) {
/* 288 */                     Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID).addTechnology(i, true);
/*     */                   }
/*     */                 }
/*     */               
/* 292 */               } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */               
/* 296 */               if (InGame_ReleaseAVassal.releaseVassalData.changeReligion && 
/* 297 */                 Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getReligionID() != Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID).getReligionID()) {
/* 298 */                 Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).setReligionID_UpdateBonuses(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID).getReligionID());
/*     */               }
/*     */ 
/*     */               
/* 302 */               if (InGame_ReleaseAVassal.releaseVassalData.changeGovernment && 
/* 303 */                 Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getIdeologyID() != Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID).getIdeologyID()) {
/* 304 */                 Game.addSimpleTask(new Game.SimpleTask("changeGovernmentType" + InGame_ReleaseAVassal.releaseVassalData.iCivID + "_" + Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID).getIdeologyID(), InGame_ReleaseAVassal.releaseVassalData.iCivID, Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iLordID).getIdeologyID())
/*     */                     {
/*     */                       public void update() {
/* 307 */                         Game.ideologiesManager.changeGovernmentType(this.id, this.id2, true);
/*     */                         
/* 309 */                         (Game.getCiv(this.id)).fGold += GameValues.government.CHANGE_GOVERNMENT_COST;
/* 310 */                         (Game.getCiv(this.id)).fLegacy += GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY;
/*     */                       }
/*     */                     });
/*     */               }
/*     */ 
/*     */               
/* 316 */               if (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCapitalProvinceID()).getCivID() != InGame_ReleaseAVassal.releaseVassalData.iCivID) {
/* 317 */                 Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).moveCapital_ToLargestProvince();
/*     */               
/*     */               }
/* 320 */               else if (Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCapitalProvinceID()).getCivID() == InGame_ReleaseAVassal.releaseVassalData.iCivID) {
/* 321 */                 Game.getProvince(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCapitalProvinceID()).setIsCapital(true);
/*     */               } 
/*     */ 
/*     */               
/* 325 */               if (InGame_ReleaseAVassal.releaseVassalData.playAsVassal) {
/* 326 */                 Game.player.iCivID = InGame_ReleaseAVassal.releaseVassalData.iCivID;
/*     */                 
/* 328 */                 NewGame.clearPlayerData();
/*     */                 
/* 330 */                 Game.player.currSituation.updateCurrentSituation();
/* 331 */                 ProvinceDrawArmy.updateArmyImgID();
/*     */                 
/* 333 */                 Game.menuManager.rebuildInGame_Right();
/* 334 */                 Game.menuManager.rebuildInGame_Wars();
/* 335 */                 Game.menuManager.rebuildInGame_Messages();
/* 336 */                 Game.menuManager.rebuildInGame_Notifications();
/*     */               } 
/*     */               
/* 339 */               CivilizationRanking.buildCivilizationRanking();
/*     */               
/* 341 */               InGame_Info.iCivID = InGame_ReleaseAVassal.releaseVassalData.iLordID;
/* 342 */               InGame_Info.iCivID2 = InGame_ReleaseAVassal.releaseVassalData.iCivID;
/*     */               
/* 344 */               Game.menuManager.rebuildInGame_Info(InGame_ReleaseAVassal.releaseVassalData.liberateVassal ? Game.lang.get("Liberation") : Game.lang.get(Game_Ages.getVassal()), Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getCivName());
/* 345 */               InGame_Info.imgID = Images.infoCrown;
/*     */               
/* 347 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/* 349 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELEASE_VASSAL) {
/* 350 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */               }
/*     */ 
/*     */               
/* 354 */               if (!Game.menuManager.getVisibleInGame_Court()) {
/* 355 */                 InGame.action1();
/*     */               }
/*     */             } else {
/*     */               
/* 359 */               Game.menuManager.addToast_Error(Game.lang.get("Provinces") + ": " + InGame_ReleaseAVassal.releaseVassalData.lProvinces.size(), Images.provinces);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 365 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 366 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 368 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getReleaseAVassal()), Colors.HOVER_GOLD));
/* 369 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 370 */             nElements.add(new MenuElement_HoverElement(nData));
/* 371 */             nData.clear();
/*     */             
/* 373 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 376 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 378 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Provinces"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 379 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 381 */     int r0W0 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.25F);
/* 382 */     int r0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.5F);
/*     */     
/* 384 */     int buttonHProvince = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 386 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Reset"), Images.provinces, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 2, 0)
/*     */         {
/*     */           public void actionElement() {
/* 389 */             for (int i = 0; i < InGame_ReleaseAVassal.releaseVassalData.lProvinces.size(); i++) {
/* 390 */               (Game.getProvince(((Integer)InGame_ReleaseAVassal.releaseVassalData.lProvinces.get(i)).intValue())).peaceTreatyIsTaken = false;
/*     */             }
/*     */             
/* 393 */             InGame_ReleaseAVassal.releaseVassalData.lProvinces.clear();
/*     */             
/* 395 */             Game.menuManager.addToastPositive("", Game.lang.get("Done"), Images.v);
/*     */             
/* 397 */             Game.menuManager.rebuildInGame_ReleaseAVassal_SavePos();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 402 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 403 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 405 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Reset"), Colors.HOVER_GOLD));
/* 406 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 407 */             nElements.add(new MenuElement_HoverElement(nData));
/* 408 */             nData.clear();
/*     */             
/* 410 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 413 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 415 */     for (int j = 0; j < releaseVassalData.lProvinces.size(); j++) {
/* 416 */       menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)releaseVassalData.lProvinces.get(j)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)releaseVassalData.lProvinces.get(j)).intValue())
/*     */           {
/*     */             public int getFlagID() {
/* 419 */               return InGame_ReleaseAVassal.releaseVassalData.iCivID;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 424 */               Game.mapCoords.centerToProvinceID(getCurrent());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 429 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 430 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 432 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CenterToProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 433 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.center, CFG.PADDING, 0));
/* 434 */               nElements.add(new MenuElement_HoverElement(nData));
/* 435 */               nData.clear();
/*     */               
/* 437 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 440 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setTypeOfElement(MenuElement_Type.BUTTON);
/* 441 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 443 */       menuElements.add(new Text_StaticBG_ID_Special(CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)releaseVassalData.lProvinces.get(j)).intValue()).getPopulationTotal()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W0, buttonH, ((Integer)releaseVassalData.lProvinces.get(j)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 446 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 447 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 449 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 450 */               nElements.add(new MenuElement_HoverElement(nData));
/* 451 */               nData.clear();
/*     */               
/* 453 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 458 */               return Colors.getColorPopulation(isActive, getIsHovered());
/*     */             }
/*     */           });
/* 461 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 463 */       menuElements.add(new Text_StaticBG_ID_Special(Game.lang.get("Remove"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W0, buttonH, ((Integer)releaseVassalData.lProvinces.get(j)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 466 */               InGame_ReleaseAVassal.removeProvince(getCurrent());
/* 467 */               (Game.getProvince(getCurrent())).peaceTreatyIsTaken = false;
/*     */               
/* 469 */               Game.menuManager.rebuildInGame_ReleaseAVassal_SavePos();
/*     */               
/* 471 */               Game.menuManager.addToastPositive("", Game.lang.get("Removed"), Images.x);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 476 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 477 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 479 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Remove"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 480 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.x, CFG.PADDING, 0));
/* 481 */               nElements.add(new MenuElement_HoverElement(nData));
/* 482 */               nData.clear();
/*     */               
/* 484 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 487 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 489 */       buttonX = paddingLeft;
/* 490 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 494 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 496 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 498 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get(Game_Ages.getVassal()), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 501 */             return InGame_ReleaseAVassal.lTime;
/*     */           }
/*     */         }, menuX, menuY, menuWidth, menuHeight, menuElements, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 508 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 509 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 512 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 513 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 514 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 516 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 521 */     super.setVisible(visible);
/* 522 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 524 */     if (!visible) {
/* 525 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 531 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/* 532 */     super.actionCloseMenu();
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_ReleaseAVassal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
