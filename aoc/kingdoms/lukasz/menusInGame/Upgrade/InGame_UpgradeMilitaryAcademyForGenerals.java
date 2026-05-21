/*     */ package aoc.kingdoms.lukasz.menusInGame.Upgrade;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_MilitaryAcademy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_MilitaryAcademyForGenerals;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_UpgradeMilitaryAcademyForGenerals
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  34 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_UpgradeMilitaryAcademyForGenerals() {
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
/*     */ 
/*     */ 
/*     */     
/*  53 */     int statsY = buttonY;
/*     */     
/*  55 */     menuElements.add(new Button_MilitaryAcademyForGenerals(paddingLeft, buttonY));
/*  56 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  57 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  59 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  60 */     int statW = menuWidth - buttonX - paddingLeft - CFG.PADDING;
/*  61 */     int statH = (Button_MilitaryAcademy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  63 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH));
/*  64 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  66 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  67 */           .get("GeneralsAttackPerLevel") + ": ", "+" + 
/*  68 */           CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_ATTACK_PER_LVL, 100), Images.attack, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/*  71 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  73 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  74 */           .get("GeneralsDefensePerLevel") + ": ", "+" + 
/*  75 */           CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_FOR_GENERALS_DEFENSE_PER_LVL, 100), Images.defense, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  81 */           CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_Cost(Game.player.iCivID), 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, 
/*  82 */           ImageManager.getImage(Images.gold).getWidth()));
/*  83 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  91 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  94 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  97 */             InGame_UpgradeMilitaryAcademyForGenerals.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 102 */             this.menuElementHover = InGame_Generals.getHoverMilitaryAcademyForGenerals();
/*     */           }
/*     */         });
/*     */     
/* 106 */     menuElements.add(new ButtonGame("+", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2, buttonY, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void actionElement() {
/* 109 */             InGame_Generals.upgradeMilitaryAcademyForGenerals();
/*     */ 
/*     */             
/* 112 */             if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID)) {
/* 113 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/*     */               
/* 116 */               Game.menuManager.rebuildInGame_UpgradeMilitaryAcademyForGenerals();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 122 */             this.menuElementHover = InGame_Generals.getHoverMilitaryAcademyForGenerals();
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 127 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 130 */     buttonY = 0;
/*     */     
/* 132 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 133 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 134 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 138 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 140 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 142 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("UpgradeMilitaryAcademyForGenerals"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 145 */             return InGame_UpgradeMilitaryAcademyForGenerals.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 149 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 154 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 155 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 158 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 159 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 162 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 163 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 164 */     oSB.setColor(Color.WHITE);
/*     */     
/* 166 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 171 */     super.setVisible(visible);
/* 172 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 176 */     int upgradeCount = aoc.kingdoms.lukasz.jakowski.AA_KeyManager.CTRL_HOLD ? Math.max(1, Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID) - Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel()) : 1;
/*     */     for (int i = 0; i < upgradeCount; i++) {
/*     */       InGame_Generals.upgradeMilitaryAcademyForGenerals();
/*     */     }
/*     */     
/* 178 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     
/* 180 */     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 181 */       Game.menuManager.rebuildInGame_Government_SavePos();
/* 182 */       Game.menuManager.setVisibleInGame_Court(true);
/*     */       
/* 184 */       InGame_Court.lTime = 0L;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\menusInGame\Upgrade\InGame_UpgradeMilitaryAcademyForGenerals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
