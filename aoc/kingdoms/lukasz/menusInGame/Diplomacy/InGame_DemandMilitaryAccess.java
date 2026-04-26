/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_DemandMilitaryAccess
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  52 */   public static long lTime = 0L;
/*     */   
/*  54 */   public static int iCivID = 0;
/*     */   
/*     */   public InGame_DemandMilitaryAccess(int nCivID) {
/*  57 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  59 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  60 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  62 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  64 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  66 */     int buttonYPadding = CFG.PADDING * 2;
/*  67 */     int buttonY = CFG.PADDING;
/*  68 */     int buttonX = paddingLeft;
/*     */     
/*  70 */     iCivID = nCivID;
/*     */     
/*  72 */     int maxWidth = ImageManager.getImage(Images.militaryAccessBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  74 */     int tempTitlePaddingY = CFG.PADDING;
/*  75 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  76 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/*  78 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  79 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/*  81 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  82 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */ 
/*     */     
/*  86 */     menuElements.add(new TextIcon_Diplomacy(Images.militaryAccessBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/*  89 */             return DiplomacyManager.COLOR_MILITARY_ACCESS;
/*     */           }
/*     */         });
/*  92 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  95 */     int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/*  96 */     int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/*  97 */     int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  99 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */     
/* 101 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 104 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 109 */             this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_DemandMilitaryAccess.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_DemandMilitaryAccess.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_DemandMilitaryAccess.iCivID));
/*     */           }
/*     */         });
/*     */     
/* 113 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber((Game.getCiv(Game.player.iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 116 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 117 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 119 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 120 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 121 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 122 */             nElements.add(new MenuElement_HoverElement(nData));
/* 123 */             nData.clear();
/*     */             
/* 125 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 128 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 131 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 132 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 134 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 135 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 136 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 137 */             nElements.add(new MenuElement_HoverElement(nData));
/* 138 */             nData.clear();
/*     */             
/* 140 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 145 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber((Game.getCiv(iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 148 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 151 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 152 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(InGame_DemandMilitaryAccess.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 153 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 154 */             nElements.add(new MenuElement_HoverElement(nData));
/* 155 */             nData.clear();
/*     */             
/* 157 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 160 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 163 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 164 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 166 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 168 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 176 */     RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
/* 177 */     RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
/*     */     
/* 179 */     menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, buttonX + CFG.PADDING, buttonY));
/*     */     
/* 181 */     menuElements.add(new ButtonRuler_Diplomacy(iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */         {
/*     */           public Image getRulerImage() {
/* 184 */             return RulersManager.rulerIMG_DiplomacyRight;
/*     */           }
/*     */         });
/* 187 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 199 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */     
/* 201 */     menuElements.add(new TextBonus(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MILITARY_ACCESS_EXPIRES), "", Images.time, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 206 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 207 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 209 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryAccess"), "", Images.militaryAccess, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 210 */             nElements.add(new MenuElement_HoverElement(nData));
/* 211 */             nData.clear();
/*     */             
/* 213 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MILITARY_ACCESS_EXPIRES), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 214 */             nElements.add(new MenuElement_HoverElement(nData));
/* 215 */             nData.clear();
/*     */             
/* 217 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 221 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 222 */           CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST, 100), Images.diplomacy, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 227 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 228 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 230 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 231 */             nElements.add(new MenuElement_HoverElement(nData));
/* 232 */             nData.clear();
/*     */             
/* 234 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 237 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 241 */     paddingLeft += CFG.PADDING;
/*     */     
/* 243 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 246 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 249 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("SendDemands"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.militaryAccess)
/*     */         {
/*     */           public void actionElement() {
/* 252 */             InGame_DemandMilitaryAccess.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 257 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 258 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SendDemands"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 261 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.militaryAccess, CFG.PADDING, 0));
/* 262 */             nElements.add(new MenuElement_HoverElement(nData));
/* 263 */             nData.clear();
/*     */             
/* 265 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 266 */             nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 267 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 268 */             nElements.add(new MenuElement_HoverElement(nData));
/* 269 */             nData.clear();
/*     */             
/* 271 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Expires") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 272 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MILITARY_ACCESS_EXPIRES), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 273 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 274 */             nElements.add(new MenuElement_HoverElement(nData));
/* 275 */             nData.clear();
/*     */             
/* 277 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 282 */             return SoundsManager.DIPLOMACY_CLICK;
/*     */           }
/*     */         });
/* 285 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 290 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 292 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 294 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("DemandMilitaryAccess"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 297 */             return InGame_DemandMilitaryAccess.lTime;
/*     */           }
/* 299 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 304 */     DiplomacyManager.updateInAnimation();
/* 305 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 306 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 309 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 310 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 311 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 317 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 322 */     super.setVisible(visible);
/* 323 */     lTime = CFG.currentTimeMillis;
/* 324 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 328 */     if ((Game.getCiv(Game.player.iCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST) {
/* 329 */       Game.menuManager.addToastInsufficient(Game.lang.get("Cost") + ", " + Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST, 100), Images.diplomacy);
/*     */       
/*     */       return;
/*     */     } 
/* 333 */     DiplomacyManager.demandMilitaryAccess(Game.player.iCivID, iCivID);
/*     */     
/* 335 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 337 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_MILITARY_ACCESS);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_DemandMilitaryAccess.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */