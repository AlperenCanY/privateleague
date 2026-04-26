/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_TitleSpecial_ID;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_FormCiv
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  47 */   public static long lTime = 0L;
/*     */   
/*  49 */   public static int formCivID = 0;
/*     */   
/*     */   public static boolean GO_BACK_TO_COURT = true;
/*     */   
/*     */   public InGame_FormCiv(int playerCivID) {
/*  54 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  56 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  57 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  59 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  61 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  62 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  64 */     int buttonYPadding = CFG.PADDING * 2;
/*  65 */     int buttonY = CFG.PADDING;
/*  66 */     int buttonX = paddingLeft;
/*     */     
/*  68 */     formCivID = playerCivID;
/*     */     
/*  70 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*     */ 
/*     */     
/*  73 */     buttonY += CFG.PADDING;
/*  74 */     buttonX = paddingLeft2;
/*     */     
/*  76 */     menuElements.add(new ButtonFlag_Formable(formCivID, buttonX, buttonY)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  83 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  85 */     int bHeight = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
/*     */ 
/*     */     
/*  88 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(formCivID)), buttonX, buttonY, menuWidth - buttonX - paddingLeft2, bHeight)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  95 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  96 */           .get("Provinces") + ": ", ((FormableCivManager.FormableCiv)Game.player.formableCivs
/*  97 */           .get(formCivID)).getControlledProvinces(Game.player.iCivID) + " / " + ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).getProvincesSize_WithoutNeutral(), Images.provinces, buttonX, buttonY + bHeight + CFG.PADDING, menuWidth - buttonX - paddingLeft2, bHeight, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 102 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 108 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 109 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 111 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ControlsProvinces") + ": ", this.sText2, this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 112 */             nElements.add(new MenuElement_HoverElement(nData));
/* 113 */             nData.clear();
/*     */             
/* 115 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 119 */     buttonX = paddingLeft;
/* 120 */     buttonY += ButtonFlag_Formable.getButtonHeight() + CFG.PADDING;
/*     */     
/* 122 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2, menuWidth - paddingLeft * 2, ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2));
/*     */     
/* 124 */     buttonY += CFG.PADDING;
/*     */     
/* 126 */     long population = 0L;
/* 127 */     float economy = 0.0F;
/*     */     
/* 129 */     for (int i = 0; i < ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).getProvincesSize(); i++) {
/* 130 */       if (Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).Provinces.get(i)).intValue()).getCivID() > 0) {
/* 131 */         population += Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).Provinces.get(i)).intValue()).getPopulationTotal();
/* 132 */         economy += Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).Provinces.get(i)).intValue()).getEconomyWithBonuses();
/*     */       } 
/*     */     } 
/*     */     
/* 136 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 137 */           .get("Population") + ": ", "" + 
/* 138 */           CFG.getNumberWithSpaces("" + population), Images.population, buttonX, buttonY, menuWidth - buttonX * 2, bHeight, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 143 */             return Colors.COLOR_POPULATION;
/*     */           }
/*     */         });
/* 146 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 148 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 149 */           .get("Economy") + ": ", "" + 
/* 150 */           CFG.getNumberWithSpaces("" + CFG.getPrecision2(economy, 1)), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, menuWidth - buttonX * 2, bHeight, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 155 */             return Colors.COLOR_TEXT_ECONOMY;
/*     */           }
/*     */         });
/* 158 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 160 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 163 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             
/* 165 */             if (InGame_FormCiv.GO_BACK_TO_COURT) {
/* 166 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEFAULT) {
/* 167 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */               }
/*     */               
/* 170 */               Game.menuManager.rebuildInGame_Government();
/* 171 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */             } else {
/*     */               
/* 174 */               InGame_Civ.iRebuildToCivID = Game.player.iCivID;
/* 175 */               Game.menuManager.rebuildInGame_Civ(true);
/*     */               
/* 177 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 178 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*     */               }
/*     */             } 
/*     */           }
/*     */         });
/* 183 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("FormCivilization"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, FormableCivManager.canFormACiv(Game.player.iCivID, ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).FormableCivTag), Images.v)
/*     */         {
/*     */           public void actionElement() {
/* 186 */             InGame_FormCiv.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 191 */             this.menuElementHover = FormableCivManager.getHover(InGame_FormCiv.formCivID);
/*     */           }
/*     */         });
/* 194 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 196 */     List<Integer> civs = new ArrayList<>();
/*     */     
/* 198 */     for (int j = 0; j < ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).getProvincesSize(); j++) {
/* 199 */       if (Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).Provinces.get(j)).intValue()).getCivID() > 0 && 
/* 200 */         !civs.contains(Integer.valueOf(Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).Provinces.get(j)).intValue()).getCivID()))) {
/* 201 */         civs.add(Integer.valueOf(Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).Provinces.get(j)).intValue()).getCivID()));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 207 */     if (!civs.isEmpty()) {
/* 208 */       int buttonYBefore = buttonY;
/* 209 */       buttonY += CFG.PADDING;
/* 210 */       int topTitleH = CFG.BUTTON_HEIGHT3 - CFG.PADDING * 2;
/*     */       
/* 212 */       menuElements.add(new Text_StaticBG_TitleSpecial_ID(Game.lang.get("Civilizations"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, topTitleH, civs.size())
/*     */           {
/*     */             public void buildElementHover() {
/* 215 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 216 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 218 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText() + ": ", CFG.getNumberWithSpaces("" + this.id), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 219 */               nElements.add(new MenuElement_HoverElement(nData));
/* 220 */               nData.clear();
/*     */               
/* 222 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 225 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 226 */       buttonX = paddingLeft;
/*     */ 
/*     */       
/*     */       int k;
/*     */       
/* 231 */       for (k = 0; k < civs.size(); k++) {
/* 232 */         if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth - paddingLeft) {
/* 233 */           buttonY += ButtonFlag_Diplomacy.getButtonHeight() + CFG.PADDING;
/* 234 */           buttonX = paddingLeft;
/*     */         } 
/*     */         
/* 237 */         if (Game.getCiv(((Integer)civs.get(k)).intValue()).getNumOfProvinces() > 0) {
/* 238 */           menuElements.add(new ButtonFlag_Diplomacy(((Integer)civs.get(k)).intValue(), buttonX, buttonY, true) {
/*     */                 public void actionElement() {
/* 240 */                   if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getCivID() == this.iCivID) {
/* 241 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 247 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 248 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */                   
/* 251 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, ((Game.getCiv(this.iCivID)).iCivRankPosition >= 0) ? (Game.lang.get("Ranking") + ": " + (Game.getCiv(this.iCivID)).iCivRankPosition) : Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getProvinceName()));
/* 252 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 253 */                   nData.clear();
/*     */                   
/* 255 */                   int numOfProvinces = 0;
/*     */                   
/* 257 */                   for (int i = 0; i < ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(InGame_FormCiv.formCivID)).getProvincesSize(); i++) {
/* 258 */                     if (Game.getProvince(((Integer)((FormableCivManager.FormableCiv)Game.player.formableCivs.get(InGame_FormCiv.formCivID)).Provinces.get(i)).intValue()).getCivID() == this.iCivID) {
/* 259 */                       numOfProvinces++;
/*     */                     }
/*     */                   } 
/*     */                   
/* 263 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + numOfProvinces), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 264 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 265 */                   nData.clear();
/*     */                   
/* 267 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 270 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */       
/* 274 */       for (k = menuElements.size() - 1; k >= 0; k--) {
/* 275 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING);
/*     */       }
/*     */       
/* 278 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonYBefore, menuWidth - paddingLeft2 * 2, buttonY - buttonYBefore));
/* 279 */       buttonY += CFG.PADDING;
/* 280 */       buttonX = paddingLeft;
/*     */     } 
/*     */     
/* 283 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 285 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 287 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("FormCivilization"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 290 */             return InGame_FormCiv.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 297 */     DiplomacyManager.updateInAnimation();
/* 298 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 299 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 302 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 303 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 304 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 310 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 315 */     super.setVisible(visible);
/* 316 */     lTime = CFG.currentTimeMillis;
/* 317 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 321 */     if (FormableCivManager.canFormACiv(Game.player.iCivID, ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).FormableCivTag) && 
/* 322 */       FormableCivManager.formCiv(Game.player.iCivID, ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(formCivID)).FormableCivTag)) {
/* 323 */       Game.soundsManager.playSound(SoundsManager.SOUND_FORMABLE);
/* 324 */       Game.menuManager.addToastPositive(Game.lang.get("Civilization") + ": ", Game.getCiv(Game.player.iCivID).getCivName(), Images.v);
/*     */     } 
/*     */ 
/*     */     
/* 328 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 330 */     if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEFAULT)
/* 331 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_FormCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */