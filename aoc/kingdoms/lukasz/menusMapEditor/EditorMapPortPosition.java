/*    */ package aoc.kingdoms.lukasz.menusMapEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EditorMapPortPosition
/*    */   extends Menu
/*    */ {
/*    */   public EditorMapPortPosition() {
/* 26 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 28 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*    */         {
/*    */           public void updateLanguage() {
/* 31 */             setText(Game.lang.get("Save"));
/*    */           }
/*    */ 
/*    */           
/*    */           public void actionElement() {
/* 36 */             SaveManager.saveProvinceDetails();
/* 37 */             Renderer.drawArmyInProvince = true;
/* 38 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/* 39 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*    */           }
/*    */         });
/*    */     
/* 43 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 48 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*    */     
/* 50 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/* 51 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */   
/*    */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 55 */     String sText = "SHIFT PORT: " + Game.iActiveProvince;
/*    */     
/* 57 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*    */     
/* 59 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/* 60 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, (int)Renderer.glyphLayout.width, (int)Renderer.glyphLayout.height);
/* 61 */     oSB.setColor(Color.WHITE);
/* 62 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean keyUp(int keycode) {
/* 68 */     if (Game.iActiveProvince >= 0) {
/* 69 */       if (keycode == 21) {
/* 70 */         Game.getProvince(Game.iActiveProvince).setPortShiftX(Game.getProvince(Game.iActiveProvince).getPortShiftX() - 1);
/* 71 */         return true;
/*    */       } 
/* 73 */       if (keycode == 22) {
/* 74 */         Game.getProvince(Game.iActiveProvince).setPortShiftX(Game.getProvince(Game.iActiveProvince).getPortShiftX() + 1);
/* 75 */         return true;
/*    */       } 
/* 77 */       if (keycode == 19) {
/* 78 */         Game.getProvince(Game.iActiveProvince).setPortShiftY(Game.getProvince(Game.iActiveProvince).getPortShiftY() - 1);
/* 79 */         return true;
/*    */       } 
/* 81 */       if (keycode == 20) {
/* 82 */         Game.getProvince(Game.iActiveProvince).setPortShiftY(Game.getProvince(Game.iActiveProvince).getPortShiftY() + 1);
/* 83 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 87 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapPortPosition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */