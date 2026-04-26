/*     */ package com.badlogic.gdx.math;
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
/*     */ public abstract class Interpolation
/*     */ {
/*     */   public abstract float apply(float paramFloat);
/*     */   
/*     */   public float apply(float start, float end, float a) {
/*  27 */     return start + (end - start) * apply(a);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  32 */   public static final Interpolation linear = new Interpolation() {
/*     */       public float apply(float a) {
/*  34 */         return a;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  41 */   public static final Interpolation smooth = new Interpolation() {
/*     */       public float apply(float a) {
/*  43 */         return a * a * (3.0F - 2.0F * a);
/*     */       }
/*     */     };
/*  46 */   public static final Interpolation smooth2 = new Interpolation() {
/*     */       public float apply(float a) {
/*  48 */         a = a * a * (3.0F - 2.0F * a);
/*  49 */         return a * a * (3.0F - 2.0F * a);
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  54 */   public static final Interpolation smoother = new Interpolation() {
/*     */       public float apply(float a) {
/*  56 */         return a * a * a * (a * (a * 6.0F - 15.0F) + 10.0F);
/*     */       }
/*     */     };
/*  59 */   public static final Interpolation fade = smoother;
/*     */ 
/*     */ 
/*     */   
/*  63 */   public static final Pow pow2 = new Pow(2);
/*     */   
/*  65 */   public static final PowIn pow2In = new PowIn(2);
/*  66 */   public static final PowIn slowFast = pow2In;
/*     */   
/*  68 */   public static final PowOut pow2Out = new PowOut(2);
/*  69 */   public static final PowOut fastSlow = pow2Out;
/*  70 */   public static final Interpolation pow2InInverse = new Interpolation() {
/*     */       public float apply(float a) {
/*  72 */         if (a < 1.0E-6F) return 0.0F; 
/*  73 */         return (float)Math.sqrt(a);
/*     */       }
/*     */     };
/*  76 */   public static final Interpolation pow2OutInverse = new Interpolation() {
/*     */       public float apply(float a) {
/*  78 */         if (a < 1.0E-6F) return 0.0F; 
/*  79 */         if (a > 1.0F) return 1.0F; 
/*  80 */         return 1.0F - (float)Math.sqrt(-(a - 1.0F));
/*     */       }
/*     */     };
/*     */   
/*  84 */   public static final Pow pow3 = new Pow(3);
/*  85 */   public static final PowIn pow3In = new PowIn(3);
/*  86 */   public static final PowOut pow3Out = new PowOut(3);
/*  87 */   public static final Interpolation pow3InInverse = new Interpolation() {
/*     */       public float apply(float a) {
/*  89 */         return (float)Math.cbrt(a);
/*     */       }
/*     */     };
/*  92 */   public static final Interpolation pow3OutInverse = new Interpolation() {
/*     */       public float apply(float a) {
/*  94 */         return 1.0F - (float)Math.cbrt(-(a - 1.0F));
/*     */       }
/*     */     };
/*     */   
/*  98 */   public static final Pow pow4 = new Pow(4);
/*  99 */   public static final PowIn pow4In = new PowIn(4);
/* 100 */   public static final PowOut pow4Out = new PowOut(4);
/*     */   
/* 102 */   public static final Pow pow5 = new Pow(5);
/* 103 */   public static final PowIn pow5In = new PowIn(5);
/* 104 */   public static final PowOut pow5Out = new PowOut(5);
/*     */   
/* 106 */   public static final Interpolation sine = new Interpolation() {
/*     */       public float apply(float a) {
/* 108 */         return (1.0F - MathUtils.cos(a * 3.1415927F)) / 2.0F;
/*     */       }
/*     */     };
/*     */   
/* 112 */   public static final Interpolation sineIn = new Interpolation() {
/*     */       public float apply(float a) {
/* 114 */         return 1.0F - MathUtils.cos(a * 1.5707964F);
/*     */       }
/*     */     };
/*     */   
/* 118 */   public static final Interpolation sineOut = new Interpolation() {
/*     */       public float apply(float a) {
/* 120 */         return MathUtils.sin(a * 1.5707964F);
/*     */       }
/*     */     };
/*     */   
/* 124 */   public static final Exp exp10 = new Exp(2.0F, 10.0F);
/* 125 */   public static final ExpIn exp10In = new ExpIn(2.0F, 10.0F);
/* 126 */   public static final ExpOut exp10Out = new ExpOut(2.0F, 10.0F);
/*     */   
/* 128 */   public static final Exp exp5 = new Exp(2.0F, 5.0F);
/* 129 */   public static final ExpIn exp5In = new ExpIn(2.0F, 5.0F);
/* 130 */   public static final ExpOut exp5Out = new ExpOut(2.0F, 5.0F);
/*     */   
/* 132 */   public static final Interpolation circle = new Interpolation() {
/*     */       public float apply(float a) {
/* 134 */         if (a <= 0.5F) {
/* 135 */           a *= 2.0F;
/* 136 */           return (1.0F - (float)Math.sqrt((1.0F - a * a))) / 2.0F;
/*     */         } 
/* 138 */         a--;
/* 139 */         a *= 2.0F;
/* 140 */         return ((float)Math.sqrt((1.0F - a * a)) + 1.0F) / 2.0F;
/*     */       }
/*     */     };
/*     */   
/* 144 */   public static final Interpolation circleIn = new Interpolation() {
/*     */       public float apply(float a) {
/* 146 */         return 1.0F - (float)Math.sqrt((1.0F - a * a));
/*     */       }
/*     */     };
/*     */   
/* 150 */   public static final Interpolation circleOut = new Interpolation() {
/*     */       public float apply(float a) {
/* 152 */         a--;
/* 153 */         return (float)Math.sqrt((1.0F - a * a));
/*     */       }
/*     */     };
/*     */   
/* 157 */   public static final Elastic elastic = new Elastic(2.0F, 10.0F, 7, 1.0F);
/* 158 */   public static final ElasticIn elasticIn = new ElasticIn(2.0F, 10.0F, 6, 1.0F);
/* 159 */   public static final ElasticOut elasticOut = new ElasticOut(2.0F, 10.0F, 7, 1.0F);
/*     */   
/* 161 */   public static final Swing swing = new Swing(1.5F);
/* 162 */   public static final SwingIn swingIn = new SwingIn(2.0F);
/* 163 */   public static final SwingOut swingOut = new SwingOut(2.0F);
/*     */   
/* 165 */   public static final Bounce bounce = new Bounce(4);
/* 166 */   public static final BounceIn bounceIn = new BounceIn(4);
/* 167 */   public static final BounceOut bounceOut = new BounceOut(4);
/*     */   
/*     */   public static class Pow
/*     */     extends Interpolation
/*     */   {
/*     */     final int power;
/*     */     
/*     */     public Pow(int power) {
/* 175 */       this.power = power;
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 179 */       if (a <= 0.5F) return (float)Math.pow((a * 2.0F), this.power) / 2.0F; 
/* 180 */       return (float)Math.pow(((a - 1.0F) * 2.0F), this.power) / ((this.power % 2 == 0) ? -2 : 2) + 1.0F;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class PowIn extends Pow {
/*     */     public PowIn(int power) {
/* 186 */       super(power);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 190 */       return (float)Math.pow(a, this.power);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class PowOut extends Pow {
/*     */     public PowOut(int power) {
/* 196 */       super(power);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 200 */       return (float)Math.pow((a - 1.0F), this.power) * ((this.power % 2 == 0) ? -1 : true) + 1.0F;
/*     */     } }
/*     */   
/*     */   public static class Exp extends Interpolation {
/*     */     final float value;
/*     */     final float power;
/*     */     final float min;
/*     */     final float scale;
/*     */     
/*     */     public Exp(float value, float power) {
/* 210 */       this.value = value;
/* 211 */       this.power = power;
/* 212 */       this.min = (float)Math.pow(value, -power);
/* 213 */       this.scale = 1.0F / (1.0F - this.min);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 217 */       if (a <= 0.5F) return ((float)Math.pow(this.value, (this.power * (a * 2.0F - 1.0F))) - this.min) * this.scale / 2.0F; 
/* 218 */       return (2.0F - ((float)Math.pow(this.value, (-this.power * (a * 2.0F - 1.0F))) - this.min) * this.scale) / 2.0F;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ExpIn extends Exp {
/*     */     public ExpIn(float value, float power) {
/* 224 */       super(value, power);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 228 */       return ((float)Math.pow(this.value, (this.power * (a - 1.0F))) - this.min) * this.scale;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ExpOut extends Exp {
/*     */     public ExpOut(float value, float power) {
/* 234 */       super(value, power);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 238 */       return 1.0F - ((float)Math.pow(this.value, (-this.power * a)) - this.min) * this.scale;
/*     */     } }
/*     */   
/*     */   public static class Elastic extends Interpolation {
/*     */     final float value;
/*     */     final float power;
/*     */     final float scale;
/*     */     final float bounces;
/*     */     
/*     */     public Elastic(float value, float power, int bounces, float scale) {
/* 248 */       this.value = value;
/* 249 */       this.power = power;
/* 250 */       this.scale = scale;
/* 251 */       this.bounces = bounces * 3.1415927F * ((bounces % 2 == 0) ? true : -1);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 255 */       if (a <= 0.5F) {
/* 256 */         a *= 2.0F;
/* 257 */         return (float)Math.pow(this.value, (this.power * (a - 1.0F))) * MathUtils.sin(a * this.bounces) * this.scale / 2.0F;
/*     */       } 
/* 259 */       a = 1.0F - a;
/* 260 */       a *= 2.0F;
/* 261 */       return 1.0F - (float)Math.pow(this.value, (this.power * (a - 1.0F))) * MathUtils.sin(a * this.bounces) * this.scale / 2.0F;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ElasticIn extends Elastic {
/*     */     public ElasticIn(float value, float power, int bounces, float scale) {
/* 267 */       super(value, power, bounces, scale);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 271 */       if (a >= 0.99D) return 1.0F; 
/* 272 */       return (float)Math.pow(this.value, (this.power * (a - 1.0F))) * MathUtils.sin(a * this.bounces) * this.scale;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ElasticOut extends Elastic {
/*     */     public ElasticOut(float value, float power, int bounces, float scale) {
/* 278 */       super(value, power, bounces, scale);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 282 */       if (a == 0.0F) return 0.0F; 
/* 283 */       a = 1.0F - a;
/* 284 */       return 1.0F - (float)Math.pow(this.value, (this.power * (a - 1.0F))) * MathUtils.sin(a * this.bounces) * this.scale;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Bounce
/*     */     extends BounceOut
/*     */   {
/*     */     public Bounce(float[] widths, float[] heights) {
/* 292 */       super(widths, heights);
/*     */     }
/*     */     
/*     */     public Bounce(int bounces) {
/* 296 */       super(bounces);
/*     */     }
/*     */     
/*     */     private float out(float a) {
/* 300 */       float test = a + this.widths[0] / 2.0F;
/* 301 */       if (test < this.widths[0]) return test / this.widths[0] / 2.0F - 1.0F; 
/* 302 */       return super.apply(a);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 306 */       if (a <= 0.5F) return (1.0F - out(1.0F - a * 2.0F)) / 2.0F; 
/* 307 */       return out(a * 2.0F - 1.0F) / 2.0F + 0.5F;
/*     */     } }
/*     */   
/*     */   public static class BounceOut extends Interpolation {
/*     */     final float[] widths;
/*     */     final float[] heights;
/*     */     
/*     */     public BounceOut(float[] widths, float[] heights) {
/* 315 */       if (widths.length != heights.length)
/* 316 */         throw new IllegalArgumentException("Must be the same number of widths and heights."); 
/* 317 */       this.widths = widths;
/* 318 */       this.heights = heights;
/*     */     }
/*     */     
/*     */     public BounceOut(int bounces) {
/* 322 */       if (bounces < 2 || bounces > 5) throw new IllegalArgumentException("bounces cannot be < 2 or > 5: " + bounces); 
/* 323 */       this.widths = new float[bounces];
/* 324 */       this.heights = new float[bounces];
/* 325 */       this.heights[0] = 1.0F;
/* 326 */       switch (bounces) {
/*     */         case 2:
/* 328 */           this.widths[0] = 0.6F;
/* 329 */           this.widths[1] = 0.4F;
/* 330 */           this.heights[1] = 0.33F;
/*     */           break;
/*     */         case 3:
/* 333 */           this.widths[0] = 0.4F;
/* 334 */           this.widths[1] = 0.4F;
/* 335 */           this.widths[2] = 0.2F;
/* 336 */           this.heights[1] = 0.33F;
/* 337 */           this.heights[2] = 0.1F;
/*     */           break;
/*     */         case 4:
/* 340 */           this.widths[0] = 0.34F;
/* 341 */           this.widths[1] = 0.34F;
/* 342 */           this.widths[2] = 0.2F;
/* 343 */           this.widths[3] = 0.15F;
/* 344 */           this.heights[1] = 0.26F;
/* 345 */           this.heights[2] = 0.11F;
/* 346 */           this.heights[3] = 0.03F;
/*     */           break;
/*     */         case 5:
/* 349 */           this.widths[0] = 0.3F;
/* 350 */           this.widths[1] = 0.3F;
/* 351 */           this.widths[2] = 0.2F;
/* 352 */           this.widths[3] = 0.1F;
/* 353 */           this.widths[4] = 0.1F;
/* 354 */           this.heights[1] = 0.45F;
/* 355 */           this.heights[2] = 0.3F;
/* 356 */           this.heights[3] = 0.15F;
/* 357 */           this.heights[4] = 0.06F;
/*     */           break;
/*     */       } 
/* 360 */       this.widths[0] = this.widths[0] * 2.0F;
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 364 */       if (a == 1.0F) return 1.0F; 
/* 365 */       a += this.widths[0] / 2.0F;
/* 366 */       float width = 0.0F, height = 0.0F;
/* 367 */       for (int i = 0, n = this.widths.length; i < n; i++) {
/* 368 */         width = this.widths[i];
/* 369 */         if (a <= width) {
/* 370 */           height = this.heights[i];
/*     */           break;
/*     */         } 
/* 373 */         a -= width;
/*     */       } 
/* 375 */       a /= width;
/* 376 */       float z = 4.0F / width * height * a;
/* 377 */       return 1.0F - (z - z * a) * width;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class BounceIn extends BounceOut {
/*     */     public BounceIn(float[] widths, float[] heights) {
/* 383 */       super(widths, heights);
/*     */     }
/*     */     
/*     */     public BounceIn(int bounces) {
/* 387 */       super(bounces);
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 391 */       return 1.0F - super.apply(1.0F - a);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Swing
/*     */     extends Interpolation
/*     */   {
/*     */     private final float scale;
/*     */     
/*     */     public Swing(float scale) {
/* 401 */       this.scale = scale * 2.0F;
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 405 */       if (a <= 0.5F) {
/* 406 */         a *= 2.0F;
/* 407 */         return a * a * ((this.scale + 1.0F) * a - this.scale) / 2.0F;
/*     */       } 
/* 409 */       a--;
/* 410 */       a *= 2.0F;
/* 411 */       return a * a * ((this.scale + 1.0F) * a + this.scale) / 2.0F + 1.0F;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SwingOut extends Interpolation {
/*     */     private final float scale;
/*     */     
/*     */     public SwingOut(float scale) {
/* 419 */       this.scale = scale;
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 423 */       a--;
/* 424 */       return a * a * ((this.scale + 1.0F) * a + this.scale) + 1.0F;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SwingIn extends Interpolation {
/*     */     private final float scale;
/*     */     
/*     */     public SwingIn(float scale) {
/* 432 */       this.scale = scale;
/*     */     }
/*     */     
/*     */     public float apply(float a) {
/* 436 */       return a * a * ((this.scale + 1.0F) * a - this.scale);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\Interpolation.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */