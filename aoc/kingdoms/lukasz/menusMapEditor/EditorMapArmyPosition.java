/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMapArmyPosition
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapArmyPosition() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  32 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  37 */             SaveManager.saveProvinceDetails();
/*  38 */             Renderer.drawArmyInProvince = true;
/*  39 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  40 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */         });
/*     */     
/*  44 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  47 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  52 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*     */     
/*  56 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  61 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*     */     
/*  63 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/*  64 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/*  68 */     String sText = "SHIFT ARMY: " + Game.iActiveProvince;
/*     */     
/*  70 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/*  72 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*  73 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 3, iTranslateY + CFG.PADDING * 3, (int)Renderer.glyphLayout.width + CFG.PADDING * 2, (int)Renderer.glyphLayout.height + CFG.PADDING * 2);
/*  74 */     oSB.setColor(Color.WHITE);
/*  75 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean keyUp(int keycode) {
/*  81 */     if (Game.iActiveProvince >= 0) {
/*  82 */       if (keycode == 21) {
/*  83 */         Game.getProvince(Game.iActiveProvince).setShiftX(Game.getProvince(Game.iActiveProvince).getShiftX() - 1);
/*  84 */         return true;
/*     */       } 
/*  86 */       if (keycode == 22) {
/*  87 */         Game.getProvince(Game.iActiveProvince).setShiftX(Game.getProvince(Game.iActiveProvince).getShiftX() + 1);
/*  88 */         return true;
/*     */       } 
/*  90 */       if (keycode == 19) {
/*  91 */         Game.getProvince(Game.iActiveProvince).setShiftY(Game.getProvince(Game.iActiveProvince).getShiftY() - 1);
/*  92 */         return true;
/*     */       } 
/*  94 */       if (keycode == 20) {
/*  95 */         Game.getProvince(Game.iActiveProvince).setShiftY(Game.getProvince(Game.iActiveProvince).getShiftY() + 1);
/*  96 */         return true;
/*     */       } 
/*     */       
/*  99 */       if (AA_KeyManager.CTRL_HOLD) {
/* 100 */         if (keycode == 29) {
/* 101 */           Game.getProvince(Game.iActiveProvince).setShiftX(Game.getProvince(Game.iActiveProvince).getShiftX() - 25);
/* 102 */           return true;
/*     */         } 
/* 104 */         if (keycode == 32) {
/* 105 */           Game.getProvince(Game.iActiveProvince).setShiftX(Game.getProvince(Game.iActiveProvince).getShiftX() + 25);
/* 106 */           return true;
/*     */         } 
/* 108 */         if (keycode == 51) {
/* 109 */           Game.getProvince(Game.iActiveProvince).setShiftY(Game.getProvince(Game.iActiveProvince).getShiftY() - 25);
/* 110 */           return true;
/*     */         } 
/* 112 */         if (keycode == 47) {
/* 113 */           Game.getProvince(Game.iActiveProvince).setShiftY(Game.getProvince(Game.iActiveProvince).getShiftY() + 25);
/* 114 */           return true;
/*     */         } 
/*     */       } else {
/*     */         
/* 118 */         if (keycode == 29) {
/* 119 */           Game.getProvince(Game.iActiveProvince).setShiftX(Game.getProvince(Game.iActiveProvince).getShiftX() - 5);
/* 120 */           return true;
/*     */         } 
/* 122 */         if (keycode == 32) {
/* 123 */           Game.getProvince(Game.iActiveProvince).setShiftX(Game.getProvince(Game.iActiveProvince).getShiftX() + 5);
/* 124 */           return true;
/*     */         } 
/* 126 */         if (keycode == 51) {
/* 127 */           Game.getProvince(Game.iActiveProvince).setShiftY(Game.getProvince(Game.iActiveProvince).getShiftY() - 5);
/* 128 */           return true;
/*     */         } 
/* 130 */         if (keycode == 47) {
/* 131 */           Game.getProvince(Game.iActiveProvince).setShiftY(Game.getProvince(Game.iActiveProvince).getShiftY() + 5);
/* 132 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 137 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapArmyPosition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */