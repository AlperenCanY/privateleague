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
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMapProvinceConnections
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapProvinceConnections() {
/*  28 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  30 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  33 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  38 */             SaveManager.saveProvinceNeighboringProvinces();
/*     */             
/*  40 */             Renderer.drawArmyInProvince = true;
/*  41 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  42 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */         });
/*     */     
/*  46 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  49 */             setText(Game.lang.get("Generate"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  54 */             Dialog.setDialogType(Dialog.DialogType.GENERATE_PROVINCE_CONNECTIONS);
/*     */           }
/*     */         });
/*     */     
/*  58 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  63 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*  64 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/*  65 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/*  69 */     String sText = "ACTIVE PROVINCE ID: " + activeProvinceID + "\n\nSPACE -> SET ACTIVE PROVINCE\nENTER -> ADD CONNECTION\nBACKSPACE -> REMOVE CONNECTION\nM -> REFLECT PROVINCE BORDER\nR -> REBUILD PROVINCE BACKGROUND\nF5 -> REBUILD PROVINCE BG WITHOUT CROP";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  77 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/*  79 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*  80 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 3, iTranslateY + CFG.PADDING * 3, (int)Renderer.glyphLayout.width + CFG.PADDING * 2, (int)Renderer.glyphLayout.height + CFG.PADDING * 2);
/*  81 */     oSB.setColor(Color.WHITE);
/*  82 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  87 */   public static int activeProvinceID = -1;
/*     */   
/*     */   public static boolean keyUp(int keycode) {
/*  90 */     if (keycode == 62) {
/*  91 */       if (activeProvinceID >= 0) {
/*  92 */         ProvinceDrawDetails.updateDrawProvinceDetails_ProvinceID(activeProvinceID);
/*     */       }
/*  94 */       activeProvinceID = Game.iActiveProvince;
/*  95 */       if (activeProvinceID >= 0) {
/*  96 */         ProvinceDrawDetails.updateDrawProvinceDetails_ProvinceID_Active(activeProvinceID);
/*     */       }
/*  98 */       Game.menuManager.rebuildEditorMapProvinceConnectionsList();
/*     */     } 
/*     */     
/* 101 */     if (keycode == 46 && 
/* 102 */       Game.iActiveProvince >= 0) {
/* 103 */       Game.getProvince(Game.iActiveProvince).buildProvinceBG(true);
/* 104 */       Game.getProvince(Game.iActiveProvince).loadProvinceBG();
/*     */       
/* 106 */       Game.menuManager.addToast(Game.lang.get("Done") + ": " + Game.iActiveProvince);
/*     */     } 
/*     */ 
/*     */     
/* 110 */     if (keycode == 135 && 
/* 111 */       Game.iActiveProvince >= 0) {
/* 112 */       Game.getProvince(Game.iActiveProvince).buildProvinceBG_Just(true);
/* 113 */       Game.getProvince(Game.iActiveProvince).loadProvinceBG();
/*     */       
/* 115 */       Game.menuManager.addToast(Game.lang.get("Done") + ": " + Game.iActiveProvince);
/*     */     } 
/*     */ 
/*     */     
/* 119 */     if (activeProvinceID < 0) {
/* 120 */       return false;
/*     */     }
/*     */     
/* 123 */     if (keycode == 66) {
/* 124 */       return addConnection(activeProvinceID, Game.iActiveProvince);
/*     */     }
/*     */     
/* 127 */     if (keycode == 41) {
/* 128 */       if (activeProvinceID != Game.iActiveProvince) {
/* 129 */         List<Integer> nPointsX = new ArrayList<>();
/* 130 */         List<Integer> nPointsY = new ArrayList<>();
/*     */         
/* 132 */         if (activeProvinceID > Game.iActiveProvince) {
/* 133 */           int i; for (i = 0; i < (Game.getProvince(Game.iActiveProvince).getProvinceBordersLandByLand(activeProvinceID)).lPointsX.size(); i++) {
/* 134 */             nPointsX.add((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandByLand(activeProvinceID)).lPointsX.get((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandByLand(activeProvinceID)).lPointsX.size() - 1 - i));
/* 135 */             nPointsY.add((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandByLand(activeProvinceID)).lPointsY.get((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandByLand(activeProvinceID)).lPointsY.size() - 1 - i));
/*     */           } 
/*     */           
/* 138 */           if (nPointsX.size() == 0) {
/* 139 */             for (i = 0; i < (Game.getProvince(Game.iActiveProvince).getProvinceBordersLandBySea(activeProvinceID)).lPointsX.size(); i++) {
/* 140 */               nPointsX.add((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandBySea(activeProvinceID)).lPointsX.get((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandBySea(activeProvinceID)).lPointsX.size() - 1 - i));
/* 141 */               nPointsY.add((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandBySea(activeProvinceID)).lPointsY.get((Game.getProvince(Game.iActiveProvince).getProvinceBordersLandBySea(activeProvinceID)).lPointsY.size() - 1 - i));
/*     */             } 
/*     */           }
/*     */           
/* 145 */           if (nPointsX.size() == 0) {
/* 146 */             for (i = 0; i < (Game.getProvince(Game.iActiveProvince).getProvinceBordersSeaBySea(activeProvinceID)).lPointsX.size(); i++) {
/* 147 */               nPointsX.add((Game.getProvince(Game.iActiveProvince).getProvinceBordersSeaBySea(activeProvinceID)).lPointsX.get((Game.getProvince(Game.iActiveProvince).getProvinceBordersSeaBySea(activeProvinceID)).lPointsX.size() - 1 - i));
/* 148 */               nPointsY.add((Game.getProvince(Game.iActiveProvince).getProvinceBordersSeaBySea(activeProvinceID)).lPointsY.get((Game.getProvince(Game.iActiveProvince).getProvinceBordersSeaBySea(activeProvinceID)).lPointsY.size() - 1 - i));
/*     */             } 
/*     */           }
/*     */         } else {
/*     */           int i;
/* 153 */           for (i = 0; i < (Game.getProvince(activeProvinceID).getProvinceBordersLandByLand(Game.iActiveProvince)).lPointsX.size(); i++) {
/* 154 */             nPointsX.add((Game.getProvince(activeProvinceID).getProvinceBordersLandByLand(Game.iActiveProvince)).lPointsX.get((Game.getProvince(activeProvinceID).getProvinceBordersLandByLand(Game.iActiveProvince)).lPointsX.size() - 1 - i));
/* 155 */             nPointsY.add((Game.getProvince(activeProvinceID).getProvinceBordersLandByLand(Game.iActiveProvince)).lPointsY.get((Game.getProvince(activeProvinceID).getProvinceBordersLandByLand(Game.iActiveProvince)).lPointsY.size() - 1 - i));
/*     */           } 
/*     */           
/* 158 */           if (nPointsX.size() == 0) {
/* 159 */             for (i = 0; i < (Game.getProvince(activeProvinceID).getProvinceBordersLandBySea(Game.iActiveProvince)).lPointsX.size(); i++) {
/* 160 */               nPointsX.add((Game.getProvince(activeProvinceID).getProvinceBordersLandBySea(Game.iActiveProvince)).lPointsX.get((Game.getProvince(activeProvinceID).getProvinceBordersLandBySea(Game.iActiveProvince)).lPointsX.size() - 1 - i));
/* 161 */               nPointsY.add((Game.getProvince(activeProvinceID).getProvinceBordersLandBySea(Game.iActiveProvince)).lPointsY.get((Game.getProvince(activeProvinceID).getProvinceBordersLandBySea(Game.iActiveProvince)).lPointsY.size() - 1 - i));
/*     */             } 
/*     */           }
/*     */           
/* 165 */           if (nPointsX.size() == 0) {
/* 166 */             for (i = 0; i < (Game.getProvince(activeProvinceID).getProvinceBordersSeaBySea(Game.iActiveProvince)).lPointsX.size(); i++) {
/* 167 */               nPointsX.add((Game.getProvince(activeProvinceID).getProvinceBordersSeaBySea(Game.iActiveProvince)).lPointsX.get((Game.getProvince(activeProvinceID).getProvinceBordersSeaBySea(Game.iActiveProvince)).lPointsX.size() - 1 - i));
/* 168 */               nPointsY.add((Game.getProvince(activeProvinceID).getProvinceBordersSeaBySea(Game.iActiveProvince)).lPointsY.get((Game.getProvince(activeProvinceID).getProvinceBordersSeaBySea(Game.iActiveProvince)).lPointsY.size() - 1 - i));
/*     */             } 
/*     */           }
/*     */         } 
/*     */         
/* 173 */         if (activeProvinceID > Game.iActiveProvince) {
/* 174 */           Game.getProvince(Game.iActiveProvince).removeProvinceBorder(activeProvinceID);
/*     */         } else {
/* 176 */           Game.getProvince(activeProvinceID).removeProvinceBorder(Game.iActiveProvince);
/*     */         } 
/*     */         
/* 179 */         if (activeProvinceID > Game.iActiveProvince) {
/* 180 */           Game.getProvince(Game.iActiveProvince).addProvinceBorder(activeProvinceID, nPointsX, nPointsY);
/*     */         } else {
/* 182 */           Game.getProvince(activeProvinceID).addProvinceBorder(Game.iActiveProvince, nPointsX, nPointsY);
/*     */         } 
/*     */       } 
/*     */       
/* 186 */       return true;
/*     */     } 
/*     */     
/* 189 */     if (keycode == 67) {
/* 190 */       if (activeProvinceID != Game.iActiveProvince) {
/* 191 */         Game.getProvince(Game.iActiveProvince).removeNeighboringProvince(activeProvinceID);
/* 192 */         Game.getProvince(Game.iActiveProvince).removeNeighboringSeaProvince(activeProvinceID);
/* 193 */         Game.getProvince(activeProvinceID).removeNeighboringProvince(Game.iActiveProvince);
/* 194 */         Game.getProvince(activeProvinceID).removeNeighboringSeaProvince(Game.iActiveProvince);
/*     */         
/* 196 */         if (!Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getNeighboringSeaProvincesSize() == 0) {
/* 197 */           Game.getProvince(Game.iActiveProvince).setLevelOfPort(-1);
/*     */         }
/*     */         
/* 200 */         if (!Game.getProvince(activeProvinceID).getSeaProvince() && Game.getProvince(activeProvinceID).getNeighboringSeaProvincesSize() == 0) {
/* 201 */           Game.getProvince(activeProvinceID).setLevelOfPort(-1);
/*     */         }
/*     */         
/* 204 */         if (activeProvinceID > Game.iActiveProvince) {
/* 205 */           Game.getProvince(Game.iActiveProvince).removeProvinceBorder(activeProvinceID);
/*     */         } else {
/* 207 */           Game.getProvince(activeProvinceID).removeProvinceBorder(Game.iActiveProvince);
/*     */         } 
/*     */         
/* 210 */         Game.menuManager.addToast(Game.lang.get("Removed") + ": [" + activeProvinceID + " - " + Game.iActiveProvince + "]");
/* 211 */         Game.menuManager.rebuildEditorMapProvinceConnectionsList();
/*     */       } 
/*     */       
/* 214 */       return true;
/*     */     } 
/*     */     
/* 217 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean generateConnections_BoxInBox(int i, int j) {
/* 223 */     if (generateConnections_PointInBox(i, Game.getProvince(j).getMinX(), Game.getProvince(j).getMinY())) {
/* 224 */       return true;
/*     */     }
/*     */     
/* 227 */     if (generateConnections_PointInBox(i, Game.getProvince(j).getMaxX(), Game.getProvince(j).getMinY())) {
/* 228 */       return true;
/*     */     }
/*     */     
/* 231 */     if (generateConnections_PointInBox(i, Game.getProvince(j).getMinX(), Game.getProvince(j).getMaxY())) {
/* 232 */       return true;
/*     */     }
/*     */     
/* 235 */     if (generateConnections_PointInBox(i, Game.getProvince(j).getMaxX(), Game.getProvince(j).getMaxY())) {
/* 236 */       return true;
/*     */     }
/*     */     
/* 239 */     if (generateConnections_PointInBox(j, Game.getProvince(i).getMinX(), Game.getProvince(i).getMinY())) {
/* 240 */       return true;
/*     */     }
/*     */     
/* 243 */     if (generateConnections_PointInBox(j, Game.getProvince(i).getMaxX(), Game.getProvince(i).getMinY())) {
/* 244 */       return true;
/*     */     }
/*     */     
/* 247 */     if (generateConnections_PointInBox(j, Game.getProvince(i).getMinX(), Game.getProvince(i).getMaxY())) {
/* 248 */       return true;
/*     */     }
/*     */     
/* 251 */     if (generateConnections_PointInBox(j, Game.getProvince(i).getMaxX(), Game.getProvince(i).getMaxY())) {
/* 252 */       return true;
/*     */     }
/*     */     
/* 255 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean generateConnections_PointInBox(int nProvinceID, int iX, int iY) {
/* 259 */     if (iX >= Game.getProvince(nProvinceID).getMinX() && iX <= Game.getProvince(nProvinceID).getMaxX() && 
/* 260 */       iY >= Game.getProvince(nProvinceID).getMinY() && iY <= Game.getProvince(nProvinceID).getMaxY()) {
/* 261 */       return true;
/*     */     }
/*     */ 
/*     */     
/* 265 */     return false;
/*     */   }
/*     */   
/*     */   public static void generateConnections() {
/* 269 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 270 */       for (int j = i + 1; j < Game.getProvincesSize(); j++) {
/*     */         
/* 272 */         if (generateConnections_BoxInBox(i, j)) {
/* 273 */           boolean addConnection = false;
/*     */           
/* 275 */           for (int i2 = 0; i2 < Game.getProvince(i).getPointsSize(); i2++) {
/* 276 */             for (int j2 = 0; j2 < Game.getProvince(j).getPointsSize(); j2++) {
/* 277 */               if (Game.getProvince(i).getPointsX(i2) == Game.getProvince(j).getPointsX(j2) && Game.getProvince(i).getPointsY(i2) == Game.getProvince(j).getPointsY(j2)) {
/*     */                 try {
/* 279 */                   if (Game.getProvince(i).getPointsX(i2 + 1) == Game.getProvince(j).getPointsX(j2 + 1) && Game.getProvince(i).getPointsY(i2 + 1) == Game.getProvince(j).getPointsY(j2 + 1)) {
/* 280 */                     addConnection = true;
/*     */                     break;
/*     */                   } 
/* 283 */                 } catch (IndexOutOfBoundsException ex) {
/* 284 */                   int ti2 = i2 + 1;
/* 285 */                   int tj2 = j2 + 1;
/*     */                   
/* 287 */                   if (Game.getProvince(i).getPointsSize() == ti2) {
/* 288 */                     ti2 = 0;
/*     */                   }
/*     */                   
/* 291 */                   if (Game.getProvince(j).getPointsSize() == tj2) {
/* 292 */                     tj2 = 0;
/*     */                   }
/*     */                   
/*     */                   try {
/* 296 */                     if (Game.getProvince(i).getPointsX(ti2) == Game.getProvince(j).getPointsX(tj2) && Game.getProvince(i).getPointsY(ti2) == Game.getProvince(j).getPointsY(tj2)) {
/* 297 */                       addConnection = true;
/*     */                       break;
/*     */                     } 
/* 300 */                   } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*     */                 } 
/*     */ 
/*     */ 
/*     */                 
/*     */                 try {
/* 306 */                   if (Game.getProvince(i).getPointsX(i2 + 1) == Game.getProvince(j).getPointsX(j2 - 1) && Game.getProvince(i).getPointsY(i2 + 1) == Game.getProvince(j).getPointsY(j2 - 1)) {
/* 307 */                     addConnection = true;
/*     */                     break;
/*     */                   } 
/* 310 */                 } catch (IndexOutOfBoundsException ex) {
/* 311 */                   int ti2 = i2 + 1;
/* 312 */                   int tj2 = j2 - 1;
/*     */                   
/* 314 */                   if (Game.getProvince(i).getPointsSize() == ti2) {
/* 315 */                     ti2 = 0;
/*     */                   }
/*     */                   
/* 318 */                   if (tj2 < 0) {
/* 319 */                     tj2 = Game.getProvince(j).getPointsSize() - 1;
/*     */                   }
/*     */                   
/*     */                   try {
/* 323 */                     if (Game.getProvince(i).getPointsX(ti2) == Game.getProvince(j).getPointsX(tj2) && Game.getProvince(i).getPointsY(ti2) == Game.getProvince(j).getPointsY(tj2)) {
/* 324 */                       addConnection = true;
/*     */                       break;
/*     */                     } 
/* 327 */                   } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*     */                 } 
/*     */ 
/*     */ 
/*     */                 
/*     */                 try {
/* 333 */                   if (Game.getProvince(i).getPointsX(i2 - 1) == Game.getProvince(j).getPointsX(j2 + 1) && Game.getProvince(i).getPointsY(i2 - 1) == Game.getProvince(j).getPointsY(j2 + 1)) {
/* 334 */                     addConnection = true;
/*     */                     break;
/*     */                   } 
/* 337 */                 } catch (IndexOutOfBoundsException ex) {
/* 338 */                   int ti2 = i2 - 1;
/* 339 */                   int tj2 = j2 + 1;
/*     */                   
/* 341 */                   if (ti2 < 0) {
/* 342 */                     ti2 = Game.getProvince(i).getPointsSize() - 1;
/*     */                   }
/*     */                   
/* 345 */                   if (Game.getProvince(j).getPointsSize() == tj2) {
/* 346 */                     tj2 = 0;
/*     */                   }
/*     */                   
/*     */                   try {
/* 350 */                     if (Game.getProvince(i).getPointsX(ti2) == Game.getProvince(j).getPointsX(tj2) && Game.getProvince(i).getPointsY(ti2) == Game.getProvince(j).getPointsY(tj2)) {
/* 351 */                       addConnection = true;
/*     */                       break;
/*     */                     } 
/* 354 */                   } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*     */                 } 
/*     */               } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 361 */               if (addConnection) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */             
/* 366 */             if (addConnection) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */           
/* 371 */           if (addConnection) {
/* 372 */             addConnection(i, j);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean addConnection(int nProvinceID, int nProvinceID2) {
/* 380 */     if (nProvinceID != nProvinceID2) {
/* 381 */       int i; for (i = 0; i < Game.getProvince(nProvinceID2).getNeighboringProvincesSize(); i++) {
/* 382 */         if (Game.getProvince(nProvinceID2).getNeighboringProvinces(i) == nProvinceID) {
/* 383 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 387 */       for (i = 0; i < Game.getProvince(nProvinceID2).getNeighboringSeaProvincesSize(); i++) {
/* 388 */         if (Game.getProvince(nProvinceID2).getNeighboringSeaProvinces(i) == nProvinceID) {
/* 389 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 393 */       for (i = 0; i < Game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); i++) {
/* 394 */         if (Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i) == nProvinceID2) {
/* 395 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 399 */       if (Game.getProvince(nProvinceID).getSeaProvince()) {
/* 400 */         Game.getProvince(nProvinceID).addNeighboringProvince(nProvinceID2);
/*     */       }
/* 402 */       else if (Game.getProvince(nProvinceID2).getSeaProvince()) {
/* 403 */         Game.getProvince(nProvinceID).addNeighboringSeaProvince(nProvinceID2);
/* 404 */         Game.getProvince(nProvinceID).setLevelOfPort(1);
/*     */       } else {
/* 406 */         Game.getProvince(nProvinceID).addNeighboringProvince(nProvinceID2);
/*     */       } 
/*     */ 
/*     */       
/* 410 */       if (Game.getProvince(nProvinceID2).getSeaProvince()) {
/* 411 */         Game.getProvince(nProvinceID2).addNeighboringProvince(nProvinceID);
/*     */       }
/* 413 */       else if (Game.getProvince(nProvinceID).getSeaProvince()) {
/* 414 */         Game.getProvince(nProvinceID2).addNeighboringSeaProvince(nProvinceID);
/* 415 */         Game.getProvince(nProvinceID2).setLevelOfPort(1);
/*     */       } else {
/* 417 */         Game.getProvince(nProvinceID2).addNeighboringProvince(nProvinceID);
/*     */       } 
/*     */ 
/*     */       
/* 421 */       List<Integer> nPointsX = new ArrayList<>();
/* 422 */       List<Integer> nPointsY = new ArrayList<>();
/*     */       int j;
/* 424 */       for (j = 0; j < Game.getProvince(nProvinceID2).getPointsSize(); j++) {
/* 425 */         boolean found = false;
/*     */         
/* 427 */         int k = 0; if (k < Game.getProvince(nProvinceID).getPointsSize()) {
/* 428 */           found = true;
/* 429 */           boolean l1 = false;
/*     */           int o, oSize;
/* 431 */           for (o = 0, oSize = Game.getProvince(nProvinceID).getPointsSize(); o < oSize; o++) {
/* 432 */             if (Game.getProvince(nProvinceID2).getPointsX(Game.getProvince(nProvinceID2).getPointsSize() - 1) == Game.getProvince(nProvinceID).getPointsX(o) && 
/* 433 */               Game.getProvince(nProvinceID2).getPointsY(Game.getProvince(nProvinceID2).getPointsSize() - 1) == Game.getProvince(nProvinceID).getPointsY(o)) {
/* 434 */               l1 = true;
/*     */             }
/*     */           } 
/*     */           
/* 438 */           if (l1) {
/* 439 */             l1 = false;
/*     */             
/* 441 */             for (o = 0, oSize = Game.getProvince(nProvinceID2).getPointsSize(); o < oSize; o++) {
/* 442 */               if (Game.getProvince(nProvinceID).getPointsX(Game.getProvince(nProvinceID).getPointsSize() - 1) == Game.getProvince(nProvinceID2).getPointsX(o) && 
/* 443 */                 Game.getProvince(nProvinceID).getPointsY(Game.getProvince(nProvinceID).getPointsSize() - 1) == Game.getProvince(nProvinceID2).getPointsY(o)) {
/* 444 */                 l1 = true;
/*     */               }
/*     */             } 
/*     */             
/* 448 */             if (!l1) {
/* 449 */               boolean f1 = false;
/*     */               
/* 451 */               for (int m = Game.getProvince(nProvinceID).getPointsSize() - 1; m >= 0; m--) {
/* 452 */                 if (!f1) {
/* 453 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID2).getPointsSize(); n < nSize; n++) {
/* 454 */                     if (Game.getProvince(nProvinceID).getPointsX(m) == Game.getProvince(nProvinceID2).getPointsX(n) && 
/* 455 */                       Game.getProvince(nProvinceID).getPointsY(m) == Game.getProvince(nProvinceID2).getPointsY(n)) {
/* 456 */                       f1 = true;
/*     */                       
/* 458 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsX(m)));
/* 459 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsY(m)));
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/* 464 */                   boolean end = true;
/*     */                   
/* 466 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID2).getPointsSize(); n < nSize; n++) {
/* 467 */                     if (Game.getProvince(nProvinceID).getPointsX(m) == Game.getProvince(nProvinceID2).getPointsX(n) && 
/* 468 */                       Game.getProvince(nProvinceID).getPointsY(m) == Game.getProvince(nProvinceID2).getPointsY(n)) {
/* 469 */                       end = false;
/*     */                       
/* 471 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsX(m)));
/* 472 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsY(m)));
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 477 */                   if (end) {
/*     */                     break;
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             } else {
/* 483 */               int startID = 0;
/*     */ 
/*     */               
/* 486 */               boolean t1 = false;
/*     */               
/* 488 */               for (int m = Game.getProvince(nProvinceID2).getPointsSize() - 1; m >= 0; m--) {
/* 489 */                 t1 = false;
/*     */                 
/* 491 */                 for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 492 */                   if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) && 
/* 493 */                     Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/*     */                     
/* 495 */                     t1 = true;
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 500 */                 if (!t1) {
/* 501 */                   m++;
/* 502 */                   for (; m < Game.getProvince(nProvinceID2).getPointsSize() - 1; m++) {
/* 503 */                     nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 504 */                     nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                   } 
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 510 */               for (int h = 0; h < Game.getProvince(nProvinceID2).getPointsSize(); ) {
/* 511 */                 boolean addT = false;
/*     */                 
/* 513 */                 for (int n = 0; n < Game.getProvince(nProvinceID).getPointsSize(); n++) {
/* 514 */                   if (Game.getProvince(nProvinceID2).getPointsX(h) == Game.getProvince(nProvinceID).getPointsX(n) && 
/* 515 */                     Game.getProvince(nProvinceID2).getPointsY(h) == Game.getProvince(nProvinceID).getPointsY(n)) {
/*     */                     
/* 517 */                     addT = true;
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 522 */                 if (addT) {
/* 523 */                   nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(h)));
/* 524 */                   nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(h)));
/*     */ 
/*     */                   
/*     */                   h++;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } else {
/* 532 */             boolean f1 = false;
/*     */             
/* 534 */             for (int m = Game.getProvince(nProvinceID2).getPointsSize() - 1; m >= 0; m--) {
/* 535 */               if (!f1) {
/* 536 */                 for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 537 */                   if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) && 
/* 538 */                     Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/* 539 */                     f1 = true;
/*     */                     
/* 541 */                     nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 542 */                     nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                     break;
/*     */                   } 
/*     */                 } 
/*     */               } else {
/* 547 */                 boolean end = true;
/*     */                 
/* 549 */                 for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 550 */                   if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) && 
/* 551 */                     Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/* 552 */                     end = false;
/*     */                     
/* 554 */                     nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 555 */                     nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 560 */                 if (end) {
/*     */                   break;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 571 */         if (found) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 577 */       if (nPointsX.size() == 0) {
/* 578 */         for (j = 0; j < Game.getProvince(nProvinceID2).getPointsSize(); j++) {
/* 579 */           boolean found = false;
/*     */           
/* 581 */           int k = 0; if (k < Game.getProvince(nProvinceID).getPointsSize()) {
/* 582 */             found = true;
/* 583 */             boolean l1 = false;
/*     */             int o, oSize;
/* 585 */             for (o = 0, oSize = Game.getProvince(nProvinceID).getPointsSize(); o < oSize; o++) {
/* 586 */               if (Game.getProvince(nProvinceID2).getPointsX(Game.getProvince(nProvinceID2).getPointsSize() - 1) == Game.getProvince(nProvinceID).getPointsX(o) + Game.mapBG.getWidth() && 
/* 587 */                 Game.getProvince(nProvinceID2).getPointsY(Game.getProvince(nProvinceID2).getPointsSize() - 1) == Game.getProvince(nProvinceID).getPointsY(o)) {
/* 588 */                 l1 = true;
/*     */               }
/*     */             } 
/*     */             
/* 592 */             if (l1) {
/* 593 */               l1 = false;
/*     */               
/* 595 */               for (o = 0, oSize = Game.getProvince(nProvinceID2).getPointsSize(); o < oSize; o++) {
/* 596 */                 if (Game.getProvince(nProvinceID).getPointsX(Game.getProvince(nProvinceID).getPointsSize() - 1) + Game.mapBG.getWidth() == Game.getProvince(nProvinceID2).getPointsX(o) && 
/* 597 */                   Game.getProvince(nProvinceID).getPointsY(Game.getProvince(nProvinceID).getPointsSize() - 1) == Game.getProvince(nProvinceID2).getPointsY(o)) {
/* 598 */                   l1 = true;
/*     */                 }
/*     */               } 
/*     */               
/* 602 */               if (!l1) {
/* 603 */                 boolean f1 = false;
/*     */                 
/* 605 */                 for (int m = Game.getProvince(nProvinceID).getPointsSize() - 1; m >= 0; m--) {
/* 606 */                   if (!f1) {
/* 607 */                     for (int n = 0, nSize = Game.getProvince(nProvinceID2).getPointsSize(); n < nSize; n++) {
/* 608 */                       if (Game.getProvince(nProvinceID).getPointsX(m) + Game.mapBG.getWidth() == Game.getProvince(nProvinceID2).getPointsX(n) && 
/* 609 */                         Game.getProvince(nProvinceID).getPointsY(m) == Game.getProvince(nProvinceID2).getPointsY(n)) {
/* 610 */                         f1 = true;
/*     */                         
/* 612 */                         nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsX(m)));
/* 613 */                         nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsY(m)));
/*     */                         break;
/*     */                       } 
/*     */                     } 
/*     */                   } else {
/* 618 */                     boolean end = true;
/*     */                     
/* 620 */                     for (int n = 0, nSize = Game.getProvince(nProvinceID2).getPointsSize(); n < nSize; n++) {
/* 621 */                       if (Game.getProvince(nProvinceID).getPointsX(m) + Game.mapBG.getWidth() == Game.getProvince(nProvinceID2).getPointsX(n) && 
/* 622 */                         Game.getProvince(nProvinceID).getPointsY(m) == Game.getProvince(nProvinceID2).getPointsY(n)) {
/* 623 */                         end = false;
/*     */                         
/* 625 */                         nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsX(m)));
/* 626 */                         nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsY(m)));
/*     */                         
/*     */                         break;
/*     */                       } 
/*     */                     } 
/* 631 */                     if (end) {
/*     */                       break;
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */               } else {
/* 637 */                 int startID = 0;
/*     */ 
/*     */                 
/* 640 */                 boolean t1 = false;
/*     */                 
/* 642 */                 for (int m = Game.getProvince(nProvinceID2).getPointsSize() - 1; m >= 0; m--) {
/* 643 */                   t1 = false;
/*     */                   
/* 645 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 646 */                     if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 647 */                       Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/*     */                       
/* 649 */                       t1 = true;
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 654 */                   if (!t1) {
/* 655 */                     m++;
/* 656 */                     for (; m < Game.getProvince(nProvinceID2).getPointsSize() - 1; m++) {
/* 657 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 658 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                     } 
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 664 */                 for (int h = 0; h < Game.getProvince(nProvinceID2).getPointsSize(); ) {
/* 665 */                   boolean addT = false;
/*     */                   
/* 667 */                   for (int n = 0; n < Game.getProvince(nProvinceID).getPointsSize(); n++) {
/* 668 */                     if (Game.getProvince(nProvinceID2).getPointsX(h) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 669 */                       Game.getProvince(nProvinceID2).getPointsY(h) == Game.getProvince(nProvinceID).getPointsY(n)) {
/*     */                       
/* 671 */                       addT = true;
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 676 */                   if (addT) {
/* 677 */                     nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(h)));
/* 678 */                     nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(h)));
/*     */ 
/*     */                     
/*     */                     h++;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } else {
/* 686 */               boolean f1 = false;
/*     */               
/* 688 */               for (int m = Game.getProvince(nProvinceID2).getPointsSize() - 1; m >= 0; m--) {
/* 689 */                 if (!f1) {
/* 690 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 691 */                     if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 692 */                       Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/* 693 */                       f1 = true;
/*     */                       
/* 695 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 696 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/* 701 */                   boolean end = true;
/*     */                   
/* 703 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 704 */                     if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 705 */                       Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/* 706 */                       end = false;
/*     */                       
/* 708 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 709 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 714 */                   if (end) {
/*     */                     break;
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 725 */           if (found) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 733 */       if (nPointsX.size() == 0) {
/* 734 */         for (j = 0; j < Game.getProvince(nProvinceID2).getPointsSize(); j++) {
/* 735 */           boolean found = false;
/*     */           
/* 737 */           int k = 0; if (k < Game.getProvince(nProvinceID).getPointsSize()) {
/* 738 */             found = true;
/* 739 */             boolean l1 = false;
/*     */             int o, oSize;
/* 741 */             for (o = 0, oSize = Game.getProvince(nProvinceID).getPointsSize(); o < oSize; o++) {
/* 742 */               if (Game.getProvince(nProvinceID2).getPointsX(Game.getProvince(nProvinceID2).getPointsSize() - 1) + Game.mapBG.getWidth() == Game.getProvince(nProvinceID).getPointsX(o) && 
/* 743 */                 Game.getProvince(nProvinceID2).getPointsY(Game.getProvince(nProvinceID2).getPointsSize() - 1) == Game.getProvince(nProvinceID).getPointsY(o)) {
/* 744 */                 l1 = true;
/*     */               }
/*     */             } 
/*     */             
/* 748 */             if (l1) {
/* 749 */               l1 = false;
/*     */               
/* 751 */               for (o = 0, oSize = Game.getProvince(nProvinceID2).getPointsSize(); o < oSize; o++) {
/* 752 */                 if (Game.getProvince(nProvinceID).getPointsX(Game.getProvince(nProvinceID).getPointsSize() - 1) == Game.getProvince(nProvinceID2).getPointsX(o) + Game.mapBG.getWidth() && 
/* 753 */                   Game.getProvince(nProvinceID).getPointsY(Game.getProvince(nProvinceID).getPointsSize() - 1) == Game.getProvince(nProvinceID2).getPointsY(o)) {
/* 754 */                   l1 = true;
/*     */                 }
/*     */               } 
/*     */               
/* 758 */               if (!l1) {
/* 759 */                 boolean f1 = false;
/*     */                 
/* 761 */                 for (int m = Game.getProvince(nProvinceID).getPointsSize() - 1; m >= 0; m--) {
/* 762 */                   if (!f1) {
/* 763 */                     for (int n = 0, nSize = Game.getProvince(nProvinceID2).getPointsSize(); n < nSize; n++) {
/* 764 */                       if (Game.getProvince(nProvinceID).getPointsX(m) == Game.getProvince(nProvinceID2).getPointsX(n) + Game.mapBG.getWidth() && 
/* 765 */                         Game.getProvince(nProvinceID).getPointsY(m) == Game.getProvince(nProvinceID2).getPointsY(n)) {
/* 766 */                         f1 = true;
/*     */                         
/* 768 */                         nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsX(m)));
/* 769 */                         nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsY(m)));
/*     */                         break;
/*     */                       } 
/*     */                     } 
/*     */                   } else {
/* 774 */                     boolean end = true;
/*     */                     
/* 776 */                     for (int n = 0, nSize = Game.getProvince(nProvinceID2).getPointsSize(); n < nSize; n++) {
/* 777 */                       if (Game.getProvince(nProvinceID).getPointsX(m) == Game.getProvince(nProvinceID2).getPointsX(n) + Game.mapBG.getWidth() && 
/* 778 */                         Game.getProvince(nProvinceID).getPointsY(m) == Game.getProvince(nProvinceID2).getPointsY(n)) {
/* 779 */                         end = false;
/*     */                         
/* 781 */                         nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsX(m)));
/* 782 */                         nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID).getPointsY(m)));
/*     */                         
/*     */                         break;
/*     */                       } 
/*     */                     } 
/* 787 */                     if (end) {
/*     */                       break;
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */               } else {
/* 793 */                 int startID = 0;
/*     */ 
/*     */                 
/* 796 */                 boolean t1 = false;
/*     */                 
/* 798 */                 for (int m = Game.getProvince(nProvinceID2).getPointsSize() - 1; m >= 0; m--) {
/* 799 */                   t1 = false;
/*     */                   
/* 801 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 802 */                     if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 803 */                       Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/*     */                       
/* 805 */                       t1 = true;
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 810 */                   if (!t1) {
/* 811 */                     m++;
/* 812 */                     for (; m < Game.getProvince(nProvinceID2).getPointsSize() - 1; m++) {
/* 813 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 814 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                     } 
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 820 */                 for (int h = 0; h < Game.getProvince(nProvinceID2).getPointsSize(); ) {
/* 821 */                   boolean addT = false;
/*     */                   
/* 823 */                   for (int n = 0; n < Game.getProvince(nProvinceID).getPointsSize(); n++) {
/* 824 */                     if (Game.getProvince(nProvinceID2).getPointsX(h) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 825 */                       Game.getProvince(nProvinceID2).getPointsY(h) == Game.getProvince(nProvinceID).getPointsY(n)) {
/*     */                       
/* 827 */                       addT = true;
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 832 */                   if (addT) {
/* 833 */                     nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(h)));
/* 834 */                     nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(h)));
/*     */ 
/*     */                     
/*     */                     h++;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } else {
/* 842 */               boolean f1 = false;
/*     */               
/* 844 */               for (int m = Game.getProvince(nProvinceID2).getPointsSize() - 1; m >= 0; m--) {
/* 845 */                 if (!f1) {
/* 846 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 847 */                     if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 848 */                       Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/* 849 */                       f1 = true;
/*     */                       
/* 851 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 852 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/* 857 */                   boolean end = true;
/*     */                   
/* 859 */                   for (int n = 0, nSize = Game.getProvince(nProvinceID).getPointsSize(); n < nSize; n++) {
/* 860 */                     if (Game.getProvince(nProvinceID2).getPointsX(m) == Game.getProvince(nProvinceID).getPointsX(n) + Game.mapBG.getWidth() && 
/* 861 */                       Game.getProvince(nProvinceID2).getPointsY(m) == Game.getProvince(nProvinceID).getPointsY(n)) {
/* 862 */                       end = false;
/*     */                       
/* 864 */                       nPointsX.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsX(m)));
/* 865 */                       nPointsY.add(Integer.valueOf(Game.getProvince(nProvinceID2).getPointsY(m)));
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/* 870 */                   if (end) {
/*     */                     break;
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 881 */           if (found) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 887 */       for (int a = 0; a < nPointsX.size(); a++) {
/* 888 */         nPointsX.set(a, Integer.valueOf(((Integer)nPointsX.get(a)).intValue() / Game.mapBG.iMapScale));
/* 889 */         nPointsY.set(a, Integer.valueOf(((Integer)nPointsY.get(a)).intValue() / Game.mapBG.iMapScale));
/*     */       } 
/*     */       
/* 892 */       if (nProvinceID > nProvinceID2) {
/* 893 */         Game.getProvince(nProvinceID2).addProvinceBorder(nProvinceID, nPointsX, nPointsY);
/*     */       } else {
/* 895 */         Game.getProvince(nProvinceID).addProvinceBorder(nProvinceID2, nPointsX, nPointsY);
/*     */       } 
/*     */       
/* 898 */       Game.menuManager.addToast(Game.lang.get("Added") + ": [" + nProvinceID + " - " + nProvinceID2 + "]");
/* 899 */       Game.menuManager.rebuildEditorMapProvinceConnectionsList();
/*     */     } 
/*     */     
/* 902 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapProvinceConnections.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */