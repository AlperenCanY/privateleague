/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.assets.loaders.CubemapLoader;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.glutils.FacedCubemapData;
/*     */ import com.badlogic.gdx.graphics.glutils.PixmapTextureData;
/*     */ import com.badlogic.gdx.math.Vector3;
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
/*     */ public class Cubemap
/*     */   extends GLTexture
/*     */ {
/*     */   private static AssetManager assetManager;
/*  40 */   static final Map<Application, Array<Cubemap>> managedCubemaps = new HashMap<>();
/*     */   protected CubemapData data;
/*     */   
/*     */   public enum CubemapSide
/*     */   {
/*  45 */     PositiveX(0, 34069, 0.0F, -1.0F, 0.0F, 1.0F, 0.0F, 0.0F),
/*     */     
/*  47 */     NegativeX(1, 34070, 0.0F, -1.0F, 0.0F, -1.0F, 0.0F, 0.0F),
/*     */     
/*  49 */     PositiveY(2, 34071, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F),
/*     */     
/*  51 */     NegativeY(3, 34072, 0.0F, 0.0F, -1.0F, 0.0F, -1.0F, 0.0F),
/*     */     
/*  53 */     PositiveZ(4, 34073, 0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 1.0F),
/*     */     
/*  55 */     NegativeZ(5, 34074, 0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -1.0F);
/*     */     
/*     */     public final int index;
/*     */     
/*     */     public final int glEnum;
/*     */     
/*     */     public final Vector3 up;
/*     */     
/*     */     public final Vector3 direction;
/*     */ 
/*     */     
/*     */     CubemapSide(int index, int glEnum, float upX, float upY, float upZ, float directionX, float directionY, float directionZ) {
/*  67 */       this.index = index;
/*  68 */       this.glEnum = glEnum;
/*  69 */       this.up = new Vector3(upX, upY, upZ);
/*  70 */       this.direction = new Vector3(directionX, directionY, directionZ);
/*     */     }
/*     */ 
/*     */     
/*     */     public int getGLEnum() {
/*  75 */       return this.glEnum;
/*     */     }
/*     */ 
/*     */     
/*     */     public Vector3 getUp(Vector3 out) {
/*  80 */       return out.set(this.up);
/*     */     }
/*     */ 
/*     */     
/*     */     public Vector3 getDirection(Vector3 out) {
/*  85 */       return out.set(this.direction);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cubemap(CubemapData data) {
/*  93 */     super(34067);
/*  94 */     this.data = data;
/*  95 */     load(data);
/*  96 */     if (data.isManaged()) addManagedCubemap(Gdx.app, this);
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public Cubemap(FileHandle positiveX, FileHandle negativeX, FileHandle positiveY, FileHandle negativeY, FileHandle positiveZ, FileHandle negativeZ) {
/* 102 */     this(positiveX, negativeX, positiveY, negativeY, positiveZ, negativeZ, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Cubemap(FileHandle positiveX, FileHandle negativeX, FileHandle positiveY, FileHandle negativeY, FileHandle positiveZ, FileHandle negativeZ, boolean useMipMaps) {
/* 108 */     this(TextureData.Factory.loadFromFile(positiveX, useMipMaps), TextureData.Factory.loadFromFile(negativeX, useMipMaps), 
/* 109 */         TextureData.Factory.loadFromFile(positiveY, useMipMaps), TextureData.Factory.loadFromFile(negativeY, useMipMaps), 
/* 110 */         TextureData.Factory.loadFromFile(positiveZ, useMipMaps), TextureData.Factory.loadFromFile(negativeZ, useMipMaps));
/*     */   }
/*     */ 
/*     */   
/*     */   public Cubemap(Pixmap positiveX, Pixmap negativeX, Pixmap positiveY, Pixmap negativeY, Pixmap positiveZ, Pixmap negativeZ) {
/* 115 */     this(positiveX, negativeX, positiveY, negativeY, positiveZ, negativeZ, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Cubemap(Pixmap positiveX, Pixmap negativeX, Pixmap positiveY, Pixmap negativeY, Pixmap positiveZ, Pixmap negativeZ, boolean useMipMaps) {
/* 121 */     this((positiveX == null) ? null : (TextureData)new PixmapTextureData(positiveX, null, useMipMaps, false), (negativeX == null) ? null : (TextureData)new PixmapTextureData(negativeX, null, useMipMaps, false), (positiveY == null) ? null : (TextureData)new PixmapTextureData(positiveY, null, useMipMaps, false), (negativeY == null) ? null : (TextureData)new PixmapTextureData(negativeY, null, useMipMaps, false), (positiveZ == null) ? null : (TextureData)new PixmapTextureData(positiveZ, null, useMipMaps, false), (negativeZ == null) ? null : (TextureData)new PixmapTextureData(negativeZ, null, useMipMaps, false));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cubemap(int width, int height, int depth, Pixmap.Format format) {
/* 130 */     this((TextureData)new PixmapTextureData(new Pixmap(depth, height, format), null, false, true), (TextureData)new PixmapTextureData(new Pixmap(depth, height, format), null, false, true), (TextureData)new PixmapTextureData(new Pixmap(width, depth, format), null, false, true), (TextureData)new PixmapTextureData(new Pixmap(width, depth, format), null, false, true), (TextureData)new PixmapTextureData(new Pixmap(width, height, format), null, false, true), (TextureData)new PixmapTextureData(new Pixmap(width, height, format), null, false, true));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cubemap(TextureData positiveX, TextureData negativeX, TextureData positiveY, TextureData negativeY, TextureData positiveZ, TextureData negativeZ) {
/* 139 */     this((CubemapData)new FacedCubemapData(positiveX, negativeX, positiveY, negativeY, positiveZ, negativeZ));
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(CubemapData data) {
/* 144 */     if (!data.isPrepared()) data.prepare(); 
/* 145 */     bind();
/* 146 */     unsafeSetFilter(this.minFilter, this.magFilter, true);
/* 147 */     unsafeSetWrap(this.uWrap, this.vWrap, true);
/* 148 */     unsafeSetAnisotropicFilter(this.anisotropicFilterLevel, true);
/* 149 */     data.consumeCubemapData();
/* 150 */     Gdx.gl.glBindTexture(this.glTarget, 0);
/*     */   }
/*     */   
/*     */   public CubemapData getCubemapData() {
/* 154 */     return this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isManaged() {
/* 159 */     return this.data.isManaged();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void reload() {
/* 164 */     if (!isManaged()) throw new GdxRuntimeException("Tried to reload an unmanaged Cubemap"); 
/* 165 */     this.glHandle = Gdx.gl.glGenTexture();
/* 166 */     load(this.data);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 171 */     return this.data.getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 176 */     return this.data.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDepth() {
/* 181 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 191 */     if (this.glHandle == 0)
/* 192 */       return;  delete();
/* 193 */     if (this.data.isManaged() && managedCubemaps.get(Gdx.app) != null) ((Array)managedCubemaps.get(Gdx.app)).removeValue(this, true); 
/*     */   }
/*     */   
/*     */   private static void addManagedCubemap(Application app, Cubemap cubemap) {
/* 197 */     Array<Cubemap> managedCubemapArray = managedCubemaps.get(app);
/* 198 */     if (managedCubemapArray == null) managedCubemapArray = new Array(); 
/* 199 */     managedCubemapArray.add(cubemap);
/* 200 */     managedCubemaps.put(app, managedCubemapArray);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void clearAllCubemaps(Application app) {
/* 205 */     managedCubemaps.remove(app);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void invalidateAllCubemaps(Application app) {
/* 210 */     Array<Cubemap> managedCubemapArray = managedCubemaps.get(app);
/* 211 */     if (managedCubemapArray == null)
/*     */       return; 
/* 213 */     if (assetManager == null) {
/* 214 */       for (int i = 0; i < managedCubemapArray.size; i++) {
/* 215 */         Cubemap cubemap = (Cubemap)managedCubemapArray.get(i);
/* 216 */         cubemap.reload();
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 222 */       assetManager.finishLoading();
/*     */ 
/*     */ 
/*     */       
/* 226 */       Array<Cubemap> cubemaps = new Array(managedCubemapArray);
/* 227 */       for (Array.ArrayIterator<Cubemap> arrayIterator = cubemaps.iterator(); arrayIterator.hasNext(); ) { Cubemap cubemap = arrayIterator.next();
/* 228 */         String fileName = assetManager.getAssetFileName(cubemap);
/* 229 */         if (fileName == null) {
/* 230 */           cubemap.reload();
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 236 */         final int refCount = assetManager.getReferenceCount(fileName);
/* 237 */         assetManager.setReferenceCount(fileName, 0);
/* 238 */         cubemap.glHandle = 0;
/*     */ 
/*     */ 
/*     */         
/* 242 */         CubemapLoader.CubemapParameter params = new CubemapLoader.CubemapParameter();
/* 243 */         params.cubemapData = cubemap.getCubemapData();
/* 244 */         params.minFilter = cubemap.getMinFilter();
/* 245 */         params.magFilter = cubemap.getMagFilter();
/* 246 */         params.wrapU = cubemap.getUWrap();
/* 247 */         params.wrapV = cubemap.getVWrap();
/* 248 */         params.cubemap = cubemap;
/* 249 */         params.loadedCallback = new AssetLoaderParameters.LoadedCallback()
/*     */           {
/*     */             public void finishedLoading(AssetManager assetManager, String fileName, Class type) {
/* 252 */               assetManager.setReferenceCount(fileName, refCount);
/*     */             }
/*     */           };
/*     */ 
/*     */         
/* 257 */         assetManager.unload(fileName);
/* 258 */         cubemap.glHandle = Gdx.gl.glGenTexture();
/* 259 */         assetManager.load(fileName, Cubemap.class, (AssetLoaderParameters)params); }
/*     */ 
/*     */       
/* 262 */       managedCubemapArray.clear();
/* 263 */       managedCubemapArray.addAll(cubemaps);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setAssetManager(AssetManager manager) {
/* 272 */     assetManager = manager;
/*     */   }
/*     */   
/*     */   public static String getManagedStatus() {
/* 276 */     StringBuilder builder = new StringBuilder();
/* 277 */     builder.append("Managed cubemap/app: { ");
/* 278 */     for (Application app : managedCubemaps.keySet()) {
/* 279 */       builder.append(((Array)managedCubemaps.get(app)).size);
/* 280 */       builder.append(" ");
/*     */     } 
/* 282 */     builder.append("}");
/* 283 */     return builder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getNumManagedCubemaps() {
/* 288 */     return ((Array)managedCubemaps.get(Gdx.app)).size;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\Cubemap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */