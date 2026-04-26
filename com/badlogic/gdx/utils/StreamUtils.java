/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.Closeable;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStream;
/*     */ import java.io.StringWriter;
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
/*     */ public final class StreamUtils
/*     */ {
/*     */   public static final int DEFAULT_BUFFER_SIZE = 4096;
/*  32 */   public static final byte[] EMPTY_BYTES = new byte[0];
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyStream(InputStream input, OutputStream output) throws IOException {
/*  37 */     copyStream(input, output, new byte[4096]);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyStream(InputStream input, OutputStream output, int bufferSize) throws IOException {
/*  43 */     copyStream(input, output, new byte[bufferSize]);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyStream(InputStream input, OutputStream output, byte[] buffer) throws IOException {
/*     */     int bytesRead;
/*  50 */     while ((bytesRead = input.read(buffer)) != -1) {
/*  51 */       output.write(buffer, 0, bytesRead);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyStream(InputStream input, ByteBuffer output) throws IOException {
/*  58 */     copyStream(input, output, new byte[4096]);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyStream(InputStream input, ByteBuffer output, int bufferSize) throws IOException {
/*  64 */     copyStream(input, output, new byte[bufferSize]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int copyStream(InputStream input, ByteBuffer output, byte[] buffer) throws IOException {
/*  73 */     int startPosition = output.position(), total = 0; int bytesRead;
/*  74 */     while ((bytesRead = input.read(buffer)) != -1) {
/*  75 */       BufferUtils.copy(buffer, 0, output, bytesRead);
/*  76 */       total += bytesRead;
/*  77 */       output.position(startPosition + total);
/*     */     } 
/*  79 */     output.position(startPosition);
/*  80 */     return total;
/*     */   }
/*     */ 
/*     */   
/*     */   public static byte[] copyStreamToByteArray(InputStream input) throws IOException {
/*  85 */     return copyStreamToByteArray(input, input.available());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] copyStreamToByteArray(InputStream input, int estimatedSize) throws IOException {
/*  91 */     ByteArrayOutputStream baos = new OptimizedByteArrayOutputStream(Math.max(0, estimatedSize));
/*  92 */     copyStream(input, baos);
/*  93 */     return baos.toByteArray();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String copyStreamToString(InputStream input) throws IOException {
/*  99 */     return copyStreamToString(input, input.available(), null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String copyStreamToString(InputStream input, int estimatedSize) throws IOException {
/* 104 */     return copyStreamToString(input, estimatedSize, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String copyStreamToString(InputStream input, int estimatedSize, @Null String charset) throws IOException {
/* 111 */     InputStreamReader reader = (charset == null) ? new InputStreamReader(input) : new InputStreamReader(input, charset);
/* 112 */     StringWriter writer = new StringWriter(Math.max(0, estimatedSize));
/* 113 */     char[] buffer = new char[4096];
/*     */     int charsRead;
/* 115 */     while ((charsRead = reader.read(buffer)) != -1) {
/* 116 */       writer.write(buffer, 0, charsRead);
/*     */     }
/* 118 */     return writer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void closeQuietly(Closeable c) {
/* 123 */     if (c != null) {
/*     */       try {
/* 125 */         c.close();
/* 126 */       } catch (Throwable throwable) {}
/*     */     }
/*     */   }
/*     */   
/*     */   public static class OptimizedByteArrayOutputStream
/*     */     extends ByteArrayOutputStream
/*     */   {
/*     */     public OptimizedByteArrayOutputStream(int initialSize) {
/* 134 */       super(initialSize);
/*     */     }
/*     */ 
/*     */     
/*     */     public synchronized byte[] toByteArray() {
/* 139 */       if (this.count == this.buf.length) return this.buf; 
/* 140 */       return super.toByteArray();
/*     */     }
/*     */     
/*     */     public byte[] getBuffer() {
/* 144 */       return this.buf;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\StreamUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */