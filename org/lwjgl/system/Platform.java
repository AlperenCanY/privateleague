/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.util.function.Function;
/*     */ import java.util.regex.Pattern;
/*     */ import javax.annotation.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Platform
/*     */ {
/*  16 */   LINUX("Linux", "linux") {
/*  17 */     private final Pattern SO = Pattern.compile("(?:^|/)lib\\w+[.]so(?:[.]\\d+)*$");
/*     */ 
/*     */     
/*     */     String mapLibraryName(String name) {
/*  21 */       if (this.SO.matcher(name).find()) {
/*  22 */         return name;
/*     */       }
/*     */       
/*  25 */       return System.mapLibraryName(name);
/*     */     }
/*     */   },
/*     */   
/*  29 */   MACOSX("macOS", "macos") {
/*  30 */     private final Pattern DYLIB = Pattern.compile("(?:^|/)lib\\w+(?:[.]\\d+)*[.]dylib$");
/*     */ 
/*     */     
/*     */     String mapLibraryName(String name) {
/*  34 */       if (this.DYLIB.matcher(name).find()) {
/*  35 */         return name;
/*     */       }
/*     */       
/*  38 */       return System.mapLibraryName(name);
/*     */     }
/*     */   },
/*  41 */   WINDOWS("Windows", "windows")
/*     */   {
/*     */     String mapLibraryName(String name) {
/*  44 */       if (name.endsWith(".dll")) {
/*  45 */         return name;
/*     */       }
/*     */       
/*  48 */       return System.mapLibraryName(name);
/*     */     } }; private static final Platform current; private static final Function<String, String> bundledLibraryNameMapper;
/*     */   private static final Function<String, String> bundledLibraryPathMapper;
/*     */   private final String name;
/*     */   private final String nativePath;
/*     */   
/*  54 */   public enum Architecture { X64(true),
/*  55 */     X86(false),
/*  56 */     ARM64(true),
/*  57 */     ARM32(false);
/*     */     
/*     */     static final Architecture current;
/*     */     
/*     */     final boolean is64Bit;
/*     */     
/*     */     static {
/*  64 */       String osArch = System.getProperty("os.arch");
/*  65 */       boolean is64Bit = (osArch.contains("64") || osArch.startsWith("armv8"));
/*     */       
/*  67 */       current = (osArch.startsWith("arm") || osArch.startsWith("aarch64")) ? (is64Bit ? ARM64 : ARM32) : (is64Bit ? X64 : X86);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     Architecture(boolean is64Bit) {
/*  73 */       this.is64Bit = is64Bit;
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  83 */     String osName = System.getProperty("os.name");
/*  84 */     if (osName.startsWith("Windows")) {
/*  85 */       current = WINDOWS;
/*  86 */     } else if (osName.startsWith("Linux") || osName.startsWith("FreeBSD") || osName.startsWith("SunOS") || osName.startsWith("Unix")) {
/*  87 */       current = LINUX;
/*  88 */     } else if (osName.startsWith("Mac OS X") || osName.startsWith("Darwin")) {
/*  89 */       current = MACOSX;
/*     */     } else {
/*  91 */       throw new LinkageError("Unknown platform: " + osName);
/*     */     } 
/*     */     
/*  94 */     bundledLibraryNameMapper = getMapper(Configuration.BUNDLED_LIBRARY_NAME_MAPPER
/*  95 */         .get("default"), name -> name, name -> Architecture.current.is64Bit ? name : (name + "32"));
/*     */ 
/*     */ 
/*     */     
/*  99 */     bundledLibraryPathMapper = getMapper(Configuration.BUNDLED_LIBRARY_PATH_MAPPER
/* 100 */         .get("default"), name -> current.nativePath + "/" + Architecture.current.name().toLowerCase() + "/" + name, name -> name.substring(name.lastIndexOf('/')));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Platform(String name, String nativePath) {
/* 110 */     this.name = name;
/* 111 */     this.nativePath = nativePath;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 116 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Platform get() {
/* 123 */     return current;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Architecture getArchitecture() {
/* 128 */     return Architecture.current;
/*     */   }
/*     */   
/*     */   public static String mapLibraryNameBundled(String name) {
/* 132 */     return bundledLibraryNameMapper.apply(name);
/*     */   }
/*     */   
/*     */   static String mapLibraryPathBundled(String name) {
/* 136 */     return bundledLibraryPathMapper.apply(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Function<String, String> getMapper(@Nullable Object mapper, Function<String, String> defaultMapper, Function<String, String> legacyMapper) {
/* 145 */     if (mapper == null || "default".equals(mapper)) {
/* 146 */       return defaultMapper;
/*     */     }
/*     */     
/* 149 */     if ("legacy".equals(mapper)) {
/* 150 */       return legacyMapper;
/*     */     }
/*     */     
/* 153 */     if (mapper instanceof Function) {
/* 154 */       return (Function<String, String>)mapper;
/*     */     }
/*     */     
/* 157 */     String className = mapper.toString();
/*     */     try {
/* 159 */       return 
/* 160 */         Class.forName(className)
/* 161 */         .getConstructor(new Class[0])
/* 162 */         .newInstance(new Object[0]);
/* 163 */     } catch (Throwable t) {
/* 164 */       if (Checks.DEBUG) {
/* 165 */         t.printStackTrace(APIUtil.DEBUG_STREAM);
/*     */       }
/* 167 */       APIUtil.apiLog(String.format("Warning: Failed to instantiate bundled library mapper: %s. Using the default.", new Object[] { className }));
/* 168 */       return defaultMapper;
/*     */     } 
/*     */   }
/*     */   
/*     */   abstract String mapLibraryName(String paramString);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Platform.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */