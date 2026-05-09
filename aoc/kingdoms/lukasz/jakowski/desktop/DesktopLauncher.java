/*     */ package aoc.kingdoms.lukasz.jakowski.desktop;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_Game;
/*     */ import com.badlogic.gdx.ApplicationListener;
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
/*     */ import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.FileWriter;
/*     */ import java.io.FileReader;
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
/*     */   public static void main(String[] arg) {
/*     */     Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
/*     */       public void uncaughtException(Thread thread, Throwable throwable) {
/*     */         DesktopLauncher.writeCrashLog("Uncaught exception on thread: " + thread.getName(), throwable);
/*     */       }
/*     */     });
/*  16 */     Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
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
/*  37 */     config.setTitle("Age of History 3");
/*     */     
/*  39 */     config.setWindowIcon(Files.FileType.Internal, new String[] { "gfx/icon/icon_16x16.png" });
/*  40 */     config.setWindowIcon(Files.FileType.Internal, new String[] { "gfx/icon/icon_32x32.png" });
/*  41 */     config.setWindowIcon(Files.FileType.Internal, new String[] { "gfx/icon/icon_128x128.png" });
/*     */     
/*  43 */     config.setResizable(false);
/*     */     
/*  45 */     int tWidth = -1;
/*  46 */     int tHeight = -1;
/*  47 */     boolean fullScreenMode = false;
/*     */     
/*  49 */     int tSamples = -1;
/*  50 */     boolean tVSync = true;
/*     */     
/*     */     try {
/*  53 */       FileReader fr = new FileReader("settings/Config.txt");
/*  54 */       BufferedReader bfr = new BufferedReader(fr);
/*  55 */       String sLine = "";
/*     */       
/*  57 */       while ((sLine = bfr.readLine()) != null) {
/*  58 */         String[] tempR = sLine.replace(";", "").split("=");
/*     */         try {
/*  60 */           if (tempR[0].equals("FULLSCREEN")) {
/*  61 */             fullScreenMode = Boolean.parseBoolean(tempR[1]); continue;
/*     */           } 
/*  63 */           if (tempR[0].equals("WIDTH")) {
/*  64 */             tWidth = Integer.parseInt(tempR[1]); continue;
/*     */           } 
/*  66 */           if (tempR[0].equals("HEIGHT")) {
/*  67 */             tHeight = Integer.parseInt(tempR[1]); continue;
/*     */           } 
/*  69 */           if (tempR[0].equals("ANTIALIASING")) {
/*  70 */             tSamples = Integer.parseInt(tempR[1]); continue;
/*     */           } 
/*  72 */           if (tempR[0].equals("VSYNC")) {
/*  73 */             tVSync = Boolean.parseBoolean(tempR[1]);
/*     */           }
/*  75 */         } catch (Exception ex) {
/*  76 */           tWidth = -1;
/*  77 */           tHeight = -1;
/*  78 */           fullScreenMode = true;
/*     */           
/*  80 */           tSamples = -1;
/*  81 */           tVSync = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*  86 */       fr.close();
/*  87 */       fr = null;
/*  88 */       bfr = null;
/*  89 */     } catch (IOException iOException) {}
/*     */ 
/*     */ 
/*     */     
/*  93 */     if (tWidth < 0 && tHeight < 0) {
/*  94 */       config.setFullscreenMode(Lwjgl3ApplicationConfiguration.getDisplayMode());
/*     */     } else {
/*     */       
/*  97 */       config.setWindowedMode(tWidth, tHeight);
/*     */       
/*  99 */       if (fullScreenMode) {
/* 100 */         config.setFullscreenMode(Lwjgl3ApplicationConfiguration.getDisplayMode());
/*     */       }
/*     */     } 
/*     */     
/* 104 */     config.useVsync(tVSync);
/*     */     
/* 106 */     config.setAudioConfig(32, 512, 18);
/*     */     
/*     */     try {
/* 108 */       new Lwjgl3Application((ApplicationListener)new AA_Game(), config);
/*     */     } catch (Throwable throwable) {
/*     */       writeCrashLog("Fatal crash in main thread", throwable);
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static synchronized void writeCrashLog(String context, Throwable throwable) {
/*     */     if (crashLogWriting) {
/*     */       return;
/*     */     }
/*     */     crashLogWriting = true;
/*     */     PrintWriter writer = null;
/*     */     try {
/*     */       writer = new PrintWriter(new FileWriter("league_crash.txt", false));
/*     */       writer.println("League crash report");
/*     */       writer.println("Time: " + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date()));
/*     */       writer.println("Context: " + context);
/*     */       writer.println("Java: " + System.getProperty("java.version"));
/*     */       writer.println("OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version") + " " + System.getProperty("os.arch"));
/*     */       writer.println("Working directory: " + System.getProperty("user.dir"));
/*     */       writer.println();
/*     */       throwable.printStackTrace(writer);
/*     */     } catch (Throwable ignored) {
/*     */     } finally {
/*     */       if (writer != null) {
/*     */         writer.close();
/*     */       }
/*     */       crashLogWriting = false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\desktop\DesktopLauncher.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
