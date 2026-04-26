/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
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
/*     */ public class Gdx2DPixmap
/*     */   implements Disposable
/*     */ {
/*     */   public static final int GDX2D_FORMAT_ALPHA = 1;
/*     */   public static final int GDX2D_FORMAT_LUMINANCE_ALPHA = 2;
/*     */   public static final int GDX2D_FORMAT_RGB888 = 3;
/*     */   public static final int GDX2D_FORMAT_RGBA8888 = 4;
/*     */   public static final int GDX2D_FORMAT_RGB565 = 5;
/*     */   public static final int GDX2D_FORMAT_RGBA4444 = 6;
/*     */   public static final int GDX2D_SCALE_NEAREST = 0;
/*     */   public static final int GDX2D_SCALE_LINEAR = 1;
/*     */   public static final int GDX2D_BLEND_NONE = 0;
/*     */   public static final int GDX2D_BLEND_SRC_OVER = 1;
/*     */   long basePtr;
/*     */   int width;
/*     */   int height;
/*     */   int format;
/*     */   ByteBuffer pixelPtr;
/*     */   
/*     */   public static int toGlFormat(int format) {
/*  44 */     switch (format) {
/*     */       case 1:
/*  46 */         return 6406;
/*     */       case 2:
/*  48 */         return 6410;
/*     */       case 3:
/*     */       case 5:
/*  51 */         return 6407;
/*     */       case 4:
/*     */       case 6:
/*  54 */         return 6408;
/*     */     } 
/*  56 */     throw new GdxRuntimeException("unknown format: " + format);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int toGlType(int format) {
/*  61 */     switch (format) {
/*     */       case 1:
/*     */       case 2:
/*     */       case 3:
/*     */       case 4:
/*  66 */         return 5121;
/*     */       case 5:
/*  68 */         return 33635;
/*     */       case 6:
/*  70 */         return 32819;
/*     */     } 
/*  72 */     throw new GdxRuntimeException("unknown format: " + format);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  81 */   long[] nativeData = new long[4];
/*     */   
/*     */   public Gdx2DPixmap(byte[] encodedData, int offset, int len, int requestedFormat) throws IOException {
/*  84 */     this.pixelPtr = load(this.nativeData, encodedData, offset, len);
/*  85 */     if (this.pixelPtr == null) throw new IOException("Error loading pixmap: " + getFailureReason());
/*     */     
/*  87 */     this.basePtr = this.nativeData[0];
/*  88 */     this.width = (int)this.nativeData[1];
/*  89 */     this.height = (int)this.nativeData[2];
/*  90 */     this.format = (int)this.nativeData[3];
/*     */     
/*  92 */     if (requestedFormat != 0 && requestedFormat != this.format) {
/*  93 */       convert(requestedFormat);
/*     */     }
/*     */   }
/*     */   
/*     */   public Gdx2DPixmap(InputStream in, int requestedFormat) throws IOException {
/*  98 */     ByteArrayOutputStream bytes = new ByteArrayOutputStream(1024);
/*  99 */     byte[] buffer = new byte[1024];
/* 100 */     int readBytes = 0;
/*     */     
/* 102 */     while ((readBytes = in.read(buffer)) != -1) {
/* 103 */       bytes.write(buffer, 0, readBytes);
/*     */     }
/*     */     
/* 106 */     buffer = bytes.toByteArray();
/* 107 */     this.pixelPtr = load(this.nativeData, buffer, 0, buffer.length);
/* 108 */     if (this.pixelPtr == null) throw new IOException("Error loading pixmap: " + getFailureReason());
/*     */     
/* 110 */     this.basePtr = this.nativeData[0];
/* 111 */     this.width = (int)this.nativeData[1];
/* 112 */     this.height = (int)this.nativeData[2];
/* 113 */     this.format = (int)this.nativeData[3];
/*     */     
/* 115 */     if (requestedFormat != 0 && requestedFormat != this.format) {
/* 116 */       convert(requestedFormat);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Gdx2DPixmap(int width, int height, int format) throws GdxRuntimeException {
/* 122 */     this.pixelPtr = newPixmap(this.nativeData, width, height, format);
/* 123 */     if (this.pixelPtr == null) throw new GdxRuntimeException("Unable to allocate memory for pixmap: " + width + "x" + height + ", " + 
/* 124 */           getFormatString(format));
/*     */     
/* 126 */     this.basePtr = this.nativeData[0];
/* 127 */     this.width = (int)this.nativeData[1];
/* 128 */     this.height = (int)this.nativeData[2];
/* 129 */     this.format = (int)this.nativeData[3];
/*     */   }
/*     */   
/*     */   public Gdx2DPixmap(ByteBuffer pixelPtr, long[] nativeData) {
/* 133 */     this.pixelPtr = pixelPtr;
/* 134 */     this.basePtr = nativeData[0];
/* 135 */     this.width = (int)nativeData[1];
/* 136 */     this.height = (int)nativeData[2];
/* 137 */     this.format = (int)nativeData[3];
/*     */   }
/*     */   
/*     */   private void convert(int requestedFormat) {
/* 141 */     Gdx2DPixmap pixmap = new Gdx2DPixmap(this.width, this.height, requestedFormat);
/* 142 */     pixmap.setBlend(0);
/* 143 */     pixmap.drawPixmap(this, 0, 0, 0, 0, this.width, this.height);
/* 144 */     dispose();
/* 145 */     this.basePtr = pixmap.basePtr;
/* 146 */     this.format = pixmap.format;
/* 147 */     this.height = pixmap.height;
/* 148 */     this.nativeData = pixmap.nativeData;
/* 149 */     this.pixelPtr = pixmap.pixelPtr;
/* 150 */     this.width = pixmap.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 155 */     free(this.basePtr);
/*     */   }
/*     */   
/*     */   public void clear(int color) {
/* 159 */     clear(this.basePtr, color);
/*     */   }
/*     */   
/*     */   public void setPixel(int x, int y, int color) {
/* 163 */     setPixel(this.basePtr, x, y, color);
/*     */   }
/*     */   
/*     */   public int getPixel(int x, int y) {
/* 167 */     return getPixel(this.basePtr, x, y);
/*     */   }
/*     */   
/*     */   public void drawLine(int x, int y, int x2, int y2, int color) {
/* 171 */     drawLine(this.basePtr, x, y, x2, y2, color);
/*     */   }
/*     */   
/*     */   public void drawRect(int x, int y, int width, int height, int color) {
/* 175 */     drawRect(this.basePtr, x, y, width, height, color);
/*     */   }
/*     */   
/*     */   public void drawCircle(int x, int y, int radius, int color) {
/* 179 */     drawCircle(this.basePtr, x, y, radius, color);
/*     */   }
/*     */   
/*     */   public void fillRect(int x, int y, int width, int height, int color) {
/* 183 */     fillRect(this.basePtr, x, y, width, height, color);
/*     */   }
/*     */   
/*     */   public void fillCircle(int x, int y, int radius, int color) {
/* 187 */     fillCircle(this.basePtr, x, y, radius, color);
/*     */   }
/*     */   
/*     */   public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3, int color) {
/* 191 */     fillTriangle(this.basePtr, x1, y1, x2, y2, x3, y3, color);
/*     */   }
/*     */   
/*     */   public void drawPixmap(Gdx2DPixmap src, int srcX, int srcY, int dstX, int dstY, int width, int height) {
/* 195 */     drawPixmap(src.basePtr, this.basePtr, srcX, srcY, width, height, dstX, dstY, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawPixmap(Gdx2DPixmap src, int srcX, int srcY, int srcWidth, int srcHeight, int dstX, int dstY, int dstWidth, int dstHeight) {
/* 200 */     drawPixmap(src.basePtr, this.basePtr, srcX, srcY, srcWidth, srcHeight, dstX, dstY, dstWidth, dstHeight);
/*     */   }
/*     */   
/*     */   public void setBlend(int blend) {
/* 204 */     setBlend(this.basePtr, blend);
/*     */   }
/*     */   
/*     */   public void setScale(int scale) {
/* 208 */     setScale(this.basePtr, scale);
/*     */   }
/*     */   
/*     */   public static Gdx2DPixmap newPixmap(InputStream in, int requestedFormat) {
/*     */     try {
/* 213 */       return new Gdx2DPixmap(in, requestedFormat);
/* 214 */     } catch (IOException e) {
/* 215 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Gdx2DPixmap newPixmap(int width, int height, int format) {
/*     */     try {
/* 221 */       return new Gdx2DPixmap(width, height, format);
/* 222 */     } catch (IllegalArgumentException e) {
/* 223 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public ByteBuffer getPixels() {
/* 228 */     return this.pixelPtr;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 232 */     return this.height;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 236 */     return this.width;
/*     */   }
/*     */   
/*     */   public int getFormat() {
/* 240 */     return this.format;
/*     */   }
/*     */   
/*     */   public int getGLInternalFormat() {
/* 244 */     return toGlFormat(this.format);
/*     */   }
/*     */   
/*     */   public int getGLFormat() {
/* 248 */     return getGLInternalFormat();
/*     */   }
/*     */   
/*     */   public int getGLType() {
/* 252 */     return toGlType(this.format);
/*     */   }
/*     */   
/*     */   public String getFormatString() {
/* 256 */     return getFormatString(this.format);
/*     */   }
/*     */   
/*     */   private static String getFormatString(int format) {
/* 260 */     switch (format) {
/*     */       case 1:
/* 262 */         return "alpha";
/*     */       case 2:
/* 264 */         return "luminance alpha";
/*     */       case 3:
/* 266 */         return "rgb888";
/*     */       case 4:
/* 268 */         return "rgba8888";
/*     */       case 5:
/* 270 */         return "rgb565";
/*     */       case 6:
/* 272 */         return "rgba4444";
/*     */     } 
/* 274 */     return "unknown";
/*     */   }
/*     */   
/*     */   private static native ByteBuffer load(long[] paramArrayOflong, byte[] paramArrayOfbyte, int paramInt1, int paramInt2);
/*     */   
/*     */   private static native ByteBuffer newPixmap(long[] paramArrayOflong, int paramInt1, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void free(long paramLong);
/*     */   
/*     */   private static native void clear(long paramLong, int paramInt);
/*     */   
/*     */   private static native void setPixel(long paramLong, int paramInt1, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native int getPixel(long paramLong, int paramInt1, int paramInt2);
/*     */   
/*     */   private static native void drawLine(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5);
/*     */   
/*     */   private static native void drawRect(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5);
/*     */   
/*     */   private static native void drawCircle(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native void fillRect(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5);
/*     */   
/*     */   private static native void fillCircle(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native void fillTriangle(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7);
/*     */   
/*     */   private static native void drawPixmap(long paramLong1, long paramLong2, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8);
/*     */   
/*     */   private static native void setBlend(long paramLong, int paramInt);
/*     */   
/*     */   private static native void setScale(long paramLong, int paramInt);
/*     */   
/*     */   public static native String getFailureReason();
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\Gdx2DPixmap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */