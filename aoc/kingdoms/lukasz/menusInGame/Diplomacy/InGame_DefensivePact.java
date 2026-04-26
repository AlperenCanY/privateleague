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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Likelihood;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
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
/*     */ 
/*     */ public class InGame_DefensivePact
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  58 */   public static long lTime = 0L;
/*     */   
/*  60 */   public static int iCivID = 0;
/*     */   
/*     */   public InGame_DefensivePact(int nCivID) {
/*  63 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  65 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  66 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  68 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  70 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  72 */     int buttonYPadding = CFG.PADDING * 2;
/*  73 */     int buttonY = CFG.PADDING;
/*  74 */     int buttonX = paddingLeft;
/*     */     
/*  76 */     iCivID = nCivID;
/*     */     
/*  78 */     int maxWidth = ImageManager.getImage(Images.defensivePactBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  80 */     int tempTitlePaddingY = CFG.PADDING;
/*  81 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  82 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/*  84 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  85 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/*  87 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  88 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */ 
/*     */     
/*  92 */     menuElements.add(new TextIcon_Diplomacy(Images.defensivePactBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/*  95 */             return DiplomacyManager.COLOR_DEFENSIVE_PACT;
/*     */           }
/*     */         });
/*  98 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 101 */     int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/* 102 */     int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 103 */     int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/* 105 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */     
/* 107 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 110 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 115 */             this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_DefensivePact.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_DefensivePact.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_DefensivePact.iCivID));
/*     */           }
/*     */         });
/*     */     
/* 119 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber((Game.getCiv(Game.player.iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 122 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 123 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 125 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 126 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 127 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 128 */             nElements.add(new MenuElement_HoverElement(nData));
/* 129 */             nData.clear();
/*     */             
/* 131 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 134 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 137 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 138 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 140 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 141 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 142 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 143 */             nElements.add(new MenuElement_HoverElement(nData));
/* 144 */             nData.clear();
/*     */             
/* 146 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 151 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber((Game.getCiv(iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 154 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 155 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 157 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 158 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(InGame_DefensivePact.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 159 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 160 */             nElements.add(new MenuElement_HoverElement(nData));
/* 161 */             nData.clear();
/*     */             
/* 163 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 166 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 169 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 170 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 172 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 173 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 174 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 175 */             nElements.add(new MenuElement_HoverElement(nData));
/* 176 */             nData.clear();
/*     */             
/* 178 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 182 */     RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
/* 183 */     RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
/*     */     
/* 185 */     menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, buttonX + CFG.PADDING, buttonY));
/*     */     
/* 187 */     menuElements.add(new ButtonRuler_Diplomacy(iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */         {
/*     */           public Image getRulerImage() {
/* 190 */             return RulersManager.rulerIMG_DiplomacyRight;
/*     */           }
/*     */         });
/* 193 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 205 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */     
/* 207 */     menuElements.add(new TextBonus(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_EXPIRES), "", Images.time, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 212 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 213 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 215 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefensivePact"), "", Images.defensivePact, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 216 */             nElements.add(new MenuElement_HoverElement(nData));
/* 217 */             nData.clear();
/*     */             
/* 219 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_EXPIRES), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 220 */             nElements.add(new MenuElement_HoverElement(nData));
/* 221 */             nData.clear();
/*     */             
/* 223 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 227 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 228 */           CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST, 100), Images.diplomacy, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 233 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 234 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 236 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 237 */             nElements.add(new MenuElement_HoverElement(nData));
/* 238 */             nData.clear();
/*     */             
/* 240 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 243 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 246 */     int score = DiplomacyManager.getDefensivePact_Score(Game.player.iCivID, iCivID);
/*     */     
/* 248 */     menuElements.add(new Button_Likelihood(Game.lang.get("Score") + ": ", "" + score, buttonX, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT / 2, (score > 0) ? (0.5F + Math.min(0.49F, Math.abs(score) / 100.0F)) : (0.49F - Math.min(0.48F, Math.abs(score) / 100.0F)), (score > 0) ? Images.v : Images.x)
/*     */         {
/*     */           public void buildElementHover() {
/* 251 */             this.menuElementHover = InGame_DefensivePact.getHover();
/*     */           }
/*     */         });
/* 254 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 256 */     if (score < 0) {
/* 257 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("LikelihoodOfSuccess") + ": ", "0%", Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*     */ 
/*     */             
/* 260 */             ImageManager.getImage(Images.x).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public Color getColorBonus() {
/* 263 */               return Colors.getColorNegative(false, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 268 */               this.menuElementHover = InGame_DefensivePact.getHover();
/*     */             }
/*     */           });
/* 271 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 273 */       menuElements.add(new Text_StaticBG(Game.lang.get("Tip") + ": " + Game.lang.get("ImproveRelations"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 276 */               return Colors.HOVER_POSITIVE;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 281 */               this.menuElementHover = InGame_DefensivePact.getHover();
/*     */             }
/*     */           });
/* 284 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 288 */     paddingLeft += CFG.PADDING;
/*     */     
/* 290 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 293 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 296 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("SendProposal"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.defensivePact)
/*     */         {
/*     */           public void actionElement() {
/* 299 */             InGame_DefensivePact.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 304 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 305 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 307 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SendProposal"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 308 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.defensivePact, CFG.PADDING, 0));
/* 309 */             nElements.add(new MenuElement_HoverElement(nData));
/* 310 */             nData.clear();
/*     */             
/* 312 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 313 */             nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 314 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 315 */             nElements.add(new MenuElement_HoverElement(nData));
/* 316 */             nData.clear();
/*     */             
/* 318 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Expires") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 319 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_EXPIRES), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 320 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 321 */             nElements.add(new MenuElement_HoverElement(nData));
/* 322 */             nData.clear();
/*     */             
/* 324 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 329 */             return SoundsManager.DIPLOMACY_CLICK;
/*     */           }
/*     */         });
/* 332 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 337 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 339 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 341 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("FormDefensivePact"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 344 */             return InGame_DefensivePact.lTime;
/*     */           }
/* 346 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 351 */     DiplomacyManager.updateInAnimation();
/* 352 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 353 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 356 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 357 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 358 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 364 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 369 */     super.setVisible(visible);
/* 370 */     lTime = CFG.currentTimeMillis;
/* 371 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 375 */     if ((Game.getCiv(Game.player.iCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST) {
/* 376 */       Game.menuManager.addToastInsufficient(Game.lang.get("Cost") + ", " + Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST, 100), Images.diplomacy);
/*     */       
/*     */       return;
/*     */     } 
/* 380 */     DiplomacyManager.offerDefensivePact(Game.player.iCivID, iCivID);
/*     */     
/* 382 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 384 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_DEFENSIVE_PACT);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover() {
/* 388 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 389 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 391 */     int score = DiplomacyManager.getDefensivePact_Score(Game.player.iCivID, iCivID);
/*     */     
/* 393 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("DefensivePact"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 394 */     nElements.add(new MenuElement_HoverElement(nData));
/* 395 */     nData.clear();
/*     */     
/* 397 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LikelihoodOfSuccess") + ": ", (score <= 0) ? "0%" : Game.lang.get("High"), Images.defensivePact, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (score <= 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/* 398 */     nElements.add(new MenuElement_HoverElement(nData));
/* 399 */     nData.clear();
/*     */     
/* 401 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Score") + ": ", "" + score, Images.defensivePact, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 402 */     nElements.add(new MenuElement_HoverElement(nData));
/* 403 */     nData.clear();
/*     */     
/* 405 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 406 */     nElements.add(new MenuElement_HoverElement(nData));
/* 407 */     nData.clear();
/*     */     
/* 409 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 410 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(DiplomacyManager.getDefensivePact_Score_BASE_VALUE(Game.player.iCivID, iCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 411 */     nElements.add(new MenuElement_HoverElement(nData));
/* 412 */     nData.clear();
/*     */     
/* 414 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Distance") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 415 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivID).getCapitalProvinceID()), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 416 */     nElements.add(new MenuElement_HoverElement(nData));
/* 417 */     nData.clear();
/*     */     
/* 419 */     if (Game.getCiv(Game.player.iCivID).getIdeologyID() != Game.getCiv(iCivID).getIdeologyID()) {
/* 420 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*     */       
/* 422 */       if ((Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(iCivID).getIdeologyID())).GOV_GROUP_ID) {
/* 423 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_GOVERNMENT_GROUP, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } else {
/*     */         
/* 426 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_GOVERNMENT, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } 
/* 428 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.government, CFG.PADDING, 0));
/* 429 */       nElements.add(new MenuElement_HoverElement(nData));
/* 430 */       nData.clear();
/*     */     } 
/*     */     
/* 433 */     if (Game.getCiv(Game.player.iCivID).getReligionID() != Game.getCiv(iCivID).getReligionID()) {
/* 434 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*     */       
/* 436 */       if ((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(iCivID).getReligionID())).ReligionGroupID) {
/* 437 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_RELIGION_GROUP, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } else {
/*     */         
/* 440 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_RELIGION, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } 
/* 442 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 443 */       nElements.add(new MenuElement_HoverElement(nData));
/* 444 */       nData.clear();
/*     */     } 
/*     */     
/* 447 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar()) {
/* 448 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtWar") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 449 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_AT_WAR, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 450 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 451 */       nElements.add(new MenuElement_HoverElement(nData));
/* 452 */       nData.clear();
/*     */     } 
/*     */     
/* 455 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Relations") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 456 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID) * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_RELATION, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 457 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 458 */     nElements.add(new MenuElement_HoverElement(nData));
/* 459 */     nData.clear();
/*     */     
/* 461 */     float tScore = DiplomacyManager.getDefensivePact_Score_SameRivals(Game.player.iCivID, iCivID);
/*     */     
/* 463 */     if (tScore > 0.0F) {
/* 464 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rivals") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 465 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(tScore, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 466 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, 0));
/* 467 */       nElements.add(new MenuElement_HoverElement(nData));
/* 468 */       nData.clear();
/*     */     } 
/*     */     
/* 471 */     tScore = Game.getCiv(Game.player.iCivID).getAggressiveExpansion();
/*     */     
/* 473 */     if (tScore > 0.0F) {
/* 474 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AggressiveExpansion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 475 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(tScore * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_AGGRESSIVE_EXPANSION, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 476 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.aggressiveExpansion, CFG.PADDING, 0));
/* 477 */       nElements.add(new MenuElement_HoverElement(nData));
/* 478 */       nData.clear();
/*     */     } 
/*     */     
/* 481 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(iCivID)) {
/* 482 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rival") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 483 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(iCivID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 484 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, CFG.PADDING));
/* 485 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_RIVALS, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 486 */       nElements.add(new MenuElement_HoverElement(nData));
/* 487 */       nData.clear();
/*     */     } 
/*     */     
/* 490 */     if ((Game.getCiv(iCivID)).diplomacy.isRival(Game.player.iCivID)) {
/* 491 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rival") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 492 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 493 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, CFG.PADDING));
/* 494 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_RIVALS, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 495 */       nElements.add(new MenuElement_HoverElement(nData));
/* 496 */       nData.clear();
/*     */     } 
/*     */     
/* 499 */     if (!(Game.getCiv(Game.player.iCivID)).diplomacy.defensivePact.isEmpty()) {
/* 500 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DefensivePacts") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 501 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).diplomacy.defensivePact.size(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 502 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defensivePact, CFG.PADDING, CFG.PADDING));
/* 503 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).diplomacy.defensivePact.size() * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_DEFENSIVE_PACT, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 504 */       nElements.add(new MenuElement_HoverElement(nData));
/* 505 */       nData.clear();
/*     */     } 
/*     */     
/* 508 */     if (!(Game.getCiv(iCivID)).diplomacy.defensivePact.isEmpty()) {
/* 509 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DefensivePacts") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 510 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(iCivID)).diplomacy.defensivePact.size(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 511 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defensivePact, CFG.PADDING, CFG.PADDING));
/* 512 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.defensivePact.size() * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_DEFENSIVE_PACT, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 513 */       nElements.add(new MenuElement_HoverElement(nData));
/* 514 */       nData.clear();
/*     */     } 
/*     */     
/* 517 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_DefensivePact.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */