/*     */ package aoc.kingdoms.lukasz.jakowski.SaveLoad;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExportScenarioAsMod
/*     */ {
/*     */   public static void exportScenario(String tag) {
/*     */     try {
/*     */       try {
/*  17 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Details.json");
/*  18 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Details.json"));
/*  19 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  23 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Data.json");
/*  24 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Data.json"));
/*  25 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  29 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "DataProvinces.json");
/*  30 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "DataProvinces.json"));
/*  31 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  35 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "DataProvinces.json");
/*  36 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "DataProvinces.json"));
/*  37 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  41 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Cores.json");
/*  42 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Cores.json"));
/*  43 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  47 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Religions.json");
/*  48 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Religions.json"));
/*  49 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  53 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Characters.json");
/*  54 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Characters.json"));
/*  55 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  59 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Armies.json");
/*  60 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Armies.json"));
/*  61 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  65 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Buildings.json");
/*  66 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Buildings.json"));
/*  67 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/*  72 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Wasteland.txt");
/*  73 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Wasteland.txt"));
/*  74 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  78 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "preview.png");
/*  79 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "preview.png"));
/*  80 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/*  85 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "preview.png");
/*  86 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/logo.png"));
/*  87 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/*  92 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "previewSpecial.png");
/*  93 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "previewSpecial.png"));
/*  94 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/*  98 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Desc.txt");
/*  99 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Desc.txt"));
/* 100 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 105 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Relations.json");
/* 106 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Relations.json"));
/* 107 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*     */       try {
/* 111 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Alliances.json");
/* 112 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Alliances.json"));
/* 113 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 118 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Defensive.json");
/* 119 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Defensive.json"));
/* 120 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 125 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Truces.json");
/* 126 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Truces.json"));
/* 127 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 132 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "NonAggression.json");
/* 133 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "NonAggression.json"));
/*     */       }
/* 135 */       catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 140 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "MilitaryAccess.json");
/* 141 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "MilitaryAccess.json"));
/* 142 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 147 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Guarantee.json");
/* 148 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "Guarantee.json"));
/* 149 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 154 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "AlliancesSpecial.json");
/* 155 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "AlliancesSpecial.json"));
/* 156 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 161 */         FileHandle file = FileManager.loadFile("modsExamples/mod.txt");
/* 162 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/mod.txt"));
/* 163 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 168 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "descriptions/");
/* 169 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "descriptions/"));
/* 170 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 175 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "events/");
/* 176 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "events/"));
/* 177 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 182 */         FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "missions/");
/* 183 */         file.copyTo(FileManager.getSaveType("mods/" + tag + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tag + "/" + "missions/"));
/* 184 */       } catch (Exception exception) {}
/*     */ 
/*     */     
/*     */     }
/* 188 */     catch (Exception ex) {
/* 189 */       Game.menuManager.addToast_Error(Game.lang.get("Error"), Images.x);
/* 190 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\ExportScenarioAsMod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */