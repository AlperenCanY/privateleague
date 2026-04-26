/*     */ package com.badlogic.gdx.backends.lwjgl3.audio;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import javazoom.jl.decoder.Bitstream;
/*     */ import javazoom.jl.decoder.BitstreamException;
/*     */ import javazoom.jl.decoder.Header;
/*     */ import javazoom.jl.decoder.MP3Decoder;
/*     */ import javazoom.jl.decoder.OutputBuffer;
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
/*     */ public class Mp3
/*     */ {
/*     */   public static class Music
/*     */     extends OpenALMusic
/*     */   {
/*     */     private Bitstream bitstream;
/*     */     private OutputBuffer outputBuffer;
/*     */     private MP3Decoder decoder;
/*     */     
/*     */     public Music(OpenALLwjgl3Audio audio, FileHandle file) {
/*  40 */       super(audio, file);
/*  41 */       if (audio.noDevice)
/*  42 */         return;  this.bitstream = new Bitstream(file.read());
/*  43 */       this.decoder = new MP3Decoder();
/*     */       try {
/*  45 */         Header header = this.bitstream.readFrame();
/*  46 */         if (header == null) throw new GdxRuntimeException("Empty MP3"); 
/*  47 */         int channels = (header.mode() == 3) ? 1 : 2;
/*  48 */         this.outputBuffer = new OutputBuffer(channels, false);
/*  49 */         this.decoder.setOutputBuffer(this.outputBuffer);
/*  50 */         setup(channels, header.getSampleRate());
/*  51 */       } catch (BitstreamException e) {
/*  52 */         throw new GdxRuntimeException("error while preloading mp3", e);
/*     */       } 
/*     */     }
/*     */     
/*     */     public int read(byte[] buffer) {
/*     */       try {
/*  58 */         boolean setup = (this.bitstream == null);
/*  59 */         if (setup) {
/*  60 */           this.bitstream = new Bitstream(this.file.read());
/*  61 */           this.decoder = new MP3Decoder();
/*     */         } 
/*     */         
/*  64 */         int totalLength = 0;
/*  65 */         int minRequiredLength = buffer.length - 4608;
/*  66 */         while (totalLength <= minRequiredLength) {
/*  67 */           Header header = this.bitstream.readFrame();
/*  68 */           if (header == null)
/*  69 */             break;  if (setup) {
/*  70 */             int channels = (header.mode() == 3) ? 1 : 2;
/*  71 */             this.outputBuffer = new OutputBuffer(channels, false);
/*  72 */             this.decoder.setOutputBuffer(this.outputBuffer);
/*  73 */             setup(channels, header.getSampleRate());
/*  74 */             setup = false;
/*     */           } 
/*     */           try {
/*  77 */             this.decoder.decodeFrame(header, this.bitstream);
/*  78 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/*  81 */           this.bitstream.closeFrame();
/*     */           
/*  83 */           int length = this.outputBuffer.reset();
/*  84 */           System.arraycopy(this.outputBuffer.getBuffer(), 0, buffer, totalLength, length);
/*  85 */           totalLength += length;
/*     */         } 
/*  87 */         return totalLength;
/*  88 */       } catch (Throwable ex) {
/*  89 */         reset();
/*  90 */         throw new GdxRuntimeException("Error reading audio data.", ex);
/*     */       } 
/*     */     }
/*     */     
/*     */     public void reset() {
/*  95 */       if (this.bitstream == null)
/*     */         return;  try {
/*  97 */         this.bitstream.close();
/*  98 */       } catch (BitstreamException bitstreamException) {}
/*     */       
/* 100 */       this.bitstream = null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Sound
/*     */     extends OpenALSound
/*     */   {
/*     */     public Sound(OpenALLwjgl3Audio audio, FileHandle file) {
/* 108 */       super(audio);
/* 109 */       if (audio.noDevice)
/* 110 */         return;  ByteArrayOutputStream output = new ByteArrayOutputStream(4096);
/*     */       
/* 112 */       Bitstream bitstream = new Bitstream(file.read());
/* 113 */       MP3Decoder decoder = new MP3Decoder();
/*     */       
/*     */       try {
/* 116 */         OutputBuffer outputBuffer = null;
/* 117 */         int sampleRate = -1, channels = -1;
/*     */         while (true) {
/* 119 */           Header header = bitstream.readFrame();
/* 120 */           if (header == null)
/* 121 */             break;  if (outputBuffer == null) {
/* 122 */             channels = (header.mode() == 3) ? 1 : 2;
/* 123 */             outputBuffer = new OutputBuffer(channels, false);
/* 124 */             decoder.setOutputBuffer(outputBuffer);
/* 125 */             sampleRate = header.getSampleRate();
/*     */           } 
/*     */           try {
/* 128 */             decoder.decodeFrame(header, bitstream);
/* 129 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/* 132 */           bitstream.closeFrame();
/* 133 */           output.write(outputBuffer.getBuffer(), 0, outputBuffer.reset());
/*     */         } 
/* 135 */         bitstream.close();
/* 136 */         setup(output.toByteArray(), channels, sampleRate);
/* 137 */       } catch (Throwable ex) {
/* 138 */         throw new GdxRuntimeException("Error reading audio data.", ex);
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\Mp3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */