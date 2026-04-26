/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.PixmapIO;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import java.io.IOException;
/*     */ import java.io.Writer;
/*     */ import java.util.regex.Matcher;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PixmapPackerIO
/*     */ {
/*     */   public enum ImageFormat
/*     */   {
/*  20 */     CIM(".cim"),
/*     */     
/*  22 */     PNG(".png");
/*     */     
/*     */     private final String extension;
/*     */ 
/*     */     
/*     */     public String getExtension() {
/*  28 */       return this.extension;
/*     */     }
/*     */     
/*     */     ImageFormat(String extension) {
/*  32 */       this.extension = extension;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SaveParameters
/*     */   {
/*  38 */     public PixmapPackerIO.ImageFormat format = PixmapPackerIO.ImageFormat.PNG;
/*  39 */     public Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest;
/*  40 */     public Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean useIndexes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FileHandle file, PixmapPacker packer) throws IOException {
/*  51 */     save(file, packer, new SaveParameters());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(FileHandle file, PixmapPacker packer, SaveParameters parameters) throws IOException {
/*  62 */     Writer writer = file.writer(false);
/*  63 */     int index = 0;
/*  64 */     for (Array.ArrayIterator<PixmapPacker.Page> arrayIterator = packer.pages.iterator(); arrayIterator.hasNext(); ) { PixmapPacker.Page page = arrayIterator.next();
/*  65 */       if (page.rects.size > 0) {
/*  66 */         FileHandle pageFile = file.sibling(file.nameWithoutExtension() + "_" + ++index + parameters.format.getExtension());
/*  67 */         switch (parameters.format) {
/*     */           case CIM:
/*  69 */             PixmapIO.writeCIM(pageFile, page.image);
/*     */             break;
/*     */           
/*     */           case PNG:
/*  73 */             PixmapIO.writePNG(pageFile, page.image);
/*     */             break;
/*     */         } 
/*     */         
/*  77 */         writer.write("\n");
/*  78 */         writer.write(pageFile.name() + "\n");
/*  79 */         writer.write("size: " + page.image.getWidth() + "," + page.image.getHeight() + "\n");
/*  80 */         writer.write("format: " + packer.pageFormat.name() + "\n");
/*  81 */         writer.write("filter: " + parameters.minFilter.name() + "," + parameters.magFilter.name() + "\n");
/*  82 */         writer.write("repeat: none\n");
/*  83 */         for (ObjectMap.Keys<String> keys = page.rects.keys().iterator(); keys.hasNext(); ) { String name = keys.next();
/*  84 */           int imageIndex = -1;
/*  85 */           String imageName = name;
/*  86 */           if (parameters.useIndexes) {
/*  87 */             Matcher matcher = PixmapPacker.indexPattern.matcher(imageName);
/*  88 */             if (matcher.matches()) {
/*  89 */               imageName = matcher.group(1);
/*  90 */               imageIndex = Integer.parseInt(matcher.group(2));
/*     */             } 
/*     */           } 
/*  93 */           writer.write(imageName + "\n");
/*  94 */           PixmapPacker.PixmapPackerRectangle rect = (PixmapPacker.PixmapPackerRectangle)page.rects.get(name);
/*  95 */           writer.write("  rotate: false\n");
/*  96 */           writer.write("  xy: " + (int)rect.x + "," + (int)rect.y + "\n");
/*  97 */           writer.write("  size: " + (int)rect.width + "," + (int)rect.height + "\n");
/*  98 */           if (rect.splits != null) {
/*  99 */             writer.write("  split: " + rect.splits[0] + ", " + rect.splits[1] + ", " + rect.splits[2] + ", " + rect.splits[3] + "\n");
/* 100 */             if (rect.pads != null) {
/* 101 */               writer.write("  pad: " + rect.pads[0] + ", " + rect.pads[1] + ", " + rect.pads[2] + ", " + rect.pads[3] + "\n");
/*     */             }
/*     */           } 
/* 104 */           writer.write("  orig: " + rect.originalWidth + ", " + rect.originalHeight + "\n");
/* 105 */           writer.write("  offset: " + rect.offsetX + ", " + (int)(rect.originalHeight - rect.height - rect.offsetY) + "\n");
/*     */           
/* 107 */           writer.write("  index: " + imageIndex + "\n"); }
/*     */       
/*     */       }  }
/*     */     
/* 111 */     writer.close();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\PixmapPackerIO.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */