/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.ByteArray;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.zip.CRC32;
/*     */ import java.util.zip.CheckedOutputStream;
/*     */ import java.util.zip.Deflater;
/*     */ import java.util.zip.DeflaterOutputStream;
/*     */ import java.util.zip.InflaterInputStream;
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
/*     */ public class PixmapIO
/*     */ {
/*     */   public static void writeCIM(FileHandle file, Pixmap pixmap) {
/*  49 */     CIM.write(file, pixmap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Pixmap readCIM(FileHandle file) {
/*  56 */     return CIM.read(file);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writePNG(FileHandle file, Pixmap pixmap, int compression, boolean flipY) {
/*     */     try {
/*  64 */       PNG writer = new PNG((int)((pixmap.getWidth() * pixmap.getHeight()) * 1.5F));
/*     */       try {
/*  66 */         writer.setFlipY(flipY);
/*  67 */         writer.setCompression(compression);
/*  68 */         writer.write(file, pixmap);
/*     */       } finally {
/*  70 */         writer.dispose();
/*     */       } 
/*  72 */     } catch (IOException ex) {
/*  73 */       throw new GdxRuntimeException("Error writing PNG: " + file, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writePNG(FileHandle file, Pixmap pixmap) {
/*  80 */     writePNG(file, pixmap, -1, false);
/*     */   }
/*     */   
/*     */   private static class CIM
/*     */   {
/*     */     private static final int BUFFER_SIZE = 32000;
/*  86 */     private static final byte[] writeBuffer = new byte[32000];
/*  87 */     private static final byte[] readBuffer = new byte[32000];
/*     */     
/*     */     public static void write(FileHandle file, Pixmap pixmap) {
/*  90 */       DataOutputStream out = null;
/*     */       
/*     */       try {
/*  93 */         DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(file.write(false));
/*  94 */         out = new DataOutputStream(deflaterOutputStream);
/*  95 */         out.writeInt(pixmap.getWidth());
/*  96 */         out.writeInt(pixmap.getHeight());
/*  97 */         out.writeInt(Pixmap.Format.toGdx2DPixmapFormat(pixmap.getFormat()));
/*     */         
/*  99 */         ByteBuffer pixelBuf = pixmap.getPixels();
/* 100 */         pixelBuf.position(0);
/* 101 */         pixelBuf.limit(pixelBuf.capacity());
/*     */         
/* 103 */         int remainingBytes = pixelBuf.capacity() % 32000;
/* 104 */         int iterations = pixelBuf.capacity() / 32000;
/*     */         
/* 106 */         synchronized (writeBuffer) {
/* 107 */           for (int i = 0; i < iterations; i++) {
/* 108 */             pixelBuf.get(writeBuffer);
/* 109 */             out.write(writeBuffer);
/*     */           } 
/*     */           
/* 112 */           pixelBuf.get(writeBuffer, 0, remainingBytes);
/* 113 */           out.write(writeBuffer, 0, remainingBytes);
/*     */         } 
/*     */         
/* 116 */         pixelBuf.position(0);
/* 117 */         pixelBuf.limit(pixelBuf.capacity());
/* 118 */       } catch (Exception e) {
/* 119 */         throw new GdxRuntimeException("Couldn't write Pixmap to file '" + file + "'", e);
/*     */       } finally {
/* 121 */         StreamUtils.closeQuietly(out);
/*     */       } 
/*     */     }
/*     */     
/*     */     public static Pixmap read(FileHandle file) {
/* 126 */       DataInputStream in = null;
/*     */       
/*     */       try {
/* 129 */         in = new DataInputStream(new InflaterInputStream(new BufferedInputStream(file.read())));
/* 130 */         int width = in.readInt();
/* 131 */         int height = in.readInt();
/* 132 */         Pixmap.Format format = Pixmap.Format.fromGdx2DPixmapFormat(in.readInt());
/* 133 */         Pixmap pixmap = new Pixmap(width, height, format);
/*     */         
/* 135 */         ByteBuffer pixelBuf = pixmap.getPixels();
/* 136 */         pixelBuf.position(0);
/* 137 */         pixelBuf.limit(pixelBuf.capacity());
/*     */         
/* 139 */         synchronized (readBuffer) {
/* 140 */           int readBytes = 0;
/* 141 */           while ((readBytes = in.read(readBuffer)) > 0) {
/* 142 */             pixelBuf.put(readBuffer, 0, readBytes);
/*     */           }
/*     */         } 
/*     */         
/* 146 */         pixelBuf.position(0);
/* 147 */         pixelBuf.limit(pixelBuf.capacity());
/* 148 */         return pixmap;
/* 149 */       } catch (Exception e) {
/* 150 */         throw new GdxRuntimeException("Couldn't read Pixmap from file '" + file + "'", e);
/*     */       } finally {
/* 152 */         StreamUtils.closeQuietly(in);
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
/*     */   public static class PNG
/*     */     implements Disposable
/*     */   {
/* 184 */     private static final byte[] SIGNATURE = new byte[] { -119, 80, 78, 71, 13, 10, 26, 10 };
/*     */     
/*     */     private static final int IHDR = 1229472850;
/*     */     
/*     */     private static final int IDAT = 1229209940;
/*     */     
/*     */     private static final int IEND = 1229278788;
/*     */     
/*     */     private static final byte COLOR_ARGB = 6;
/*     */     
/*     */     private static final byte COMPRESSION_DEFLATE = 0;
/*     */     private static final byte FILTER_NONE = 0;
/*     */     private static final byte INTERLACE_NONE = 0;
/*     */     
/*     */     public PNG() {
/* 199 */       this(16384);
/*     */     }
/*     */     private static final byte PAETH = 4; private final ChunkBuffer buffer; private final Deflater deflater; private ByteArray lineOutBytes; private ByteArray curLineBytes; private ByteArray prevLineBytes; private boolean flipY = true; private int lastLineLen;
/*     */     public PNG(int initialBufferSize) {
/* 203 */       this.buffer = new ChunkBuffer(initialBufferSize);
/* 204 */       this.deflater = new Deflater();
/*     */     }
/*     */ 
/*     */     
/*     */     public void setFlipY(boolean flipY) {
/* 209 */       this.flipY = flipY;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setCompression(int level) {
/* 214 */       this.deflater.setLevel(level);
/*     */     }
/*     */     
/*     */     public void write(FileHandle file, Pixmap pixmap) throws IOException {
/* 218 */       OutputStream output = file.write(false);
/*     */       try {
/* 220 */         write(output, pixmap);
/*     */       } finally {
/* 222 */         StreamUtils.closeQuietly(output);
/*     */       } 
/*     */     }
/*     */     
/*     */     public void write(OutputStream output, Pixmap pixmap) throws IOException {
/*     */       byte[] lineOut, curLine, prevLine;
/* 228 */       DeflaterOutputStream deflaterOutput = new DeflaterOutputStream(this.buffer, this.deflater);
/* 229 */       DataOutputStream dataOutput = new DataOutputStream(output);
/* 230 */       dataOutput.write(SIGNATURE);
/*     */       
/* 232 */       this.buffer.writeInt(1229472850);
/* 233 */       this.buffer.writeInt(pixmap.getWidth());
/* 234 */       this.buffer.writeInt(pixmap.getHeight());
/* 235 */       this.buffer.writeByte(8);
/* 236 */       this.buffer.writeByte(6);
/* 237 */       this.buffer.writeByte(0);
/* 238 */       this.buffer.writeByte(0);
/* 239 */       this.buffer.writeByte(0);
/* 240 */       this.buffer.endChunk(dataOutput);
/*     */       
/* 242 */       this.buffer.writeInt(1229209940);
/* 243 */       this.deflater.reset();
/*     */       
/* 245 */       int lineLen = pixmap.getWidth() * 4;
/*     */       
/* 247 */       if (this.lineOutBytes == null) {
/* 248 */         lineOut = (this.lineOutBytes = new ByteArray(lineLen)).items;
/* 249 */         curLine = (this.curLineBytes = new ByteArray(lineLen)).items;
/* 250 */         prevLine = (this.prevLineBytes = new ByteArray(lineLen)).items;
/*     */       } else {
/* 252 */         lineOut = this.lineOutBytes.ensureCapacity(lineLen);
/* 253 */         curLine = this.curLineBytes.ensureCapacity(lineLen);
/* 254 */         prevLine = this.prevLineBytes.ensureCapacity(lineLen);
/* 255 */         for (int i = 0, n = this.lastLineLen; i < n; i++)
/* 256 */           prevLine[i] = 0; 
/*     */       } 
/* 258 */       this.lastLineLen = lineLen;
/*     */       
/* 260 */       ByteBuffer pixels = pixmap.getPixels();
/* 261 */       int oldPosition = pixels.position();
/* 262 */       boolean rgba8888 = (pixmap.getFormat() == Pixmap.Format.RGBA8888);
/* 263 */       for (int y = 0, h = pixmap.getHeight(); y < h; y++) {
/* 264 */         int py = this.flipY ? (h - y - 1) : y;
/* 265 */         if (rgba8888) {
/* 266 */           pixels.position(py * lineLen);
/* 267 */           pixels.get(curLine, 0, lineLen);
/*     */         } else {
/* 269 */           for (int px = 0, i = 0; px < pixmap.getWidth(); px++) {
/* 270 */             int pixel = pixmap.getPixel(px, py);
/* 271 */             curLine[i++] = (byte)(pixel >> 24 & 0xFF);
/* 272 */             curLine[i++] = (byte)(pixel >> 16 & 0xFF);
/* 273 */             curLine[i++] = (byte)(pixel >> 8 & 0xFF);
/* 274 */             curLine[i++] = (byte)(pixel & 0xFF);
/*     */           } 
/*     */         } 
/*     */         
/* 278 */         lineOut[0] = (byte)(curLine[0] - prevLine[0]);
/* 279 */         lineOut[1] = (byte)(curLine[1] - prevLine[1]);
/* 280 */         lineOut[2] = (byte)(curLine[2] - prevLine[2]);
/* 281 */         lineOut[3] = (byte)(curLine[3] - prevLine[3]);
/*     */         
/* 283 */         for (int x = 4; x < lineLen; x++) {
/* 284 */           int a = curLine[x - 4] & 0xFF;
/* 285 */           int b = prevLine[x] & 0xFF;
/* 286 */           int c = prevLine[x - 4] & 0xFF;
/* 287 */           int p = a + b - c;
/* 288 */           int pa = p - a;
/* 289 */           if (pa < 0) pa = -pa; 
/* 290 */           int pb = p - b;
/* 291 */           if (pb < 0) pb = -pb; 
/* 292 */           int pc = p - c;
/* 293 */           if (pc < 0) pc = -pc; 
/* 294 */           if (pa <= pb && pa <= pc) {
/* 295 */             c = a;
/* 296 */           } else if (pb <= pc) {
/* 297 */             c = b;
/* 298 */           }  lineOut[x] = (byte)(curLine[x] - c);
/*     */         } 
/*     */         
/* 301 */         deflaterOutput.write(4);
/* 302 */         deflaterOutput.write(lineOut, 0, lineLen);
/*     */         
/* 304 */         byte[] temp = curLine;
/* 305 */         curLine = prevLine;
/* 306 */         prevLine = temp;
/*     */       } 
/* 308 */       pixels.position(oldPosition);
/* 309 */       deflaterOutput.finish();
/* 310 */       this.buffer.endChunk(dataOutput);
/*     */       
/* 312 */       this.buffer.writeInt(1229278788);
/* 313 */       this.buffer.endChunk(dataOutput);
/*     */       
/* 315 */       output.flush();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void dispose() {
/* 321 */       this.deflater.end();
/*     */     }
/*     */     
/*     */     static class ChunkBuffer extends DataOutputStream {
/*     */       final ByteArrayOutputStream buffer;
/*     */       final CRC32 crc;
/*     */       
/*     */       ChunkBuffer(int initialSize) {
/* 329 */         this(new ByteArrayOutputStream(initialSize), new CRC32());
/*     */       }
/*     */       
/*     */       private ChunkBuffer(ByteArrayOutputStream buffer, CRC32 crc) {
/* 333 */         super(new CheckedOutputStream(buffer, crc));
/* 334 */         this.buffer = buffer;
/* 335 */         this.crc = crc;
/*     */       }
/*     */       
/*     */       public void endChunk(DataOutputStream target) throws IOException {
/* 339 */         flush();
/* 340 */         target.writeInt(this.buffer.size() - 4);
/* 341 */         this.buffer.writeTo(target);
/* 342 */         target.writeInt((int)this.crc.getValue());
/* 343 */         this.buffer.reset();
/* 344 */         this.crc.reset();
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\PixmapIO.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */