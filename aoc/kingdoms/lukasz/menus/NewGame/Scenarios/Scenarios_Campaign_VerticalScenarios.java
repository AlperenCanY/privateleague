/*     */ package aoc.kingdoms.lukasz.menus.NewGame.Scenarios;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Preview;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class Scenarios_Campaign_VerticalScenarios
/*     */   extends Menu
/*     */ {
/*  20 */   private int iXPos = 0;
/*  21 */   private int iYPos = 0;
/*  22 */   private int iWidth = 480;
/*  23 */   private int iHeight = 480;
/*     */   
/*     */   public Scenarios_Campaign_VerticalScenarios() {
/*  26 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  28 */     int paddingTopBot = CFG.PADDING * 2 + CFG.PADDING / 2;
/*     */     
/*  30 */     int buttonPaddingY = CFG.PADDING * 4;
/*     */ 
/*     */     
/*  33 */     this.iYPos = -CFG.BUTTON_HEIGHT;
/*  34 */     this.iWidth = Game.mapBG.scenarioOver.getWidth() + paddingTopBot * 2;
/*  35 */     this.iHeight = CFG.GAME_HEIGHT + CFG.BUTTON_HEIGHT * 2;
/*     */     
/*  37 */     this.iXPos = CFG.GAME_WIDTH / 2 - this.iWidth / 2;
/*     */     
/*  39 */     this.iYPos = (int)(0.5F * (CFG.GAME_HEIGHT - this.iHeight));
/*     */     
/*  41 */     int buttonPadding = CFG.PADDING * 2;
/*  42 */     int buttonX = paddingTopBot;
/*  43 */     int buttonY = CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  45 */     int activeX = 0;
/*     */     
/*  47 */     for (int i = Game.mapScenarios.SCENARIOS_SIZE - 1; i >= 0; i--) {
/*  48 */       if (((MapScenarios.Details)Game.mapScenarios.details.get(i)).Campaign) {
/*  49 */         menuElements.add(new Button_Preview(buttonX, buttonY, i));
/*     */         
/*  51 */         if (i == Game.scenarioID) {
/*  52 */           activeX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() / 2;
/*     */         }
/*     */         
/*  55 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonPadding;
/*     */       } 
/*     */     } 
/*     */     
/*  59 */     if (buttonY < CFG.GAME_HEIGHT) {
/*  60 */       activeX = 0;
/*  61 */       int tW = 0;
/*     */       int j;
/*  63 */       for (j = 0; j < menuElements.size(); j++) {
/*  64 */         tW += ((MenuElement)menuElements.get(j)).getHeight() + buttonPadding;
/*     */       }
/*     */       
/*  67 */       tW -= buttonPadding;
/*     */       
/*  69 */       buttonY = (CFG.GAME_HEIGHT - tW) / 2;
/*     */       
/*  71 */       for (j = 0; j < menuElements.size(); j++) {
/*  72 */         ((MenuElement)menuElements.get(j)).setPosY(buttonY);
/*     */         
/*  74 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonPadding;
/*     */       } 
/*     */     } 
/*     */     
/*  78 */     menuElements.add(new Empty(0, 0, this.iWidth - 1, buttonY + CFG.BUTTON_HEIGHT));
/*     */     
/*  80 */     initMenu(null, this.iXPos, 0, this.iWidth, CFG.GAME_HEIGHT, menuElements, true);
/*     */     
/*  82 */     this.drawScrollPositionAlways2 = false;
/*     */     
/*  84 */     if (activeX != 0) {
/*  85 */       setMenuPosY(-activeX + CFG.GAME_HEIGHT / 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  91 */     Renderer.drawBoxCorner(oSB, iTranslateX + this.iXPos, iTranslateY + this.iYPos, this.iWidth, this.iHeight);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  96 */     oSB.setColor(Color.WHITE);
/*     */     
/*  98 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 104 */     super.onHovered();
/*     */     
/* 106 */     Game.menuManager.setOrderOfMenu_Scenarios();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\Scenarios\Scenarios_Campaign_VerticalScenarios.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */