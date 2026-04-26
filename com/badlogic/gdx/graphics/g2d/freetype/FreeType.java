/*     */ package com.badlogic.gdx.graphics.g2d.freetype;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.LongMap;
/*     */ import com.badlogic.gdx.utils.SharedLibraryLoader;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FreeType
/*     */ {
/*     */   private static class Pointer
/*     */   {
/*     */     long address;
/*     */     
/*     */     Pointer(long address) {
/*  58 */       this.address = address;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Library extends Pointer implements Disposable {
/*  63 */     LongMap<ByteBuffer> fontData = new LongMap();
/*     */     
/*     */     Library(long address) {
/*  66 */       super(address);
/*     */     }
/*     */ 
/*     */     
/*     */     public void dispose() {
/*  71 */       doneFreeType(this.address);
/*  72 */       for (ByteBuffer buffer : this.fontData.values()) {
/*  73 */         if (BufferUtils.isUnsafeByteBuffer(buffer)) {
/*  74 */           BufferUtils.disposeUnsafeByteBuffer(buffer);
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private static native void doneFreeType(long param1Long);
/*     */     
/*     */     public FreeType.Face newFace(FileHandle fontFile, int faceIndex) {
/*  83 */       ByteBuffer buffer = null;
/*     */       try {
/*  85 */         buffer = fontFile.map();
/*  86 */       } catch (GdxRuntimeException gdxRuntimeException) {}
/*     */ 
/*     */       
/*  89 */       if (buffer == null) {
/*  90 */         InputStream input = fontFile.read();
/*     */         try {
/*  92 */           int fileSize = (int)fontFile.length();
/*  93 */           if (fileSize == 0) {
/*     */             
/*  95 */             byte[] data = StreamUtils.copyStreamToByteArray(input, 16384);
/*  96 */             buffer = BufferUtils.newUnsafeByteBuffer(data.length);
/*  97 */             BufferUtils.copy(data, 0, buffer, data.length);
/*     */           } else {
/*     */             
/* 100 */             buffer = BufferUtils.newUnsafeByteBuffer(fileSize);
/* 101 */             StreamUtils.copyStream(input, buffer);
/*     */           } 
/* 103 */         } catch (IOException ex) {
/* 104 */           throw new GdxRuntimeException(ex);
/*     */         } finally {
/* 106 */           StreamUtils.closeQuietly(input);
/*     */         } 
/*     */       } 
/* 109 */       return newMemoryFace(buffer, faceIndex);
/*     */     }
/*     */     
/*     */     public FreeType.Face newMemoryFace(byte[] data, int dataSize, int faceIndex) {
/* 113 */       ByteBuffer buffer = BufferUtils.newUnsafeByteBuffer(data.length);
/* 114 */       BufferUtils.copy(data, 0, buffer, data.length);
/* 115 */       return newMemoryFace(buffer, faceIndex);
/*     */     }
/*     */     
/*     */     public FreeType.Face newMemoryFace(ByteBuffer buffer, int faceIndex) {
/* 119 */       long face = newMemoryFace(this.address, buffer, buffer.remaining(), faceIndex);
/* 120 */       if (face == 0L) {
/* 121 */         if (BufferUtils.isUnsafeByteBuffer(buffer))
/* 122 */           BufferUtils.disposeUnsafeByteBuffer(buffer); 
/* 123 */         throw new GdxRuntimeException("Couldn't load font, FreeType error code: " + FreeType.getLastErrorCode());
/*     */       } 
/*     */       
/* 126 */       this.fontData.put(face, buffer);
/* 127 */       return new FreeType.Face(face, this);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long newMemoryFace(long param1Long, ByteBuffer param1ByteBuffer, int param1Int1, int param1Int2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public FreeType.Stroker createStroker() {
/* 142 */       long stroker = strokerNew(this.address);
/* 143 */       if (stroker == 0L) throw new GdxRuntimeException("Couldn't create FreeType stroker, FreeType error code: " + FreeType.getLastErrorCode()); 
/* 144 */       return new FreeType.Stroker(stroker);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long strokerNew(long param1Long);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Face
/*     */     extends Pointer
/*     */     implements Disposable
/*     */   {
/*     */     FreeType.Library library;
/*     */ 
/*     */     
/*     */     public Face(long address, FreeType.Library library) {
/* 162 */       super(address);
/* 163 */       this.library = library;
/*     */     }
/*     */ 
/*     */     
/*     */     public void dispose() {
/* 168 */       doneFace(this.address);
/* 169 */       ByteBuffer buffer = (ByteBuffer)this.library.fontData.get(this.address);
/* 170 */       if (buffer != null) {
/* 171 */         this.library.fontData.remove(this.address);
/* 172 */         if (BufferUtils.isUnsafeByteBuffer(buffer)) {
/* 173 */           BufferUtils.disposeUnsafeByteBuffer(buffer);
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private static native void doneFace(long param1Long);
/*     */     
/*     */     public int getFaceFlags() {
/* 182 */       return getFaceFlags(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getFaceFlags(long param1Long);
/*     */ 
/*     */     
/*     */     public int getStyleFlags() {
/* 190 */       return getStyleFlags(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getStyleFlags(long param1Long);
/*     */ 
/*     */     
/*     */     public int getNumGlyphs() {
/* 198 */       return getNumGlyphs(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getNumGlyphs(long param1Long);
/*     */ 
/*     */     
/*     */     public int getAscender() {
/* 206 */       return getAscender(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getAscender(long param1Long);
/*     */ 
/*     */     
/*     */     public int getDescender() {
/* 214 */       return getDescender(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getDescender(long param1Long);
/*     */ 
/*     */     
/*     */     public int getHeight() {
/* 222 */       return getHeight(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getHeight(long param1Long);
/*     */ 
/*     */     
/*     */     public int getMaxAdvanceWidth() {
/* 230 */       return getMaxAdvanceWidth(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getMaxAdvanceWidth(long param1Long);
/*     */ 
/*     */     
/*     */     public int getMaxAdvanceHeight() {
/* 238 */       return getMaxAdvanceHeight(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getMaxAdvanceHeight(long param1Long);
/*     */ 
/*     */     
/*     */     public int getUnderlinePosition() {
/* 246 */       return getUnderlinePosition(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getUnderlinePosition(long param1Long);
/*     */ 
/*     */     
/*     */     public int getUnderlineThickness() {
/* 254 */       return getUnderlineThickness(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getUnderlineThickness(long param1Long);
/*     */ 
/*     */     
/*     */     public boolean selectSize(int strikeIndex) {
/* 262 */       return selectSize(this.address, strikeIndex);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean selectSize(long param1Long, int param1Int);
/*     */ 
/*     */     
/*     */     public boolean setCharSize(int charWidth, int charHeight, int horzResolution, int vertResolution) {
/* 270 */       return setCharSize(this.address, charWidth, charHeight, horzResolution, vertResolution);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean setCharSize(long param1Long, int param1Int1, int param1Int2, int param1Int3, int param1Int4);
/*     */ 
/*     */     
/*     */     public boolean setPixelSizes(int pixelWidth, int pixelHeight) {
/* 278 */       return setPixelSizes(this.address, pixelWidth, pixelHeight);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean setPixelSizes(long param1Long, int param1Int1, int param1Int2);
/*     */ 
/*     */     
/*     */     public boolean loadGlyph(int glyphIndex, int loadFlags) {
/* 286 */       return loadGlyph(this.address, glyphIndex, loadFlags);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean loadGlyph(long param1Long, int param1Int1, int param1Int2);
/*     */ 
/*     */     
/*     */     public boolean loadChar(int charCode, int loadFlags) {
/* 294 */       return loadChar(this.address, charCode, loadFlags);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean loadChar(long param1Long, int param1Int1, int param1Int2);
/*     */ 
/*     */     
/*     */     public FreeType.GlyphSlot getGlyph() {
/* 302 */       return new FreeType.GlyphSlot(getGlyph(this.address));
/*     */     }
/*     */ 
/*     */     
/*     */     private static native long getGlyph(long param1Long);
/*     */ 
/*     */     
/*     */     public FreeType.Size getSize() {
/* 310 */       return new FreeType.Size(getSize(this.address));
/*     */     }
/*     */ 
/*     */     
/*     */     private static native long getSize(long param1Long);
/*     */ 
/*     */     
/*     */     public boolean hasKerning() {
/* 318 */       return hasKerning(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean hasKerning(long param1Long);
/*     */ 
/*     */     
/*     */     public int getKerning(int leftGlyph, int rightGlyph, int kernMode) {
/* 326 */       return getKerning(this.address, leftGlyph, rightGlyph, kernMode);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static native int getKerning(long param1Long, int param1Int1, int param1Int2, int param1Int3);
/*     */ 
/*     */ 
/*     */     
/*     */     public int getCharIndex(int charCode) {
/* 337 */       return getCharIndex(this.address, charCode);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getCharIndex(long param1Long, int param1Int);
/*     */   }
/*     */   
/*     */   public static class Size
/*     */     extends Pointer
/*     */   {
/*     */     Size(long address) {
/* 348 */       super(address);
/*     */     }
/*     */     
/*     */     public FreeType.SizeMetrics getMetrics() {
/* 352 */       return new FreeType.SizeMetrics(getMetrics(this.address));
/*     */     }
/*     */     
/*     */     private static native long getMetrics(long param1Long);
/*     */   }
/*     */   
/*     */   public static class SizeMetrics
/*     */     extends Pointer
/*     */   {
/*     */     SizeMetrics(long address) {
/* 362 */       super(address);
/*     */     }
/*     */     
/*     */     public int getXppem() {
/* 366 */       return getXppem(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getXppem(long param1Long);
/*     */ 
/*     */     
/*     */     public int getYppem() {
/* 374 */       return getYppem(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getYppem(long param1Long);
/*     */ 
/*     */     
/*     */     public int getXScale() {
/* 382 */       return getXscale(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getXscale(long param1Long);
/*     */ 
/*     */     
/*     */     public int getYscale() {
/* 390 */       return getYscale(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getYscale(long param1Long);
/*     */ 
/*     */     
/*     */     public int getAscender() {
/* 398 */       return getAscender(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getAscender(long param1Long);
/*     */ 
/*     */     
/*     */     public int getDescender() {
/* 406 */       return getDescender(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getDescender(long param1Long);
/*     */ 
/*     */     
/*     */     public int getHeight() {
/* 414 */       return getHeight(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getHeight(long param1Long);
/*     */ 
/*     */     
/*     */     public int getMaxAdvance() {
/* 422 */       return getMaxAdvance(this.address);
/*     */     }
/*     */     
/*     */     private static native int getMaxAdvance(long param1Long);
/*     */   }
/*     */   
/*     */   public static class GlyphSlot
/*     */     extends Pointer
/*     */   {
/*     */     GlyphSlot(long address) {
/* 432 */       super(address);
/*     */     }
/*     */     
/*     */     public FreeType.GlyphMetrics getMetrics() {
/* 436 */       return new FreeType.GlyphMetrics(getMetrics(this.address));
/*     */     }
/*     */ 
/*     */     
/*     */     private static native long getMetrics(long param1Long);
/*     */ 
/*     */     
/*     */     public int getLinearHoriAdvance() {
/* 444 */       return getLinearHoriAdvance(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getLinearHoriAdvance(long param1Long);
/*     */ 
/*     */     
/*     */     public int getLinearVertAdvance() {
/* 452 */       return getLinearVertAdvance(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getLinearVertAdvance(long param1Long);
/*     */ 
/*     */     
/*     */     public int getAdvanceX() {
/* 460 */       return getAdvanceX(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getAdvanceX(long param1Long);
/*     */ 
/*     */     
/*     */     public int getAdvanceY() {
/* 468 */       return getAdvanceY(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getAdvanceY(long param1Long);
/*     */ 
/*     */     
/*     */     public int getFormat() {
/* 476 */       return getFormat(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getFormat(long param1Long);
/*     */ 
/*     */     
/*     */     public FreeType.Bitmap getBitmap() {
/* 484 */       return new FreeType.Bitmap(getBitmap(this.address));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long getBitmap(long param1Long);
/*     */ 
/*     */     
/*     */     public int getBitmapLeft() {
/* 493 */       return getBitmapLeft(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getBitmapLeft(long param1Long);
/*     */ 
/*     */     
/*     */     public int getBitmapTop() {
/* 501 */       return getBitmapTop(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getBitmapTop(long param1Long);
/*     */ 
/*     */     
/*     */     public boolean renderGlyph(int renderMode) {
/* 509 */       return renderGlyph(this.address, renderMode);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native boolean renderGlyph(long param1Long, int param1Int);
/*     */ 
/*     */     
/*     */     public FreeType.Glyph getGlyph() {
/* 517 */       long glyph = getGlyph(this.address);
/* 518 */       if (glyph == 0L) throw new GdxRuntimeException("Couldn't get glyph, FreeType error code: " + FreeType.getLastErrorCode()); 
/* 519 */       return new FreeType.Glyph(glyph);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long getGlyph(long param1Long);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Glyph
/*     */     extends Pointer
/*     */     implements Disposable
/*     */   {
/*     */     private boolean rendered;
/*     */ 
/*     */     
/*     */     Glyph(long address) {
/* 537 */       super(address);
/*     */     }
/*     */ 
/*     */     
/*     */     public void dispose() {
/* 542 */       done(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native void done(long param1Long);
/*     */ 
/*     */     
/*     */     public void strokeBorder(FreeType.Stroker stroker, boolean inside) {
/* 550 */       this.address = strokeBorder(this.address, stroker.address, inside);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long strokeBorder(long param1Long1, long param1Long2, boolean param1Boolean);
/*     */ 
/*     */ 
/*     */     
/*     */     public void toBitmap(int renderMode) {
/* 560 */       long bitmap = toBitmap(this.address, renderMode);
/* 561 */       if (bitmap == 0L) throw new GdxRuntimeException("Couldn't render glyph, FreeType error code: " + FreeType.getLastErrorCode()); 
/* 562 */       this.address = bitmap;
/* 563 */       this.rendered = true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long toBitmap(long param1Long, int param1Int);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public FreeType.Bitmap getBitmap() {
/* 577 */       if (!this.rendered) {
/* 578 */         throw new GdxRuntimeException("Glyph is not yet rendered");
/*     */       }
/* 580 */       return new FreeType.Bitmap(getBitmap(this.address));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native long getBitmap(long param1Long);
/*     */ 
/*     */     
/*     */     public int getLeft() {
/* 589 */       if (!this.rendered) {
/* 590 */         throw new GdxRuntimeException("Glyph is not yet rendered");
/*     */       }
/* 592 */       return getLeft(this.address);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native int getLeft(long param1Long);
/*     */ 
/*     */     
/*     */     public int getTop() {
/* 601 */       if (!this.rendered) {
/* 602 */         throw new GdxRuntimeException("Glyph is not yet rendered");
/*     */       }
/* 604 */       return getTop(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getTop(long param1Long);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Bitmap
/*     */     extends Pointer
/*     */   {
/*     */     Bitmap(long address) {
/* 616 */       super(address);
/*     */     }
/*     */     
/*     */     public int getRows() {
/* 620 */       return getRows(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getRows(long param1Long);
/*     */ 
/*     */     
/*     */     public int getWidth() {
/* 628 */       return getWidth(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getWidth(long param1Long);
/*     */ 
/*     */     
/*     */     public int getPitch() {
/* 636 */       return getPitch(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getPitch(long param1Long);
/*     */ 
/*     */     
/*     */     public ByteBuffer getBuffer() {
/* 644 */       if (getRows() == 0)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 650 */         return BufferUtils.newByteBuffer(1); } 
/* 651 */       return getBuffer(this.address);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native ByteBuffer getBuffer(long param1Long);
/*     */ 
/*     */     
/*     */     public Pixmap getPixmap(Pixmap.Format format, Color color, float gamma) {
/*     */       Pixmap pixmap;
/* 661 */       int width = getWidth(), rows = getRows();
/* 662 */       ByteBuffer src = getBuffer();
/*     */       
/* 664 */       int pixelMode = getPixelMode();
/* 665 */       int rowBytes = Math.abs(getPitch());
/* 666 */       if (color == Color.WHITE && pixelMode == FreeType.FT_PIXEL_MODE_GRAY && rowBytes == width && gamma == 1.0F) {
/* 667 */         pixmap = new Pixmap(width, rows, Pixmap.Format.Alpha);
/* 668 */         BufferUtils.copy(src, pixmap.getPixels(), pixmap.getPixels().capacity());
/*     */       } else {
/* 670 */         pixmap = new Pixmap(width, rows, Pixmap.Format.RGBA8888);
/* 671 */         int rgba = Color.rgba8888(color);
/* 672 */         byte[] srcRow = new byte[rowBytes];
/* 673 */         int[] dstRow = new int[width];
/* 674 */         IntBuffer dst = pixmap.getPixels().asIntBuffer();
/* 675 */         if (pixelMode == FreeType.FT_PIXEL_MODE_MONO) {
/*     */           
/* 677 */           for (int y = 0; y < rows; y++) {
/* 678 */             src.get(srcRow);
/* 679 */             for (int i = 0, x = 0; x < width; i++, x += 8) {
/* 680 */               byte b = srcRow[i];
/* 681 */               for (int ii = 0, n = Math.min(8, width - x); ii < n; ii++) {
/* 682 */                 if ((b & 1 << 7 - ii) != 0) {
/* 683 */                   dstRow[x + ii] = rgba;
/*     */                 } else {
/* 685 */                   dstRow[x + ii] = 0;
/*     */                 } 
/*     */               } 
/* 688 */             }  dst.put(dstRow);
/*     */           } 
/*     */         } else {
/*     */           
/* 692 */           int rgb = rgba & 0xFFFFFF00;
/* 693 */           int a = rgba & 0xFF;
/* 694 */           for (int y = 0; y < rows; y++) {
/* 695 */             src.get(srcRow);
/* 696 */             for (int x = 0; x < width; x++) {
/*     */ 
/*     */ 
/*     */               
/* 700 */               int alpha = srcRow[x] & 0xFF;
/* 701 */               if (alpha == 0) {
/* 702 */                 dstRow[x] = rgb;
/* 703 */               } else if (alpha == 255) {
/* 704 */                 dstRow[x] = rgb | a;
/*     */               } else {
/* 706 */                 dstRow[x] = rgb | (int)(a * (float)Math.pow((alpha / 255.0F), gamma));
/*     */               } 
/* 708 */             }  dst.put(dstRow);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 713 */       Pixmap converted = pixmap;
/* 714 */       if (format != pixmap.getFormat()) {
/* 715 */         converted = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), format);
/* 716 */         converted.setBlending(Pixmap.Blending.None);
/* 717 */         converted.drawPixmap(pixmap, 0, 0);
/* 718 */         converted.setBlending(Pixmap.Blending.SourceOver);
/* 719 */         pixmap.dispose();
/*     */       } 
/* 721 */       return converted;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getNumGray() {
/* 726 */       return getNumGray(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getNumGray(long param1Long);
/*     */ 
/*     */     
/*     */     public int getPixelMode() {
/* 734 */       return getPixelMode(this.address);
/*     */     }
/*     */     
/*     */     private static native int getPixelMode(long param1Long);
/*     */   }
/*     */   
/*     */   public static class GlyphMetrics
/*     */     extends Pointer
/*     */   {
/*     */     GlyphMetrics(long address) {
/* 744 */       super(address);
/*     */     }
/*     */     
/*     */     public int getWidth() {
/* 748 */       return getWidth(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getWidth(long param1Long);
/*     */ 
/*     */     
/*     */     public int getHeight() {
/* 756 */       return getHeight(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getHeight(long param1Long);
/*     */ 
/*     */     
/*     */     public int getHoriBearingX() {
/* 764 */       return getHoriBearingX(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getHoriBearingX(long param1Long);
/*     */ 
/*     */     
/*     */     public int getHoriBearingY() {
/* 772 */       return getHoriBearingY(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getHoriBearingY(long param1Long);
/*     */ 
/*     */     
/*     */     public int getHoriAdvance() {
/* 780 */       return getHoriAdvance(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getHoriAdvance(long param1Long);
/*     */ 
/*     */     
/*     */     public int getVertBearingX() {
/* 788 */       return getVertBearingX(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getVertBearingX(long param1Long);
/*     */ 
/*     */     
/*     */     public int getVertBearingY() {
/* 796 */       return getVertBearingY(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native int getVertBearingY(long param1Long);
/*     */ 
/*     */     
/*     */     public int getVertAdvance() {
/* 804 */       return getVertAdvance(this.address);
/*     */     }
/*     */     
/*     */     private static native int getVertAdvance(long param1Long);
/*     */   }
/*     */   
/*     */   public static class Stroker
/*     */     extends Pointer
/*     */     implements Disposable {
/*     */     Stroker(long address) {
/* 814 */       super(address);
/*     */     }
/*     */     
/*     */     public void set(int radius, int lineCap, int lineJoin, int miterLimit) {
/* 818 */       set(this.address, radius, lineCap, lineJoin, miterLimit);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static native void set(long param1Long, int param1Int1, int param1Int2, int param1Int3, int param1Int4);
/*     */ 
/*     */     
/*     */     public void dispose() {
/* 827 */       done(this.address);
/*     */     }
/*     */ 
/*     */     
/*     */     private static native void done(long param1Long);
/*     */   }
/*     */ 
/*     */   
/* 835 */   public static int FT_PIXEL_MODE_NONE = 0;
/* 836 */   public static int FT_PIXEL_MODE_MONO = 1;
/* 837 */   public static int FT_PIXEL_MODE_GRAY = 2;
/* 838 */   public static int FT_PIXEL_MODE_GRAY2 = 3;
/* 839 */   public static int FT_PIXEL_MODE_GRAY4 = 4;
/* 840 */   public static int FT_PIXEL_MODE_LCD = 5;
/* 841 */   public static int FT_PIXEL_MODE_LCD_V = 6;
/*     */   
/*     */   private static int encode(char a, char b, char c, char d) {
/* 844 */     return a << 24 | b << 16 | c << 8 | d;
/*     */   }
/*     */   static native int getLastErrorCode();
/* 847 */   public static int FT_ENCODING_NONE = 0;
/* 848 */   public static int FT_ENCODING_MS_SYMBOL = encode('s', 'y', 'm', 'b');
/* 849 */   public static int FT_ENCODING_UNICODE = encode('u', 'n', 'i', 'c');
/* 850 */   public static int FT_ENCODING_SJIS = encode('s', 'j', 'i', 's');
/* 851 */   public static int FT_ENCODING_GB2312 = encode('g', 'b', ' ', ' ');
/* 852 */   public static int FT_ENCODING_BIG5 = encode('b', 'i', 'g', '5');
/* 853 */   public static int FT_ENCODING_WANSUNG = encode('w', 'a', 'n', 's');
/* 854 */   public static int FT_ENCODING_JOHAB = encode('j', 'o', 'h', 'a');
/* 855 */   public static int FT_ENCODING_ADOBE_STANDARD = encode('A', 'D', 'O', 'B');
/* 856 */   public static int FT_ENCODING_ADOBE_EXPERT = encode('A', 'D', 'B', 'E');
/* 857 */   public static int FT_ENCODING_ADOBE_CUSTOM = encode('A', 'D', 'B', 'C');
/* 858 */   public static int FT_ENCODING_ADOBE_LATIN_1 = encode('l', 'a', 't', '1');
/* 859 */   public static int FT_ENCODING_OLD_LATIN_2 = encode('l', 'a', 't', '2');
/* 860 */   public static int FT_ENCODING_APPLE_ROMAN = encode('a', 'r', 'm', 'n');
/*     */   
/* 862 */   public static int FT_FACE_FLAG_SCALABLE = 1;
/* 863 */   public static int FT_FACE_FLAG_FIXED_SIZES = 2;
/* 864 */   public static int FT_FACE_FLAG_FIXED_WIDTH = 4;
/* 865 */   public static int FT_FACE_FLAG_SFNT = 8;
/* 866 */   public static int FT_FACE_FLAG_HORIZONTAL = 16;
/* 867 */   public static int FT_FACE_FLAG_VERTICAL = 32;
/* 868 */   public static int FT_FACE_FLAG_KERNING = 64;
/* 869 */   public static int FT_FACE_FLAG_FAST_GLYPHS = 128;
/* 870 */   public static int FT_FACE_FLAG_MULTIPLE_MASTERS = 256;
/* 871 */   public static int FT_FACE_FLAG_GLYPH_NAMES = 512;
/* 872 */   public static int FT_FACE_FLAG_EXTERNAL_STREAM = 1024;
/* 873 */   public static int FT_FACE_FLAG_HINTER = 2048;
/* 874 */   public static int FT_FACE_FLAG_CID_KEYED = 4096;
/* 875 */   public static int FT_FACE_FLAG_TRICKY = 8192;
/*     */   
/* 877 */   public static int FT_STYLE_FLAG_ITALIC = 1;
/* 878 */   public static int FT_STYLE_FLAG_BOLD = 2;
/*     */   
/* 880 */   public static int FT_LOAD_DEFAULT = 0;
/* 881 */   public static int FT_LOAD_NO_SCALE = 1;
/* 882 */   public static int FT_LOAD_NO_HINTING = 2;
/* 883 */   public static int FT_LOAD_RENDER = 4;
/* 884 */   public static int FT_LOAD_NO_BITMAP = 8;
/* 885 */   public static int FT_LOAD_VERTICAL_LAYOUT = 16;
/* 886 */   public static int FT_LOAD_FORCE_AUTOHINT = 32;
/* 887 */   public static int FT_LOAD_CROP_BITMAP = 64;
/* 888 */   public static int FT_LOAD_PEDANTIC = 128;
/* 889 */   public static int FT_LOAD_IGNORE_GLOBAL_ADVANCE_WIDTH = 512;
/* 890 */   public static int FT_LOAD_NO_RECURSE = 1024;
/* 891 */   public static int FT_LOAD_IGNORE_TRANSFORM = 2048;
/* 892 */   public static int FT_LOAD_MONOCHROME = 4096;
/* 893 */   public static int FT_LOAD_LINEAR_DESIGN = 8192;
/* 894 */   public static int FT_LOAD_NO_AUTOHINT = 32768;
/*     */   
/* 896 */   public static int FT_LOAD_TARGET_NORMAL = 0;
/* 897 */   public static int FT_LOAD_TARGET_LIGHT = 65536;
/* 898 */   public static int FT_LOAD_TARGET_MONO = 131072;
/* 899 */   public static int FT_LOAD_TARGET_LCD = 196608;
/* 900 */   public static int FT_LOAD_TARGET_LCD_V = 262144;
/*     */   
/* 902 */   public static int FT_RENDER_MODE_NORMAL = 0;
/* 903 */   public static int FT_RENDER_MODE_LIGHT = 1;
/* 904 */   public static int FT_RENDER_MODE_MONO = 2;
/* 905 */   public static int FT_RENDER_MODE_LCD = 3;
/* 906 */   public static int FT_RENDER_MODE_LCD_V = 4;
/* 907 */   public static int FT_RENDER_MODE_MAX = 5;
/*     */   
/* 909 */   public static int FT_KERNING_DEFAULT = 0;
/* 910 */   public static int FT_KERNING_UNFITTED = 1;
/* 911 */   public static int FT_KERNING_UNSCALED = 2;
/*     */   
/* 913 */   public static int FT_STROKER_LINECAP_BUTT = 0;
/* 914 */   public static int FT_STROKER_LINECAP_ROUND = 1;
/* 915 */   public static int FT_STROKER_LINECAP_SQUARE = 2;
/*     */   
/* 917 */   public static int FT_STROKER_LINEJOIN_ROUND = 0;
/* 918 */   public static int FT_STROKER_LINEJOIN_BEVEL = 1;
/* 919 */   public static int FT_STROKER_LINEJOIN_MITER_VARIABLE = 2;
/* 920 */   public static int FT_STROKER_LINEJOIN_MITER = FT_STROKER_LINEJOIN_MITER_VARIABLE;
/* 921 */   public static int FT_STROKER_LINEJOIN_MITER_FIXED = 3;
/*     */   
/*     */   public static Library initFreeType() {
/* 924 */     (new SharedLibraryLoader()).load("gdx-freetype");
/* 925 */     long address = initFreeTypeJni();
/* 926 */     if (address == 0L) {
/* 927 */       throw new GdxRuntimeException("Couldn't initialize FreeType library, FreeType error code: " + getLastErrorCode());
/*     */     }
/* 929 */     return new Library(address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static native long initFreeTypeJni();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toInt(int value) {
/* 943 */     return (value + 63 & 0xFFFFFFC0) >> 6;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\freetype\FreeType.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */