/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.ShipLine;
/*     */ import aoc.kingdoms.lukasz.map.map.Ship.ShipManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMapLines
/*     */   extends Menu
/*     */ {
/*  29 */   public static ShipLine shipLine = new ShipLine();
/*     */   
/*     */   public EditorMapLines() {
/*  32 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  34 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  37 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  42 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*     */     
/*  46 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  49 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  54 */             FileHandle fileSave = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "Lines_Sea.txt");
/*  55 */             fileSave.writeString("\n", true);
/*     */             int i;
/*  57 */             for (i = 0; i < EditorMapLines.shipLine.pointsSize; i++) {
/*  58 */               fileSave.writeString((((Point_XY)EditorMapLines.shipLine.points.get(i)).getPosX() / Game.mapBG.iMapScale) + ";", true);
/*     */             }
/*     */             
/*  61 */             fileSave.writeString("\n", true);
/*     */             
/*  63 */             for (i = 0; i < EditorMapLines.shipLine.pointsSize; i++) {
/*  64 */               fileSave.writeString((((Point_XY)EditorMapLines.shipLine.points.get(i)).getPosY() / Game.mapBG.iMapScale) + ";", true);
/*     */             }
/*     */ 
/*     */             
/*  68 */             ShipManager.addShipLine(EditorMapLines.shipLine);
/*     */             
/*  70 */             EditorMapLines.shipLine = new ShipLine();
/*     */           }
/*     */         });
/*     */     
/*  74 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  79 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*  80 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, false);
/*     */ 
/*     */     
/*  83 */     String sText = "SPACE -> ADD POINT\nBACKSPACE -> REMOVE POINT";
/*     */ 
/*     */ 
/*     */     
/*  87 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/*  89 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*  90 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 3, iTranslateY + CFG.PADDING * 3, (int)Renderer.glyphLayout.width + CFG.PADDING * 2, (int)Renderer.glyphLayout.height + CFG.PADDING * 2);
/*  91 */     oSB.setColor(Color.WHITE);
/*  92 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */ 
/*     */ 
/*     */     
/*  96 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  98 */     for (int i = 0; i < ShipManager.shipLinesSize; i++) {
/*  99 */       ((ShipLine)ShipManager.shipLines.get(i)).draw(oSB);
/*     */     }
/*     */     
/* 102 */     shipLine.draw(oSB);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean keyUp(int keycode) {
/* 108 */     if (keycode == 67) {
/* 109 */       shipLine.removePoint();
/* 110 */       return true;
/*     */     } 
/*     */     
/* 113 */     if (keycode == 62) {
/* 114 */       shipLine.addNewPoint();
/* 115 */       return true;
/*     */     } 
/*     */     
/* 118 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapLines.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */