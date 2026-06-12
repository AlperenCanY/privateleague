/*     */ package aoc.kingdoms.lukasz.jakowski.desktop;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_Game;
/*     */ import com.badlogic.gdx.ApplicationListener;
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
/*     */ import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.FileReader;
/*     */ import java.io.FileWriter;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ public class DesktopLauncher
/*     */ {
/*     */   private static boolean crashLogWriting = false;
/*     */   
/*     */   public static void main(String[] paramArrayOfString) {
/*  22 */     Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
/*     */           public void uncaughtException(Thread param1Thread, Throwable param1Throwable) {
/*  24 */             DesktopLauncher.writeCrashLog("Uncaught exception on thread: " + param1Thread.getName(), param1Throwable);
/*     */           }
/*     */         });
/*  27 */     Lwjgl3ApplicationConfiguration lwjgl3ApplicationConfiguration = new Lwjgl3ApplicationConfiguration();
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
/*  48 */     lwjgl3ApplicationConfiguration.setTitle("Age of History 3");
/*     */     
/*  50 */     lwjgl3ApplicationConfiguration.setWindowIcon(Files.FileType.Internal, new String[] { "gfx/icon/icon_16x16.png" });
/*  51 */     lwjgl3ApplicationConfiguration.setWindowIcon(Files.FileType.Internal, new String[] { "gfx/icon/icon_32x32.png" });
/*  52 */     lwjgl3ApplicationConfiguration.setWindowIcon(Files.FileType.Internal, new String[] { "gfx/icon/icon_128x128.png" });
/*     */     
/*  54 */     lwjgl3ApplicationConfiguration.setResizable(false);
/*     */     
/*  56 */     int i = -1;
/*  57 */     int j = -1;
/*  58 */     boolean bool1 = false;
/*     */     
/*  60 */     int k = -1;
/*  61 */     boolean bool2 = true;
/*     */     
/*     */     try {
/*  64 */       FileReader fileReader = new FileReader("settings/Config.txt");
/*  65 */       BufferedReader bufferedReader = new BufferedReader(fileReader);
/*  66 */       String str = "";
/*     */       
/*  68 */       while ((str = bufferedReader.readLine()) != null) {
/*  69 */         String[] arrayOfString = str.replace(";", "").split("=");
/*     */         try {
/*  71 */           if (arrayOfString[0].equals("FULLSCREEN")) {
/*  72 */             bool1 = Boolean.parseBoolean(arrayOfString[1]); continue;
/*     */           } 
/*  74 */           if (arrayOfString[0].equals("WIDTH")) {
/*  75 */             i = Integer.parseInt(arrayOfString[1]); continue;
/*     */           } 
/*  77 */           if (arrayOfString[0].equals("HEIGHT")) {
/*  78 */             j = Integer.parseInt(arrayOfString[1]); continue;
/*     */           } 
/*  80 */           if (arrayOfString[0].equals("ANTIALIASING")) {
/*  81 */             k = Integer.parseInt(arrayOfString[1]); continue;
/*     */           } 
/*  83 */           if (arrayOfString[0].equals("VSYNC")) {
/*  84 */             bool2 = Boolean.parseBoolean(arrayOfString[1]);
/*     */           }
/*  86 */         } catch (Exception exception) {
/*  87 */           i = -1;
/*  88 */           j = -1;
/*  89 */           bool1 = true;
/*     */           
/*  91 */           k = -1;
/*  92 */           bool2 = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*  97 */       fileReader.close();
/*  98 */       fileReader = null;
/*  99 */       bufferedReader = null;
/* 100 */     } catch (IOException iOException) {}
/*     */ 
/*     */ 
/*     */     
/* 104 */     if (i < 0 && j < 0) {
/* 105 */       lwjgl3ApplicationConfiguration.setFullscreenMode(Lwjgl3ApplicationConfiguration.getDisplayMode());
/*     */     } else {
/*     */       
/* 108 */       lwjgl3ApplicationConfiguration.setWindowedMode(i, j);
/*     */       
/* 110 */       if (bool1) {
/* 111 */         lwjgl3ApplicationConfiguration.setFullscreenMode(Lwjgl3ApplicationConfiguration.getDisplayMode());
/*     */       }
/*     */     } 
/*     */     
/* 115 */     lwjgl3ApplicationConfiguration.useVsync(bool2);
/*     */     
/* 117 */     lwjgl3ApplicationConfiguration.setAudioConfig(32, 512, 18);
/*     */     
/*     */     try {
/* 120 */       new Lwjgl3Application((ApplicationListener)new AA_Game(), lwjgl3ApplicationConfiguration);
/* 121 */     } catch (Throwable throwable) {
/* 122 */       writeCrashLog("Fatal crash in main thread", throwable);
/* 123 */       throw throwable;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static synchronized void writeCrashLog(String paramString, Throwable paramThrowable) {
/* 128 */     if (crashLogWriting) {
/*     */       return;
/*     */     }
/* 131 */     crashLogWriting = true;
/* 132 */     PrintWriter printWriter = null;
/*     */     
/* 134 */     try { printWriter = new PrintWriter(new FileWriter("league_crash.txt", false));
/* 135 */       printWriter.println("League crash report");
/* 136 */       printWriter.println("Time: " + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date()));
/* 137 */       printWriter.println("Context: " + paramString);
/* 138 */       printWriter.println("Java: " + System.getProperty("java.version"));
/* 139 */       printWriter.println("OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version") + " " + System.getProperty("os.arch"));
/* 140 */       printWriter.println("Working directory: " + System.getProperty("user.dir"));
/* 141 */       printWriter.println();
/* 142 */       paramThrowable.printStackTrace(printWriter); }
/* 143 */     catch (Throwable throwable) {  }
/*     */     finally
/* 145 */     { if (printWriter != null) {
/* 146 */         printWriter.close();
/*     */       }
/* 148 */       crashLogWriting = false; }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\desktop\DesktopLauncher.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */