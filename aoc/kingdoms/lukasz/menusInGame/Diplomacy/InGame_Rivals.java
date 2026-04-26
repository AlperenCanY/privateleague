/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RivalsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Rivals
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  44 */   public static long lTime = 0L;
/*     */   
/*     */   public static int rivalCivID;
/*     */   
/*     */   public static boolean backToRivalsList = false;
/*     */   
/*     */   public InGame_Rivals() {
/*  51 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  53 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  54 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  56 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  58 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  60 */     int buttonYPadding = CFG.PADDING * 2;
/*  61 */     int buttonY = buttonYPadding;
/*  62 */     int buttonX = paddingLeft;
/*     */     
/*  64 */     int rightW = menuWidth - paddingLeft * 2 - ButtonFlag.getButtonWidth() - CFG.PADDING * 2;
/*  65 */     int rightH = (ButtonFlag.getButtonHeight() - CFG.PADDING) / 2;
/*     */     
/*  67 */     menuElements.add(new ButtonFlag(rivalCivID, buttonX, buttonY, true)
/*     */         {
/*     */           public int getFlagCivID() {
/*  70 */             return this.iCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  75 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  76 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  78 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, Game.lang.get("Provinces") + ": " + Game.getCiv(this.iCivID).getNumOfProvinces()));
/*  79 */             nElements.add(new MenuElement_HoverElement(nData));
/*  80 */             nData.clear();
/*     */             
/*  82 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  83 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getCiv(this.iCivID).getPopulationTotal()), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/*  84 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0));
/*  85 */             nElements.add(new MenuElement_HoverElement(nData));
/*  86 */             nData.clear();
/*     */             
/*  88 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  92 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.getCiv(rivalCivID).getCivName(), buttonX + ButtonFlag.getButtonWidth() + CFG.PADDING * 2, buttonY, rightW, rightH)
/*     */         {
/*     */           public void actionElement() {
/*  95 */             Game.mapCoords.centerToProvinceID(Game.getCiv(InGame_Rivals.rivalCivID).getCapitalProvinceID());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 100 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 101 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 103 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Rivals.rivalCivID, Game.lang.get("Provinces") + ": " + Game.getCiv(InGame_Rivals.rivalCivID).getNumOfProvinces()));
/* 104 */             nElements.add(new MenuElement_HoverElement(nData));
/* 105 */             nData.clear();
/*     */             
/* 107 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 108 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.getCiv(InGame_Rivals.rivalCivID).getCapitalProvinceID()).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 109 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 110 */             nElements.add(new MenuElement_HoverElement(nData));
/* 111 */             nData.clear();
/*     */             
/* 113 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 117 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 118 */           .get("MonthlyLegacy") + ": ", "+" + 
/* 119 */           CFG.getPrecision2(RivalsManager.getLegacy(Game.player.iCivID, rivalCivID), 100), Images.legacy, buttonX + 
/*     */           
/* 121 */           ButtonFlag.getButtonWidth() + CFG.PADDING * 2, buttonY + rightH + CFG.PADDING, rightW, rightH, ImageManager.getImage(Images.gold).getWidth())
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/* 125 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 126 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 128 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "" + this.sText2, Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 140 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 143 */     buttonY += ButtonFlag.getButtonHeight() + buttonYPadding;
/*     */     
/* 145 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 146 */           .get("MaximumManpower") + ": ", "+" + 
/* 147 */           CFG.getPrecision2(RivalsManager.getManpower(Game.player.iCivID, rivalCivID), 1), Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, rightH, 
/*     */           
/* 149 */           ImageManager.getImage(Images.gold).getWidth())
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/* 153 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 154 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 156 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + this.sText2, Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 157 */             nElements.add(new MenuElement_HoverElement(nData));
/* 158 */             nData.clear();
/*     */             
/* 160 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 163 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 165 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 168 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             
/* 170 */             if (InGame_Rivals.backToRivalsList && (Game.getCiv(Game.player.iCivID)).diplomacy.rivals.size() < GameValues.rivals.RIVALS_LIMIT) {
/* 171 */               Game.menuManager.rebuildInGame_RivalsList();
/*     */             }
/*     */           }
/*     */         });
/* 175 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.rivals)
/*     */         {
/*     */           public void actionElement() {
/* 178 */             InGame_Rivals.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 183 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 184 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 186 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Rival") + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 187 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getCiv(InGame_Rivals.rivalCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 188 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rivals, CFG.PADDING, 0));
/* 189 */             nElements.add(new MenuElement_HoverElement(nData));
/* 190 */             nData.clear();
/*     */             
/* 192 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 195 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 202 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 204 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 206 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Rivalry"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 209 */             return InGame_Rivals.lTime;
/*     */           }
/* 211 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 216 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 217 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 220 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 221 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 222 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 224 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 229 */     super.setVisible(visible);
/* 230 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 234 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.addRival(Game.player.iCivID, rivalCivID)) {
/* 235 */       InGame_Info.iCivID = Game.player.iCivID;
/* 236 */       InGame_Info.iCivID2 = rivalCivID;
/*     */       
/* 238 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("Rivals"), Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(rivalCivID).getCivName());
/* 239 */       InGame_Info.imgID = Images.infoDiplomacy;
/*     */       
/* 241 */       if (Game.menuManager.getVisibleInGame_Civ()) {
/* 242 */         InGame_Civ.iRebuildToCivID = rivalCivID;
/* 243 */         Game.menuManager.rebuildInGame_Civ(true);
/* 244 */         InGame_Civ.lTime = 0L;
/*     */       } 
/*     */     } else {
/*     */       
/* 248 */       Game.menuManager.addToast_Error(Game.lang.get("Rivals") + ": " + Game.lang.get("Limit") + ": " + GameValues.rivals.RIVALS_LIMIT, Images.rivals);
/*     */     } 
/*     */     
/* 251 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 253 */     if (backToRivalsList && (Game.getCiv(Game.player.iCivID)).diplomacy.rivals.size() < GameValues.rivals.RIVALS_LIMIT)
/* 254 */       Game.menuManager.rebuildInGame_RivalsList(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_Rivals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */