/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.World;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MessageWar;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStats_WarScore;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_WorldWars
/*     */   extends Menu {
/*     */   public InGame_Court_WorldWars() {
/*  52 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  54 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  56 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  59 */     int menuX = CFG.PADDING * 2 + InGame_CourtOptions2.getMenuWidth();
/*  60 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  62 */     int buttonYPadding = CFG.PADDING * 2;
/*  63 */     int buttonX = paddingLeft;
/*  64 */     int buttonY = CFG.PADDING;
/*     */ 
/*     */     
/*  67 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  70 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  71 */             Game.menuManager.rebuildInGame_Court();
/*  72 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  74 */             InGame_Court.lTime = 0L;
/*     */             
/*  76 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  81 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  82 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  84 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  85 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  86 */             nElements.add(new MenuElement_HoverElement(nData));
/*  87 */             nData.clear();
/*     */             
/*  89 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  94 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  97 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  99 */     int maxWidth = ImageManager.getImage(Images.war).getWidth() + CFG.PADDING * 4;
/*     */     
/* 101 */     int tempTitlePaddingY = CFG.PADDING;
/* 102 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*     */     
/* 104 */     int warscoreW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 2;
/* 105 */     int casualtiesW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 4;
/*     */     
/* 107 */     int statsH = CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/* 108 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/* 109 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/* 111 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("CurrentWars"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*     */     
/* 113 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 116 */     if (WarManager.iWarsSize > 0) {
/* 117 */       for (War nWar : WarManager.lWars.values()) {
/*     */         try {
/* 119 */           menuElements.add(new ButtonFlag_Diplomacy(((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lAggressors.get(0)).iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/* 120 */           menuElements.add(new ButtonFlag_Diplomacy(((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lDefenders.get(0)).iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */           
/* 122 */           menuElements.add(new Text_Static_ID(((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lDefenders.get(0)).iCivID, Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lDefenders.get(0)).iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/* 123 */           menuElements.add(new Text_Static_ID(((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lAggressors.get(0)).iCivID, Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lAggressors.get(0)).iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */           
/* 125 */           menuElements.add(new TextIcon_Diplomacy(Images.war, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */               {
/*     */                 public String warKey;
/*     */                 
/*     */                 public void setText2(String sText) {
/* 130 */                   this.warKey = sText;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 135 */                   if (this.warKey != null) {
/* 136 */                     if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(this.warKey)) {
/* 137 */                       Game.menuManager.setVisibleInGame_War(false);
/*     */                     } else {
/*     */                       
/* 140 */                       Game.gameActiveProvince.resetLastActiveProvince();
/* 141 */                       Game.setActiveProvinceID(-1);
/*     */                       
/* 143 */                       Game.clearActiveArmy();
/*     */                       
/* 145 */                       Game.menuManager.showInGame_Battle_HideMenus();
/*     */                       
/* 147 */                       InGame_War.key = this.warKey;
/* 148 */                       Game.menuManager.rebuildInGame_War();
/*     */                       
/* 150 */                       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_WAR_VIEW) {
/* 151 */                         Game.mapModes.setActiveViewID(Game.mapModes.MODE_WAR_VIEW);
/*     */                       } else {
/* 153 */                         Game.mapModes.updateWarView(InGame_War.key);
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 161 */                   this.menuElementHover = MessageWar.getHoverWar(this.warKey, ((WarCivilization)((War)WarManager.lWars.get(this.warKey)).lDefenders.get(0)).iCivID);
/*     */                 }
/*     */               });
/* 164 */           ((MenuElement)menuElements.get(menuElements.size() - 1)).setText2(nWar.key);
/* 165 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 167 */           menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(((War)WarManager.lWars.get(nWar.key)).getCasualties_Aggressors()), Images.skull, paddingLeft, buttonY, casualtiesW, statsH, maxIconW, 0)
/*     */               {
/*     */                 public void buildElementHover() {
/* 170 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 171 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 173 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Casualties") + ": ", CFG.FONT_BOLD));
/* 174 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 175 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.skull, CFG.PADDING, 0));
/* 176 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 177 */                   nData.clear();
/*     */ 
/*     */                   
/* 180 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 183 */           menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(((War)WarManager.lWars.get(nWar.key)).getCasualties_Aggressors()), Images.skull, menuWidth - paddingLeft - casualtiesW, buttonY, casualtiesW, statsH, maxIconW, 0)
/*     */               {
/*     */                 public void buildElementHover() {
/* 186 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 187 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 189 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Casualties") + ": ", CFG.FONT_BOLD));
/* 190 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 191 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.skull, CFG.PADDING, 0));
/* 192 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 193 */                   nData.clear();
/*     */ 
/*     */                   
/* 196 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */           
/* 200 */           menuElements.add(new ButtonStats_WarScore(Game.lang.get("WarScore") + ": ", paddingLeft + casualtiesW + CFG.PADDING, buttonY, warscoreW, statsH, ((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lAggressors.get(0)).iCivID, ((WarCivilization)((War)WarManager.lWars.get(nWar.key)).lDefenders.get(0)).iCivID, nWar.key)
/*     */               {
/*     */                 public void buildElementHover() {
/* 203 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 204 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/*     */                   try {
/* 207 */                     float lastValue2 = ((War)WarManager.lWars.get(this.key)).getWarScore_Side(getCurrent());
/*     */                     
/* 209 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("WarScore") + ": ", CFG.FONT_BOLD));
/* 210 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Math.min(Math.max(((War)WarManager.lWars.get(this.key)).warScore * lastValue2, -100.0F), 100.0F), 1) + "%", CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 211 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.victoryPoints, CFG.PADDING, 0));
/* 212 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 213 */                     nData.clear();
/*     */                     
/* 215 */                     if (Math.abs(((War)WarManager.lWars.get(this.key)).warScore) >= 1.0F) {
/* 216 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("InFavorOf") + ": ", CFG.FONT_REGULAR));
/* 217 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv((((War)WarManager.lWars.get(this.key)).warScore > 0.0F) ? ((WarCivilization)((War)WarManager.lWars.get(this.key)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(this.key)).lDefenders.get(0)).iCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_POSITIVE));
/* 218 */                       nData.add(new MenuElement_HoverElement_Type_FlagTitle((((War)WarManager.lWars.get(this.key)).warScore > 0.0F) ? ((WarCivilization)((War)WarManager.lWars.get(this.key)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(this.key)).lDefenders.get(0)).iCivID, CFG.PADDING, 0));
/* 219 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 220 */                       nData.clear();
/*     */                     } 
/*     */                     
/* 223 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/* 224 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 225 */                     nData.clear();
/*     */                     
/* 227 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("OccupiedProvinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 228 */                     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(this.key)).warScoreFromOccupiedProvinces * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 229 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 230 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 231 */                     nData.clear();
/*     */                     
/* 233 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WarScoreFromBattles") + ": ", CFG.FONT_REGULAR_SMALL));
/* 234 */                     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(this.key)).warScoreFromBattles * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 235 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 236 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 237 */                     nData.clear();
/*     */                     
/* 239 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TickingWarScore") + ": ", CFG.FONT_REGULAR_SMALL));
/* 240 */                     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(this.key)).tickingWarScore * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 241 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 242 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 243 */                     nData.clear();
/*     */                     
/* 245 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/* 246 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 247 */                     nData.clear();
/*     */ 
/*     */                     
/* 250 */                     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("EachMonthTheWinningSideGainsXOfTheTickingWarScoreBasedOnTheCurrentOverallWarScoreFromBattlesAndOccupiedProvinces", CFG.getPrecision2(GameValues.war.TICKING_WAR_SCORE_EACH_MONTH * 100.0F, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 251 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 252 */                     nData.clear();
/* 253 */                   } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 258 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void actionElement() {
/* 263 */                   if (this.key != null) {
/* 264 */                     if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(this.key)) {
/* 265 */                       Game.menuManager.setVisibleInGame_War(false);
/*     */                     } else {
/*     */                       
/* 268 */                       Game.gameActiveProvince.resetLastActiveProvince();
/* 269 */                       Game.setActiveProvinceID(-1);
/*     */                       
/* 271 */                       Game.clearActiveArmy();
/*     */                       
/* 273 */                       Game.menuManager.showInGame_Battle_HideMenus();
/*     */                       
/* 275 */                       InGame_War.key = this.key;
/* 276 */                       Game.menuManager.rebuildInGame_War();
/*     */                       
/* 278 */                       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_WAR_VIEW) {
/* 279 */                         Game.mapModes.setActiveViewID(Game.mapModes.MODE_WAR_VIEW);
/*     */                       } else {
/* 281 */                         Game.mapModes.updateWarView(InGame_War.key);
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */               });
/*     */           
/* 288 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 289 */         } catch (Exception ex) {
/* 290 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 295 */       menuElements.add(new Text_StaticBG(Game.lang.get("None") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 296 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 300 */     menuY += InGame_CourtOptions.menuH;
/* 301 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 303 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 305 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 307 */     this.drawScrollPositionAlways = false;
/*     */     
/* 309 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 314 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 315 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 318 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 319 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 320 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 322 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 327 */     super.setVisible(visible);
/* 328 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 329 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 334 */     super.onHovered();
/* 335 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\World\InGame_Court_WorldWars.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */