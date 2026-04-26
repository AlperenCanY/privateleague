/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonSiegeTime;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Loot;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Siege;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ProvinceSiege
/*     */   extends Menu
/*     */ {
/*  43 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*     */   
/*     */   public static int iProvinceID;
/*     */   
/*     */   public static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*     */   
/*  50 */   public int imageOverID = 0;
/*     */   
/*     */   public InGame_ProvinceSiege() {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  56 */     int titleHeight = ImageManager.getImage(Images.title530).getHeight();
/*     */     
/*  58 */     int menuWidth = ImageManager.getImage(Images.title530).getWidth() - Images.boxTitleBORDERWIDTH;
/*  59 */     int menuMinHeight = ImageManager.getImage(Images.armyCampOver0).getHeight();
/*  60 */     int menuHeight = 240;
/*     */     
/*  62 */     int menuX = 0;
/*  63 */     int menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/*  65 */     int buttonYPadding = CFG.PADDING;
/*  66 */     int generalPadding = CFG.PADDING * 3;
/*  67 */     int buttonY = CFG.PADDING;
/*     */     
/*  69 */     if (Game.getProvince(iProvinceID).getFortLevel() == 0) {
/*  70 */       switch (iProvinceID % 3) {
/*     */         case 0:
/*  72 */           this.imageOverID = Images.siegeOver0;
/*     */           break;
/*     */         case 1:
/*  75 */           this.imageOverID = Images.siegeOver1;
/*     */           break;
/*     */         default:
/*  78 */           this.imageOverID = Images.siegeOver2;
/*     */           break;
/*     */       } 
/*     */     } else {
/*  82 */       switch (iProvinceID % 3) {
/*     */         case 0:
/*  84 */           this.imageOverID = Images.siegeOverFort0;
/*     */           break;
/*     */         case 1:
/*  87 */           this.imageOverID = Images.siegeOverFort1;
/*     */           break;
/*     */         default:
/*  90 */           this.imageOverID = Images.siegeOverFort2;
/*     */           break;
/*     */       } 
/*     */     
/*     */     } 
/*  95 */     int maxWidth = ImageManager.getImage(Images.siege).getWidth() + CFG.PADDING * 4;
/*     */     
/*  97 */     int tempTitlePaddingY = CFG.PADDING;
/*  98 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  99 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/* 101 */     int numOfSoldiers = 0;
/* 102 */     int iSiegeCivID = 0;
/* 103 */     int tempSiegeArmy = 0;
/* 104 */     float dailySiegeProgress = SiegeManager.getDailySiegeProgress(iProvinceID);
/*     */     
/* 106 */     if (Game.getProvince(iProvinceID).isOccupied()) {
/* 107 */       for (int j = 0; j < Game.getProvince(iProvinceID).getArmySize(); j++) {
/* 108 */         if (DiplomacyManager.isAtWar(Game.getProvinceData(iProvinceID).getOccupiedByCivID(), (Game.getProvince(iProvinceID).getArmy(j)).civID)) {
/* 109 */           numOfSoldiers += (Game.getProvince(iProvinceID).getArmy(j)).iArmy;
/*     */           
/* 111 */           if (iSiegeCivID == 0 || (Game.getProvince(iProvinceID).getArmy(j)).iArmy > tempSiegeArmy) {
/* 112 */             tempSiegeArmy = (Game.getProvince(iProvinceID).getArmy(j)).iArmy;
/* 113 */             iSiegeCivID = (Game.getProvince(iProvinceID).getArmy(j)).civID;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 119 */       for (int j = 0; j < Game.getProvince(iProvinceID).getArmySize(); j++) {
/* 120 */         if (DiplomacyManager.isAtWar(Game.getProvince(iProvinceID).getCivID(), (Game.getProvince(iProvinceID).getArmy(j)).civID)) {
/* 121 */           numOfSoldiers += (Game.getProvince(iProvinceID).getArmy(j)).iArmy;
/*     */           
/* 123 */           if (iSiegeCivID == 0 || (Game.getProvince(iProvinceID).getArmy(j)).iArmy > tempSiegeArmy) {
/* 124 */             tempSiegeArmy = (Game.getProvince(iProvinceID).getArmy(j)).iArmy;
/* 125 */             iSiegeCivID = (Game.getProvince(iProvinceID).getArmy(j)).civID;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 132 */     menuElements.add(new ButtonFlag_Diplomacy(iSiegeCivID, paddingLeft + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/* 133 */     menuElements.add(new ButtonFlag_Diplomacy(Game.getProvince(iProvinceID).isOccupied() ? Game.getProvinceData(iProvinceID).getOccupiedByCivID() : Game.getProvince(iProvinceID).getCivID(), menuWidth - paddingLeft - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*     */ 
/*     */     
/* 136 */     menuElements.add(new TextIcon_Siege(Game.lang.get("Progress") + ": ", iProvinceID, Images.siege, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public void buildElementHover() {
/* 139 */             this.menuElementHover = InGame_ProvinceSiege.getHoverSiege(this.iProvinceID);
/*     */           }
/*     */         });
/*     */     
/* 143 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 145 */     menuElements.add(new ButtonSiegeTime("", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 146 */     buttonY += CFG.PADDING;
/*     */     
/* 148 */     int buttonW = CFG.BUTTON_HEIGHT;
/* 149 */     int buttonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/* 150 */     int buttonH2 = CFG.BUTTON_HEIGHT;
/*     */     
/* 152 */     menuElements.add(new TextIcon2("" + Game.getProvince(iProvinceID).getFortLevel(), Images.fort, menuWidth - paddingLeft - buttonW, ImageManager.getImage(this.imageOverID).getHeight() - paddingLeft - buttonH2, buttonW, buttonH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 155 */             this.menuElementHover = InGame_ProvinceInfo.getHoverFort(InGame_ProvinceSiege.iProvinceID, false);
/*     */           }
/*     */         });
/*     */     
/* 159 */     menuElements.add(new ButtonStatsRectIMG_Loot("", Images.loot, menuWidth - paddingLeft - buttonW, ImageManager.getImage(this.imageOverID).getHeight() - paddingLeft - buttonH2 - CFG.PADDING - CFG.TEXT_HEIGHT + CFG.PADDING * 4, buttonW, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ImageManager.getImage(Images.fort).getWidth(), iProvinceID)
/*     */         {
/*     */           public void buildElementHover() {
/* 162 */             this.menuElementHover = InGame_ProvinceInfo.getHoverLoot(InGame_ProvinceSiege.iProvinceID, false);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 167 */     menuElements.add(new TextIcon2("" + CFG.getShortNumber(numOfSoldiers), Game_Calendar.IMG_MANPOWER, paddingLeft, ImageManager.getImage(this.imageOverID).getHeight() - paddingLeft - buttonH2, buttonW, buttonH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 170 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 171 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 173 */             int numOfSoldiers = 0;
/*     */             
/* 175 */             if (Game.getProvince(InGame_ProvinceSiege.iProvinceID).isOccupied()) {
/* 176 */               for (int i = 0; i < Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmySize(); i++) {
/* 177 */                 if (DiplomacyManager.isAtWar(Game.getProvinceData(InGame_ProvinceSiege.iProvinceID).getOccupiedByCivID(), (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).civID)) {
/* 178 */                   numOfSoldiers += (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).iArmy;
/*     */                 }
/*     */               } 
/*     */             } else {
/* 182 */               for (int i = 0; i < Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmySize(); i++) {
/* 183 */                 if (DiplomacyManager.isAtWar(Game.getProvince(InGame_ProvinceSiege.iProvinceID).getCivID(), (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).civID)) {
/* 184 */                   numOfSoldiers += (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).iArmy;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/* 189 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BesiegingSoldiers") + ": ", CFG.FONT_BOLD));
/* 190 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getNumberWithSpaces("" + numOfSoldiers), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 191 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 192 */             nElements.add(new MenuElement_HoverElement(nData));
/* 193 */             nData.clear();
/*     */             
/* 195 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */             nData.clear();
/*     */             
/* 199 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DailySiegeProgress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 200 */             nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(SiegeManager.getDailySiegeProgress(InGame_ProvinceSiege.iProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 201 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 202 */             nElements.add(new MenuElement_HoverElement(nData));
/* 203 */             nData.clear();
/*     */             
/* 205 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 206 */             nElements.add(new MenuElement_HoverElement(nData));
/* 207 */             nData.clear();
/*     */             
/* 209 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DailySiegeProgressIsTheSumOfTheSiegeAbilitiesOfAllUnitsInvolvedInTheSiege"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 210 */             nElements.add(new MenuElement_HoverElement(nData));
/* 211 */             nData.clear();
/*     */             
/* 213 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 218 */     menuElements.add(new TextIcon2("+" + CFG.getPrecision2(dailySiegeProgress, 100), Images.siege, paddingLeft + buttonW + CFG.PADDING, ImageManager.getImage(this.imageOverID).getHeight() - paddingLeft - buttonH2, buttonW, buttonH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 221 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 222 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 224 */             int numOfSoldiers = 0;
/*     */             
/* 226 */             if (Game.getProvince(InGame_ProvinceSiege.iProvinceID).isOccupied()) {
/* 227 */               for (int i = 0; i < Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmySize(); i++) {
/* 228 */                 if (DiplomacyManager.isAtWar(Game.getProvinceData(InGame_ProvinceSiege.iProvinceID).getOccupiedByCivID(), (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).civID)) {
/* 229 */                   numOfSoldiers += (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).iArmy;
/*     */                 }
/*     */               } 
/*     */             } else {
/* 233 */               for (int i = 0; i < Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmySize(); i++) {
/* 234 */                 if (DiplomacyManager.isAtWar(Game.getProvince(InGame_ProvinceSiege.iProvinceID).getCivID(), (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).civID)) {
/* 235 */                   numOfSoldiers += (Game.getProvince(InGame_ProvinceSiege.iProvinceID).getArmy(i)).iArmy;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/* 240 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BesiegingSoldiers") + ": ", CFG.FONT_BOLD));
/* 241 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getNumberWithSpaces("" + numOfSoldiers), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 242 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 243 */             nElements.add(new MenuElement_HoverElement(nData));
/* 244 */             nData.clear();
/*     */             
/* 246 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 247 */             nElements.add(new MenuElement_HoverElement(nData));
/* 248 */             nData.clear();
/*     */             
/* 250 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DailySiegeProgress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 251 */             nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(SiegeManager.getDailySiegeProgress(InGame_ProvinceSiege.iProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 252 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 253 */             nElements.add(new MenuElement_HoverElement(nData));
/* 254 */             nData.clear();
/*     */             
/* 256 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 257 */             nElements.add(new MenuElement_HoverElement(nData));
/* 258 */             nData.clear();
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DailySiegeProgressIsTheSumOfTheSiegeAbilitiesOfAllUnitsInvolvedInTheSiege"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 261 */             nElements.add(new MenuElement_HoverElement(nData));
/* 262 */             nData.clear();
/*     */             
/* 264 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 269 */     buttonY = 0;
/* 270 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 271 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 272 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 276 */     menuHeight = Math.max(menuMinHeight, buttonY);
/* 277 */     menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/* 279 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 281 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("SiegeOf", Game.getProvince(iProvinceID).getProvinceName()), false, false, Images.title530)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 284 */             super.draw(oSB, nPosX, nPosY, nWidth + Images.boxTitleBORDERWIDTH, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 289 */             return InGame_ProvinceSiege.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */ 
/*     */     
/* 294 */     ProvinceDraw.buildSiegeLines(iProvinceID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 299 */     DiplomacyManager.updateInAnimation();
/*     */     
/* 301 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 302 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/* 303 */       iTranslateY += (int)(CFG.BUTTON_HEIGHT / 2.0F - (CFG.BUTTON_HEIGHT / 2) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     } 
/*     */     
/* 306 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 307 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + CFG.PADDING, false, Images.insideTop530, Images.insideBot530);
/* 308 */     ImageManager.getImage(this.imageOverID).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(this.imageOverID).getHeight()));
/*     */     
/* 310 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/* 311 */     ImageManager.getImage(this.imageOverID).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * Game.getProvince(iProvinceID).getSiegeProgress()), Math.min(getHeight(), ImageManager.getImage(this.imageOverID).getHeight()));
/* 312 */     oSB.setColor(Color.WHITE);
/*     */     
/* 314 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/* 315 */     sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - Images.sparkHeight + iTranslateY, getWidth(), Images.sparkHeight);
/* 316 */     oSB.setColor(Color.WHITE);
/*     */     
/* 318 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 320 */     if (!Game.getProvinceData4(iProvinceID).isUnderSiege()) {
/* 321 */       Game.menuManager.setVisibleInGame_Siege(false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 327 */     super.setVisible(visible);
/* 328 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 330 */     if (!visible) {
/* 331 */       ProvinceDraw.clearSiegeLines();
/*     */     }
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverSiege(int nProvinceID) {
/* 336 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 337 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 339 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SiegeProgress") + ": ", CFG.FONT_BOLD));
/* 340 */     nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(Game.getProvince(nProvinceID).getSiegeProgress() * 100.0F, 1) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 341 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.siege, CFG.PADDING, 0));
/* 342 */     nElements.add(new MenuElement_HoverElement(nData));
/* 343 */     nData.clear();
/*     */     
/* 345 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 346 */     nElements.add(new MenuElement_HoverElement(nData));
/* 347 */     nData.clear();
/*     */     
/* 349 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Progress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 350 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvinceData4(nProvinceID).getSiegeProgress(), 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 351 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 352 */     nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL));
/* 353 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(nProvinceID).getFortDefense(), 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 354 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_FORT_DEFENSE, CFG.PADDING, 0));
/* 355 */     nElements.add(new MenuElement_HoverElement(nData));
/* 356 */     nData.clear();
/*     */     
/* 358 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 359 */     nElements.add(new MenuElement_HoverElement(nData));
/* 360 */     nData.clear();
/*     */     
/* 362 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DailySiegeProgress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 363 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(SiegeManager.getDailySiegeProgress(nProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 364 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 365 */     nElements.add(new MenuElement_HoverElement(nData));
/* 366 */     nData.clear();
/*     */     
/* 368 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Max") + ": ", CFG.FONT_REGULAR_SMALL));
/* 369 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.siege.SIEGE_MAX_PROGRESS, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 370 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 371 */     nElements.add(new MenuElement_HoverElement(nData));
/* 372 */     nData.clear();
/*     */ 
/*     */     
/* 375 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 376 */     nElements.add(new MenuElement_HoverElement(nData));
/* 377 */     nData.clear();
/*     */     
/* 379 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("TheSiegeEndsWhenTheProgressReachesTheProvincesDefense"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 380 */     nElements.add(new MenuElement_HoverElement(nData));
/* 381 */     nData.clear();
/*     */     
/* 383 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 384 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(nProvinceID).getFortDefense(), 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 385 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_FORT_DEFENSE, CFG.PADDING, 0));
/* 386 */     nElements.add(new MenuElement_HoverElement(nData));
/* 387 */     nData.clear();
/*     */     
/* 389 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(" = " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_DEFAULT, 100) + " + " + Game.lang.get("DefenseLevel") + " * " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_FORT_LVL, 100) + " + " + Game.lang.get("LocalManpowerLevel") + " * " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_MANPOWER_LVL, 100) + " + " + Game.lang.get("GrowthRate") + "*" + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_GROWTH_RATE_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 390 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 391 */     nData.clear();
/*     */     
/* 393 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceSiege.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */