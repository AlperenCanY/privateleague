/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.utils.NumberUtils;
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
/*     */ public class Color
/*     */ {
/*  26 */   public static final Color WHITE = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  27 */   public static final Color LIGHT_GRAY = new Color(-1077952513);
/*  28 */   public static final Color GRAY = new Color(2139062271);
/*  29 */   public static final Color DARK_GRAY = new Color(1061109759);
/*  30 */   public static final Color BLACK = new Color(0.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */   
/*  33 */   public static final float WHITE_FLOAT_BITS = WHITE.toFloatBits();
/*     */   
/*  35 */   public static final Color CLEAR = new Color(0.0F, 0.0F, 0.0F, 0.0F);
/*     */   
/*  37 */   public static final Color BLUE = new Color(0.0F, 0.0F, 1.0F, 1.0F);
/*  38 */   public static final Color NAVY = new Color(0.0F, 0.0F, 0.5F, 1.0F);
/*  39 */   public static final Color ROYAL = new Color(1097458175);
/*  40 */   public static final Color SLATE = new Color(1887473919);
/*  41 */   public static final Color SKY = new Color(-2016482305);
/*  42 */   public static final Color CYAN = new Color(0.0F, 1.0F, 1.0F, 1.0F);
/*  43 */   public static final Color TEAL = new Color(0.0F, 0.5F, 0.5F, 1.0F);
/*     */   
/*  45 */   public static final Color GREEN = new Color(16711935);
/*  46 */   public static final Color CHARTREUSE = new Color(2147418367);
/*  47 */   public static final Color LIME = new Color(852308735);
/*  48 */   public static final Color FOREST = new Color(579543807);
/*  49 */   public static final Color OLIVE = new Color(1804477439);
/*     */   
/*  51 */   public static final Color YELLOW = new Color(-65281);
/*  52 */   public static final Color GOLD = new Color(-2686721);
/*  53 */   public static final Color GOLDENROD = new Color(-626712321);
/*  54 */   public static final Color ORANGE = new Color(-5963521);
/*     */   
/*  56 */   public static final Color BROWN = new Color(-1958407169);
/*  57 */   public static final Color TAN = new Color(-759919361);
/*  58 */   public static final Color FIREBRICK = new Color(-1306385665);
/*     */   
/*  60 */   public static final Color RED = new Color(-16776961);
/*  61 */   public static final Color SCARLET = new Color(-13361921);
/*  62 */   public static final Color CORAL = new Color(-8433409);
/*  63 */   public static final Color SALMON = new Color(-92245249);
/*  64 */   public static final Color PINK = new Color(-9849601);
/*  65 */   public static final Color MAGENTA = new Color(1.0F, 0.0F, 1.0F, 1.0F);
/*     */   
/*  67 */   public static final Color PURPLE = new Color(-1608453889);
/*  68 */   public static final Color VIOLET = new Color(-293409025);
/*  69 */   public static final Color MAROON = new Color(-1339006721);
/*     */   
/*     */   public float r;
/*     */   
/*     */   public float g;
/*     */   public float b;
/*     */   public float a;
/*     */   
/*     */   public Color() {}
/*     */   
/*     */   public Color(int rgba8888) {
/*  80 */     rgba8888ToColor(this, rgba8888);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color(float r, float g, float b, float a) {
/*  90 */     this.r = r;
/*  91 */     this.g = g;
/*  92 */     this.b = b;
/*  93 */     this.a = a;
/*  94 */     clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color(Color color) {
/* 101 */     set(color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color set(Color color) {
/* 108 */     this.r = color.r;
/* 109 */     this.g = color.g;
/* 110 */     this.b = color.b;
/* 111 */     this.a = color.a;
/* 112 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color mul(Color color) {
/* 120 */     this.r *= color.r;
/* 121 */     this.g *= color.g;
/* 122 */     this.b *= color.b;
/* 123 */     this.a *= color.a;
/* 124 */     return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color mul(float value) {
/* 132 */     this.r *= value;
/* 133 */     this.g *= value;
/* 134 */     this.b *= value;
/* 135 */     this.a *= value;
/* 136 */     return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color add(Color color) {
/* 144 */     this.r += color.r;
/* 145 */     this.g += color.g;
/* 146 */     this.b += color.b;
/* 147 */     this.a += color.a;
/* 148 */     return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color sub(Color color) {
/* 156 */     this.r -= color.r;
/* 157 */     this.g -= color.g;
/* 158 */     this.b -= color.b;
/* 159 */     this.a -= color.a;
/* 160 */     return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color clamp() {
/* 166 */     if (this.r < 0.0F)
/* 167 */     { this.r = 0.0F; }
/* 168 */     else if (this.r > 1.0F) { this.r = 1.0F; }
/*     */     
/* 170 */     if (this.g < 0.0F)
/* 171 */     { this.g = 0.0F; }
/* 172 */     else if (this.g > 1.0F) { this.g = 1.0F; }
/*     */     
/* 174 */     if (this.b < 0.0F)
/* 175 */     { this.b = 0.0F; }
/* 176 */     else if (this.b > 1.0F) { this.b = 1.0F; }
/*     */     
/* 178 */     if (this.a < 0.0F)
/* 179 */     { this.a = 0.0F; }
/* 180 */     else if (this.a > 1.0F) { this.a = 1.0F; }
/* 181 */      return this;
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
/*     */   public Color set(float r, float g, float b, float a) {
/* 193 */     this.r = r;
/* 194 */     this.g = g;
/* 195 */     this.b = b;
/* 196 */     this.a = a;
/* 197 */     return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color set(int rgba) {
/* 205 */     rgba8888ToColor(this, rgba);
/* 206 */     return this;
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
/*     */   public Color add(float r, float g, float b, float a) {
/* 218 */     this.r += r;
/* 219 */     this.g += g;
/* 220 */     this.b += b;
/* 221 */     this.a += a;
/* 222 */     return clamp();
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
/*     */   public Color sub(float r, float g, float b, float a) {
/* 234 */     this.r -= r;
/* 235 */     this.g -= g;
/* 236 */     this.b -= b;
/* 237 */     this.a -= a;
/* 238 */     return clamp();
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
/*     */   public Color mul(float r, float g, float b, float a) {
/* 250 */     this.r *= r;
/* 251 */     this.g *= g;
/* 252 */     this.b *= b;
/* 253 */     this.a *= a;
/* 254 */     return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color lerp(Color target, float t) {
/* 263 */     this.r += t * (target.r - this.r);
/* 264 */     this.g += t * (target.g - this.g);
/* 265 */     this.b += t * (target.b - this.b);
/* 266 */     this.a += t * (target.a - this.a);
/* 267 */     return clamp();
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
/*     */   public Color lerp(float r, float g, float b, float a, float t) {
/* 279 */     this.r += t * (r - this.r);
/* 280 */     this.g += t * (g - this.g);
/* 281 */     this.b += t * (b - this.b);
/* 282 */     this.a += t * (a - this.a);
/* 283 */     return clamp();
/*     */   }
/*     */ 
/*     */   
/*     */   public Color premultiplyAlpha() {
/* 288 */     this.r *= this.a;
/* 289 */     this.g *= this.a;
/* 290 */     this.b *= this.a;
/* 291 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 296 */     if (this == o) return true; 
/* 297 */     if (o == null || getClass() != o.getClass()) return false; 
/* 298 */     Color color = (Color)o;
/* 299 */     return (toIntBits() == color.toIntBits());
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 304 */     int result = (this.r != 0.0F) ? NumberUtils.floatToIntBits(this.r) : 0;
/* 305 */     result = 31 * result + ((this.g != 0.0F) ? NumberUtils.floatToIntBits(this.g) : 0);
/* 306 */     result = 31 * result + ((this.b != 0.0F) ? NumberUtils.floatToIntBits(this.b) : 0);
/* 307 */     result = 31 * result + ((this.a != 0.0F) ? NumberUtils.floatToIntBits(this.a) : 0);
/* 308 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float toFloatBits() {
/* 316 */     int color = (int)(255.0F * this.a) << 24 | (int)(255.0F * this.b) << 16 | (int)(255.0F * this.g) << 8 | (int)(255.0F * this.r);
/* 317 */     return NumberUtils.intToFloatColor(color);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int toIntBits() {
/* 323 */     return (int)(255.0F * this.a) << 24 | (int)(255.0F * this.b) << 16 | (int)(255.0F * this.g) << 8 | (int)(255.0F * this.r);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 329 */     String value = Integer.toHexString((int)(255.0F * this.r) << 24 | (int)(255.0F * this.g) << 16 | (int)(255.0F * this.b) << 8 | (int)(255.0F * this.a));
/* 330 */     while (value.length() < 8)
/* 331 */       value = "0" + value; 
/* 332 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color valueOf(String hex) {
/* 338 */     return valueOf(hex, new Color());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color valueOf(String hex, Color color) {
/* 344 */     hex = (hex.charAt(0) == '#') ? hex.substring(1) : hex;
/* 345 */     color.r = Integer.parseInt(hex.substring(0, 2), 16) / 255.0F;
/* 346 */     color.g = Integer.parseInt(hex.substring(2, 4), 16) / 255.0F;
/* 347 */     color.b = Integer.parseInt(hex.substring(4, 6), 16) / 255.0F;
/* 348 */     color.a = (hex.length() != 8) ? 1.0F : (Integer.parseInt(hex.substring(6, 8), 16) / 255.0F);
/* 349 */     return color;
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
/*     */   public static float toFloatBits(int r, int g, int b, int a) {
/* 361 */     int color = a << 24 | b << 16 | g << 8 | r;
/* 362 */     float floatColor = NumberUtils.intToFloatColor(color);
/* 363 */     return floatColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float toFloatBits(float r, float g, float b, float a) {
/* 370 */     int color = (int)(255.0F * a) << 24 | (int)(255.0F * b) << 16 | (int)(255.0F * g) << 8 | (int)(255.0F * r);
/* 371 */     return NumberUtils.intToFloatColor(color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toIntBits(int r, int g, int b, int a) {
/* 382 */     return a << 24 | b << 16 | g << 8 | r;
/*     */   }
/*     */   
/*     */   public static int alpha(float alpha) {
/* 386 */     return (int)(alpha * 255.0F);
/*     */   }
/*     */   
/*     */   public static int luminanceAlpha(float luminance, float alpha) {
/* 390 */     return (int)(luminance * 255.0F) << 8 | (int)(alpha * 255.0F);
/*     */   }
/*     */   
/*     */   public static int rgb565(float r, float g, float b) {
/* 394 */     return (int)(r * 31.0F) << 11 | (int)(g * 63.0F) << 5 | (int)(b * 31.0F);
/*     */   }
/*     */   
/*     */   public static int rgba4444(float r, float g, float b, float a) {
/* 398 */     return (int)(r * 15.0F) << 12 | (int)(g * 15.0F) << 8 | (int)(b * 15.0F) << 4 | (int)(a * 15.0F);
/*     */   }
/*     */   
/*     */   public static int rgb888(float r, float g, float b) {
/* 402 */     return (int)(r * 255.0F) << 16 | (int)(g * 255.0F) << 8 | (int)(b * 255.0F);
/*     */   }
/*     */   
/*     */   public static int rgba8888(float r, float g, float b, float a) {
/* 406 */     return (int)(r * 255.0F) << 24 | (int)(g * 255.0F) << 16 | (int)(b * 255.0F) << 8 | (int)(a * 255.0F);
/*     */   }
/*     */   
/*     */   public static int argb8888(float a, float r, float g, float b) {
/* 410 */     return (int)(a * 255.0F) << 24 | (int)(r * 255.0F) << 16 | (int)(g * 255.0F) << 8 | (int)(b * 255.0F);
/*     */   }
/*     */   
/*     */   public static int rgb565(Color color) {
/* 414 */     return (int)(color.r * 31.0F) << 11 | (int)(color.g * 63.0F) << 5 | (int)(color.b * 31.0F);
/*     */   }
/*     */   
/*     */   public static int rgba4444(Color color) {
/* 418 */     return (int)(color.r * 15.0F) << 12 | (int)(color.g * 15.0F) << 8 | (int)(color.b * 15.0F) << 4 | (int)(color.a * 15.0F);
/*     */   }
/*     */   
/*     */   public static int rgb888(Color color) {
/* 422 */     return (int)(color.r * 255.0F) << 16 | (int)(color.g * 255.0F) << 8 | (int)(color.b * 255.0F);
/*     */   }
/*     */   
/*     */   public static int rgba8888(Color color) {
/* 426 */     return (int)(color.r * 255.0F) << 24 | (int)(color.g * 255.0F) << 16 | (int)(color.b * 255.0F) << 8 | (int)(color.a * 255.0F);
/*     */   }
/*     */   
/*     */   public static int argb8888(Color color) {
/* 430 */     return (int)(color.a * 255.0F) << 24 | (int)(color.r * 255.0F) << 16 | (int)(color.g * 255.0F) << 8 | (int)(color.b * 255.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void rgb565ToColor(Color color, int value) {
/* 439 */     color.r = ((value & 0xF800) >>> 11) / 31.0F;
/* 440 */     color.g = ((value & 0x7E0) >>> 5) / 63.0F;
/* 441 */     color.b = ((value & 0x1F) >>> 0) / 31.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void rgba4444ToColor(Color color, int value) {
/* 450 */     color.r = ((value & 0xF000) >>> 12) / 15.0F;
/* 451 */     color.g = ((value & 0xF00) >>> 8) / 15.0F;
/* 452 */     color.b = ((value & 0xF0) >>> 4) / 15.0F;
/* 453 */     color.a = (value & 0xF) / 15.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void rgb888ToColor(Color color, int value) {
/* 462 */     color.r = ((value & 0xFF0000) >>> 16) / 255.0F;
/* 463 */     color.g = ((value & 0xFF00) >>> 8) / 255.0F;
/* 464 */     color.b = (value & 0xFF) / 255.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void rgba8888ToColor(Color color, int value) {
/* 473 */     color.r = ((value & 0xFF000000) >>> 24) / 255.0F;
/* 474 */     color.g = ((value & 0xFF0000) >>> 16) / 255.0F;
/* 475 */     color.b = ((value & 0xFF00) >>> 8) / 255.0F;
/* 476 */     color.a = (value & 0xFF) / 255.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void argb8888ToColor(Color color, int value) {
/* 485 */     color.a = ((value & 0xFF000000) >>> 24) / 255.0F;
/* 486 */     color.r = ((value & 0xFF0000) >>> 16) / 255.0F;
/* 487 */     color.g = ((value & 0xFF00) >>> 8) / 255.0F;
/* 488 */     color.b = (value & 0xFF) / 255.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void abgr8888ToColor(Color color, float value) {
/* 494 */     int c = NumberUtils.floatToIntColor(value);
/* 495 */     color.a = ((c & 0xFF000000) >>> 24) / 255.0F;
/* 496 */     color.b = ((c & 0xFF0000) >>> 16) / 255.0F;
/* 497 */     color.g = ((c & 0xFF00) >>> 8) / 255.0F;
/* 498 */     color.r = (c & 0xFF) / 255.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color fromHsv(float h, float s, float v) {
/* 508 */     float x = (h / 60.0F + 6.0F) % 6.0F;
/* 509 */     int i = (int)x;
/* 510 */     float f = x - i;
/* 511 */     float p = v * (1.0F - s);
/* 512 */     float q = v * (1.0F - s * f);
/* 513 */     float t = v * (1.0F - s * (1.0F - f));
/* 514 */     switch (i)
/*     */     { case 0:
/* 516 */         this.r = v;
/* 517 */         this.g = t;
/* 518 */         this.b = p;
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
/*     */         
/* 546 */         return clamp();case 1: this.r = q; this.g = v; this.b = p; return clamp();case 2: this.r = p; this.g = v; this.b = t; return clamp();case 3: this.r = p; this.g = q; this.b = v; return clamp();case 4: this.r = t; this.g = p; this.b = v; return clamp(); }  this.r = v; this.g = p; this.b = q; return clamp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color fromHsv(float[] hsv) {
/* 554 */     return fromHsv(hsv[0], hsv[1], hsv[2]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] toHsv(float[] hsv) {
/* 561 */     float max = Math.max(Math.max(this.r, this.g), this.b);
/* 562 */     float min = Math.min(Math.min(this.r, this.g), this.b);
/* 563 */     float range = max - min;
/* 564 */     if (range == 0.0F) {
/* 565 */       hsv[0] = 0.0F;
/* 566 */     } else if (max == this.r) {
/* 567 */       hsv[0] = (60.0F * (this.g - this.b) / range + 360.0F) % 360.0F;
/* 568 */     } else if (max == this.g) {
/* 569 */       hsv[0] = 60.0F * (this.b - this.r) / range + 120.0F;
/*     */     } else {
/* 571 */       hsv[0] = 60.0F * (this.r - this.g) / range + 240.0F;
/*     */     } 
/*     */     
/* 574 */     if (max > 0.0F) {
/* 575 */       hsv[1] = 1.0F - min / max;
/*     */     } else {
/* 577 */       hsv[1] = 0.0F;
/*     */     } 
/*     */     
/* 580 */     hsv[2] = max;
/*     */     
/* 582 */     return hsv;
/*     */   }
/*     */ 
/*     */   
/*     */   public Color cpy() {
/* 587 */     return new Color(this);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\Color.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */