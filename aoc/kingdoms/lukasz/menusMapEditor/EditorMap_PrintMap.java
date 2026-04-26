/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.PixmapIO;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
/*     */ import com.badlogic.gdx.utils.ScreenUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMap_PrintMap
/*     */   extends Menu
/*     */ {
/*  27 */   public int iMapPosX = 0;
/*  28 */   public int iMapPosY = 0;
/*     */   
/*  30 */   public int id = 0;
/*     */   
/*     */   public Pixmap pixBIG;
/*     */   
/*     */   public static float scale;
/*     */   
/*     */   public boolean error = false;
/*     */   
/*  38 */   public static View goBack = View.EDITOR_MAPS_EDIT;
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
/*     */   public int prepare;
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
/*     */   public EditorMap_PrintMap() {
/*  68 */     this.prepare = 0; List<MenuElement> menuElements = new ArrayList<>(); menuElements.add(new Empty(1, 1, 1, 1)); this.iMapPosX = 0; this.iMapPosY = 0; initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true); try {
/*     */       this.pixBIG = new Pixmap((int)(Game.mapBG.getWidth() / scale), (int)(Game.mapBG.getHeight() / scale), Pixmap.Format.RGBA8888);
/*     */     } catch (Exception ex) {
/*     */       this.error = true; CFG.exceptionStack(ex); Game.menuManager.addToast_Error("MAP SIZE TOO BIG");
/*  72 */     }  Game.mapScale.setCurrentScale(1.0F / scale); Game.mapCoords.setNewPosX(this.iMapPosX); Game.mapCoords.setNewPosY(this.iMapPosY); } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) { if (this.prepare++ >= 13)
/*     */     {
/*     */       
/*  75 */       if (this.error) {
/*  76 */         Game.menuManager.setViewIDWithoutAnimation(goBack);
/*     */       } else {
/*     */         
/*  79 */         saveScenarioMinimapPreviewTexture(oSB);
/*     */         
/*  81 */         this.iMapPosX = (int)(this.iMapPosX - CFG.GAME_WIDTH * scale);
/*     */         
/*  83 */         if (-this.iMapPosX >= Game.mapBG.getWidth()) {
/*  84 */           this.iMapPosX = 0;
/*  85 */           this.iMapPosY = (int)(this.iMapPosY - CFG.GAME_HEIGHT * scale);
/*     */           
/*  87 */           if (-this.iMapPosY >= Game.mapBG.getHeight()) {
/*     */             try {
/*  89 */               Image tempIMG = new Image(new Texture(this.pixBIG));
/*     */               
/*  91 */               PixmapIO.writePNG(FileManager.getSaveType("PRINTED_MAP/out" + (1000 + Game.oR.nextInt(1000)) + ".png"), tempIMG.getTexture().getTextureData().consumePixmap());
/*     */               
/*  93 */               tempIMG.dispose();
/*  94 */               tempIMG = null;
/*     */               
/*  96 */               this.pixBIG.dispose();
/*  97 */               this.pixBIG = null;
/*  98 */             } catch (Exception ex) {
/*  99 */               CFG.exceptionStack(ex);
/* 100 */               Game.menuManager.addToast_Error("ERROR");
/*     */             } 
/*     */             
/* 103 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/* 104 */             Game.menuManager.setViewIDWithoutAnimation(goBack);
/*     */           } 
/*     */         } 
/*     */         
/* 108 */         Game.mapCoords.setNewPosX(this.iMapPosX);
/* 109 */         Game.mapCoords.setNewPosY(this.iMapPosY);
/*     */       } 
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void saveScenarioMinimapPreviewTexture(SpriteBatch oSB) {
/*     */     try {
/* 118 */       oSB.flush();
/* 119 */       ScissorStack.popScissors();
/* 120 */     } catch (IllegalStateException illegalStateException) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 125 */     drawPixmapBIG(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - CFG.GAME_HEIGHT, CFG.GAME_WIDTH, CFG.GAME_HEIGHT));
/*     */   }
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
/*     */   public static Pixmap flipPixmap(Pixmap src) {
/* 142 */     int width = src.getWidth();
/* 143 */     int height = src.getHeight();
/* 144 */     Pixmap flipped = new Pixmap(width, height, src.getFormat());
/*     */     
/* 146 */     for (int x = 0; x < width; x++) {
/* 147 */       for (int y = 0; y < height; y++) {
/* 148 */         flipped.drawPixel(x, y, src.getPixel(x, height - y - 1));
/*     */       }
/*     */     } 
/*     */     
/* 152 */     return flipped;
/*     */   }
/*     */   
/*     */   public void drawPixmapBIG(Pixmap src) {
/* 156 */     int width = src.getWidth();
/* 157 */     int height = src.getHeight();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 162 */       for (int x = 0; x < width && x + Math.abs(this.iMapPosX / scale) < Game.mapBG.getWidth() / scale; x++) {
/* 163 */         for (int y = 0; y < height && y + Math.abs(this.iMapPosY / scale) < Game.mapBG.getHeight() / scale; y++) {
/* 164 */           Color tempColor = new Color(src.getPixel(x, height - y - 1));
/* 165 */           tempColor = new Color(1.0F, tempColor.b, tempColor.g, tempColor.r);
/*     */           
/* 167 */           this.pixBIG.drawPixel(x + (int)Math.abs(this.iMapPosX / scale), y + (int)Math.abs(this.iMapPosY / scale), tempColor.toIntBits());
/*     */         } 
/*     */       } 
/* 170 */     } catch (Exception ex) {
/* 171 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_PrintMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */