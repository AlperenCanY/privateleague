/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.TextureData;
/*     */ import com.badlogic.gdx.graphics.glutils.PixmapTextureData;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.OrderedMap;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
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
/*     */ public class PixmapPacker
/*     */   implements Disposable
/*     */ {
/*     */   boolean packToTexture;
/*     */   boolean disposed;
/*     */   int pageWidth;
/*     */   int pageHeight;
/*     */   Pixmap.Format pageFormat;
/*     */   int padding;
/*     */   boolean duplicateBorder;
/*     */   boolean stripWhitespaceX;
/*     */   boolean stripWhitespaceY;
/*     */   int alphaThreshold;
/* 109 */   Color transparentColor = new Color(0.0F, 0.0F, 0.0F, 0.0F);
/* 110 */   final Array<Page> pages = new Array();
/*     */   
/*     */   PackStrategy packStrategy;
/* 113 */   static Pattern indexPattern = Pattern.compile("(.+)_(\\d+)$");
/*     */   
/*     */   private Color c;
/*     */   
/*     */   public PixmapPacker(int pageWidth, int pageHeight, Pixmap.Format pageFormat, int padding, boolean duplicateBorder) {
/* 118 */     this(pageWidth, pageHeight, pageFormat, padding, duplicateBorder, false, false, new GuillotineStrategy());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PixmapPacker(int pageWidth, int pageHeight, Pixmap.Format pageFormat, int padding, boolean duplicateBorder, PackStrategy packStrategy) {
/* 124 */     this(pageWidth, pageHeight, pageFormat, padding, duplicateBorder, false, false, packStrategy);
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
/*     */   public void sort(Array<Pixmap> images) {
/* 150 */     this.packStrategy.sort(images);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized Rectangle pack(Pixmap image) {
/* 156 */     return pack(null, image);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized Rectangle pack(String name, Pixmap image) {
/*     */     PixmapPackerRectangle rect;
/* 166 */     if (this.disposed) return null; 
/* 167 */     if (name != null && getRect(name) != null) {
/* 168 */       throw new GdxRuntimeException("Pixmap has already been packed with name: " + name);
/*     */     }
/*     */     
/* 171 */     Pixmap pixmapToDispose = null;
/* 172 */     if (name != null && name.endsWith(".9")) {
/* 173 */       rect = new PixmapPackerRectangle(0, 0, image.getWidth() - 2, image.getHeight() - 2);
/* 174 */       pixmapToDispose = new Pixmap(image.getWidth() - 2, image.getHeight() - 2, image.getFormat());
/* 175 */       pixmapToDispose.setBlending(Pixmap.Blending.None);
/* 176 */       rect.splits = getSplits(image);
/* 177 */       rect.pads = getPads(image, rect.splits);
/* 178 */       pixmapToDispose.drawPixmap(image, 0, 0, 1, 1, image.getWidth() - 1, image.getHeight() - 1);
/* 179 */       image = pixmapToDispose;
/* 180 */       name = name.split("\\.")[0];
/*     */     }
/* 182 */     else if (this.stripWhitespaceX || this.stripWhitespaceY) {
/* 183 */       int originalWidth = image.getWidth();
/* 184 */       int originalHeight = image.getHeight();
/*     */       
/* 186 */       int top = 0;
/* 187 */       int bottom = image.getHeight();
/* 188 */       if (this.stripWhitespaceY) {
/*     */         int y;
/* 190 */         label99: for (y = 0; y < image.getHeight(); y++) {
/* 191 */           for (int x = 0; x < image.getWidth(); x++) {
/* 192 */             int pixel = image.getPixel(x, y);
/* 193 */             int alpha = pixel & 0xFF;
/* 194 */             if (alpha > this.alphaThreshold)
/*     */               break label99; 
/* 196 */           }  top++;
/*     */         } 
/*     */         
/* 199 */         for (y = image.getHeight(); --y >= top; ) {
/* 200 */           for (int x = 0; x < image.getWidth(); x++) {
/* 201 */             int pixel = image.getPixel(x, y);
/* 202 */             int alpha = pixel & 0xFF;
/* 203 */             if (alpha > this.alphaThreshold)
/*     */               // Byte code: goto -> 359 
/* 205 */           }  bottom--;
/*     */         } 
/*     */       } 
/* 208 */       int left = 0;
/* 209 */       int right = image.getWidth();
/* 210 */       if (this.stripWhitespaceX) {
/*     */         int x;
/* 212 */         label100: for (x = 0; x < image.getWidth(); x++) {
/* 213 */           for (int y = top; y < bottom; y++) {
/* 214 */             int pixel = image.getPixel(x, y);
/* 215 */             int alpha = pixel & 0xFF;
/* 216 */             if (alpha > this.alphaThreshold)
/*     */               break label100; 
/* 218 */           }  left++;
/*     */         } 
/*     */         
/* 221 */         for (x = image.getWidth(); --x >= left; ) {
/* 222 */           for (int y = top; y < bottom; y++) {
/* 223 */             int pixel = image.getPixel(x, y);
/* 224 */             int alpha = pixel & 0xFF;
/* 225 */             if (alpha > this.alphaThreshold)
/*     */               // Byte code: goto -> 512 
/* 227 */           }  right--;
/*     */         } 
/*     */       } 
/*     */       
/* 231 */       int newWidth = right - left;
/* 232 */       int newHeight = bottom - top;
/*     */       
/* 234 */       pixmapToDispose = new Pixmap(newWidth, newHeight, image.getFormat());
/* 235 */       pixmapToDispose.setBlending(Pixmap.Blending.None);
/* 236 */       pixmapToDispose.drawPixmap(image, 0, 0, left, top, newWidth, newHeight);
/* 237 */       image = pixmapToDispose;
/*     */       
/* 239 */       rect = new PixmapPackerRectangle(0, 0, newWidth, newHeight, left, top, originalWidth, originalHeight);
/*     */     } else {
/* 241 */       rect = new PixmapPackerRectangle(0, 0, image.getWidth(), image.getHeight());
/*     */     } 
/*     */ 
/*     */     
/* 245 */     if (rect.getWidth() > this.pageWidth || rect.getHeight() > this.pageHeight) {
/* 246 */       if (name == null) throw new GdxRuntimeException("Page size too small for pixmap."); 
/* 247 */       throw new GdxRuntimeException("Page size too small for pixmap: " + name);
/*     */     } 
/*     */     
/* 250 */     Page page = this.packStrategy.pack(this, name, rect);
/* 251 */     if (name != null) {
/* 252 */       page.rects.put(name, rect);
/* 253 */       page.addedRects.add(name);
/*     */     } 
/*     */     
/* 256 */     int rectX = (int)rect.x, rectY = (int)rect.y, rectWidth = (int)rect.width, rectHeight = (int)rect.height;
/*     */     
/* 258 */     if (this.packToTexture && !this.duplicateBorder && page.texture != null && !page.dirty) {
/* 259 */       page.texture.bind();
/* 260 */       Gdx.gl.glTexSubImage2D(page.texture.glTarget, 0, rectX, rectY, rectWidth, rectHeight, image.getGLFormat(), image
/* 261 */           .getGLType(), image.getPixels());
/*     */     } else {
/* 263 */       page.dirty = true;
/*     */     } 
/* 265 */     page.image.drawPixmap(image, rectX, rectY);
/*     */     
/* 267 */     if (this.duplicateBorder) {
/* 268 */       int imageWidth = image.getWidth(), imageHeight = image.getHeight();
/*     */       
/* 270 */       page.image.drawPixmap(image, 0, 0, 1, 1, rectX - 1, rectY - 1, 1, 1);
/* 271 */       page.image.drawPixmap(image, imageWidth - 1, 0, 1, 1, rectX + rectWidth, rectY - 1, 1, 1);
/* 272 */       page.image.drawPixmap(image, 0, imageHeight - 1, 1, 1, rectX - 1, rectY + rectHeight, 1, 1);
/* 273 */       page.image.drawPixmap(image, imageWidth - 1, imageHeight - 1, 1, 1, rectX + rectWidth, rectY + rectHeight, 1, 1);
/*     */       
/* 275 */       page.image.drawPixmap(image, 0, 0, imageWidth, 1, rectX, rectY - 1, rectWidth, 1);
/* 276 */       page.image.drawPixmap(image, 0, imageHeight - 1, imageWidth, 1, rectX, rectY + rectHeight, rectWidth, 1);
/* 277 */       page.image.drawPixmap(image, 0, 0, 1, imageHeight, rectX - 1, rectY, 1, rectHeight);
/* 278 */       page.image.drawPixmap(image, imageWidth - 1, 0, 1, imageHeight, rectX + rectWidth, rectY, 1, rectHeight);
/*     */     } 
/*     */     
/* 281 */     if (pixmapToDispose != null) {
/* 282 */       pixmapToDispose.dispose();
/*     */     }
/*     */     
/* 285 */     return rect;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<Page> getPages() {
/* 291 */     return this.pages;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized Rectangle getRect(String name) {
/* 297 */     for (Array.ArrayIterator<Page> arrayIterator = this.pages.iterator(); arrayIterator.hasNext(); ) { Page page = arrayIterator.next();
/* 298 */       Rectangle rect = (Rectangle)page.rects.get(name);
/* 299 */       if (rect != null) return rect;  }
/*     */     
/* 301 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized Page getPage(String name) {
/* 307 */     for (Array.ArrayIterator<Page> arrayIterator = this.pages.iterator(); arrayIterator.hasNext(); ) { Page page = arrayIterator.next();
/* 308 */       Rectangle rect = (Rectangle)page.rects.get(name);
/* 309 */       if (rect != null) return page;  }
/*     */     
/* 311 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized int getPageIndex(String name) {
/* 318 */     for (int i = 0; i < this.pages.size; i++) {
/* 319 */       Rectangle rect = (Rectangle)((Page)this.pages.get(i)).rects.get(name);
/* 320 */       if (rect != null) return i; 
/*     */     } 
/* 322 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void dispose() {
/* 328 */     for (Array.ArrayIterator<Page> arrayIterator = this.pages.iterator(); arrayIterator.hasNext(); ) { Page page = arrayIterator.next();
/* 329 */       if (page.texture == null) {
/* 330 */         page.image.dispose();
/*     */       } }
/*     */     
/* 333 */     this.disposed = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized TextureAtlas generateTextureAtlas(Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean useMipMaps) {
/* 339 */     TextureAtlas atlas = new TextureAtlas();
/* 340 */     updateTextureAtlas(atlas, minFilter, magFilter, useMipMaps);
/* 341 */     return atlas;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void updateTextureAtlas(TextureAtlas atlas, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean useMipMaps) {
/* 350 */     updateTextureAtlas(atlas, minFilter, magFilter, useMipMaps, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void updateTextureAtlas(TextureAtlas atlas, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean useMipMaps, boolean useIndexes) {
/* 359 */     updatePageTextures(minFilter, magFilter, useMipMaps);
/* 360 */     for (Array.ArrayIterator<Page> arrayIterator = this.pages.iterator(); arrayIterator.hasNext(); ) { Page page = arrayIterator.next();
/* 361 */       if (page.addedRects.size > 0) {
/* 362 */         for (Array.ArrayIterator<String> arrayIterator1 = page.addedRects.iterator(); arrayIterator1.hasNext(); ) { String name = arrayIterator1.next();
/* 363 */           PixmapPackerRectangle rect = (PixmapPackerRectangle)page.rects.get(name);
/* 364 */           TextureAtlas.AtlasRegion region = new TextureAtlas.AtlasRegion(page.texture, (int)rect.x, (int)rect.y, (int)rect.width, (int)rect.height);
/*     */           
/* 366 */           if (rect.splits != null) {
/* 367 */             region.names = new String[] { "split", "pad" };
/* 368 */             region.values = new int[][] { rect.splits, rect.pads };
/*     */           } 
/*     */           
/* 371 */           int imageIndex = -1;
/* 372 */           String imageName = name;
/*     */           
/* 374 */           if (useIndexes) {
/* 375 */             Matcher matcher = indexPattern.matcher(imageName);
/* 376 */             if (matcher.matches()) {
/* 377 */               imageName = matcher.group(1);
/* 378 */               imageIndex = Integer.parseInt(matcher.group(2));
/*     */             } 
/*     */           } 
/*     */           
/* 382 */           region.name = imageName;
/* 383 */           region.index = imageIndex;
/* 384 */           region.offsetX = rect.offsetX;
/* 385 */           region.offsetY = (int)(rect.originalHeight - rect.height - rect.offsetY);
/* 386 */           region.originalWidth = rect.originalWidth;
/* 387 */           region.originalHeight = rect.originalHeight;
/*     */           
/* 389 */           atlas.getRegions().add(region); }
/*     */         
/* 391 */         page.addedRects.clear();
/* 392 */         atlas.getTextures().add(page.texture);
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void updateTextureRegions(Array<TextureRegion> regions, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean useMipMaps) {
/* 401 */     updatePageTextures(minFilter, magFilter, useMipMaps);
/* 402 */     while (regions.size < this.pages.size) {
/* 403 */       regions.add(new TextureRegion(((Page)this.pages.get(regions.size)).texture));
/*     */     }
/*     */   }
/*     */   
/*     */   public synchronized void updatePageTextures(Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean useMipMaps) {
/* 408 */     for (Array.ArrayIterator<Page> arrayIterator = this.pages.iterator(); arrayIterator.hasNext(); ) { Page page = arrayIterator.next();
/* 409 */       page.updateTexture(minFilter, magFilter, useMipMaps); }
/*     */   
/*     */   }
/*     */   public int getPageWidth() {
/* 413 */     return this.pageWidth;
/*     */   }
/*     */   
/*     */   public void setPageWidth(int pageWidth) {
/* 417 */     this.pageWidth = pageWidth;
/*     */   }
/*     */   
/*     */   public int getPageHeight() {
/* 421 */     return this.pageHeight;
/*     */   }
/*     */   
/*     */   public void setPageHeight(int pageHeight) {
/* 425 */     this.pageHeight = pageHeight;
/*     */   }
/*     */   
/*     */   public Pixmap.Format getPageFormat() {
/* 429 */     return this.pageFormat;
/*     */   }
/*     */   
/*     */   public void setPageFormat(Pixmap.Format pageFormat) {
/* 433 */     this.pageFormat = pageFormat;
/*     */   }
/*     */   
/*     */   public int getPadding() {
/* 437 */     return this.padding;
/*     */   }
/*     */   
/*     */   public void setPadding(int padding) {
/* 441 */     this.padding = padding;
/*     */   }
/*     */   
/*     */   public boolean getDuplicateBorder() {
/* 445 */     return this.duplicateBorder;
/*     */   }
/*     */   
/*     */   public void setDuplicateBorder(boolean duplicateBorder) {
/* 449 */     this.duplicateBorder = duplicateBorder;
/*     */   }
/*     */   
/*     */   public boolean getPackToTexture() {
/* 453 */     return this.packToTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackToTexture(boolean packToTexture) {
/* 460 */     this.packToTexture = packToTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Page
/*     */   {
/* 467 */     OrderedMap<String, PixmapPacker.PixmapPackerRectangle> rects = new OrderedMap();
/*     */     Pixmap image;
/*     */     Texture texture;
/* 470 */     final Array<String> addedRects = new Array();
/*     */     
/*     */     boolean dirty;
/*     */     
/*     */     public Page(PixmapPacker packer) {
/* 475 */       this.image = new Pixmap(packer.pageWidth, packer.pageHeight, packer.pageFormat);
/* 476 */       this.image.setBlending(Pixmap.Blending.None);
/* 477 */       this.image.setColor(packer.getTransparentColor());
/* 478 */       this.image.fill();
/*     */     }
/*     */     
/*     */     public Pixmap getPixmap() {
/* 482 */       return this.image;
/*     */     }
/*     */     
/*     */     public OrderedMap<String, PixmapPacker.PixmapPackerRectangle> getRects() {
/* 486 */       return this.rects;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Texture getTexture() {
/* 492 */       return this.texture;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean updateTexture(Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean useMipMaps) {
/* 499 */       if (this.texture != null) {
/* 500 */         if (!this.dirty) return false; 
/* 501 */         this.texture.load(this.texture.getTextureData());
/*     */       } else {
/* 503 */         this.texture = new Texture((TextureData)new PixmapTextureData(this.image, this.image.getFormat(), useMipMaps, false, true))
/*     */           {
/*     */             public void dispose() {
/* 506 */               super.dispose();
/* 507 */               PixmapPacker.Page.this.image.dispose();
/*     */             }
/*     */           };
/* 510 */         this.texture.setFilter(minFilter, magFilter);
/*     */       } 
/* 512 */       this.dirty = false;
/* 513 */       return true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface PackStrategy
/*     */   {
/*     */     void sort(Array<Pixmap> param1Array);
/*     */ 
/*     */     
/*     */     PixmapPacker.Page pack(PixmapPacker param1PixmapPacker, String param1String, Rectangle param1Rectangle);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class GuillotineStrategy
/*     */     implements PackStrategy
/*     */   {
/*     */     Comparator<Pixmap> comparator;
/*     */ 
/*     */     
/*     */     public void sort(Array<Pixmap> pixmaps) {
/* 535 */       if (this.comparator == null) {
/* 536 */         this.comparator = new Comparator<Pixmap>() {
/*     */             public int compare(Pixmap o1, Pixmap o2) {
/* 538 */               return Math.max(o1.getWidth(), o1.getHeight()) - Math.max(o2.getWidth(), o2.getHeight());
/*     */             }
/*     */           };
/*     */       }
/* 542 */       pixmaps.sort(this.comparator);
/*     */     }
/*     */     
/*     */     public PixmapPacker.Page pack(PixmapPacker packer, String name, Rectangle rect) {
/*     */       GuillotinePage page;
/* 547 */       if (packer.pages.size == 0) {
/*     */         
/* 549 */         page = new GuillotinePage(packer);
/* 550 */         packer.pages.add(page);
/*     */       } else {
/*     */         
/* 553 */         page = (GuillotinePage)packer.pages.peek();
/*     */       } 
/*     */       
/* 556 */       int padding = packer.padding;
/* 557 */       rect.width += padding;
/* 558 */       rect.height += padding;
/* 559 */       Node node = insert(page.root, rect);
/* 560 */       if (node == null) {
/*     */         
/* 562 */         page = new GuillotinePage(packer);
/* 563 */         packer.pages.add(page);
/* 564 */         node = insert(page.root, rect);
/*     */       } 
/* 566 */       node.full = true;
/* 567 */       rect.set(node.rect.x, node.rect.y, node.rect.width - padding, node.rect.height - padding);
/* 568 */       return page;
/*     */     }
/*     */     
/*     */     private Node insert(Node node, Rectangle rect) {
/* 572 */       if (!node.full && node.leftChild != null && node.rightChild != null) {
/* 573 */         Node newNode = insert(node.leftChild, rect);
/* 574 */         if (newNode == null) newNode = insert(node.rightChild, rect); 
/* 575 */         return newNode;
/*     */       } 
/* 577 */       if (node.full) return null; 
/* 578 */       if (node.rect.width == rect.width && node.rect.height == rect.height) return node; 
/* 579 */       if (node.rect.width < rect.width || node.rect.height < rect.height) return null;
/*     */       
/* 581 */       node.leftChild = new Node();
/* 582 */       node.rightChild = new Node();
/*     */       
/* 584 */       int deltaWidth = (int)node.rect.width - (int)rect.width;
/* 585 */       int deltaHeight = (int)node.rect.height - (int)rect.height;
/* 586 */       if (deltaWidth > deltaHeight) {
/* 587 */         node.leftChild.rect.x = node.rect.x;
/* 588 */         node.leftChild.rect.y = node.rect.y;
/* 589 */         node.leftChild.rect.width = rect.width;
/* 590 */         node.leftChild.rect.height = node.rect.height;
/*     */         
/* 592 */         node.rect.x += rect.width;
/* 593 */         node.rightChild.rect.y = node.rect.y;
/* 594 */         node.rect.width -= rect.width;
/* 595 */         node.rightChild.rect.height = node.rect.height;
/*     */       } else {
/* 597 */         node.leftChild.rect.x = node.rect.x;
/* 598 */         node.leftChild.rect.y = node.rect.y;
/* 599 */         node.leftChild.rect.width = node.rect.width;
/* 600 */         node.leftChild.rect.height = rect.height;
/*     */         
/* 602 */         node.rightChild.rect.x = node.rect.x;
/* 603 */         node.rect.y += rect.height;
/* 604 */         node.rightChild.rect.width = node.rect.width;
/* 605 */         node.rect.height -= rect.height;
/*     */       } 
/*     */       
/* 608 */       return insert(node.leftChild, rect);
/*     */     }
/*     */     
/*     */     static final class Node
/*     */     {
/*     */       public Node leftChild;
/*     */       public Node rightChild;
/* 615 */       public final Rectangle rect = new Rectangle();
/*     */       public boolean full;
/*     */     }
/*     */     
/*     */     static class GuillotinePage extends PixmapPacker.Page {
/*     */       PixmapPacker.GuillotineStrategy.Node root;
/*     */       
/*     */       public GuillotinePage(PixmapPacker packer) {
/* 623 */         super(packer);
/* 624 */         this.root = new PixmapPacker.GuillotineStrategy.Node();
/* 625 */         this.root.rect.x = packer.padding;
/* 626 */         this.root.rect.y = packer.padding;
/* 627 */         this.root.rect.width = (packer.pageWidth - packer.padding * 2);
/* 628 */         this.root.rect.height = (packer.pageHeight - packer.padding * 2);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SkylineStrategy
/*     */     implements PackStrategy
/*     */   {
/*     */     Comparator<Pixmap> comparator;
/*     */     
/*     */     public void sort(Array<Pixmap> images) {
/* 639 */       if (this.comparator == null) {
/* 640 */         this.comparator = new Comparator<Pixmap>() {
/*     */             public int compare(Pixmap o1, Pixmap o2) {
/* 642 */               return o1.getHeight() - o2.getHeight();
/*     */             }
/*     */           };
/*     */       }
/* 646 */       images.sort(this.comparator);
/*     */     }
/*     */     
/*     */     public PixmapPacker.Page pack(PixmapPacker packer, String name, Rectangle rect) {
/* 650 */       int padding = packer.padding;
/* 651 */       int pageWidth = packer.pageWidth - padding * 2, pageHeight = packer.pageHeight - padding * 2;
/* 652 */       int rectWidth = (int)rect.width + padding, rectHeight = (int)rect.height + padding;
/* 653 */       for (int i = 0, n = packer.pages.size; i < n; i++) {
/* 654 */         SkylinePage skylinePage = (SkylinePage)packer.pages.get(i);
/* 655 */         SkylinePage.Row bestRow = null;
/*     */         
/* 657 */         for (int ii = 0, nn = skylinePage.rows.size - 1; ii < nn; ii++) {
/* 658 */           SkylinePage.Row row1 = (SkylinePage.Row)skylinePage.rows.get(ii);
/* 659 */           if (row1.x + rectWidth < pageWidth && 
/* 660 */             row1.y + rectHeight < pageHeight && 
/* 661 */             rectHeight <= row1.height && (
/* 662 */             bestRow == null || row1.height < bestRow.height)) bestRow = row1; 
/*     */         } 
/* 664 */         if (bestRow == null) {
/*     */           
/* 666 */           SkylinePage.Row row1 = (SkylinePage.Row)skylinePage.rows.peek();
/* 667 */           if (row1.y + rectHeight >= pageHeight)
/* 668 */             continue;  if (row1.x + rectWidth < pageWidth) {
/* 669 */             row1.height = Math.max(row1.height, rectHeight);
/* 670 */             bestRow = row1;
/* 671 */           } else if (row1.y + row1.height + rectHeight < pageHeight) {
/*     */             
/* 673 */             bestRow = new SkylinePage.Row();
/* 674 */             row1.y += row1.height;
/* 675 */             bestRow.height = rectHeight;
/* 676 */             skylinePage.rows.add(bestRow);
/*     */           } 
/*     */         } 
/* 679 */         if (bestRow != null) {
/* 680 */           rect.x = bestRow.x;
/* 681 */           rect.y = bestRow.y;
/* 682 */           bestRow.x += rectWidth;
/* 683 */           return skylinePage;
/*     */         } 
/*     */         continue;
/*     */       } 
/* 687 */       SkylinePage page = new SkylinePage(packer);
/* 688 */       packer.pages.add(page);
/* 689 */       SkylinePage.Row row = new SkylinePage.Row();
/* 690 */       row.x = padding + rectWidth;
/* 691 */       row.y = padding;
/* 692 */       row.height = rectHeight;
/* 693 */       page.rows.add(row);
/* 694 */       rect.x = padding;
/* 695 */       rect.y = padding;
/* 696 */       return page;
/*     */     }
/*     */     
/*     */     static class SkylinePage extends PixmapPacker.Page {
/* 700 */       Array<Row> rows = new Array();
/*     */       
/*     */       public SkylinePage(PixmapPacker packer) {
/* 703 */         super(packer);
/*     */       }
/*     */       static class Row {
/*     */         int x; int y;
/*     */         int height; }
/*     */     }
/*     */     
/*     */     static class Row { int x;
/*     */       int y;
/*     */       int height; } }
/*     */   
/*     */   public Color getTransparentColor() {
/* 715 */     return this.transparentColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTransparentColor(Color color) {
/* 722 */     this.transparentColor.set(color);
/*     */   }
/*     */ 
/*     */   
/*     */   private int[] getSplits(Pixmap raster) {
/* 727 */     int startX = getSplitPoint(raster, 1, 0, true, true);
/* 728 */     int endX = getSplitPoint(raster, startX, 0, false, true);
/* 729 */     int startY = getSplitPoint(raster, 0, 1, true, false);
/* 730 */     int endY = getSplitPoint(raster, 0, startY, false, false);
/*     */ 
/*     */     
/* 733 */     getSplitPoint(raster, endX + 1, 0, true, true);
/* 734 */     getSplitPoint(raster, 0, endY + 1, true, false);
/*     */ 
/*     */     
/* 737 */     if (startX == 0 && endX == 0 && startY == 0 && endY == 0) return null;
/*     */ 
/*     */     
/* 740 */     if (startX != 0) {
/* 741 */       startX--;
/* 742 */       endX = raster.getWidth() - 2 - endX - 1;
/*     */     } else {
/*     */       
/* 745 */       endX = raster.getWidth() - 2;
/*     */     } 
/* 747 */     if (startY != 0) {
/* 748 */       startY--;
/* 749 */       endY = raster.getHeight() - 2 - endY - 1;
/*     */     } else {
/*     */       
/* 752 */       endY = raster.getHeight() - 2;
/*     */     } 
/*     */     
/* 755 */     return new int[] { startX, endX, startY, endY };
/*     */   }
/*     */ 
/*     */   
/*     */   private int[] getPads(Pixmap raster, int[] splits) {
/* 760 */     int bottom = raster.getHeight() - 1;
/* 761 */     int right = raster.getWidth() - 1;
/*     */     
/* 763 */     int startX = getSplitPoint(raster, 1, bottom, true, true);
/* 764 */     int startY = getSplitPoint(raster, right, 1, true, false);
/*     */ 
/*     */     
/* 767 */     int endX = 0;
/* 768 */     int endY = 0;
/* 769 */     if (startX != 0) endX = getSplitPoint(raster, startX + 1, bottom, false, true); 
/* 770 */     if (startY != 0) endY = getSplitPoint(raster, right, startY + 1, false, false);
/*     */ 
/*     */     
/* 773 */     getSplitPoint(raster, endX + 1, bottom, true, true);
/* 774 */     getSplitPoint(raster, right, endY + 1, true, false);
/*     */ 
/*     */     
/* 777 */     if (startX == 0 && endX == 0 && startY == 0 && endY == 0) {
/* 778 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 782 */     if (startX == 0 && endX == 0) {
/* 783 */       startX = -1;
/* 784 */       endX = -1;
/*     */     }
/* 786 */     else if (startX > 0) {
/* 787 */       startX--;
/* 788 */       endX = raster.getWidth() - 2 - endX - 1;
/*     */     } else {
/*     */       
/* 791 */       endX = raster.getWidth() - 2;
/*     */     } 
/*     */     
/* 794 */     if (startY == 0 && endY == 0) {
/* 795 */       startY = -1;
/* 796 */       endY = -1;
/*     */     }
/* 798 */     else if (startY > 0) {
/* 799 */       startY--;
/* 800 */       endY = raster.getHeight() - 2 - endY - 1;
/*     */     } else {
/*     */       
/* 803 */       endY = raster.getHeight() - 2;
/*     */     } 
/*     */ 
/*     */     
/* 807 */     int[] pads = { startX, endX, startY, endY };
/*     */     
/* 809 */     if (splits != null && Arrays.equals(pads, splits)) {
/* 810 */       return null;
/*     */     }
/*     */     
/* 813 */     return pads;
/*     */   }
/*     */   
/* 816 */   public PixmapPacker(int pageWidth, int pageHeight, Pixmap.Format pageFormat, int padding, boolean duplicateBorder, boolean stripWhitespaceX, boolean stripWhitespaceY, PackStrategy packStrategy) { this.c = new Color(); this.pageWidth = pageWidth; this.pageHeight = pageHeight; this.pageFormat = pageFormat; this.padding = padding; this.duplicateBorder = duplicateBorder; this.stripWhitespaceX = stripWhitespaceX;
/*     */     this.stripWhitespaceY = stripWhitespaceY;
/* 818 */     this.packStrategy = packStrategy; } private int getSplitPoint(Pixmap raster, int startX, int startY, boolean startPoint, boolean xAxis) { int[] rgba = new int[4];
/*     */     
/* 820 */     int next = xAxis ? startX : startY;
/* 821 */     int end = xAxis ? raster.getWidth() : raster.getHeight();
/* 822 */     int breakA = startPoint ? 255 : 0;
/*     */     
/* 824 */     int x = startX;
/* 825 */     int y = startY;
/* 826 */     while (next != end) {
/* 827 */       if (xAxis) {
/* 828 */         x = next;
/*     */       } else {
/* 830 */         y = next;
/*     */       } 
/* 832 */       int colint = raster.getPixel(x, y);
/* 833 */       this.c.set(colint);
/* 834 */       rgba[0] = (int)(this.c.r * 255.0F);
/* 835 */       rgba[1] = (int)(this.c.g * 255.0F);
/* 836 */       rgba[2] = (int)(this.c.b * 255.0F);
/* 837 */       rgba[3] = (int)(this.c.a * 255.0F);
/* 838 */       if (rgba[3] == breakA) return next;
/*     */       
/* 840 */       if (!startPoint && (rgba[0] != 0 || rgba[1] != 0 || rgba[2] != 0 || rgba[3] != 255)) System.out.println(x + "  " + y + " " + rgba + " ");
/*     */       
/* 842 */       next++;
/*     */     } 
/*     */     
/* 845 */     return 0; }
/*     */   
/*     */   public static class PixmapPackerRectangle extends Rectangle { int[] splits;
/*     */     int[] pads;
/*     */     int offsetX;
/*     */     int offsetY;
/*     */     int originalWidth;
/*     */     int originalHeight;
/*     */     
/*     */     PixmapPackerRectangle(int x, int y, int width, int height) {
/* 855 */       super(x, y, width, height);
/* 856 */       this.offsetX = 0;
/* 857 */       this.offsetY = 0;
/* 858 */       this.originalWidth = width;
/* 859 */       this.originalHeight = height;
/*     */     }
/*     */     
/*     */     PixmapPackerRectangle(int x, int y, int width, int height, int left, int top, int originalWidth, int originalHeight) {
/* 863 */       super(x, y, width, height);
/* 864 */       this.offsetX = left;
/* 865 */       this.offsetY = top;
/* 866 */       this.originalWidth = originalWidth;
/* 867 */       this.originalHeight = originalHeight;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\PixmapPacker.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */