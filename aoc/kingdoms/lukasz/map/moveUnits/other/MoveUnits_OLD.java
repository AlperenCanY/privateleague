/*     */ package aoc.kingdoms.lukasz.map.moveUnits.other;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ public class MoveUnits_OLD
/*     */ {
/*  21 */   protected List<Integer> lRoute = new ArrayList<>();
/*  22 */   protected int iRouteSize = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public String key;
/*     */ 
/*     */   
/*  29 */   protected List<Integer> iWidth = new ArrayList<>();
/*  30 */   protected List<Integer> fAngle = new ArrayList<>();
/*     */   
/*  32 */   public long lMovingTime = 0L;
/*  33 */   public float fMovingPercentage = 0.0F;
/*     */   
/*  35 */   public int moveLineSrcX = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public MoveUnits_OLD(int nCivID, int iFromProvinceID, int iToProvinceID, String key) {
/*  40 */     this.key = key;
/*     */     
/*  42 */     buildRoute(nCivID, iFromProvinceID, iToProvinceID);
/*     */     
/*  44 */     buildMoveUnitsLine();
/*     */     
/*  46 */     int armyID = Game.getProvince(iFromProvinceID).getArmyKeyID(key);
/*     */     
/*  48 */     if (armyID >= 0) {
/*  49 */       (Game.getProvince(iFromProvinceID).getArmy(armyID)).iShiftX = Game.getProvince(iFromProvinceID).getArmy(armyID).defaultShiftX();
/*  50 */       (Game.getProvince(iFromProvinceID).getArmy(armyID)).iShiftY = Game.getProvince(iFromProvinceID).getArmy(armyID).defaultShiftY();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected boolean buildRoute(int nCivID, int fromProvinceID, int toProvinceID) {
/*  55 */     this.lRoute.clear();
/*     */     
/*  57 */     if (fromProvinceID < 0 || toProvinceID < 0 || Game.getProvince(toProvinceID).getWasteland() >= 0) {
/*  58 */       return false;
/*     */     }
/*     */     
/*  61 */     if (!Game.getProvince(fromProvinceID).getSeaProvince())
/*     */     {
/*  63 */       if (Game.getProvince(fromProvinceID).getNeighboringProvincesSize() == 0)
/*     */       {
/*  65 */         if (Game.getProvince(fromProvinceID).getLevelOfPort() <= 0)
/*     */         {
/*  67 */           return false;
/*     */         }
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*  73 */     List<Integer> was = new ArrayList<>();
/*  74 */     was.add(Integer.valueOf(fromProvinceID));
/*  75 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  76 */       (Game.getProvince(i)).was = false;
/*     */     }
/*  78 */     (Game.getProvince(fromProvinceID)).was = true;
/*     */     
/*  80 */     List<Integer> in = new ArrayList<>();
/*  81 */     List<List<Integer>> inPath = new ArrayList<>();
/*     */     int j;
/*  83 */     for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringProvincesSize(); j++) {
/*  84 */       if (canBeUsedInPath(nCivID, Game.getProvince(fromProvinceID).getNeighboringProvinces(j), isFriendlyProvince(nCivID, toProvinceID), toProvinceID)) {
/*  85 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*     */         
/*  87 */         List<Integer> tP = new ArrayList<>();
/*  88 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*  89 */         inPath.add(tP);
/*     */         
/*  91 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*  92 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID())).was = true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  97 */     if (!Game.getProvince(fromProvinceID).getSeaProvince() && Game.getProvince(fromProvinceID).getLevelOfPort() > 0) {
/*  98 */       for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringSeaProvincesSize(); j++) {
/*  99 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */         
/* 101 */         List<Integer> tP = new ArrayList<>();
/* 102 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 103 */         inPath.add(tP);
/*     */         
/* 105 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 106 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID())).was = true;
/*     */       } 
/*     */     }
/*     */     
/* 110 */     buildPath(nCivID, was, in, inPath, fromProvinceID, toProvinceID);
/*     */     
/* 112 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean isFriendlyProvince(int nCivID, int toProvinceID) {
/* 123 */     return true;
/*     */   }
/*     */   
/*     */   protected static boolean canBeUsedInPath(int nCivID, int nProvinceID, boolean moveToFriendlyProvince, int toProvinceID) {
/* 127 */     if (Game.getProvince(nProvinceID).getWasteland() >= 0) {
/* 128 */       return false;
/*     */     }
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
/* 156 */     return true;
/*     */   }
/*     */   
/*     */   protected boolean buildPath(int nCivID, List<Integer> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingFor) {
/* 160 */     List<Integer> nIN = new ArrayList<>();
/* 161 */     List<List<Integer>> nINPath = new ArrayList<>();
/*     */     int i;
/* 163 */     for (i = 0; i < in.size(); i++) {
/* 164 */       if (Game.getProvince(((Integer)in.get(i)).intValue()).getProvinceID() == lookingFor) {
/* 165 */         setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 166 */         clearWas(was);
/* 167 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 171 */     for (i = 0; i < in.size(); i++) {
/* 172 */       int j; for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize(); j++) {
/* 173 */         if (canBeUsedInPath(nCivID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), isFriendlyProvince(nCivID, lookingFor), lookingFor) && !(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).was) {
/* 174 */           if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/* 175 */             setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 176 */             clearWas(was);
/* 177 */             return true;
/*     */           } 
/*     */           
/* 180 */           nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 181 */           List<Integer> tPL = new ArrayList<>();
/* 182 */           for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 183 */             tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */           }
/* 185 */           tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           
/* 187 */           nINPath.add(tPL);
/*     */           
/* 189 */           (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).was = true;
/* 190 */           was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 196 */       if (!Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince() && Game.getProvince(((Integer)in.get(i)).intValue()).getLevelOfPort() > 0) {
/* 197 */         for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize(); j++) {
/* 198 */           if (!(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).was) {
/* 199 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 200 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 201 */               clearWas(was);
/* 202 */               return true;
/*     */             } 
/*     */             
/* 205 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 206 */             List<Integer> tPL = new ArrayList<>();
/* 207 */             for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 208 */               tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */             }
/* 210 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             
/* 212 */             nINPath.add(tPL);
/*     */             
/* 214 */             (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).was = true;
/* 215 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 224 */       return buildPath(nCivID, was, nIN, nINPath, from, lookingFor);
/* 225 */     } catch (StackOverflowError ex) {
/* 226 */       clearWas(was);
/* 227 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void clearWas(List<Integer> was) {
/* 232 */     for (int i = was.size() - 1; i >= 0; i--) {
/* 233 */       (Game.getProvince(((Integer)was.get(i)).intValue())).was = false;
/*     */     }
/*     */   }
/*     */   
/*     */   protected final void setPath(int p1, int p2, List<Integer> lPath, int toProvinceID, int fromProvinceID) {
/* 238 */     this.lRoute.add(Integer.valueOf(fromProvinceID));
/*     */     
/* 240 */     for (int i = 0; i < lPath.size(); i++) {
/* 241 */       this.lRoute.add(lPath.get(i));
/*     */     }
/* 243 */     if (toProvinceID != ((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()) {
/* 244 */       this.lRoute.add(Integer.valueOf(toProvinceID));
/*     */     }
/*     */     
/* 247 */     this.iRouteSize = this.lRoute.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, float nScale) {
/* 253 */     this.fMovingPercentage += (float)(CFG.currentTimeMillis - this.lMovingTime) / 15000.0F;
/* 254 */     this.lMovingTime = CFG.currentTimeMillis;
/*     */     
/* 256 */     if (this.fMovingPercentage >= 1.0F) {
/* 257 */       this.fMovingPercentage = 1.0F;
/*     */     }
/*     */     
/* 260 */     int armyID = Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getArmyKeyID(this.key);
/*     */     
/* 262 */     if (armyID >= 0) {
/* 263 */       (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getArmy(armyID)).iShiftX_Scaled = (int)((Game.getProvince(((Integer)this.lRoute.get(1)).intValue()).getCenterX() - Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCenterX()) * this.fMovingPercentage);
/* 264 */       (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getArmy(armyID)).iShiftY_Scaled = (int)((Game.getProvince(((Integer)this.lRoute.get(1)).intValue()).getCenterY() - Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCenterY()) * this.fMovingPercentage);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 269 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/*     */     
/* 271 */     ImageManager.getImage(Images.moveLine).draw2(oSB, CFG.rotateXMoveUnits[((Integer)this.fAngle
/* 272 */           .get(0)).intValue()] + (int)(((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale), CFG.rotateYMoveUnits[((Integer)this.fAngle
/* 273 */           .get(0)).intValue()] + (int)(((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY + Game.mapCoords.getPosY()) * nScale), 
/*     */         
/* 275 */         (int)(((Integer)this.iWidth.get(0)).intValue() * nScale), 
/* 276 */         ImageManager.getImage(Images.moveLine).getHeight(), ((Integer)this.fAngle
/*     */         
/* 278 */         .get(0)).intValue(), true, false);
/*     */     
/* 280 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/*     */     
/* 282 */     int tempWidth = (int)(((Integer)this.iWidth.get(0)).intValue() * this.fMovingPercentage * nScale);
/*     */     
/* 284 */     ImageManager.getImage(Images.moveLine).draw2(oSB, CFG.rotateXMoveUnits[((Integer)this.fAngle
/* 285 */           .get(0)).intValue()] + (int)(((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale), CFG.rotateYMoveUnits[((Integer)this.fAngle
/* 286 */           .get(0)).intValue()] + (int)(((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY + Game.mapCoords.getPosY()) * nScale), tempWidth, 
/*     */ 
/*     */         
/* 289 */         ImageManager.getImage(Images.moveLine).getHeight(), ((Integer)this.fAngle
/*     */         
/* 291 */         .get(0)).intValue(), true, false, 
/* 292 */         (int)(((Integer)this.iWidth.get(0)).intValue() * nScale - tempWidth));
/*     */ 
/*     */     
/* 295 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/* 296 */     for (int i = 1; i < this.iRouteSize - 1; i++) {
/* 297 */       Images.line_32_off1.draw2(oSB, 
/* 298 */           (int)(((Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getTranslateProvincePosX()) * nScale), 
/* 299 */           (int)(((Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY + Game.mapCoords.getPosY()) * nScale), 
/*     */           
/* 301 */           (int)(((Integer)this.iWidth.get(i)).intValue() * nScale), Images.line_32_off1
/* 302 */           .getHeight(), ((Integer)this.fAngle
/*     */           
/* 304 */           .get(i)).intValue(), true, false, ++this.moveLineSrcX);
/*     */     }
/*     */     
/* 307 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void buildMoveUnitsLine() {
/*     */     try {
/* 314 */       for (int i = 0; i < this.iRouteSize - 1; i++) {
/* 315 */         this.iWidth.add(Integer.valueOf((int)Math.ceil(Math.sqrt((((Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue()).getTranslateProvincePosX() - (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getTranslateProvincePosX()) * ((Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue()).getTranslateProvincePosX() - (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getTranslateProvincePosX()) + ((Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY - (Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue())).iCenterShiftY) * ((Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY - (Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue())).iCenterShiftY))))));
/* 316 */         this.fAngle.add(Integer.valueOf((int)(Math.atan2(((Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY - (Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue())).iCenterShiftY), (-((Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getTranslateProvincePosX()) + (Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue())).iCenterShiftX + Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue()).getTranslateProvincePosX())) * 180.0D / Math.PI)));
/*     */         
/* 318 */         if (((Integer)this.fAngle.get(i)).intValue() < 0) {
/* 319 */           this.fAngle.set(i, Integer.valueOf(((Integer)this.fAngle.get(i)).intValue() + 360));
/*     */         }
/*     */         
/* 322 */         this.fAngle.set(i, Integer.valueOf(((Integer)this.fAngle.get(i)).intValue() % 360));
/*     */       } 
/*     */       
/* 325 */       this.lMovingTime = CFG.currentTimeMillis;
/* 326 */       this.fMovingPercentage = 0.15F;
/* 327 */     } catch (IndexOutOfBoundsException ex) {
/* 328 */       CFG.exceptionStack(ex);
/* 329 */     } catch (NullPointerException ex) {
/* 330 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\other\MoveUnits_OLD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */