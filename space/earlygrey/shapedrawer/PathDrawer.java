/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.FloatArray;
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
/*     */ class PathDrawer
/*     */   extends DrawerTemplate<BatchManager>
/*     */ {
/*  19 */   private FloatArray path = new FloatArray();
/*  20 */   private FloatArray lineWidths = new FloatArray();
/*  21 */   private FloatArray tempPath = new FloatArray();
/*     */   
/*  23 */   private final Vector2 D0 = new Vector2(); private final Vector2 E0 = new Vector2();
/*     */   
/*  25 */   public static final ShapeUtils.ConstantLineWidth CONSTANT_LINE_WIDTH = new ShapeUtils.ConstantLineWidth();
/*     */   
/*     */   PathDrawer(BatchManager batchManager, AbstractShapeDrawer drawer) {
/*  28 */     super(batchManager, drawer);
/*     */   }
/*     */   
/*     */   <T extends Vector2> void path(Iterable<T> userPath, float lineWidth, JoinType joinType) {
/*  32 */     path(userPath, lineWidth, joinType, true);
/*     */   }
/*     */   
/*     */   <T extends Vector2> void path(Iterable<T> userPath, float lineWidth, JoinType joinType, boolean open) {
/*  36 */     for (Vector2 v : userPath) {
/*  37 */       this.tempPath.add(v.x, v.y);
/*     */     }
/*     */     
/*  40 */     path(this.tempPath.items, 0, this.tempPath.size, lineWidth, joinType, open);
/*  41 */     this.tempPath.clear();
/*     */   }
/*     */   
/*     */   <T extends Vector2> void path2(Iterable<T> userPath, float lineWidth, JoinType joinType, boolean open, float offsetX, float offsetY) {
/*  45 */     for (Vector2 v : userPath) {
/*  46 */       this.path.add(v.x + offsetX, v.y + offsetY);
/*     */     }
/*     */     
/*  49 */     path2(CONSTANT_LINE_WIDTH.width(lineWidth), joinType, open);
/*     */   }
/*     */ 
/*     */   
/*     */   <T extends Vector2> void path2_Double(Iterable<T> userPath, float offsetX, float offsetY) {
/*  54 */     for (Vector2 v : userPath) {
/*  55 */       this.path.add(v.x + offsetX, v.y + offsetY);
/*     */     }
/*     */   }
/*     */   
/*     */   <T extends Vector2> void path2_Double2(float lineWidth, JoinType joinType, boolean open) {
/*  60 */     path2_Double(CONSTANT_LINE_WIDTH.width(lineWidth), joinType, open);
/*     */   }
/*     */   
/*     */   public void path2_Double2_End() {
/*  64 */     this.path.clear();
/*     */   }
/*     */   
/*     */   <T extends Vector2> void path(Iterable<T> userPath, JoinType joinType, boolean open, ShapeUtils.LineWidthFunction lineWidth) {
/*  68 */     for (Vector2 v : userPath) {
/*  69 */       this.tempPath.add(v.x, v.y);
/*     */     }
/*     */     
/*  72 */     path(this.tempPath.items, 0, this.tempPath.size, lineWidth, joinType, open);
/*  73 */     this.tempPath.clear();
/*     */   }
/*     */   
/*     */   void path(FloatArray userPath, ShapeUtils.LineWidthFunction lineWidth, JoinType joinType, boolean open) {
/*  77 */     path(userPath.items, 0, userPath.size, lineWidth, joinType, open);
/*     */   }
/*     */   
/*     */   void path(float[] userPath, float lineWidth, JoinType joinType) {
/*  81 */     path(userPath, 0, userPath.length, lineWidth, joinType);
/*     */   }
/*     */   
/*     */   void path(float[] userPath, float lineWidth, JoinType joinType, boolean open) {
/*  85 */     path(userPath, 0, userPath.length, lineWidth, joinType, open);
/*     */   }
/*     */   
/*     */   void path(float[] userPath, int start, int end, float lineWidth, JoinType joinType) {
/*  89 */     path(userPath, start, end, lineWidth, joinType, true);
/*     */   }
/*     */   
/*     */   void path(float[] userPath, int start, int end, float lineWidth, JoinType joinType, boolean open) {
/*  93 */     path(userPath, start, end, CONSTANT_LINE_WIDTH.width(lineWidth), joinType, open);
/*     */   }
/*     */   
/*     */   void path(float[] userPath, int start, int end, ShapeUtils.LineWidthFunction lineWidth, JoinType joinType, boolean open) {
/*  97 */     path(userPath, start, end, lineWidth, joinType, open, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   void path(float[] userPath, int start, int end, ShapeUtils.LineWidthFunction lineWidth, JoinType joinType, boolean open, float offsetX, float offsetY, float scaleX, float scaleY) {
/* 102 */     if (userPath.length < 4) {
/*     */       return;
/*     */     }
/* 105 */     this.path.add(userPath[start] + offsetX);
/* 106 */     this.path.add(userPath[start + 1] + offsetY);
/* 107 */     for (int i = start + 2; i < end; i += 2) {
/* 108 */       if (!ShapeUtils.epsilonEquals(userPath[i - 2], userPath[i]) || !ShapeUtils.epsilonEquals(userPath[i - 1], userPath[i + 1])) {
/* 109 */         this.path.add(offsetX + scaleX * userPath[i], offsetY + scaleY * userPath[i + 1]);
/*     */       }
/*     */     } 
/* 112 */     if (this.path.size < 4) {
/* 113 */       this.path.clear();
/*     */       return;
/*     */     } 
/* 116 */     if (this.path.size == 4) {
/* 117 */       this.drawer.lineDrawer.line(this.path.items[0], this.path.items[1], this.path.items[2], this.path.items[3], lineWidth.getWidth(0, 0.0F), lineWidth.getWidth(1, 1.0F), false);
/* 118 */       this.path.clear();
/*     */       return;
/*     */     } 
/* 121 */     setLineWidths(this.path.items, this.path.size / 2, lineWidth);
/* 122 */     boolean wasCaching = this.batchManager.startCaching();
/* 123 */     if (joinType == JoinType.NONE) {
/* 124 */       drawPathNoJoin(open);
/*     */     } else {
/* 126 */       drawPathWithJoin(open, (joinType == JoinType.POINTY));
/*     */     } 
/* 128 */     if (!wasCaching) this.batchManager.endCaching(); 
/* 129 */     this.path.clear();
/* 130 */     this.lineWidths.clear();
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
/*     */   
/*     */   void path2(ShapeUtils.LineWidthFunction lineWidth, JoinType joinType, boolean open) {
/* 148 */     if (this.path.size < 4) {
/* 149 */       this.path.clear();
/*     */       return;
/*     */     } 
/* 152 */     if (this.path.size == 4) {
/* 153 */       this.drawer.lineDrawer.line(this.path.items[0], this.path.items[1], this.path.items[2], this.path.items[3], lineWidth.getWidth(0, 0.0F), lineWidth.getWidth(1, 1.0F), false);
/* 154 */       this.path.clear();
/*     */       return;
/*     */     } 
/* 157 */     setLineWidths(this.path.items, this.path.size / 2, lineWidth);
/* 158 */     boolean wasCaching = this.batchManager.startCaching();
/* 159 */     if (joinType == JoinType.NONE) {
/* 160 */       drawPathNoJoin(open);
/*     */     } else {
/* 162 */       drawPathWithJoin(open, (joinType == JoinType.POINTY));
/*     */     } 
/* 164 */     if (!wasCaching) this.batchManager.endCaching(); 
/* 165 */     this.path.clear();
/* 166 */     this.lineWidths.clear();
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
/*     */   void path2_Double(ShapeUtils.LineWidthFunction lineWidth, JoinType joinType, boolean open) {
/* 182 */     if (this.path.size < 4) {
/*     */       return;
/*     */     }
/*     */     
/* 186 */     if (this.path.size == 4) {
/* 187 */       this.drawer.lineDrawer.line(this.path.items[0], this.path.items[1], this.path.items[2], this.path.items[3], lineWidth.getWidth(0, 0.0F), lineWidth.getWidth(1, 1.0F), false);
/*     */       
/*     */       return;
/*     */     } 
/* 191 */     setLineWidths(this.path.items, this.path.size / 2, lineWidth);
/* 192 */     boolean wasCaching = this.batchManager.startCaching();
/* 193 */     if (joinType == JoinType.NONE) {
/* 194 */       drawPathNoJoin(open);
/*     */     } else {
/* 196 */       drawPathWithJoin(open, (joinType == JoinType.POINTY));
/*     */     } 
/* 198 */     if (!wasCaching) this.batchManager.endCaching();
/*     */     
/* 200 */     this.lineWidths.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void drawPathNoJoin(boolean open) {
/* 206 */     for (int i = 0; i < this.path.size - 2; i += 2) {
/* 207 */       this.drawer.lineDrawer.pushLine(this.path.get(i), this.path.get(i + 1), this.path.get(i + 2), this.path.get(i + 3), this.lineWidths.get(i / 2), this.lineWidths.get(i / 2 + 1), false);
/*     */     }
/* 209 */     if (!open) {
/* 210 */       this.drawer.lineDrawer.pushLine(this.path.get(this.path.size - 2), this.path.get(this.path.size - 1), this.path.get(0), this.path.get(1), this.lineWidths.get(this.lineWidths.size - 1), this.lineWidths.get(0), false);
/*     */     }
/*     */   }
/*     */   
/*     */   private void setLineWidths(float[] path, int size, ShapeUtils.LineWidthFunction lineWidth) {
/* 215 */     if (lineWidth == CONSTANT_LINE_WIDTH) {
/* 216 */       float w = lineWidth.getWidth(0, 0.0F);
/* 217 */       for (int j = 0; j < size; j++) {
/* 218 */         this.lineWidths.add(w);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 223 */     float totalPathLength = ShapeUtils.pathLength(path);
/* 224 */     float lengthDrawn = 0.0F;
/* 225 */     for (int i = 0; i < size - 1; i++) {
/* 226 */       float t = lengthDrawn / totalPathLength;
/* 227 */       this.lineWidths.add(lineWidth.getWidth(i, t));
/* 228 */       lengthDrawn += Vector2.dst(path[2 * i], path[2 * i + 1], path[2 * i + 2], path[2 * i + 3]);
/*     */     } 
/* 230 */     this.lineWidths.add(lineWidth.getWidth(size - 1, 1.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawPathWithJoin(boolean open, boolean pointyJoin) {
/* 235 */     float x3, y3, x4, y4, c = this.batchManager.floatBits;
/*     */     
/* 237 */     this.batchManager.ensureSpaceForQuad();
/*     */     
/* 239 */     int i = 2;
/*     */     
/* 241 */     int vertexIndex = i / 2;
/*     */     
/* 243 */     float halfWidthA = this.lineWidths.get(vertexIndex - 1) / 2.0F;
/* 244 */     float halfWidthB = this.lineWidths.get(vertexIndex) / 2.0F;
/*     */     
/* 246 */     A.set(this.path.get(i - 2), this.path.get(i - 1));
/* 247 */     B.set(this.path.get(i), this.path.get(i + 1));
/* 248 */     C.set(this.path.get(i + 2), this.path.get(i + 3));
/*     */     
/* 250 */     if (pointyJoin) {
/* 251 */       Joiner.preparePointyJoin(A, B, C, D, E, halfWidthB);
/*     */     } else {
/* 253 */       Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthB, false);
/*     */     } 
/* 255 */     vert3(D);
/* 256 */     vert4(E);
/*     */     
/* 258 */     Joiner.prepareFlatEndpoint(this.path.get(2), this.path.get(3), this.path.get(0), this.path.get(1), D, E, halfWidthA);
/* 259 */     vert1(E);
/* 260 */     vert2(D);
/*     */ 
/*     */     
/* 263 */     if (pointyJoin) {
/* 264 */       x3 = x3();
/* 265 */       y3 = y3();
/* 266 */       x4 = x4();
/* 267 */       y4 = y4();
/*     */     } else {
/* 269 */       Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthB, true);
/* 270 */       x3 = D.x;
/* 271 */       y3 = D.y;
/* 272 */       x4 = E.x;
/* 273 */       y4 = E.y;
/*     */     } 
/* 275 */     color(c, c, c, c);
/* 276 */     this.batchManager.pushQuad();
/* 277 */     if (!pointyJoin) drawSmoothJoinFill(A, B, C, D, E, halfWidthB); 
/* 278 */     this.batchManager.ensureSpaceForQuad();
/* 279 */     vert1(x4, y4);
/* 280 */     vert2(x3, y3);
/*     */     
/* 282 */     int pSize = this.path.size - 2;
/*     */     
/* 284 */     if (pointyJoin) {
/* 285 */       for (i = 4; i < pSize; i += 2) {
/* 286 */         A.set(this.path.get(i - 2), this.path.get(i - 1));
/* 287 */         B.set(this.path.get(i), this.path.get(i + 1));
/* 288 */         C.set(this.path.get(i + 2), this.path.get(i + 3));
/*     */         
/* 290 */         Joiner.preparePointyJoin(A, B, C, D, E, halfWidthB);
/* 291 */         vert3(D);
/* 292 */         vert4(E);
/*     */         
/* 294 */         x3 = x3();
/* 295 */         y3 = y3();
/* 296 */         x4 = x4();
/* 297 */         y4 = y4();
/* 298 */         color(c, c, c, c);
/* 299 */         this.batchManager.pushQuad();
/* 300 */         this.batchManager.ensureSpaceForQuad();
/* 301 */         vert1(x4, y4);
/* 302 */         vert2(x3, y3);
/*     */       } 
/*     */     } else {
/*     */       
/* 306 */       for (i = 4; i < pSize; i += 2) {
/* 307 */         A.set(this.path.get(i - 2), this.path.get(i - 1));
/* 308 */         B.set(this.path.get(i), this.path.get(i + 1));
/* 309 */         C.set(this.path.get(i + 2), this.path.get(i + 3));
/*     */         
/* 311 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthB, false);
/* 312 */         vert3(D);
/* 313 */         vert4(E);
/*     */         
/* 315 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthB, true);
/* 316 */         x3 = D.x;
/* 317 */         y3 = D.y;
/* 318 */         x4 = E.x;
/* 319 */         y4 = E.y;
/* 320 */         color(c, c, c, c);
/* 321 */         this.batchManager.pushQuad();
/* 322 */         drawSmoothJoinFill(A, B, C, D, E, halfWidthB);
/* 323 */         this.batchManager.ensureSpaceForQuad();
/* 324 */         vert1(x4, y4);
/* 325 */         vert2(x3, y3);
/*     */       } 
/*     */     } 
/*     */     
/* 329 */     float halfWidthEnd = this.lineWidths.get(this.lineWidths.size - 1) / 2.0F;
/*     */ 
/*     */     
/* 332 */     Joiner.prepareFlatEndpoint(B, C, D, E, halfWidthEnd);
/* 333 */     vert3(E);
/* 334 */     vert4(D);
/* 335 */     color(c, c, c, c);
/* 336 */     this.batchManager.pushQuad();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void drawPathWithJoin_Org(boolean open, boolean pointyJoin) {
/* 342 */     float c = this.batchManager.floatBits;
/*     */     
/* 344 */     this.batchManager.ensureSpaceForQuad();
/*     */     
/* 346 */     for (int i = 2; i < this.path.size - 2; i += 2) {
/* 347 */       float x3, y3, x4, y4; int vertexIndex = i / 2;
/*     */       
/* 349 */       float halfWidthA = this.lineWidths.get(vertexIndex - 1) / 2.0F, halfWidthB = this.lineWidths.get(vertexIndex) / 2.0F;
/*     */       
/* 351 */       A.set(this.path.get(i - 2), this.path.get(i - 1));
/* 352 */       B.set(this.path.get(i), this.path.get(i + 1));
/* 353 */       C.set(this.path.get(i + 2), this.path.get(i + 3));
/*     */       
/* 355 */       if (pointyJoin) {
/* 356 */         Joiner.preparePointyJoin(A, B, C, D, E, halfWidthB);
/*     */       } else {
/* 358 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthB, false);
/*     */       } 
/* 360 */       vert3(D);
/* 361 */       vert4(E);
/*     */       
/* 363 */       if (i == 2) {
/* 364 */         if (open) {
/* 365 */           Joiner.prepareFlatEndpoint(this.path.get(2), this.path.get(3), this.path.get(0), this.path.get(1), D, E, halfWidthA);
/* 366 */           vert1(E);
/* 367 */           vert2(D);
/*     */         } else {
/* 369 */           vec1.set(this.path.get(this.path.size - 2), this.path.get(this.path.size - 1));
/* 370 */           if (pointyJoin) {
/* 371 */             Joiner.preparePointyJoin(vec1, A, B, this.D0, this.E0, halfWidthA);
/*     */           } else {
/* 373 */             Joiner.prepareSmoothJoin(vec1, A, B, this.D0, this.E0, halfWidthA, true);
/*     */           } 
/* 375 */           vert1(this.E0);
/* 376 */           vert2(this.D0);
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 381 */       if (pointyJoin) {
/* 382 */         x3 = x3();
/* 383 */         y3 = y3();
/* 384 */         x4 = x4();
/* 385 */         y4 = y4();
/*     */       } else {
/* 387 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthB, true);
/* 388 */         x3 = D.x;
/* 389 */         y3 = D.y;
/* 390 */         x4 = E.x;
/* 391 */         y4 = E.y;
/*     */       } 
/* 393 */       color(c, c, c, c);
/* 394 */       this.batchManager.pushQuad();
/* 395 */       if (!pointyJoin) drawSmoothJoinFill(A, B, C, D, E, halfWidthB); 
/* 396 */       this.batchManager.ensureSpaceForQuad();
/* 397 */       vert1(x4, y4);
/* 398 */       vert2(x3, y3);
/*     */     } 
/*     */     
/* 401 */     float halfWidthEnd = this.lineWidths.get(this.lineWidths.size - 1) / 2.0F;
/*     */     
/* 403 */     if (open) {
/*     */       
/* 405 */       Joiner.prepareFlatEndpoint(B, C, D, E, halfWidthEnd);
/* 406 */       vert3(E);
/* 407 */       vert4(D);
/* 408 */       color(c, c, c, c);
/* 409 */       this.batchManager.pushQuad();
/*     */     } else {
/* 411 */       float halfWidthStart = this.lineWidths.get(0) / 2.0F;
/* 412 */       if (pointyJoin) {
/*     */         
/* 414 */         A.set(this.path.get(0), this.path.get(1));
/* 415 */         Joiner.preparePointyJoin(B, C, A, D, E, halfWidthEnd);
/* 416 */         vert3(D);
/* 417 */         vert4(E);
/* 418 */         color(c, c, c, c);
/* 419 */         this.batchManager.pushQuad();
/*     */ 
/*     */         
/* 422 */         this.batchManager.ensureSpaceForQuad();
/* 423 */         vert1(D);
/* 424 */         vert2(E);
/* 425 */         vert3(this.E0);
/* 426 */         vert4(this.D0);
/* 427 */         color(c, c, c, c);
/* 428 */         this.batchManager.pushQuad();
/*     */       } else {
/*     */         
/* 431 */         A.set(B);
/* 432 */         B.set(C);
/* 433 */         C.set(this.path.get(0), this.path.get(1));
/* 434 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthEnd, false);
/* 435 */         vert3(D);
/* 436 */         vert4(E);
/* 437 */         color(c, c, c, c);
/* 438 */         this.batchManager.pushQuad();
/* 439 */         drawSmoothJoinFill(A, B, C, D, E, halfWidthEnd);
/*     */ 
/*     */         
/* 442 */         this.batchManager.ensureSpaceForQuad();
/* 443 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfWidthEnd, true);
/* 444 */         vert3(E);
/* 445 */         vert4(D);
/* 446 */         A.set(this.path.get(2), this.path.get(3));
/* 447 */         Joiner.prepareSmoothJoin(B, C, A, D, E, halfWidthStart, false);
/* 448 */         vert1(D);
/* 449 */         vert2(E);
/* 450 */         color(c, c, c, c);
/* 451 */         this.batchManager.pushQuad();
/* 452 */         drawSmoothJoinFill(B, C, A, D, E, halfWidthStart);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\PathDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */