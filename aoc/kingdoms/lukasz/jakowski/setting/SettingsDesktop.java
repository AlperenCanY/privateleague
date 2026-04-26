/*    */ package aoc.kingdoms.lukasz.jakowski.setting;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SettingsDesktop
/*    */ {
/*    */   public static boolean fullscreen = true;
/* 13 */   public static int iWidth = -1;
/* 14 */   public static int iHeight = -1;
/*    */ 
/*    */   
/*    */   public static boolean vSync = true;
/*    */ 
/*    */   
/*    */   public static final void readConfig() {
/*    */     try {
/* 22 */       if (Gdx.files.local("settings/Config.txt").exists()) {
/* 23 */         FileHandle file = Gdx.files.local("settings/Config.txt");
/* 24 */         String tempTags = file.readString();
/* 25 */         String[] tSplited = tempTags.replace("\n", "").split(";");
/*    */         
/* 27 */         for (int i = 0; i < tSplited.length; i++) {
/* 28 */           String[] tempR = tSplited[i].split("=");
/*    */           
/*    */           try {
/* 31 */             if (tempR[0].equals("FULLSCREEN")) {
/* 32 */               fullscreen = Boolean.parseBoolean(tempR[1]);
/*    */             }
/* 34 */             else if (tempR[0].equals("WIDTH")) {
/* 35 */               iWidth = Integer.parseInt(tempR[1]);
/*    */             }
/* 37 */             else if (tempR[0].equals("HEIGHT")) {
/* 38 */               iHeight = Integer.parseInt(tempR[1]);
/*    */             }
/* 40 */             else if (tempR[0].equals("VSYNC")) {
/* 41 */               vSync = Boolean.parseBoolean(tempR[1]);
/*    */             } 
/* 43 */           } catch (IndexOutOfBoundsException ex) {
/* 44 */             iWidth = -1;
/* 45 */             iHeight = -1;
/* 46 */             fullscreen = true;
/*    */             break;
/* 48 */           } catch (IllegalArgumentException ex) {
/* 49 */             iWidth = -1;
/* 50 */             iHeight = -1;
/* 51 */             fullscreen = true;
/*    */             break;
/*    */           } 
/*    */         } 
/*    */       } 
/* 56 */     } catch (Exception ex) {
/* 57 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static final void saveConfig() {
/* 62 */     FileHandle fileSave = FileManager.getSaveType("settings/Config.txt");
/*    */     
/* 64 */     fileSave.writeString("FULLSCREEN=" + fullscreen + ";\n", false);
/* 65 */     fileSave.writeString("WIDTH=" + iWidth + ";\n", true);
/* 66 */     fileSave.writeString("HEIGHT=" + iHeight + ";\n", true);
/* 67 */     fileSave.writeString("VSYNC=" + vSync + ";", true);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\setting\SettingsDesktop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */