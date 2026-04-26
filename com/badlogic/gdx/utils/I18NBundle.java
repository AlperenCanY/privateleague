/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.MissingResourceException;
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
/*     */ public class I18NBundle
/*     */ {
/*     */   private static final String DEFAULT_ENCODING = "UTF-8";
/*  69 */   private static final Locale ROOT_LOCALE = new Locale("", "", "");
/*     */ 
/*     */   
/*     */   private static boolean simpleFormatter = false;
/*     */ 
/*     */   
/*     */   private static boolean exceptionOnMissingKey = true;
/*     */ 
/*     */   
/*     */   private I18NBundle parent;
/*     */ 
/*     */   
/*     */   private Locale locale;
/*     */   
/*     */   private ObjectMap<String, String> properties;
/*     */   
/*     */   private TextFormatter formatter;
/*     */ 
/*     */   
/*     */   public static boolean getSimpleFormatter() {
/*  89 */     return simpleFormatter;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setSimpleFormatter(boolean enabled) {
/*  95 */     simpleFormatter = enabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean getExceptionOnMissingKey() {
/* 102 */     return exceptionOnMissingKey;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setExceptionOnMissingKey(boolean enabled) {
/* 109 */     exceptionOnMissingKey = enabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static I18NBundle createBundle(FileHandle baseFileHandle) {
/* 119 */     return createBundleImpl(baseFileHandle, Locale.getDefault(), "UTF-8");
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
/*     */   public static I18NBundle createBundle(FileHandle baseFileHandle, Locale locale) {
/* 131 */     return createBundleImpl(baseFileHandle, locale, "UTF-8");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static I18NBundle createBundle(FileHandle baseFileHandle, String encoding) {
/* 142 */     return createBundleImpl(baseFileHandle, Locale.getDefault(), encoding);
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
/*     */   public static I18NBundle createBundle(FileHandle baseFileHandle, Locale locale, String encoding) {
/* 155 */     return createBundleImpl(baseFileHandle, locale, encoding);
/*     */   }
/*     */   
/*     */   private static I18NBundle createBundleImpl(FileHandle baseFileHandle, Locale locale, String encoding) {
/* 159 */     if (baseFileHandle == null || locale == null || encoding == null) throw new NullPointerException();
/*     */     
/* 161 */     I18NBundle bundle = null;
/* 162 */     I18NBundle baseBundle = null;
/* 163 */     Locale targetLocale = locale;
/*     */     
/*     */     do {
/* 166 */       List<Locale> candidateLocales = getCandidateLocales(targetLocale);
/*     */ 
/*     */       
/* 169 */       bundle = loadBundleChain(baseFileHandle, encoding, candidateLocales, 0, baseBundle);
/*     */ 
/*     */       
/* 172 */       if (bundle != null) {
/* 173 */         Locale bundleLocale = bundle.getLocale();
/* 174 */         boolean isBaseBundle = bundleLocale.equals(ROOT_LOCALE);
/*     */         
/* 176 */         if (!isBaseBundle || bundleLocale.equals(locale)) {
/*     */           break;
/*     */         }
/*     */         
/* 180 */         if (candidateLocales.size() == 1 && bundleLocale.equals(candidateLocales.get(0))) {
/*     */           break;
/*     */         }
/*     */         
/* 184 */         if (isBaseBundle && baseBundle == null)
/*     */         {
/* 186 */           baseBundle = bundle;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 191 */       targetLocale = getFallbackLocale(targetLocale);
/*     */     }
/* 193 */     while (targetLocale != null);
/*     */     
/* 195 */     if (bundle == null) {
/* 196 */       if (baseBundle == null)
/*     */       {
/* 198 */         throw new MissingResourceException("Can't find bundle for base file handle " + baseFileHandle.path() + ", locale " + locale, baseFileHandle + "_" + locale, "");
/*     */       }
/*     */ 
/*     */       
/* 202 */       bundle = baseBundle;
/*     */     } 
/*     */     
/* 205 */     return bundle;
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
/*     */   private static List<Locale> getCandidateLocales(Locale locale) {
/* 257 */     String language = locale.getLanguage();
/* 258 */     String country = locale.getCountry();
/* 259 */     String variant = locale.getVariant();
/*     */     
/* 261 */     List<Locale> locales = new ArrayList<>(4);
/* 262 */     if (variant.length() > 0) {
/* 263 */       locales.add(locale);
/*     */     }
/* 265 */     if (country.length() > 0) {
/* 266 */       locales.add(locales.isEmpty() ? locale : new Locale(language, country));
/*     */     }
/* 268 */     if (language.length() > 0) {
/* 269 */       locales.add(locales.isEmpty() ? locale : new Locale(language));
/*     */     }
/* 271 */     locales.add(ROOT_LOCALE);
/* 272 */     return locales;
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
/*     */   private static Locale getFallbackLocale(Locale locale) {
/* 289 */     Locale defaultLocale = Locale.getDefault();
/* 290 */     return locale.equals(defaultLocale) ? null : defaultLocale;
/*     */   }
/*     */ 
/*     */   
/*     */   private static I18NBundle loadBundleChain(FileHandle baseFileHandle, String encoding, List<Locale> candidateLocales, int candidateIndex, I18NBundle baseBundle) {
/* 295 */     Locale targetLocale = candidateLocales.get(candidateIndex);
/* 296 */     I18NBundle parent = null;
/* 297 */     if (candidateIndex != candidateLocales.size() - 1) {
/*     */       
/* 299 */       parent = loadBundleChain(baseFileHandle, encoding, candidateLocales, candidateIndex + 1, baseBundle);
/* 300 */     } else if (baseBundle != null && targetLocale.equals(ROOT_LOCALE)) {
/* 301 */       return baseBundle;
/*     */     } 
/*     */ 
/*     */     
/* 305 */     I18NBundle bundle = loadBundle(baseFileHandle, encoding, targetLocale);
/* 306 */     if (bundle != null) {
/* 307 */       bundle.parent = parent;
/* 308 */       return bundle;
/*     */     } 
/*     */     
/* 311 */     return parent;
/*     */   }
/*     */ 
/*     */   
/*     */   private static I18NBundle loadBundle(FileHandle baseFileHandle, String encoding, Locale targetLocale) {
/* 316 */     I18NBundle bundle = null;
/* 317 */     Reader reader = null;
/*     */     try {
/* 319 */       FileHandle fileHandle = toFileHandle(baseFileHandle, targetLocale);
/* 320 */       if (checkFileExistence(fileHandle)) {
/*     */         
/* 322 */         bundle = new I18NBundle();
/*     */ 
/*     */         
/* 325 */         reader = fileHandle.reader(encoding);
/* 326 */         bundle.load(reader);
/*     */       } 
/* 328 */     } catch (IOException e) {
/* 329 */       throw new GdxRuntimeException(e);
/*     */     } finally {
/*     */       
/* 332 */       StreamUtils.closeQuietly(reader);
/*     */     } 
/* 334 */     if (bundle != null) {
/* 335 */       bundle.setLocale(targetLocale);
/*     */     }
/*     */     
/* 338 */     return bundle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean checkFileExistence(FileHandle fh) {
/*     */     try {
/* 345 */       fh.read().close();
/* 346 */       return true;
/* 347 */     } catch (Exception e) {
/* 348 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void load(Reader reader) throws IOException {
/* 359 */     this.properties = new ObjectMap<>();
/* 360 */     PropertiesUtils.load(this.properties, reader);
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
/*     */   private static FileHandle toFileHandle(FileHandle baseFileHandle, Locale locale) {
/* 381 */     StringBuilder sb = new StringBuilder(baseFileHandle.name());
/* 382 */     if (!locale.equals(ROOT_LOCALE)) {
/* 383 */       String language = locale.getLanguage();
/* 384 */       String country = locale.getCountry();
/* 385 */       String variant = locale.getVariant();
/* 386 */       boolean emptyLanguage = "".equals(language);
/* 387 */       boolean emptyCountry = "".equals(country);
/* 388 */       boolean emptyVariant = "".equals(variant);
/*     */       
/* 390 */       if (!emptyLanguage || !emptyCountry || !emptyVariant) {
/* 391 */         sb.append('_');
/* 392 */         if (!emptyVariant) {
/* 393 */           sb.append(language).append('_').append(country).append('_').append(variant);
/* 394 */         } else if (!emptyCountry) {
/* 395 */           sb.append(language).append('_').append(country);
/*     */         } else {
/* 397 */           sb.append(language);
/*     */         } 
/*     */       } 
/*     */     } 
/* 401 */     return baseFileHandle.sibling(sb.append(".properties").toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Locale getLocale() {
/* 409 */     return this.locale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setLocale(Locale locale) {
/* 416 */     this.locale = locale;
/* 417 */     this.formatter = new TextFormatter(locale, !simpleFormatter);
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
/*     */   public String get(String key) {
/* 429 */     String result = this.properties.<String>get(key);
/* 430 */     if (result == null) {
/* 431 */       if (this.parent != null) result = this.parent.get(key); 
/* 432 */       if (result == null) {
/* 433 */         if (exceptionOnMissingKey) {
/* 434 */           throw new MissingResourceException("Can't find bundle key " + key, getClass().getName(), key);
/*     */         }
/* 436 */         return "???" + key + "???";
/*     */       } 
/*     */     } 
/* 439 */     return result;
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
/*     */   public String format(String key, Object... args) {
/* 451 */     return this.formatter.format(get(key), args);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void debug(String placeholder) {
/* 459 */     ObjectMap.Keys<String> keys = this.properties.keys();
/* 460 */     if (keys == null)
/*     */       return; 
/* 462 */     for (ObjectMap.Keys<String> keys1 = keys.iterator(); keys1.hasNext(); ) { String s = keys1.next();
/* 463 */       this.properties.put(s, placeholder); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\I18NBundle.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */