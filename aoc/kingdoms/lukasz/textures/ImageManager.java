/*     */ package aoc.kingdoms.lukasz.textures;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImageManager
/*     */ {
/*  18 */   public static List<Image> images = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int addImage(String imageName) {
/*  23 */     return addImage(imageName, Texture.TextureFilter.Linear);
/*     */   }
/*     */   
/*     */   public static final int addImage(String imageName, Texture.TextureFilter nTextureFilter) {
/*  27 */     return addImage(imageName, Pixmap.Format.RGBA8888, nTextureFilter);
/*     */   }
/*     */   
/*     */   public static final int addImage(String imageName, Pixmap.Format nFormat, Texture.TextureFilter nTextureFilter) {
/*  31 */     images.add(new Image(loadTexture(imageName, nFormat), nTextureFilter));
/*     */     
/*  33 */     return images.size() - 1;
/*     */   }
/*     */   
/*     */   public static final int addImage(String imageName, Pixmap.Format nFormat, Texture.TextureFilter nTextureFilter, Texture.TextureWrap nTextureWrap) {
/*  37 */     images.add(new Image(loadTexture(imageName, nFormat), nTextureFilter, nTextureWrap));
/*     */ 
/*     */     
/*  40 */     return images.size() - 1;
/*     */   }
/*     */   
/*     */   public static final Texture loadTexture(String sFile) {
/*  44 */     return loadTexture(sFile, Pixmap.Format.RGBA8888);
/*     */   }
/*     */   
/*     */   public static final Texture loadTexture_RGB888(String sFile) {
/*  48 */     return loadTexture(sFile, Pixmap.Format.RGB888);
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
/*     */   public static final Texture loadTexture(String sFile, Pixmap.Format nFormat) {
/*     */     // Byte code:
/*     */     //   0: invokestatic isDesktop : ()Z
/*     */     //   3: ifeq -> 346
/*     */     //   6: getstatic aoc/kingdoms/lukasz/jakowski/FileManager.IS_MAC : Z
/*     */     //   9: ifeq -> 120
/*     */     //   12: iconst_0
/*     */     //   13: istore_2
/*     */     //   14: iload_2
/*     */     //   15: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFoldersSize : I
/*     */     //   18: if_icmpge -> 117
/*     */     //   21: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   24: new java/lang/StringBuilder
/*     */     //   27: dup
/*     */     //   28: invokespecial <init> : ()V
/*     */     //   31: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFolders : Ljava/util/List;
/*     */     //   34: iload_2
/*     */     //   35: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   40: checkcast java/lang/String
/*     */     //   43: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   46: aload_0
/*     */     //   47: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   50: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   53: invokeinterface external : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   58: invokevirtual exists : ()Z
/*     */     //   61: ifeq -> 111
/*     */     //   64: new com/badlogic/gdx/graphics/Texture
/*     */     //   67: dup
/*     */     //   68: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   71: new java/lang/StringBuilder
/*     */     //   74: dup
/*     */     //   75: invokespecial <init> : ()V
/*     */     //   78: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFolders : Ljava/util/List;
/*     */     //   81: iload_2
/*     */     //   82: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   87: checkcast java/lang/String
/*     */     //   90: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   93: aload_0
/*     */     //   94: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   97: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   100: invokeinterface external : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   105: aload_1
/*     */     //   106: iconst_0
/*     */     //   107: invokespecial <init> : (Lcom/badlogic/gdx/files/FileHandle;Lcom/badlogic/gdx/graphics/Pixmap$Format;Z)V
/*     */     //   110: areturn
/*     */     //   111: iinc #2, 1
/*     */     //   114: goto -> 14
/*     */     //   117: goto -> 225
/*     */     //   120: iconst_0
/*     */     //   121: istore_2
/*     */     //   122: iload_2
/*     */     //   123: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFoldersSize : I
/*     */     //   126: if_icmpge -> 225
/*     */     //   129: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   132: new java/lang/StringBuilder
/*     */     //   135: dup
/*     */     //   136: invokespecial <init> : ()V
/*     */     //   139: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFolders : Ljava/util/List;
/*     */     //   142: iload_2
/*     */     //   143: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   148: checkcast java/lang/String
/*     */     //   151: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   154: aload_0
/*     */     //   155: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   158: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   161: invokeinterface internal : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   166: invokevirtual exists : ()Z
/*     */     //   169: ifeq -> 219
/*     */     //   172: new com/badlogic/gdx/graphics/Texture
/*     */     //   175: dup
/*     */     //   176: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   179: new java/lang/StringBuilder
/*     */     //   182: dup
/*     */     //   183: invokespecial <init> : ()V
/*     */     //   186: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFolders : Ljava/util/List;
/*     */     //   189: iload_2
/*     */     //   190: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   195: checkcast java/lang/String
/*     */     //   198: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   201: aload_0
/*     */     //   202: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   205: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   208: invokeinterface internal : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   213: aload_1
/*     */     //   214: iconst_0
/*     */     //   215: invokespecial <init> : (Lcom/badlogic/gdx/files/FileHandle;Lcom/badlogic/gdx/graphics/Pixmap$Format;Z)V
/*     */     //   218: areturn
/*     */     //   219: iinc #2, 1
/*     */     //   222: goto -> 122
/*     */     //   225: iconst_0
/*     */     //   226: istore_2
/*     */     //   227: iload_2
/*     */     //   228: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.itemsInstalledSize : I
/*     */     //   231: if_icmpge -> 346
/*     */     //   234: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   237: new java/lang/StringBuilder
/*     */     //   240: dup
/*     */     //   241: invokespecial <init> : ()V
/*     */     //   244: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.itemsInstalled : Ljava/util/List;
/*     */     //   247: iload_2
/*     */     //   248: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   253: checkcast com/codedisaster/steamworks/SteamUGC$ItemInstallInfo
/*     */     //   256: invokevirtual getFolder : ()Ljava/lang/String;
/*     */     //   259: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   262: ldc '/'
/*     */     //   264: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   267: aload_0
/*     */     //   268: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   271: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   274: invokeinterface absolute : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   279: invokevirtual exists : ()Z
/*     */     //   282: ifeq -> 340
/*     */     //   285: new com/badlogic/gdx/graphics/Texture
/*     */     //   288: dup
/*     */     //   289: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   292: new java/lang/StringBuilder
/*     */     //   295: dup
/*     */     //   296: invokespecial <init> : ()V
/*     */     //   299: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.itemsInstalled : Ljava/util/List;
/*     */     //   302: iload_2
/*     */     //   303: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   308: checkcast com/codedisaster/steamworks/SteamUGC$ItemInstallInfo
/*     */     //   311: invokevirtual getFolder : ()Ljava/lang/String;
/*     */     //   314: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   317: ldc '/'
/*     */     //   319: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   322: aload_0
/*     */     //   323: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   326: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   329: invokeinterface absolute : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   334: aload_1
/*     */     //   335: iconst_0
/*     */     //   336: invokespecial <init> : (Lcom/badlogic/gdx/files/FileHandle;Lcom/badlogic/gdx/graphics/Pixmap$Format;Z)V
/*     */     //   339: areturn
/*     */     //   340: iinc #2, 1
/*     */     //   343: goto -> 227
/*     */     //   346: goto -> 354
/*     */     //   349: astore_2
/*     */     //   350: aload_2
/*     */     //   351: invokestatic exceptionStack : (Ljava/lang/Throwable;)V
/*     */     //   354: getstatic aoc/kingdoms/lukasz/jakowski/FileManager.IS_MAC : Z
/*     */     //   357: ifeq -> 394
/*     */     //   360: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   363: aload_0
/*     */     //   364: invokeinterface external : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   369: invokevirtual exists : ()Z
/*     */     //   372: ifeq -> 394
/*     */     //   375: new com/badlogic/gdx/graphics/Texture
/*     */     //   378: dup
/*     */     //   379: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   382: aload_0
/*     */     //   383: invokeinterface external : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   388: aload_1
/*     */     //   389: iconst_0
/*     */     //   390: invokespecial <init> : (Lcom/badlogic/gdx/files/FileHandle;Lcom/badlogic/gdx/graphics/Pixmap$Format;Z)V
/*     */     //   393: areturn
/*     */     //   394: new com/badlogic/gdx/graphics/Texture
/*     */     //   397: dup
/*     */     //   398: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   401: aload_0
/*     */     //   402: invokeinterface internal : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   407: aload_1
/*     */     //   408: iconst_0
/*     */     //   409: invokespecial <init> : (Lcom/badlogic/gdx/files/FileHandle;Lcom/badlogic/gdx/graphics/Pixmap$Format;Z)V
/*     */     //   412: areturn
/*     */     //   413: astore_2
/*     */     //   414: aload_2
/*     */     //   415: invokestatic exceptionStack : (Ljava/lang/Throwable;)V
/*     */     //   418: new com/badlogic/gdx/graphics/Texture
/*     */     //   421: dup
/*     */     //   422: ldc 'gfx/imageNotFound.png'
/*     */     //   424: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   427: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #54	-> 0
/*     */     //   #55	-> 6
/*     */     //   #56	-> 12
/*     */     //   #57	-> 21
/*     */     //   #58	-> 64
/*     */     //   #56	-> 111
/*     */     //   #63	-> 120
/*     */     //   #64	-> 129
/*     */     //   #65	-> 172
/*     */     //   #63	-> 219
/*     */     //   #70	-> 225
/*     */     //   #71	-> 234
/*     */     //   #72	-> 285
/*     */     //   #70	-> 340
/*     */     //   #78	-> 346
/*     */     //   #76	-> 349
/*     */     //   #77	-> 350
/*     */     //   #80	-> 354
/*     */     //   #81	-> 375
/*     */     //   #84	-> 394
/*     */     //   #85	-> 413
/*     */     //   #86	-> 414
/*     */     //   #87	-> 418
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   14	103	2	i	I
/*     */     //   122	103	2	i	I
/*     */     //   227	119	2	i	I
/*     */     //   350	4	2	ex	Ljava/lang/Exception;
/*     */     //   414	14	2	ex	Lcom/badlogic/gdx/utils/GdxRuntimeException;
/*     */     //   0	428	0	sFile	Ljava/lang/String;
/*     */     //   0	428	1	nFormat	Lcom/badlogic/gdx/graphics/Pixmap$Format;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   0	110	349	java/lang/Exception
/*     */     //   0	110	413	com/badlogic/gdx/utils/GdxRuntimeException
/*     */     //   111	218	349	java/lang/Exception
/*     */     //   111	218	413	com/badlogic/gdx/utils/GdxRuntimeException
/*     */     //   219	339	349	java/lang/Exception
/*     */     //   219	339	413	com/badlogic/gdx/utils/GdxRuntimeException
/*     */     //   340	346	349	java/lang/Exception
/*     */     //   340	393	413	com/badlogic/gdx/utils/GdxRuntimeException
/*     */     //   394	412	413	com/badlogic/gdx/utils/GdxRuntimeException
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
/*     */   public static final Image loadImage(String imageName) {
/*  94 */     return loadImage(imageName, Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear);
/*     */   }
/*     */   
/*     */   public static final Image loadImage(String imageName, Pixmap.Format pixmapFormat) {
/*  98 */     return loadImage(imageName, pixmapFormat, Texture.TextureFilter.Linear);
/*     */   }
/*     */   
/*     */   public static final Image loadImage(String imageName, Texture.TextureFilter textureFilter) {
/* 102 */     return loadImage(imageName, Pixmap.Format.RGBA8888, textureFilter);
/*     */   }
/*     */   
/*     */   public static final Image loadImage(String imageName, Pixmap.Format pixmapFormat, Texture.TextureFilter textureFilter) {
/* 106 */     return new Image(loadTexture(imageName, pixmapFormat), textureFilter);
/*     */   }
/*     */   
/*     */   public static final Image loadImage(String imageName, Pixmap.Format nFormat, Texture.TextureFilter nTextureFilter, Texture.TextureWrap nTextureWrap) {
/* 110 */     return new Image(loadTexture(imageName, nFormat), nTextureFilter, nTextureWrap);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final ImageRegion loadImageRegion(String imageName, int regionHeight) {
/* 116 */     return loadImageRegion(imageName, Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, regionHeight);
/*     */   }
/*     */   
/*     */   public static final ImageRegion loadImageRegion(String imageName, Pixmap.Format pixmapFormat, Texture.TextureFilter textureFilter, int regionHeight) {
/* 120 */     return new ImageRegion(loadTexture(imageName, pixmapFormat), textureFilter, regionHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final ImageRegion loadImageRegion(String imageName, int regionWidth, int regionHeight) {
/* 126 */     return loadImageRegion(imageName, Pixmap.Format.RGBA8888, Texture.TextureFilter.Linear, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   public static final ImageRegion loadImageRegion(String imageName, Pixmap.Format pixmapFormat, int regionWidth, int regionHeight) {
/* 130 */     return loadImageRegion(imageName, pixmapFormat, Texture.TextureFilter.Linear, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   public static final ImageRegion loadImageRegion(String imageName, Texture.TextureFilter textureFilter, int regionWidth, int regionHeight) {
/* 134 */     return loadImageRegion(imageName, Pixmap.Format.RGBA8888, textureFilter, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   public static final ImageRegion loadImageRegion(String imageName, Pixmap.Format pixmapFormat, Texture.TextureFilter textureFilter, int regionWidth, int regionHeight) {
/* 138 */     return new ImageRegion(loadTexture(imageName, pixmapFormat), textureFilter, regionWidth, regionHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int buildPix() {
/* 144 */     Pixmap nPix = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
/* 145 */     nPix.drawPixel(0, 0, Color.WHITE.toIntBits());
/*     */     
/* 147 */     images.add(new Image(new Texture(nPix)));
/*     */     
/* 149 */     return images.size() - 1;
/*     */   }
/*     */   
/*     */   public static final Image buildPix_IMG() {
/* 153 */     Pixmap nPix = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
/* 154 */     nPix.drawPixel(0, 0, Color.WHITE.toIntBits());
/*     */     
/* 156 */     return new Image(new Texture(nPix));
/*     */   }
/*     */   
/*     */   public static final Image getImage(int ID) {
/* 160 */     return images.get(ID);
/*     */   }
/*     */   
/*     */   public static final int getImagesSize() {
/* 164 */     return images.size();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\textures\ImageManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */