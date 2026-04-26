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
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTechnology;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ShareTechnology
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*     */   
/*     */   public void shareRandomTechnology(int civID) {
/*  57 */     List<Integer> possibleToShare = new ArrayList<>();
/*     */     
/*  59 */     for (int i = 0; i < TechnologyTree.iTechnologySize; i++) {
/*  60 */       if (Game.getCiv(Game.player.iCivID).getTechResearched(i) && 
/*  61 */         !Game.getCiv(civID).getTechResearched(i) && (
/*  62 */         ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech < 0 || Game.getCiv(civID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech)) && (
/*  63 */         ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech2 < 0 || Game.getCiv(civID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech2))) {
/*  64 */         possibleToShare.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     if (possibleToShare.size() > 0) {
/*  72 */       technologyID = ((Integer)possibleToShare.get(Game.oR.nextInt(possibleToShare.size()))).intValue();
/*     */     } else {
/*     */       
/*  75 */       technologyID = -1;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*  80 */   public static long lTime = 0L;
/*     */   
/*  82 */   public static int shareWithCivID = 0;
/*  83 */   public static int technologyID = 0;
/*     */   
/*     */   public InGame_ShareTechnology(int nCivID) {
/*  86 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  88 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  89 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  91 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  93 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  95 */     int buttonYPadding = CFG.PADDING * 2;
/*  96 */     int buttonY = CFG.PADDING;
/*  97 */     int buttonX = paddingLeft;
/*     */     
/*  99 */     shareWithCivID = nCivID;
/* 100 */     shareRandomTechnology(shareWithCivID);
/*     */     
/* 102 */     int maxWidth = ImageManager.getImage(Images.insultBig).getWidth() + CFG.PADDING * 4;
/*     */     
/* 104 */     int tempTitlePaddingY = CFG.PADDING;
/* 105 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/* 106 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/* 108 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/* 109 */     menuElements.add(new ButtonFlag_Diplomacy(shareWithCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/* 111 */     menuElements.add(new Text_Static_ID(shareWithCivID, Game.getCiv(shareWithCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/* 112 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */ 
/*     */     
/* 115 */     menuElements.add(new TextIcon_Diplomacy(Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/* 118 */             return Colors.TECH_BLUE;
/*     */           }
/*     */         });
/* 121 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 124 */     int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING * 2;
/* 125 */     int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 126 */     int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/* 128 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */     
/* 130 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy(Game.lang.get("Opinion") + ": " + CFG.getPrecision2((Game.getCiv(shareWithCivID)).diplomacy.getRelation(Game.player.iCivID), 1), Images.relations, statsX, buttonY, statsW * 2 + CFG.PADDING / 2 * 2, statsH, maxIconW, 0)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 133 */             return Colors.getColorTopStats(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 138 */             this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_ShareTechnology.shareWithCivID, Game.player.iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_ShareTechnology.shareWithCivID), (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_ShareTechnology.shareWithCivID));
/*     */           }
/*     */         });
/*     */     
/* 142 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(Game.getCiv(Game.player.iCivID).getResearchedTechnologies()), Game_Calendar.IMG_TECHNOLOGY, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 145 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 146 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 148 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UnlockedTechnologies") + ": "));
/* 149 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getResearchedTechnologies(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 150 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 151 */             nElements.add(new MenuElement_HoverElement(nData));
/* 152 */             nData.clear();
/*     */             
/* 154 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 174 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber(Game.getCiv(shareWithCivID).getResearchedTechnologies()), Game_Calendar.IMG_TECHNOLOGY, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 177 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 178 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 180 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UnlockedTechnologies") + ": "));
/* 181 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(InGame_ShareTechnology.shareWithCivID).getResearchedTechnologies(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 182 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */             
/* 186 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 206 */           .get("Opinion") + ": ", (
/* 207 */           (GameValues.diplomacy.SHARE_TECHNOLOGY_OPINION > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.diplomacy.SHARE_TECHNOLOGY_OPINION, 100), Images.relationsUp, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW * 2 + CFG.PADDING, statsH, 
/*     */           
/* 209 */           ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2));
/*     */ 
/*     */     
/* 212 */     RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
/* 213 */     RulersManager.loadRulerIMG_DiplomacyRight(shareWithCivID);
/*     */     
/* 215 */     menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, buttonX + CFG.PADDING, buttonY));
/*     */     
/* 217 */     menuElements.add(new ButtonRuler_Diplomacy(shareWithCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING, buttonY)
/*     */         {
/*     */           public Image getRulerImage() {
/* 220 */             return RulersManager.rulerIMG_DiplomacyRight;
/*     */           }
/*     */         });
/* 223 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 226 */     if (technologyID < 0) {
/* 227 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 228 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 231 */       menuElements.add(new ButtonTechnology(Images.techAvailable, technologyID, menuWidth / 2 - 
/* 232 */             ImageManager.getImage(Images.techGray).getWidth() / 2, buttonY + CFG.PADDING, false, -1)
/*     */           {
/*     */             public void actionElement() {
/* 235 */               Game.menuManager.rebuildInGame_ShareTechnology(InGame_ShareTechnology.shareWithCivID);
/*     */             }
/*     */           });
/*     */       
/* 239 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY, menuWidth - paddingLeft * 2, TechnologyTree.iTechnologyHeight + CFG.PADDING * 2));
/* 240 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 244 */     paddingLeft += CFG.PADDING;
/*     */     
/* 246 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 249 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 252 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("ShareTechnology"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Game_Calendar.IMG_TECHNOLOGY)
/*     */         {
/*     */           public void actionElement() {
/* 255 */             InGame_ShareTechnology.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 260 */             return (InGame_ShareTechnology.technologyID >= 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 265 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 266 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 268 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ShareTechnology"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 269 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 270 */             nElements.add(new MenuElement_HoverElement(nData));
/* 271 */             nData.clear();
/*     */             
/* 273 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 274 */             nData.add(new MenuElement_HoverElement_Type_Text(((GameValues.diplomacy.SHARE_TECHNOLOGY_OPINION > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.diplomacy.SHARE_TECHNOLOGY_OPINION, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 275 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 276 */             nElements.add(new MenuElement_HoverElement(nData));
/* 277 */             nData.clear();
/*     */             
/* 279 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 284 */             return SoundsManager.DIPLOMACY_CLICK;
/*     */           }
/*     */         });
/* 287 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 289 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 291 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 293 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("ShareTechnology"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 296 */             return InGame_ShareTechnology.lTime;
/*     */           }
/* 298 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 303 */     DiplomacyManager.updateInAnimation();
/* 304 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 305 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 308 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 309 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 310 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 316 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 321 */     super.setVisible(visible);
/* 322 */     lTime = CFG.currentTimeMillis;
/* 323 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 327 */     if (technologyID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 331 */     Game.getCiv(shareWithCivID).addTechnology(technologyID, false);
/*     */     
/* 333 */     (Game.getCiv(shareWithCivID)).diplomacy.updateRelation(shareWithCivID, Game.player.iCivID, GameValues.diplomacy.SHARE_TECHNOLOGY_OPINION);
/* 334 */     (Game.getCiv(Game.player.iCivID)).diplomacy.updateRelation(Game.player.iCivID, shareWithCivID, GameValues.diplomacy.SHARE_TECHNOLOGY_OPINION);
/*     */     
/* 336 */     if (Game.menuManager.getVisibleInGame_Civ()) {
/* 337 */       InGame_Civ.rebuildMenu();
/*     */     }
/*     */     
/* 340 */     InGame_Info.iCivID = Game.player.iCivID;
/* 341 */     InGame_Info.iCivID2 = shareWithCivID;
/*     */     
/* 343 */     Game.menuManager.rebuildInGame_Info(Game.lang.get("TechnologyShared"), Game.getCiv(shareWithCivID).getCivName());
/* 344 */     InGame_Info.imgID = Images.infoDiplomacy;
/*     */     
/* 346 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(shareWithCivID).getCapitalProvinceID(), Colors.TECH_BLUE);
/*     */     
/* 348 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_ShareTechnology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */