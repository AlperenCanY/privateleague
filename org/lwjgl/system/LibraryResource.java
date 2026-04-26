/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.net.URL;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.function.Supplier;
/*     */ import javax.annotation.Nullable;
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
/*     */ public final class LibraryResource
/*     */ {
/*     */   static {
/*  25 */     Library.initialize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Path load(String module, String name) {
/*  32 */     return load(LibraryResource.class, module, name);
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
/*     */   public static Path load(Class<?> context, String module, String name) {
/*  48 */     return load(context, module, name, false, true);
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
/*     */   public static Path load(Class<?> context, String module, String name, boolean bundledWithLWJGL) {
/*  66 */     return load(context, module, name, bundledWithLWJGL, true);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Path load(Class<?> context, String module, String name, boolean bundledWithLWJGL, boolean printError) {
/*  71 */     APIUtil.apiLog("Loading library resource: " + name);
/*  72 */     APIUtil.apiLog("\tModule: " + module);
/*     */ 
/*     */     
/*  75 */     Path path = Paths.get(name, new String[0]);
/*  76 */     if (path.isAbsolute()) {
/*  77 */       if (!Files.exists(path, new java.nio.file.LinkOption[0])) {
/*  78 */         if (printError) {
/*  79 */           printError();
/*     */         }
/*  81 */         throw new IllegalStateException("Failed to locate library resource: " + name);
/*     */       } 
/*  83 */       APIUtil.apiLog("\tSuccess");
/*  84 */       return path;
/*     */     } 
/*     */ 
/*     */     
/*  88 */     URL resourceURL = Library.findResource(context, module, name, bundledWithLWJGL);
/*  89 */     if (resourceURL == null) {
/*  90 */       path = loadFromLibraryPath(module, name, bundledWithLWJGL);
/*  91 */       if (path != null) {
/*  92 */         return path;
/*     */       }
/*     */     } else {
/*  95 */       boolean debugLoader = ((Boolean)Configuration.DEBUG_LOADER.get(Boolean.valueOf(false))).booleanValue();
/*     */       try {
/*  97 */         String regular = Library.getRegularFilePath(resourceURL);
/*  98 */         if (regular != null) {
/*  99 */           APIUtil.apiLog("\tLoaded from classpath: " + regular);
/* 100 */           return Paths.get(regular, new String[0]);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 105 */         if (debugLoader) {
/* 106 */           APIUtil.apiLog("\tUsing SharedLibraryLoader...");
/*     */         }
/*     */         
/* 109 */         try (FileChannel ignored = SharedLibraryLoader.load(name, name, resourceURL)) {
/* 110 */           path = loadFromLibraryPath(module, name, bundledWithLWJGL);
/* 111 */           if (path != null) {
/* 112 */             return path;
/*     */           }
/*     */         } 
/* 115 */       } catch (Exception e) {
/* 116 */         if (debugLoader) {
/* 117 */           e.printStackTrace(APIUtil.DEBUG_STREAM);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 123 */     String paths = System.getProperty("java.library.path");
/* 124 */     if (paths != null) {
/* 125 */       path = load(module, name, bundledWithLWJGL, "java.library.path", paths);
/* 126 */       if (path != null) {
/* 127 */         return path;
/*     */       }
/*     */     } 
/*     */     
/* 131 */     if (printError) {
/* 132 */       printError();
/*     */     }
/* 134 */     throw new IllegalStateException("Failed to locate library resource: " + name);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Path loadFromLibraryPath(String module, String libName, boolean bundledWithLWJGL) {
/* 139 */     String paths = Configuration.LIBRARY_PATH.get();
/* 140 */     if (paths == null) {
/* 141 */       return null;
/*     */     }
/* 143 */     return load(module, libName, bundledWithLWJGL, Configuration.LIBRARY_PATH.getProperty(), paths);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Path load(String module, String name, boolean bundledWithLWJGL, String property, String paths) {
/* 148 */     Path resource = Library.findFile(paths, module, name, bundledWithLWJGL);
/* 149 */     if (resource == null) {
/* 150 */       APIUtil.apiLog(String.format("\t%s not found in %s=%s", new Object[] { name, property, paths }));
/* 151 */       return null;
/*     */     } 
/*     */     
/* 154 */     APIUtil.apiLog(String.format("\tLoaded from %s: %s", new Object[] { property, resource }));
/* 155 */     return resource;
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
/*     */   public static Path load(Class<?> context, String module, Configuration<String> name, String... defaultNames) {
/* 170 */     return load(context, module, name, (Supplier<Path>)null, defaultNames);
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
/*     */   public static Path load(Class<?> context, String module, Configuration<String> name, @Nullable Supplier<Path> fallback, String... defaultNames) {
/* 187 */     if (defaultNames.length == 0) {
/* 188 */       throw new IllegalArgumentException("No default names specified.");
/*     */     }
/*     */     
/* 191 */     String resourceName = name.get();
/* 192 */     if (resourceName != null) {
/* 193 */       return load(context, module, resourceName);
/*     */     }
/*     */     
/* 196 */     if (fallback == null && defaultNames.length <= 1) {
/* 197 */       return load(context, module, defaultNames[0]);
/*     */     }
/*     */     
/*     */     try {
/* 201 */       return load(context, module, defaultNames[0], false, false);
/* 202 */     } catch (Throwable t) {
/* 203 */       for (int i = 1; i < defaultNames.length; i++) {
/*     */         try {
/* 205 */           return load(context, module, defaultNames[i], false, (fallback == null && i == defaultNames.length - 1));
/* 206 */         } catch (Throwable throwable) {}
/*     */       } 
/*     */       
/* 209 */       if (fallback != null) {
/* 210 */         return fallback.get();
/*     */       }
/* 212 */       throw t;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void printError() {
/* 217 */     Library.printError("[LWJGL] Failed to load a library resource. Possible solutions:\n\ta) Add the directory that contains the resource to -Djava.library.path or -Dorg.lwjgl.librarypath.\n\tb) Add the JAR that contains the resource to the classpath.");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\LibraryResource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */