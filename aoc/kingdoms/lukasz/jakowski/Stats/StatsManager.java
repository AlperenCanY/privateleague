/*     */ package aoc.kingdoms.lukasz.jakowski.Stats;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StatsManager
/*     */ {
/*  17 */   public Stats civStats = new Stats("neu");
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadStats(String tag, boolean increaseGames) {
/*     */     try {
/*  23 */       if (FileManager.loadFile("statistics/" + tag + ".json").exists()) {
/*     */         try {
/*  25 */           FileHandle fileList = FileManager.loadFile("statistics/" + tag + ".json");
/*     */           
/*  27 */           Json json = new Json();
/*  28 */           this.civStats = (Stats)json.fromJson(Stats.class, fileList);
/*     */           
/*  30 */           if (increaseGames) {
/*  31 */             this.civStats.ga++;
/*     */           }
/*     */           return;
/*  34 */         } catch (Exception ex) {
/*  35 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*  38 */     } catch (Exception ex) {
/*  39 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  42 */     this.civStats = new Stats(tag);
/*     */   }
/*     */   
/*     */   public void saveStats() {
/*  46 */     if (Game.player.iCivID == 0 || Game.SPECTATOR_MODE || this.civStats.tg.equals("neu")) {
/*     */       return;
/*     */     }
/*     */     
/*  50 */     this.civStats.li = Math.max(this.civStats.li, (int)(Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth);
/*  51 */     this.civStats.lp = Math.max(this.civStats.lp, Game.getCiv(Game.player.iCivID).getNumOfProvinces());
/*     */     
/*  53 */     Json json = SaveManager.getJson();
/*  54 */     json.setElementType(LoadManager.ConfigJson.class, "Data", Stats.class);
/*     */     
/*  56 */     FileHandle file = FileManager.getSaveType("statistics/" + this.civStats.tg + ".json");
/*  57 */     file.writeString(json.toJson(this.civStats), false);
/*     */     
/*  59 */     saveStatsList();
/*     */   }
/*     */   
/*     */   private final void saveStatsList() {
/*  63 */     String tList = "";
/*     */     
/*  65 */     if (FileManager.loadFile("statistics/AoH.txt").exists()) {
/*  66 */       FileHandle file2 = FileManager.loadFile("statistics/AoH.txt");
/*     */       
/*  68 */       String tempTags = file2.readString();
/*  69 */       tList = tempTags;
/*     */       
/*  71 */       String[] tSplited = tempTags.split(";");
/*     */       
/*  73 */       boolean add = true;
/*     */       
/*  75 */       for (int i = 0, iSize = tSplited.length; i < iSize; i++) {
/*  76 */         if (tSplited[i].equals(this.civStats.tg)) {
/*  77 */           add = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*  82 */       if (add) {
/*  83 */         tList = tList + this.civStats.tg + ";";
/*     */       }
/*     */     } else {
/*     */       
/*  87 */       tList = tList + this.civStats.tg + ";";
/*     */     } 
/*     */     
/*  90 */     FileHandle fileSave = FileManager.getSaveType("statistics/AoH.txt");
/*  91 */     fileSave.writeString(tList, false);
/*     */   }
/*     */   
/*     */   public final List<Stats> loadAllStats() {
/*  95 */     List<Stats> out = new ArrayList<>();
/*     */     
/*  97 */     if (FileManager.loadFile("statistics/AoH.txt").exists()) {
/*  98 */       FileHandle file2 = FileManager.loadFile("statistics/AoH.txt");
/*     */       
/* 100 */       String tempTags = file2.readString();
/* 101 */       String[] tSplited = tempTags.split(";");
/*     */       
/* 103 */       for (int i = 0, iSize = tSplited.length; i < iSize; i++) {
/* 104 */         if (FileManager.loadFile("statistics/" + tSplited[i] + ".json").exists()) {
/*     */           try {
/* 106 */             FileHandle fileList = FileManager.loadFile("statistics/" + tSplited[i] + ".json");
/*     */             
/* 108 */             Json json = new Json();
/* 109 */             Stats loadedStats = (Stats)json.fromJson(Stats.class, fileList);
/*     */             
/* 111 */             if (loadedStats != null) {
/* 112 */               out.add(loadedStats);
/*     */             }
/* 114 */           } catch (Exception ex) {
/* 115 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 121 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Stats\StatsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */