/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.I18NBundle;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LanguageManager
/*     */ {
/*     */   public static boolean translationsKeysMode = false;
/*     */   private I18NBundle bundle;
/*     */   private I18NBundle bundleCivs;
/*     */   private I18NBundle bundleLoading;
/*  22 */   public int iLoading_NumOfTexts = 0;
/*     */   
/*     */   private KeyOutput keyOutput;
/*     */   
/*  26 */   public List<I18NBundle> modsBundles = new ArrayList<>();
/*  27 */   public int modsBundlesSize = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public LanguageManager(String nTag) {
/*  32 */     if (nTag == null) {
/*  33 */       nTag = "";
/*     */     }
/*     */     
/*  36 */     FileHandle fileHandle = FileManager.loadFile("game/languages/Bundle");
/*  37 */     Locale locale = new Locale(nTag);
/*     */     
/*  39 */     this.bundle = I18NBundle.createBundle(fileHandle, locale);
/*     */     
/*  41 */     initCivsBundle(nTag);
/*  42 */     initLoadingBundle(nTag);
/*     */     
/*  44 */     updateKeyOutput();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void initCivsBundle(String nTag) {
/*  49 */     FileHandle fileHandleCivs = FileManager.loadFile("game/languages/civilizations/Bundle");
/*     */     
/*  51 */     if (nTag != null && nTag.length() > 0) {
/*  52 */       if (FileManager.loadFile("game/languages/civilizations/Bundle_" + nTag + ".properties").exists()) {
/*  53 */         Locale localeCivs = new Locale(nTag);
/*  54 */         this.bundleCivs = I18NBundle.createBundle(fileHandleCivs, localeCivs);
/*     */       } else {
/*     */         
/*  57 */         Locale localeCivs = new Locale("");
/*  58 */         this.bundleCivs = I18NBundle.createBundle(fileHandleCivs, localeCivs);
/*     */       } 
/*     */     } else {
/*     */       
/*  62 */       Locale localeCivs = new Locale(nTag);
/*  63 */       this.bundleCivs = I18NBundle.createBundle(fileHandleCivs, localeCivs);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void initLoadingBundle(String nTag) {
/*  69 */     FileHandle fileHandleLoading = FileManager.loadFile("game/languages/loading/Bundle");
/*  70 */     Locale localeLoading = new Locale(nTag);
/*     */     
/*  72 */     this.bundleLoading = I18NBundle.createBundle(fileHandleLoading, localeLoading);
/*     */     
/*     */     try {
/*  75 */       this.iLoading_NumOfTexts = Integer.parseInt(getLoading("NumOfTexts"));
/*  76 */     } catch (Exception ex) {
/*  77 */       this.iLoading_NumOfTexts = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void loadModsLanguages(String nTag) {
/*     */     try {
/*  83 */       this.modsBundles.clear();
/*     */       int i;
/*  85 */       for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/*  86 */         if (Gdx.files.external((String)SteamManager.modsFolders.get(i) + "languages/Bundle" + "_" + nTag + ".properties").exists()) {
/*  87 */           FileHandle fileHandleCivs = Gdx.files.external((String)SteamManager.modsFolders.get(i) + "languages/Bundle");
/*  88 */           Locale localeCivs = new Locale(nTag);
/*  89 */           this.modsBundles.add(I18NBundle.createBundle(fileHandleCivs, localeCivs));
/*     */         }
/*  91 */         else if (Gdx.files.external((String)SteamManager.modsFolders.get(i) + "languages/Bundle" + ".properties").exists()) {
/*  92 */           FileHandle fileHandleCivs = Gdx.files.external((String)SteamManager.modsFolders.get(i) + "languages/Bundle");
/*  93 */           Locale localeCivs = new Locale("");
/*  94 */           this.modsBundles.add(I18NBundle.createBundle(fileHandleCivs, localeCivs));
/*     */         }
/*  96 */         else if (Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "languages/Bundle" + "_" + nTag + ".properties").exists()) {
/*  97 */           FileHandle fileHandleCivs = Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "languages/Bundle");
/*  98 */           Locale localeCivs = new Locale(nTag);
/*  99 */           this.modsBundles.add(I18NBundle.createBundle(fileHandleCivs, localeCivs));
/*     */         }
/* 101 */         else if (Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "languages/Bundle" + ".properties").exists()) {
/* 102 */           FileHandle fileHandleCivs = Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "languages/Bundle");
/* 103 */           Locale localeCivs = new Locale("");
/* 104 */           this.modsBundles.add(I18NBundle.createBundle(fileHandleCivs, localeCivs));
/*     */         } 
/*     */       } 
/*     */       
/* 108 */       for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/* 109 */         if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "languages/Bundle" + "_" + nTag + ".properties").exists()) {
/* 110 */           FileHandle fileHandleCivs = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "languages/Bundle");
/* 111 */           Locale localeCivs = new Locale(nTag);
/* 112 */           this.modsBundles.add(I18NBundle.createBundle(fileHandleCivs, localeCivs));
/*     */         }
/* 114 */         else if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "languages/Bundle" + ".properties").exists()) {
/* 115 */           FileHandle fileHandleCivs = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "languages/Bundle");
/* 116 */           Locale localeCivs = new Locale("");
/* 117 */           this.modsBundles.add(I18NBundle.createBundle(fileHandleCivs, localeCivs));
/*     */         } 
/*     */       } 
/* 120 */     } catch (Exception ex) {
/* 121 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 124 */     this.modsBundlesSize = this.modsBundles.size();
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
/*     */   public final void updateKeyOutput() {
/* 137 */     if (translationsKeysMode) {
/* 138 */       this.keyOutput = new KeyOutput()
/*     */         {
/*     */           public String get(String key) {
/* 141 */             return "[" + key + "]";
/*     */           }
/*     */ 
/*     */           
/*     */           public String get(String key, int iValue) {
/* 146 */             return "[" + key + "]";
/*     */           }
/*     */ 
/*     */           
/*     */           public String get(String key, String sValue) {
/* 151 */             return "[" + key + "]";
/*     */           }
/*     */ 
/*     */           
/*     */           public String get(String key, String sValue, String sValue2) {
/* 156 */             return "[" + key + "]";
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 161 */       this.keyOutput = new KeyOutput()
/*     */         {
/*     */           public String get(String key) {
/*     */             try {
/* 165 */               for (int i = 0; i < LanguageManager.this.modsBundlesSize; i++) {
/*     */                 try {
/* 167 */                   return ((I18NBundle)LanguageManager.this.modsBundles.get(i)).get(key);
/* 168 */                 } catch (Exception ex) {}
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 173 */               return LanguageManager.this.bundle.get(key);
/* 174 */             } catch (Exception ex) {
/*     */               
/* 176 */               return key;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public String get(String key, int iValue) {
/*     */             try {
/* 183 */               for (int i = 0; i < LanguageManager.this.modsBundlesSize; i++) {
/*     */                 try {
/* 185 */                   return ((I18NBundle)LanguageManager.this.modsBundles.get(i)).format(key, new Object[] { Integer.valueOf(iValue) });
/* 186 */                 } catch (Exception ex) {}
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 191 */               return LanguageManager.this.bundle.format(key, new Object[] { Integer.valueOf(iValue) });
/* 192 */             } catch (Exception ex) {
/*     */               
/* 194 */               return key;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public String get(String key, String sValue) {
/*     */             try {
/* 201 */               for (int i = 0; i < LanguageManager.this.modsBundlesSize; i++) {
/*     */                 try {
/* 203 */                   return ((I18NBundle)LanguageManager.this.modsBundles.get(i)).format(key, new Object[] { sValue });
/* 204 */                 } catch (Exception ex) {}
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 209 */               return LanguageManager.this.bundle.format(key, new Object[] { sValue });
/* 210 */             } catch (Exception ex) {
/*     */               
/* 212 */               return key;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public String get(String key, String sValue, String sValue2) {
/*     */             try {
/* 219 */               for (int i = 0; i < LanguageManager.this.modsBundlesSize; i++) {
/*     */                 try {
/* 221 */                   return ((I18NBundle)LanguageManager.this.modsBundles.get(i)).format(key, new Object[] { sValue, sValue2 });
/* 222 */                 } catch (Exception ex) {}
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 227 */               return LanguageManager.this.bundle.format(key, new Object[] { sValue, sValue2 });
/* 228 */             } catch (Exception ex) {
/*     */               
/* 230 */               return key;
/*     */             } 
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String get(String key) {
/* 239 */     return this.keyOutput.get(key);
/*     */   } static interface KeyOutput {
/*     */     String get(String param1String); String get(String param1String, int param1Int); String get(String param1String1, String param1String2); String get(String param1String1, String param1String2, String param1String3); }
/*     */   public String get(String key, int nValue) {
/* 243 */     return this.keyOutput.get(key, nValue);
/*     */   }
/*     */   
/*     */   public String get(String key, String nValue) {
/* 247 */     return this.keyOutput.get(key, nValue);
/*     */   }
/*     */   
/*     */   public String get(String key, String nValue, String nValue2) {
/* 251 */     return this.keyOutput.get(key, nValue, nValue2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCiv(String key) {
/*     */     try {
/* 258 */       if (key != null) {
/* 259 */         int i; for (i = 0; i < this.modsBundlesSize; i++) {
/*     */           try {
/* 261 */             return ((I18NBundle)this.modsBundles.get(i)).get(key);
/* 262 */           } catch (Exception ex) {}
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 267 */         for (i = 0; i < this.modsBundlesSize; i++) {
/*     */           try {
/* 269 */             if (key.indexOf('_') > 0) {
/*     */               try {
/* 271 */                 return ((I18NBundle)this.modsBundles.get(i)).get(key);
/* 272 */               } catch (Exception exception) {
/*     */ 
/*     */                 
/*     */                 try {
/*     */                   
/* 277 */                   return ((I18NBundle)this.modsBundles.get(i)).get(key.substring(0, key.indexOf('_')));
/* 278 */                 } catch (Exception exception1) {}
/*     */               }
/*     */             
/*     */             }
/* 282 */           } catch (Exception exr) {}
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 287 */         if (key.indexOf('_') > 0) {
/*     */           try {
/* 289 */             return this.bundleCivs.get(key);
/* 290 */           } catch (Exception exception) {
/*     */ 
/*     */             
/*     */             try {
/*     */               
/* 295 */               return this.bundleCivs.get(key.substring(0, key.indexOf('_')));
/* 296 */             } catch (Exception exception1) {}
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 301 */           return this.bundleCivs.get(key);
/*     */         } 
/*     */       } 
/* 304 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 309 */       Game.LoadCivilizationData tCiv = Game.loadCivilization(key);
/*     */       
/* 311 */       if (tCiv.Name != null && tCiv.Name.length() > 0) {
/* 312 */         return tCiv.Name;
/*     */       }
/* 314 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 318 */     return key;
/*     */   }
/*     */   
/*     */   public String getLoading(String key) {
/*     */     try {
/* 323 */       for (int i = 0; i < this.modsBundlesSize; i++) {
/*     */         try {
/* 325 */           return ((I18NBundle)this.modsBundles.get(i)).format(key, new Object[0]);
/* 326 */         } catch (Exception ex) {}
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 331 */       return this.bundleLoading.format(key, new Object[0]);
/* 332 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 336 */       return "";
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void dispose() {
/* 342 */     this.bundle = null;
/* 343 */     this.bundleCivs = null;
/* 344 */     this.bundleLoading = null;
/* 345 */     this.iLoading_NumOfTexts = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\LanguageManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */