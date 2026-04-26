/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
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
/*     */ public class InGame_SendGift
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  53 */   public static long lTime = 0L;
/*     */   
/*  55 */   public static int iCivID = 0;
/*     */   
/*  57 */   public static int giftGoldClicks = 1;
/*     */   
/*     */   public InGame_SendGift(int nCivID) {
/*  60 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  62 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  63 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  65 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  67 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  69 */     int buttonYPadding = CFG.PADDING * 2;
/*  70 */     int buttonY = CFG.PADDING;
/*  71 */     int buttonX = paddingLeft;
/*     */     
/*  73 */     iCivID = nCivID;
/*     */     
/*  75 */     giftGoldClicks = 1;
/*     */     
/*  77 */     int maxWidth = ImageManager.getImage(Images.giftBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  79 */     int tempTitlePaddingY = CFG.PADDING;
/*  80 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  81 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/*  83 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  84 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/*  86 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  87 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */     
/*  89 */     menuElements.add(new TextIcon_Diplomacy(Images.giftBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/*  92 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */         });
/*  95 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  98 */     int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/*  99 */     int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 100 */     int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/* 102 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */     
/* 104 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 107 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 112 */             this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_SendGift.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_SendGift.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_SendGift.iCivID));
/*     */           }
/*     */         });
/*     */     
/* 116 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 119 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 120 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 122 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 123 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 124 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 125 */             nElements.add(new MenuElement_HoverElement(nData));
/* 126 */             nData.clear();
/*     */             
/* 128 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 132 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 135 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 136 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 138 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 139 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 140 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 141 */             nElements.add(new MenuElement_HoverElement(nData));
/* 142 */             nData.clear();
/*     */             
/* 144 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 152 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 153 */           .get("Opinion") + ": ", (
/* 154 */           (giftGoldClicks > 0) ? "+" : "") + CFG.getPrecision2(giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK, 100), Images.relationsUp, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, 
/*     */           
/* 156 */           ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2)
/*     */         {
/* 158 */           public int lastValue = 0;
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 162 */             if (this.lastValue != InGame_SendGift.giftGoldClicks) {
/* 163 */               setText2(((InGame_SendGift.giftGoldClicks > 0) ? "+" : "") + CFG.getPrecision2(InGame_SendGift.giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK, 100));
/* 164 */               this.lastValue = InGame_SendGift.giftGoldClicks;
/*     */             } 
/*     */             
/* 167 */             return this.sText;
/*     */           }
/*     */         });
/*     */     
/* 171 */     RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
/* 172 */     RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
/*     */     
/* 174 */     menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, buttonX + CFG.PADDING, buttonY));
/*     */     
/* 176 */     menuElements.add(new ButtonRuler_Diplomacy(iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */         {
/*     */           public Image getRulerImage() {
/* 179 */             return RulersManager.rulerIMG_DiplomacyRight;
/*     */           }
/*     */         });
/* 182 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 194 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.6F);
/* 195 */     int c1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/* 196 */     int cH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 198 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 199 */           .get("Gold") + ": ", (
/* 200 */           (giftGoldClicks > 0) ? "+" : "") + CFG.getPrecision2(giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK, 100), Images.gold, buttonX, buttonY, c0W, cH, 
/*     */           
/* 202 */           ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 3)
/*     */         {
/* 204 */           public int lastValue = 0;
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 208 */             if (this.lastValue != InGame_SendGift.giftGoldClicks) {
/* 209 */               setText2(((InGame_SendGift.giftGoldClicks > 0) ? "+" : "") + CFG.getPrecision2(InGame_SendGift.giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK, 100));
/* 210 */               this.lastValue = InGame_SendGift.giftGoldClicks;
/*     */             } 
/*     */             
/* 213 */             return this.sText;
/*     */           }
/*     */         });
/* 216 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 218 */     menuElements.add(new ButtonStatsRect_Active("-", buttonX, buttonY, c1W, cH, CFG.FONT_BOLD)
/*     */         {
/*     */           public void actionElement() {
/* 221 */             InGame_SendGift.giftGoldClicks = Math.max(1, InGame_SendGift.giftGoldClicks - 1);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 226 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 227 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 229 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Gold"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 230 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 231 */             nElements.add(new MenuElement_HoverElement(nData));
/* 232 */             nData.clear();
/*     */             
/* 234 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", "-" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/* 235 */             nElements.add(new MenuElement_HoverElement(nData));
/* 236 */             nData.clear();
/*     */             
/* 238 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 241 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 243 */     menuElements.add(new ButtonStatsRect_Active("+", buttonX, buttonY, c1W, cH, CFG.FONT_BOLD)
/*     */         {
/*     */           public void actionElement() {
/* 246 */             InGame_SendGift.giftGoldClicks = Math.min(GameValues.diplomacy.DIPLOMACY_GIFT_MAX_CLICKS, InGame_SendGift.giftGoldClicks + 1);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 251 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 252 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 254 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Gold"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 255 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 256 */             nElements.add(new MenuElement_HoverElement(nData));
/* 257 */             nData.clear();
/*     */             
/* 259 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", "+" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 260 */             nElements.add(new MenuElement_HoverElement(nData));
/* 261 */             nData.clear();
/*     */             
/* 263 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 266 */     buttonX = paddingLeft;
/* 267 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 269 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */     
/* 271 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 272 */           CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_GIFT_COST, 100), Images.diplomacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 277 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 278 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 280 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_GIFT_COST, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 281 */             nElements.add(new MenuElement_HoverElement(nData));
/* 282 */             nData.clear();
/*     */             
/* 284 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 287 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 291 */     paddingLeft += CFG.PADDING;
/*     */     
/* 293 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 296 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 299 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.gift)
/*     */         {
/*     */           public void actionElement() {
/* 302 */             InGame_SendGift.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 307 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 308 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 310 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SendGift"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 311 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gift, CFG.PADDING, 0));
/* 312 */             nElements.add(new MenuElement_HoverElement(nData));
/* 313 */             nData.clear();
/*     */             
/* 315 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 316 */             nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_GIFT_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 317 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 318 */             nElements.add(new MenuElement_HoverElement(nData));
/* 319 */             nData.clear();
/*     */             
/* 321 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Gold") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 322 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(InGame_SendGift.giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 323 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 324 */             nElements.add(new MenuElement_HoverElement(nData));
/* 325 */             nData.clear();
/*     */             
/* 327 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 328 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(InGame_SendGift.giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 329 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.relationsUp, CFG.PADDING, 0));
/* 330 */             nElements.add(new MenuElement_HoverElement(nData));
/* 331 */             nData.clear();
/*     */             
/* 333 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 338 */             return Game.soundsManager.getGold();
/*     */           }
/*     */         });
/* 341 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 346 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 348 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 350 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("SendGift"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 353 */             return InGame_SendGift.lTime;
/*     */           }
/* 355 */         }, CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 360 */     DiplomacyManager.updateInAnimation();
/* 361 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 362 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 365 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 366 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 367 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 373 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 378 */     super.setVisible(visible);
/* 379 */     lTime = CFG.currentTimeMillis;
/* 380 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 384 */     if ((Game.getCiv(Game.player.iCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_GIFT_COST) {
/* 385 */       Game.menuManager.addToastInsufficient(Game.lang.get("Cost") + ", " + Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_GIFT_COST, 100), Images.diplomacy);
/*     */       return;
/*     */     } 
/* 388 */     if ((Game.getCiv(Game.player.iCivID)).fGold < giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK) {
/* 389 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(giftGoldClicks * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK, 100), Images.gold);
/*     */       
/*     */       return;
/*     */     } 
/* 393 */     if (!DiplomacyManager.giftGold(Game.player.iCivID, iCivID, giftGoldClicks)) {
/*     */       return;
/*     */     }
/*     */     if (SteamMultiManager.lobbyData.lobbyID != null) {
/*     */       SteamMultiManager.sendLobbyMessage3(SteamMultiManager.lobbyData.lobbyID, SteamMultiManager.MULTI_GIFT_PREFIX + Game.player.iCivID + ";" + iCivID + ";" + giftGoldClicks);
/*     */     }
/*     */     
/* 395 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 397 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivID).getCapitalProvinceID(), Colors.HOVER_GOLD);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_SendGift.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
