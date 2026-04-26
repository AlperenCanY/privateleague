/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class DrawerTemplate<T extends BatchManager>
/*     */ {
/*  15 */   static final Vector2 A = new Vector2(), B = new Vector2(), C = new Vector2(), D = new Vector2(), E = new Vector2(), dir = new Vector2();
/*  16 */   static final Vector2 vec1 = new Vector2();
/*     */   
/*     */   final AbstractShapeDrawer drawer;
/*     */   final T batchManager;
/*     */   
/*     */   DrawerTemplate(T batchManager, AbstractShapeDrawer drawer) {
/*  22 */     this.drawer = drawer;
/*  23 */     this.batchManager = batchManager;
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
/*     */   void drawSmoothJoinFill(Vector2 A, Vector2 B, Vector2 C, Vector2 D, Vector2 E, float halfLineWidth) {
/*  35 */     this.batchManager.ensureSpaceForTriangle();
/*  36 */     boolean bendsLeft = Joiner.prepareSmoothJoin(A, B, C, D, E, halfLineWidth, false);
/*  37 */     vert1(bendsLeft ? E : D);
/*  38 */     vert2(bendsLeft ? D : E);
/*  39 */     bendsLeft = Joiner.prepareSmoothJoin(A, B, C, D, E, halfLineWidth, true);
/*  40 */     vert3(bendsLeft ? E : D);
/*  41 */     float c = ((BatchManager)this.batchManager).floatBits;
/*  42 */     color(c, c, c);
/*  43 */     this.batchManager.pushTriangle();
/*     */   }
/*     */   
/*     */   void drawSmoothJoinFill(Vector2 A, Vector2 B, Vector2 C, Vector2 D, Vector2 E, Vector2 offset, float cos, float sin, float halfLineWidth) {
/*  47 */     this.batchManager.ensureSpaceForTriangle();
/*  48 */     boolean bendsLeft = Joiner.prepareSmoothJoin(A, B, C, D, E, halfLineWidth, false);
/*  49 */     Vector2 V1 = bendsLeft ? E : D, V2 = bendsLeft ? D : E;
/*  50 */     vert1(V1.x * cos - V1.y * sin + offset.x, V1.x * sin + V1.y * cos + offset.y);
/*  51 */     vert2(V2.x * cos - V2.y * sin + offset.x, V2.x * sin + V2.y * cos + offset.y);
/*  52 */     bendsLeft = Joiner.prepareSmoothJoin(A, B, C, D, E, halfLineWidth, true);
/*  53 */     Vector2 V3 = bendsLeft ? E : D;
/*  54 */     float x = V3.x * cos - V3.y * sin + offset.x, y = V3.x * sin + V3.y * cos + offset.y;
/*  55 */     vert3(x, y);
/*  56 */     float c = ((BatchManager)this.batchManager).floatBits;
/*  57 */     color(c, c, c);
/*  58 */     this.batchManager.pushTriangle();
/*     */   }
/*     */ 
/*     */   
/*     */   void x1(float x1) {
/*  63 */     this.batchManager.x1(x1); }
/*  64 */   void y1(float y1) { this.batchManager.y1(y1); }
/*  65 */   void x2(float x2) { this.batchManager.x2(x2); }
/*  66 */   void y2(float y2) { this.batchManager.y2(y2); }
/*  67 */   void x3(float x3) { this.batchManager.x3(x3); }
/*  68 */   void y3(float y3) { this.batchManager.y3(y3); }
/*  69 */   void x4(float x4) { this.batchManager.x4(x4); }
/*  70 */   void y4(float y4) { this.batchManager.y4(y4); }
/*  71 */   void vert1(float x, float y) { x1(x); y1(y); }
/*  72 */   void vert2(float x, float y) { x2(x); y2(y); }
/*  73 */   void vert3(float x, float y) { x3(x); y3(y); }
/*  74 */   void vert4(float x, float y) { x4(x); y4(y); }
/*  75 */   void vert1(Vector2 V) { vert1(V.x, V.y); }
/*  76 */   void vert2(Vector2 V) { vert2(V.x, V.y); }
/*  77 */   void vert3(Vector2 V) { vert3(V.x, V.y); }
/*  78 */   void vert4(Vector2 V) { vert4(V.x, V.y); }
/*  79 */   void vert1(Vector2 V, Vector2 offset) { vert1(V.x + offset.x, V.y + offset.y); }
/*  80 */   void vert2(Vector2 V, Vector2 offset) { vert2(V.x + offset.x, V.y + offset.y); }
/*  81 */   void vert3(Vector2 V, Vector2 offset) { vert3(V.x + offset.x, V.y + offset.y); }
/*  82 */   void vert4(Vector2 V, Vector2 offset) { vert4(V.x + offset.x, V.y + offset.y); }
/*  83 */   void color1(float c) { this.batchManager.color1(c); }
/*  84 */   void color2(float c) { this.batchManager.color2(c); }
/*  85 */   void color3(float c) { this.batchManager.color3(c); } void color4(float c) {
/*  86 */     this.batchManager.color4(c);
/*     */   } void color(float c1, float c2, float c3) {
/*  88 */     color1(c1); color2(c2); color3(c3);
/*     */   }
/*  90 */   void color(float c1, float c2, float c3, float c4) { color1(c1); color2(c2); color3(c3); color4(c4); }
/*  91 */   float x1() { return this.batchManager.x1(); }
/*  92 */   float y1() { return this.batchManager.y1(); }
/*  93 */   float x2() { return this.batchManager.x2(); }
/*  94 */   float y2() { return this.batchManager.y2(); }
/*  95 */   float x3() { return this.batchManager.x3(); }
/*  96 */   float y3() { return this.batchManager.y3(); }
/*  97 */   float x4() { return this.batchManager.x4(); } float y4() {
/*  98 */     return this.batchManager.y4();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void print1234() {
/* 105 */     System.out.println("(" + 
/* 106 */         x1() + "," + y1() + ")  (" + 
/* 107 */         x2() + "," + y2() + ")  (" + 
/* 108 */         x3() + "," + y3() + ")  (" + 
/* 109 */         x4() + "," + y4() + ")");
/*     */   }
/*     */   
/*     */   void printABC() {
/* 113 */     System.out.println("A: " + A + ", B: " + B + ", C: " + C);
/*     */   }
/*     */   
/*     */   void drawPoint(Vector2 point, Color color) {
/* 117 */     drawPoint(point.x, point.y, color);
/*     */   }
/*     */   void drawPoint(Vector2 point, Color color, float r) {
/* 120 */     drawPoint(point, color.toFloatBits(), r);
/*     */   }
/*     */   void drawPoint(Vector2 point, float color, float r) {
/* 123 */     drawPoint(point.x, point.y, color, r);
/*     */   }
/*     */   void drawPoint(float x, float y, Color color) {
/* 126 */     drawPoint(x, y, color.toFloatBits(), 3.0F);
/*     */   }
/*     */   void drawPoint(float x, float y, float color, float r) {
/* 129 */     Color c = this.batchManager.getBatch().getColor();
/* 130 */     this.batchManager.getBatch().setPackedColor(color);
/* 131 */     this.batchManager.getBatch().draw(this.batchManager.getRegion(), x - r, y - r, 2.0F * r, 2.0F * r);
/* 132 */     this.batchManager.getBatch().setColor(c);
/*     */   }
/*     */   
/*     */   void draw1234() {
/* 136 */     drawPoint(x1(), y1(), Color.GREEN);
/* 137 */     drawPoint(x2(), y2(), Color.ORANGE);
/* 138 */     drawPoint(x3(), y3(), Color.YELLOW);
/* 139 */     drawPoint(x4(), y4(), Color.PURPLE);
/*     */   }
/*     */   
/*     */   void drawABC() {
/* 143 */     drawABC(Vector2.Zero);
/*     */   }
/*     */   
/*     */   void drawABC(Vector2 offset) {
/* 147 */     drawPoint(A, Color.GREEN);
/* 148 */     drawPoint(B, Color.ORANGE);
/* 149 */     drawPoint(C, Color.YELLOW);
/*     */   }
/*     */   
/*     */   void drawDE(boolean scheme1) {
/* 153 */     drawPoint(D, scheme1 ? Color.YELLOW : Color.CHARTREUSE);
/* 154 */     drawPoint(E, scheme1 ? Color.PINK : Color.TAN);
/*     */   }
/*     */   void drawDE() {
/* 157 */     drawDE(true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\DrawerTemplate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */