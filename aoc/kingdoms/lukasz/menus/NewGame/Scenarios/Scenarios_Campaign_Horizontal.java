/*     */ package aoc.kingdoms.lukasz.menus.NewGame.Scenarios;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2_CivName_Random;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonPlay;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Scenarios_Campaign_Horizontal
/*     */   extends Menu
/*     */ {
/*  36 */   private int iXPos = 0;
/*  37 */   private int iYPos = 0;
/*  38 */   private int iWidth = 480;
/*  39 */   private int iHeight = 480;
/*     */   
/*     */   public Scenarios_Campaign_Horizontal() {
/*  42 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  44 */     int paddingTopBot = CFG.PADDING * 2 + CFG.PADDING / 2;
/*     */     
/*  46 */     this.iXPos = CFG.GAME_WIDTH / 10;
/*  47 */     this.iWidth = Math.max(CFG.LEFT_MENU_WIDTH, Math.min(this.iWidth, CFG.GAME_WIDTH / 4));
/*  48 */     this.iHeight = paddingTopBot * 3 + paddingTopBot / 2 + (CFG.BUTTON_HEIGHT + CFG.PADDING * 2) * 6;
/*     */     
/*  50 */     this.iYPos = (int)(0.5F * (CFG.GAME_HEIGHT - this.iHeight - ImageManager.getImage(Images.mainTitle).getHeight()));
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
/*  67 */     menuElements.add(new ButtonPlay("", 1, -1, 0, CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), true)
/*     */         {
/*     */           public void actionElement() {
/*  70 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  75 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */         });
/*     */ 
/*     */     
/*  80 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  81 */           .get("Scenarios"), "", Images.outliner, CFG.PADDING, CFG.GAME_HEIGHT - 
/*     */ 
/*     */           
/*  84 */           ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.buttonPlay).getWidth() * 3 / 4, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.time).getWidth())
/*     */         {
/*     */           public void actionElement()
/*     */           {
/*  88 */             Scenarios.SCENARIOS_DEFAULT_MODE = !Scenarios.SCENARIOS_DEFAULT_MODE;
/*  89 */             Game.menuManager.setViewIDWithoutAnimation(View.SCENARIOS_CAMPAIGN);
/*     */           }
/*     */         });
/*  92 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  93 */           .get("NewGame"), "", Images.outliner, CFG.PADDING, CFG.GAME_HEIGHT - 
/*     */ 
/*     */           
/*  96 */           ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT3 - CFG.PADDING - CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.buttonPlay).getWidth() * 3 / 4, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.time).getWidth())
/*     */         {
/*     */           public void actionElement()
/*     */           {
/* 100 */             Game.menuManager.setViewID(View.SCENARIOS);
/* 101 */             Game.menuManager.setOrderOfMenu_Scenarios();
/*     */           }
/*     */         });
/*     */     
/* 105 */     menuElements.add(new ButtonFlag2_CivName_Random(CFG.PADDING, CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 4 - CFG.BUTTON_HEIGHT3 * 2 - ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 108 */             MapScenarios.loadRandomScenario();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 113 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 114 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 116 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RandomScenario"), Colors.HOVER_GOLD));
/* 117 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.dice, CFG.PADDING, 0));
/* 118 */             nElements.add(new MenuElement_HoverElement(nData));
/* 119 */             nData.clear();
/*     */             
/* 121 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 126 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 131 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F));
/* 132 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 133 */     oSB.setColor(Color.WHITE);
/*     */     
/* 135 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 137 */     InitGame.background.getTexture().bind(1);
/* 138 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 140 */     Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 142 */     oSB.flush();
/* 143 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 145 */     oSB.setColor(MainMenu.sparksColors);
/* 146 */     MenuManager.sparksAnimation.draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight + iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight);
/* 147 */     MenuManager.sparksAnimationHover.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight, false, true);
/* 148 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     oSB.setColor(Color.WHITE);
/*     */     
/* 159 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 164 */     super.onHovered();
/*     */     
/* 166 */     Game.menuManager.setOrderOfMenu_Scenarios();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\Scenarios\Scenarios_Campaign_Horizontal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */