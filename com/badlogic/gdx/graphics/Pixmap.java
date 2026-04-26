/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.Net;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g2d.Gdx2DPixmap;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.io.IOException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Pixmap
/*     */   implements Disposable
/*     */ {
/*     */   public enum Format
/*     */   {
/*  48 */     Alpha, Intensity, LuminanceAlpha, RGB565, RGBA4444, RGB888, RGBA8888;
/*     */     
/*     */     public static int toGdx2DPixmapFormat(Format format) {
/*  51 */       if (format == Alpha) return 1; 
/*  52 */       if (format == Intensity) return 1; 
/*  53 */       if (format == LuminanceAlpha) return 2; 
/*  54 */       if (format == RGB565) return 5; 
/*  55 */       if (format == RGBA4444) return 6; 
/*  56 */       if (format == RGB888) return 3; 
/*  57 */       if (format == RGBA8888) return 4; 
/*  58 */       throw new GdxRuntimeException("Unknown Format: " + format);
/*     */     }
/*     */     
/*     */     public static Format fromGdx2DPixmapFormat(int format) {
/*  62 */       if (format == 1) return Alpha; 
/*  63 */       if (format == 2) return LuminanceAlpha; 
/*  64 */       if (format == 5) return RGB565; 
/*  65 */       if (format == 6) return RGBA4444; 
/*  66 */       if (format == 3) return RGB888; 
/*  67 */       if (format == 4) return RGBA8888; 
/*  68 */       throw new GdxRuntimeException("Unknown Gdx2DPixmap Format: " + format);
/*     */     }
/*     */     
/*     */     public static int toGlFormat(Format format) {
/*  72 */       return Gdx2DPixmap.toGlFormat(toGdx2DPixmapFormat(format));
/*     */     }
/*     */     
/*     */     public static int toGlType(Format format) {
/*  76 */       return Gdx2DPixmap.toGlType(toGdx2DPixmapFormat(format));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Blending
/*     */   {
/*  83 */     None, SourceOver;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public enum Filter
/*     */   {
/*  90 */     NearestNeighbour, BiLinear;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Pixmap createFromFrameBuffer(int x, int y, int w, int h) {
/* 100 */     Gdx.gl.glPixelStorei(3333, 1);
/*     */     
/* 102 */     Pixmap pixmap = new Pixmap(w, h, Format.RGBA8888);
/* 103 */     ByteBuffer pixels = pixmap.getPixels();
/* 104 */     Gdx.gl.glReadPixels(x, y, w, h, 6408, 5121, pixels);
/*     */     
/* 106 */     return pixmap;
/*     */   }
/*     */   
/* 109 */   private Blending blending = Blending.SourceOver;
/* 110 */   private Filter filter = Filter.BiLinear;
/*     */   
/*     */   final Gdx2DPixmap pixmap;
/* 113 */   int color = 0;
/*     */ 
/*     */   
/*     */   private boolean disposed;
/*     */ 
/*     */   
/*     */   public void setBlending(Blending blending) {
/* 120 */     this.blending = blending;
/* 121 */     this.pixmap.setBlend((blending == Blending.None) ? 0 : 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFilter(Filter filter) {
/* 128 */     this.filter = filter;
/* 129 */     this.pixmap.setScale((filter == Filter.NearestNeighbour) ? 0 : 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pixmap(int width, int height, Format format) {
/* 137 */     this.pixmap = new Gdx2DPixmap(width, height, Format.toGdx2DPixmapFormat(format));
/* 138 */     setColor(0.0F, 0.0F, 0.0F, 0.0F);
/* 139 */     fill();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pixmap(byte[] encodedData, int offset, int len) {
/*     */     try {
/* 150 */       this.pixmap = new Gdx2DPixmap(encodedData, offset, len, 0);
/* 151 */     } catch (IOException e) {
/* 152 */       throw new GdxRuntimeException("Couldn't load pixmap from image data", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Pixmap(FileHandle file) {
/*     */     try {
/* 162 */       byte[] bytes = file.readBytes();
/* 163 */       this.pixmap = new Gdx2DPixmap(bytes, 0, bytes.length, 0);
/* 164 */     } catch (Exception e) {
/* 165 */       throw new GdxRuntimeException("Couldn't load file: " + file, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Pixmap(Gdx2DPixmap pixmap) {
/* 172 */     this.pixmap = pixmap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void downloadFromUrl(String url, final DownloadPixmapResponseListener responseListener) {
/* 182 */     Net.HttpRequest request = new Net.HttpRequest("GET");
/* 183 */     request.setUrl(url);
/* 184 */     Gdx.net.sendHttpRequest(request, new Net.HttpResponseListener()
/*     */         {
/*     */           public void handleHttpResponse(Net.HttpResponse httpResponse) {
/* 187 */             final byte[] result = httpResponse.getResult();
/* 188 */             Gdx.app.postRunnable(new Runnable()
/*     */                 {
/*     */                   public void run() {
/*     */                     try {
/* 192 */                       Pixmap pixmap = new Pixmap(result, 0, result.length);
/* 193 */                       responseListener.downloadComplete(pixmap);
/* 194 */                     } catch (Throwable t) {
/* 195 */                       Pixmap.null.this.failed(t);
/*     */                     } 
/*     */                   }
/*     */                 });
/*     */           }
/*     */ 
/*     */           
/*     */           public void failed(Throwable t) {
/* 203 */             responseListener.downloadFailed(t);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void cancelled() {}
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(int color) {
/* 216 */     this.color = color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/* 226 */     this.color = Color.rgba8888(r, g, b, a);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 232 */     this.color = Color.rgba8888(color.r, color.g, color.b, color.a);
/*     */   }
/*     */ 
/*     */   
/*     */   public void fill() {
/* 237 */     this.pixmap.clear(this.color);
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
/*     */   public void drawLine(int x, int y, int x2, int y2) {
/* 254 */     this.pixmap.drawLine(x, y, x2, y2, this.color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawRectangle(int x, int y, int width, int height) {
/* 265 */     this.pixmap.drawRect(x, y, width, height, this.color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawPixmap(Pixmap pixmap, int x, int y) {
/* 274 */     drawPixmap(pixmap, x, y, 0, 0, pixmap.getWidth(), pixmap.getHeight());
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
/*     */   public void drawPixmap(Pixmap pixmap, int x, int y, int srcx, int srcy, int srcWidth, int srcHeight) {
/* 287 */     this.pixmap.drawPixmap(pixmap.pixmap, srcx, srcy, x, y, srcWidth, srcHeight);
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
/*     */   public void drawPixmap(Pixmap pixmap, int srcx, int srcy, int srcWidth, int srcHeight, int dstx, int dsty, int dstWidth, int dstHeight) {
/* 305 */     this.pixmap.drawPixmap(pixmap.pixmap, srcx, srcy, srcWidth, srcHeight, dstx, dsty, dstWidth, dstHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fillRectangle(int x, int y, int width, int height) {
/* 316 */     this.pixmap.fillRect(x, y, width, height, this.color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawCircle(int x, int y, int radius) {
/* 325 */     this.pixmap.drawCircle(x, y, radius, this.color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fillCircle(int x, int y, int radius) {
/* 334 */     this.pixmap.fillCircle(x, y, radius, this.color);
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
/*     */   public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
/* 346 */     this.pixmap.fillTriangle(x1, y1, x2, y2, x3, y3, this.color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPixel(int x, int y) {
/* 355 */     return this.pixmap.getPixel(x, y);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 360 */     return this.pixmap.getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 365 */     return this.pixmap.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 370 */     if (this.disposed) throw new GdxRuntimeException("Pixmap already disposed!"); 
/* 371 */     this.pixmap.dispose();
/* 372 */     this.disposed = true;
/*     */   }
/*     */   
/*     */   public boolean isDisposed() {
/* 376 */     return this.disposed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawPixel(int x, int y) {
/* 384 */     this.pixmap.setPixel(x, y, this.color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawPixel(int x, int y, int color) {
/* 393 */     this.pixmap.setPixel(x, y, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getGLFormat() {
/* 400 */     return this.pixmap.getGLFormat();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getGLInternalFormat() {
/* 407 */     return this.pixmap.getGLInternalFormat();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getGLType() {
/* 414 */     return this.pixmap.getGLType();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer getPixels() {
/* 423 */     if (this.disposed) throw new GdxRuntimeException("Pixmap already disposed"); 
/* 424 */     return this.pixmap.getPixels();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPixels(ByteBuffer pixels) {
/* 430 */     ByteBuffer dst = this.pixmap.getPixels();
/* 431 */     BufferUtils.copy(pixels, dst, dst.limit());
/*     */   }
/*     */ 
/*     */   
/*     */   public Format getFormat() {
/* 436 */     return Format.fromGdx2DPixmapFormat(this.pixmap.getFormat());
/*     */   }
/*     */ 
/*     */   
/*     */   public Blending getBlending() {
/* 441 */     return this.blending;
/*     */   }
/*     */ 
/*     */   
/*     */   public Filter getFilter() {
/* 446 */     return this.filter;
/*     */   }
/*     */   
/*     */   public static interface DownloadPixmapResponseListener {
/*     */     void downloadComplete(Pixmap param1Pixmap);
/*     */     
/*     */     void downloadFailed(Throwable param1Throwable);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\Pixmap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */