/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.PrintStream;
/*     */ import java.lang.reflect.Field;
/*     */ import java.net.URL;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.jar.Manifest;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.stream.Stream;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.linux.LinuxLibrary;
/*     */ import org.lwjgl.system.macosx.MacOSXLibrary;
/*     */ import org.lwjgl.system.windows.WindowsLibrary;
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
/*     */ public final class APIUtil
/*     */ {
/*  41 */   public static final PrintStream DEBUG_STREAM = getDebugStream();
/*     */ 
/*     */   
/*     */   private static PrintStream getDebugStream() {
/*  45 */     PrintStream debugStream = System.err;
/*     */     
/*  47 */     Object state = Configuration.DEBUG_STREAM.get();
/*  48 */     if (state instanceof String) {
/*     */       try {
/*  50 */         Supplier<PrintStream> factory = Class.forName((String)state).getConstructor(new Class[0]).newInstance(new Object[0]);
/*  51 */         debugStream = factory.get();
/*  52 */       } catch (Exception e) {
/*  53 */         e.printStackTrace();
/*     */       } 
/*  55 */     } else if (state instanceof Supplier) {
/*  56 */       debugStream = ((Supplier<PrintStream>)state).get();
/*  57 */     } else if (state instanceof PrintStream) {
/*  58 */       debugStream = (PrintStream)state;
/*     */     } 
/*     */     
/*  61 */     return debugStream;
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
/*     */   public static void apiLog(@Nullable CharSequence msg) {
/*  73 */     if (Checks.DEBUG) {
/*  74 */       DEBUG_STREAM.print("[LWJGL] ");
/*  75 */       DEBUG_STREAM.println(msg);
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
/*     */   public static Optional<String> apiGetManifestValue(String attributeName) {
/*  87 */     URL url = APIUtil.class.getClassLoader().getResource("org/lwjgl/system/APIUtil.class");
/*  88 */     if (url != null) {
/*  89 */       String classURL = url.toString();
/*  90 */       if (classURL.startsWith("jar:")) {
/*  91 */         try (InputStream stream = (new URL(classURL.substring(0, classURL.lastIndexOf('!') + 1) + '/' + "META-INF/MANIFEST.MF")).openStream()) {
/*  92 */           return Optional.ofNullable((new Manifest(stream)).getMainAttributes().getValue(attributeName));
/*  93 */         } catch (Exception e) {
/*  94 */           e.printStackTrace(DEBUG_STREAM);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/*  99 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   public static String apiFindLibrary(String start, String name) {
/* 103 */     String libName = Platform.get().mapLibraryName(name);
/* 104 */     try (Stream<Path> paths = Files.find(
/* 105 */           Paths.get(start, new String[0]).toAbsolutePath(), 2147483647, (path, attributes) -> 
/*     */           
/* 107 */           (attributes.isRegularFile() && path.getFileName().toString().equals(libName)), new java.nio.file.FileVisitOption[0])) {
/*     */       
/* 109 */       return paths
/* 110 */         .findFirst()
/* 111 */         .map(Path::toString)
/* 112 */         .orElse(name);
/* 113 */     } catch (IOException e) {
/* 114 */       return name;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static SharedLibrary apiCreateLibrary(String name) {
/* 119 */     switch (Platform.get()) {
/*     */       case WINDOWS:
/* 121 */         return (SharedLibrary)new WindowsLibrary(name);
/*     */       case LINUX:
/* 123 */         return (SharedLibrary)new LinuxLibrary(name);
/*     */       case MACOSX:
/* 125 */         return (SharedLibrary)MacOSXLibrary.create(name);
/*     */     } 
/* 127 */     throw new IllegalStateException();
/*     */   }
/*     */ 
/*     */   
/*     */   public static long apiGetFunctionAddress(FunctionProvider provider, String functionName) {
/* 132 */     long a = provider.getFunctionAddress(functionName);
/* 133 */     if (a == 0L) {
/* 134 */       requiredFunctionMissing(functionName);
/*     */     }
/* 136 */     return a;
/*     */   }
/*     */   
/*     */   private static void requiredFunctionMissing(String functionName) {
/* 140 */     if (!((Boolean)Configuration.DISABLE_FUNCTION_CHECKS.get(Boolean.valueOf(false))).booleanValue()) {
/* 141 */       throw new NullPointerException("A required function is missing: " + functionName);
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static ByteBuffer apiGetMappedBuffer(@Nullable ByteBuffer buffer, long mappedAddress, int capacity) {
/* 147 */     if (buffer != null && MemoryUtil.memAddress(buffer) == mappedAddress && buffer.capacity() == capacity) {
/* 148 */       return buffer;
/*     */     }
/* 150 */     return (mappedAddress == 0L) ? null : ((ByteBuffer)MemoryUtil.<ByteBuffer>wrap(MemoryUtil.BUFFER_BYTE, mappedAddress, capacity)).order(MemoryUtil.NATIVE_ORDER);
/*     */   }
/*     */   
/*     */   public static long apiGetBytes(int elements, int elementShift) {
/* 154 */     return (elements & 0xFFFFFFFFL) << elementShift;
/*     */   }
/*     */   
/*     */   public static long apiCheckAllocation(int elements, long bytes, long maxBytes) {
/* 158 */     if (Checks.DEBUG) {
/* 159 */       if (elements < 0) {
/* 160 */         throw new IllegalArgumentException("Invalid number of elements");
/*     */       }
/* 162 */       if (maxBytes + Long.MIN_VALUE < bytes + Long.MIN_VALUE) {
/* 163 */         throw new IllegalArgumentException("The request allocation is too large");
/*     */       }
/*     */     } 
/* 166 */     return bytes;
/*     */   }
/*     */   
/*     */   public static interface Encoder
/*     */   {
/*     */     ByteBuffer encode(CharSequence param1CharSequence, boolean param1Boolean);
/*     */   }
/*     */   
/*     */   public static class APIVersion
/*     */     implements Comparable<APIVersion>
/*     */   {
/*     */     public final int major;
/*     */     public final int minor;
/*     */     @Nullable
/*     */     public final String revision;
/*     */     @Nullable
/*     */     public final String implementation;
/*     */     
/*     */     public APIVersion(int major, int minor) {
/* 185 */       this(major, minor, null, null);
/*     */     }
/*     */     
/*     */     public APIVersion(int major, int minor, @Nullable String revision, @Nullable String implementation) {
/* 189 */       this.major = major;
/* 190 */       this.minor = minor;
/* 191 */       this.revision = revision;
/* 192 */       this.implementation = implementation;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 197 */       StringBuilder sb = new StringBuilder(16);
/* 198 */       sb.append(this.major).append('.').append(this.minor);
/* 199 */       if (this.revision != null) {
/* 200 */         sb.append('.').append(this.revision);
/*     */       }
/* 202 */       if (this.implementation != null) {
/* 203 */         sb.append(" (").append(this.implementation).append(')');
/*     */       }
/* 205 */       return sb.toString();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/* 210 */       if (this == o) {
/* 211 */         return true;
/*     */       }
/* 213 */       if (!(o instanceof APIVersion)) {
/* 214 */         return false;
/*     */       }
/*     */       
/* 217 */       APIVersion that = (APIVersion)o;
/*     */       
/* 219 */       return (this.major == that.major && this.minor == that.major && 
/*     */         
/* 221 */         Objects.equals(this.revision, that.revision) && 
/* 222 */         Objects.equals(this.implementation, that.implementation));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 227 */       int result = this.major;
/* 228 */       result = 31 * result + this.minor;
/* 229 */       result = 31 * result + ((this.revision != null) ? this.revision.hashCode() : 0);
/* 230 */       result = 31 * result + ((this.implementation != null) ? this.implementation.hashCode() : 0);
/* 231 */       return result;
/*     */     }
/*     */ 
/*     */     
/*     */     public int compareTo(APIVersion other) {
/* 236 */       if (this.major != other.major) {
/* 237 */         return Integer.compare(this.major, other.major);
/*     */       }
/*     */       
/* 240 */       if (this.minor != other.minor) {
/* 241 */         return Integer.compare(this.minor, other.minor);
/*     */       }
/*     */       
/* 244 */       return 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static APIVersion apiParseVersion(Configuration<?> option) {
/*     */     APIVersion version;
/* 257 */     Object state = option.get();
/* 258 */     if (state instanceof String) {
/* 259 */       version = apiParseVersion((String)state, null);
/* 260 */     } else if (state instanceof APIVersion) {
/* 261 */       version = (APIVersion)state;
/*     */     } else {
/* 263 */       version = null;
/*     */     } 
/*     */     
/* 266 */     return version;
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
/*     */   public static APIVersion apiParseVersion(String version) {
/* 279 */     return apiParseVersion(version, null);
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
/*     */   public static APIVersion apiParseVersion(String version, @Nullable String prefix) {
/* 293 */     String pattern = "([0-9]+)[.]([0-9]+)([.]\\S+)?\\s*(.+)?";
/* 294 */     if (prefix != null) {
/* 295 */       pattern = "(?:" + prefix + "\\s+)?" + pattern;
/*     */     }
/*     */     
/* 298 */     Matcher matcher = Pattern.compile(pattern).matcher(version);
/* 299 */     if (!matcher.matches()) {
/* 300 */       throw new IllegalArgumentException(String.format("Malformed API version string [%s]", new Object[] { version }));
/*     */     }
/*     */     
/* 303 */     return new APIVersion(
/* 304 */         Integer.parseInt(matcher.group(1)), 
/* 305 */         Integer.parseInt(matcher.group(2)), matcher
/* 306 */         .group(3), matcher
/* 307 */         .group(4));
/*     */   }
/*     */ 
/*     */   
/*     */   public static String apiUnknownToken(int token) {
/* 312 */     return apiUnknownToken("Unknown", token);
/*     */   }
/*     */   
/*     */   public static String apiUnknownToken(String description, int token) {
/* 316 */     return String.format("%s [0x%X]", new Object[] { description, Integer.valueOf(token) });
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
/*     */   public static Map<Integer, String> apiClassTokens(@Nullable BiPredicate<Field, Integer> filter, @Nullable Map<Integer, String> target, Class<?>... tokenClasses) {
/* 332 */     if (target == null)
/*     */     {
/* 334 */       target = new HashMap<>(64);
/*     */     }
/*     */     
/* 337 */     int TOKEN_MODIFIERS = 25;
/*     */     
/* 339 */     for (Class<?> tokenClass : tokenClasses) {
/* 340 */       if (tokenClass != null)
/*     */       {
/*     */ 
/*     */         
/* 344 */         for (Field field : tokenClass.getDeclaredFields()) {
/*     */           
/* 346 */           if ((field.getModifiers() & TOKEN_MODIFIERS) == TOKEN_MODIFIERS && field.getType() == int.class) {
/*     */             try {
/* 348 */               Integer value = Integer.valueOf(field.getInt(null));
/* 349 */               if (filter == null || filter.test(field, value))
/*     */               
/*     */               { 
/*     */                 
/* 353 */                 String name = target.get(value);
/* 354 */                 target.put(value, (name == null) ? field.getName() : (name + "|" + field.getName())); } 
/* 355 */             } catch (IllegalAccessException illegalAccessException) {}
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 362 */     return target;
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
/*     */   public static long apiArray(MemoryStack stack, long... addresses) {
/* 376 */     PointerBuffer pointers = MemoryUtil.memPointerBuffer(stack.nmalloc(Pointer.POINTER_SIZE, addresses.length << Pointer.POINTER_SHIFT), addresses.length);
/*     */     
/* 378 */     for (long address : addresses) {
/* 379 */       pointers.put(address);
/*     */     }
/*     */     
/* 382 */     return pointers.address;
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
/*     */   public static long apiArray(MemoryStack stack, ByteBuffer... buffers) {
/* 394 */     PointerBuffer pointers = MemoryUtil.memPointerBuffer(stack.nmalloc(Pointer.POINTER_SIZE, buffers.length << Pointer.POINTER_SHIFT), buffers.length);
/*     */     
/* 396 */     for (ByteBuffer buffer : buffers) {
/* 397 */       pointers.put(buffer);
/*     */     }
/*     */     
/* 400 */     return pointers.address;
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
/*     */   public static long apiArrayp(MemoryStack stack, ByteBuffer... buffers) {
/* 413 */     long pointers = apiArray(stack, buffers);
/*     */     
/* 415 */     PointerBuffer lengths = stack.mallocPointer(buffers.length);
/* 416 */     for (ByteBuffer buffer : buffers) {
/* 417 */       lengths.put(buffer.remaining());
/*     */     }
/*     */     
/* 420 */     return pointers;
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
/*     */   public static long apiArray(MemoryStack stack, Encoder encoder, CharSequence... strings) {
/* 440 */     PointerBuffer pointers = stack.mallocPointer(strings.length);
/*     */     
/* 442 */     for (CharSequence s : strings) {
/* 443 */       pointers.put(encoder.encode(s, true));
/*     */     }
/*     */     
/* 446 */     return pointers.address;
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
/*     */   public static long apiArrayi(MemoryStack stack, Encoder encoder, CharSequence... strings) {
/* 463 */     PointerBuffer pointers = stack.mallocPointer(strings.length);
/* 464 */     IntBuffer lengths = stack.mallocInt(strings.length);
/*     */     
/* 466 */     for (CharSequence s : strings) {
/* 467 */       ByteBuffer buffer = encoder.encode(s, false);
/*     */       
/* 469 */       pointers.put(buffer);
/* 470 */       lengths.put(buffer.capacity());
/*     */     } 
/*     */     
/* 473 */     return pointers.address;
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
/*     */   public static long apiArrayp(MemoryStack stack, Encoder encoder, CharSequence... strings) {
/* 490 */     PointerBuffer pointers = stack.mallocPointer(strings.length);
/* 491 */     PointerBuffer lengths = stack.mallocPointer(strings.length);
/*     */     
/* 493 */     for (CharSequence s : strings) {
/* 494 */       ByteBuffer buffer = encoder.encode(s, false);
/*     */       
/* 496 */       pointers.put(buffer);
/* 497 */       lengths.put(buffer.capacity());
/*     */     } 
/*     */     
/* 500 */     return pointers.address;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void apiArrayFree(long pointers, int length) {
/* 510 */     for (int i = length; --i >= 0;)
/* 511 */       MemoryUtil.nmemFree(MemoryUtil.memGetAddress(pointers + Integer.toUnsignedLong(i) * Pointer.POINTER_SIZE)); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\APIUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */