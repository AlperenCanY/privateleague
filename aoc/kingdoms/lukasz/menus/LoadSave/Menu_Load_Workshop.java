/*     */ package aoc.kingdoms.lukasz.menus.LoadSave;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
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
/*     */ public class Menu_Load_Workshop
/*     */   extends Menu
/*     */ {
/*  24 */   public int iStepID = 0;
/*  25 */   public int iNumOfSteps = 3600;
/*     */   
/*  27 */   public static View goToMenu = View.WORKSHOP;
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean uploaded = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public String loadingName;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Menu_Load_Workshop() {
/*  41 */     this.loadingName = "";
/*     */     this.iStepID = 0;
/*     */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     setLoadText(Game.lang.get("Progress") + " #0");
/*     */   } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  47 */     loadAction();
/*  48 */     if (InitGame.background != null) {
/*  49 */       oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  50 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  52 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.iStepID / this.iNumOfSteps * 0.25F));
/*  53 */       InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/*  56 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + this.iStepID / this.iNumOfSteps * 0.05F));
/*     */       
/*  58 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  60 */       InitGame.background.getTexture().bind(1);
/*  61 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  63 */       Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/*  65 */       oSB.flush();
/*  66 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  68 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  71 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  72 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  73 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  74 */     oSB.setColor(Color.WHITE);
/*     */     
/*  76 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  78 */     Renderer.drawLoading(oSB, iTranslateX, iTranslateY, (this.iStepID % 3600) / this.iNumOfSteps);
/*     */     
/*  80 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.loadingName, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */   }
/*     */   
/*     */   public void setLoadText(String sText) {
/*  84 */     this.loadingName = sText;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadAction() {
/*     */     try {
/*  91 */       setLoadText(Game.lang.get("Progress") + " #" + this.iStepID);
/*     */       
/*  93 */       if (uploaded) {
/*  94 */         Game.menuManager.setViewIDWithoutAnimation(goToMenu);
/*     */       }
/*  96 */     } catch (Exception ex) {
/*  97 */       CFG.LOG(Game.lang.get("Workshop") + ": " + this.iStepID);
/*  98 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 101 */     this.iStepID++;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\LoadSave\Menu_Load_Workshop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */