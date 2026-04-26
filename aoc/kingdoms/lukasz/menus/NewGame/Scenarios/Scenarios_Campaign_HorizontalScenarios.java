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
/*     */ public class Scenarios_Campaign_HorizontalScenarios
/*     */   extends Menu
/*     */ {
/*  19 */   private int iXPos = 0;
/*  20 */   private int iYPos = 0;
/*  21 */   private int iWidth = 480;
/*  22 */   private int iHeight = 480;
/*     */   
/*     */   public Scenarios_Campaign_HorizontalScenarios() {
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
/*  35 */     this.iYPos = (int)(0.5F * (CFG.GAME_HEIGHT - this.iHeight));
/*     */     
/*  37 */     int buttonPadding = CFG.PADDING * 2;
/*  38 */     int buttonX = CFG.BUTTON_WIDTH;
/*  39 */     int buttonY = CFG.PADDING * 3;
/*     */     
/*  41 */     int activeX = 0;
/*     */     
/*  43 */     for (int i = Game.mapScenarios.SCENARIOS_SIZE - 1; i >= 0; i--) {
/*  44 */       if (((MapScenarios.Details)Game.mapScenarios.details.get(i)).Campaign) {
/*  45 */         menuElements.add(new Button_Preview(buttonX, buttonY, i));
/*     */         
/*  47 */         if (i == Game.scenarioID) {
/*  48 */           activeX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() / 2;
/*     */         }
/*     */         
/*  51 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + buttonPadding;
/*     */       } 
/*     */     } 
/*     */     
/*  55 */     if (buttonX < CFG.GAME_WIDTH) {
/*  56 */       activeX = 0;
/*  57 */       int tW = 0;
/*     */       int j;
/*  59 */       for (j = 0; j < menuElements.size(); j++) {
/*  60 */         tW += ((MenuElement)menuElements.get(j)).getWidth() + buttonPadding;
/*     */       }
/*     */       
/*  63 */       tW -= buttonPadding;
/*     */       
/*  65 */       buttonX = (CFG.GAME_WIDTH - tW) / 2;
/*     */       
/*  67 */       for (j = 0; j < menuElements.size(); j++) {
/*  68 */         ((MenuElement)menuElements.get(j)).setPosX(buttonX);
/*     */         
/*  70 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + buttonPadding;
/*     */       } 
/*     */     } 
/*     */     
/*  74 */     initMenu(null, 0, CFG.GAME_HEIGHT / 2 - (Button_Preview.getButtonHeight() + buttonY * 2) / 2, CFG.GAME_WIDTH, Button_Preview.getButtonHeight() + buttonY * 2, menuElements, true);
/*     */     
/*  76 */     this.drawScrollPositionAlways = false;
/*     */     
/*  78 */     if (activeX != 0) {
/*  79 */       setMenuPosX(-activeX + CFG.GAME_WIDTH / 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  85 */     Renderer.drawBoxCorner(oSB, iTranslateX + this.iXPos, iTranslateY + this.iYPos, this.iWidth, this.iHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     oSB.setColor(Color.WHITE);
/*     */     
/*  92 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/*  98 */     super.onHovered();
/*     */     
/* 100 */     Game.menuManager.setOrderOfMenu_Scenarios();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\Scenarios\Scenarios_Campaign_HorizontalScenarios.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */