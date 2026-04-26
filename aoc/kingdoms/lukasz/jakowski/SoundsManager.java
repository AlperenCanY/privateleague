/*      */ package aoc.kingdoms.lukasz.jakowski;
/*      */ 
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.audio.Music;
/*      */ import com.badlogic.gdx.audio.Sound;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Random;
/*      */ 
/*      */ 
/*      */ public class SoundsManager
/*      */ {
/*   15 */   public static float masterVolume = 1.0F;
/*   16 */   public static float musicVolume = 0.4F;
/*   17 */   public static float soundsVolume = 0.2F;
/*   18 */   public static float ambienceVolume = 0.2F;
/*      */   
/*   20 */   public static float PERC_VOLUME_SELECT_PROVINCE = 0.95F;
/*   21 */   public static float PERC_VOLUME_KEYBOARD = 0.9F;
/*      */   
/*      */   public List<String> lTitles;
/*      */   
/*      */   public List<String> lTitlesWar;
/*      */   
/*   27 */   public Music currentMusic = null;
/*   28 */   public int iCurrentMusicID = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isWarMusicPlaying = false;
/*      */ 
/*      */   
/*      */   public List<Sound> lSounds;
/*      */ 
/*      */   
/*   38 */   public List<Sound> lSoundsRandom = new ArrayList<>();
/*   39 */   public int soundsRandomSize = 0; public long SOUNDS_RANDOM_TIME; public static int SOUND_CLICK_MAIN; public static int SOUND_CLICK_MAIN2; public static int SOUND_CLICK2; public static int SOUND_CLICK3; public static int SOUND_CLICK_PAGE; public static int SOUND_CLICK_PAGE_1; public static int SOUND_PROVINCE; public static int SOUND_BATTLE; public static int SOUND_BATTLE2; public static int SOUND_NUKE; public static int SOUND_NUKE2; public static int SOUND_CLICK_WAR; public static int SOUND_FORMABLE; public static int SOUND_HOVER_0; public static int SOUND_HOVER_1; public static int SOUND_HOVER_2; public static int SOUND_HOVER_3;
/*      */   public static int SOUND_HOVER_4;
/*      */   public static int SOUND_HOVER_5;
/*      */   public static int SOUND_HOVER_6;
/*      */   public static int SOUND_HOVER_7;
/*      */   
/*      */   public static final String getFileExtension() {
/*   46 */     return CFG.isiOS ? "mp3" : "ogg";
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int SOUND_HOVER_8;
/*      */ 
/*      */   
/*      */   public static int SOUND_SELECTED_ARMY_0;
/*      */ 
/*      */   
/*      */   public static int SOUND_SELECTED_ARMY_1;
/*      */ 
/*      */   
/*      */   public static int SOUND_RECRUIT_ARMY_0;
/*      */ 
/*      */   
/*      */   public static int SOUND_RECRUIT_ARMY_1;
/*      */ 
/*      */   
/*      */   public static int SOUND_RECRUIT_CANCEL;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_0;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_1;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_2;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_3;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_4;
/*      */ 
/*      */   
/*      */   public static int TAB_0;
/*      */ 
/*      */   
/*      */   public static int TAB_1;
/*      */ 
/*      */   
/*      */   public static int SOUND_WAR_END;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_LEVEL_0;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_LEVEL_1;
/*      */ 
/*      */   
/*      */   public static int SOUND_GOLD_LEVEL_2;
/*      */ 
/*      */   
/*      */   public static int SOUND_COIN_0;
/*      */ 
/*      */   
/*      */   public static int SOUND_COIN_1;
/*      */ 
/*      */   
/*      */   public static int SOUND_COIN_2;
/*      */   
/*      */   public static int SOUND_PLAY_NEW_GAME;
/*      */   
/*      */   public static int SOUND_CREATE_ARMY;
/*      */   
/*      */   public static int SOUND_ECONOMY_0;
/*      */   
/*      */   public static int SOUND_ECONOMY_1;
/*      */   
/*      */   public static int SOUND_INFRASTRUCTURE;
/*      */   
/*      */   public static int SOUND_INFRASTRUCTURE_1;
/*      */   
/*      */   public static int SOUND_INCREASE_MANPOWER;
/*      */   
/*      */   public static int SOUND_INCREASE_MANPOWER2;
/*      */   
/*      */   public static int SOUND_CORES;
/*      */   
/*      */   public static int SOUND_GROWTH_RATE;
/*      */   
/*      */   public static int SOUND_GROWTH_RATE2;
/*      */   
/*      */   public static int SOUND_ADVANTAGE0;
/*      */   
/*      */   public static int SOUND_ADVANTAGE1;
/*      */   
/*      */   public static int SOUND_ADVANTAGE2;
/*      */   
/*      */   public static int SOUND_CLICK_TOP;
/*      */   
/*      */   public static int SOUND_LOAN;
/*      */   
/*      */   public static int SOUND_LOAN_REPAY;
/*      */   
/*      */   public static int MOVE_0;
/*      */   
/*      */   public static int MOVE_1;
/*      */   
/*      */   public static int MOVE_2;
/*      */   
/*      */   public static int MOVE_3;
/*      */   
/*      */   public static int MOVE_4;
/*      */   
/*      */   public static int MOVE_SEA_0;
/*      */   
/*      */   public static int MOVE_SEA_1;
/*      */   
/*      */   public static int LEGACY_0;
/*      */   
/*      */   public static int LEGACY_1;
/*      */   
/*      */   public static int LEGACY_2;
/*      */   
/*      */   public static int TECHNOLOGY;
/*      */   
/*      */   public static int TECHNOLOGY_CLICK;
/*      */   
/*      */   public static int ARMY_CLICK;
/*      */   
/*      */   public static int GENERALS_CLICK;
/*      */   
/*      */   public static int MAP_MODE0;
/*      */   
/*      */   public static int MAP_MODE1;
/*      */   
/*      */   public static int PLAY;
/*      */   
/*      */   public static int FLAG_CLICK;
/*      */   
/*      */   public static int BUDGET_CLICK;
/*      */   
/*      */   public static int CIV_OPTIONS_CLICK;
/*      */   
/*      */   public static int CIV_OPTIONS_CLICK1;
/*      */   
/*      */   public static int BUILD0;
/*      */   
/*      */   public static int BUILD1;
/*      */   
/*      */   public static int WAR;
/*      */   
/*      */   public static int SIEGE;
/*      */   
/*      */   public static int DIPLOMACY0;
/*      */   
/*      */   public static int DIPLOMACY1;
/*      */   
/*      */   public static int DIPLOMACY_CLICK;
/*      */   
/*      */   public static int INFO_BOX;
/*      */   
/*      */   public static int EVENT;
/*      */   
/*      */   public static int EVENT_INFO;
/*      */   
/*      */   public long WAR_MUSIC_LAST_TIME_PLAYED;
/*      */ 
/*      */   
/*      */   public final void loadSounds() {
/*  210 */     SOUND_BATTLE = addSoundSFX("battle." + getFileExtension());
/*  211 */     SOUND_BATTLE2 = addSoundSFX("battle2." + getFileExtension());
/*      */     
/*  213 */     SOUND_NUKE = addSound("nuke." + getFileExtension());
/*      */ 
/*      */     
/*  216 */     PLAY = addSoundSFX("play." + getFileExtension());
/*      */     
/*  218 */     SOUND_SELECTED_ARMY_0 = addSoundSFX("selectedArmy0." + getFileExtension());
/*  219 */     SOUND_SELECTED_ARMY_1 = addSoundSFX("selectedArmy1." + getFileExtension());
/*      */     
/*  221 */     SOUND_RECRUIT_ARMY_0 = addSoundSFX("recruitArmy0." + getFileExtension());
/*  222 */     SOUND_RECRUIT_ARMY_1 = addSoundSFX("recruitArmy1." + getFileExtension());
/*      */     
/*  224 */     SOUND_RECRUIT_CANCEL = addSoundSFX("recruitArmyCancel." + getFileExtension());
/*      */     
/*  226 */     SOUND_CORES = addSoundSFX("cores." + getFileExtension());
/*      */     
/*  228 */     SOUND_GOLD_0 = addSoundSFX("gold0." + getFileExtension());
/*  229 */     SOUND_GOLD_1 = addSoundSFX("gold1." + getFileExtension());
/*  230 */     SOUND_GOLD_2 = addSoundSFX("gold2." + getFileExtension());
/*  231 */     SOUND_GOLD_3 = addSoundSFX("gold3." + getFileExtension());
/*  232 */     SOUND_GOLD_4 = addSoundSFX("gold4." + getFileExtension());
/*      */     
/*  234 */     TAB_0 = addSoundSFX("tab0." + getFileExtension());
/*  235 */     TAB_1 = addSoundSFX("tab1." + getFileExtension());
/*      */     
/*  237 */     SOUND_GOLD_LEVEL_0 = addSoundSFX("goldLevel0." + getFileExtension());
/*  238 */     SOUND_GOLD_LEVEL_1 = addSoundSFX("goldLevel1." + getFileExtension());
/*  239 */     SOUND_GOLD_LEVEL_2 = addSoundSFX("goldLevel2." + getFileExtension());
/*      */     
/*  241 */     SOUND_COIN_0 = addSoundSFX("coin0." + getFileExtension());
/*  242 */     SOUND_COIN_1 = addSoundSFX("coin1." + getFileExtension());
/*  243 */     SOUND_COIN_2 = addSoundSFX("coin2." + getFileExtension());
/*      */     
/*  245 */     SOUND_CREATE_ARMY = addSoundSFX("createArmy." + getFileExtension());
/*      */     
/*  247 */     SOUND_CLICK_WAR = addSoundSFX("clickWar." + getFileExtension());
/*  248 */     SOUND_FORMABLE = addSoundSFX("formable." + getFileExtension());
/*      */     
/*  250 */     SOUND_INFRASTRUCTURE = addSoundSFX("infrastructure." + getFileExtension());
/*  251 */     SOUND_INFRASTRUCTURE_1 = addSoundSFX("infrastructure1." + getFileExtension());
/*      */     
/*  253 */     SOUND_ECONOMY_0 = addSoundSFX("economy0." + getFileExtension());
/*  254 */     SOUND_ECONOMY_1 = addSoundSFX("economy1." + getFileExtension());
/*      */     
/*  256 */     SOUND_INCREASE_MANPOWER = addSoundSFX("increaseManpower." + getFileExtension());
/*  257 */     SOUND_INCREASE_MANPOWER2 = addSoundSFX("increaseManpower2." + getFileExtension());
/*      */     
/*  259 */     SOUND_GROWTH_RATE = addSoundSFX("growthRate." + getFileExtension());
/*  260 */     SOUND_GROWTH_RATE2 = addSoundSFX("growthRate2." + getFileExtension());
/*      */     
/*  262 */     SOUND_ADVANTAGE0 = addSoundSFX("advantage0." + getFileExtension());
/*  263 */     SOUND_ADVANTAGE1 = addSoundSFX("advantage1." + getFileExtension());
/*  264 */     SOUND_ADVANTAGE2 = addSoundSFX("advantage2." + getFileExtension());
/*      */     
/*  266 */     SOUND_CLICK_TOP = addSoundSFX("clickTop." + getFileExtension());
/*      */     
/*  268 */     EVENT = addSoundSFX("event." + getFileExtension());
/*  269 */     EVENT_INFO = addSoundSFX("eventInfo2." + getFileExtension());
/*      */     
/*  271 */     SOUND_LOAN = addSoundSFX("loan." + getFileExtension());
/*  272 */     SOUND_LOAN_REPAY = addSoundSFX("loanRepay." + getFileExtension());
/*      */     
/*  274 */     MOVE_0 = addSoundSFX("move0." + getFileExtension());
/*  275 */     MOVE_1 = addSoundSFX("move1." + getFileExtension());
/*  276 */     MOVE_2 = addSoundSFX("move2." + getFileExtension());
/*  277 */     MOVE_3 = addSoundSFX("move3." + getFileExtension());
/*  278 */     MOVE_4 = addSoundSFX("move4." + getFileExtension());
/*      */     
/*  280 */     MOVE_SEA_0 = addSoundSFX("moveSea." + getFileExtension());
/*  281 */     MOVE_SEA_1 = addSoundSFX("moveSea1." + getFileExtension());
/*      */     
/*  283 */     SOUND_WAR_END = addSoundSFX("warEnd." + getFileExtension());
/*      */     
/*  285 */     SOUND_PLAY_NEW_GAME = addSoundSFX("playNewGame." + getFileExtension());
/*      */     
/*  287 */     LEGACY_0 = addSoundSFX("legacy0." + getFileExtension());
/*  288 */     LEGACY_1 = addSoundSFX("legacy1." + getFileExtension());
/*  289 */     LEGACY_2 = addSoundSFX("legacy2." + getFileExtension());
/*      */     
/*  291 */     TECHNOLOGY = addSoundSFX("technology." + getFileExtension());
/*  292 */     TECHNOLOGY_CLICK = addSoundSFX("technologyClick." + getFileExtension());
/*      */     
/*  294 */     ARMY_CLICK = addSoundSFX("armyClick." + getFileExtension());
/*  295 */     GENERALS_CLICK = addSoundSFX("generals." + getFileExtension());
/*      */     
/*  297 */     MAP_MODE0 = addSoundSFX("mapMode0." + getFileExtension());
/*  298 */     MAP_MODE1 = addSoundSFX("mapMode1." + getFileExtension());
/*      */     
/*  300 */     BUILD0 = addSoundSFX("build." + getFileExtension());
/*  301 */     BUILD1 = addSoundSFX("build1." + getFileExtension());
/*      */     
/*  303 */     DIPLOMACY0 = addSoundSFX("diplomacy." + getFileExtension());
/*  304 */     DIPLOMACY1 = addSoundSFX("diplomacy1." + getFileExtension());
/*      */     
/*  306 */     DIPLOMACY_CLICK = addSoundSFX("diplomacyClick." + getFileExtension());
/*      */     
/*  308 */     WAR = addSoundSFX("war." + getFileExtension());
/*  309 */     SIEGE = addSoundSFX("siege." + getFileExtension());
/*      */     
/*  311 */     FLAG_CLICK = addSoundSFX("flagClick." + getFileExtension());
/*  312 */     BUDGET_CLICK = addSoundSFX("budgetClick." + getFileExtension());
/*      */     
/*  314 */     CIV_OPTIONS_CLICK = addSoundSFX("civOptionsClick." + getFileExtension());
/*  315 */     CIV_OPTIONS_CLICK1 = addSoundSFX("civOptionsClick1." + getFileExtension());
/*      */     
/*  317 */     INFO_BOX = addSoundSFX("infoBox." + getFileExtension());
/*      */     
/*  319 */     loadSFXRandom();
/*  320 */     this.SOUNDS_RANDOM_TIME = System.currentTimeMillis() + GameValues.inGame.SOUNDS_RANDOM_MIN + Game.oR.nextInt(GameValues.inGame.SOUNDS_RANDOM_RANDOM);
/*      */   }
/*      */   
/*      */   public final void loadSFXRandom() {
/*      */     try {
/*  325 */       FileHandle tempFileT = FileManager.loadFile("audio/random/list.txt");
/*  326 */       String[] split = tempFileT.readString().split(";");
/*      */       
/*  328 */       for (int i = 0; i < split.length; i++) {
/*  329 */         addSoundSFXRandom(split[i] + "." + getFileExtension());
/*      */       }
/*  331 */     } catch (GdxRuntimeException ex) {
/*  332 */       CFG.exceptionStack((Throwable)ex);
/*      */     } 
/*      */     
/*  335 */     this.soundsRandomSize = this.lSoundsRandom.size();
/*      */   }
/*      */   
/*      */   public final void loadMusic_List() {
/*      */     try {
/*  340 */       FileHandle tempFileT = FileManager.loadFile("audio/music/list.txt");
/*  341 */       String tempT = tempFileT.readString();
/*  342 */       String[] tagsSPLITED = tempT.split(";");
/*      */       
/*  344 */       for (int i = 0; i < tagsSPLITED.length; i++) {
/*  345 */         this.lTitles.add(tagsSPLITED[i]);
/*      */       }
/*  347 */     } catch (GdxRuntimeException ex) {
/*  348 */       CFG.LOG((Throwable)ex);
/*      */     } 
/*      */     
/*      */     try {
/*  352 */       FileHandle tempFileT = FileManager.loadFile("audio/music/listWar.txt");
/*  353 */       String tempT = tempFileT.readString();
/*  354 */       String[] tagsSPLITED = tempT.split(";");
/*      */       
/*  356 */       for (int i = 0; i < tagsSPLITED.length; i++) {
/*  357 */         this.lTitlesWar.add(tagsSPLITED[i]);
/*      */       }
/*  359 */     } catch (GdxRuntimeException ex) {
/*  360 */       CFG.LOG((Throwable)ex);
/*      */     } 
/*      */     
/*  363 */     randomizePlayList();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void randomizePlayList() {
/*  369 */     Random oR = new Random();
/*      */     
/*  371 */     List<String> tempList = new ArrayList<>();
/*      */     
/*  373 */     for (int i = 0; i < this.lTitles.size(); i++) {
/*  374 */       tempList.add(this.lTitles.get(i));
/*      */     }
/*      */     
/*  377 */     this.lTitles.clear();
/*      */     
/*  379 */     while (tempList.size() > 0) {
/*  380 */       int tempR = oR.nextInt(tempList.size());
/*      */       
/*  382 */       this.lTitles.add(tempList.get(tempR));
/*  383 */       tempList.remove(tempR);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadNextMusic() {
/*  388 */     disposeCurrentMusic();
/*      */     
/*  390 */     isWarMusicPlaying = false;
/*  391 */     this.iCurrentMusicID++;
/*      */     
/*  393 */     if (this.iCurrentMusicID >= this.lTitles.size()) {
/*  394 */       this.iCurrentMusicID = 0;
/*  395 */       randomizePlayList();
/*      */     } 
/*      */     
/*      */     try {
/*  399 */       if (FileManager.loadFile("audio/music/" + (String)this.lTitles.get(this.iCurrentMusicID) + getFileType()).exists()) {
/*  400 */         this.currentMusic = Gdx.audio.newMusic(FileManager.loadFile("audio/music/" + (String)this.lTitles.get(this.iCurrentMusicID) + getFileType()));
/*      */         
/*  402 */         this.currentMusic.setLooping(false);
/*  403 */         this.currentMusic.play();
/*  404 */         this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */         
/*  406 */         this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener()
/*      */             {
/*      */               public void onCompletion(Music music) {
/*  409 */                 SoundsManager.this.loadNextMusic();
/*      */               }
/*      */             });
/*      */       }
/*  413 */       else if (Gdx.files.local("audio/music/" + (String)this.lTitles.get(this.iCurrentMusicID) + getFileType()).exists()) {
/*  414 */         this.currentMusic = Gdx.audio.newMusic(Gdx.files.local("audio/music/" + (String)this.lTitles.get(this.iCurrentMusicID) + getFileType()));
/*      */         
/*  416 */         this.currentMusic.setLooping(false);
/*  417 */         this.currentMusic.play();
/*  418 */         this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */         
/*  420 */         this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener()
/*      */             {
/*      */               public void onCompletion(Music music) {
/*  423 */                 SoundsManager.this.loadNextMusic();
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/*  428 */         this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener()
/*      */             {
/*      */               public void onCompletion(Music music) {}
/*      */             });
/*      */       } 
/*  433 */     } catch (Exception ex) {
/*  434 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadNextMusic(String fileName) {
/*      */     try {
/*  440 */       disposeCurrentMusic();
/*      */       
/*  442 */       isWarMusicPlaying = false;
/*  443 */       this.iCurrentMusicID++;
/*      */       
/*  445 */       if (this.iCurrentMusicID >= this.lTitles.size()) {
/*  446 */         this.iCurrentMusicID = 0;
/*  447 */         randomizePlayList();
/*      */       } 
/*      */       
/*      */       try {
/*  451 */         if (FileManager.loadFile("audio/music/" + fileName + getFileType()).exists()) {
/*  452 */           this.currentMusic = Gdx.audio.newMusic(FileManager.loadFile("audio/music/" + fileName + getFileType()));
/*      */           
/*  454 */           this.currentMusic.setLooping(false);
/*  455 */           this.currentMusic.play();
/*  456 */           this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */           
/*  458 */           this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener()
/*      */               {
/*      */                 public void onCompletion(Music music) {
/*  461 */                   SoundsManager.this.loadNextMusic();
/*      */                 }
/*      */               });
/*      */         }
/*  465 */         else if (Gdx.files.local("audio/music/" + fileName + getFileType()).exists()) {
/*  466 */           this.currentMusic = Gdx.audio.newMusic(Gdx.files.local("audio/music/" + fileName + getFileType()));
/*      */           
/*  468 */           this.currentMusic.setLooping(false);
/*  469 */           this.currentMusic.play();
/*  470 */           this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */           
/*  472 */           this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener()
/*      */               {
/*      */                 public void onCompletion(Music music) {
/*  475 */                   SoundsManager.this.loadNextMusic();
/*      */                 }
/*      */               });
/*      */         } else {
/*      */           
/*  480 */           this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener()
/*      */               {
/*      */                 public void onCompletion(Music music) {}
/*      */               });
/*      */         } 
/*  485 */       } catch (Exception ex) {
/*  486 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/*      */       return;
/*  490 */     } catch (Exception ex) {
/*  491 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/*  494 */       loadNextMusic();
/*      */       return;
/*      */     } 
/*      */   }
/*  498 */   public SoundsManager() { this.WAR_MUSIC_LAST_TIME_PLAYED = 0L;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  814 */     this.iHoverID = 0;
/*  815 */     this.hoverVolume = 0.5F;
/*      */     
/*  817 */     this.lHoverTime = 0L;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  881 */     this.iSelectArmy = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  905 */     this.lRecruitTime = 0L;
/*  906 */     this.iRecruitArmy = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  996 */     this.tabNum = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1018 */     this.iDiplomacyButton = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1040 */     this.iEconomy = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1069 */     this.iIncreaseManpower = 0; this.lTitles = new ArrayList<>(); this.lTitlesWar = new ArrayList<>(); this.lSounds = new ArrayList<>(); SOUND_CLICK_MAIN = addSoundSFX("click." + getFileExtension()); SOUND_CLICK_MAIN2 = addSoundSFX("click." + getFileExtension()); SOUND_CLICK2 = addSound("click2." + getFileExtension()); SOUND_CLICK3 = addSound("click3." + getFileExtension()); SOUND_CLICK_PAGE = addSound("click_page_0." + getFileExtension()); SOUND_CLICK_PAGE_1 = addSound("click_page_1." + getFileExtension()); SOUND_PROVINCE = addSoundSFX("clickProvince." + getFileExtension()); SOUND_HOVER_0 = addSoundSFX("hover0." + getFileExtension()); SOUND_HOVER_1 = addSoundSFX("hover1." + getFileExtension()); SOUND_HOVER_2 = addSoundSFX("hover2." + getFileExtension()); SOUND_HOVER_3 = addSoundSFX("hover3." + getFileExtension()); SOUND_HOVER_4 = addSoundSFX("hover4." + getFileExtension()); SOUND_HOVER_5 = addSoundSFX("hover5." + getFileExtension()); SOUND_HOVER_6 = addSoundSFX("hover6." + getFileExtension()); SOUND_HOVER_7 = addSoundSFX("hover7." + getFileExtension()); SOUND_HOVER_8 = addSoundSFX("hover8." + getFileExtension()); masterVolume = Game.settingsManager.VOLUME_MASTER; setSoundsVolume(Game.settingsManager.VOLUME_SOUNDS);
/*      */     setAmbienceVolume(Game.settingsManager.VOLUME_AMBIENCE);
/*      */     setMusicVolume(Game.settingsManager.VOLUME_MUSIC);
/* 1072 */     this.hoverVolume = Game.settingsManager.VOLUME_HOVER; } public int getClickIncreaseManpower() { switch (this.iIncreaseManpower++ % 2) {
/*      */       case 0:
/* 1074 */         return SOUND_INCREASE_MANPOWER;
/*      */     } 
/* 1076 */     return SOUND_INCREASE_MANPOWER2; }
/*      */ 
/*      */   
/*      */   public final void loadNextMusicWar() {
/*      */     if (GameValues.inGame.WAR_MUSIC_BREAK_BETWEEN_LAST_TIME_PLAYED >= 0) {
/*      */       return;
/*      */     }
/*      */     try {
/*      */       if (!isWarMusicPlaying && CFG.currentTimeMillis - this.WAR_MUSIC_LAST_TIME_PLAYED > GameValues.inGame.WAR_MUSIC_BREAK_BETWEEN_LAST_TIME_PLAYED) {
/*      */         disposeCurrentMusic();
/*      */         isWarMusicPlaying = true;
/*      */         this.WAR_MUSIC_LAST_TIME_PLAYED = CFG.currentTimeMillis;
/*      */         try {
/*      */           this.currentMusic = Gdx.audio.newMusic(FileManager.loadFile("audio/music/" + (String)this.lTitlesWar.get(Game.oR.nextInt(this.lTitlesWar.size())) + getFileType()));
/*      */           this.currentMusic.setLooping(false);
/*      */           this.currentMusic.play();
/*      */           this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */           this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener() {
/*      */                 public void onCompletion(Music music) {
/*      */                   SoundsManager.this.loadNextMusic();
/*      */                 }
/*      */               });
/*      */         } catch (GdxRuntimeException ex) {
/*      */           try {
/*      */             this.currentMusic = Gdx.audio.newMusic(Gdx.files.local("audio/music/" + (String)this.lTitles.get(this.iCurrentMusicID) + getFileType()));
/*      */             this.currentMusic.setLooping(false);
/*      */             this.currentMusic.play();
/*      */             this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */             this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener() {
/*      */                   public void onCompletion(Music music) {
/*      */                     SoundsManager.this.loadNextMusic();
/*      */                   }
/*      */                 });
/*      */           } catch (Exception exr) {
/*      */             CFG.exceptionStack(exr);
/*      */           } 
/*      */         } catch (Exception ex) {
/*      */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadNextMusic(String sTitle, int id) {
/*      */     disposeCurrentMusic();
/*      */     this.iCurrentMusicID = id;
/*      */     try {
/*      */       this.currentMusic = Gdx.audio.newMusic(FileManager.loadFile("audio/music/" + sTitle + getFileType()));
/*      */       this.currentMusic.setLooping(false);
/*      */       this.currentMusic.play();
/*      */       this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */       this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener() {
/*      */             public void onCompletion(Music music) {
/*      */               SoundsManager.this.loadNextMusic();
/*      */             }
/*      */           });
/*      */     } catch (GdxRuntimeException ex) {
/*      */       try {
/*      */         this.currentMusic = Gdx.audio.newMusic(Gdx.files.local("audio/music/" + (String)this.lTitles.get(this.iCurrentMusicID) + getFileType()));
/*      */         this.currentMusic.setLooping(false);
/*      */         this.currentMusic.play();
/*      */         this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */         this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener() {
/*      */               public void onCompletion(Music music) {
/*      */                 SoundsManager.this.loadNextMusic();
/*      */               }
/*      */             });
/*      */       } catch (Exception exr) {
/*      */         CFG.exceptionStack(exr);
/*      */       } 
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void playStartMusic() {
/*      */     try {
/*      */       disposeCurrentMusic();
/*      */       this.currentMusic = Gdx.audio.newMusic(FileManager.loadFile("audio/music/" + (String)this.lTitles.get(0) + getFileType()));
/*      */       this.currentMusic.setLooping(false);
/*      */       this.currentMusic.play();
/*      */       this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */       this.currentMusic.setOnCompletionListener(new Music.OnCompletionListener() {
/*      */             public void onCompletion(Music music) {
/*      */               SoundsManager.this.loadNextMusic();
/*      */             }
/*      */           });
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void disposeCurrentMusic() {
/*      */     if (this.currentMusic != null) {
/*      */       this.currentMusic.stop();
/*      */       this.currentMusic.dispose();
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getFileType() {
/*      */     return CFG.isIOS() ? ".mp3" : ".ogg";
/*      */   }
/*      */   
/*      */   public final int addSound(String fileName) {
/*      */     try {
/*      */       this.lSounds.add(Gdx.audio.newSound(FileManager.loadFile("audio/sounds/" + fileName)));
/*      */     } catch (GdxRuntimeException ex) {
/*      */       ex.printStackTrace();
/*      */       try {
/*      */         this.lSounds.add(Gdx.audio.newSound(Gdx.files.local("audio/sounds/" + fileName)));
/*      */       } catch (GdxRuntimeException exr) {
/*      */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*      */     return this.lSounds.size() - 1;
/*      */   }
/*      */   
/*      */   public final int addSoundSFX(String fileName) {
/*      */     try {
/*      */       this.lSounds.add(Gdx.audio.newSound(FileManager.loadFile("audio/sfx/" + fileName)));
/*      */     } catch (GdxRuntimeException ex) {
/*      */       ex.printStackTrace();
/*      */       try {
/*      */         this.lSounds.add(Gdx.audio.newSound(Gdx.files.local("audio/sfx/" + fileName)));
/*      */       } catch (GdxRuntimeException exr) {
/*      */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*      */     return this.lSounds.size() - 1;
/*      */   }
/*      */   
/*      */   public final int addSoundSFXRandom(String fileName) {
/*      */     try {
/*      */       this.lSoundsRandom.add(Gdx.audio.newSound(FileManager.loadFile("audio/random/" + fileName)));
/*      */     } catch (GdxRuntimeException ex) {
/*      */       ex.printStackTrace();
/*      */       try {
/*      */         this.lSoundsRandom.add(Gdx.audio.newSound(Gdx.files.local("audio/random/" + fileName)));
/*      */       } catch (GdxRuntimeException exr) {
/*      */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*      */     return this.lSoundsRandom.size() - 1;
/*      */   }
/*      */   
/*      */   public final void playSound(int id) {
/*      */     try {
/*      */       if (id >= 0)
/*      */         playSound(id, 1.0F); 
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void playSound(int id, float fPercOfVolume) {
/*      */     try {
/*      */       ((Sound)this.lSounds.get(id)).stop();
/*      */       ((Sound)this.lSounds.get(id)).play(soundsVolume * masterVolume * fPercOfVolume);
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void stopLegacySound() {
/*      */     try {
/*      */       ((Sound)this.lSounds.get(LEGACY_0)).stop();
/*      */       ((Sound)this.lSounds.get(LEGACY_1)).stop();
/*      */       ((Sound)this.lSounds.get(LEGACY_2)).stop();
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final String getCurrentMusicTittle() {
/*      */     return ((String)this.lTitles.get(this.iCurrentMusicID)).substring(0, (((String)this.lTitles.get(this.iCurrentMusicID)).indexOf("." + getFileExtension()) > 0) ? ((String)this.lTitles.get(this.iCurrentMusicID)).indexOf("." + getFileExtension()) : ((String)this.lTitles.get(this.iCurrentMusicID)).length()).replace("_", " ");
/*      */   }
/*      */   
/*      */   public final void setMusicVolume(float nMusicVolume) {
/*      */     
/*      */     musicVolume = nMusicVolume;
/*      */     try {
/*      */       if (this.currentMusic != null) {
/*      */         this.currentMusic.setVolume(musicVolume * masterVolume);
/*      */         if (musicVolume < 0.01F) {
/*      */           this.currentMusic.pause();
/*      */         } else if (!this.currentMusic.isPlaying()) {
/*      */           this.currentMusic.play();
/*      */         } 
/*      */       } 
/*      */     } catch (Exception exception) {}
/*      */   }
/*      */   
/*      */   public final float getMusicVolume() {
/*      */     return musicVolume;
/*      */   }
/*      */   
/*      */   public final void setSoundsVolume(float soundsVolume) {
/*      */     
/*      */     SoundsManager.soundsVolume = soundsVolume;
/*      */   }
/*      */   
/*      */   public final void setAmbienceVolume(float ambienceVolume) {
/*      */     
/*      */     SoundsManager.ambienceVolume = ambienceVolume;
/*      */   }
/*      */   
/*      */   public final float getSoundsVolume() {
/*      */     return soundsVolume;
/*      */   }
/*      */   
/*      */   public final float getSoundsVolumeMaster() {
/*      */     return soundsVolume * masterVolume;
/*      */   }
/*      */   
/*      */   public final void setMasterVolume(float masterVolume) {
/*      */     
/*      */     SoundsManager.masterVolume = masterVolume;
/*      */     setMusicVolume(getMusicVolume());
/*      */   }
/*      */   
/*      */   public final float getMasterVolume() {
/*      */     return masterVolume;
/*      */   }
/*      */   
/*      */   public final void dispose() {
/*      */     for (int i = 0; i < this.lSounds.size(); i++)
/*      */       ((Sound)this.lSounds.get(i)).dispose(); 
/*      */     this.currentMusic.dispose();
/*      */   }
/*      */   
/*      */   public static int iCivOptionsSound = 0;
/*      */   
/*      */   public static int getClickSound_CivOptions() {
/*      */     switch (iCivOptionsSound++ % 2) {
/*      */       case 0:
/*      */         return CIV_OPTIONS_CLICK;
/*      */     } 
/*      */     return CIV_OPTIONS_CLICK1;
/*      */   }
/*      */   
/*      */   public static int iGrowthRate = 0;
/*      */   public int iHoverID;
/*      */   public float hoverVolume;
/*      */   public long lHoverTime;
/*      */   public int iSelectArmy;
/*      */   public long lRecruitTime;
/*      */   public int iRecruitArmy;
/*      */   public int tabNum;
/*      */   public int iDiplomacyButton;
/*      */   public int iEconomy;
/*      */   public int iIncreaseManpower;
/*      */   
/*      */   public static int getGrowthRate() {
/*      */     switch (iGrowthRate++ % 2) {
/*      */       case 0:
/*      */         return SOUND_GROWTH_RATE;
/*      */     } 
/*      */     return SOUND_GROWTH_RATE2;
/*      */   }
/*      */   
/*      */   public void playHover() {
/*      */     if (CFG.currentTimeMillis - this.lHoverTime > 36L) {
/*      */       this.lHoverTime = CFG.currentTimeMillis;
/*      */     } else {
/*      */       return;
/*      */     } 
/*      */     switch (this.iHoverID++ % 2) {
/*      */       case 0:
/*      */         playSound(SOUND_HOVER_0, this.hoverVolume);
/*      */         return;
/*      */       case 1:
/*      */         playSound(SOUND_HOVER_1, this.hoverVolume);
/*      */         return;
/*      */       case 2:
/*      */         playSound(SOUND_HOVER_2, this.hoverVolume);
/*      */         return;
/*      */       case 3:
/*      */         playSound(SOUND_HOVER_3, this.hoverVolume);
/*      */         return;
/*      */       case 4:
/*      */         playSound(SOUND_HOVER_4, this.hoverVolume);
/*      */         return;
/*      */       case 5:
/*      */         playSound(SOUND_HOVER_5, this.hoverVolume);
/*      */         return;
/*      */       case 6:
/*      */         playSound(SOUND_HOVER_6, this.hoverVolume);
/*      */         return;
/*      */       case 7:
/*      */         playSound(SOUND_HOVER_7, this.hoverVolume);
/*      */         return;
/*      */     } 
/*      */     playSound(SOUND_HOVER_8, this.hoverVolume);
/*      */   }
/*      */   
/*      */   public void playRandomSounds() {
/*      */     try {
/*      */       if (this.SOUNDS_RANDOM_TIME < CFG.currentTimeMillis && this.soundsRandomSize > 0) {
/*      */         int id = Game.oR.nextInt(this.soundsRandomSize);
/*      */         ((Sound)this.lSoundsRandom.get(id)).stop();
/*      */         ((Sound)this.lSoundsRandom.get(id)).play(soundsVolume * masterVolume * 0.75F);
/*      */         updateSoundsRandomTime();
/*      */       } 
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void updateSoundsRandomTime() {
/*      */     this.SOUNDS_RANDOM_TIME = CFG.currentTimeMillis + GameValues.inGame.SOUNDS_RANDOM_MIN + Game.oR.nextInt(GameValues.inGame.SOUNDS_RANDOM_RANDOM);
/*      */   }
/*      */   
/*      */   public void playSelectedArmy() {
/*      */     switch (this.iSelectArmy++ % 2) {
/*      */       case 0:
/*      */         playSound(SOUND_SELECTED_ARMY_0);
/*      */         return;
/*      */     } 
/*      */     playSound(SOUND_SELECTED_ARMY_1);
/*      */   }
/*      */   
/*      */   public int getSelectedArmy() {
/*      */     switch (this.iSelectArmy++ % 2) {
/*      */       case 0:
/*      */         return SOUND_SELECTED_ARMY_0;
/*      */     } 
/*      */     return SOUND_SELECTED_ARMY_1;
/*      */   }
/*      */   
/*      */   public void playRecruitArmy() {
/*      */     if (CFG.currentTimeMillis - this.lRecruitTime > 250L) {
/*      */       this.lRecruitTime = CFG.currentTimeMillis;
/*      */     } else {
/*      */       return;
/*      */     } 
/*      */     switch (this.iRecruitArmy++ % 2) {
/*      */       case 0:
/*      */         playSound(SOUND_RECRUIT_ARMY_0);
/*      */         return;
/*      */     } 
/*      */     playSound(SOUND_RECRUIT_ARMY_1);
/*      */   }
/*      */   
/*      */   public int getRecruitArmy() {
/*      */     switch (this.iRecruitArmy++ % 2) {
/*      */       case 0:
/*      */         return SOUND_RECRUIT_ARMY_0;
/*      */     } 
/*      */     return SOUND_RECRUIT_ARMY_1;
/*      */   }
/*      */   
/*      */   public void playRecruitArmyCancel() {
/*      */     playSound(SOUND_RECRUIT_CANCEL);
/*      */   }
/*      */   
/*      */   public void playMove() {
/*      */     switch (Game.oR.nextInt(5)) {
/*      */       case 0:
/*      */         playSound(MOVE_0);
/*      */         return;
/*      */       case 1:
/*      */         playSound(MOVE_1);
/*      */         return;
/*      */       case 2:
/*      */         playSound(MOVE_2);
/*      */         return;
/*      */       case 3:
/*      */         playSound(MOVE_3);
/*      */         return;
/*      */     } 
/*      */     playSound(MOVE_4);
/*      */   }
/*      */   
/*      */   public void playGold() {
/*      */     switch (Game.oR.nextInt(5)) {
/*      */       case 0:
/*      */         playSound(SOUND_GOLD_0);
/*      */         return;
/*      */       case 1:
/*      */         playSound(SOUND_GOLD_1);
/*      */         return;
/*      */       case 2:
/*      */         playSound(SOUND_GOLD_2);
/*      */         return;
/*      */       case 3:
/*      */         playSound(SOUND_GOLD_3);
/*      */         return;
/*      */     } 
/*      */     playSound(SOUND_GOLD_4);
/*      */   }
/*      */   
/*      */   public int getGold() {
/*      */     switch (Game.oR.nextInt(5)) {
/*      */       case 0:
/*      */         return SOUND_GOLD_0;
/*      */       case 1:
/*      */         return SOUND_GOLD_1;
/*      */       case 2:
/*      */         return SOUND_GOLD_2;
/*      */       case 3:
/*      */         return SOUND_GOLD_3;
/*      */     } 
/*      */     return SOUND_GOLD_4;
/*      */   }
/*      */   
/*      */   public int getTab() {
/*      */     this.tabNum = (this.tabNum + 1) % 2;
/*      */     switch (this.tabNum % 2) {
/*      */       case 0:
/*      */         return TAB_0;
/*      */     } 
/*      */     return TAB_1;
/*      */   }
/*      */   
/*      */   public int getBuild() {
/*      */     switch (Game.oR.nextInt(2)) {
/*      */       case 0:
/*      */         return BUILD0;
/*      */     } 
/*      */     return BUILD1;
/*      */   }
/*      */   
/*      */   public int getDiplomacy() {
/*      */     switch (this.iDiplomacyButton++ % 2) {
/*      */       case 0:
/*      */         return DIPLOMACY0;
/*      */     } 
/*      */     return DIPLOMACY1;
/*      */   }
/*      */   
/*      */   public int getCoin() {
/*      */     switch (Game.oR.nextInt(5)) {
/*      */       case 0:
/*      */         return SOUND_COIN_0;
/*      */       case 1:
/*      */         return SOUND_COIN_1;
/*      */     } 
/*      */     return SOUND_COIN_2;
/*      */   }
/*      */   
/*      */   public int getEconomy() {
/*      */     switch (this.iEconomy++ % 2) {
/*      */       case 0:
/*      */         return SOUND_ECONOMY_0;
/*      */     } 
/*      */     return SOUND_ECONOMY_1;
/*      */   }
/*      */   
/*      */   public int getInfrastructure() {
/*      */     switch (Game.oR.nextInt(2)) {
/*      */       case 0:
/*      */         return SOUND_INFRASTRUCTURE;
/*      */     } 
/*      */     return SOUND_INFRASTRUCTURE_1;
/*      */   }
/*      */   
/*      */   public int getClickMain() {
/*      */     switch (Game.oR.nextInt(2)) {
/*      */       case 0:
/*      */         return SOUND_CLICK_MAIN;
/*      */     } 
/*      */     return SOUND_CLICK_MAIN2;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SoundsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
