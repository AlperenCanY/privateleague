/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.file.CopyOption;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.StandardCopyOption;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.concurrent.locks.Lock;
/*     */ import java.util.concurrent.locks.ReentrantLock;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.zip.CRC32;
/*     */ import javax.annotation.Nullable;
/*     */ import javax.annotation.concurrent.GuardedBy;
/*     */ import org.lwjgl.Version;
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
/*     */ final class SharedLibraryLoader
/*     */ {
/*  35 */   private static final Lock EXTRACT_PATH_LOCK = new ReentrantLock();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @GuardedBy("EXTRACT_PATH_LOCK")
/*     */   private static Path extractPath;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static FileChannel load(String name, String filename, URL resource) {
/*     */     try {
/*     */       Path extractedFile;
/*  57 */       EXTRACT_PATH_LOCK.lock();
/*     */       try {
/*  59 */         if (extractPath != null) {
/*     */           
/*  61 */           extractedFile = extractPath.resolve(filename);
/*     */         } else {
/*  63 */           extractedFile = getExtractPath(filename, resource);
/*     */           
/*  65 */           if (Platform.get() != Platform.WINDOWS || workaroundJDK8195129(extractedFile)) {
/*  66 */             initExtractPath(extractPath = extractedFile.getParent());
/*     */           }
/*     */         } 
/*     */       } finally {
/*  70 */         EXTRACT_PATH_LOCK.unlock();
/*     */       } 
/*     */       
/*  73 */       return extract(extractedFile, resource);
/*  74 */     } catch (Exception e) {
/*  75 */       Path extractedFile; throw new RuntimeException("\tFailed to extract " + name + " library", extractedFile);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void initExtractPath(Path extractPath) {
/*  80 */     String newLibPath = extractPath.toAbsolutePath().toString();
/*     */ 
/*     */     
/*  83 */     String libPath = Configuration.LIBRARY_PATH.get();
/*  84 */     if (libPath != null && !libPath.isEmpty()) {
/*  85 */       newLibPath = newLibPath + File.pathSeparator + libPath;
/*     */     }
/*     */     
/*  88 */     System.setProperty(Configuration.LIBRARY_PATH.getProperty(), newLibPath);
/*  89 */     Configuration.LIBRARY_PATH.set(newLibPath);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Path getExtractPath(String filename, URL resource) {
/* 100 */     String override = Configuration.SHARED_LIBRARY_EXTRACT_PATH.get();
/* 101 */     if (override != null) {
/* 102 */       return Paths.get(override, new String[] { filename });
/*     */     }
/*     */     
/* 105 */     String version = Version.getVersion().replace(' ', '-');
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     Path tempDirectory = Paths.get(Configuration.SHARED_LIBRARY_EXTRACT_DIRECTORY.get("lwjgl" + System.getProperty("user.name")), new String[] { version, filename });
/* 112 */     Path root, file = (root = Paths.get(System.getProperty("java.io.tmpdir"), new String[0])).resolve(tempDirectory);
/* 113 */     if (canWrite(root, file, resource)) {
/* 114 */       return file;
/*     */     }
/*     */ 
/*     */     
/* 118 */     tempDirectory = Paths.get(Configuration.SHARED_LIBRARY_EXTRACT_DIRECTORY.get("lwjgl"), new String[] { version, filename });
/* 119 */     file = (root = Paths.get(System.getProperty("user.home"), new String[0])).resolve(tempDirectory);
/* 120 */     if (canWrite(root, file, resource)) {
/* 121 */       return file;
/*     */     }
/*     */ 
/*     */     
/* 125 */     file = (root = Paths.get("", new String[0]).toAbsolutePath()).resolve(tempDirectory);
/* 126 */     if (canWrite(root, file, resource)) {
/* 127 */       return file;
/*     */     }
/*     */     
/* 130 */     if (Platform.get() == Platform.WINDOWS) {
/*     */       
/* 132 */       String env = System.getenv("SystemRoot");
/* 133 */       if (env != null) {
/* 134 */         file = (root = Paths.get(env, new String[] { "Temp" })).resolve(tempDirectory);
/* 135 */         if (canWrite(root, file, resource)) {
/* 136 */           return file;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 141 */       env = System.getenv("SystemDrive");
/* 142 */       if (env != null) {
/* 143 */         file = (root = Paths.get(env + "/", new String[0])).resolve(Paths.get("Temp", new String[0]).resolve(tempDirectory));
/* 144 */         if (canWrite(root, file, resource)) {
/* 145 */           return file;
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 152 */       file = Files.createTempDirectory("lwjgl", (FileAttribute<?>[])new FileAttribute[0]);
/* 153 */       root = file.getParent();
/* 154 */       file = file.resolve(filename);
/* 155 */       if (canWrite(root, file, resource)) {
/* 156 */         return file;
/*     */       }
/* 158 */     } catch (IOException iOException) {}
/*     */ 
/*     */     
/* 161 */     throw new RuntimeException("Failed to find an appropriate directory to extract the native library");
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
/*     */   private static FileChannel extract(Path file, URL resource) throws IOException {
/* 175 */     if (Files.exists(file, new java.nio.file.LinkOption[0]))
/*     */     {
/* 177 */       try(InputStream source = resource.openStream(); 
/* 178 */           InputStream target = Files.newInputStream(file, new java.nio.file.OpenOption[0])) {
/*     */         
/* 180 */         if (crc(inputStream) == crc(target)) {
/* 181 */           if (((Boolean)Configuration.DEBUG_LOADER.get(Boolean.valueOf(false))).booleanValue()) {
/* 182 */             APIUtil.apiLog(String.format("\tFound at: %s", new Object[] { file }));
/*     */           }
/* 184 */           return lock(file);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 190 */     APIUtil.apiLog(String.format("    Extracting: %s", new Object[] { resource.getPath() }));
/*     */     
/* 192 */     if (extractPath == null) {
/* 193 */       APIUtil.apiLog(String.format("            to: %s", new Object[] { file }));
/*     */     }
/*     */     
/* 196 */     Files.createDirectories(file.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 197 */     try (InputStream source = resource.openStream()) {
/* 198 */       Files.copy(source, file, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
/*     */     } 
/*     */     
/* 201 */     return lock(file);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static FileChannel lock(Path file) {
/*     */     try {
/* 213 */       FileChannel fc = FileChannel.open(file, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */       
/* 216 */       if (fc.tryLock(0L, Long.MAX_VALUE, true) == null) {
/* 217 */         if (((Boolean)Configuration.DEBUG_LOADER.get(Boolean.valueOf(false))).booleanValue()) {
/* 218 */           APIUtil.apiLog("\tFile is locked by another process, waiting...");
/*     */         }
/*     */ 
/*     */         
/* 222 */         fc.lock(0L, Long.MAX_VALUE, true);
/*     */       } 
/*     */ 
/*     */       
/* 226 */       return fc;
/* 227 */     } catch (Exception e) {
/* 228 */       throw new RuntimeException("Failed to lock file.", e);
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
/*     */   private static long crc(InputStream input) throws IOException {
/* 240 */     CRC32 crc = new CRC32();
/*     */     
/* 242 */     byte[] buffer = new byte[8192]; int n;
/* 243 */     while ((n = input.read(buffer)) != -1) {
/* 244 */       crc.update(buffer, 0, n);
/*     */     }
/*     */     
/* 247 */     return crc.getValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canWrite(Path root, Path file, URL resource) {
/*     */     Path testFile;
/* 259 */     if (Files.exists(file, new java.nio.file.LinkOption[0])) {
/* 260 */       if (!Files.isWritable(file)) {
/* 261 */         return false;
/*     */       }
/*     */ 
/*     */       
/* 265 */       testFile = file.getParent().resolve(".lwjgl.test");
/*     */     } else {
/*     */       try {
/* 268 */         Files.createDirectories(file.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 269 */       } catch (IOException ignored) {
/* 270 */         return false;
/*     */       } 
/* 272 */       testFile = file;
/*     */     } 
/*     */     
/*     */     try {
/* 276 */       Files.write(testFile, new byte[0], new java.nio.file.OpenOption[0]);
/* 277 */       Files.delete(testFile);
/*     */       
/* 279 */       if (workaroundJDK8195129(file))
/*     */       {
/*     */ 
/*     */         
/* 283 */         try (FileChannel ignored = extract(file, resource)) {
/* 284 */           System.load(file.toAbsolutePath().toString());
/*     */         } 
/*     */       }
/*     */       
/* 288 */       return true;
/* 289 */     } catch (Throwable ignored) {
/* 290 */       if (file == testFile) {
/* 291 */         canWriteCleanup(root, file);
/*     */       }
/* 293 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void canWriteCleanup(Path root, Path file) {
/*     */     try {
/* 300 */       Files.deleteIfExists(file);
/*     */ 
/*     */       
/* 303 */       Path parent = file.getParent();
/* 304 */       while (!Files.isSameFile(parent, root)) {
/* 305 */         try (Stream<Path> dir = Files.list(parent)) {
/* 306 */           if (dir.findAny().isPresent())
/*     */           
/*     */           { 
/* 309 */             if (dir != null) { if (null != null) { try { dir.close(); } catch (Throwable throwable) { null.addSuppressed(throwable); }  break; }  dir.close(); }  break; } 
/* 310 */         }  Files.delete(parent);
/* 311 */         parent = parent.getParent();
/*     */       } 
/* 313 */     } catch (IOException iOException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean workaroundJDK8195129(Path file) {
/* 318 */     return (Platform.get() == Platform.WINDOWS && file.toString().endsWith(".dll"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\SharedLibraryLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */