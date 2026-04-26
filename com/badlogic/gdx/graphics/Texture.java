/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.assets.loaders.TextureLoader;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.glutils.PixmapTextureData;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class Texture
/*     */   extends GLTexture
/*     */ {
/*     */   private static AssetManager assetManager;
/*  50 */   static final Map<Application, Array<Texture>> managedTextures = new HashMap<>();
/*     */   TextureData data;
/*     */   
/*     */   public enum TextureFilter {
/*  54 */     Nearest(9728),
/*     */ 
/*     */     
/*  57 */     Linear(9729),
/*     */ 
/*     */     
/*  60 */     MipMap(9987),
/*     */ 
/*     */ 
/*     */     
/*  64 */     MipMapNearestNearest(9984),
/*     */ 
/*     */ 
/*     */     
/*  68 */     MipMapLinearNearest(9985),
/*     */ 
/*     */ 
/*     */     
/*  72 */     MipMapNearestLinear(9986),
/*     */ 
/*     */ 
/*     */     
/*  76 */     MipMapLinearLinear(9987);
/*     */     
/*     */     final int glEnum;
/*     */     
/*     */     TextureFilter(int glEnum) {
/*  81 */       this.glEnum = glEnum;
/*     */     }
/*     */     
/*     */     public boolean isMipMap() {
/*  85 */       return (this.glEnum != 9728 && this.glEnum != 9729);
/*     */     }
/*     */     
/*     */     public int getGLEnum() {
/*  89 */       return this.glEnum;
/*     */     }
/*     */   }
/*     */   
/*     */   public enum TextureWrap {
/*  94 */     MirroredRepeat(33648), ClampToEdge(33071), Repeat(10497);
/*     */     
/*     */     final int glEnum;
/*     */     
/*     */     TextureWrap(int glEnum) {
/*  99 */       this.glEnum = glEnum;
/*     */     }
/*     */     
/*     */     public int getGLEnum() {
/* 103 */       return this.glEnum;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture(String internalPath) {
/* 110 */     this(Gdx.files.internal(internalPath));
/*     */   }
/*     */   
/*     */   public Texture(FileHandle file) {
/* 114 */     this(file, (Pixmap.Format)null, false);
/*     */   }
/*     */   
/*     */   public Texture(FileHandle file, boolean useMipMaps) {
/* 118 */     this(file, (Pixmap.Format)null, useMipMaps);
/*     */   }
/*     */   
/*     */   public Texture(FileHandle file, Pixmap.Format format, boolean useMipMaps) {
/* 122 */     this(TextureData.Factory.loadFromFile(file, format, useMipMaps));
/*     */   }
/*     */   
/*     */   public Texture(Pixmap pixmap) {
/* 126 */     this((TextureData)new PixmapTextureData(pixmap, null, false, false));
/*     */   }
/*     */   
/*     */   public Texture(Pixmap pixmap, boolean useMipMaps) {
/* 130 */     this((TextureData)new PixmapTextureData(pixmap, null, useMipMaps, false));
/*     */   }
/*     */   
/*     */   public Texture(Pixmap pixmap, Pixmap.Format format, boolean useMipMaps) {
/* 134 */     this((TextureData)new PixmapTextureData(pixmap, format, useMipMaps, false));
/*     */   }
/*     */   
/*     */   public Texture(int width, int height, Pixmap.Format format) {
/* 138 */     this((TextureData)new PixmapTextureData(new Pixmap(width, height, format), null, false, true));
/*     */   }
/*     */   
/*     */   public Texture(TextureData data) {
/* 142 */     this(3553, Gdx.gl.glGenTexture(), data);
/*     */   }
/*     */   
/*     */   protected Texture(int glTarget, int glHandle, TextureData data) {
/* 146 */     super(glTarget, glHandle);
/* 147 */     load(data);
/* 148 */     if (data.isManaged()) addManagedTexture(Gdx.app, this); 
/*     */   }
/*     */   
/*     */   public void load(TextureData data) {
/* 152 */     if (this.data != null && data.isManaged() != this.data.isManaged())
/* 153 */       throw new GdxRuntimeException("New data must have the same managed status as the old data"); 
/* 154 */     this.data = data;
/*     */     
/* 156 */     if (!data.isPrepared()) data.prepare();
/*     */     
/* 158 */     bind();
/* 159 */     uploadImageData(3553, data);
/*     */     
/* 161 */     unsafeSetFilter(this.minFilter, this.magFilter, true);
/* 162 */     unsafeSetWrap(this.uWrap, this.vWrap, true);
/* 163 */     unsafeSetAnisotropicFilter(this.anisotropicFilterLevel, true);
/* 164 */     Gdx.gl.glBindTexture(this.glTarget, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void reload() {
/* 171 */     if (!isManaged()) throw new GdxRuntimeException("Tried to reload unmanaged Texture"); 
/* 172 */     this.glHandle = Gdx.gl.glGenTexture();
/* 173 */     load(this.data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(Pixmap pixmap, int x, int y) {
/* 183 */     if (this.data.isManaged()) throw new GdxRuntimeException("can't draw to a managed texture");
/*     */     
/* 185 */     bind();
/* 186 */     Gdx.gl.glTexSubImage2D(this.glTarget, 0, x, y, pixmap.getWidth(), pixmap.getHeight(), pixmap.getGLFormat(), pixmap.getGLType(), pixmap
/* 187 */         .getPixels());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 192 */     return this.data.getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 197 */     return this.data.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDepth() {
/* 202 */     return 0;
/*     */   }
/*     */   
/*     */   public TextureData getTextureData() {
/* 206 */     return this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isManaged() {
/* 211 */     return this.data.isManaged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 220 */     if (this.glHandle == 0)
/* 221 */       return;  delete();
/* 222 */     if (this.data.isManaged() && managedTextures.get(Gdx.app) != null) ((Array)managedTextures.get(Gdx.app)).removeValue(this, true); 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 226 */     if (this.data instanceof com.badlogic.gdx.graphics.glutils.FileTextureData) return this.data.toString(); 
/* 227 */     return super.toString();
/*     */   }
/*     */   
/*     */   private static void addManagedTexture(Application app, Texture texture) {
/* 231 */     Array<Texture> managedTextureArray = managedTextures.get(app);
/* 232 */     if (managedTextureArray == null) managedTextureArray = new Array(); 
/* 233 */     managedTextureArray.add(texture);
/* 234 */     managedTextures.put(app, managedTextureArray);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void clearAllTextures(Application app) {
/* 239 */     managedTextures.remove(app);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void invalidateAllTextures(Application app) {
/* 244 */     Array<Texture> managedTextureArray = managedTextures.get(app);
/* 245 */     if (managedTextureArray == null)
/*     */       return; 
/* 247 */     if (assetManager == null) {
/* 248 */       for (int i = 0; i < managedTextureArray.size; i++) {
/* 249 */         Texture texture = (Texture)managedTextureArray.get(i);
/* 250 */         texture.reload();
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 256 */       assetManager.finishLoading();
/*     */ 
/*     */ 
/*     */       
/* 260 */       Array<Texture> textures = new Array(managedTextureArray);
/* 261 */       for (Array.ArrayIterator<Texture> arrayIterator = textures.iterator(); arrayIterator.hasNext(); ) { Texture texture = arrayIterator.next();
/* 262 */         String fileName = assetManager.getAssetFileName(texture);
/* 263 */         if (fileName == null) {
/* 264 */           texture.reload();
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 270 */         final int refCount = assetManager.getReferenceCount(fileName);
/* 271 */         assetManager.setReferenceCount(fileName, 0);
/* 272 */         texture.glHandle = 0;
/*     */ 
/*     */ 
/*     */         
/* 276 */         TextureLoader.TextureParameter params = new TextureLoader.TextureParameter();
/* 277 */         params.textureData = texture.getTextureData();
/* 278 */         params.minFilter = texture.getMinFilter();
/* 279 */         params.magFilter = texture.getMagFilter();
/* 280 */         params.wrapU = texture.getUWrap();
/* 281 */         params.wrapV = texture.getVWrap();
/* 282 */         params.genMipMaps = texture.data.useMipMaps();
/* 283 */         params.texture = texture;
/* 284 */         params.loadedCallback = new AssetLoaderParameters.LoadedCallback()
/*     */           {
/*     */             public void finishedLoading(AssetManager assetManager, String fileName, Class type) {
/* 287 */               assetManager.setReferenceCount(fileName, refCount);
/*     */             }
/*     */           };
/*     */ 
/*     */         
/* 292 */         assetManager.unload(fileName);
/* 293 */         texture.glHandle = Gdx.gl.glGenTexture();
/* 294 */         assetManager.load(fileName, Texture.class, (AssetLoaderParameters)params); }
/*     */ 
/*     */       
/* 297 */       managedTextureArray.clear();
/* 298 */       managedTextureArray.addAll(textures);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setAssetManager(AssetManager manager) {
/* 307 */     assetManager = manager;
/*     */   }
/*     */   
/*     */   public static String getManagedStatus() {
/* 311 */     StringBuilder builder = new StringBuilder();
/* 312 */     builder.append("Managed textures/app: { ");
/* 313 */     for (Application app : managedTextures.keySet()) {
/* 314 */       builder.append(((Array)managedTextures.get(app)).size);
/* 315 */       builder.append(" ");
/*     */     } 
/* 317 */     builder.append("}");
/* 318 */     return builder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getNumManagedTextures() {
/* 323 */     return ((Array)managedTextures.get(Gdx.app)).size;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\Texture.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */