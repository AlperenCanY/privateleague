/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Cubemap;
/*     */ import com.badlogic.gdx.graphics.CubemapData;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.TextureData;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FacedCubemapData
/*     */   implements CubemapData
/*     */ {
/*  21 */   protected final TextureData[] data = new TextureData[6];
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData() {
/*  26 */     this((TextureData)null, (TextureData)null, (TextureData)null, (TextureData)null, (TextureData)null, (TextureData)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData(FileHandle positiveX, FileHandle negativeX, FileHandle positiveY, FileHandle negativeY, FileHandle positiveZ, FileHandle negativeZ) {
/*  32 */     this(TextureData.Factory.loadFromFile(positiveX, false), TextureData.Factory.loadFromFile(negativeX, false), 
/*  33 */         TextureData.Factory.loadFromFile(positiveY, false), TextureData.Factory.loadFromFile(negativeY, false), 
/*  34 */         TextureData.Factory.loadFromFile(positiveZ, false), 
/*  35 */         TextureData.Factory.loadFromFile(negativeZ, false));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData(FileHandle positiveX, FileHandle negativeX, FileHandle positiveY, FileHandle negativeY, FileHandle positiveZ, FileHandle negativeZ, boolean useMipMaps) {
/*  41 */     this(TextureData.Factory.loadFromFile(positiveX, useMipMaps), TextureData.Factory.loadFromFile(negativeX, useMipMaps), 
/*  42 */         TextureData.Factory.loadFromFile(positiveY, useMipMaps), 
/*  43 */         TextureData.Factory.loadFromFile(negativeY, useMipMaps), TextureData.Factory.loadFromFile(positiveZ, useMipMaps), 
/*  44 */         TextureData.Factory.loadFromFile(negativeZ, useMipMaps));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData(Pixmap positiveX, Pixmap negativeX, Pixmap positiveY, Pixmap negativeY, Pixmap positiveZ, Pixmap negativeZ) {
/*  50 */     this(positiveX, negativeX, positiveY, negativeY, positiveZ, negativeZ, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData(Pixmap positiveX, Pixmap negativeX, Pixmap positiveY, Pixmap negativeY, Pixmap positiveZ, Pixmap negativeZ, boolean useMipMaps) {
/*  56 */     this((positiveX == null) ? null : new PixmapTextureData(positiveX, null, useMipMaps, false), (negativeX == null) ? null : new PixmapTextureData(negativeX, null, useMipMaps, false), (positiveY == null) ? null : new PixmapTextureData(positiveY, null, useMipMaps, false), (negativeY == null) ? null : new PixmapTextureData(negativeY, null, useMipMaps, false), (positiveZ == null) ? null : new PixmapTextureData(positiveZ, null, useMipMaps, false), (negativeZ == null) ? null : new PixmapTextureData(negativeZ, null, useMipMaps, false));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData(int width, int height, int depth, Pixmap.Format format) {
/*  65 */     this(new PixmapTextureData(new Pixmap(depth, height, format), null, false, true), new PixmapTextureData(new Pixmap(depth, height, format), null, false, true), new PixmapTextureData(new Pixmap(width, depth, format), null, false, true), new PixmapTextureData(new Pixmap(width, depth, format), null, false, true), new PixmapTextureData(new Pixmap(width, height, format), null, false, true), new PixmapTextureData(new Pixmap(width, height, format), null, false, true));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FacedCubemapData(TextureData positiveX, TextureData negativeX, TextureData positiveY, TextureData negativeY, TextureData positiveZ, TextureData negativeZ) {
/*  74 */     this.data[0] = positiveX;
/*  75 */     this.data[1] = negativeX;
/*  76 */     this.data[2] = positiveY;
/*  77 */     this.data[3] = negativeY;
/*  78 */     this.data[4] = positiveZ;
/*  79 */     this.data[5] = negativeZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isManaged() {
/*  84 */     for (TextureData data : this.data) {
/*  85 */       if (!data.isManaged()) return false; 
/*  86 */     }  return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Cubemap.CubemapSide side, FileHandle file) {
/*  95 */     this.data[side.index] = TextureData.Factory.loadFromFile(file, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Cubemap.CubemapSide side, Pixmap pixmap) {
/* 104 */     this.data[side.index] = (pixmap == null) ? null : new PixmapTextureData(pixmap, null, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isComplete() {
/* 109 */     for (int i = 0; i < this.data.length; i++) {
/* 110 */       if (this.data[i] == null) return false; 
/* 111 */     }  return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureData getTextureData(Cubemap.CubemapSide side) {
/* 116 */     return this.data[side.index];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 121 */     int width = 0; int tmp;
/* 122 */     if (this.data[Cubemap.CubemapSide.PositiveZ.index] != null && (tmp = this.data[Cubemap.CubemapSide.PositiveZ.index].getWidth()) > width) width = tmp; 
/* 123 */     if (this.data[Cubemap.CubemapSide.NegativeZ.index] != null && (tmp = this.data[Cubemap.CubemapSide.NegativeZ.index].getWidth()) > width) width = tmp; 
/* 124 */     if (this.data[Cubemap.CubemapSide.PositiveY.index] != null && (tmp = this.data[Cubemap.CubemapSide.PositiveY.index].getWidth()) > width) width = tmp; 
/* 125 */     if (this.data[Cubemap.CubemapSide.NegativeY.index] != null && (tmp = this.data[Cubemap.CubemapSide.NegativeY.index].getWidth()) > width) width = tmp; 
/* 126 */     return width;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 131 */     int height = 0; int tmp;
/* 132 */     if (this.data[Cubemap.CubemapSide.PositiveZ.index] != null && (tmp = this.data[Cubemap.CubemapSide.PositiveZ.index].getHeight()) > height)
/* 133 */       height = tmp; 
/* 134 */     if (this.data[Cubemap.CubemapSide.NegativeZ.index] != null && (tmp = this.data[Cubemap.CubemapSide.NegativeZ.index].getHeight()) > height)
/* 135 */       height = tmp; 
/* 136 */     if (this.data[Cubemap.CubemapSide.PositiveX.index] != null && (tmp = this.data[Cubemap.CubemapSide.PositiveX.index].getHeight()) > height)
/* 137 */       height = tmp; 
/* 138 */     if (this.data[Cubemap.CubemapSide.NegativeX.index] != null && (tmp = this.data[Cubemap.CubemapSide.NegativeX.index].getHeight()) > height)
/* 139 */       height = tmp; 
/* 140 */     return height;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPrepared() {
/* 145 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepare() {
/* 150 */     if (!isComplete()) throw new GdxRuntimeException("You need to complete your cubemap data before using it"); 
/* 151 */     for (int i = 0; i < this.data.length; i++) {
/* 152 */       if (!this.data[i].isPrepared()) this.data[i].prepare(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void consumeCubemapData() {
/* 157 */     for (int i = 0; i < this.data.length; i++) {
/* 158 */       if (this.data[i].getType() == TextureData.TextureDataType.Custom) {
/* 159 */         this.data[i].consumeCustomData(34069 + i);
/*     */       } else {
/* 161 */         Pixmap pixmap = this.data[i].consumePixmap();
/* 162 */         boolean disposePixmap = this.data[i].disposePixmap();
/* 163 */         if (this.data[i].getFormat() != pixmap.getFormat()) {
/* 164 */           Pixmap tmp = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), this.data[i].getFormat());
/* 165 */           tmp.setBlending(Pixmap.Blending.None);
/* 166 */           tmp.drawPixmap(pixmap, 0, 0, 0, 0, pixmap.getWidth(), pixmap.getHeight());
/* 167 */           if (this.data[i].disposePixmap()) pixmap.dispose(); 
/* 168 */           pixmap = tmp;
/* 169 */           disposePixmap = true;
/*     */         } 
/* 171 */         Gdx.gl.glPixelStorei(3317, 1);
/* 172 */         Gdx.gl.glTexImage2D(34069 + i, 0, pixmap.getGLInternalFormat(), pixmap.getWidth(), pixmap
/* 173 */             .getHeight(), 0, pixmap.getGLFormat(), pixmap.getGLType(), pixmap.getPixels());
/* 174 */         if (disposePixmap) pixmap.dispose(); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\FacedCubemapData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */