/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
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
/*     */ public class InGame_Alliance
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  60 */   public static long lTime = 0L;
/*     */   
/*  62 */   public static int iCivID = 0;
/*     */   
/*     */   public InGame_Alliance(int nCivID) {
/*  65 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  67 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  68 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  70 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  72 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  74 */     int buttonYPadding = CFG.PADDING * 2;
/*  75 */     int buttonY = CFG.PADDING;
/*  76 */     int buttonX = paddingLeft;
/*     */     
/*  78 */     iCivID = nCivID;
/*     */     
/*  80 */     int maxWidth = ImageManager.getImage(Images.allianceBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  82 */     int tempTitlePaddingY = CFG.PADDING;
/*  83 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  84 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/*  86 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  87 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/*  89 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  90 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */     
/*  93 */     menuElements.add(new TextIcon_Diplomacy(Images.allianceBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/*  96 */             return DiplomacyManager.COLOR_ALLIANCE;
/*     */           }
/*     */         });
/*  99 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 102 */     int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/* 103 */     int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 104 */     int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/* 106 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */     
/* 108 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 111 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 116 */             this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_Alliance.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_Alliance.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_Alliance.iCivID));
/*     */           }
/*     */         });
/*     */     
/* 120 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber((Game.getCiv(Game.player.iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 123 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 124 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 126 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 127 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 128 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */             
/* 132 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 135 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 138 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 139 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 141 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 142 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 143 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 144 */             nElements.add(new MenuElement_HoverElement(nData));
/* 145 */             nData.clear();
/*     */             
/* 147 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 152 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber((Game.getCiv(iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 155 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 156 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 158 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 159 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(InGame_Alliance.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 160 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 161 */             nElements.add(new MenuElement_HoverElement(nData));
/* 162 */             nData.clear();
/*     */             
/* 164 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 167 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 170 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 171 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 173 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 174 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 175 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 176 */             nElements.add(new MenuElement_HoverElement(nData));
/* 177 */             nData.clear();
/*     */             
/* 179 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 183 */     RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
/* 184 */     RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
/*     */     
/* 186 */     menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, buttonX + CFG.PADDING, buttonY));
/*     */     
/* 188 */     menuElements.add(new ButtonRuler_Diplomacy(iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */         {
/*     */           public Image getRulerImage() {
/* 191 */             return RulersManager.rulerIMG_DiplomacyRight;
/*     */           }
/*     */         });
/* 194 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 207 */     menuElements.add(new TextBonus(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES), "", Images.time, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 212 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 213 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 215 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Alliance"), "", Images.alliance, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 216 */             nElements.add(new MenuElement_HoverElement(nData));
/* 217 */             nData.clear();
/*     */             
/* 219 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 220 */             nElements.add(new MenuElement_HoverElement(nData));
/* 221 */             nData.clear();
/*     */             
/* 223 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 227 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 228 */           CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST, 100), Images.diplomacy, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 233 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 234 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 236 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 237 */             nElements.add(new MenuElement_HoverElement(nData));
/* 238 */             nData.clear();
/*     */             
/* 240 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 243 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 245 */     int score = DiplomacyManager.getAlliance_Score(Game.player.iCivID, iCivID);
/*     */     
/* 247 */     if (M_Players.isPlayer(iCivID)) {
/* 248 */       menuElements.add(new Text_StaticBG(Game.lang.get("Player"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4)
/*     */           {
/*     */             public void buildElementHover() {
/* 251 */               this.menuElementHover = InGame_Alliance.getHover();
/*     */             }
/*     */           });
/* 254 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 257 */       menuElements.add(new Button_Likelihood(Game.lang.get("Score") + ": ", "" + score, buttonX, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT / 2, (score > 0) ? (0.5F + Math.min(0.49F, Math.abs(score) / 100.0F)) : (0.49F - Math.min(0.48F, Math.abs(score) / 100.0F)), (score > 0) ? Images.v : Images.x)
/*     */           {
/*     */             public void buildElementHover() {
/* 260 */               this.menuElementHover = InGame_Alliance.getHover();
/*     */             }
/*     */           });
/* 263 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 265 */       if (score < 0) {
/* 266 */         menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("LikelihoodOfSuccess") + ": ", "0%", Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*     */ 
/*     */               
/* 269 */               ImageManager.getImage(Images.x).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL)
/*     */             {
/*     */               public Color getColorBonus() {
/* 272 */                 return Colors.getColorNegative(false, getIsHovered());
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 277 */                 this.menuElementHover = InGame_Alliance.getHover();
/*     */               }
/*     */             });
/* 280 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 282 */         if ((Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size() >= DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID) || (Game.getCiv(iCivID)).diplomacy.alliance.size() >= DiplomacyManager.getMaxNumberOfAlliances(iCivID)) {
/* 283 */           if ((Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size() >= DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID)) {
/* 284 */             menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.getCiv(Game.player.iCivID).getCivName() + ", " + Game.lang.get("MaxNumOfAlliances") + ": ", "" + 
/* 285 */                   (Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size() + " / " + DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID), Images.alliance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*     */                   
/* 287 */                   ImageManager.getImage(Images.alliance).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL)
/*     */                 {
/*     */                   public Color getColorBonus() {
/* 290 */                     return Colors.getColorNegative(false, getIsHovered());
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 295 */                     this.menuElementHover = InGame_Alliance.getHover();
/*     */                   }
/*     */                 });
/* 298 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */           
/* 301 */           if ((Game.getCiv(iCivID)).diplomacy.alliance.size() >= DiplomacyManager.getMaxNumberOfAlliances(iCivID)) {
/* 302 */             menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.getCiv(iCivID).getCivName() + ", " + Game.lang.get("MaxNumOfAlliances") + ": ", "" + 
/* 303 */                   (Game.getCiv(iCivID)).diplomacy.alliance.size() + " / " + DiplomacyManager.getMaxNumberOfAlliances(iCivID), Images.alliance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*     */                   
/* 305 */                   ImageManager.getImage(Images.alliance).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL)
/*     */                 {
/*     */                   public Color getColorBonus() {
/* 308 */                     return Colors.getColorNegative(false, getIsHovered());
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 313 */                     this.menuElementHover = InGame_Alliance.getHover();
/*     */                   }
/*     */                 });
/* 316 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */         } else {
/*     */           
/* 320 */           menuElements.add(new Text_StaticBG(Game.lang.get("Tip") + ": " + Game.lang.get("ImproveRelations"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4)
/*     */               {
/*     */                 protected Color getColor(boolean isActive) {
/* 323 */                   return Colors.HOVER_POSITIVE;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 328 */                   this.menuElementHover = InGame_Alliance.getHover();
/*     */                 }
/*     */               });
/* 331 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 336 */     paddingLeft += CFG.PADDING;
/*     */     
/* 338 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 341 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 344 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("SendProposal"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.alliance)
/*     */         {
/*     */           public void actionElement() {
/* 347 */             InGame_Alliance.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 352 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 353 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 355 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SendProposal"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 356 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 357 */             nElements.add(new MenuElement_HoverElement(nData));
/* 358 */             nData.clear();
/*     */             
/* 360 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 361 */             nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 362 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 363 */             nElements.add(new MenuElement_HoverElement(nData));
/* 364 */             nData.clear();
/*     */             
/* 366 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Expires") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 367 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 368 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 369 */             nElements.add(new MenuElement_HoverElement(nData));
/* 370 */             nData.clear();
/*     */             
/* 372 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 377 */             return SoundsManager.DIPLOMACY_CLICK;
/*     */           }
/*     */         });
/* 380 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 383 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 385 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 387 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("OfferAlliance"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 390 */             return InGame_Alliance.lTime;
/*     */           }
/* 392 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 397 */     DiplomacyManager.updateInAnimation();
/* 398 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 399 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 402 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 403 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 404 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 410 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 415 */     super.setVisible(visible);
/* 416 */     lTime = CFG.currentTimeMillis;
/* 417 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 421 */     if ((Game.getCiv(Game.player.iCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST) {
/* 422 */       Game.menuManager.addToastInsufficient(Game.lang.get("Cost") + ", " + Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST, 100), Images.diplomacy);
/*     */       
/*     */       return;
/*     */     } 
/* 426 */     DiplomacyManager.offerAlliance(Game.player.iCivID, iCivID);
/*     */     
/* 428 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 430 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_ALLIANCE);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover() {
/* 434 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 435 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 437 */     int score = DiplomacyManager.getAlliance_Score(Game.player.iCivID, iCivID);
/*     */     
/* 439 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Alliance"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 440 */     nElements.add(new MenuElement_HoverElement(nData));
/* 441 */     nData.clear();
/*     */     
/* 443 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LikelihoodOfSuccess") + ": ", (score < 0) ? "0%" : Game.lang.get("High"), Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (score <= 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/* 444 */     nElements.add(new MenuElement_HoverElement(nData));
/* 445 */     nData.clear();
/*     */     
/* 447 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Score") + ": ", "" + score, Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 448 */     nElements.add(new MenuElement_HoverElement(nData));
/* 449 */     nData.clear();
/*     */     
/* 451 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 452 */     nElements.add(new MenuElement_HoverElement(nData));
/* 453 */     nData.clear();
/*     */     
/* 455 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaxNumOfAlliances") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 456 */     nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size() + " / " + DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID), CFG.FONT_BOLD_SMALL, (DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID) <= (Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size()) ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD));
/* 457 */     nData.add(new MenuElement_HoverElement_Type_Flag(Game.player.iCivID, CFG.PADDING, 0));
/* 458 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.alliance, CFG.PADDING, 0));
/* 459 */     nElements.add(new MenuElement_HoverElement(nData));
/* 460 */     nData.clear();
/*     */     
/* 462 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaxNumOfAlliances") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 463 */     nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(iCivID)).diplomacy.alliance.size() + " / " + DiplomacyManager.getMaxNumberOfAlliances(iCivID), CFG.FONT_BOLD_SMALL, (DiplomacyManager.getMaxNumberOfAlliances(iCivID) <= (Game.getCiv(iCivID)).diplomacy.alliance.size()) ? Colors.HOVER_NEGATIVE : Colors.HOVER_GOLD));
/* 464 */     nData.add(new MenuElement_HoverElement_Type_Flag(iCivID, CFG.PADDING, 0));
/* 465 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.alliance, CFG.PADDING, 0));
/* 466 */     nElements.add(new MenuElement_HoverElement(nData));
/* 467 */     nData.clear();
/*     */     
/* 469 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 470 */     nElements.add(new MenuElement_HoverElement(nData));
/* 471 */     nData.clear();
/*     */     
/* 473 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 474 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(DiplomacyManager.getAlliance_Score_BASE_VALUE(Game.player.iCivID, iCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 475 */     nElements.add(new MenuElement_HoverElement(nData));
/* 476 */     nData.clear();
/*     */     
/* 478 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Distance") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 479 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivID).getCapitalProvinceID()), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 480 */     nElements.add(new MenuElement_HoverElement(nData));
/* 481 */     nData.clear();
/*     */     
/* 483 */     if (Game.getCiv(Game.player.iCivID).getIdeologyID() != Game.getCiv(iCivID).getIdeologyID()) {
/* 484 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*     */       
/* 486 */       if ((Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(iCivID).getIdeologyID())).GOV_GROUP_ID) {
/* 487 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_GOVERNMENT_GROUP, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } else {
/*     */         
/* 490 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_GOVERNMENT, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } 
/* 492 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.government, CFG.PADDING, 0));
/* 493 */       nElements.add(new MenuElement_HoverElement(nData));
/* 494 */       nData.clear();
/*     */     } 
/*     */     
/* 497 */     if (Game.getCiv(Game.player.iCivID).getReligionID() != Game.getCiv(iCivID).getReligionID()) {
/* 498 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*     */       
/* 500 */       if ((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(iCivID).getReligionID())).ReligionGroupID) {
/* 501 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_RELIGION_GROUP, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } else {
/*     */         
/* 504 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_RELIGION, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */       } 
/* 506 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 507 */       nElements.add(new MenuElement_HoverElement(nData));
/* 508 */       nData.clear();
/*     */     } 
/*     */     
/* 511 */     if (Game.getCiv(iCivID).getPuppetOfCivID() == Game.player.iCivID) {
/* 512 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getLord()) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 513 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_FOR_VASSAL_OF_CIV, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 514 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 515 */       nElements.add(new MenuElement_HoverElement(nData));
/* 516 */       nData.clear();
/*     */     } 
/*     */     
/* 519 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar()) {
/* 520 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtWar") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 521 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_AT_WAR, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 522 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 523 */       nElements.add(new MenuElement_HoverElement(nData));
/* 524 */       nData.clear();
/*     */     } 
/*     */     
/* 527 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Relations") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 528 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID) * GameValues.diplomacy.ALLIANCE_SCORE_PER_RELATION, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 529 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 530 */     nElements.add(new MenuElement_HoverElement(nData));
/* 531 */     nData.clear();
/*     */     
/* 533 */     float tScore = DiplomacyManager.getAlliance_Score_SameRivals(Game.player.iCivID, iCivID);
/*     */     
/* 535 */     if (tScore > 0.0F) {
/* 536 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rivals") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 537 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(tScore, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 538 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, 0));
/* 539 */       nElements.add(new MenuElement_HoverElement(nData));
/* 540 */       nData.clear();
/*     */     } 
/*     */     
/* 543 */     tScore = Game.getCiv(Game.player.iCivID).getAggressiveExpansion();
/*     */     
/* 545 */     if (tScore > 0.0F) {
/* 546 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AggressiveExpansion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 547 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(tScore * GameValues.diplomacy.ALLIANCE_SCORE_PER_AGGRESSIVE_EXPANSION, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 548 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.aggressiveExpansion, CFG.PADDING, 0));
/* 549 */       nElements.add(new MenuElement_HoverElement(nData));
/* 550 */       nData.clear();
/*     */     } 
/*     */     
/* 553 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(iCivID)) {
/* 554 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rival") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 555 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(iCivID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 556 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, CFG.PADDING));
/* 557 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_RIVALS, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 558 */       nElements.add(new MenuElement_HoverElement(nData));
/* 559 */       nData.clear();
/*     */     } 
/*     */     
/* 562 */     if ((Game.getCiv(iCivID)).diplomacy.isRival(Game.player.iCivID)) {
/* 563 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rival") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 564 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 565 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, CFG.PADDING));
/* 566 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_RIVALS, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 567 */       nElements.add(new MenuElement_HoverElement(nData));
/* 568 */       nData.clear();
/*     */     } 
/*     */     
/* 571 */     if (DiplomacyManager.getMaxNumberOfAlliances(iCivID) <= (Game.getCiv(iCivID)).diplomacy.alliance.size() || DiplomacyManager.getMaxNumberOfAlliances(Game.player.iCivID) <= (Game.getCiv(Game.player.iCivID)).diplomacy.alliance.size()) {
/* 572 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaxNumOfAlliances") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 573 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.diplomacy.ALLIANCE_SCORE_MAX_NUM_OF_ALLIANCES, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 574 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.alliance, CFG.PADDING, 0));
/* 575 */       nElements.add(new MenuElement_HoverElement(nData));
/* 576 */       nData.clear();
/*     */     } 
/*     */     
/* 579 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_Alliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */