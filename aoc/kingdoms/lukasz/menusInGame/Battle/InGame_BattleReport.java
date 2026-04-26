/*     */ package aoc.kingdoms.lukasz.menusInGame.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleReport;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_SpecialWarscore;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BattleReport
/*     */   extends Menu {
/*     */   public static final int ANIMATION_TIME = 60;
/*  42 */   public static long lTime = 0L;
/*     */   
/*  44 */   public static Color colorBar = Color.WHITE;
/*     */   
/*     */   public InGame_BattleReport(int reportID) {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  50 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  52 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  54 */     int menuX = CFG.PADDING * 2;
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING * 2;
/*  58 */     int buttonY = CFG.PADDING;
/*  59 */     int buttonX = paddingLeft;
/*     */     
/*     */     try {
/*  62 */       int iCivIDLeft = ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iCivID;
/*  63 */       int iCivID = ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iCivID;
/*     */ 
/*     */       
/*  66 */       int maxWidth = ImageManager.getImage(Images.battleBig).getWidth() + CFG.PADDING * 4;
/*     */       
/*  68 */       int tempTitlePaddingY = CFG.PADDING;
/*  69 */       int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  70 */       int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */       
/*  72 */       if (((BattleReport)Game.player.lBattleReports.get(reportID)).playerWon) {
/*  73 */         colorBar = DiplomacyManager.COLOR_GREEN;
/*     */       } else {
/*  75 */         colorBar = DiplomacyManager.COLOR_RED;
/*     */       } 
/*     */       
/*  78 */       menuElements.add(new ButtonFlag_Diplomacy(iCivIDLeft, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  79 */       menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */       
/*  81 */       menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  82 */       menuElements.add(new Text_Static_ID(iCivIDLeft, Game.getCiv(iCivIDLeft).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */       
/*  84 */       menuElements.add(new TextIcon_Diplomacy(Images.battleBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */           {
/*     */             public Color getColorBar() {
/*  87 */               return InGame_BattleReport.colorBar;
/*     */             }
/*     */           });
/*  90 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/*  93 */       int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING;
/*  94 */       int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/*  95 */       int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 3) / 4;
/*     */       
/*  97 */       int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */       
/*  99 */       menuElements.add(new Text_StaticBG_ID_SpecialWarscore("" + Game.lang.get("WarScore") + ": ", CFG.getPrecision2(((BattleReport)Game.player.lBattleReports.get(reportID)).fWarScore, 100) + "%", CFG.FONT_REGULAR, -1, statsX, buttonY, statsW * 2 + CFG.PADDING, statsH, 0));
/*     */       
/* 101 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iSoldiers), Game_Calendar.IMG_MANPOWER, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iSoldiers)
/*     */           {
/*     */             public void buildElementHover() {
/* 104 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 105 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 107 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Soldiers") + ": ", CFG.FONT_BOLD));
/* 108 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + this.id), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 109 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 110 */               nElements.add(new MenuElement_HoverElement(nData));
/* 111 */               nData.clear();
/*     */               
/* 113 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 116 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iCasualties), Images.skull, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iCasualties)
/*     */           {
/*     */             public void buildElementHover() {
/* 119 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 120 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 122 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Casualties") + ": ", CFG.FONT_BOLD));
/* 123 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + this.id), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 124 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.skull, CFG.PADDING, 0));
/* 125 */               nElements.add(new MenuElement_HoverElement(nData));
/* 126 */               nData.clear();
/*     */               
/* 128 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 131 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iRetreated), Images.retreat, statsX, buttonY + (CFG.PADDING + statsH) * 3, statsW, statsH, maxIconW, ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportLeft.iRetreated)
/*     */           {
/*     */             public void buildElementHover() {
/* 134 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 135 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 137 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Retreated") + ": ", CFG.FONT_BOLD));
/* 138 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + this.id), CFG.FONT_BOLD, Colors.HOVER_RIGHT));
/* 139 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.retreat, CFG.PADDING, 0));
/* 140 */               nElements.add(new MenuElement_HoverElement(nData));
/* 141 */               nData.clear();
/*     */               
/* 143 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 147 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber(((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iSoldiers), Game_Calendar.IMG_MANPOWER, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iSoldiers)
/*     */           {
/*     */             public void buildElementHover() {
/* 150 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 151 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 153 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Soldiers") + ": ", CFG.FONT_BOLD));
/* 154 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + this.id), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 155 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 156 */               nElements.add(new MenuElement_HoverElement(nData));
/* 157 */               nData.clear();
/*     */               
/* 159 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 162 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber(((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iCasualties), Images.skull, statsX + CFG.PADDING + statsW, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iCasualties)
/*     */           {
/*     */             public void buildElementHover() {
/* 165 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 166 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 168 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Casualties") + ": ", CFG.FONT_BOLD));
/* 169 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + this.id), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 170 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.skull, CFG.PADDING, 0));
/* 171 */               nElements.add(new MenuElement_HoverElement(nData));
/* 172 */               nData.clear();
/*     */               
/* 174 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 177 */       menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber(((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iRetreated), Images.retreat, statsX + CFG.PADDING + statsW, buttonY + (CFG.PADDING + statsH) * 3, statsW, statsH, maxIconW, ((BattleReport)Game.player.lBattleReports.get(reportID)).civReportRight.iRetreated)
/*     */           {
/*     */             public void buildElementHover() {
/* 180 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 181 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 183 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Retreated") + ": ", CFG.FONT_BOLD));
/* 184 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + this.id), CFG.FONT_BOLD, Colors.HOVER_RIGHT));
/* 185 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.retreat, CFG.PADDING, 0));
/* 186 */               nElements.add(new MenuElement_HoverElement(nData));
/* 187 */               nData.clear();
/*     */               
/* 189 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 195 */       RulersManager.loadRulerIMG_DiplomacyLeft(iCivIDLeft);
/* 196 */       RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
/*     */       
/* 198 */       menuElements.add(new ButtonRuler_Diplomacy(iCivIDLeft, buttonX, buttonY));
/*     */       
/* 200 */       menuElements.add(new ButtonRuler_Diplomacy(iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth(), buttonY)
/*     */           {
/*     */             public Image getRulerImage() {
/* 203 */               return RulersManager.rulerIMG_DiplomacyRight;
/*     */             }
/*     */           });
/* 206 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 212 */       paddingLeft += CFG.PADDING;
/* 213 */       menuElements.add(new Text_StaticBG_ID_Special(Game.lang.get("Victorious"), CFG.FONT_BOLD, -1, 
/* 214 */             ((BattleReport)Game.player.lBattleReports.get(reportID)).leftSideWon ? paddingLeft : (paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2), buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.BUTTON_HEIGHT2, 0)
/*     */           {
/*     */             
/*     */             protected Color getColor(boolean isActive)
/*     */             {
/* 219 */               return Colors.getColorPositive(isActive, getIsHovered());
/*     */             }
/*     */           });
/* 222 */       menuElements.add(new ButtonGame_Style(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, 
/* 223 */             ((BattleReport)Game.player.lBattleReports.get(reportID)).leftSideWon ? (paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2) : paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */           {
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 228 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             }
/*     */           });
/* 231 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       
/* 233 */       int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */       
/* 235 */       menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */       
/* 237 */       initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("BattleOf", Game.getProvince(((BattleReport)Game.player.lBattleReports.get(reportID)).iProvinceID).getProvinceName()), true, false, Images.title600)
/*     */           {
/*     */             public long getTime() {
/* 240 */               return InGame_BattleReport.lTime;
/*     */             }
/*     */           }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/* 243 */     } catch (Exception ex) {
/* 244 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 250 */     DiplomacyManager.updateInAnimation();
/* 251 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 252 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 255 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 256 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 257 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 259 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 264 */     super.setVisible(visible);
/* 265 */     lTime = CFG.currentTimeMillis;
/* 266 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_BattleReport.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */