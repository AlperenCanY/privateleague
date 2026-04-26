/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.math.MathUtils;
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
/*     */ public final class ScreenUtils
/*     */ {
/*     */   public static void clear(Color color) {
/*  41 */     clear(color.r, color.g, color.b, color.a, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void clear(float r, float g, float b, float a) {
/*  46 */     clear(r, g, b, a, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void clear(Color color, boolean clearDepth) {
/*  53 */     clear(color.r, color.g, color.b, color.a, clearDepth);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void clear(float r, float g, float b, float a, boolean clearDepth) {
/*  59 */     Gdx.gl.glClearColor(r, g, b, a);
/*  60 */     int mask = 16384;
/*  61 */     if (clearDepth)
/*  62 */       mask |= 0x100; 
/*  63 */     Gdx.gl.glClear(mask);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TextureRegion getFrameBufferTexture() {
/*  71 */     int w = Gdx.graphics.getBackBufferWidth();
/*  72 */     int h = Gdx.graphics.getBackBufferHeight();
/*  73 */     return getFrameBufferTexture(0, 0, w, h);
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
/*     */   public static TextureRegion getFrameBufferTexture(int x, int y, int w, int h) {
/*  87 */     int potW = MathUtils.nextPowerOfTwo(w);
/*  88 */     int potH = MathUtils.nextPowerOfTwo(h);
/*     */     
/*  90 */     Pixmap pixmap = Pixmap.createFromFrameBuffer(x, y, w, h);
/*  91 */     Pixmap potPixmap = new Pixmap(potW, potH, Pixmap.Format.RGBA8888);
/*  92 */     potPixmap.setBlending(Pixmap.Blending.None);
/*  93 */     potPixmap.drawPixmap(pixmap, 0, 0);
/*  94 */     Texture texture = new Texture(potPixmap);
/*  95 */     TextureRegion textureRegion = new TextureRegion(texture, 0, h, w, -h);
/*  96 */     potPixmap.dispose();
/*  97 */     pixmap.dispose();
/*     */     
/*  99 */     return textureRegion;
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static Pixmap getFrameBufferPixmap(int x, int y, int w, int h) {
/* 105 */     return Pixmap.createFromFrameBuffer(x, y, w, h);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] getFrameBufferPixels(boolean flipY) {
/* 115 */     int w = Gdx.graphics.getBackBufferWidth();
/* 116 */     int h = Gdx.graphics.getBackBufferHeight();
/* 117 */     return getFrameBufferPixels(0, 0, w, h, flipY);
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
/*     */   public static byte[] getFrameBufferPixels(int x, int y, int w, int h, boolean flipY) {
/* 129 */     Gdx.gl.glPixelStorei(3333, 1);
/* 130 */     ByteBuffer pixels = BufferUtils.newByteBuffer(w * h * 4);
/* 131 */     Gdx.gl.glReadPixels(x, y, w, h, 6408, 5121, pixels);
/* 132 */     int numBytes = w * h * 4;
/* 133 */     byte[] lines = new byte[numBytes];
/* 134 */     if (flipY) {
/* 135 */       int numBytesPerLine = w * 4;
/* 136 */       for (int i = 0; i < h; i++) {
/* 137 */         pixels.position((h - i - 1) * numBytesPerLine);
/* 138 */         pixels.get(lines, i * numBytesPerLine, numBytesPerLine);
/*     */       } 
/*     */     } else {
/* 141 */       pixels.clear();
/* 142 */       pixels.get(lines);
/*     */     } 
/* 144 */     return lines;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\ScreenUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */