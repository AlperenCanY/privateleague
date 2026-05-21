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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_UpgradeMilitaryAcademy
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  33 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_UpgradeMilitaryAcademy() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  39 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  43 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  44 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  46 */     int buttonY = CFG.PADDING;
/*  47 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  52 */     int statsY = buttonY;
/*     */     
/*  54 */     menuElements.add(new Button_MilitaryAcademy(paddingLeft, buttonY));
/*  55 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  56 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  58 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  59 */     int statW = menuWidth - buttonX - paddingLeft;
/*  60 */     int statH = (Button_MilitaryAcademy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  62 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH));
/*  63 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  65 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  66 */           .get("UnitsAttackPerLevel") + ": ", (
/*  67 */           (GameValues.militaryAcademy.MILITARY_ACADEMY_ATTACK_PER_LVL > 0) ? "+" : "") + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_ATTACK_PER_LVL, 100), Images.attack, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/*  70 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  72 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  73 */           .get("UnitsDefensePerLevel") + ": ", (
/*  74 */           (GameValues.militaryAcademy.MILITARY_ACADEMY_DEFENSE_PER_LVL > 0) ? "+" : "") + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_DEFENSE_PER_LVL, 100), Images.defense, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */ 
/*     */     
/*  78 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("RegimentsLimitPerLevel") + ": ", (
/*  79 */           (GameValues.militaryAcademy.MILITARY_ACADEMY_REGIMENTS_LIMIT_PER_LVL > 0) ? "+" : "") + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_REGIMENTS_LIMIT_PER_LVL, 1), Images.regimentsLimit, paddingLeft, buttonY, menuWidth - paddingLeft * 2, statH, 
/*  80 */           ImageManager.getImage(Images.gold).getWidth()));
/*  81 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  83 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  84 */           CFG.getPrecision2(Game.getMilitaryAcademy_Cost(Game.player.iCivID), 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, 
/*  85 */           ImageManager.getImage(Images.gold).getWidth()));
/*  86 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  91 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  94 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  97 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 100 */             InGame_RecruitArmy.upgradeMilitaryAcademy();
/*     */             
/* 102 */             if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 103 */               Game.menuManager.rebuildInGame_Government_SavePos();
/* 104 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */               
/* 106 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */             
/* 109 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 114 */             this.menuElementHover = InGame_RecruitArmy.getHoverMilitaryAcademy();
/*     */           }
/*     */         });
/*     */     
/* 118 */     menuElements.add(new ButtonGame("+", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2, buttonY, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void actionElement() {
/* 121 */             InGame_UpgradeMilitaryAcademy.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 126 */             this.menuElementHover = InGame_RecruitArmy.getHoverMilitaryAcademy();
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 131 */     buttonY = 0;
/*     */     
/* 133 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 134 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 135 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 139 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 141 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 143 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("UpgradeMilitaryAcademy"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 146 */             return InGame_UpgradeMilitaryAcademy.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 150 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 155 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 156 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 159 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 160 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 163 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 164 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 165 */     oSB.setColor(Color.WHITE);
/*     */     
/* 167 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 172 */     super.setVisible(visible);
/* 173 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 177 */     int upgradeCount = aoc.kingdoms.lukasz.jakowski.AA_KeyManager.CTRL_HOLD ? Math.max(1, Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID) - Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel()) : 1;
/*     */     for (int i = 0; i < upgradeCount; i++) {
/*     */       InGame_RecruitArmy.upgradeMilitaryAcademy();
/*     */     }
/*     */     
/* 179 */     if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/* 180 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     } else {
/*     */       
/* 183 */       Game.menuManager.rebuildInGame_UpgradeMilitaryAcademy();
/*     */     } 
/*     */     
/* 186 */     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 187 */       Game.menuManager.rebuildInGame_Government_SavePos();
/* 188 */       Game.menuManager.setVisibleInGame_Court(true);
/*     */       
/* 190 */       InGame_Court.lTime = 0L;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\menusInGame\Upgrade\InGame_UpgradeMilitaryAcademy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
