/*     */ package aoc.kingdoms.lukasz.jakowski.Missions;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.EventOption;
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MissionTree
/*     */ {
/*     */   public static final int MISSION_TYPE_ID = 999;
/*     */   public static final int MISSION_TYPE_ID_CIV = 1000;
/*  25 */   public static List<Mission> lMissions = new ArrayList<>();
/*  26 */   public static int iMissionsSize = 0;
/*     */   
/*  28 */   public static List<Image> missionImages = new ArrayList<>();
/*  29 */   public static List<String> missionImagesNames = new ArrayList<>();
/*     */   
/*  31 */   public static List<Image> missionImagesCivs = new ArrayList<>();
/*  32 */   public static List<String> missionImagesNamesCivs = new ArrayList<>();
/*     */   
/*     */   public static int iMissionWidth;
/*     */   
/*     */   public static int iMissionHeight;
/*     */ 
/*     */   
/*     */   public static final void loadMissions() {
/*     */     try {
/*  41 */       FileHandle fileList = FileManager.loadFile("game/missions/Missions.json");
/*     */       
/*  43 */       String fileContent = fileList.readString();
/*  44 */       Json json = new Json();
/*     */       
/*  46 */       json.setElementType(ConfigMissionsData.class, "Mission", Mission.class);
/*  47 */       ConfigMissionsData data = (ConfigMissionsData)json.fromJson(ConfigMissionsData.class, fileContent);
/*     */       
/*  49 */       for (Object e : data.Mission) {
/*     */         try {
/*  51 */           Mission mission = (Mission)e;
/*  52 */           mission.Name = Game.lang.get(mission.Name);
/*     */           
/*  54 */           FileHandle tempFileEvent = FileManager.loadFile("game/missions/missionsEvents/" + mission.MissionEvent);
/*  55 */           mission.event = EventsManager.loadEvent(999, tempFileEvent.readString().split("\\r?\\n"));
/*     */           
/*  57 */           lMissions.add(mission);
/*  58 */         } catch (Exception ex) {
/*  59 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */       
/*  63 */       data = null;
/*  64 */     } catch (GdxRuntimeException ex) {
/*  65 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*  67 */     iMissionsSize = lMissions.size();
/*     */     
/*  69 */     loadMissionsImages();
/*     */   }
/*     */   
/*     */   public static final void loadMissions_Civs() {
/*  73 */     disposeMissionImagesCivs();
/*     */     
/*  75 */     List<Integer> loadCivsImages = new ArrayList<>();
/*     */     
/*     */     try {
/*  78 */       for (int j = 1; j < Game.getCivsSize(); j++) {
/*  79 */         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + Game.getCiv(j).getCivTag() + ".json").exists() || FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + (Game.getCiv(j)).realTag + ".json").exists()) {
/*     */           try {
/*  81 */             FileHandle fileList; (Game.getCiv(j)).lMissions.clear();
/*  82 */             (Game.getCiv(j)).iMissionsSize = 0;
/*     */ 
/*     */ 
/*     */             
/*  86 */             if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + Game.getCiv(j).getCivTag() + ".json").exists()) {
/*  87 */               fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + Game.getCiv(j).getCivTag() + ".json");
/*     */             } else {
/*     */               
/*  90 */               fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + (Game.getCiv(j)).realTag + ".json");
/*     */             } 
/*     */             
/*  93 */             String fileContent = fileList.readString();
/*  94 */             Json json = new Json();
/*     */             
/*  96 */             json.setElementType(ConfigMissionsData.class, "Mission", Mission.class);
/*  97 */             ConfigMissionsData data = (ConfigMissionsData)json.fromJson(ConfigMissionsData.class, fileContent);
/*     */             
/*  99 */             for (Object e : data.Mission) {
/*     */               try {
/* 101 */                 FileHandle tempFileEvent; Mission mission = (Mission)e;
/* 102 */                 mission.Name = Game.lang.get(mission.Name);
/*     */ 
/*     */ 
/*     */                 
/* 106 */                 if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + "missionsEvents/" + mission.MissionEvent).exists()) {
/* 107 */                   tempFileEvent = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + "missionsEvents/" + mission.MissionEvent);
/*     */                 } else {
/*     */                   
/* 110 */                   tempFileEvent = FileManager.loadFile("game/missions/missionsEvents/" + mission.MissionEvent);
/*     */                 } 
/*     */                 
/* 113 */                 mission.event = EventsManager.loadEvent(999, tempFileEvent.readString().split("\\r?\\n"));
/*     */                 
/* 115 */                 (Game.getCiv(j)).lMissions.add(mission);
/* 116 */               } catch (Exception ex) {
/* 117 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */             } 
/*     */             
/* 121 */             data = null;
/* 122 */           } catch (GdxRuntimeException ex) {
/* 123 */             CFG.exceptionStack((Throwable)ex);
/*     */           } 
/*     */           
/* 126 */           loadCivsImages.add(Integer.valueOf(j));
/* 127 */           (Game.getCiv(j)).iMissionsSize = (Game.getCiv(j)).lMissions.size();
/*     */         } 
/*     */       } 
/* 130 */     } catch (Exception ex) {
/* 131 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 134 */     for (int i = loadCivsImages.size() - 1; i >= 0; i--) {
/* 135 */       loadMissionsImagesCiv(((Integer)loadCivsImages.get(i)).intValue());
/*     */     }
/*     */     
/* 138 */     loadCivsImages.clear();
/*     */   }
/*     */   
/*     */   public static final void loadMissionsImages() {
/* 142 */     for (int i = 0; i < iMissionsSize; i++) {
/* 143 */       boolean addImage = true;
/*     */       
/* 145 */       for (int j = missionImagesNames.size() - 1; j >= 0; j--) {
/* 146 */         if (((String)missionImagesNames.get(j)).equals(((Mission)lMissions.get(i)).ImageName)) {
/* 147 */           ((Mission)lMissions.get(i)).ImageID = j;
/* 148 */           addImage = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 153 */       if (addImage) {
/* 154 */         if (FileManager.loadFile("game/missions/missionsImages/" + CFG.getRescouresPath_Short() + ((Mission)lMissions.get(i)).ImageName).exists()) {
/* 155 */           missionImages.add(new Image(ImageManager.loadTexture("game/missions/missionsImages/" + CFG.getRescouresPath_Short() + ((Mission)lMissions.get(i)).ImageName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } else {
/* 157 */           missionImages.add(new Image(ImageManager.loadTexture("game/missions/missionsImages/" + CFG.getRescouresPath_Short_H() + ((Mission)lMissions.get(i)).ImageName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } 
/*     */         
/* 160 */         missionImagesNames.add(((Mission)lMissions.get(i)).ImageName);
/* 161 */         ((Mission)lMissions.get(i)).ImageID = missionImages.size() - 1;
/*     */       } 
/*     */     } 
/*     */     
/* 165 */     iMissionWidth = ImageManager.getImage(Images.missionMask).getWidth();
/* 166 */     iMissionHeight = ImageManager.getImage(Images.missionMask).getHeight();
/*     */   }
/*     */   
/*     */   public static final void loadMissionsImagesCiv(int civID) {
/* 170 */     for (int i = 0; i < (Game.getCiv(civID)).iMissionsSize; i++) {
/* 171 */       boolean addImage = true;
/*     */       
/* 173 */       for (int j = missionImagesNamesCivs.size() - 1; j >= 0; j--) {
/* 174 */         if (((String)missionImagesNamesCivs.get(j)).equals(((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName)) {
/* 175 */           ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageID = j;
/* 176 */           addImage = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 181 */       if (addImage) {
/* 182 */         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + "missionsImages/" + CFG.getRescouresPath_Short() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName).exists()) {
/* 183 */           missionImagesCivs.add(new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + "missionsImages/" + CFG.getRescouresPath_Short() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         }
/* 185 */         else if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + "missionsImages/" + CFG.getRescouresPath_Short_H() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName).exists()) {
/* 186 */           missionImagesCivs.add(new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + EventsManager.loadScenarioEventsTag + "/" + "missions/" + "missionsImages/" + CFG.getRescouresPath_Short_H() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         }
/* 188 */         else if (FileManager.loadFile("game/missions/missionsImages/" + CFG.getRescouresPath_Short() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName).exists()) {
/* 189 */           missionImagesCivs.add(new Image(ImageManager.loadTexture("game/missions/missionsImages/" + CFG.getRescouresPath_Short() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } else {
/* 191 */           missionImagesCivs.add(new Image(ImageManager.loadTexture("game/missions/missionsImages/" + CFG.getRescouresPath_Short_H() + ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } 
/*     */         
/* 194 */         missionImagesNamesCivs.add(((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageName);
/* 195 */         ((Mission)(Game.getCiv(civID)).lMissions.get(i)).ImageID = missionImagesCivs.size() - 1;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void disposeMissionImagesCivs() {
/* 201 */     for (int i = missionImagesCivs.size() - 1; i >= 0; i--) {
/* 202 */       ((Image)missionImagesCivs.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 205 */     missionImagesNamesCivs.clear();
/* 206 */     missionImagesCivs.clear();
/*     */   }
/*     */   
/*     */   public static class ConfigMissionsData
/*     */   {
/*     */     public String Age_of_History;
/*     */     public ArrayList Mission;
/*     */   }
/*     */   
/*     */   public static final boolean haveUnlockedMission(int civID, int missionID) {
/* 216 */     return (Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)lMissions.get(missionID)).event.id);
/*     */   }
/*     */   
/*     */   public static final boolean haveUnlockedMission_Civ(int civID, int missionID) {
/* 220 */     return (Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).event.id);
/*     */   }
/*     */   
/*     */   public static final boolean canRunMission_PreviousMissions(int civID, int missionID) {
/* 224 */     if (((Mission)lMissions.get(missionID)).RequiredMission >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)lMissions.get(((Mission)lMissions.get(missionID)).RequiredMission)).event.id)) {
/* 225 */       return false;
/*     */     }
/*     */     
/* 228 */     if (((Mission)lMissions.get(missionID)).RequiredMission2 >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)lMissions.get(((Mission)lMissions.get(missionID)).RequiredMission2)).event.id)) {
/* 229 */       return false;
/*     */     }
/*     */     
/* 232 */     return true;
/*     */   }
/*     */   
/*     */   public static final boolean canRunMission_PreviousMissions_Civ(int civID, int missionID) {
/* 236 */     if (((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)(Game.getCiv(civID)).lMissions.get(((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission)).event.id)) {
/* 237 */       return false;
/*     */     }
/*     */     
/* 240 */     if (((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission2 >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)(Game.getCiv(civID)).lMissions.get(((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission2)).event.id)) {
/* 241 */       return false;
/*     */     }
/*     */     
/* 244 */     return true;
/*     */   }
/*     */   
/*     */   public static final boolean canRunMission(int civID, int missionID) {
/* 248 */     if (((Mission)lMissions.get(missionID)).RequiredMission >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)lMissions.get(((Mission)lMissions.get(missionID)).RequiredMission)).event.id)) {
/* 249 */       return false;
/*     */     }
/*     */     
/* 252 */     if (((Mission)lMissions.get(missionID)).RequiredMission2 >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)lMissions.get(((Mission)lMissions.get(missionID)).RequiredMission2)).event.id)) {
/* 253 */       return false;
/*     */     }
/*     */     
/* 256 */     if ((Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)lMissions.get(missionID)).event.id)) {
/* 257 */       return false;
/*     */     }
/*     */     
/* 260 */     return ((Mission)lMissions.get(missionID)).event.runTriggers(civID);
/*     */   }
/*     */   
/*     */   public static final boolean canRunMission_Civ(int civID, int missionID) {
/* 264 */     if (((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)(Game.getCiv(civID)).lMissions.get(((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission)).event.id)) {
/* 265 */       return false;
/*     */     }
/*     */     
/* 268 */     if (((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission2 >= 0 && !(Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)(Game.getCiv(civID)).lMissions.get(((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).RequiredMission2)).event.id)) {
/* 269 */       return false;
/*     */     }
/*     */     
/* 272 */     if ((Game.getCiv(civID)).eventsDataVariables.hasVariable(((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).event.id)) {
/* 273 */       return false;
/*     */     }
/*     */     
/* 276 */     return ((Mission)(Game.getCiv(civID)).lMissions.get(missionID)).event.runTriggers(civID);
/*     */   }
/*     */   
/*     */   public static final void runMission(int civID, int missionID) {
/* 280 */     Game.player.addActiveEvent(999, missionID, 0);
/*     */     
/* 282 */     Game.addSimpleTask(new Game.SimpleTask("" + ((Mission)lMissions.get(missionID)).event.id + 'ϧ', missionID)
/*     */         {
/*     */           public void update() {
/* 285 */             Game.menuManager.rebuildInGame_Right();
/*     */             
/* 287 */             Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
/*     */             
/* 289 */             Game.menuManager.rebuildInGame_Event(((Mission)MissionTree.lMissions.get(this.id)).event, 999, this.id);
/* 290 */             Game.soundsManager.playSound(SoundsManager.EVENT);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static final void runMission_Civ(int civID, int missionID) {
/* 296 */     Game.player.addActiveEvent(1000, missionID, 0);
/*     */     
/* 298 */     Game.addSimpleTask(new Game.SimpleTask("" + ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(missionID)).event.id + 'Ϩ', missionID)
/*     */         {
/*     */           public void update() {
/* 301 */             Game.menuManager.rebuildInGame_Right();
/*     */             
/* 303 */             Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
/*     */             
/* 305 */             Game.menuManager.rebuildInGame_Event(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.id)).event, 1000, this.id);
/* 306 */             Game.soundsManager.playSound(SoundsManager.EVENT);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static final void takeMissionDecision(int iCivID, int missionID, int optionID) {
/*     */     try {
/* 313 */       (Game.getCiv(iCivID)).eventsDataVariables.addVariable(((Mission)lMissions.get(missionID)).event.id);
/* 314 */     } catch (Exception ex) {
/* 315 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 319 */       ((EventOption)((Mission)lMissions.get(missionID)).event.options.get(optionID)).executeOutcome(iCivID);
/* 320 */     } catch (Exception ex) {
/* 321 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void takeMissionDecision_Civ(int iCivID, int missionID, int optionID) {
/*     */     try {
/* 327 */       (Game.getCiv(iCivID)).eventsDataVariables.addVariable(((Mission)(Game.getCiv(iCivID)).lMissions.get(missionID)).event.id);
/* 328 */     } catch (Exception ex) {
/* 329 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 333 */       ((EventOption)((Mission)(Game.getCiv(iCivID)).lMissions.get(missionID)).event.options.get(optionID)).executeOutcome(iCivID);
/* 334 */     } catch (Exception ex) {
/* 335 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Missions\MissionTree.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */