/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.nio.Buffer;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ public class TextureArray
/*     */   extends GLTexture
/*     */ {
/*  33 */   static final Map<Application, Array<TextureArray>> managedTextureArrays = new HashMap<>();
/*     */   
/*     */   private TextureArrayData data;
/*     */   
/*     */   public TextureArray(String... internalPaths) {
/*  38 */     this(getInternalHandles(internalPaths));
/*     */   }
/*     */   
/*     */   public TextureArray(FileHandle... files) {
/*  42 */     this(false, files);
/*     */   }
/*     */   
/*     */   public TextureArray(boolean useMipMaps, FileHandle... files) {
/*  46 */     this(useMipMaps, Pixmap.Format.RGBA8888, files);
/*     */   }
/*     */   
/*     */   public TextureArray(boolean useMipMaps, Pixmap.Format format, FileHandle... files) {
/*  50 */     this(TextureArrayData.Factory.loadFromFiles(format, useMipMaps, files));
/*     */   }
/*     */   
/*     */   public TextureArray(TextureArrayData data) {
/*  54 */     super(35866, Gdx.gl.glGenTexture());
/*     */     
/*  56 */     if (Gdx.gl30 == null) {
/*  57 */       throw new GdxRuntimeException("TextureArray requires a device running with GLES 3.0 compatibilty");
/*     */     }
/*     */     
/*  60 */     load(data);
/*     */     
/*  62 */     if (data.isManaged()) addManagedTexture(Gdx.app, this); 
/*     */   }
/*     */   
/*     */   private static FileHandle[] getInternalHandles(String... internalPaths) {
/*  66 */     FileHandle[] handles = new FileHandle[internalPaths.length];
/*  67 */     for (int i = 0; i < internalPaths.length; i++) {
/*  68 */       handles[i] = Gdx.files.internal(internalPaths[i]);
/*     */     }
/*  70 */     return handles;
/*     */   }
/*     */   
/*     */   private void load(TextureArrayData data) {
/*  74 */     if (this.data != null && data.isManaged() != this.data.isManaged())
/*  75 */       throw new GdxRuntimeException("New data must have the same managed status as the old data"); 
/*  76 */     this.data = data;
/*     */     
/*  78 */     bind();
/*  79 */     Gdx.gl30.glTexImage3D(35866, 0, data.getInternalFormat(), data.getWidth(), data.getHeight(), data.getDepth(), 0, data.getInternalFormat(), data.getGLType(), (Buffer)null);
/*     */     
/*  81 */     if (!data.isPrepared()) data.prepare();
/*     */     
/*  83 */     data.consumeTextureArrayData();
/*     */     
/*  85 */     setFilter(this.minFilter, this.magFilter);
/*  86 */     setWrap(this.uWrap, this.vWrap);
/*  87 */     Gdx.gl.glBindTexture(this.glTarget, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/*  92 */     return this.data.getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/*  97 */     return this.data.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDepth() {
/* 102 */     return this.data.getDepth();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isManaged() {
/* 107 */     return this.data.isManaged();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void reload() {
/* 112 */     if (!isManaged()) throw new GdxRuntimeException("Tried to reload an unmanaged TextureArray"); 
/* 113 */     this.glHandle = Gdx.gl.glGenTexture();
/* 114 */     load(this.data);
/*     */   }
/*     */   
/*     */   private static void addManagedTexture(Application app, TextureArray texture) {
/* 118 */     Array<TextureArray> managedTextureArray = managedTextureArrays.get(app);
/* 119 */     if (managedTextureArray == null) managedTextureArray = new Array(); 
/* 120 */     managedTextureArray.add(texture);
/* 121 */     managedTextureArrays.put(app, managedTextureArray);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void clearAllTextureArrays(Application app) {
/* 127 */     managedTextureArrays.remove(app);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void invalidateAllTextureArrays(Application app) {
/* 132 */     Array<TextureArray> managedTextureArray = managedTextureArrays.get(app);
/* 133 */     if (managedTextureArray == null)
/*     */       return; 
/* 135 */     for (int i = 0; i < managedTextureArray.size; i++) {
/* 136 */       TextureArray textureArray = (TextureArray)managedTextureArray.get(i);
/* 137 */       textureArray.reload();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String getManagedStatus() {
/* 142 */     StringBuilder builder = new StringBuilder();
/* 143 */     builder.append("Managed TextureArrays/app: { ");
/* 144 */     for (Application app : managedTextureArrays.keySet()) {
/* 145 */       builder.append(((Array)managedTextureArrays.get(app)).size);
/* 146 */       builder.append(" ");
/*     */     } 
/* 148 */     builder.append("}");
/* 149 */     return builder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getNumManagedTextureArrays() {
/* 154 */     return ((Array)managedTextureArrays.get(Gdx.app)).size;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\TextureArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */