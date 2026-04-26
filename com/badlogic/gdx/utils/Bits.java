/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ public class Bits
/*     */ {
/*  27 */   long[] bits = new long[] { 0L };
/*     */ 
/*     */ 
/*     */   
/*     */   public Bits() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Bits(int nbits) {
/*  36 */     checkCapacity(nbits >>> 6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean get(int index) {
/*  43 */     int word = index >>> 6;
/*  44 */     if (word >= this.bits.length) return false; 
/*  45 */     return ((this.bits[word] & 1L << (index & 0x3F)) != 0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getAndClear(int index) {
/*  53 */     int word = index >>> 6;
/*  54 */     if (word >= this.bits.length) return false; 
/*  55 */     long oldBits = this.bits[word];
/*  56 */     this.bits[word] = this.bits[word] & (1L << (index & 0x3F) ^ 0xFFFFFFFFFFFFFFFFL);
/*  57 */     return (this.bits[word] != oldBits);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getAndSet(int index) {
/*  65 */     int word = index >>> 6;
/*  66 */     checkCapacity(word);
/*  67 */     long oldBits = this.bits[word];
/*  68 */     this.bits[word] = this.bits[word] | 1L << (index & 0x3F);
/*  69 */     return (this.bits[word] == oldBits);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(int index) {
/*  75 */     int word = index >>> 6;
/*  76 */     checkCapacity(word);
/*  77 */     this.bits[word] = this.bits[word] | 1L << (index & 0x3F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void flip(int index) {
/*  82 */     int word = index >>> 6;
/*  83 */     checkCapacity(word);
/*  84 */     this.bits[word] = this.bits[word] ^ 1L << (index & 0x3F);
/*     */   }
/*     */   
/*     */   private void checkCapacity(int len) {
/*  88 */     if (len >= this.bits.length) {
/*  89 */       long[] newBits = new long[len + 1];
/*  90 */       System.arraycopy(this.bits, 0, newBits, 0, this.bits.length);
/*  91 */       this.bits = newBits;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear(int index) {
/*  98 */     int word = index >>> 6;
/*  99 */     if (word >= this.bits.length)
/* 100 */       return;  this.bits[word] = this.bits[word] & (1L << (index & 0x3F) ^ 0xFFFFFFFFFFFFFFFFL);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 105 */     Arrays.fill(this.bits, 0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public int numBits() {
/* 110 */     return this.bits.length << 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int length() {
/* 118 */     long[] bits = this.bits;
/* 119 */     for (int word = bits.length - 1; word >= 0; word--) {
/* 120 */       long bitsAtWord = bits[word];
/* 121 */       if (bitsAtWord != 0L) {
/* 122 */         for (int bit = 63; bit >= 0; bit--) {
/* 123 */           if ((bitsAtWord & 1L << (bit & 0x3F)) != 0L) {
/* 124 */             return (word << 6) + bit + 1;
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/* 129 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean notEmpty() {
/* 134 */     return !isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 139 */     long[] bits = this.bits;
/* 140 */     int length = bits.length;
/* 141 */     for (int i = 0; i < length; i++) {
/* 142 */       if (bits[i] != 0L) {
/* 143 */         return false;
/*     */       }
/*     */     } 
/* 146 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int nextSetBit(int fromIndex) {
/* 152 */     long[] bits = this.bits;
/* 153 */     int word = fromIndex >>> 6;
/* 154 */     int bitsLength = bits.length;
/* 155 */     if (word >= bitsLength) return -1; 
/* 156 */     long bitsAtWord = bits[word];
/* 157 */     if (bitsAtWord != 0L) {
/* 158 */       for (int i = fromIndex & 0x3F; i < 64; i++) {
/* 159 */         if ((bitsAtWord & 1L << (i & 0x3F)) != 0L) {
/* 160 */           return (word << 6) + i;
/*     */         }
/*     */       } 
/*     */     }
/* 164 */     for (; ++word < bitsLength; word++) {
/* 165 */       if (word != 0) {
/* 166 */         bitsAtWord = bits[word];
/* 167 */         if (bitsAtWord != 0L) {
/* 168 */           for (int i = 0; i < 64; i++) {
/* 169 */             if ((bitsAtWord & 1L << (i & 0x3F)) != 0L) {
/* 170 */               return (word << 6) + i;
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 176 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int nextClearBit(int fromIndex) {
/* 181 */     long[] bits = this.bits;
/* 182 */     int word = fromIndex >>> 6;
/* 183 */     int bitsLength = bits.length;
/* 184 */     if (word >= bitsLength) return bits.length << 6; 
/* 185 */     long bitsAtWord = bits[word]; int i;
/* 186 */     for (i = fromIndex & 0x3F; i < 64; i++) {
/* 187 */       if ((bitsAtWord & 1L << (i & 0x3F)) == 0L) {
/* 188 */         return (word << 6) + i;
/*     */       }
/*     */     } 
/* 191 */     for (; ++word < bitsLength; word++) {
/* 192 */       if (word == 0) {
/* 193 */         return word << 6;
/*     */       }
/* 195 */       bitsAtWord = bits[word];
/* 196 */       for (i = 0; i < 64; i++) {
/* 197 */         if ((bitsAtWord & 1L << (i & 0x3F)) == 0L) {
/* 198 */           return (word << 6) + i;
/*     */         }
/*     */       } 
/*     */     } 
/* 202 */     return bits.length << 6;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void and(Bits other) {
/* 210 */     int commonWords = Math.min(this.bits.length, other.bits.length); int i;
/* 211 */     for (i = 0; commonWords > i; i++) {
/* 212 */       this.bits[i] = this.bits[i] & other.bits[i];
/*     */     }
/*     */     
/* 215 */     if (this.bits.length > commonWords) {
/* 216 */       int s; for (i = commonWords, s = this.bits.length; s > i; i++) {
/* 217 */         this.bits[i] = 0L;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void andNot(Bits other) {
/* 226 */     for (int i = 0, j = this.bits.length, k = other.bits.length; i < j && i < k; i++) {
/* 227 */       this.bits[i] = this.bits[i] & (other.bits[i] ^ 0xFFFFFFFFFFFFFFFFL);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void or(Bits other) {
/* 236 */     int commonWords = Math.min(this.bits.length, other.bits.length); int i;
/* 237 */     for (i = 0; commonWords > i; i++) {
/* 238 */       this.bits[i] = this.bits[i] | other.bits[i];
/*     */     }
/*     */     
/* 241 */     if (commonWords < other.bits.length) {
/* 242 */       checkCapacity(other.bits.length); int s;
/* 243 */       for (i = commonWords, s = other.bits.length; s > i; i++) {
/* 244 */         this.bits[i] = other.bits[i];
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void xor(Bits other) {
/* 257 */     int commonWords = Math.min(this.bits.length, other.bits.length);
/*     */     int i;
/* 259 */     for (i = 0; commonWords > i; i++) {
/* 260 */       this.bits[i] = this.bits[i] ^ other.bits[i];
/*     */     }
/*     */     
/* 263 */     if (commonWords < other.bits.length) {
/* 264 */       checkCapacity(other.bits.length); int s;
/* 265 */       for (i = commonWords, s = other.bits.length; s > i; i++) {
/* 266 */         this.bits[i] = other.bits[i];
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean intersects(Bits other) {
/* 276 */     long[] bits = this.bits;
/* 277 */     long[] otherBits = other.bits;
/* 278 */     for (int i = Math.min(bits.length, otherBits.length) - 1; i >= 0; i--) {
/* 279 */       if ((bits[i] & otherBits[i]) != 0L) {
/* 280 */         return true;
/*     */       }
/*     */     } 
/* 283 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsAll(Bits other) {
/* 292 */     long[] bits = this.bits;
/* 293 */     long[] otherBits = other.bits;
/* 294 */     int otherBitsLength = otherBits.length;
/* 295 */     int bitsLength = bits.length;
/*     */     int i;
/* 297 */     for (i = bitsLength; i < otherBitsLength; i++) {
/* 298 */       if (otherBits[i] != 0L) {
/* 299 */         return false;
/*     */       }
/*     */     } 
/* 302 */     for (i = Math.min(bitsLength, otherBitsLength) - 1; i >= 0; i--) {
/* 303 */       if ((bits[i] & otherBits[i]) != otherBits[i]) {
/* 304 */         return false;
/*     */       }
/*     */     } 
/* 307 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 312 */     int word = length() >>> 6;
/* 313 */     int hash = 0;
/* 314 */     for (int i = 0; word >= i; i++) {
/* 315 */       hash = 127 * hash + (int)(this.bits[i] ^ this.bits[i] >>> 32L);
/*     */     }
/* 317 */     return hash;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 322 */     if (this == obj)
/* 323 */       return true; 
/* 324 */     if (obj == null)
/* 325 */       return false; 
/* 326 */     if (getClass() != obj.getClass()) {
/* 327 */       return false;
/*     */     }
/* 329 */     Bits other = (Bits)obj;
/* 330 */     long[] otherBits = other.bits;
/*     */     
/* 332 */     int commonWords = Math.min(this.bits.length, otherBits.length);
/* 333 */     for (int i = 0; commonWords > i; i++) {
/* 334 */       if (this.bits[i] != otherBits[i]) {
/* 335 */         return false;
/*     */       }
/*     */     } 
/* 338 */     if (this.bits.length == otherBits.length) {
/* 339 */       return true;
/*     */     }
/* 341 */     return (length() == other.length());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Bits.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */