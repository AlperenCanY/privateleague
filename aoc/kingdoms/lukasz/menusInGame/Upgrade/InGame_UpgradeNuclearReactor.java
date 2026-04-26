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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_NuclearReactor;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.AtomicNukes.InGame_Nukes;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_UpgradeNuclearReactor
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  31 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_UpgradeNuclearReactor() {
/*  34 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  36 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  37 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  39 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  41 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  42 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  44 */     int buttonY = CFG.PADDING;
/*  45 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  47 */     int statsY = buttonY;
/*     */     
/*  49 */     menuElements.add(new Button_NuclearReactor(paddingLeft, buttonY));
/*  50 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  51 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  53 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  54 */     int statW = menuWidth - buttonX - paddingLeft;
/*  55 */     int statH = (Button_NuclearReactor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  57 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH));
/*  58 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  60 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  61 */           .get("AtomicBombCost") + ": ", "" + 
/*  62 */           CFG.getPrecision2(GameValues.atomic.NUCLEAR_REACTOR_ATOMIC_BOMB_COST_PER_LEVEL * 100.0F, 100) + "%", Images.nuke, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/*  65 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  67 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  68 */           .get("ProductionEfficiencyPerLevel") + ": ", "+" + 
/*  69 */           CFG.getPrecision2(GameValues.atomic.NUCLEAR_REACTOR_PRODUCTION_EFFICIENCY_PER_LVL, 100) + "%", Images.goods, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  74 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  75 */           CFG.getPrecision2(Game.getNuclearReactor_Cost(Game.player.iCivID), 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, 
/*  76 */           ImageManager.getImage(Images.gold).getWidth()));
/*  77 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/*  79 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  82 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  85 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  88 */             InGame_UpgradeNuclearReactor.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  93 */             this.menuElementHover = InGame_Nukes.getHoverNuclearReactor();
/*     */           }
/*     */         });
/*  96 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  99 */     buttonY = 0;
/*     */     
/* 101 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 102 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 103 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 107 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 109 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 111 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("UpgradeNuclearReactor"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 114 */             return InGame_UpgradeNuclearReactor.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 118 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 123 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 124 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 127 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 128 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 131 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 132 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 133 */     oSB.setColor(Color.WHITE);
/*     */     
/* 135 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 140 */     super.setVisible(visible);
/* 141 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 145 */     InGame_Nukes.upgradeNuclearReactor();
/*     */     
/* 147 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Upgrade\InGame_UpgradeNuclearReactor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */