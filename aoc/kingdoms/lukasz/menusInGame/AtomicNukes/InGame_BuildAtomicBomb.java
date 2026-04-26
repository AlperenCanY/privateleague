/*     */ package aoc.kingdoms.lukasz.menusInGame.AtomicNukes;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_AtomicBomb;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_NuclearReactor;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BuildAtomicBomb
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  31 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_BuildAtomicBomb() {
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
/*  49 */     menuElements.add(new Button_AtomicBomb(paddingLeft, buttonY));
/*  50 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  51 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  53 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  54 */     int statW = menuWidth - buttonX - paddingLeft;
/*  55 */     int statH = (Button_NuclearReactor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  57 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("AtomicBombs") + ": " + Game.getCiv(Game.player.iCivID).getNukes(), buttonX, statsY, statW, statH)
/*     */         {
/*     */           public void actionElement() {
/*  60 */             if (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= Game.getNuclearReactor_MaxLvl(Game.player.iCivID)) {
/*  61 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(Game.player.iCivID), Images.nuke);
/*     */             
/*     */             }
/*  64 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 5) {
/*  65 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/*  67 */               Game.menuManager.rebuildInGame_UpgradeNuclearReactor();
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  74 */             this.menuElementHover = InGame_Nukes.getHoverBuildAtomicBomb();
/*     */           }
/*     */         });
/*  77 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  79 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  80 */           .get("Cost") + ": ", 
/*  81 */           CFG.getPrecision2(Game.getAtomicBombCost(Game.player.iCivID), 100), Images.gold, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/*  86 */             return Colors.HOVER_RIGHT;
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/*  91 */             if (this.iCurrent != (int)Game.getAtomicBombCost(Game.player.iCivID)) {
/*  92 */               this.iCurrent = (int)Game.getAtomicBombCost(Game.player.iCivID);
/*     */               
/*  94 */               this.sText2 = CFG.getPrecision2(Game.getAtomicBombCost(Game.player.iCivID), 100);
/*  95 */               Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), this.sText2);
/*  96 */               this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*     */             } 
/*     */             
/*  99 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 102 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 104 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 105 */           .get("ProductionTime") + ": ", "" + Game.lang
/* 106 */           .get("XDays", Game.getAtomicBombProductionTime(Game.player.iCivID)), Images.time, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 111 */             return Colors.HOVER_RIGHT;
/*     */           }
/*     */         });
/* 114 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 116 */     buttonX = paddingLeft;
/*     */ 
/*     */     
/* 119 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 122 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 125 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE))
/*     */         {
/*     */           public void actionElement() {
/* 128 */             InGame_BuildAtomicBomb.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 133 */             this.menuElementHover = InGame_Nukes.getHoverBuildAtomicBomb();
/*     */           }
/*     */         });
/*     */     
/* 137 */     menuElements.add(new ButtonGame("+", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2, buttonY, CFG.BUTTON_HEIGHT2, (Game.getCiv(Game.player.iCivID).getNuclearReactorLevel() >= GameValues.atomic.NUCLEAR_REACTOR_LVL_TO_CONSTRUCT_NUKE))
/*     */         {
/*     */           public void actionElement() {
/* 140 */             InGame_Nukes.buildAtomicBomb();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 145 */             this.menuElementHover = InGame_Nukes.getHoverBuildAtomicBomb();
/*     */           }
/*     */         });
/* 148 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 150 */     buttonY = 0;
/*     */     
/* 152 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 153 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 154 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 158 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 160 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 162 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("BuildAnAtomicBomb"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 165 */             return InGame_BuildAtomicBomb.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 169 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 174 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 175 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 178 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 179 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 182 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 183 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 184 */     oSB.setColor(Color.WHITE);
/*     */     
/* 186 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 191 */     super.setVisible(visible);
/* 192 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 196 */     InGame_Nukes.buildAtomicBomb();
/*     */     
/* 198 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\AtomicNukes\InGame_BuildAtomicBomb.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */