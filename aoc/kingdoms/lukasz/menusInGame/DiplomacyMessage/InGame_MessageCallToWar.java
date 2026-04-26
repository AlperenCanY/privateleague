/*     */ package aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_Message;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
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
/*     */ public class InGame_MessageCallToWar
/*     */   extends Menu {
/*     */   public static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*     */   
/*  50 */   public static int iCivID = 0;
/*  51 */   public static int civRight = 0;
/*     */   
/*     */   public static String key;
/*     */   
/*     */   public InGame_MessageCallToWar(PMessage message) {
/*  56 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  58 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  59 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  61 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  63 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  65 */     int buttonYPadding = CFG.PADDING * 2;
/*  66 */     int buttonY = CFG.PADDING;
/*  67 */     int buttonX = paddingLeft;
/*     */     
/*  69 */     this; key = message.key;
/*  70 */     PMessage pMessage = message;
/*     */     
/*  72 */     if (pMessage != null) {
/*  73 */       iCivID = pMessage.fromCivID;
/*  74 */       civRight = 0;
/*     */       
/*  76 */       War war = (War)WarManager.lWars.get(pMessage.key);
/*     */       
/*  78 */       if (war != null) {
/*  79 */         if (war.isAggressor(iCivID)) {
/*  80 */           civRight = ((WarCivilization)war.lDefenders.get(0)).iCivID;
/*     */         } else {
/*     */           
/*  83 */           civRight = ((WarCivilization)war.lAggressors.get(0)).iCivID;
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*  88 */       int maxWidth = ImageManager.getImage(Images.giftBig).getWidth() + CFG.PADDING * 4;
/*     */       
/*  90 */       int tempTitlePaddingY = CFG.PADDING;
/*  91 */       int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  92 */       int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */       
/*  94 */       menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  95 */       menuElements.add(new ButtonFlag_Diplomacy(civRight, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */       
/*  97 */       menuElements.add(new Text_Static_ID(civRight, Game.getCiv(civRight).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  98 */       menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */ 
/*     */       
/* 102 */       menuElements.add(new TextIcon_Diplomacy(Images.warBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */           {
/*     */             public Color getColorBar() {
/* 105 */               return DiplomacyManager.COLOR_WAR;
/*     */             }
/*     */           });
/* 108 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 111 */       int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/* 112 */       int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 113 */       int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */       
/* 115 */       int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */       
/* 117 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("AtWar"), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 120 */               return Colors.getColorTopStats(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 125 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_MessageCallToWar.iCivID, InGame_MessageCallToWar.civRight, (Game.getCiv(InGame_MessageCallToWar.civRight)).diplomacy.isImprovingRelations(InGame_MessageCallToWar.iCivID), (Game.getCiv(InGame_MessageCallToWar.civRight)).diplomacy.isDamagingRelations(InGame_MessageCallToWar.iCivID));
/*     */             }
/*     */           });
/*     */       
/* 129 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 132 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 133 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 135 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 136 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 137 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 138 */               nElements.add(new MenuElement_HoverElement(nData));
/* 139 */               nData.clear();
/*     */               
/* 141 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 145 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(civRight).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 148 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 151 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 152 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 153 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 154 */               nElements.add(new MenuElement_HoverElement(nData));
/* 155 */               nData.clear();
/*     */               
/* 157 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 161 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES), Images.time, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 164 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */               
/* 168 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CallToArms"), "", Images.alliance, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 169 */               nElements.add(new MenuElement_HoverElement(nData));
/* 170 */               nData.clear();
/*     */               
/* 172 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", getText(), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 173 */               nElements.add(new MenuElement_HoverElement(nData));
/* 174 */               nData.clear();
/*     */               
/* 176 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 180 */       RulersManager.loadRulerIMG_DiplomacyLeft(iCivID);
/* 181 */       RulersManager.loadRulerIMG_DiplomacyRight(civRight);
/*     */       
/* 183 */       menuElements.add(new ButtonRuler_Diplomacy(iCivID, buttonX + CFG.PADDING, buttonY));
/*     */       
/* 185 */       menuElements.add(new ButtonRuler_Diplomacy(civRight, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */           {
/*     */             public Image getRulerImage() {
/* 188 */               return RulersManager.rulerIMG_DiplomacyRight;
/*     */             }
/*     */           });
/* 191 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 202 */       paddingLeft += CFG.PADDING;
/*     */       
/* 204 */       menuElements.add(new ButtonGame(Game.lang.get("Refuse"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 207 */               PMessage tMessage = Game.player.getMessage(InGame_MessageCallToWar.key);
/*     */               
/* 209 */               if (tMessage != null) {
/* 210 */                 tMessage.onAccept();
/*     */               }
/*     */               
/* 213 */               Game.menuManager.setVisibleInGame_PopUp(false);
/* 214 */               Game.player.removeMessage(InGame_MessageCallToWar.key);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 219 */               PMessage tMessage = Game.player.getMessage(InGame_MessageCallToWar.key);
/*     */               
/* 221 */               if (tMessage != null) {
/* 222 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 223 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 225 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Refuse"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 226 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 227 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 228 */                 nData.clear();
/*     */                 
/* 230 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Legacy"), "" + CFG.getPrecision2(GameValues.diplomacy.CALL_TO_ARMS_REFUSE_LEGACY, 100), Images.legacy, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/* 231 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 232 */                 nData.clear();
/*     */                 
/* 234 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/* 237 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 241 */       menuElements.add(new ButtonGame(Game.lang.get("Accept"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 244 */               InGame_MessageCallToWar.confirm();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 249 */               PMessage tMessage = Game.player.getMessage(InGame_MessageCallToWar.key);
/*     */               
/* 251 */               if (tMessage != null) {
/* 252 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 253 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 255 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("JoinAWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 256 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 257 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 258 */                 nData.clear();
/*     */                 
/* 260 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               } else {
/*     */                 
/* 263 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 267 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     } else {
/*     */       
/* 270 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 273 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 278 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 280 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 282 */     initMenu((MenuTitle)new MenuTitleIMG_Message(Game.lang.get("CallToArms"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 285 */             return InGame_MessageCallToWar.lTime;
/*     */           }
/* 287 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, (pMessage != null), true);
/*     */     
/* 289 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 294 */     DiplomacyManager.updateInAnimation();
/* 295 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 296 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 299 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 300 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 301 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 307 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 312 */     super.setVisible(visible);
/* 313 */     lTime = CFG.currentTimeMillis;
/* 314 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 318 */     PMessage tMessage = Game.player.getMessage(key);
/*     */     
/* 320 */     if (tMessage != null) {
/* 321 */       tMessage.onRefuse();
/*     */     }
/*     */     
/* 324 */     Game.menuManager.setVisibleInGame_PopUp(false);
/* 325 */     Game.player.removeMessage(key);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DiplomacyMessage\InGame_MessageCallToWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */