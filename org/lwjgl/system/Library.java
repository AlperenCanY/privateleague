/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.lang.reflect.Method;
/*     */ import java.net.URISyntaxException;
/*     */ import java.net.URL;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.security.MessageDigest;
/*     */ import java.security.NoSuchAlgorithmException;
/*     */ import java.util.Arrays;
/*     */ import java.util.Enumeration;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.regex.Pattern;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.Version;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Library
/*     */ {
/*  32 */   public static final String JNI_LIBRARY_NAME = Configuration.LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl"));
/*     */   
/*     */   static final String JAVA_LIBRARY_PATH = "java.library.path";
/*     */   
/*  36 */   private static final Pattern PATH_SEPARATOR = Pattern.compile(File.pathSeparator);
/*     */   
/*  38 */   private static final Pattern NATIVES_JAR = Pattern.compile("/[\\w-]+?-natives-\\w+.jar!/");
/*     */   
/*     */   static {
/*  41 */     if (Checks.DEBUG) {
/*  42 */       APIUtil.apiLog("Version: " + Version.getVersion());
/*  43 */       APIUtil.apiLog("\t OS: " + System.getProperty("os.name") + " v" + System.getProperty("os.version"));
/*  44 */       APIUtil.apiLog("\tJRE: " + System.getProperty("java.version") + " " + System.getProperty("os.arch"));
/*  45 */       APIUtil.apiLog("\tJVM: " + 
/*  46 */           System.getProperty("java.vm.name") + " v" + System.getProperty("java.vm.version") + " by " + System.getProperty("java.vm.vendor"));
/*     */     } 
/*     */ 
/*     */     
/*  50 */     loadSystem("org.lwjgl", JNI_LIBRARY_NAME);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initialize() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadSystem(String module, String name) throws UnsatisfiedLinkError {
/*  62 */     loadSystem(System::load, System::loadLibrary, Library.class, module, name);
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
/*     */   public static void loadSystem(Consumer<String> load, Consumer<String> loadLibrary, Class<?> context, String module, String name) throws UnsatisfiedLinkError {
/*  86 */     APIUtil.apiLog("Loading JNI library: " + name);
/*  87 */     APIUtil.apiLog("\tModule: " + module);
/*     */ 
/*     */     
/*  90 */     if (Paths.get(name, new String[0]).isAbsolute()) {
/*  91 */       load.accept(name);
/*  92 */       APIUtil.apiLog("\tSuccess");
/*     */       
/*     */       return;
/*     */     } 
/*  96 */     String libName = Platform.get().mapLibraryName(name);
/*     */     
/*  98 */     boolean bundledWithLWJGL = name.contains("lwjgl");
/*     */ 
/*     */     
/* 101 */     URL libURL = findResource(context, module, libName, bundledWithLWJGL);
/* 102 */     if (libURL == null) {
/* 103 */       if (loadSystemFromLibraryPath(load, context, module, libName, bundledWithLWJGL)) {
/*     */         return;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 109 */       boolean debugLoader = ((Boolean)Configuration.DEBUG_LOADER.get(Boolean.valueOf(false))).booleanValue();
/*     */       try {
/* 111 */         String regular = getRegularFilePath(libURL);
/* 112 */         if (regular != null) {
/* 113 */           load.accept(regular);
/* 114 */           APIUtil.apiLog("\tLoaded from classpath: " + regular);
/*     */           
/*     */           return;
/*     */         } 
/* 118 */         if (debugLoader) {
/* 119 */           APIUtil.apiLog("\tUsing SharedLibraryLoader...");
/*     */         }
/*     */         
/* 122 */         try (FileChannel ignored = SharedLibraryLoader.load(name, libName, libURL)) {
/* 123 */           if (loadSystemFromLibraryPath(load, context, module, libName, bundledWithLWJGL)) {
/*     */             return;
/*     */           }
/*     */         } 
/* 127 */       } catch (Exception e) {
/* 128 */         if (debugLoader) {
/* 129 */           e.printStackTrace(APIUtil.DEBUG_STREAM);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 134 */     String javaLibraryPath = System.getProperty("java.library.path");
/*     */ 
/*     */     
/* 137 */     if (bundledWithLWJGL && javaLibraryPath != null && 
/* 138 */       loadSystem(load, context, module, getBundledPath(module, libName), false, "java.library.path", javaLibraryPath)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 145 */       loadLibrary.accept(name);
/*     */ 
/*     */ 
/*     */       
/* 149 */       Path libFile = (javaLibraryPath == null) ? null : findFile(javaLibraryPath, module, libName, bundledWithLWJGL);
/* 150 */       if (libFile != null) {
/* 151 */         APIUtil.apiLog(String.format("\tLoaded from %s: %s", new Object[] { "java.library.path", libFile }));
/* 152 */         checkHash(context, libFile);
/*     */       } else {
/* 154 */         APIUtil.apiLog("\tLoaded from a ClassLoader provided path.");
/*     */       } 
/*     */       return;
/* 157 */     } catch (Throwable t) {
/* 158 */       APIUtil.apiLog(String.format("\t%s not found in %s", new Object[] { libName, "java.library.path" }));
/*     */ 
/*     */       
/* 161 */       printError(true);
/* 162 */       throw new UnsatisfiedLinkError("Failed to locate library: " + libName);
/*     */     } 
/*     */   }
/*     */   private static boolean loadSystemFromLibraryPath(Consumer<String> load, Class<?> context, String module, String libName, boolean bundledWithLWJGL) {
/* 166 */     String paths = Configuration.LIBRARY_PATH.get();
/* 167 */     return (paths != null && loadSystem(load, context, module, libName, bundledWithLWJGL, Configuration.LIBRARY_PATH.getProperty(), paths));
/*     */   }
/*     */   
/*     */   private static boolean loadSystem(Consumer<String> load, Class<?> context, String module, String libName, boolean bundledWithLWJGL, String property, String paths) {
/* 171 */     Path libFile = findFile(paths, module, libName, bundledWithLWJGL);
/* 172 */     if (libFile == null) {
/* 173 */       APIUtil.apiLog(String.format("\t%s not found in %s=%s", new Object[] { libName, property, paths }));
/* 174 */       return false;
/*     */     } 
/*     */     
/* 177 */     load.accept(libFile.toAbsolutePath().toString());
/* 178 */     APIUtil.apiLog(String.format("\tLoaded from %s: %s", new Object[] { property, libFile }));
/* 179 */     checkHash(context, libFile);
/* 180 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static SharedLibrary loadNative(String module, String name) {
/* 185 */     return loadNative(Library.class, module, name);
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
/*     */   public static SharedLibrary loadNative(Class<?> context, String module, String name) {
/* 203 */     return loadNative(context, module, name, false);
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
/*     */   public static SharedLibrary loadNative(Class<?> context, String module, String name, boolean bundledWithLWJGL) {
/* 222 */     return loadNative(context, module, name, bundledWithLWJGL, true);
/*     */   }
/*     */ 
/*     */   
/*     */   private static SharedLibrary loadNative(Class<?> context, String module, String name, boolean bundledWithLWJGL, boolean printError) {
/* 227 */     APIUtil.apiLog("Loading library: " + name);
/* 228 */     APIUtil.apiLog("\tModule: " + module);
/*     */ 
/*     */     
/* 231 */     if (Paths.get(name, new String[0]).isAbsolute()) {
/* 232 */       SharedLibrary lib = APIUtil.apiCreateLibrary(name);
/* 233 */       APIUtil.apiLog("\tSuccess");
/* 234 */       return lib;
/*     */     } 
/*     */     
/* 237 */     String libName = Platform.get().mapLibraryName(name);
/*     */ 
/*     */ 
/*     */     
/* 241 */     URL libURL = findResource(context, module, libName, bundledWithLWJGL);
/* 242 */     if (libURL == null) {
/* 243 */       SharedLibrary lib = loadNativeFromLibraryPath(context, module, libName, bundledWithLWJGL);
/* 244 */       if (lib != null) {
/* 245 */         return lib;
/*     */       }
/*     */     } else {
/* 248 */       boolean debugLoader = ((Boolean)Configuration.DEBUG_LOADER.get(Boolean.valueOf(false))).booleanValue();
/*     */       try {
/* 250 */         String regular = getRegularFilePath(libURL);
/* 251 */         if (regular != null) {
/* 252 */           SharedLibrary lib = APIUtil.apiCreateLibrary(regular);
/* 253 */           APIUtil.apiLog("\tLoaded from classpath: " + regular);
/* 254 */           return lib;
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 259 */         if (debugLoader) {
/* 260 */           APIUtil.apiLog("\tUsing SharedLibraryLoader...");
/*     */         }
/*     */         
/* 263 */         try (FileChannel ignored = SharedLibraryLoader.load(name, libName, libURL)) {
/* 264 */           SharedLibrary lib = loadNativeFromLibraryPath(context, module, libName, bundledWithLWJGL);
/* 265 */           if (lib != null) {
/* 266 */             return lib;
/*     */           }
/*     */         } 
/* 269 */       } catch (Exception e) {
/* 270 */         if (debugLoader) {
/* 271 */           e.printStackTrace(APIUtil.DEBUG_STREAM);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 277 */     if (!bundledWithLWJGL) {
/* 278 */       SharedLibrary lib = loadNativeFromSystem(libName);
/* 279 */       if (lib != null) {
/* 280 */         return lib;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 286 */     if (((Boolean)Configuration.EMULATE_SYSTEM_LOADLIBRARY.get(Boolean.valueOf(false))).booleanValue()) {
/*     */       
/*     */       try {
/* 289 */         Method findLibrary = ClassLoader.class.getDeclaredMethod("findLibrary", new Class[] { String.class });
/* 290 */         findLibrary.setAccessible(true);
/*     */         
/* 292 */         String libPath = (String)findLibrary.invoke(context.getClassLoader(), new Object[] { name });
/* 293 */         if (libPath != null) {
/* 294 */           SharedLibrary lib = APIUtil.apiCreateLibrary(libPath);
/* 295 */           APIUtil.apiLog(String.format("\tLoaded from ClassLoader provided path: %s", new Object[] { libPath }));
/* 296 */           return lib;
/*     */         } 
/* 298 */       } catch (Exception exception) {}
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 304 */     String paths = System.getProperty("java.library.path");
/* 305 */     if (paths != null) {
/* 306 */       SharedLibrary lib = loadNative(context, module, libName, bundledWithLWJGL, "java.library.path", paths);
/* 307 */       if (lib != null) {
/* 308 */         return lib;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 314 */     if (bundledWithLWJGL) {
/* 315 */       SharedLibrary lib = loadNativeFromSystem(libName);
/* 316 */       if (lib != null) {
/* 317 */         return lib;
/*     */       }
/*     */     } 
/*     */     
/* 321 */     if (printError) {
/* 322 */       printError(bundledWithLWJGL);
/*     */     }
/* 324 */     throw new UnsatisfiedLinkError("Failed to locate library: " + libName);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static SharedLibrary loadNativeFromSystem(String libName) {
/*     */     SharedLibrary lib;
/*     */     try {
/* 331 */       lib = APIUtil.apiCreateLibrary(libName);
/* 332 */       String path = lib.getPath();
/* 333 */       APIUtil.apiLog((path == null) ? "\tLoaded from system paths" : ("\tLoaded from system paths: " + path));
/*     */     
/*     */     }
/* 336 */     catch (UnsatisfiedLinkError e) {
/* 337 */       lib = null;
/* 338 */       APIUtil.apiLog(String.format("\t%s not found in system paths", new Object[] { libName }));
/*     */     } 
/* 340 */     return lib;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static SharedLibrary loadNativeFromLibraryPath(Class<?> context, String module, String libName, boolean bundledWithLWJGL) {
/* 345 */     String paths = Configuration.LIBRARY_PATH.get();
/* 346 */     if (paths == null) {
/* 347 */       return null;
/*     */     }
/* 349 */     return loadNative(context, module, libName, bundledWithLWJGL, Configuration.LIBRARY_PATH.getProperty(), paths);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static SharedLibrary loadNative(Class<?> context, String module, String libName, boolean bundledWithLWJGL, String property, String paths) {
/* 354 */     Path libFile = findFile(paths, module, libName, bundledWithLWJGL);
/* 355 */     if (libFile == null) {
/* 356 */       APIUtil.apiLog(String.format("\t%s not found in %s=%s", new Object[] { libName, property, paths }));
/* 357 */       return null;
/*     */     } 
/*     */     
/* 360 */     SharedLibrary lib = APIUtil.apiCreateLibrary(libFile.toAbsolutePath().toString());
/* 361 */     APIUtil.apiLog(String.format("\tLoaded from %s: %s", new Object[] { property, libFile }));
/* 362 */     checkHash(context, libFile);
/* 363 */     return lib;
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
/*     */   public static SharedLibrary loadNative(Class<?> context, String module, @Nullable Configuration<String> name, String... defaultNames) {
/* 378 */     return loadNative(context, module, name, (Supplier<SharedLibrary>)null, defaultNames);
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
/*     */   public static SharedLibrary loadNative(Class<?> context, String module, @Nullable Configuration<String> name, @Nullable Supplier<SharedLibrary> fallback, String... defaultNames) {
/* 395 */     if (defaultNames.length == 0) {
/* 396 */       throw new IllegalArgumentException("No default names specified.");
/*     */     }
/*     */     
/* 399 */     if (name != null) {
/* 400 */       String libraryName = name.get();
/* 401 */       if (libraryName != null) {
/* 402 */         return loadNative(context, module, libraryName);
/*     */       }
/*     */     } 
/*     */     
/* 406 */     if (fallback == null && defaultNames.length <= 1) {
/* 407 */       return loadNative(context, module, defaultNames[0]);
/*     */     }
/*     */     
/*     */     try {
/* 411 */       return loadNative(context, module, defaultNames[0], false, false);
/* 412 */     } catch (Throwable t) {
/* 413 */       for (int i = 1; i < defaultNames.length; i++) {
/*     */         try {
/* 415 */           return loadNative(context, module, defaultNames[i], false, (fallback == null && i == defaultNames.length - 1));
/* 416 */         } catch (Throwable throwable) {}
/*     */       } 
/*     */       
/* 419 */       if (fallback != null) {
/* 420 */         return fallback.get();
/*     */       }
/* 422 */       throw t;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String getBundledPath(String module, String resource) {
/* 427 */     return Platform.mapLibraryPathBundled(module.replace('.', '/') + "/" + resource);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   static URL findResource(Class<?> context, String module, String resource, boolean bundledWithLWJGL) {
/* 432 */     URL url = null;
/* 433 */     if (bundledWithLWJGL) {
/* 434 */       String bundledResource = getBundledPath(module, resource);
/* 435 */       if (!bundledResource.equals(resource)) {
/* 436 */         url = context.getClassLoader().getResource(bundledResource);
/*     */       }
/*     */     } 
/* 439 */     return (url == null) ? context.getClassLoader().getResource(resource) : url;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   static String getRegularFilePath(URL url) {
/* 444 */     if (url.getProtocol().equals("file")) {
/*     */       try {
/* 446 */         Path path = Paths.get(url.toURI());
/* 447 */         if (path.isAbsolute() && Files.isReadable(path)) {
/* 448 */           return path.toString();
/*     */         }
/* 450 */       } catch (URISyntaxException uRISyntaxException) {}
/*     */     }
/*     */     
/* 453 */     return null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   static Path findFile(String path, String module, String file, boolean bundledWithLWJGL) {
/* 458 */     if (bundledWithLWJGL) {
/* 459 */       String bundledFile = getBundledPath(module, file);
/* 460 */       if (!bundledFile.equals(file)) {
/* 461 */         Path p = findFile(path, bundledFile);
/* 462 */         if (p != null) {
/* 463 */           return p;
/*     */         }
/*     */       } 
/*     */     } 
/* 467 */     return findFile(path, file);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Path findFile(String path, String file) {
/* 472 */     for (String directory : PATH_SEPARATOR.split(path)) {
/* 473 */       Path p = Paths.get(directory, new String[] { file });
/* 474 */       if (Files.isReadable(p)) {
/* 475 */         return p;
/*     */       }
/*     */     } 
/* 478 */     return null;
/*     */   }
/*     */   
/*     */   private static void printError(boolean bundledWithLWJGL) {
/* 482 */     printError("[LWJGL] Failed to load a library. Possible solutions:\n" + (bundledWithLWJGL ? "\ta) Add the directory that contains the shared library to -Djava.library.path or -Dorg.lwjgl.librarypath.\n\tb) Add the JAR that contains the shared library to the classpath." : "\ta) Install the library or the driver that provides the library.\n\tb) Ensure that the library is accessible from the system library paths."));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void printError(String message) {
/* 493 */     APIUtil.DEBUG_STREAM.println(message);
/* 494 */     if (!Checks.DEBUG) {
/* 495 */       APIUtil.DEBUG_STREAM.println("[LWJGL] Enable debug mode with -Dorg.lwjgl.util.Debug=true for better diagnostics.");
/* 496 */       if (!((Boolean)Configuration.DEBUG_LOADER.get(Boolean.valueOf(false))).booleanValue()) {
/* 497 */         APIUtil.DEBUG_STREAM.println("[LWJGL] Enable the SharedLibraryLoader debug mode with -Dorg.lwjgl.util.DebugLoader=true for better diagnostics.");
/*     */       }
/*     */     } 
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
/*     */   private static void checkHash(Class<?> context, Path libFile) {
/* 511 */     if (!Checks.CHECKS) {
/*     */       return;
/*     */     }
/*     */     
/*     */     try {
/* 516 */       URL classesURL = null;
/* 517 */       URL nativesURL = null;
/*     */       
/* 519 */       Enumeration<URL> resources = context.getClassLoader().getResources(libFile.getFileName() + ".sha1");
/* 520 */       while (resources.hasMoreElements()) {
/* 521 */         URL url = resources.nextElement();
/* 522 */         if (NATIVES_JAR.matcher(url.toExternalForm()).find()) {
/* 523 */           nativesURL = url; continue;
/*     */         } 
/* 525 */         classesURL = url;
/*     */       } 
/*     */       
/* 528 */       if (classesURL == null) {
/*     */         return;
/*     */       }
/*     */       
/* 532 */       byte[] expected = getSHA1(classesURL);
/*     */ 
/*     */       
/* 535 */       byte[] actual = (Checks.DEBUG || nativesURL == null) ? getSHA1(libFile) : getSHA1(nativesURL);
/*     */       
/* 537 */       if (!Arrays.equals(expected, actual)) {
/* 538 */         APIUtil.DEBUG_STREAM.println("[LWJGL] [ERROR] Incompatible Java and native library versions detected.\nPossible reasons:\n\ta) -Djava.library.path is set to a folder containing shared libraries of an older LWJGL version.\n\tb) The classpath contains jar files of an older LWJGL version.\nPossible solutions:\n\ta) Make sure to not set -Djava.library.path (it is not needed for developing with LWJGL 3) or make\n\t   sure the folder it points to contains the shared libraries of the correct LWJGL version.\n\tb) Check the classpath and make sure to only have jar files of the same LWJGL version in it.");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 548 */     catch (Throwable t) {
/* 549 */       if (Checks.DEBUG) {
/* 550 */         APIUtil.apiLog("Failed to verify native library.");
/* 551 */         t.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static byte[] getSHA1(URL hashURL) throws IOException {
/* 557 */     byte[] hash = new byte[20];
/* 558 */     try (InputStream sha1 = hashURL.openStream()) {
/* 559 */       for (int i = 0; i < 20; i++) {
/* 560 */         hash[i] = (byte)(Character.digit(sha1.read(), 16) << 4 | Character.digit(sha1.read(), 16));
/*     */       }
/*     */     } 
/* 563 */     return hash;
/*     */   }
/*     */   
/*     */   private static byte[] getSHA1(Path libFile) throws NoSuchAlgorithmException, IOException {
/* 567 */     MessageDigest digest = MessageDigest.getInstance("SHA-1");
/* 568 */     try (InputStream input = Files.newInputStream(libFile, new java.nio.file.OpenOption[0])) {
/* 569 */       byte[] buffer = new byte[8192]; int n;
/* 570 */       while ((n = input.read(buffer)) != -1) {
/* 571 */         digest.update(buffer, 0, n);
/*     */       }
/*     */     } 
/* 574 */     return digest.digest();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Library.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */