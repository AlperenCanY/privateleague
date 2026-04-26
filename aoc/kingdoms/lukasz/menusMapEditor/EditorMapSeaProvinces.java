/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMapSeaProvinces
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapSeaProvinces() {
/*  26 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  28 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  31 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  36 */             SaveManager.saveProvinceDetails();
/*  37 */             Renderer.drawArmyInProvince = true;
/*  38 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  39 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */         });
/*     */     
/*  43 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  46 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  51 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*     */     
/*  55 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  60 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/*  61 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/*  62 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/*  66 */     String sText = "SET TO LEVEL: " + nLevelOfPort + " [" + ((nLevelOfPort == -1) ? "LAND" : ((nLevelOfPort == -2) ? "SEA" : ((nLevelOfPort == -3) ? "CLOSED SEA" : "SEA PROVINCE, x1 SCALE"))) + "]\n\nENTER/SPACE -> SET LEVEL\nLEFT - > LEVEL--\nRIGHT - > LEVEL++\n\n-1 = LAND PROVINCE\n-2 = SEA PROVINCE\n-3 = CLOSED SEA, LAKES\n-4 = SEA PROVINCE, x1 SCALE";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/*  77 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*  78 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, (int)Renderer.glyphLayout.width, (int)Renderer.glyphLayout.height);
/*  79 */     oSB.setColor(Color.WHITE);
/*  80 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  85 */   public static int nLevelOfPort = -1;
/*     */   
/*     */   public static boolean keyUp(int keycode) {
/*  88 */     if (keycode == 21) {
/*  89 */       nLevelOfPort--;
/*     */       
/*  91 */       if (nLevelOfPort < -4) {
/*  92 */         nLevelOfPort = -4;
/*     */       }
/*  94 */       return true;
/*     */     } 
/*  96 */     if (keycode == 22) {
/*  97 */       nLevelOfPort++;
/*     */       
/*  99 */       if (nLevelOfPort > -1) {
/* 100 */         nLevelOfPort = -1;
/*     */       }
/* 102 */       return true;
/*     */     } 
/*     */     
/* 105 */     if (keycode == 66 || keycode == 62) {
/* 106 */       if (Game.iActiveProvince >= 0) {
/* 107 */         boolean reloadProvinceBG = false;
/*     */         
/* 109 */         if (Game.getProvince(Game.iActiveProvince).getLevelOfPort() >= -1 && nLevelOfPort < -1) {
/* 110 */           reloadProvinceBG = true;
/* 111 */         } else if (Game.getProvince(Game.iActiveProvince).getLevelOfPort() < -1 && nLevelOfPort >= -1) {
/* 112 */           reloadProvinceBG = true;
/*     */         } 
/*     */         
/* 115 */         Game.getProvince(Game.iActiveProvince).setLevelOfPort(nLevelOfPort);
/*     */         
/* 117 */         if (Game.getProvince(Game.iActiveProvince).getLevelOfPort() < -1) {
/* 118 */           Game.getProvince(Game.iActiveProvince).setContinent(0);
/*     */         }
/* 120 */         else if (Game.getProvince(Game.iActiveProvince).getContinent() == 0) {
/* 121 */           Game.getProvince(Game.iActiveProvince).setContinent(1);
/*     */         } 
/*     */         
/* 124 */         if (reloadProvinceBG) {
/* 125 */           Game.getProvince(Game.iActiveProvince).loadProvinceBG();
/*     */         }
/*     */         
/* 128 */         Game.getProvince(Game.iActiveProvince).updateSeaProvince();
/* 129 */         Game.updateProvincesInView = true;
/* 130 */         ProvinceDrawDetails.updateDrawProvinceDetails_SeaProvinces(Game.iActiveProvince);
/*     */       } 
/*     */       
/* 133 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 137 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapSeaProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */