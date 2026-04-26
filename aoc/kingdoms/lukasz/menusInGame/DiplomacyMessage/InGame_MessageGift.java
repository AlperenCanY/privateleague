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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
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
/*     */ public class InGame_MessageGift
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  42 */   public static long lTime = 0L;
/*     */   
/*  44 */   public static int iCivID = 0;
/*     */   
/*     */   public static String key;
/*     */   
/*     */   public InGame_MessageGift(String nKey) {
/*  49 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  51 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  52 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  54 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  56 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  58 */     int buttonYPadding = CFG.PADDING * 2;
/*  59 */     int buttonY = CFG.PADDING;
/*  60 */     int buttonX = paddingLeft;
/*     */     
/*  62 */     this; key = nKey;
/*  63 */     PMessage pMessage = Game.player.getMessage(key);
/*     */     
/*  65 */     if (pMessage != null) {
/*  66 */       iCivID = pMessage.fromCivID;
/*     */       
/*  68 */       int maxWidth = ImageManager.getImage(Images.giftBig).getWidth() + CFG.PADDING * 4;
/*     */       
/*  70 */       int tempTitlePaddingY = CFG.PADDING;
/*  71 */       int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  72 */       int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */       
/*  74 */       menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  75 */       menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */       
/*  77 */       menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  78 */       menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */ 
/*     */       
/*  82 */       menuElements.add(new TextIcon_Diplomacy(Images.giftBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */           {
/*     */             public Color getColorBar() {
/*  85 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */           });
/*  88 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/*  91 */       int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/*  92 */       int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/*  93 */       int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */       
/*  95 */       int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */       
/*  97 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 100 */               return Colors.getColorTopStats(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 105 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_MessageGift.iCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_MessageGift.iCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_MessageGift.iCivID));
/*     */             }
/*     */           });
/*     */       
/* 109 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 112 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 113 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 115 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 116 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 117 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 118 */               nElements.add(new MenuElement_HoverElement(nData));
/* 119 */               nData.clear();
/*     */               
/* 121 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 125 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 128 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 129 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 131 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 132 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 133 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 134 */               nElements.add(new MenuElement_HoverElement(nData));
/* 135 */               nData.clear();
/*     */               
/* 137 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 141 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy(CFG.getNumberWithSpaces("" + pMessage.iValue1), Images.gold, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, maxIconW, 0)
/*     */           {
/*     */             public void buildElementHover() {
/* 144 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 145 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 147 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Gold") + ": "));
/* 148 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 149 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goldPositive, CFG.PADDING, 0));
/* 150 */               nElements.add(new MenuElement_HoverElement(nData));
/* 151 */               nData.clear();
/*     */               
/* 153 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 157 */       RulersManager.loadRulerIMG_DiplomacyLeft(iCivID);
/* 158 */       RulersManager.loadRulerIMG_DiplomacyRight(Game.player.iCivID);
/*     */       
/* 160 */       menuElements.add(new ButtonRuler_Diplomacy(iCivID, buttonX + CFG.PADDING, buttonY));
/*     */       
/* 162 */       menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */           {
/*     */             public Image getRulerImage() {
/* 165 */               return RulersManager.rulerIMG_DiplomacyRight;
/*     */             }
/*     */           });
/* 168 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 179 */       paddingLeft += CFG.PADDING;
/*     */       
/* 181 */       menuElements.add(new ButtonGame(Game.lang.get("Refuse"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 184 */               PMessage tMessage = Game.player.getMessage(InGame_MessageGift.key);
/*     */               
/* 186 */               if (tMessage != null) {
/* 187 */                 tMessage.onRefuse();
/*     */               }
/*     */               
/* 190 */               Game.menuManager.setVisibleInGame_PopUp(false);
/* 191 */               Game.player.removeMessage(InGame_MessageGift.key);
/*     */             }
/*     */           });
/* 194 */       menuElements.add(new ButtonGame(Game.lang.get("Accept"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             public void actionElement() {
/* 197 */               InGame_MessageGift.confirm();
/*     */             }
/*     */           });
/* 200 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     } else {
/*     */       
/* 203 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 206 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 211 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 213 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 215 */     initMenu((MenuTitle)new MenuTitleIMG_Message(Game.lang.get("AGiftFromCivA", Game.getCiv(iCivID).getCivName()), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 218 */             return InGame_MessageGift.lTime;
/*     */           }
/* 220 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, (pMessage != null), true);
/*     */     
/* 222 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 227 */     DiplomacyManager.updateInAnimation();
/* 228 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 229 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 232 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 233 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 234 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 240 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 245 */     super.setVisible(visible);
/* 246 */     lTime = CFG.currentTimeMillis;
/* 247 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 251 */     PMessage tMessage = Game.player.getMessage(key);
/*     */     
/* 253 */     if (tMessage != null) {
/* 254 */       tMessage.onAccept();
/*     */     }
/*     */     
/* 257 */     Game.menuManager.setVisibleInGame_PopUp(false);
/* 258 */     Game.player.removeMessage(key);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DiplomacyMessage\InGame_MessageGift.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */