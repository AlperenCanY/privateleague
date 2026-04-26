/*     */ package aoc.kingdoms.lukasz.menus.NewGame.Scenarios;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_PreviewSmall;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class Scenarios_Campaign_Buttons
/*     */   extends Menu
/*     */ {
/*     */   public Scenarios_Campaign_Buttons() {
/*  40 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  42 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  43 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  45 */     int menuWidth = ImageManager.getImage(Images.title600).getWidth();
/*     */     
/*  47 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  48 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  50 */     int buttonYPadding = CFG.PADDING;
/*     */     
/*  52 */     int buttonY = buttonYPadding * 2;
/*  53 */     int buttonX = paddingLeft;
/*     */     
/*  55 */     int buttonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     int i, j;
/*  57 */     for (i = Game.mapScenarios.SCENARIOS_SIZE - 1, j = 0; i >= 0; i--) {
/*  58 */       if (((MapScenarios.Details)Game.mapScenarios.details.get(i)).Campaign) {
/*     */ 
/*     */ 
/*     */         
/*  62 */         String sYear = "" + Game.gameAges.getYear(((MapScenarios.Details)Game.mapScenarios.details.get(i)).Year);
/*     */         
/*  64 */         menuElements.add(new Button_PreviewSmall(Game.lang
/*  65 */               .get(((MapScenarios.Details)Game.mapScenarios.details.get(i)).Name), sYear, 
/*     */               
/*  67 */               (j % 2 == 0) ? paddingLeft : (paddingLeft + CFG.PADDING + buttonW), buttonY, buttonW, CFG.BUTTON_HEIGHT4, i));
/*     */         
/*  69 */         if (j % 2 == 1) {
/*  70 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         }
/*     */         
/*  73 */         j++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  79 */     buttonY = 0;
/*     */     int iSize;
/*  81 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  82 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/*  83 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/*  87 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - CFG.GAME_HEIGHT / 8 - CFG.PADDING * 2);
/*     */     
/*  89 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/*  91 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Scenarios"), false, false, Images.title600), CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 8, menuWidth, tMenuHeight, menuElements, true, false);
/*     */     
/*  93 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  98 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/*  99 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 100 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 102 */     oSB.setColor(Color.WHITE);
/*     */     
/* 104 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\Scenarios\Scenarios_Campaign_Buttons.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */