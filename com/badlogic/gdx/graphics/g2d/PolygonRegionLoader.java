/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetDescriptor;
/*     */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.assets.loaders.FileHandleResolver;
/*     */ import com.badlogic.gdx.assets.loaders.SynchronousAssetLoader;
/*     */ import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.math.EarClippingTriangulator;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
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
/*     */ public class PolygonRegionLoader
/*     */   extends SynchronousAssetLoader<PolygonRegion, PolygonRegionLoader.PolygonRegionParameters>
/*     */ {
/*     */   public static class PolygonRegionParameters
/*     */     extends AssetLoaderParameters<PolygonRegion>
/*     */   {
/*  43 */     public String texturePrefix = "i ";
/*     */ 
/*     */ 
/*     */     
/*  47 */     public int readerBuffer = 1024;
/*     */ 
/*     */     
/*  50 */     public String[] textureExtensions = new String[] { "png", "PNG", "jpeg", "JPEG", "jpg", "JPG", "cim", "CIM", "etc1", "ETC1", "ktx", "KTX", "zktx", "ZKTX" };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  55 */   private PolygonRegionParameters defaultParameters = new PolygonRegionParameters();
/*     */   
/*  57 */   private EarClippingTriangulator triangulator = new EarClippingTriangulator();
/*     */   
/*     */   public PolygonRegionLoader() {
/*  60 */     this((FileHandleResolver)new InternalFileHandleResolver());
/*     */   }
/*     */   
/*     */   public PolygonRegionLoader(FileHandleResolver resolver) {
/*  64 */     super(resolver);
/*     */   }
/*     */ 
/*     */   
/*     */   public PolygonRegion load(AssetManager manager, String fileName, FileHandle file, PolygonRegionParameters parameter) {
/*  69 */     Texture texture = (Texture)manager.get((String)manager.getDependencies(fileName).first());
/*  70 */     return load(new TextureRegion(texture), file);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, PolygonRegionParameters params) {
/*  79 */     if (params == null) params = this.defaultParameters; 
/*  80 */     String image = null;
/*     */     try {
/*  82 */       BufferedReader reader = file.reader(params.readerBuffer);
/*  83 */       for (String line = reader.readLine(); line != null; line = reader.readLine()) {
/*  84 */         if (line.startsWith(params.texturePrefix)) {
/*  85 */           image = line.substring(params.texturePrefix.length()); break;
/*     */         } 
/*     */       } 
/*  88 */       reader.close();
/*  89 */     } catch (IOException e) {
/*  90 */       throw new GdxRuntimeException("Error reading " + fileName, e);
/*     */     } 
/*     */     
/*  93 */     if (image == null && params.textureExtensions != null) for (String extension : params.textureExtensions) {
/*  94 */         FileHandle sibling = file.sibling(file.nameWithoutExtension().concat("." + extension));
/*  95 */         if (sibling.exists()) image = sibling.name();
/*     */       
/*     */       }  
/*  98 */     if (image != null) {
/*  99 */       Array<AssetDescriptor> deps = new Array(1);
/* 100 */       deps.add(new AssetDescriptor(file.sibling(image), Texture.class));
/* 101 */       return deps;
/*     */     } 
/*     */     
/* 104 */     return null;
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
/*     */   public PolygonRegion load(TextureRegion textureRegion, FileHandle file) {
/* 117 */     BufferedReader reader = file.reader(256);
/*     */     
/*     */     try { while (true) {
/* 120 */         String line = reader.readLine();
/* 121 */         if (line == null)
/* 122 */           break;  if (line.startsWith("s")) {
/*     */           
/* 124 */           String[] polygonStrings = line.substring(1).trim().split(",");
/* 125 */           float[] vertices = new float[polygonStrings.length];
/* 126 */           for (int i = 0, n = vertices.length; i < n; i++) {
/* 127 */             vertices[i] = Float.parseFloat(polygonStrings[i]);
/*     */           }
/* 129 */           return new PolygonRegion(textureRegion, vertices, this.triangulator.computeTriangles(vertices).toArray());
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 135 */       StreamUtils.closeQuietly(reader); } catch (IOException ex) { throw new GdxRuntimeException("Error reading polygon shape file: " + file, ex); } finally { StreamUtils.closeQuietly(reader); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\PolygonRegionLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */