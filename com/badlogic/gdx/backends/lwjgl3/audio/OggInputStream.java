/*     */ package com.badlogic.gdx.backends.lwjgl3.audio;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import com.jcraft.jogg.Packet;
/*     */ import com.jcraft.jogg.Page;
/*     */ import com.jcraft.jogg.StreamState;
/*     */ import com.jcraft.jogg.SyncState;
/*     */ import com.jcraft.jorbis.Block;
/*     */ import com.jcraft.jorbis.Comment;
/*     */ import com.jcraft.jorbis.DspState;
/*     */ import com.jcraft.jorbis.Info;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ public class OggInputStream
/*     */   extends InputStream
/*     */ {
/*     */   private static final int BUFFER_SIZE = 512;
/*  51 */   private int convsize = 2048;
/*     */   
/*     */   private byte[] convbuffer;
/*     */   
/*     */   private InputStream input;
/*     */   
/*  57 */   private Info oggInfo = new Info();
/*     */ 
/*     */   
/*     */   private boolean endOfStream;
/*     */   
/*  62 */   private SyncState syncState = new SyncState();
/*     */   
/*  64 */   private StreamState streamState = new StreamState();
/*     */   
/*  66 */   private Page page = new Page();
/*     */   
/*  68 */   private Packet packet = new Packet();
/*     */ 
/*     */   
/*  71 */   private Comment comment = new Comment();
/*     */   
/*  73 */   private DspState dspState = new DspState();
/*     */   
/*  75 */   private Block vorbisBlock = new Block(this.dspState);
/*     */ 
/*     */   
/*     */   byte[] buffer;
/*     */   
/*  80 */   int bytes = 0;
/*     */   
/*  82 */   boolean bigEndian = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
/*     */ 
/*     */   
/*     */   boolean endOfBitStream = true;
/*     */ 
/*     */   
/*     */   boolean inited = false;
/*     */ 
/*     */   
/*     */   private int readIndex;
/*     */   
/*     */   private ByteBuffer pcmBuffer;
/*     */   
/*     */   private int total;
/*     */ 
/*     */   
/*     */   public OggInputStream(InputStream input) {
/*  99 */     this(input, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   OggInputStream(InputStream input, OggInputStream previousStream) {
/* 109 */     if (previousStream == null) {
/* 110 */       this.convbuffer = new byte[this.convsize];
/* 111 */       this.pcmBuffer = BufferUtils.createByteBuffer(2048000);
/*     */     } else {
/* 113 */       this.convbuffer = previousStream.convbuffer;
/* 114 */       this.pcmBuffer = previousStream.pcmBuffer;
/*     */     } 
/*     */     
/* 117 */     this.input = input;
/*     */     try {
/* 119 */       this.total = input.available();
/* 120 */     } catch (IOException ex) {
/* 121 */       throw new GdxRuntimeException(ex);
/*     */     } 
/*     */     
/* 124 */     init();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLength() {
/* 131 */     return this.total;
/*     */   }
/*     */   
/*     */   public int getChannels() {
/* 135 */     return this.oggInfo.channels;
/*     */   }
/*     */   
/*     */   public int getSampleRate() {
/* 139 */     return this.oggInfo.rate;
/*     */   }
/*     */ 
/*     */   
/*     */   private void init() {
/* 144 */     initVorbis();
/* 145 */     readPCM();
/*     */   }
/*     */ 
/*     */   
/*     */   public int available() {
/* 150 */     return this.endOfStream ? 0 : 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private void initVorbis() {
/* 155 */     this.syncState.init();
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
/*     */   private boolean getPageAndPacket() {
/* 168 */     int index = this.syncState.buffer(512);
/* 169 */     if (index == -1) return false;
/*     */     
/* 171 */     this.buffer = this.syncState.data;
/* 172 */     if (this.buffer == null) {
/* 173 */       this.endOfStream = true;
/* 174 */       return false;
/*     */     } 
/*     */     
/*     */     try {
/* 178 */       this.bytes = this.input.read(this.buffer, index, 512);
/* 179 */     } catch (Exception e) {
/* 180 */       throw new GdxRuntimeException("Failure reading Vorbis.", e);
/*     */     } 
/* 182 */     this.syncState.wrote(this.bytes);
/*     */ 
/*     */     
/* 185 */     if (this.syncState.pageout(this.page) != 1) {
/*     */       
/* 187 */       if (this.bytes < 512) return false;
/*     */ 
/*     */       
/* 190 */       throw new GdxRuntimeException("Input does not appear to be an Ogg bitstream.");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 195 */     this.streamState.init(this.page.serialno());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     this.oggInfo.init();
/* 206 */     this.comment.init();
/* 207 */     if (this.streamState.pagein(this.page) < 0)
/*     */     {
/* 209 */       throw new GdxRuntimeException("Error reading first page of Ogg bitstream.");
/*     */     }
/*     */     
/* 212 */     if (this.streamState.packetout(this.packet) != 1)
/*     */     {
/* 214 */       throw new GdxRuntimeException("Error reading initial header packet.");
/*     */     }
/*     */     
/* 217 */     if (this.oggInfo.synthesis_headerin(this.comment, this.packet) < 0)
/*     */     {
/* 219 */       throw new GdxRuntimeException("Ogg bitstream does not contain Vorbis audio data.");
/*     */     }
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
/* 232 */     int i = 0;
/* 233 */     while (i < 2) {
/* 234 */       while (i < 2) {
/* 235 */         int result = this.syncState.pageout(this.page);
/* 236 */         if (result == 0) {
/*     */           break;
/*     */         }
/*     */         
/* 240 */         if (result == 1) {
/* 241 */           this.streamState.pagein(this.page);
/*     */ 
/*     */           
/* 244 */           while (i < 2) {
/* 245 */             result = this.streamState.packetout(this.packet);
/* 246 */             if (result == 0)
/* 247 */               break;  if (result == -1)
/*     */             {
/*     */               
/* 250 */               throw new GdxRuntimeException("Corrupt secondary header.");
/*     */             }
/*     */             
/* 253 */             this.oggInfo.synthesis_headerin(this.comment, this.packet);
/* 254 */             i++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 259 */       index = this.syncState.buffer(512);
/* 260 */       if (index == -1) return false; 
/* 261 */       this.buffer = this.syncState.data;
/*     */       try {
/* 263 */         this.bytes = this.input.read(this.buffer, index, 512);
/* 264 */       } catch (Exception e) {
/* 265 */         throw new GdxRuntimeException("Failed to read Vorbis.", e);
/*     */       } 
/* 267 */       if (this.bytes == 0 && i < 2) {
/* 268 */         throw new GdxRuntimeException("End of file before finding all Vorbis headers.");
/*     */       }
/* 270 */       this.syncState.wrote(this.bytes);
/*     */     } 
/*     */     
/* 273 */     this.convsize = 512 / this.oggInfo.channels;
/*     */ 
/*     */ 
/*     */     
/* 277 */     this.dspState.synthesis_init(this.oggInfo);
/* 278 */     this.vorbisBlock.init(this.dspState);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 284 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void readPCM() {
/* 289 */     boolean wrote = false;
/*     */     
/*     */     while (true) {
/* 292 */       if (this.endOfBitStream) {
/* 293 */         if (!getPageAndPacket()) {
/*     */           break;
/*     */         }
/* 296 */         this.endOfBitStream = false;
/*     */       } 
/*     */       
/* 299 */       if (!this.inited) {
/* 300 */         this.inited = true;
/*     */         
/*     */         return;
/*     */       } 
/* 304 */       float[][][] _pcm = new float[1][][];
/* 305 */       int[] _index = new int[this.oggInfo.channels];
/*     */       
/* 307 */       while (!this.endOfBitStream) {
/* 308 */         while (!this.endOfBitStream) {
/* 309 */           int result = this.syncState.pageout(this.page);
/*     */           
/* 311 */           if (result == 0) {
/*     */             break;
/*     */           }
/*     */           
/* 315 */           if (result == -1) {
/*     */             
/* 317 */             Gdx.app.log("gdx-audio", "Error reading OGG: Corrupt or missing data in bitstream."); continue;
/*     */           } 
/* 319 */           this.streamState.pagein(this.page);
/*     */           
/*     */           while (true) {
/* 322 */             result = this.streamState.packetout(this.packet);
/*     */             
/* 324 */             if (result == 0)
/* 325 */               break;  if (result == -1) {
/*     */               continue;
/*     */             }
/*     */ 
/*     */             
/* 330 */             if (this.vorbisBlock.synthesis(this.packet) == 0) {
/* 331 */               this.dspState.synthesis_blockin(this.vorbisBlock);
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             int samples;
/*     */ 
/*     */             
/* 339 */             while ((samples = this.dspState.synthesis_pcmout(_pcm, _index)) > 0) {
/* 340 */               float[][] pcm = _pcm[0];
/*     */               
/* 342 */               int bout = (samples < this.convsize) ? samples : this.convsize;
/*     */ 
/*     */ 
/*     */               
/* 346 */               for (int i = 0; i < this.oggInfo.channels; i++) {
/* 347 */                 int ptr = i * 2;
/*     */                 
/* 349 */                 int mono = _index[i];
/* 350 */                 for (int j = 0; j < bout; j++) {
/* 351 */                   int val = (int)(pcm[i][mono + j] * 32767.0D);
/*     */                   
/* 353 */                   if (val > 32767) {
/* 354 */                     val = 32767;
/*     */                   }
/* 356 */                   if (val < -32768) {
/* 357 */                     val = -32768;
/*     */                   }
/* 359 */                   if (val < 0) val |= 0x8000;
/*     */                   
/* 361 */                   if (this.bigEndian) {
/* 362 */                     this.convbuffer[ptr] = (byte)(val >>> 8);
/* 363 */                     this.convbuffer[ptr + 1] = (byte)val;
/*     */                   } else {
/* 365 */                     this.convbuffer[ptr] = (byte)val;
/* 366 */                     this.convbuffer[ptr + 1] = (byte)(val >>> 8);
/*     */                   } 
/* 368 */                   ptr += 2 * this.oggInfo.channels;
/*     */                 } 
/*     */               } 
/*     */               
/* 372 */               int bytesToWrite = 2 * this.oggInfo.channels * bout;
/* 373 */               if (bytesToWrite > this.pcmBuffer.remaining()) {
/* 374 */                 throw new GdxRuntimeException("Ogg block too big to be buffered: " + bytesToWrite + " :: " + this.pcmBuffer.remaining());
/*     */               }
/* 376 */               this.pcmBuffer.put(this.convbuffer, 0, bytesToWrite);
/*     */ 
/*     */               
/* 379 */               wrote = true;
/* 380 */               this.dspState.synthesis_read(bout);
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 386 */           if (this.page.eos() != 0) {
/* 387 */             this.endOfBitStream = true;
/*     */           }
/*     */           
/* 390 */           if (!this.endOfBitStream && wrote) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 396 */         if (!this.endOfBitStream) {
/* 397 */           this.bytes = 0;
/* 398 */           int index = this.syncState.buffer(512);
/* 399 */           if (index >= 0) {
/* 400 */             this.buffer = this.syncState.data;
/*     */             try {
/* 402 */               this.bytes = this.input.read(this.buffer, index, 512);
/* 403 */             } catch (Exception e) {
/* 404 */               throw new GdxRuntimeException("Error during Vorbis decoding.", e);
/*     */             } 
/*     */           } else {
/* 407 */             this.bytes = 0;
/*     */           } 
/* 409 */           this.syncState.wrote(this.bytes);
/* 410 */           if (this.bytes == 0) {
/* 411 */             this.endOfBitStream = true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 418 */       this.streamState.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 423 */       this.vorbisBlock.clear();
/* 424 */       this.dspState.clear();
/* 425 */       this.oggInfo.clear();
/*     */     } 
/*     */ 
/*     */     
/* 429 */     this.syncState.clear();
/* 430 */     this.endOfStream = true;
/*     */   }
/*     */   
/*     */   public int read() {
/* 434 */     if (this.readIndex >= this.pcmBuffer.position()) {
/* 435 */       this.pcmBuffer.clear();
/* 436 */       readPCM();
/* 437 */       this.readIndex = 0;
/*     */     } 
/* 439 */     if (this.readIndex >= this.pcmBuffer.position()) {
/* 440 */       return -1;
/*     */     }
/*     */     
/* 443 */     int value = this.pcmBuffer.get(this.readIndex);
/* 444 */     if (value < 0) {
/* 445 */       value = 256 + value;
/*     */     }
/* 447 */     this.readIndex++;
/*     */     
/* 449 */     return value;
/*     */   }
/*     */   
/*     */   public boolean atEnd() {
/* 453 */     return (this.endOfStream && this.readIndex >= this.pcmBuffer.position());
/*     */   }
/*     */   
/*     */   public int read(byte[] b, int off, int len) {
/* 457 */     for (int i = 0; i < len; i++) {
/* 458 */       int value = read();
/* 459 */       if (value >= 0) {
/* 460 */         b[i] = (byte)value;
/*     */       } else {
/* 462 */         if (i == 0) {
/* 463 */           return -1;
/*     */         }
/* 465 */         return i;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 470 */     return len;
/*     */   }
/*     */   
/*     */   public int read(byte[] b) {
/* 474 */     return read(b, 0, b.length);
/*     */   }
/*     */   
/*     */   public void close() {
/* 478 */     StreamUtils.closeQuietly(this.input);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\OggInputStream.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */