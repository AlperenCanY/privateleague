/*     */ package aoc.kingdoms.lukasz.menusInGame.Upgrade;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_UpgradeCapital
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  34 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_UpgradeCapital() {
/*  37 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  39 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  40 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  42 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  44 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  45 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  47 */     int buttonY = CFG.PADDING;
/*  48 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  50 */     int statsY = buttonY;
/*     */     
/*  52 */     menuElements.add(new Button_Capital(paddingLeft, buttonY));
/*  53 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  54 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  56 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  57 */     int statW = menuWidth - buttonX - paddingLeft;
/*  58 */     int statH = (Button_Capital.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  60 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH));
/*  61 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  63 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  64 */           .get("MonthlyIncomePerLevel") + ": ", "+" + 
/*  65 */           CFG.getPrecision2(GameValues.capital.CAPITAL_INCOME_PER_LVL, 100), Images.gold, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/*  68 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  70 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  71 */           .get("MaximumResearch") + ": ", "+" + 
/*  72 */           CFG.getPrecision2(GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/*  75 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  77 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  78 */           .get("ProvincesMaintenance") + ": ", "" + 
/*  79 */           CFG.getPrecision2(GameValues.capital.CAPITAL_PROVINCES_MAINTENANCE_COST_PER_LVL * 100.0F, 100) + "%", Images.provinces, paddingLeft, statsY, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */ 
/*     */ 
/*     */     
/*  83 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  85 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  86 */           CFG.getPrecision2(Game.getCapital_Cost(Game.player.iCivID), 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, 
/*  87 */           ImageManager.getImage(Images.gold).getWidth()));
/*  88 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */     
/*  92 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  95 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  98 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 101 */             InGame_UpgradeCapital.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 106 */             this.menuElementHover = InGame_Court_Government.getHoverCapitalCity();
/*     */           }
/*     */         });
/*     */     
/* 110 */     menuElements.add(new ButtonGame("+", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2, buttonY, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void actionElement() {
/* 113 */             InGame_Court_Government.upgradeCapital();
/*     */             
/* 115 */             if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 116 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/*     */               
/* 119 */               Game.menuManager.rebuildInGame_UpgradeCapital();
/*     */             } 
/*     */             
/* 122 */             if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 123 */               Game.menuManager.rebuildInGame_Government_SavePos();
/* 124 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */               
/* 126 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 132 */             this.menuElementHover = InGame_Court_Government.getHoverCapitalCity();
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 139 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 142 */     buttonY = 0;
/*     */     
/* 144 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 145 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 146 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 150 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 152 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 154 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("UpgradeCapitalCity"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 157 */             return InGame_UpgradeCapital.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 161 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 166 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 167 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 170 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 171 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 174 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 175 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 176 */     oSB.setColor(Color.WHITE);
/*     */     
/* 178 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 183 */     super.setVisible(visible);
/* 184 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 188 */     int upgradeCount = aoc.kingdoms.lukasz.jakowski.AA_KeyManager.CTRL_HOLD ? Math.max(1, Game.getCapital_MaxLvl(Game.player.iCivID) - Game.getCiv(Game.player.iCivID).getCapitalLevel()) : 1;
/*     */     for (int i = 0; i < upgradeCount; i++) {
/*     */       InGame_Court_Government.upgradeCapital();
/*     */     }
/*     */     
/* 190 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 192 */     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 193 */       Game.menuManager.rebuildInGame_Government_SavePos();
/* 194 */       Game.menuManager.setVisibleInGame_Court(true);
/*     */       
/* 196 */       InGame_Court.lTime = 0L;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\menusInGame\Upgrade\InGame_UpgradeCapital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
