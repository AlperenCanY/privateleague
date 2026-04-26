/*     */ package com.badlogic.gdx.files;
/*     */ 
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileFilter;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FilenameFilter;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.io.RandomAccessFile;
/*     */ import java.io.Reader;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.io.Writer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.channels.FileChannel;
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
/*     */ public class FileHandle
/*     */ {
/*     */   protected File file;
/*     */   protected Files.FileType type;
/*     */   
/*     */   protected FileHandle() {}
/*     */   
/*     */   public FileHandle(String fileName) {
/*  67 */     this.file = new File(fileName);
/*  68 */     this.type = Files.FileType.Absolute;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandle(File file) {
/*  75 */     this.file = file;
/*  76 */     this.type = Files.FileType.Absolute;
/*     */   }
/*     */   
/*     */   protected FileHandle(String fileName, Files.FileType type) {
/*  80 */     this.type = type;
/*  81 */     this.file = new File(fileName);
/*     */   }
/*     */   
/*     */   protected FileHandle(File file, Files.FileType type) {
/*  85 */     this.file = file;
/*  86 */     this.type = type;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String path() {
/*  92 */     return this.file.getPath().replace('\\', '/');
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/*  97 */     return this.file.getName();
/*     */   }
/*     */ 
/*     */   
/*     */   public String extension() {
/* 102 */     String name = this.file.getName();
/* 103 */     int dotIndex = name.lastIndexOf('.');
/* 104 */     if (dotIndex == -1) return ""; 
/* 105 */     return name.substring(dotIndex + 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public String nameWithoutExtension() {
/* 110 */     String name = this.file.getName();
/* 111 */     int dotIndex = name.lastIndexOf('.');
/* 112 */     if (dotIndex == -1) return name; 
/* 113 */     return name.substring(0, dotIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String pathWithoutExtension() {
/* 119 */     String path = this.file.getPath().replace('\\', '/');
/* 120 */     int dotIndex = path.lastIndexOf('.');
/* 121 */     if (dotIndex == -1) return path; 
/* 122 */     return path.substring(0, dotIndex);
/*     */   }
/*     */   
/*     */   public Files.FileType type() {
/* 126 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public File file() {
/* 132 */     if (this.type == Files.FileType.External) return new File(Gdx.files.getExternalStoragePath(), this.file.getPath()); 
/* 133 */     return this.file;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream read() {
/* 139 */     if (this.type == Files.FileType.Classpath || (this.type == Files.FileType.Internal && !file().exists()) || (this.type == Files.FileType.Local && 
/* 140 */       !file().exists())) {
/* 141 */       InputStream input = FileHandle.class.getResourceAsStream("/" + this.file.getPath().replace('\\', '/'));
/* 142 */       if (input == null) throw new GdxRuntimeException("File not found: " + this.file + " (" + this.type + ")"); 
/* 143 */       return input;
/*     */     } 
/*     */     try {
/* 146 */       return new FileInputStream(file());
/* 147 */     } catch (Exception ex) {
/* 148 */       if (file().isDirectory())
/* 149 */         throw new GdxRuntimeException("Cannot open a stream to a directory: " + this.file + " (" + this.type + ")", ex); 
/* 150 */       throw new GdxRuntimeException("Error reading file: " + this.file + " (" + this.type + ")", ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedInputStream read(int bufferSize) {
/* 157 */     return new BufferedInputStream(read(), bufferSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Reader reader() {
/* 163 */     return new InputStreamReader(read());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Reader reader(String charset) {
/* 169 */     InputStream stream = read();
/*     */     try {
/* 171 */       return new InputStreamReader(stream, charset);
/* 172 */     } catch (UnsupportedEncodingException ex) {
/* 173 */       StreamUtils.closeQuietly(stream);
/* 174 */       throw new GdxRuntimeException("Error reading file: " + this, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedReader reader(int bufferSize) {
/* 181 */     return new BufferedReader(new InputStreamReader(read()), bufferSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedReader reader(int bufferSize, String charset) {
/*     */     try {
/* 188 */       return new BufferedReader(new InputStreamReader(read(), charset), bufferSize);
/* 189 */     } catch (UnsupportedEncodingException ex) {
/* 190 */       throw new GdxRuntimeException("Error reading file: " + this, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String readString() {
/* 197 */     return readString(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String readString(String charset) {
/* 204 */     StringBuilder output = new StringBuilder(estimateLength());
/* 205 */     InputStreamReader reader = null;
/*     */     try {
/* 207 */       if (charset == null) {
/* 208 */         reader = new InputStreamReader(read());
/*     */       } else {
/* 210 */         reader = new InputStreamReader(read(), charset);
/* 211 */       }  char[] buffer = new char[256];
/*     */       while (true) {
/* 213 */         int length = reader.read(buffer);
/* 214 */         if (length == -1)
/* 215 */           break;  output.append(buffer, 0, length);
/*     */       } 
/* 217 */     } catch (IOException ex) {
/* 218 */       throw new GdxRuntimeException("Error reading layout file: " + this, ex);
/*     */     } finally {
/* 220 */       StreamUtils.closeQuietly(reader);
/*     */     } 
/* 222 */     return output.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] readBytes() {
/* 228 */     InputStream input = read();
/*     */     try {
/* 230 */       return StreamUtils.copyStreamToByteArray(input, estimateLength());
/* 231 */     } catch (IOException ex) {
/* 232 */       throw new GdxRuntimeException("Error reading file: " + this, ex);
/*     */     } finally {
/* 234 */       StreamUtils.closeQuietly(input);
/*     */     } 
/*     */   }
/*     */   
/*     */   private int estimateLength() {
/* 239 */     int length = (int)length();
/* 240 */     return (length != 0) ? length : 512;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int readBytes(byte[] bytes, int offset, int size) {
/* 249 */     InputStream input = read();
/* 250 */     int position = 0;
/*     */     try {
/*     */       while (true) {
/* 253 */         int count = input.read(bytes, offset + position, size - position);
/* 254 */         if (count <= 0)
/* 255 */           break;  position += count;
/*     */       } 
/* 257 */     } catch (IOException ex) {
/* 258 */       throw new GdxRuntimeException("Error reading file: " + this, ex);
/*     */     } finally {
/* 260 */       StreamUtils.closeQuietly(input);
/*     */     } 
/* 262 */     return position - offset;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer map() {
/* 268 */     return map(FileChannel.MapMode.READ_ONLY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer map(FileChannel.MapMode mode) {
/* 274 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot map a classpath file: " + this); 
/* 275 */     RandomAccessFile raf = null;
/*     */     try {
/* 277 */       raf = new RandomAccessFile(this.file, (mode == FileChannel.MapMode.READ_ONLY) ? "r" : "rw");
/* 278 */       FileChannel fileChannel = raf.getChannel();
/* 279 */       ByteBuffer map = fileChannel.map(mode, 0L, this.file.length());
/* 280 */       map.order(ByteOrder.nativeOrder());
/* 281 */       return map;
/* 282 */     } catch (Exception ex) {
/* 283 */       throw new GdxRuntimeException("Error memory mapping file: " + this + " (" + this.type + ")", ex);
/*     */     } finally {
/* 285 */       StreamUtils.closeQuietly(raf);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OutputStream write(boolean append) {
/* 294 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot write to a classpath file: " + this.file); 
/* 295 */     if (this.type == Files.FileType.Internal) throw new GdxRuntimeException("Cannot write to an internal file: " + this.file); 
/* 296 */     parent().mkdirs();
/*     */     try {
/* 298 */       return new FileOutputStream(file(), append);
/* 299 */     } catch (Exception ex) {
/* 300 */       if (file().isDirectory())
/* 301 */         throw new GdxRuntimeException("Cannot open a stream to a directory: " + this.file + " (" + this.type + ")", ex); 
/* 302 */       throw new GdxRuntimeException("Error writing file: " + this.file + " (" + this.type + ")", ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OutputStream write(boolean append, int bufferSize) {
/* 312 */     return new BufferedOutputStream(write(append), bufferSize);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void write(InputStream input, boolean append) {
/* 321 */     OutputStream output = null;
/*     */     try {
/* 323 */       output = write(append);
/* 324 */       StreamUtils.copyStream(input, output);
/* 325 */     } catch (Exception ex) {
/* 326 */       throw new GdxRuntimeException("Error stream writing to file: " + this.file + " (" + this.type + ")", ex);
/*     */     } finally {
/* 328 */       StreamUtils.closeQuietly(input);
/* 329 */       StreamUtils.closeQuietly(output);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Writer writer(boolean append) {
/* 339 */     return writer(append, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Writer writer(boolean append, String charset) {
/* 348 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot write to a classpath file: " + this.file); 
/* 349 */     if (this.type == Files.FileType.Internal) throw new GdxRuntimeException("Cannot write to an internal file: " + this.file); 
/* 350 */     parent().mkdirs();
/*     */     try {
/* 352 */       FileOutputStream output = new FileOutputStream(file(), append);
/* 353 */       if (charset == null) {
/* 354 */         return new OutputStreamWriter(output);
/*     */       }
/* 356 */       return new OutputStreamWriter(output, charset);
/* 357 */     } catch (IOException ex) {
/* 358 */       if (file().isDirectory())
/* 359 */         throw new GdxRuntimeException("Cannot open a stream to a directory: " + this.file + " (" + this.type + ")", ex); 
/* 360 */       throw new GdxRuntimeException("Error writing file: " + this.file + " (" + this.type + ")", ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeString(String string, boolean append) {
/* 369 */     writeString(string, append, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeString(String string, boolean append, String charset) {
/* 378 */     Writer writer = null;
/*     */     try {
/* 380 */       writer = writer(append, charset);
/* 381 */       writer.write(string);
/* 382 */     } catch (Exception ex) {
/* 383 */       throw new GdxRuntimeException("Error writing file: " + this.file + " (" + this.type + ")", ex);
/*     */     } finally {
/* 385 */       StreamUtils.closeQuietly(writer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeBytes(byte[] bytes, boolean append) {
/* 394 */     OutputStream output = write(append);
/*     */     try {
/* 396 */       output.write(bytes);
/* 397 */     } catch (IOException ex) {
/* 398 */       throw new GdxRuntimeException("Error writing file: " + this.file + " (" + this.type + ")", ex);
/*     */     } finally {
/* 400 */       StreamUtils.closeQuietly(output);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeBytes(byte[] bytes, int offset, int length, boolean append) {
/* 409 */     OutputStream output = write(append);
/*     */     try {
/* 411 */       output.write(bytes, offset, length);
/* 412 */     } catch (IOException ex) {
/* 413 */       throw new GdxRuntimeException("Error writing file: " + this.file + " (" + this.type + ")", ex);
/*     */     } finally {
/* 415 */       StreamUtils.closeQuietly(output);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandle[] list() {
/* 424 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot list a classpath directory: " + this.file); 
/* 425 */     String[] relativePaths = file().list();
/* 426 */     if (relativePaths == null) return new FileHandle[0]; 
/* 427 */     FileHandle[] handles = new FileHandle[relativePaths.length];
/* 428 */     for (int i = 0, n = relativePaths.length; i < n; i++)
/* 429 */       handles[i] = child(relativePaths[i]); 
/* 430 */     return handles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandle[] list(FileFilter filter) {
/* 439 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot list a classpath directory: " + this.file); 
/* 440 */     File file = file();
/* 441 */     String[] relativePaths = file.list();
/* 442 */     if (relativePaths == null) return new FileHandle[0]; 
/* 443 */     FileHandle[] handles = new FileHandle[relativePaths.length];
/* 444 */     int count = 0;
/* 445 */     for (int i = 0, n = relativePaths.length; i < n; i++) {
/* 446 */       String path = relativePaths[i];
/* 447 */       FileHandle child = child(path);
/* 448 */       if (filter.accept(child.file())) {
/* 449 */         handles[count] = child;
/* 450 */         count++;
/*     */       } 
/* 452 */     }  if (count < relativePaths.length) {
/* 453 */       FileHandle[] newHandles = new FileHandle[count];
/* 454 */       System.arraycopy(handles, 0, newHandles, 0, count);
/* 455 */       handles = newHandles;
/*     */     } 
/* 457 */     return handles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandle[] list(FilenameFilter filter) {
/* 466 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot list a classpath directory: " + this.file); 
/* 467 */     File file = file();
/* 468 */     String[] relativePaths = file.list();
/* 469 */     if (relativePaths == null) return new FileHandle[0]; 
/* 470 */     FileHandle[] handles = new FileHandle[relativePaths.length];
/* 471 */     int count = 0;
/* 472 */     for (int i = 0, n = relativePaths.length; i < n; i++) {
/* 473 */       String path = relativePaths[i];
/* 474 */       if (filter.accept(file, path)) {
/* 475 */         handles[count] = child(path);
/* 476 */         count++;
/*     */       } 
/* 478 */     }  if (count < relativePaths.length) {
/* 479 */       FileHandle[] newHandles = new FileHandle[count];
/* 480 */       System.arraycopy(handles, 0, newHandles, 0, count);
/* 481 */       handles = newHandles;
/*     */     } 
/* 483 */     return handles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandle[] list(String suffix) {
/* 491 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot list a classpath directory: " + this.file); 
/* 492 */     String[] relativePaths = file().list();
/* 493 */     if (relativePaths == null) return new FileHandle[0]; 
/* 494 */     FileHandle[] handles = new FileHandle[relativePaths.length];
/* 495 */     int count = 0;
/* 496 */     for (int i = 0, n = relativePaths.length; i < n; i++) {
/* 497 */       String path = relativePaths[i];
/* 498 */       if (path.endsWith(suffix)) {
/* 499 */         handles[count] = child(path);
/* 500 */         count++;
/*     */       } 
/* 502 */     }  if (count < relativePaths.length) {
/* 503 */       FileHandle[] newHandles = new FileHandle[count];
/* 504 */       System.arraycopy(handles, 0, newHandles, 0, count);
/* 505 */       handles = newHandles;
/*     */     } 
/* 507 */     return handles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDirectory() {
/* 514 */     if (this.type == Files.FileType.Classpath) return false; 
/* 515 */     return file().isDirectory();
/*     */   }
/*     */ 
/*     */   
/*     */   public FileHandle child(String name) {
/* 520 */     if (this.file.getPath().length() == 0) return new FileHandle(new File(name), this.type); 
/* 521 */     return new FileHandle(new File(this.file, name), this.type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FileHandle sibling(String name) {
/* 527 */     if (this.file.getPath().length() == 0) throw new GdxRuntimeException("Cannot get the sibling of the root."); 
/* 528 */     return new FileHandle(new File(this.file.getParent(), name), this.type);
/*     */   }
/*     */   
/*     */   public FileHandle parent() {
/* 532 */     File parent = this.file.getParentFile();
/* 533 */     if (parent == null)
/* 534 */       if (this.type == Files.FileType.Absolute) {
/* 535 */         parent = new File("/");
/*     */       } else {
/* 537 */         parent = new File("");
/*     */       }  
/* 539 */     return new FileHandle(parent, this.type);
/*     */   }
/*     */ 
/*     */   
/*     */   public void mkdirs() {
/* 544 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot mkdirs with a classpath file: " + this.file); 
/* 545 */     if (this.type == Files.FileType.Internal) throw new GdxRuntimeException("Cannot mkdirs with an internal file: " + this.file); 
/* 546 */     file().mkdirs();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean exists() {
/* 552 */     switch (this.type) {
/*     */       case Internal:
/* 554 */         if (file().exists()) return true;
/*     */       
/*     */       case Classpath:
/* 557 */         return (FileHandle.class.getResource("/" + this.file.getPath().replace('\\', '/')) != null);
/*     */     } 
/* 559 */     return file().exists();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean delete() {
/* 565 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot delete a classpath file: " + this.file); 
/* 566 */     if (this.type == Files.FileType.Internal) throw new GdxRuntimeException("Cannot delete an internal file: " + this.file); 
/* 567 */     return file().delete();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean deleteDirectory() {
/* 573 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot delete a classpath file: " + this.file); 
/* 574 */     if (this.type == Files.FileType.Internal) throw new GdxRuntimeException("Cannot delete an internal file: " + this.file); 
/* 575 */     return deleteDirectory(file());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void emptyDirectory() {
/* 581 */     emptyDirectory(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void emptyDirectory(boolean preserveTree) {
/* 587 */     if (this.type == Files.FileType.Classpath) throw new GdxRuntimeException("Cannot delete a classpath file: " + this.file); 
/* 588 */     if (this.type == Files.FileType.Internal) throw new GdxRuntimeException("Cannot delete an internal file: " + this.file); 
/* 589 */     emptyDirectory(file(), preserveTree);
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
/*     */   public void copyTo(FileHandle dest) {
/* 601 */     if (!isDirectory()) {
/* 602 */       if (dest.isDirectory()) dest = dest.child(name()); 
/* 603 */       copyFile(this, dest);
/*     */       return;
/*     */     } 
/* 606 */     if (dest.exists()) {
/* 607 */       if (!dest.isDirectory()) throw new GdxRuntimeException("Destination exists but is not a directory: " + dest); 
/*     */     } else {
/* 609 */       dest.mkdirs();
/* 610 */       if (!dest.isDirectory()) throw new GdxRuntimeException("Destination directory cannot be created: " + dest); 
/*     */     } 
/* 612 */     copyDirectory(this, dest.child(name()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moveTo(FileHandle dest) {
/* 619 */     switch (this.type) {
/*     */       case Classpath:
/* 621 */         throw new GdxRuntimeException("Cannot move a classpath file: " + this.file);
/*     */       case Internal:
/* 623 */         throw new GdxRuntimeException("Cannot move an internal file: " + this.file);
/*     */       
/*     */       case Absolute:
/*     */       case External:
/* 627 */         if (file().renameTo(dest.file()))
/*     */           return;  break;
/* 629 */     }  copyTo(dest);
/* 630 */     delete();
/* 631 */     if (exists() && isDirectory()) deleteDirectory();
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public long length() {
/* 637 */     if (this.type == Files.FileType.Classpath || (this.type == Files.FileType.Internal && !this.file.exists())) {
/* 638 */       InputStream input = read();
/*     */       
/* 640 */       try { return input.available(); }
/* 641 */       catch (Exception exception) {  }
/*     */       finally
/* 643 */       { StreamUtils.closeQuietly(input); }
/*     */       
/* 645 */       return 0L;
/*     */     } 
/* 647 */     return file().length();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long lastModified() {
/* 654 */     return file().lastModified();
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/* 658 */     if (!(obj instanceof FileHandle)) return false; 
/* 659 */     FileHandle other = (FileHandle)obj;
/* 660 */     return (this.type == other.type && path().equals(other.path()));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 664 */     int hash = 1;
/* 665 */     hash = hash * 37 + this.type.hashCode();
/* 666 */     hash = hash * 67 + path().hashCode();
/* 667 */     return hash;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 671 */     return this.file.getPath().replace('\\', '/');
/*     */   }
/*     */   
/*     */   public static FileHandle tempFile(String prefix) {
/*     */     try {
/* 676 */       return new FileHandle(File.createTempFile(prefix, null));
/* 677 */     } catch (IOException ex) {
/* 678 */       throw new GdxRuntimeException("Unable to create temp file.", ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static FileHandle tempDirectory(String prefix) {
/*     */     try {
/* 684 */       File file = File.createTempFile(prefix, null);
/* 685 */       if (!file.delete()) throw new IOException("Unable to delete temp file: " + file); 
/* 686 */       if (!file.mkdir()) throw new IOException("Unable to create temp directory: " + file); 
/* 687 */       return new FileHandle(file);
/* 688 */     } catch (IOException ex) {
/* 689 */       throw new GdxRuntimeException("Unable to create temp file.", ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void emptyDirectory(File file, boolean preserveTree) {
/* 694 */     if (file.exists()) {
/* 695 */       File[] files = file.listFiles();
/* 696 */       if (files != null)
/* 697 */         for (int i = 0, n = files.length; i < n; i++) {
/* 698 */           if (!files[i].isDirectory()) {
/* 699 */             files[i].delete();
/* 700 */           } else if (preserveTree) {
/* 701 */             emptyDirectory(files[i], true);
/*     */           } else {
/* 703 */             deleteDirectory(files[i]);
/*     */           } 
/*     */         }  
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean deleteDirectory(File file) {
/* 710 */     emptyDirectory(file, false);
/* 711 */     return file.delete();
/*     */   }
/*     */   
/*     */   private static void copyFile(FileHandle source, FileHandle dest) {
/*     */     try {
/* 716 */       dest.write(source.read(), false);
/* 717 */     } catch (Exception ex) {
/* 718 */       throw new GdxRuntimeException("Error copying source file: " + source.file + " (" + source.type + ")\nTo destination: " + dest.file + " (" + dest.type + ")", ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void copyDirectory(FileHandle sourceDir, FileHandle destDir) {
/* 724 */     destDir.mkdirs();
/* 725 */     FileHandle[] files = sourceDir.list();
/* 726 */     for (int i = 0, n = files.length; i < n; i++) {
/* 727 */       FileHandle srcFile = files[i];
/* 728 */       FileHandle destFile = destDir.child(srcFile.name());
/* 729 */       if (srcFile.isDirectory()) {
/* 730 */         copyDirectory(srcFile, destFile);
/*     */       } else {
/* 732 */         copyFile(srcFile, destFile);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\files\FileHandle.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */