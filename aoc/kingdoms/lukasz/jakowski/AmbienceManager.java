/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.audio.Music;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AmbienceManager
/*     */ {
/*     */   public List<Music> lSounds;
/*  14 */   public long VOLUME_TIME = 2000L;
/*  15 */   public long VOLUME_TIME_DOWN = 1500L;
/*     */   
/*  17 */   public static List<Ambience> ambiences = new ArrayList<>();
/*     */   public static int lastPosX;
/*     */   public static int lastPosY;
/*     */   public static int lastProvinceID;
/*  21 */   public static int activeNew = -1, activeOld = -1;
/*     */   
/*     */   public class Ambience {
/*  24 */     public int id = 0;
/*     */     
/*  26 */     public long idSoundPlaying = 0L;
/*     */     
/*     */     public boolean startedPlaying = false;
/*     */     
/*     */     public boolean isPlaying = false;
/*     */     public boolean updateVolumeUP = true;
/*     */     public boolean updateTime = false;
/*  33 */     public long lTime = 0L;
/*     */     
/*     */     public Ambience(int id) {
/*  36 */       this.id = id;
/*     */     }
/*     */ 
/*     */     
/*     */     public final void update() {}
/*     */   }
/*     */ 
/*     */   
/*     */   public AmbienceManager() {
/*  45 */     this.lSounds = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public boolean loadAmbience() {
/*  49 */     return (CFG.isDesktop() || GameValues.value.MOBILE_LOAD_AMBIENCE);
/*     */   }
/*     */   
/*     */   public final void loadSounds() {
/*  53 */     if (loadAmbience()) {
/*  54 */       FileHandle tempFileT = FileManager.loadFile("audio/ambience/AoH.txt");
/*  55 */       String tempT = tempFileT.readString();
/*  56 */       String[] tList = tempT.split(";");
/*     */       
/*  58 */       for (int i = 0; i < tList.length; i++) {
/*  59 */         ambiences.add(new Ambience(addSoundSFX(tList[i] + "." + getFileExtension())));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void update() {
/*  65 */     if (!loadAmbience()) {
/*     */       return;
/*     */     }
/*     */     
/*     */     try {
/*  70 */       if (Game.mapScale.getCurrentScale() > GameValues.inGame.AMBIENCE_SCALE && (
/*  71 */         lastPosX != Game.mapCoords.getPosX() || lastPosY != Game.mapCoords.getPosY())) {
/*  72 */         lastPosX = Game.mapCoords.getPosX();
/*  73 */         lastPosY = Game.mapCoords.getPosY();
/*     */         
/*  75 */         if (lastProvinceID < 0 || !Game.setProvinceID_IsMouseOverAProvinceID((int)(-Game.mapCoords.getPosX() + (CFG.GAME_WIDTH / 2) / Game.mapScale.getCurrentScale()), (int)(-Game.mapCoords.getPosY() + (CFG.GAME_HEIGHT / 2) / Game.mapScale.getCurrentScale()), lastProvinceID)) {
/*     */ 
/*     */ 
/*     */           
/*  79 */           int nProvinceID = Game.setProvinceID_Point((int)(-Game.mapCoords.getPosX() + (CFG.GAME_WIDTH / 2) / Game.mapScale.getCurrentScale()), (int)(-Game.mapCoords.getPosY() + (CFG.GAME_HEIGHT / 2) / Game.mapScale.getCurrentScale()));
/*     */           
/*  81 */           if (nProvinceID != lastProvinceID && nProvinceID >= 0) {
/*  82 */             if (activeNew != ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(nProvinceID).getTerrainID())).Ambience) {
/*  83 */               if (activeOld < 0 && activeNew >= 0) {
/*  84 */                 activeOld = activeNew;
/*     */               }
/*  86 */               else if (activeNew >= 0) {
/*  87 */                 ((Ambience)ambiences.get(activeNew)).isPlaying = false;
/*  88 */                 ((Ambience)ambiences.get(activeNew)).isPlaying = false;
/*  89 */                 ((Ambience)ambiences.get(activeNew)).updateVolumeUP = false;
/*     */                 
/*  91 */                 ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).pause();
/*     */               } 
/*     */               
/*  94 */               activeNew = ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(nProvinceID).getTerrainID())).Ambience;
/*     */             } 
/*     */             
/*  97 */             lastProvinceID = nProvinceID;
/*     */             
/*  99 */             if (activeNew == activeOld) {
/* 100 */               activeOld = -1;
/*     */             }
/*     */           }
/*     */         
/*     */         } 
/*     */       } 
/* 106 */     } catch (Exception ex) {
/* 107 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 112 */       if (activeOld >= 0 && 
/* 113 */         ((Ambience)ambiences.get(activeOld)).isPlaying) {
/* 114 */         if (((Ambience)ambiences.get(activeOld)).updateTime) {
/* 115 */           ((Ambience)ambiences.get(activeOld)).updateTime = false;
/* 116 */           ((Ambience)ambiences.get(activeOld)).updateVolumeUP = true;
/* 117 */           ((Ambience)ambiences.get(activeOld)).lTime = CFG.currentTimeMillis;
/*     */         } 
/*     */         
/* 120 */         ((Music)this.lSounds.get(((Ambience)ambiences.get(activeOld)).id)).setVolume(SoundsManager.ambienceVolume * SoundsManager.masterVolume * Math.max(0.0F, 1.0F - (float)(CFG.currentTimeMillis - ((Ambience)ambiences.get(activeOld)).lTime) / (float)this.VOLUME_TIME_DOWN));
/*     */         
/* 122 */         if (CFG.currentTimeMillis - ((Ambience)ambiences.get(activeOld)).lTime > this.VOLUME_TIME) {
/* 123 */           ((Ambience)ambiences.get(activeOld)).isPlaying = false;
/* 124 */           ((Ambience)ambiences.get(activeOld)).isPlaying = false;
/* 125 */           ((Ambience)ambiences.get(activeOld)).updateVolumeUP = false;
/*     */           
/* 127 */           ((Music)this.lSounds.get(((Ambience)ambiences.get(activeOld)).id)).pause();
/*     */           
/* 129 */           activeOld = -1;
/*     */         }
/*     */       
/*     */       } 
/* 133 */     } catch (Exception ex) {
/* 134 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 138 */       if (activeNew >= 0) {
/* 139 */         if (Game.mapScale.getCurrentScale() > GameValues.inGame.AMBIENCE_SCALE) {
/* 140 */           if (!((Ambience)ambiences.get(activeNew)).startedPlaying) {
/* 141 */             ((Ambience)ambiences.get(activeNew)).startedPlaying = true;
/* 142 */             ((Ambience)ambiences.get(activeNew)).updateVolumeUP = true;
/*     */             
/* 144 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).setLooping(true);
/* 145 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).setVolume(0.0F);
/* 146 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).play();
/*     */             
/* 148 */             ((Ambience)ambiences.get(activeNew)).lTime = CFG.currentTimeMillis;
/*     */           }
/* 150 */           else if (!((Ambience)ambiences.get(activeNew)).isPlaying) {
/* 151 */             ((Ambience)ambiences.get(activeNew)).isPlaying = true;
/* 152 */             ((Ambience)ambiences.get(activeNew)).updateVolumeUP = true;
/*     */             
/* 154 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).play();
/* 155 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).setVolume(0.0F);
/*     */             
/* 157 */             ((Ambience)ambiences.get(activeNew)).lTime = CFG.currentTimeMillis;
/*     */           }
/* 159 */           else if (((Ambience)ambiences.get(activeNew)).updateVolumeUP) {
/* 160 */             if (CFG.currentTimeMillis - ((Ambience)ambiences.get(activeNew)).lTime > this.VOLUME_TIME) {
/* 161 */               ((Ambience)ambiences.get(activeNew)).updateVolumeUP = false;
/*     */             }
/*     */             
/* 164 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).setVolume(SoundsManager.ambienceVolume * SoundsManager.masterVolume * Math.min(1.0F, (float)(CFG.currentTimeMillis - ((Ambience)ambiences.get(activeNew)).lTime) / (float)this.VOLUME_TIME));
/*     */ 
/*     */             
/* 167 */             ((Ambience)ambiences.get(activeNew)).updateTime = true;
/*     */           }
/*     */         
/*     */         }
/* 171 */         else if (((Ambience)ambiences.get(activeNew)).isPlaying) {
/* 172 */           if (((Ambience)ambiences.get(activeNew)).updateTime) {
/* 173 */             ((Ambience)ambiences.get(activeNew)).updateTime = false;
/* 174 */             ((Ambience)ambiences.get(activeNew)).updateVolumeUP = true;
/* 175 */             ((Ambience)ambiences.get(activeNew)).lTime = CFG.currentTimeMillis;
/*     */           } 
/*     */           
/* 178 */           ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).setVolume(SoundsManager.ambienceVolume * SoundsManager.masterVolume * Math.max(0.0F, 1.0F - (float)(CFG.currentTimeMillis - ((Ambience)ambiences.get(activeNew)).lTime) / (float)this.VOLUME_TIME_DOWN));
/*     */           
/* 180 */           if (CFG.currentTimeMillis - ((Ambience)ambiences.get(activeNew)).lTime > this.VOLUME_TIME) {
/* 181 */             ((Ambience)ambiences.get(activeNew)).isPlaying = false;
/* 182 */             ((Ambience)ambiences.get(activeNew)).isPlaying = false;
/* 183 */             ((Ambience)ambiences.get(activeNew)).updateVolumeUP = false;
/*     */             
/* 185 */             ((Music)this.lSounds.get(((Ambience)ambiences.get(activeNew)).id)).pause();
/*     */             
/* 187 */             activeNew = -1;
/*     */           }
/*     */         
/*     */         } 
/*     */       }
/* 192 */     } catch (Exception ex) {
/* 193 */       CFG.exceptionStack(ex);
/*     */     } 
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
/*     */   public final int addSoundSFX(String fileName) {
/*     */     try {
/* 257 */       this.lSounds.add(Gdx.audio.newMusic(FileManager.loadFile("audio/ambience/" + fileName)));
/* 258 */     } catch (Exception ex) {
/* 259 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 262 */     return this.lSounds.size() - 1;
/*     */   }
/*     */   
/*     */   public static final String getFileExtension() {
/* 266 */     return CFG.isiOS ? "mp3" : "ogg";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AmbienceManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */