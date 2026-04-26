/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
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
/*     */ public class GLVersion
/*     */ {
/*     */   private int majorVersion;
/*     */   private int minorVersion;
/*     */   private int releaseVersion;
/*     */   private final String vendorString;
/*     */   private final String rendererString;
/*     */   private final Type type;
/*  36 */   private final String TAG = "GLVersion";
/*     */   
/*     */   public GLVersion(Application.ApplicationType appType, String versionString, String vendorString, String rendererString) {
/*  39 */     if (appType == Application.ApplicationType.Android) { this.type = Type.GLES; }
/*  40 */     else if (appType == Application.ApplicationType.iOS) { this.type = Type.GLES; }
/*  41 */     else if (appType == Application.ApplicationType.Desktop) { this.type = Type.OpenGL; }
/*  42 */     else if (appType == Application.ApplicationType.Applet) { this.type = Type.OpenGL; }
/*  43 */     else if (appType == Application.ApplicationType.WebGL) { this.type = Type.WebGL; }
/*  44 */     else { this.type = Type.NONE; }
/*     */     
/*  46 */     if (this.type == Type.GLES) {
/*     */       
/*  48 */       extractVersion("OpenGL ES (\\d(\\.\\d){0,2})", versionString);
/*  49 */     } else if (this.type == Type.WebGL) {
/*     */       
/*  51 */       extractVersion("WebGL (\\d(\\.\\d){0,2})", versionString);
/*  52 */     } else if (this.type == Type.OpenGL) {
/*     */       
/*  54 */       extractVersion("(\\d(\\.\\d){0,2})", versionString);
/*     */     } else {
/*  56 */       this.majorVersion = -1;
/*  57 */       this.minorVersion = -1;
/*  58 */       this.releaseVersion = -1;
/*  59 */       vendorString = "";
/*  60 */       rendererString = "";
/*     */     } 
/*     */     
/*  63 */     this.vendorString = vendorString;
/*  64 */     this.rendererString = rendererString;
/*     */   }
/*     */   
/*     */   private void extractVersion(String patternString, String versionString) {
/*  68 */     Pattern pattern = Pattern.compile(patternString);
/*  69 */     Matcher matcher = pattern.matcher(versionString);
/*  70 */     boolean found = matcher.find();
/*  71 */     if (found) {
/*  72 */       String result = matcher.group(1);
/*  73 */       String[] resultSplit = result.split("\\.");
/*  74 */       this.majorVersion = parseInt(resultSplit[0], 2);
/*  75 */       this.minorVersion = (resultSplit.length < 2) ? 0 : parseInt(resultSplit[1], 0);
/*  76 */       this.releaseVersion = (resultSplit.length < 3) ? 0 : parseInt(resultSplit[2], 0);
/*     */     } else {
/*  78 */       Gdx.app.log("GLVersion", "Invalid version string: " + versionString);
/*  79 */       this.majorVersion = 2;
/*  80 */       this.minorVersion = 0;
/*  81 */       this.releaseVersion = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int parseInt(String v, int defaultValue) {
/*     */     try {
/*  88 */       return Integer.parseInt(v);
/*  89 */     } catch (NumberFormatException nfe) {
/*  90 */       Gdx.app.error("LibGDX GL", "Error parsing number: " + v + ", assuming: " + defaultValue);
/*  91 */       return defaultValue;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Type getType() {
/*  97 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMajorVersion() {
/* 102 */     return this.majorVersion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinorVersion() {
/* 107 */     return this.minorVersion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getReleaseVersion() {
/* 112 */     return this.releaseVersion;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getVendorString() {
/* 117 */     return this.vendorString;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRendererString() {
/* 123 */     return this.rendererString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isVersionEqualToOrHigher(int testMajorVersion, int testMinorVersion) {
/* 134 */     return (this.majorVersion > testMajorVersion || (this.majorVersion == testMajorVersion && this.minorVersion >= testMinorVersion));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDebugVersionString() {
/* 139 */     return "Type: " + this.type + "\nVersion: " + this.majorVersion + ":" + this.minorVersion + ":" + this.releaseVersion + "\nVendor: " + this.vendorString + "\nRenderer: " + this.rendererString;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public enum Type
/*     */   {
/* 146 */     OpenGL,
/* 147 */     GLES,
/* 148 */     WebGL,
/* 149 */     NONE;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\GLVersion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */