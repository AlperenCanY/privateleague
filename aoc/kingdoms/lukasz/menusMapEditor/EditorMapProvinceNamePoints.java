/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvinceNames;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNameData;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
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
/*     */ 
/*     */ 
/*     */ public class EditorMapProvinceNamePoints
/*     */   extends Menu
/*     */ {
/*     */   public static boolean firstPoint = true;
/*     */   public static boolean centerPoint = false;
/*     */   
/*     */   public EditorMapProvinceNamePoints() {
/*  35 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  37 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  40 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  45 */             SaveManager.saveProvinceNamesPoints();
/*  46 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  47 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */         });
/*     */     
/*  51 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.GAME_WIDTH - CFG.PADDING - CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  54 */             setText("Change point");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  59 */             EditorMapProvinceNamePoints.firstPoint = !EditorMapProvinceNamePoints.firstPoint;
/*     */           }
/*     */         });
/*     */     
/*  63 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  68 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*  69 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, false);
/*     */     
/*  71 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/*  72 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  74 */     FBOProvinceNames.fboNumToGenerate_Names = 0;
/*  75 */     FBOProvinceNames.disposeProvinceNamesTexture();
/*  76 */     FBOProvinceNames.disposeProvinceNamesFBO();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/*  82 */     if (Game.iActiveProvince >= 0) {
/*  83 */       sText = "PROVINCE NAME: " + Game.getProvince(Game.iActiveProvince).getProvinceName();
/*     */     } else {
/*  85 */       sText = "SELECT PROVINCE";
/*     */     } 
/*     */     
/*  88 */     String sText = sText + "\n W A S D x3";
/*  89 */     sText = sText + "\n CTRL + W A S D x15";
/*  90 */     sText = sText + "\n ARROWS x1";
/*  91 */     sText = sText + "\n SPACE -> Change Point MODE";
/*  92 */     sText = sText + "\n C -> Center Point ON/OFF";
/*  93 */     sText = sText + "\n P -> RESET";
/*     */     
/*  95 */     if (centerPoint) {
/*  96 */       sText = sText + "\n MODE -> CENTER POINT";
/*  97 */     } else if (firstPoint) {
/*  98 */       sText = sText + "\n MODE -> LEFT POINT";
/*     */     } else {
/* 100 */       sText = sText + "\n MODE -> RIGHT POINT";
/*     */     } 
/*     */     
/* 103 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/* 105 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/* 106 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 3, iTranslateY + CFG.PADDING * 3, (int)Renderer.glyphLayout.width + CFG.PADDING * 2, (int)Renderer.glyphLayout.height + CFG.PADDING * 2);
/* 107 */     oSB.setColor(Color.WHITE);
/* 108 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean keyUp(int keycode) {
/* 114 */     if (keycode == 62) {
/* 115 */       firstPoint = !firstPoint;
/* 116 */       centerPoint = false;
/* 117 */       return true;
/*     */     } 
/*     */     
/* 120 */     if (keycode == 31) {
/* 121 */       centerPoint = !centerPoint;
/* 122 */       return true;
/*     */     } 
/*     */     
/* 125 */     if (Game.iActiveProvince >= 0) {
/* 126 */       if (ProvinceNamesManager.provinceNames.get(Game.iActiveProvince) != null) {
/* 127 */         if (keycode == 46) {
/* 128 */           if (Game.settingsManager.SETTINGS_PROVINCE_NAMES == 3) {
/* 129 */             Game.settingsManager.SETTINGS_PROVINCE_NAMES = 2;
/*     */           } else {
/*     */             
/* 132 */             Game.settingsManager.SETTINGS_PROVINCE_NAMES = 3;
/*     */           } 
/*     */           
/* 135 */           Game.addSimpleTask(new Game.SimpleTask("updateDrawProvinceNames")
/*     */               {
/*     */                 public void update() {
/* 138 */                   ProvinceNamesManager.updateDrawProvinceNames();
/* 139 */                   Game.mapCities.updateCitiesInGame();
/*     */                 }
/*     */               });
/*     */         } 
/*     */         
/* 144 */         if (centerPoint) {
/* 145 */           if (keycode == 21) {
/* 146 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX--;
/*     */           }
/* 148 */           if (keycode == 22) {
/* 149 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX++;
/*     */           }
/* 151 */           if (keycode == 19) {
/* 152 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY--;
/*     */           }
/* 154 */           if (keycode == 20) {
/* 155 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY++;
/*     */           }
/*     */           
/* 158 */           if (AA_KeyManager.CTRL_HOLD) {
/* 159 */             if (keycode == 29) {
/* 160 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX += (-15 * Game.mapBG.iMapScale);
/*     */             }
/* 162 */             if (keycode == 32) {
/* 163 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX += (15 * Game.mapBG.iMapScale);
/*     */             }
/* 165 */             if (keycode == 51) {
/* 166 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY += (-15 * Game.mapBG.iMapScale);
/*     */             }
/* 168 */             if (keycode == 47) {
/* 169 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY += (15 * Game.mapBG.iMapScale);
/*     */             }
/*     */           } else {
/*     */             
/* 173 */             if (keycode == 29) {
/* 174 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX += (-3 * Game.mapBG.iMapScale);
/*     */             }
/* 176 */             if (keycode == 32) {
/* 177 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX += (3 * Game.mapBG.iMapScale);
/*     */             }
/* 179 */             if (keycode == 51) {
/* 180 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY += (-3 * Game.mapBG.iMapScale);
/*     */             }
/* 182 */             if (keycode == 47) {
/* 183 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY += (3 * Game.mapBG.iMapScale);
/*     */             }
/*     */           }
/*     */         
/* 187 */         } else if (firstPoint) {
/* 188 */           if (keycode == 21) {
/* 189 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX--;
/*     */           }
/* 191 */           if (keycode == 22) {
/* 192 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX++;
/*     */           }
/* 194 */           if (keycode == 19) {
/* 195 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY--;
/*     */           }
/* 197 */           if (keycode == 20) {
/* 198 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY++;
/*     */           }
/*     */           
/* 201 */           if (AA_KeyManager.CTRL_HOLD) {
/* 202 */             if (keycode == 29) {
/* 203 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX += (-15 * Game.mapBG.iMapScale);
/*     */             }
/* 205 */             if (keycode == 32) {
/* 206 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX += (15 * Game.mapBG.iMapScale);
/*     */             }
/* 208 */             if (keycode == 51) {
/* 209 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY += (-15 * Game.mapBG.iMapScale);
/*     */             }
/* 211 */             if (keycode == 47) {
/* 212 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY += (15 * Game.mapBG.iMapScale);
/*     */             }
/*     */           } else {
/*     */             
/* 216 */             if (keycode == 29) {
/* 217 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX += (-3 * Game.mapBG.iMapScale);
/*     */             }
/* 219 */             if (keycode == 32) {
/* 220 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX += (3 * Game.mapBG.iMapScale);
/*     */             }
/* 222 */             if (keycode == 51) {
/* 223 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY += (-3 * Game.mapBG.iMapScale);
/*     */             }
/* 225 */             if (keycode == 47) {
/* 226 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY += (3 * Game.mapBG.iMapScale);
/*     */             }
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 232 */           if (keycode == 21) {
/* 233 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2--;
/*     */           }
/* 235 */           if (keycode == 22) {
/* 236 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2++;
/*     */           }
/* 238 */           if (keycode == 19) {
/* 239 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2--;
/*     */           }
/* 241 */           if (keycode == 20) {
/* 242 */             ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2++;
/*     */           }
/*     */           
/* 245 */           if (AA_KeyManager.CTRL_HOLD) {
/* 246 */             if (keycode == 29) {
/* 247 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 += (-15 * Game.mapBG.iMapScale);
/*     */             }
/* 249 */             if (keycode == 32) {
/* 250 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 += (15 * Game.mapBG.iMapScale);
/*     */             }
/* 252 */             if (keycode == 51) {
/* 253 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2 += (-15 * Game.mapBG.iMapScale);
/*     */             }
/* 255 */             if (keycode == 47) {
/* 256 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2 += (15 * Game.mapBG.iMapScale);
/*     */             }
/*     */           } else {
/*     */             
/* 260 */             if (keycode == 29) {
/* 261 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 += (-3 * Game.mapBG.iMapScale);
/*     */             }
/* 263 */             if (keycode == 32) {
/* 264 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 += (3 * Game.mapBG.iMapScale);
/*     */             }
/* 266 */             if (keycode == 51) {
/* 267 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2 += (-3 * Game.mapBG.iMapScale);
/*     */             }
/* 269 */             if (keycode == 47) {
/* 270 */               ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2 += (3 * Game.mapBG.iMapScale);
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 275 */         if (keycode == 44) {
/* 276 */           if (ProvinceNamesManager.provinceNames.get(Game.iActiveProvince) == null) {
/* 277 */             return true;
/*     */           }
/*     */           
/* 280 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX = Game.getProvince(Game.iActiveProvince).getCenterX();
/* 281 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 = Game.getProvince(Game.iActiveProvince).getCenterX();
/* 282 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY = Game.getProvince(Game.iActiveProvince).getCenterY();
/* 283 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2 = Game.getProvince(Game.iActiveProvince).getCenterY();
/* 284 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterX = Game.getProvince(Game.iActiveProvince).getCenterX();
/* 285 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fCenterY = Game.getProvince(Game.iActiveProvince).getCenterY();
/*     */         } 
/*     */ 
/*     */         
/* 289 */         if (((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 < ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX) {
/* 290 */           float tSw = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX;
/* 291 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2;
/* 292 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fX2 = tSw;
/*     */           
/* 294 */           tSw = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY;
/* 295 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2;
/* 296 */           ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(Game.iActiveProvince)).fY2 = tSw;
/*     */           
/* 298 */           firstPoint = !firstPoint;
/*     */         } 
/*     */         
/* 301 */         ProvinceNamesManager.clearProvNameData(Game.iActiveProvince);
/* 302 */         ProvinceNamesManager.buildProvNameData(Game.iActiveProvince, false);
/* 303 */         return true;
/*     */       } 
/*     */       
/* 306 */       ProvinceNameData newProvinceName = new ProvinceNameData();
/*     */       
/* 308 */       newProvinceName.fCenterX = Game.getProvince(Game.iActiveProvince).getCenterX();
/* 309 */       newProvinceName.fCenterY = Game.getProvince(Game.iActiveProvince).getCenterY();
/*     */       
/* 311 */       newProvinceName.fX = Game.getProvince(Game.iActiveProvince).getMinX();
/* 312 */       newProvinceName.fY = Game.getProvince(Game.iActiveProvince).getCenterY();
/*     */       
/* 314 */       newProvinceName.fX2 = Game.getProvince(Game.iActiveProvince).getMaxX();
/* 315 */       newProvinceName.fY2 = Game.getProvince(Game.iActiveProvince).getCenterY();
/*     */       
/* 317 */       ProvinceNamesManager.provinceNames.set(Game.iActiveProvince, newProvinceName);
/*     */       
/* 319 */       ProvinceNamesManager.clearProvNameData(Game.iActiveProvince);
/* 320 */       ProvinceNamesManager.buildProvNameData(Game.iActiveProvince, false);
/*     */     } 
/*     */ 
/*     */     
/* 324 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapProvinceNamePoints.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */