/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.HashSet;
/*     */ import java.util.UUID;
/*     */ import java.util.zip.CRC32;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipFile;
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
/*     */ public class SharedLibraryLoader
/*     */ {
/*  39 */   public static boolean isWindows = System.getProperty("os.name").contains("Windows");
/*  40 */   public static boolean isLinux = System.getProperty("os.name").contains("Linux");
/*  41 */   public static boolean isMac = System.getProperty("os.name").contains("Mac");
/*     */   public static boolean isIos = false;
/*     */   public static boolean isAndroid = false;
/*  44 */   public static boolean isARM = (System.getProperty("os.arch").startsWith("arm") || System.getProperty("os.arch").startsWith("aarch64"));
/*  45 */   public static boolean is64Bit = (System.getProperty("os.arch").contains("64") || System.getProperty("os.arch").startsWith("armv8"));
/*     */   
/*     */   static {
/*  48 */     String vm = System.getProperty("java.runtime.name");
/*  49 */     if (vm != null && vm.contains("Android Runtime")) {
/*  50 */       isAndroid = true;
/*  51 */       isWindows = false;
/*  52 */       isLinux = false;
/*  53 */       isMac = false;
/*  54 */       is64Bit = false;
/*     */     } 
/*  56 */     if (!isAndroid && !isWindows && !isLinux && !isMac) {
/*  57 */       isIos = true;
/*  58 */       isAndroid = false;
/*  59 */       isWindows = false;
/*  60 */       isLinux = false;
/*  61 */       isMac = false;
/*  62 */       is64Bit = false;
/*     */     } 
/*     */   }
/*     */   
/*  66 */   private static final HashSet<String> loadedLibraries = new HashSet<>();
/*     */   
/*     */   private String nativesJar;
/*     */ 
/*     */   
/*     */   public SharedLibraryLoader() {}
/*     */   
/*     */   static String randomUUID() {
/*  74 */     return (new UUID(MathUtils.random.nextLong(), MathUtils.random.nextLong())).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SharedLibraryLoader(String nativesJar) {
/*  80 */     this.nativesJar = nativesJar;
/*     */   }
/*     */ 
/*     */   
/*     */   public String crc(InputStream input) {
/*  85 */     if (input == null) throw new IllegalArgumentException("input cannot be null."); 
/*  86 */     CRC32 crc = new CRC32();
/*  87 */     byte[] buffer = new byte[4096];
/*     */     
/*     */     try { while (true) {
/*  90 */         int length = input.read(buffer);
/*  91 */         if (length == -1)
/*  92 */           break;  crc.update(buffer, 0, length);
/*     */       }  }
/*  94 */     catch (Exception exception) {  }
/*     */     finally
/*  96 */     { StreamUtils.closeQuietly(input); }
/*     */     
/*  98 */     return Long.toString(crc.getValue(), 16);
/*     */   }
/*     */ 
/*     */   
/*     */   public String mapLibraryName(String libraryName) {
/* 103 */     if (isWindows) return libraryName + (is64Bit ? "64.dll" : ".dll"); 
/* 104 */     if (isLinux) return "lib" + libraryName + (isARM ? "arm" : "") + (is64Bit ? "64.so" : ".so"); 
/* 105 */     if (isMac) return "lib" + libraryName + (is64Bit ? "64.dylib" : ".dylib"); 
/* 106 */     return libraryName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(String libraryName) {
/* 113 */     if (isIos)
/*     */       return; 
/* 115 */     synchronized (SharedLibraryLoader.class) {
/* 116 */       if (isLoaded(libraryName))
/* 117 */         return;  String platformName = mapLibraryName(libraryName);
/*     */       try {
/* 119 */         if (isAndroid) {
/* 120 */           System.loadLibrary(platformName);
/*     */         } else {
/* 122 */           loadFile(platformName);
/* 123 */         }  setLoaded(libraryName);
/* 124 */       } catch (Throwable ex) {
/* 125 */         throw new GdxRuntimeException("Couldn't load shared library '" + platformName + "' for target: " + 
/* 126 */             System.getProperty("os.name") + (is64Bit ? ", 64-bit" : ", 32-bit"), ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private InputStream readFile(String path) {
/* 132 */     if (this.nativesJar == null) {
/* 133 */       InputStream input = SharedLibraryLoader.class.getResourceAsStream("/" + path);
/* 134 */       if (input == null) throw new GdxRuntimeException("Unable to read file for extraction: " + path); 
/* 135 */       return input;
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 140 */       ZipFile file = new ZipFile(this.nativesJar);
/* 141 */       ZipEntry entry = file.getEntry(path);
/* 142 */       if (entry == null) throw new GdxRuntimeException("Couldn't find '" + path + "' in JAR: " + this.nativesJar); 
/* 143 */       return file.getInputStream(entry);
/* 144 */     } catch (IOException ex) {
/* 145 */       throw new GdxRuntimeException("Error reading '" + path + "' in JAR: " + this.nativesJar, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public File extractFile(String sourcePath, String dirName) throws IOException {
/*     */     try {
/* 156 */       String sourceCrc = crc(readFile(sourcePath));
/* 157 */       if (dirName == null) dirName = sourceCrc;
/*     */       
/* 159 */       File extractedFile = getExtractedFile(dirName, (new File(sourcePath)).getName());
/* 160 */       if (extractedFile == null) {
/* 161 */         extractedFile = getExtractedFile(randomUUID().toString(), (new File(sourcePath)).getName());
/* 162 */         if (extractedFile == null) throw new GdxRuntimeException("Unable to find writable path to extract file. Is the user home directory writable?");
/*     */       
/*     */       } 
/* 165 */       return extractFile(sourcePath, sourceCrc, extractedFile);
/* 166 */     } catch (RuntimeException ex) {
/*     */       
/* 168 */       File file = new File(System.getProperty("java.library.path"), sourcePath);
/* 169 */       if (file.exists()) return file; 
/* 170 */       throw ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void extractFileTo(String sourcePath, File dir) throws IOException {
/* 179 */     extractFile(sourcePath, crc(readFile(sourcePath)), new File(dir, (new File(sourcePath)).getName()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   private File getExtractedFile(String dirName, String fileName) {
/* 187 */     File idealFile = new File(System.getProperty("java.io.tmpdir") + "/libgdx" + System.getProperty("user.name") + "/" + dirName, fileName);
/* 188 */     if (canWrite(idealFile)) return idealFile;
/*     */ 
/*     */     
/*     */     try {
/* 192 */       File file1 = File.createTempFile(dirName, null);
/* 193 */       if (file1.delete()) {
/* 194 */         file1 = new File(file1, fileName);
/* 195 */         if (canWrite(file1)) return file1; 
/*     */       } 
/* 197 */     } catch (IOException iOException) {}
/*     */ 
/*     */ 
/*     */     
/* 201 */     File file = new File(System.getProperty("user.home") + "/.libgdx/" + dirName, fileName);
/* 202 */     if (canWrite(file)) return file;
/*     */ 
/*     */     
/* 205 */     file = new File(".temp/" + dirName, fileName);
/* 206 */     if (canWrite(file)) return file;
/*     */ 
/*     */     
/* 209 */     if (System.getenv("APP_SANDBOX_CONTAINER_ID") != null) return idealFile;
/*     */     
/* 211 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canWrite(File file) {
/* 216 */     File testFile, parent = file.getParentFile();
/*     */     
/* 218 */     if (file.exists()) {
/* 219 */       if (!file.canWrite() || !canExecute(file)) return false;
/*     */       
/* 221 */       testFile = new File(parent, randomUUID());
/*     */     } else {
/* 223 */       parent.mkdirs();
/* 224 */       if (!parent.isDirectory()) return false; 
/* 225 */       testFile = file;
/*     */     } 
/*     */     try {
/* 228 */       (new FileOutputStream(testFile)).close();
/* 229 */       if (!canExecute(testFile)) return false; 
/* 230 */       return true;
/* 231 */     } catch (Throwable ex) {
/* 232 */       return false;
/*     */     } finally {
/* 234 */       testFile.delete();
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean canExecute(File file) {
/*     */     try {
/* 240 */       Method canExecute = File.class.getMethod("canExecute", new Class[0]);
/* 241 */       if (((Boolean)canExecute.invoke(file, new Object[0])).booleanValue()) return true;
/*     */       
/* 243 */       Method setExecutable = File.class.getMethod("setExecutable", new Class[] { boolean.class, boolean.class });
/* 244 */       setExecutable.invoke(file, new Object[] { Boolean.valueOf(true), Boolean.valueOf(false) });
/*     */       
/* 246 */       return ((Boolean)canExecute.invoke(file, new Object[0])).booleanValue();
/* 247 */     } catch (Exception exception) {
/*     */       
/* 249 */       return false;
/*     */     } 
/*     */   }
/*     */   private File extractFile(String sourcePath, String sourceCrc, File extractedFile) throws IOException {
/* 253 */     String extractedCrc = null;
/* 254 */     if (extractedFile.exists()) {
/*     */       try {
/* 256 */         extractedCrc = crc(new FileInputStream(extractedFile));
/* 257 */       } catch (FileNotFoundException fileNotFoundException) {}
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 262 */     if (extractedCrc == null || !extractedCrc.equals(sourceCrc)) {
/* 263 */       InputStream input = null;
/* 264 */       FileOutputStream output = null;
/*     */       try {
/* 266 */         input = readFile(sourcePath);
/* 267 */         extractedFile.getParentFile().mkdirs();
/* 268 */         output = new FileOutputStream(extractedFile);
/* 269 */         byte[] buffer = new byte[4096];
/*     */         while (true) {
/* 271 */           int length = input.read(buffer);
/* 272 */           if (length == -1)
/* 273 */             break;  output.write(buffer, 0, length);
/*     */         } 
/* 275 */       } catch (IOException ex) {
/* 276 */         throw new GdxRuntimeException("Error extracting file: " + sourcePath + "\nTo: " + extractedFile.getAbsolutePath(), ex);
/*     */       } finally {
/*     */         
/* 279 */         StreamUtils.closeQuietly(input);
/* 280 */         StreamUtils.closeQuietly(output);
/*     */       } 
/*     */     } 
/*     */     
/* 284 */     return extractedFile;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadFile(String sourcePath) {
/* 290 */     String sourceCrc = crc(readFile(sourcePath));
/*     */     
/* 292 */     String fileName = (new File(sourcePath)).getName();
/*     */ 
/*     */     
/* 295 */     File file = new File(System.getProperty("java.io.tmpdir") + "/libgdx" + System.getProperty("user.name") + "/" + sourceCrc, fileName);
/*     */     
/* 297 */     Throwable ex = loadFile(sourcePath, sourceCrc, file);
/* 298 */     if (ex == null) {
/*     */       return;
/*     */     }
/*     */     
/* 302 */     try { file = File.createTempFile(sourceCrc, null);
/* 303 */       if (file.delete() && loadFile(sourcePath, sourceCrc, file) == null)
/* 304 */         return;  } catch (Throwable throwable) {}
/*     */ 
/*     */ 
/*     */     
/* 308 */     file = new File(System.getProperty("user.home") + "/.libgdx/" + sourceCrc, fileName);
/* 309 */     if (loadFile(sourcePath, sourceCrc, file) == null) {
/*     */       return;
/*     */     }
/* 312 */     file = new File(".temp/" + sourceCrc, fileName);
/* 313 */     if (loadFile(sourcePath, sourceCrc, file) == null) {
/*     */       return;
/*     */     }
/* 316 */     file = new File(System.getProperty("java.library.path"), sourcePath);
/* 317 */     if (file.exists()) {
/* 318 */       System.load(file.getAbsolutePath());
/*     */       
/*     */       return;
/*     */     } 
/* 322 */     throw new GdxRuntimeException(ex);
/*     */   }
/*     */   
/*     */   @Null
/*     */   private Throwable loadFile(String sourcePath, String sourceCrc, File extractedFile) {
/*     */     try {
/* 328 */       System.load(extractFile(sourcePath, sourceCrc, extractedFile).getAbsolutePath());
/* 329 */       return null;
/* 330 */     } catch (Throwable ex) {
/* 331 */       return ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static synchronized void setLoaded(String libraryName) {
/* 337 */     loadedLibraries.add(libraryName);
/*     */   }
/*     */   
/*     */   public static synchronized boolean isLoaded(String libraryName) {
/* 341 */     return loadedLibraries.contains(libraryName);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\SharedLibraryLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */