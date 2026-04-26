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
/*     */ 
/*     */ public final class WindowedMean
/*     */ {
/*     */   float[] values;
/*  26 */   int added_values = 0;
/*     */   int last_value;
/*  28 */   float mean = 0.0F;
/*     */ 
/*     */   
/*     */   boolean dirty = true;
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowedMean(int window_size) {
/*  36 */     this.values = new float[window_size];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasEnoughData() {
/*  41 */     return (this.added_values >= this.values.length);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  46 */     this.added_values = 0;
/*  47 */     this.last_value = 0;
/*  48 */     for (int i = 0; i < this.values.length; i++)
/*  49 */       this.values[i] = 0.0F; 
/*  50 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addValue(float value) {
/*  57 */     if (this.added_values < this.values.length) this.added_values++; 
/*  58 */     this.values[this.last_value++] = value;
/*  59 */     if (this.last_value > this.values.length - 1) this.last_value = 0; 
/*  60 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMean() {
/*  67 */     if (hasEnoughData()) {
/*  68 */       if (this.dirty) {
/*  69 */         float mean = 0.0F;
/*  70 */         for (int i = 0; i < this.values.length; i++) {
/*  71 */           mean += this.values[i];
/*     */         }
/*  73 */         this.mean = mean / this.values.length;
/*  74 */         this.dirty = false;
/*     */       } 
/*  76 */       return this.mean;
/*     */     } 
/*  78 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getOldest() {
/*  83 */     return (this.added_values < this.values.length) ? this.values[0] : this.values[this.last_value];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getLatest() {
/*  88 */     return this.values[(this.last_value - 1 == -1) ? (this.values.length - 1) : (this.last_value - 1)];
/*     */   }
/*     */ 
/*     */   
/*     */   public float standardDeviation() {
/*  93 */     if (!hasEnoughData()) return 0.0F;
/*     */     
/*  95 */     float mean = getMean();
/*  96 */     float sum = 0.0F;
/*  97 */     for (int i = 0; i < this.values.length; i++) {
/*  98 */       sum += (this.values[i] - mean) * (this.values[i] - mean);
/*     */     }
/*     */     
/* 101 */     return (float)Math.sqrt((sum / this.values.length));
/*     */   }
/*     */   
/*     */   public float getLowest() {
/* 105 */     float lowest = Float.MAX_VALUE;
/* 106 */     for (int i = 0; i < this.values.length; i++)
/* 107 */       lowest = Math.min(lowest, this.values[i]); 
/* 108 */     return lowest;
/*     */   }
/*     */   
/*     */   public float getHighest() {
/* 112 */     float lowest = 1.1754944E-38F;
/* 113 */     for (int i = 0; i < this.values.length; i++)
/* 114 */       lowest = Math.max(lowest, this.values[i]); 
/* 115 */     return lowest;
/*     */   }
/*     */   
/*     */   public int getValueCount() {
/* 119 */     return this.added_values;
/*     */   }
/*     */   
/*     */   public int getWindowSize() {
/* 123 */     return this.values.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] getWindowValues() {
/* 129 */     float[] windowValues = new float[this.added_values];
/* 130 */     if (hasEnoughData()) {
/* 131 */       for (int i = 0; i < windowValues.length; i++) {
/* 132 */         windowValues[i] = this.values[(i + this.last_value) % this.values.length];
/*     */       }
/*     */     } else {
/* 135 */       System.arraycopy(this.values, 0, windowValues, 0, this.added_values);
/*     */     } 
/* 137 */     return windowValues;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\WindowedMean.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */