/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMap_GenerateSuggestedCivilizations
/*     */   extends Menu
/*     */ {
/*  28 */   public int scenarioIDBefore = 0;
/*     */   
/*     */   public EditorMap_GenerateSuggestedCivilizations() {
/*  31 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  33 */     menuElements.add(new Text_Static(Game.lang.get("GenerateSuggestedCivilizations"), CFG.PADDING, CFG.PADDING));
/*     */     
/*  35 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     
/*  37 */     this.scenarioIDBefore = Game.scenarioID;
/*     */     
/*  39 */     Game.scenarioID = 0;
/*     */     
/*  41 */     (new Thread(new Runnable()
/*     */         {
/*     */           public void run() {
/*  44 */             Gdx.app.postRunnable(new Runnable()
/*     */                 {
/*     */                   public void run() {
/*  47 */                     EditorMap_GenerateSuggestedCivilizations.this.loadData();
/*     */                   }
/*     */                 });
/*     */           }
/*  51 */         })).start();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  57 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void loadData() {
/*  63 */     while (Game.scenarioID < Game.mapScenarios.SCENARIOS_SIZE) {
/*  64 */       build_SuggestedOwners();
/*  65 */       Game.scenarioID++;
/*     */     } 
/*     */     
/*  68 */     Game.scenarioID = this.scenarioIDBefore;
/*     */     
/*  70 */     Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */   }
/*     */   
/*     */   public void build_SuggestedOwners() {
/*     */     try {
/*  75 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Data.json");
/*     */       
/*  77 */       Json json = new Json();
/*  78 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/*  80 */       int tCivID = 1;
/*     */       
/*  82 */       for (JsonValue jValue : tempArrayData) {
/*  83 */         MapScenarios.ScenarioCivData tempData = (MapScenarios.ScenarioCivData)json.readValue(MapScenarios.ScenarioCivData.class, jValue);
/*     */         
/*  85 */         if (tempData.CPID >= 0) {
/*  86 */           if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + tempData.CPID + ".txt").exists()) {
/*  87 */             FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + tempData.CPID + ".txt");
/*  88 */             String sOwners = file.readString();
/*     */             
/*  90 */             String[] sRes = sOwners.split(";");
/*     */             
/*  92 */             boolean add = true;
/*     */             
/*  94 */             for (int a = 0; a < sRes.length; a++) {
/*  95 */               if (sRes[a].equals(tempData.CivTAG)) {
/*  96 */                 add = false;
/*     */               }
/*     */             } 
/*     */             
/* 100 */             if (add) {
/* 101 */               FileHandle fileHandle = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + tempData.CPID + ".txt");
/* 102 */               fileHandle.writeString(tempData.CivTAG + ";", true);
/*     */             } 
/*     */             continue;
/*     */           } 
/* 106 */           FileHandle fileWrite = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "suggestedCivilizations/" + tempData.CPID + ".txt");
/* 107 */           fileWrite.writeString(tempData.CivTAG + ";", false);
/*     */         }
/*     */       
/*     */       } 
/* 111 */     } catch (Exception ex) {
/* 112 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_GenerateSuggestedCivilizations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */