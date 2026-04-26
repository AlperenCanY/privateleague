/*     */ package aoc.kingdoms.lukasz.menus.NewGame.Scenarios;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Preview;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenariosList_NewGame
/*     */   extends Menu
/*     */ {
/*  19 */   private int iXPos = 0;
/*  20 */   public static int iYPos = 0;
/*  21 */   private int iWidth = 480;
/*  22 */   private int iHeight = 480;
/*     */   
/*     */   public ScenariosList_NewGame() {
/*  25 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  27 */     int paddingTopBot = CFG.PADDING * 2 + CFG.PADDING / 2;
/*     */     
/*  29 */     int buttonPaddingY = CFG.PADDING * 4;
/*     */     
/*  31 */     this.iXPos = -CFG.BUTTON_WIDTH;
/*  32 */     this.iWidth = CFG.GAME_WIDTH + CFG.BUTTON_WIDTH * 2;
/*  33 */     this.iHeight = Game.mapBG.scenarioOver.getHeight() + buttonPaddingY * 2;
/*     */     
/*  35 */     iYPos = (int)(0.5F * (CFG.GAME_HEIGHT - this.iHeight));
/*     */     
/*  37 */     int buttonPadding = CFG.PADDING * 2;
/*  38 */     int buttonX = CFG.BUTTON_WIDTH;
/*  39 */     int buttonY = CFG.PADDING * 3;
/*     */     
/*  41 */     int activeX = 0;
/*     */     
/*  43 */     for (int i = Game.mapScenarios.SCENARIOS_SIZE - 1; i >= 0; i--) {
/*  44 */       if (!((MapScenarios.Details)Game.mapScenarios.details.get(i)).Campaign) {
/*  45 */         menuElements.add(new Button_Preview(buttonX, buttonY, i)
/*     */             {
/*     */               public void setIsHovered(boolean isHovered) {
/*  48 */                 if (isHovered) {
/*  49 */                   Scenarios.activeDescID = getCurrent();
/*     */                 } else {
/*     */                   
/*  52 */                   Scenarios.activeDescID = Game.scenarioID;
/*     */                 } 
/*     */                 
/*  55 */                 super.setIsHovered(isHovered);
/*     */               }
/*     */             });
/*     */         
/*  59 */         if (i == Game.scenarioID) {
/*  60 */           activeX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() / 2;
/*     */         }
/*     */         
/*  63 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + buttonPadding;
/*     */       } 
/*     */     } 
/*     */     
/*  67 */     if (buttonX < CFG.GAME_WIDTH) {
/*  68 */       activeX = 0;
/*  69 */       int tW = 0;
/*     */       int j;
/*  71 */       for (j = 0; j < menuElements.size(); j++) {
/*  72 */         tW += ((MenuElement)menuElements.get(j)).getWidth() + buttonPadding;
/*     */       }
/*     */       
/*  75 */       tW -= buttonPadding;
/*     */       
/*  77 */       buttonX = (CFG.GAME_WIDTH - tW) / 2;
/*     */       
/*  79 */       for (j = 0; j < menuElements.size(); j++) {
/*  80 */         ((MenuElement)menuElements.get(j)).setPosX(buttonX);
/*     */         
/*  82 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + buttonPadding;
/*     */       } 
/*     */     } 
/*     */     
/*  86 */     initMenu(null, 0, CFG.GAME_HEIGHT / 2 - (Button_Preview.getButtonHeight() + buttonY * 2) / 2, CFG.GAME_WIDTH, Button_Preview.getButtonHeight() + buttonY * 2, menuElements, true);
/*     */     
/*  88 */     this.drawScrollPositionAlways = false;
/*     */     
/*  90 */     if (activeX != 0) {
/*  91 */       setMenuPosX(-activeX + CFG.GAME_WIDTH / 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  97 */     Renderer.drawBoxCorner(oSB, iTranslateX + this.iXPos, iTranslateY + iYPos, this.iWidth, this.iHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     oSB.setColor(Color.WHITE);
/*     */     
/* 104 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 110 */     super.onHovered();
/*     */     
/* 112 */     Game.menuManager.setOrderOfMenu_Scenarios();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\Scenarios\ScenariosList_NewGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */