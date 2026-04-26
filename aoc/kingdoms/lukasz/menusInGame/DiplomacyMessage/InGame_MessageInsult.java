/*     */ package aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DeclareWar;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_MessageInsult
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  46 */   public static long lTime = 0L;
/*     */   
/*  48 */   public static int iCivID = 0;
/*     */   
/*     */   public static String key;
/*     */   
/*     */   public InGame_MessageInsult(String nKey) {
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
/*  86 */       menuElements.add(new TextIcon_Diplomacy(Images.insultBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */           {
/*     */             public Color getColorBar() {
/*  89 */               return DiplomacyManager.COLOR_INSULT;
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
/* 109 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_MessageInsult.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_MessageInsult.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_MessageInsult.iCivID));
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
/* 145 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game_Calendar.getDate_ByTurnID(pMessage.expiresTurnID), Images.time, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 148 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 149 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 151 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Expires") + ": "));
/* 152 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 153 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.time, CFG.PADDING, 0));
/* 154 */               nElements.add(new MenuElement_HoverElement(nData));
/* 155 */               nData.clear();
/*     */               
/* 157 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 161 */       RulersManager.loadRulerIMG_DiplomacyLeft(iCivID);
/* 162 */       RulersManager.loadRulerIMG_DiplomacyRight(Game.player.iCivID);
/*     */       
/* 164 */       menuElements.add(new ButtonRuler_Diplomacy(iCivID, buttonX + CFG.PADDING, buttonY));
/*     */       
/* 166 */       menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */           {
/*     */             public Image getRulerImage() {
/* 169 */               return RulersManager.rulerIMG_DiplomacyRight;
/*     */             }
/*     */           });
/* 172 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 175 */       menuElements.add(new Text_Desc(DiplomacyManager.getInsult(), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 178 */               return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */             }
/*     */           });
/* 181 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       
/* 183 */       paddingLeft += CFG.PADDING;
/*     */       
/* 185 */       menuElements.add(new ButtonGame(Game.lang.get("WithdrawTheDiplomat"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 188 */               InGame_MessageInsult.confirm();
/*     */             }
/*     */           });
/* 191 */       menuElements.add(new ButtonGame(Game.lang.get("DeclareWar"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 194 */               PMessage tMessage = Game.player.getMessage(InGame_MessageInsult.key);
/*     */               
/* 196 */               if (tMessage != null) {
/* 197 */                 tMessage.onAccept();
/* 198 */                 InGame_DeclareWar.actionDeclareWar(Game.player.iCivID, tMessage.fromCivID, true);
/*     */               } 
/*     */               
/* 201 */               Game.menuManager.setVisibleInGame_PopUp(false);
/* 202 */               Game.player.removeMessage(InGame_MessageInsult.key);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 207 */               PMessage tMessage = Game.player.getMessage(InGame_MessageInsult.key);
/*     */               
/* 209 */               if (tMessage != null) {
/* 210 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 211 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 213 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DeclareWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 214 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 215 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 216 */                 nData.clear();
/*     */                 
/* 218 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               } else {
/*     */                 
/* 221 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 225 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     } else {
/*     */       
/* 228 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 231 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 236 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 238 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 240 */     initMenu((MenuTitle)new MenuTitleIMG_Message(Game.lang.get("AnInsultFrom") + ": " + Game.getCiv(iCivID).getCivName(), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 243 */             return InGame_MessageInsult.lTime;
/*     */           }
/* 245 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, (pMessage != null), true);
/*     */     
/* 247 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 252 */     DiplomacyManager.updateInAnimation();
/* 253 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 254 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 257 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 258 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 259 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 265 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 270 */     super.setVisible(visible);
/* 271 */     lTime = CFG.currentTimeMillis;
/* 272 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 276 */     PMessage tMessage = Game.player.getMessage(key);
/*     */     
/* 278 */     if (tMessage != null) {
/* 279 */       tMessage.onRefuse();
/*     */     }
/*     */     
/* 282 */     Game.menuManager.setVisibleInGame_PopUp(false);
/* 283 */     Game.player.removeMessage(key);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DiplomacyMessage\InGame_MessageInsult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */