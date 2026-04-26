/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.CubemapData;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.TextureData;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.zip.GZIPInputStream;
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
/*     */ public class KTXTextureData
/*     */   implements TextureData, CubemapData
/*     */ {
/*     */   private FileHandle file;
/*     */   private int glType;
/*     */   private int glTypeSize;
/*     */   private int glFormat;
/*     */   private int glInternalFormat;
/*     */   private int glBaseInternalFormat;
/*  44 */   private int pixelWidth = -1;
/*  45 */   private int pixelHeight = -1;
/*  46 */   private int pixelDepth = -1;
/*     */   private int numberOfArrayElements;
/*     */   private int numberOfFaces;
/*     */   private int numberOfMipmapLevels;
/*     */   private int imagePos;
/*     */   private ByteBuffer compressedData;
/*     */   private boolean useMipMaps;
/*     */   private static final int GL_TEXTURE_1D = 4660;
/*     */   private static final int GL_TEXTURE_3D = 4660;
/*     */   private static final int GL_TEXTURE_1D_ARRAY_EXT = 4660;
/*     */   private static final int GL_TEXTURE_2D_ARRAY_EXT = 4660;
/*     */   
/*     */   public KTXTextureData(FileHandle file, boolean genMipMaps) {
/*  59 */     this.file = file;
/*  60 */     this.useMipMaps = genMipMaps;
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureData.TextureDataType getType() {
/*  65 */     return TextureData.TextureDataType.Custom;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPrepared() {
/*  70 */     return (this.compressedData != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepare() {
/*  75 */     if (this.compressedData != null) throw new GdxRuntimeException("Already prepared"); 
/*  76 */     if (this.file == null) throw new GdxRuntimeException("Need a file to load from");
/*     */     
/*  78 */     if (this.file.name().endsWith(".zktx")) {
/*  79 */       byte[] buffer = new byte[10240];
/*  80 */       DataInputStream in = null;
/*     */       try {
/*  82 */         in = new DataInputStream(new BufferedInputStream(new GZIPInputStream(this.file.read())));
/*  83 */         int fileSize = in.readInt();
/*  84 */         this.compressedData = BufferUtils.newUnsafeByteBuffer(fileSize);
/*  85 */         int readBytes = 0;
/*  86 */         while ((readBytes = in.read(buffer)) != -1)
/*  87 */           this.compressedData.put(buffer, 0, readBytes); 
/*  88 */         this.compressedData.position(0);
/*  89 */         this.compressedData.limit(this.compressedData.capacity());
/*  90 */       } catch (Exception e) {
/*  91 */         throw new GdxRuntimeException("Couldn't load zktx file '" + this.file + "'", e);
/*     */       } finally {
/*  93 */         StreamUtils.closeQuietly(in);
/*     */       } 
/*     */     } else {
/*  96 */       this.compressedData = ByteBuffer.wrap(this.file.readBytes());
/*     */     } 
/*  98 */     if (this.compressedData.get() != -85) throw new GdxRuntimeException("Invalid KTX Header"); 
/*  99 */     if (this.compressedData.get() != 75) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 100 */     if (this.compressedData.get() != 84) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 101 */     if (this.compressedData.get() != 88) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 102 */     if (this.compressedData.get() != 32) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 103 */     if (this.compressedData.get() != 49) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 104 */     if (this.compressedData.get() != 49) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 105 */     if (this.compressedData.get() != -69) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 106 */     if (this.compressedData.get() != 13) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 107 */     if (this.compressedData.get() != 10) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 108 */     if (this.compressedData.get() != 26) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 109 */     if (this.compressedData.get() != 10) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 110 */     int endianTag = this.compressedData.getInt();
/* 111 */     if (endianTag != 67305985 && endianTag != 16909060) throw new GdxRuntimeException("Invalid KTX Header"); 
/* 112 */     if (endianTag != 67305985)
/* 113 */       this.compressedData.order((this.compressedData.order() == ByteOrder.BIG_ENDIAN) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN); 
/* 114 */     this.glType = this.compressedData.getInt();
/* 115 */     this.glTypeSize = this.compressedData.getInt();
/* 116 */     this.glFormat = this.compressedData.getInt();
/* 117 */     this.glInternalFormat = this.compressedData.getInt();
/* 118 */     this.glBaseInternalFormat = this.compressedData.getInt();
/* 119 */     this.pixelWidth = this.compressedData.getInt();
/* 120 */     this.pixelHeight = this.compressedData.getInt();
/* 121 */     this.pixelDepth = this.compressedData.getInt();
/* 122 */     this.numberOfArrayElements = this.compressedData.getInt();
/* 123 */     this.numberOfFaces = this.compressedData.getInt();
/* 124 */     this.numberOfMipmapLevels = this.compressedData.getInt();
/* 125 */     if (this.numberOfMipmapLevels == 0) {
/* 126 */       this.numberOfMipmapLevels = 1;
/* 127 */       this.useMipMaps = true;
/*     */     } 
/* 129 */     int bytesOfKeyValueData = this.compressedData.getInt();
/* 130 */     this.imagePos = this.compressedData.position() + bytesOfKeyValueData;
/* 131 */     if (!this.compressedData.isDirect()) {
/* 132 */       int pos = this.imagePos;
/* 133 */       for (int level = 0; level < this.numberOfMipmapLevels; level++) {
/* 134 */         int faceLodSize = this.compressedData.getInt(pos);
/* 135 */         int faceLodSizeRounded = faceLodSize + 3 & 0xFFFFFFFC;
/* 136 */         pos += faceLodSizeRounded * this.numberOfFaces + 4;
/*     */       } 
/* 138 */       this.compressedData.limit(pos);
/* 139 */       this.compressedData.position(0);
/* 140 */       ByteBuffer directBuffer = BufferUtils.newUnsafeByteBuffer(pos);
/* 141 */       directBuffer.order(this.compressedData.order());
/* 142 */       directBuffer.put(this.compressedData);
/* 143 */       this.compressedData = directBuffer;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void consumeCubemapData() {
/* 154 */     consumeCustomData(34067);
/*     */   }
/*     */ 
/*     */   
/*     */   public void consumeCustomData(int target) {
/* 159 */     if (this.compressedData == null) throw new GdxRuntimeException("Call prepare() before calling consumeCompressedData()"); 
/* 160 */     IntBuffer buffer = BufferUtils.newIntBuffer(16);
/*     */ 
/*     */     
/* 163 */     boolean compressed = false;
/* 164 */     if (this.glType == 0 || this.glFormat == 0) {
/* 165 */       if (this.glType + this.glFormat != 0) throw new GdxRuntimeException("either both or none of glType, glFormat must be zero"); 
/* 166 */       compressed = true;
/*     */     } 
/*     */ 
/*     */     
/* 170 */     int textureDimensions = 1;
/* 171 */     int glTarget = 4660;
/* 172 */     if (this.pixelHeight > 0) {
/* 173 */       textureDimensions = 2;
/* 174 */       glTarget = 3553;
/*     */     } 
/* 176 */     if (this.pixelDepth > 0) {
/* 177 */       textureDimensions = 3;
/* 178 */       glTarget = 4660;
/*     */     } 
/* 180 */     if (this.numberOfFaces == 6) {
/* 181 */       if (textureDimensions == 2)
/* 182 */       { glTarget = 34067; }
/*     */       else
/* 184 */       { throw new GdxRuntimeException("cube map needs 2D faces"); } 
/* 185 */     } else if (this.numberOfFaces != 1) {
/* 186 */       throw new GdxRuntimeException("numberOfFaces must be either 1 or 6");
/*     */     } 
/* 188 */     if (this.numberOfArrayElements > 0) {
/* 189 */       if (glTarget == 4660) {
/* 190 */         glTarget = 4660;
/* 191 */       } else if (glTarget == 3553) {
/* 192 */         glTarget = 4660;
/*     */       } else {
/* 194 */         throw new GdxRuntimeException("No API for 3D and cube arrays yet");
/* 195 */       }  textureDimensions++;
/*     */     } 
/* 197 */     if (glTarget == 4660) {
/* 198 */       throw new GdxRuntimeException("Unsupported texture format (only 2D texture are supported in LibGdx for the time being)");
/*     */     }
/* 200 */     int singleFace = -1;
/* 201 */     if (this.numberOfFaces == 6 && target != 34067) {
/*     */       
/* 203 */       if (34069 > target || target > 34074) {
/* 204 */         throw new GdxRuntimeException("You must specify either GL_TEXTURE_CUBE_MAP to bind all 6 faces of the cube or the requested face GL_TEXTURE_CUBE_MAP_POSITIVE_X and followings.");
/*     */       }
/* 206 */       singleFace = target - 34069;
/* 207 */       target = 34069;
/* 208 */     } else if (this.numberOfFaces == 6 && target == 34067) {
/*     */       
/* 210 */       target = 34069;
/*     */     
/*     */     }
/* 213 */     else if (target != glTarget && (34069 > target || target > 34074 || target != 3553)) {
/*     */       
/* 215 */       throw new GdxRuntimeException("Invalid target requested : 0x" + Integer.toHexString(target) + ", expecting : 0x" + 
/* 216 */           Integer.toHexString(glTarget));
/*     */     } 
/*     */ 
/*     */     
/* 220 */     Gdx.gl.glGetIntegerv(3317, buffer);
/* 221 */     int previousUnpackAlignment = buffer.get(0);
/* 222 */     if (previousUnpackAlignment != 4) Gdx.gl.glPixelStorei(3317, 4); 
/* 223 */     int glInternalFormat = this.glInternalFormat;
/* 224 */     int glFormat = this.glFormat;
/* 225 */     int pos = this.imagePos;
/* 226 */     for (int level = 0; level < this.numberOfMipmapLevels; level++) {
/* 227 */       int pixelWidth = Math.max(1, this.pixelWidth >> level);
/* 228 */       int pixelHeight = Math.max(1, this.pixelHeight >> level);
/* 229 */       int pixelDepth = Math.max(1, this.pixelDepth >> level);
/* 230 */       this.compressedData.position(pos);
/* 231 */       int faceLodSize = this.compressedData.getInt();
/* 232 */       int faceLodSizeRounded = faceLodSize + 3 & 0xFFFFFFFC;
/* 233 */       pos += 4;
/* 234 */       for (int face = 0; face < this.numberOfFaces; face++) {
/* 235 */         this.compressedData.position(pos);
/* 236 */         pos += faceLodSizeRounded;
/* 237 */         if (singleFace == -1 || singleFace == face) {
/* 238 */           ByteBuffer data = this.compressedData.slice();
/* 239 */           data.limit(faceLodSizeRounded);
/* 240 */           if (textureDimensions != 1)
/*     */           {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 246 */             if (textureDimensions == 2)
/* 247 */             { if (this.numberOfArrayElements > 0) pixelHeight = this.numberOfArrayElements; 
/* 248 */               if (compressed)
/* 249 */               { if (glInternalFormat == ETC1.ETC1_RGB8_OES) {
/* 250 */                   if (!Gdx.graphics.supportsExtension("GL_OES_compressed_ETC1_RGB8_texture")) {
/* 251 */                     ETC1.ETC1Data etcData = new ETC1.ETC1Data(pixelWidth, pixelHeight, data, 0);
/* 252 */                     Pixmap pixmap = ETC1.decodeImage(etcData, Pixmap.Format.RGB888);
/* 253 */                     Gdx.gl.glTexImage2D(target + face, level, pixmap.getGLInternalFormat(), pixmap.getWidth(), pixmap
/* 254 */                         .getHeight(), 0, pixmap.getGLFormat(), pixmap.getGLType(), pixmap.getPixels());
/* 255 */                     pixmap.dispose();
/*     */                   } else {
/* 257 */                     Gdx.gl.glCompressedTexImage2D(target + face, level, glInternalFormat, pixelWidth, pixelHeight, 0, faceLodSize, data);
/*     */                   }
/*     */                 
/*     */                 } else {
/*     */                   
/* 262 */                   Gdx.gl.glCompressedTexImage2D(target + face, level, glInternalFormat, pixelWidth, pixelHeight, 0, faceLodSize, data);
/*     */                 }  }
/*     */               else
/*     */               
/* 266 */               { Gdx.gl.glTexImage2D(target + face, level, glInternalFormat, pixelWidth, pixelHeight, 0, glFormat, this.glType, data); }  }
/* 267 */             else if (textureDimensions == 3 && 
/* 268 */               this.numberOfArrayElements > 0) { pixelDepth = this.numberOfArrayElements; }
/*     */           
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 278 */     if (previousUnpackAlignment != 4) Gdx.gl.glPixelStorei(3317, previousUnpackAlignment); 
/* 279 */     if (useMipMaps()) Gdx.gl.glGenerateMipmap(target);
/*     */ 
/*     */     
/* 282 */     disposePreparedData();
/*     */   }
/*     */   
/*     */   public void disposePreparedData() {
/* 286 */     if (this.compressedData != null) BufferUtils.disposeUnsafeByteBuffer(this.compressedData); 
/* 287 */     this.compressedData = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Pixmap consumePixmap() {
/* 292 */     throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean disposePixmap() {
/* 297 */     throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 302 */     return this.pixelWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 307 */     return this.pixelHeight;
/*     */   }
/*     */   
/*     */   public int getNumberOfMipMapLevels() {
/* 311 */     return this.numberOfMipmapLevels;
/*     */   }
/*     */   
/*     */   public int getNumberOfFaces() {
/* 315 */     return this.numberOfFaces;
/*     */   }
/*     */   
/*     */   public int getGlInternalFormat() {
/* 319 */     return this.glInternalFormat;
/*     */   }
/*     */   
/*     */   public ByteBuffer getData(int requestedLevel, int requestedFace) {
/* 323 */     int pos = this.imagePos;
/* 324 */     for (int level = 0; level < this.numberOfMipmapLevels; level++) {
/* 325 */       int faceLodSize = this.compressedData.getInt(pos);
/* 326 */       int faceLodSizeRounded = faceLodSize + 3 & 0xFFFFFFFC;
/* 327 */       pos += 4;
/* 328 */       if (level == requestedLevel) {
/* 329 */         for (int face = 0; face < this.numberOfFaces; face++) {
/* 330 */           if (face == requestedFace) {
/* 331 */             this.compressedData.position(pos);
/* 332 */             ByteBuffer data = this.compressedData.slice();
/* 333 */             data.limit(faceLodSizeRounded);
/* 334 */             return data;
/*     */           } 
/* 336 */           pos += faceLodSizeRounded;
/*     */         } 
/*     */       } else {
/* 339 */         pos += faceLodSizeRounded * this.numberOfFaces;
/*     */       } 
/*     */     } 
/* 342 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Pixmap.Format getFormat() {
/* 347 */     throw new GdxRuntimeException("This TextureData implementation directly handles texture formats.");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean useMipMaps() {
/* 352 */     return this.useMipMaps;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isManaged() {
/* 357 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\KTXTextureData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */