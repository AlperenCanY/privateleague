/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Game_Ages
/*     */ {
/*  13 */   public List<Data_Ages> lAges = new ArrayList<>();
/*     */   
/*     */   public int iAgesSize;
/*     */   
/*     */   public String sBC;
/*     */ 
/*     */   
/*     */   public static class ConfigAgesData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Age;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Data_Ages
/*     */   {
/*     */     public String Name;
/*     */     
/*     */     public int AGE_BeginningYear;
/*     */     
/*     */     public int AGE_EndYear;
/*     */     
/*     */     public boolean ENABLE_NON_KINGS_IMG;
/*     */     
/*     */     public boolean FORCE_NON_KINGS_IMG;
/*     */     
/*     */     public int REGIMENT_SIZE;
/*     */     
/*     */     public int REGIMENTS_LIMIT_BASE_VALUE;
/*     */     
/*     */     public int POPULATION_GROWTH_PER_MONTH;
/*     */     
/*     */     public int[] FLAG_GROUP;
/*     */     
/*     */     public boolean FLAG_BELOW;
/*     */     
/*     */     public int OVER_IMAGE_ID;
/*     */     
/*     */     public int SHIP_GROUP;
/*     */     public int GAME_DAYS_PER_TURN;
/*     */     public boolean BATTLE_SOUND_2;
/*     */     public float DISEASE_CHANCE;
/*     */     public float RIVALS_DISTANCE;
/*     */     public boolean NEW_GAME_ADVANTAGES;
/*     */     public int CHARACTERS_EXTRA_LIFE_EXPECTANCY;
/*     */     public boolean VASSALS;
/*     */     public boolean UQ_UI;
/*     */     public int AI_CONQUER_OWN_VASSALS_IF_OVER;
/*     */   }
/*     */   
/*     */   public final void loadAges() {
/*     */     try {
/*  66 */       FileHandle fileList = FileManager.loadFile("game/Ages.json");
/*     */       
/*  68 */       String fileContent = fileList.readString();
/*  69 */       Json json = new Json();
/*     */       
/*  71 */       json.setElementType(ConfigAgesData.class, "Age", Data_Ages.class);
/*  72 */       ConfigAgesData data = new ConfigAgesData();
/*  73 */       data = (ConfigAgesData)json.fromJson(ConfigAgesData.class, fileContent);
/*     */       
/*  75 */       for (Object e : data.Age) {
/*  76 */         this.lAges.add((Data_Ages)e);
/*     */       }
/*     */       
/*  79 */       data = null;
/*  80 */     } catch (GdxRuntimeException ex) {
/*  81 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/*  84 */     this.sBC = Game.lang.get("BeforeChrist");
/*     */     
/*  86 */     this.iAgesSize = this.lAges.size();
/*     */     
/*  88 */     for (int i = 0; i < this.iAgesSize; i++) {
/*  89 */       ((Data_Ages)this.lAges.get(i)).Name = Game.lang.get(((Data_Ages)this.lAges.get(i)).Name);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void updateLanguage() {
/*  96 */     loadAges();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getYear(int nYear) {
/* 102 */     return (nYear < 0) ? ("" + -nYear + " " + getBC()) : ("" + nYear);
/*     */   }
/*     */   
/*     */   public final int getAgeOfYear(int nYear) {
/* 106 */     for (int i = 0; i < this.lAges.size() - 1; i++) {
/* 107 */       if (((Data_Ages)this.lAges.get(i)).AGE_BeginningYear <= nYear && ((Data_Ages)this.lAges.get(i)).AGE_EndYear >= nYear) {
/* 108 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 112 */     return this.lAges.size() - 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getAge_TurnDays(int nAgeID) {
/* 118 */     return (int)(((Data_Ages)this.lAges.get(nAgeID)).GAME_DAYS_PER_TURN * Game_Calendar.GAME_SPEED);
/*     */   }
/*     */   
/*     */   public final float getAge_DiseaseChance(int nAgeID) {
/* 122 */     return ((Data_Ages)this.lAges.get(nAgeID)).DISEASE_CHANCE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final String getBC() {
/* 128 */     return this.sBC;
/*     */   }
/*     */   
/*     */   protected final int getAgesSize() {
/* 132 */     return this.iAgesSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getVassal() {
/* 138 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 139 */       return "Vassal";
/*     */     }
/*     */     
/* 142 */     return "Puppet";
/*     */   }
/*     */   
/*     */   public static String getVassals() {
/* 146 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 147 */       return "Vassals";
/*     */     }
/*     */     
/* 150 */     return "PuppetStates";
/*     */   }
/*     */   
/*     */   public static String getManageVassals() {
/* 154 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 155 */       return "ManageVassals";
/*     */     }
/*     */     
/* 158 */     return "ManageSubjects";
/*     */   }
/*     */   
/*     */   public static String getLord() {
/* 162 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 163 */       return "Lord";
/*     */     }
/*     */     
/* 166 */     return "ControllingCivilization";
/*     */   }
/*     */   
/*     */   public static String getPlayAsAReleasedVassal() {
/* 170 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 171 */       return "PlayAsAReleasedVassal";
/*     */     }
/*     */     
/* 174 */     return "PlayAsReleasedCivilization";
/*     */   }
/*     */   
/*     */   public static String getLiberateAVassal() {
/* 178 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 179 */       return "LiberateAVassal";
/*     */     }
/*     */     
/* 182 */     return "LiberateCivilization";
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getReleaseAVassal() {
/* 187 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 188 */       return "ReleaseAVassal";
/*     */     }
/*     */     
/* 191 */     return "ReleasePuppetState";
/*     */   }
/*     */   
/*     */   public static String getDemandVassalization() {
/* 195 */     if (((Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).VASSALS) {
/* 196 */       return "DemandVassalization";
/*     */     }
/*     */     
/* 199 */     return "DemandPuppetState";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Game_Ages.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */