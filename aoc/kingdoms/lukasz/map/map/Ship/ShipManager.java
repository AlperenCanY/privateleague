/*     */ package aoc.kingdoms.lukasz.map.map.Ship;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShipManager
/*     */ {
/*  23 */   public static List<ShipLine> shipLines = new ArrayList<>();
/*  24 */   public static int shipLinesSize = 0;
/*     */   
/*  26 */   public static List<Ship2> ships = new ArrayList<>();
/*     */   
/*  28 */   public static List<List<Image>> shipImg = new ArrayList<>();
/*     */   
/*  30 */   public static int limitOfShipsAtSea = 0;
/*     */   
/*  32 */   public static List<Integer> shipsAtSea = new ArrayList<>();
/*  33 */   public static int shipsAtSeaSize = 0;
/*     */   
/*  35 */   public static List<Integer> shipsInPort = new ArrayList<>();
/*  36 */   public static int shipsInPortSize = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void update() {
/*  41 */     if (shipsAtSeaSize < limitOfShipsAtSea) {
/*  42 */       addShipAtSea();
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void addShipAtSea() {
/*  47 */     if (shipsInPortSize > 0) {
/*  48 */       int tID = Game.oR.nextInt(shipsInPortSize);
/*     */       
/*  50 */       ((Ship2)ships.get(((Integer)shipsInPort.get(tID)).intValue())).remove = false;
/*     */       
/*  52 */       shipsAtSea.add(shipsInPort.get(tID));
/*  53 */       shipsInPort.remove(tID);
/*     */       
/*  55 */       shipsAtSeaSize = shipsAtSea.size();
/*  56 */       shipsInPortSize = shipsInPort.size();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawCurrentScale(SpriteBatch oSB) {
/*     */     try {
/*  64 */       if (Game.settingsManager.SHIPS_ON_MAP > 0) {
/*  65 */         if (GameValues.ships.PAUSE_MOVE_SHIPS || Game.gameThread.play) {
/*  66 */           update();
/*     */         }
/*     */ 
/*     */         
/*  70 */         int ageGroup = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).SHIP_GROUP;
/*     */         
/*  72 */         oSB.setColor(Color.WHITE);
/*     */         
/*  74 */         for (int i = shipsAtSeaSize - 1; i >= 0; i--) {
/*  75 */           if (GameValues.ships.PAUSE_MOVE_SHIPS || Game.gameThread.play) {
/*  76 */             ((Ship2)ships.get(((Integer)shipsAtSea.get(i)).intValue())).update();
/*     */           }
/*     */           
/*  79 */           if (((Ship2)ships.get(((Integer)shipsAtSea.get(i)).intValue())).remove) {
/*  80 */             shipsInPort.add(shipsAtSea.get(i));
/*  81 */             shipsAtSea.remove(i);
/*     */             
/*  83 */             shipsAtSeaSize = shipsAtSea.size();
/*  84 */             shipsInPortSize = shipsInPort.size();
/*     */           } else {
/*     */             
/*  87 */             ((Ship2)ships.get(((Integer)shipsAtSea.get(i)).intValue())).drawCurrentScale(oSB, ageGroup);
/*     */           } 
/*     */         } 
/*     */       } 
/*  91 */     } catch (Exception ex) {
/*  92 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void draw(SpriteBatch oSB) {
/*     */     try {
/*  98 */       if (Game.settingsManager.SHIPS_ON_MAP > 0) {
/*  99 */         if (GameValues.ships.PAUSE_MOVE_SHIPS || Game.gameThread.play) {
/* 100 */           update();
/*     */         }
/*     */         
/* 103 */         int ageGroup = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).SHIP_GROUP;
/*     */         
/* 105 */         oSB.setColor(Color.WHITE);
/*     */         
/* 107 */         for (int i = shipsAtSeaSize - 1; i >= 0; i--) {
/* 108 */           if (GameValues.ships.PAUSE_MOVE_SHIPS || Game.gameThread.play) {
/* 109 */             ((Ship2)ships.get(((Integer)shipsAtSea.get(i)).intValue())).update();
/*     */           }
/*     */ 
/*     */           
/* 113 */           if (((Ship2)ships.get(((Integer)shipsAtSea.get(i)).intValue())).remove) {
/* 114 */             shipsInPort.add(shipsAtSea.get(i));
/* 115 */             shipsAtSea.remove(i);
/*     */             
/* 117 */             shipsAtSeaSize = shipsAtSea.size();
/* 118 */             shipsInPortSize = shipsInPort.size();
/*     */           } else {
/*     */             
/* 121 */             ((Ship2)ships.get(((Integer)shipsAtSea.get(i)).intValue())).draw(oSB, ageGroup);
/*     */           } 
/*     */         } 
/*     */       } 
/* 125 */     } catch (Exception ex) {
/* 126 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadShipLines() {
/*     */     try {
/* 134 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "Lines_Sea.txt").exists()) {
/* 135 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "Lines_Sea.txt");
/* 136 */         String text = file.readString();
/*     */         
/* 138 */         String[] allLines = text.split("\n");
/*     */         
/*     */         try {
/* 141 */           if (allLines.length > 0) {
/* 142 */             for (int j = (allLines[0].length() > 0) ? 0 : 1; j < allLines.length; j += 2) {
/* 143 */               String[] lineX = allLines[j].split(";");
/* 144 */               String[] lineY = allLines[j + 1].split(";");
/*     */               
/* 146 */               ShipLine nShipLine = new ShipLine();
/*     */               
/* 148 */               for (int k = 0; k < lineX.length; k++) {
/* 149 */                 nShipLine.addNewPoint_Just(Integer.parseInt(lineX[k]) * Game.mapBG.iMapScale, Integer.parseInt(lineY[k]) * Game.mapBG.iMapScale);
/*     */               }
/*     */               
/* 152 */               nShipLine.buildData();
/*     */               
/* 154 */               addShipLine(nShipLine);
/*     */             } 
/*     */           }
/* 157 */         } catch (Exception ex) {
/* 158 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 161 */     } catch (Exception ex) {
/* 162 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 166 */       for (int a = 0; a < GameValues.ships.SHIP_AGES; a++) {
/* 167 */         List<Image> tImages = new ArrayList<>();
/*     */         
/* 169 */         for (int j = 0; j < GameValues.ships.SHIP_IMAGES; j++) {
/* 170 */           tImages.add(new Image(ImageManager.loadTexture("gfx/map/ship_" + a + "_" + j + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat));
/*     */         }
/*     */         
/* 173 */         shipImg.add(tImages);
/*     */       } 
/* 175 */     } catch (Exception ex) {
/* 176 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 179 */     for (int i = 0; i < shipLinesSize; i++) {
/* 180 */       ships.add(new Ship2(i));
/* 181 */       shipsInPort.add(Integer.valueOf(i));
/*     */     } 
/*     */     
/* 184 */     shipsInPortSize = shipsInPort.size();
/*     */     
/* 186 */     updateLimitOfShipsAtSea();
/*     */   }
/*     */   
/*     */   public static final void loadShipLines_Provinces() {
/* 190 */     int paddingCheck = 2 * Game.mapBG.iMapScale;
/*     */     int i;
/* 192 */     for (i = 0; i < shipLinesSize; i++) {
/* 193 */       for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 194 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() && 
/* 195 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY())
/*     */         {
/* 197 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX(), ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY())) {
/* 198 */             ((ShipLine)shipLines.get(i)).fromProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 203 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() + paddingCheck && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() + paddingCheck && 
/* 204 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY())
/*     */         {
/* 206 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() + paddingCheck, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY())) {
/* 207 */             ((ShipLine)shipLines.get(i)).fromProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 212 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() - paddingCheck && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() - paddingCheck && 
/* 213 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY())
/*     */         {
/* 215 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() - paddingCheck, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY())) {
/* 216 */             ((ShipLine)shipLines.get(i)).fromProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/*     */         
/* 222 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() && 
/* 223 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() + paddingCheck && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() + paddingCheck)
/*     */         {
/* 225 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX(), ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() + paddingCheck)) {
/* 226 */             ((ShipLine)shipLines.get(i)).fromProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 231 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX() && 
/* 232 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() - paddingCheck && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() - paddingCheck)
/*     */         {
/* 234 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosX(), ((Point_XY)((ShipLine)shipLines.get(i)).points.get(0)).getPosY() - paddingCheck)) {
/* 235 */             ((ShipLine)shipLines.get(i)).fromProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 242 */     for (i = 0; i < shipLinesSize; i++) {
/* 243 */       for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 244 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() && 
/* 245 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY())
/*     */         {
/* 247 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX(), ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY())) {
/* 248 */             ((ShipLine)shipLines.get(i)).toProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 253 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() + paddingCheck && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() + paddingCheck && 
/* 254 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY())
/*     */         {
/* 256 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() + paddingCheck, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY())) {
/* 257 */             ((ShipLine)shipLines.get(i)).toProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 262 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() - paddingCheck && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() - paddingCheck && 
/* 263 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY())
/*     */         {
/* 265 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() - paddingCheck, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY())) {
/* 266 */             ((ShipLine)shipLines.get(i)).toProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/*     */         
/* 272 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() && 
/* 273 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() + paddingCheck && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() + paddingCheck)
/*     */         {
/* 275 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX(), ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() + paddingCheck)) {
/* 276 */             ((ShipLine)shipLines.get(i)).toProvinceID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 281 */         if (Game.getProvince(j).getMinX() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() && Game.getProvince(j).getMaxX() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX() && 
/* 282 */           Game.getProvince(j).getMinY() <= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() - paddingCheck && Game.getProvince(j).getMaxY() >= ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() - paddingCheck)
/*     */         {
/* 284 */           if (Game.pathContains(j, ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosX(), ((Point_XY)((ShipLine)shipLines.get(i)).points.get(((ShipLine)shipLines.get(i)).pointsSize - 1)).getPosY() - paddingCheck)) {
/* 285 */             ((ShipLine)shipLines.get(i)).toProvinceID = j;
/*     */             break;
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void addShipLine(ShipLine nShipLine) {
/* 296 */     shipLines.add(nShipLine);
/* 297 */     shipLinesSize = shipLines.size();
/*     */   }
/*     */   
/*     */   public static final void updateLimitOfShipsAtSea() {
/* 301 */     limitOfShipsAtSea = (int)Math.min(shipLinesSize, Game.settingsManager.SHIPS_ON_MAP / 100.0F * shipLinesSize);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Ship\ShipManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */