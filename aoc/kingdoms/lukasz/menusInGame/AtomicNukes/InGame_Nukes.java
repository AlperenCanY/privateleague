/*     */ package aoc.kingdoms.lukasz.menusInGame.AtomicNukes;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_AtomicBomb;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_NuclearReactor;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageFull;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle_Nukes;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Nukes
/*     */   extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  50 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Nukes() {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  59 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  60 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  62 */     int buttonYPadding = CFG.PADDING * 2;
/*  63 */     int buttonY = 0;
/*  64 */     int buttonX = paddingLeft;
/*     */ 
/*     */     
/*  67 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("NuclearReactor"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  68 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  70 */     int statsY = buttonY;
/*     */     
/*  72 */     menuElements.add(new Button_NuclearReactor(paddingLeft, buttonY)
/*     */         {
/*     */           public void actionElement() {
/*  75 */             if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(Game.player.iCivID)) {
/*  76 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), Images.nuke);
/*     */             
/*     */             }
/*  79 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 5) {
/*  80 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/*  82 */               Game.menuManager.rebuildInGame_UpgradeNuclearReactor();
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/*  87 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  88 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  90 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  91 */     int statW = menuWidth - buttonX - paddingLeft;
/*  92 */     int statH = (Button_NuclearReactor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  94 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH)
/*     */         {
/*     */           public void actionElement() {
/*  97 */             if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(Game.player.iCivID)) {
/*  98 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), Images.nuke);
/*     */             
/*     */             }
/* 101 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 5) {
/* 102 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/* 104 */               Game.menuManager.rebuildInGame_UpgradeNuclearReactor();
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 111 */             this.menuElementHover = InGame_Nukes.getHoverNuclearReactor();
/*     */           }
/*     */         });
/* 114 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 117 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 118 */           .get("AtomicBombCost") + ": ", 
/* 119 */           CFG.getPrecision2(Game.getNuclearReactor_AtomicBombCost(Game.player.iCivID) * 100.0F, 100) + "%", Images.nuke, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 122 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 124 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 125 */           .get("ProductionEfficiency") + ": ", "+" + 
/* 126 */           CFG.getPrecision2(Game.getNuclearReactor_ProductionEfficiency(Game.player.iCivID), 100) + "%", Images.goods, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/* 129 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 131 */     buttonX = paddingLeft;
/*     */     
/* 133 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("AtomicBomb"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 134 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 136 */     statsY = buttonY;
/*     */     
/* 138 */     menuElements.add(new Button_AtomicBomb(paddingLeft, buttonY)
/*     */         {
/*     */           public void actionElement() {
/* 141 */             if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 6) {
/* 142 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/*     */               
/* 145 */               Game.menuManager.rebuildInGame_BuildAtomicBomb();
/*     */             } 
/*     */           }
/*     */         });
/* 149 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 150 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 152 */     maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 153 */     statW = menuWidth - buttonX - paddingLeft;
/* 154 */     statH = (Button_NuclearReactor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/* 156 */     menuElements.add(new Text_StaticBG_RulerTitle_Nukes(Game.lang.get("AtomicBombs") + ": " + Game.getCiv(Game.player.iCivID).getNukes(), buttonX, statsY, statW, statH)
/*     */         {
/*     */           public void actionElement() {
/* 159 */             if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 6) {
/* 160 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/*     */               
/* 163 */               Game.menuManager.rebuildInGame_BuildAtomicBomb();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 169 */             this.menuElementHover = InGame_Nukes.getHoverBuildAtomicBomb();
/*     */           }
/*     */         });
/* 172 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 174 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 175 */           .get("Cost") + ": ", 
/* 176 */           CFG.getPrecision2(Game.getAtomicBombCost(Game.player.iCivID), 100), Images.gold, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 181 */             return Colors.HOVER_RIGHT;
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 186 */             if (this.iCurrent != (int)Game.getAtomicBombCost(Game.player.iCivID)) {
/* 187 */               this.iCurrent = (int)Game.getAtomicBombCost(Game.player.iCivID);
/*     */               
/* 189 */               this.sText2 = CFG.getPrecision2(Game.getAtomicBombCost(Game.player.iCivID), 100);
/* 190 */               Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), this.sText2);
/* 191 */               this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*     */             } 
/*     */             
/* 194 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 197 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 199 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 200 */           .get("ProductionTime") + ": ", Game.lang
/* 201 */           .get("DaysX", Game.getAtomicBombProductionTime(Game.player.iCivID)), Images.time, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 206 */             return Colors.HOVER_RIGHT;
/*     */           }
/*     */         });
/* 209 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 211 */     buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 216 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("NuclearWeapons"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 217 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 219 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("AtomicBombs") + ": ", Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW, 0, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 222 */             return super.getTextToDraw() + Game.getCiv(Game.player.iCivID).getNukes();
/*     */           }
/*     */         });
/* 225 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 228 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("DropAtomicBomb") + ": " + Game.lang.get("ChooseAProvince"), Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW, 0, true)
/*     */         {
/*     */           public void actionElement() {
/* 231 */             if (Game.getCiv(Game.player.iCivID).getNukes() <= 0) {
/* 232 */               Game.menuManager.addToast_Error(Game.lang.get("AtomicBombs") + ": " + Game.getCiv(Game.player.iCivID).getNukes(), Images.nuke);
/* 233 */               return;
/*     */             }
/*     */             
/* 235 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/* 236 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             } else {
/*     */               
/* 239 */               Game.gameActiveProvince.resetLastActiveProvince();
/* 240 */               Game.setActiveProvinceID(-1);
/* 241 */               Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */               
/* 243 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 249 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/* 250 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 253 */             return super.getColor(isActive);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 258 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 259 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 261 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DropAtomicBomb") + ": " + Game.lang.get("ChooseAProvince"), Colors.HOVER_GOLD));
/* 262 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 263 */             nElements.add(new MenuElement_HoverElement(nData));
/* 264 */             nData.clear();
/*     */             
/* 266 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AtomicBombs") + ": ", "" + Game.getCiv(Game.player.iCivID).getNukes(), Images.nuke, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 267 */             nElements.add(new MenuElement_HoverElement(nData));
/* 268 */             nData.clear();
/*     */             
/* 270 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 273 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 276 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 278 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 280 */     initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 283 */             return InGame_Nukes.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 290 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 291 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 294 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 295 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 296 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 298 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 303 */     super.updateLanguage();
/*     */     
/* 305 */     getTitle().setText(Game.lang.get("NuclearWeapons"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 310 */     super.setVisible(visible);
/* 311 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 313 */     if (!visible && 
/* 314 */       Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/* 315 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 322 */     super.actionCloseMenu();
/*     */     
/* 324 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NUKE_CHOOSE_PROVINCE) {
/* 325 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverNuclearReactor() {
/* 330 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 331 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 333 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("NuclearReactor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     
/* 335 */     nElements.add(new MenuElement_HoverElement(nData));
/* 336 */     nData.clear();
/*     */     
/* 338 */     nData.add(new MenuElement_HoverElement_Type_ImageFull(Images.nuclearReactorBig, 0, 0));
/* 339 */     nElements.add(new MenuElement_HoverElement(nData));
/* 340 */     nData.clear();
/*     */     
/* 342 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 343 */     nElements.add(new MenuElement_HoverElement(nData));
/* 344 */     nData.clear();
/*     */     
/* 346 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 347 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 348 */     nElements.add(new MenuElement_HoverElement(nData));
/* 349 */     nData.clear();
/*     */     
/* 351 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 352 */     nElements.add(new MenuElement_HoverElement(nData));
/* 353 */     nData.clear();
/*     */     
/* 355 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtomicBombCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 356 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getNuclearReactor_AtomicBombCost(Game.player.iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getNuclearReactor_AtomicBombCost(Game.player.iCivID) * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getNuclearReactor_AtomicBombCost(Game.player.iCivID) < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 357 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/* 358 */     nElements.add(new MenuElement_HoverElement(nData));
/* 359 */     nData.clear();
/*     */     
/* 361 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 362 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getNuclearReactor_ProductionEfficiency(Game.player.iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getNuclearReactor_ProductionEfficiency(Game.player.iCivID), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getNuclearReactor_ProductionEfficiency(Game.player.iCivID) > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 363 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 364 */     nElements.add(new MenuElement_HoverElement(nData));
/* 365 */     nData.clear();
/*     */     
/* 367 */     if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(Game.player.iCivID)) {
/* 368 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 369 */       nElements.add(new MenuElement_HoverElement(nData));
/* 370 */       nData.clear();
/*     */       
/* 372 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevel"), CFG.FONT_BOLD_SMALL));
/* 373 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/* 374 */       nElements.add(new MenuElement_HoverElement(nData));
/* 375 */       nData.clear();
/*     */     } else {
/*     */       
/* 378 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 379 */       nElements.add(new MenuElement_HoverElement(nData));
/* 380 */       nData.clear();
/*     */       
/* 382 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeNuclearReactor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 383 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nuke, CFG.PADDING, 0));
/* 384 */       nElements.add(new MenuElement_HoverElement(nData));
/* 385 */       nData.clear();
/*     */       
/* 387 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 388 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getNuclearReactor_Cost(Game.player.iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 389 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 390 */       nElements.add(new MenuElement_HoverElement(nData));
/* 391 */       nData.clear();
/*     */       
/* 393 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtomicBombCostPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 394 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.atomic.NUCLEAR_REACTOR_ATOMIC_BOMB_COST_PER_LEVEL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 395 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/* 396 */       nElements.add(new MenuElement_HoverElement(nData));
/* 397 */       nData.clear();
/*     */       
/* 399 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiencyPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 400 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.atomic.NUCLEAR_REACTOR_PRODUCTION_EFFICIENCY_PER_LVL, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 401 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 402 */       nElements.add(new MenuElement_HoverElement(nData));
/* 403 */       nData.clear();
/*     */     } 
/*     */     
/* 406 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static final void upgradeNuclearReactor() {
/* 410 */     if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(Game.player.iCivID)) {
/* 411 */       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), Images.nuke);
/*     */     }
/* 413 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getNuclearReactor_Cost(Game.player.iCivID)) {
/* 414 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getNuclearReactor_Cost(Game.player.iCivID), 100), Images.gold);
/*     */     } else {
/*     */       
/* 417 */       Game.getCiv(Game.player.iCivID).upgradeNuclearReactor();
/*     */       
/* 419 */       if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 420 */         Game.menuManager.rebuildInGame_Nukes();
/* 421 */         lTime = 0L;
/*     */       } 
/*     */       
/* 424 */       InGame_Info.iCivID = Game.player.iCivID;
/* 425 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 427 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("NuclearReactor"), Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID));
/* 428 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 430 */       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MenuElement_Hover getHoverBuildAtomicBomb() {
/* 438 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 439 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 441 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("BuildAnAtomicBomb"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     
/* 443 */     nElements.add(new MenuElement_HoverElement(nData));
/* 444 */     nData.clear();
/*     */     
/* 446 */     nData.add(new MenuElement_HoverElement_Type_ImageFull(Images.atomicBombBig, 0, 0));
/* 447 */     nElements.add(new MenuElement_HoverElement(nData));
/* 448 */     nData.clear();
/*     */     
/* 450 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 451 */     nElements.add(new MenuElement_HoverElement(nData));
/* 452 */     nData.clear();
/*     */     
/* 454 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AtomicBombs") + ": ", CFG.FONT_REGULAR));
/* 455 */     nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getNukes(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 456 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.nuke, CFG.PADDING, 0));
/* 457 */     nElements.add(new MenuElement_HoverElement(nData));
/* 458 */     nData.clear();
/*     */     
/* 460 */     if ((Game.getCiv(Game.player.iCivID)).iNukesSize > 0) {
/* 461 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 462 */       nElements.add(new MenuElement_HoverElement(nData));
/* 463 */       nData.clear();
/*     */       
/* 465 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtomicBombUnderConstruction") + ": ", CFG.FONT_REGULAR_SMALL));
/* 466 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 467 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 468 */       nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).investTime) * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 469 */       nElements.add(new MenuElement_HoverElement(nData));
/* 470 */       nData.clear();
/*     */       
/* 472 */       if ((Game.getCiv(Game.player.iCivID)).iNukesSize > 1) {
/* 473 */         int tDays = 0;
/*     */         
/* 475 */         for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).iNukesSize; i++) {
/* 476 */           tDays += ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(i)).daysLeft;
/*     */         }
/*     */         
/* 479 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 480 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getCiv(Game.player.iCivID)).iNukesSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */         
/* 482 */         nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 483 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 484 */         nElements.add(new MenuElement_HoverElement(nData));
/* 485 */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     
/* 489 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 490 */     nElements.add(new MenuElement_HoverElement(nData));
/* 491 */     nData.clear();
/*     */     
/* 493 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtomicBombCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 494 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getAtomicBombCost(Game.player.iCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 495 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/* 496 */     nElements.add(new MenuElement_HoverElement(nData));
/* 497 */     nData.clear();
/*     */     
/* 499 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 500 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", Game.getAtomicBombProductionTime(Game.player.iCivID)), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 501 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 502 */     nElements.add(new MenuElement_HoverElement(nData));
/* 503 */     nData.clear();
/*     */     
/* 505 */     if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() < GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE) {
/* 506 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 507 */       nElements.add(new MenuElement_HoverElement(nData));
/* 508 */       nData.clear();
/*     */       
/* 510 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ToConstructAnAtomicBombTheNuclearReactorMustReachAtLeastLevel", GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 511 */       nElements.add(new MenuElement_HoverElement(nData));
/* 512 */       nData.clear();
/*     */     } 
/*     */     
/* 515 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static final void buildAtomicBomb() {
/* 519 */     if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() < GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE) {
/* 520 */       Game.menuManager.addToastInsufficient("", Game.lang.get("ToConstructAnAtomicBombTheNuclearReactorMustReachAtLeastLevel", GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE), Images.nuke);
/*     */     }
/* 522 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getAtomicBombCost(Game.player.iCivID)) {
/* 523 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getAtomicBombCost(Game.player.iCivID), 100), Images.gold);
/*     */     } else {
/*     */       
/* 526 */       Game.getCiv(Game.player.iCivID).addNukeProduction();
/*     */       
/* 528 */       InGame_Info.iCivID = Game.player.iCivID;
/* 529 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 531 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AtomicBombUnderConstruction"), Game.lang.get("ProductionTime") + ": " + Game.lang.get("XDays", Game.getAtomicBombProductionTime(Game.player.iCivID)));
/* 532 */       InGame_Info.imgID = Images.infoAtomic;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\AtomicNukes\InGame_Nukes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
