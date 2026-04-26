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
/*     */ public class InGame_MessageAlliance
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  46 */   public static long lTime = 0L;
/*     */   
/*  48 */   public static int iCivID = 0;
/*     */   
/*     */   public static String key;
/*     */   
/*     */   public InGame_MessageAlliance(String nKey) {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  56 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  58 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  60 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  62 */     int buttonYPadding = CFG.PADDING * 2;
/*  63 */     int buttonY = CFG.PADDING;
/*  64 */     int buttonX = paddingLeft;
/*     */     
/*  66 */     this; key = nKey;
/*  67 */     PMessage pMessage = Game.player.getMessage(key);
/*     */     
/*  69 */     if (pMessage != null) {
/*  70 */       iCivID = pMessage.fromCivID;
/*     */       
/*  72 */       int maxWidth = ImageManager.getImage(Images.giftBig).getWidth() + CFG.PADDING * 4;
/*     */       
/*  74 */       int tempTitlePaddingY = CFG.PADDING;
/*  75 */       int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  76 */       int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */       
/*  78 */       menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  79 */       menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */       
/*  81 */       menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  82 */       menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */ 
/*     */       
/*  86 */       menuElements.add(new TextIcon_Diplomacy(Images.allianceBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */           {
/*     */             public Color getColorBar() {
/*  89 */               return DiplomacyManager.COLOR_ALLIANCE;
/*     */             }
/*     */           });
/*  92 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/*  95 */       int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/*  96 */       int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/*  97 */       int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */       
/*  99 */       int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */       
/* 101 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 104 */               return Colors.getColorTopStats(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 109 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_MessageAlliance.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_MessageAlliance.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_MessageAlliance.iCivID));
/*     */             }
/*     */           });
/*     */       
/* 113 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 116 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 117 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 119 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 120 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 121 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 122 */               nElements.add(new MenuElement_HoverElement(nData));
/* 123 */               nData.clear();
/*     */               
/* 125 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 129 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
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
/* 145 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES), Images.time, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 148 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */               
/* 152 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Alliance"), "", Images.alliance, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 153 */               nElements.add(new MenuElement_HoverElement(nData));
/* 154 */               nData.clear();
/*     */               
/* 156 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", getText(), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 157 */               nElements.add(new MenuElement_HoverElement(nData));
/* 158 */               nData.clear();
/*     */               
/* 160 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 164 */       RulersManager.loadRulerIMG_DiplomacyLeft(iCivID);
/* 165 */       RulersManager.loadRulerIMG_DiplomacyRight(Game.player.iCivID);
/*     */       
/* 167 */       menuElements.add(new ButtonRuler_Diplomacy(iCivID, buttonX + CFG.PADDING, buttonY));
/*     */       
/* 169 */       menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */           {
/*     */             public Image getRulerImage() {
/* 172 */               return RulersManager.rulerIMG_DiplomacyRight;
/*     */             }
/*     */           });
/* 175 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 186 */       paddingLeft += CFG.PADDING;
/*     */       
/* 188 */       menuElements.add(new ButtonGame(Game.lang.get("Refuse"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 191 */               PMessage tMessage = Game.player.getMessage(InGame_MessageAlliance.key);
/*     */               
/* 193 */               if (tMessage != null) {
/* 194 */                 tMessage.onRefuse();
/*     */               }
/*     */               
/* 197 */               Game.menuManager.setVisibleInGame_PopUp(false);
/* 198 */               Game.player.removeMessage(InGame_MessageAlliance.key);
/*     */               
/* 200 */               (Game.getCiv(InGame_MessageAlliance.iCivID)).diplomacy.setRelation(InGame_MessageAlliance.iCivID, Game.player.iCivID, GameValues.diplomacy.DIPLOMACY_REFUSE_ALLIANCE_OPINION_CHANGE_TO);
/* 201 */               (Game.getCiv(Game.player.iCivID)).diplomacy.setRelation(Game.player.iCivID, InGame_MessageAlliance.iCivID, GameValues.diplomacy.DIPLOMACY_REFUSE_ALLIANCE_OPINION_CHANGE_TO);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 206 */               PMessage tMessage = Game.player.getMessage(InGame_MessageAlliance.key);
/*     */               
/* 208 */               if (tMessage != null) {
/* 209 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 210 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 212 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Refuse"), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/* 213 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 214 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 215 */                 nData.clear();
/*     */                 
/* 217 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Relations") + " -> ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_REFUSE_ALLIANCE_OPINION_CHANGE_TO, 10), Images.relationsDown, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 218 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 219 */                 nData.clear();
/*     */                 
/* 221 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/* 224 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 228 */       menuElements.add(new ButtonGame(Game.lang.get("Accept"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 231 */               InGame_MessageAlliance.confirm();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 236 */               PMessage tMessage = Game.player.getMessage(InGame_MessageAlliance.key);
/*     */               
/* 238 */               if (tMessage != null) {
/* 239 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 240 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 242 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("FormAlliance"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 243 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 244 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 245 */                 nData.clear();
/*     */                 
/* 247 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               } else {
/*     */                 
/* 250 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 254 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     } else {
/*     */       
/* 257 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 260 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 265 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 267 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 269 */     initMenu((MenuTitle)new MenuTitleIMG_Message(Game.lang.get("FormAlliance"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 272 */             return InGame_MessageAlliance.lTime;
/*     */           }
/* 274 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, (pMessage != null), true);
/*     */     
/* 276 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 281 */     DiplomacyManager.updateInAnimation();
/* 282 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 283 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 286 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 287 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 288 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 294 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 299 */     super.setVisible(visible);
/* 300 */     lTime = CFG.currentTimeMillis;
/* 301 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 305 */     PMessage tMessage = Game.player.getMessage(key);
/*     */     
/* 307 */     if (tMessage != null) {
/* 308 */       tMessage.onAccept();
/*     */     }
/*     */     
/* 311 */     Game.menuManager.setVisibleInGame_PopUp(false);
/* 312 */     Game.player.removeMessage(key);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DiplomacyMessage\InGame_MessageAlliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */