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
/*     */ public class InGame_MessageNonAggressionPact
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  45 */   public static long lTime = 0L;
/*     */   
/*  47 */   public static int iCivID = 0;
/*     */   
/*     */   public static String key;
/*     */   
/*     */   public InGame_MessageNonAggressionPact(String nKey) {
/*  52 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  54 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  55 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  59 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  61 */     int buttonYPadding = CFG.PADDING * 2;
/*  62 */     int buttonY = CFG.PADDING;
/*  63 */     int buttonX = paddingLeft;
/*     */     
/*  65 */     this; key = nKey;
/*  66 */     PMessage pMessage = Game.player.getMessage(key);
/*     */     
/*  68 */     if (pMessage != null) {
/*  69 */       iCivID = pMessage.fromCivID;
/*     */       
/*  71 */       int maxWidth = ImageManager.getImage(Images.giftBig).getWidth() + CFG.PADDING * 4;
/*     */       
/*  73 */       int tempTitlePaddingY = CFG.PADDING;
/*  74 */       int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  75 */       int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */       
/*  77 */       menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  78 */       menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */       
/*  80 */       menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  81 */       menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */ 
/*     */       
/*  85 */       menuElements.add(new TextIcon_Diplomacy(Images.nonAggressionBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */           {
/*     */             public Color getColorBar() {
/*  88 */               return DiplomacyManager.COLOR_NON_AGGRESSION_PACT;
/*     */             }
/*     */           });
/*  91 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/*  94 */       int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/*  95 */       int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/*  96 */       int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */       
/*  98 */       int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */       
/* 100 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 103 */               return Colors.getColorTopStats(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 108 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_MessageNonAggressionPact.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_MessageNonAggressionPact.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_MessageNonAggressionPact.iCivID));
/*     */             }
/*     */           });
/*     */       
/* 112 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 115 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 116 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 118 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 119 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 120 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 121 */               nElements.add(new MenuElement_HoverElement(nData));
/* 122 */               nData.clear();
/*     */               
/* 124 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 128 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 131 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 132 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 134 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 135 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 136 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 137 */               nElements.add(new MenuElement_HoverElement(nData));
/* 138 */               nData.clear();
/*     */               
/* 140 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 144 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_EXPIRES), Images.time, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 147 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 148 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 150 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Expires") + ": "));
/* 151 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 152 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.time, CFG.PADDING, 0));
/* 153 */               nElements.add(new MenuElement_HoverElement(nData));
/* 154 */               nData.clear();
/*     */               
/* 156 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 160 */       RulersManager.loadRulerIMG_DiplomacyLeft(iCivID);
/* 161 */       RulersManager.loadRulerIMG_DiplomacyRight(Game.player.iCivID);
/*     */       
/* 163 */       menuElements.add(new ButtonRuler_Diplomacy(iCivID, buttonX + CFG.PADDING, buttonY));
/*     */       
/* 165 */       menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */           {
/*     */             public Image getRulerImage() {
/* 168 */               return RulersManager.rulerIMG_DiplomacyRight;
/*     */             }
/*     */           });
/* 171 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 182 */       paddingLeft += CFG.PADDING;
/*     */       
/* 184 */       menuElements.add(new ButtonGame(Game.lang.get("Refuse"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 187 */               PMessage tMessage = Game.player.getMessage(InGame_MessageNonAggressionPact.key);
/*     */               
/* 189 */               if (tMessage != null) {
/* 190 */                 tMessage.onRefuse();
/*     */               }
/*     */               
/* 193 */               Game.menuManager.setVisibleInGame_PopUp(false);
/* 194 */               Game.player.removeMessage(InGame_MessageNonAggressionPact.key);
/*     */             }
/*     */           });
/* 197 */       menuElements.add(new ButtonGame(Game.lang.get("Accept"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 200 */               InGame_MessageNonAggressionPact.confirm();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 205 */               PMessage tMessage = Game.player.getMessage(InGame_MessageNonAggressionPact.key);
/*     */               
/* 207 */               if (tMessage != null) {
/* 208 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 209 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 211 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SignNonAggressionPactWithCivA", Game.getCiv(tMessage.fromCivID).getCivName()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 212 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nonAggression, CFG.PADDING, 0));
/* 213 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 214 */                 nData.clear();
/*     */                 
/* 216 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               } else {
/*     */                 
/* 219 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 223 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     } else {
/*     */       
/* 226 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 229 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 234 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 236 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 238 */     int withCivID = 0;
/*     */     
/* 240 */     if (pMessage != null) {
/* 241 */       withCivID = pMessage.fromCivID;
/*     */     }
/*     */     
/* 244 */     initMenu((MenuTitle)new MenuTitleIMG_Message(Game.lang.get("SignNonAggressionPactWithCivA", Game.getCiv(withCivID).getCivName()), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 247 */             return InGame_MessageNonAggressionPact.lTime;
/*     */           }
/* 249 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, (pMessage != null), true);
/*     */     
/* 251 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 256 */     DiplomacyManager.updateInAnimation();
/* 257 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 258 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 261 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 262 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 263 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 269 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 274 */     super.setVisible(visible);
/* 275 */     lTime = CFG.currentTimeMillis;
/* 276 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 280 */     PMessage tMessage = Game.player.getMessage(key);
/*     */     
/* 282 */     if (tMessage != null) {
/* 283 */       tMessage.onAccept();
/*     */     }
/*     */     
/* 286 */     Game.menuManager.setVisibleInGame_PopUp(false);
/* 287 */     Game.player.removeMessage(key);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DiplomacyMessage\InGame_MessageNonAggressionPact.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */