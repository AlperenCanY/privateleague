/*     */ package aoc.kingdoms.lukasz.jakowski.setting;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Map;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorder;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SettingsProvince
/*     */ {
/*     */   public static final boolean DOUBLE_BORDER_DEFAULT = true;
/*     */   public static final boolean CLOUDS_DEFAULT = true;
/*     */   public static final int MIN = 0;
/*     */   public static final int PROVINCE_BORDER_DEFAULT = 4;
/*     */   public static final int PROVINCE_FLAGS_DEFAULT = 2;
/*     */   public static final int MAX = 5;
/*     */   public static final int PROVINCE_NAMES_DEFAULT = 2;
/*     */   public static final int CIV_NAMES_DEFAULT = 2;
/*     */   public static final boolean PROVINCE_CITIES_DEFAULT = true;
/*     */   public static final float PROVINCE_ALPHA_DEFAULT = 0.3137255F;
/*     */   public static final float PROVINCE_ALPHA_WASTELAND_DEFAULT = 0.3F;
/*     */   public static final float CIV_NAMES_TEXT_ALPHA_DEFAULT = 0.5F;
/*     */   public static final float PROVINCE_NAMES_ALPHA_DEFAULT = 0.45F;
/*     */   public static final float PROVINCE_OCCUPIED_ALPHA_EXTRA_DEFAULT = 0.25F;
/*  37 */   public static ValuesProvinceBorder value = new ValuesProvinceBorder(); public static final int PROVINCE_NAMES_LOW = 1;
/*     */   
/*     */   public static final void init(int settings) {
/*  40 */     Json json = new Json();
/*  41 */     FileHandle file = FileManager.loadFile(getFile(settings));
/*  42 */     value = (ValuesProvinceBorder)json.fromJson(ValuesProvinceBorder.class, file);
/*     */     
/*  44 */     ProvinceBorder.updateDrawCivBorder();
/*     */   }
/*     */   
/*     */   private static String getFile(int settings) {
/*  48 */     switch (settings) { case 0: case 1:
/*     */       case 2:
/*  50 */         return "game//settings/ProvinceBorder_Low.json";
/*     */       case 4:
/*  52 */         return "game//settings/ProvinceBorder_High.json";
/*     */       case 5:
/*  54 */         return "game//settings/ProvinceBorder_VeryHigh.json"; }
/*     */ 
/*     */     
/*  57 */     return "game//settings/ProvinceBorder_Medium.json";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateSettingsProvinceBorder(int change) {
/*  63 */     boolean updateProvinces = (Game.settingsManager.SETTINGS_PROVINCE_BORDER == 1);
/*     */     
/*  65 */     Game.settingsManager.SETTINGS_PROVINCE_BORDER = Math.max(0, Math.min(5, Game.settingsManager.SETTINGS_PROVINCE_BORDER + change));
/*     */     
/*  67 */     Game.addSimpleTask(new Game.SimpleTask("SettingsProvinceBorder", updateProvinces ? 1 : 0)
/*     */         {
/*     */           public void update() {
/*  70 */             SettingsProvince.init(Game.settingsManager.SETTINGS_PROVINCE_BORDER);
/*     */             
/*  72 */             if (Game.settingsManager.SETTINGS_PROVINCE_BORDER == 1 || this.id == 1) {
/*  73 */               ProvinceBorderManager.updateProvinceBorder();
/*     */             }
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static String getSettingsText() {
/*  80 */     String out = Game.lang.get("ProvinceBorder") + ": ";
/*     */     
/*  82 */     switch (Game.settingsManager.SETTINGS_PROVINCE_BORDER) {
/*     */       case 0:
/*  84 */         out = out + Game.lang.get("Off");
/*     */         break;
/*     */       case 1:
/*  87 */         out = out + Game.lang.get("VeryLow");
/*     */         break;
/*     */       case 2:
/*  90 */         out = out + Game.lang.get("Low");
/*     */         break;
/*     */       case 3:
/*  93 */         out = out + Game.lang.get("Medium");
/*     */         break;
/*     */       case 4:
/*  96 */         out = out + Game.lang.get("High");
/*     */         break;
/*     */       case 5:
/*  99 */         out = out + Game.lang.get("VeryHigh");
/*     */         break;
/*     */     } 
/*     */     
/* 103 */     return out;
/*     */   }
/*     */   
/*     */   public static String getSettingsText_InGamePaddingLeft() {
/* 107 */     return "Menu Left Padding: " + Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA + " px";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateSettings_ProvinceFlags(int change) {
/* 113 */     Game.settingsManager.SETTINGS_PROVINCE_FLAGS = Math.max(0, Math.min(2, Game.settingsManager.SETTINGS_PROVINCE_FLAGS + change));
/*     */     
/* 115 */     Map.updateDrawProvincesFlags();
/*     */   }
/*     */   
/*     */   public static String getSettingsText_ProvinceFlags() {
/* 119 */     String out = Game.lang.get("Provinces") + ", " + Game.lang.get("Flags") + ": ";
/*     */     
/* 121 */     switch (Game.settingsManager.SETTINGS_PROVINCE_FLAGS) {
/*     */       case 0:
/* 123 */         out = out + Game.lang.get("Off");
/*     */         break;
/*     */       case 1:
/* 126 */         out = out + Game.lang.get("Medium");
/*     */         break;
/*     */       case 2:
/* 129 */         out = out + Game.lang.get("High");
/*     */         break;
/*     */     } 
/*     */     
/* 133 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateSettingsProvinceNames_Scale(int change) {
/* 139 */     Game.settingsManager.PROVINCE_NAMES_SCALE = Math.max(0.0F, Math.min(3.0F, Game.settingsManager.PROVINCE_NAMES_SCALE + change * 0.025F));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateSettingsProvinceNames(int change) {
/* 147 */     Game.settingsManager.SETTINGS_PROVINCE_NAMES = Math.max(0, Math.min(3, Game.settingsManager.SETTINGS_PROVINCE_NAMES + change));
/*     */     
/* 149 */     Game.addSimpleTask(new Game.SimpleTask("updateDrawProvinceNames")
/*     */         {
/*     */           public void update() {
/* 152 */             ProvinceNamesManager.updateDrawProvinceNames();
/* 153 */             Game.mapCities.updateCitiesInGame();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static String getSettingsText_Names() {
/* 159 */     String out = Game.lang.get("ProvinceNames") + ": ";
/*     */     
/* 161 */     switch (Game.settingsManager.SETTINGS_PROVINCE_NAMES)
/*     */     { case 0:
/* 163 */         out = out + Game.lang.get("Off");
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
/* 176 */         return out;case 1: out = out + Game.lang.get("Low"); return out;case 2: out = out + Game.lang.get("Medium"); return out; }  out = out + Game.lang.get("High"); return out;
/*     */   }
/*     */   
/*     */   public static String getSettingsText_ProvincesBorderExtra() {
/* 180 */     String out = Game.lang.get("ProvinceBorder") + ", " + Game.lang.get("Extra") + ": ";
/*     */     
/* 182 */     out = out + CFG.getPrecision2(Game.settingsManager.BORDER_EXTRA_WIDTH, 100);
/*     */     
/* 184 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateSettingsCivNames(int change) {
/* 190 */     Game.settingsManager.SETTINGS_CIV_NAMES = Math.max(0, Math.min(2, Game.settingsManager.SETTINGS_CIV_NAMES + change));
/*     */     
/* 192 */     Game.addSimpleTask(new Game.SimpleTask("updateDrawProvinceNames")
/*     */         {
/*     */           public void update() {
/* 195 */             CivilizationRegionsManager.updateRenderer_CivNames();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static String getSettingsText_CivNames() {
/* 201 */     String out = Game.lang.get("CivilizationsNames") + ": ";
/*     */     
/* 203 */     switch (Game.settingsManager.SETTINGS_CIV_NAMES) {
/*     */       case 0:
/* 205 */         out = out + Game.lang.get("Off");
/*     */         break;
/*     */       case 1:
/* 208 */         out = out + Game.lang.get("Low");
/*     */         break;
/*     */       case 2:
/* 211 */         out = out + Game.lang.get("High");
/*     */         break;
/*     */     } 
/*     */     
/* 215 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getSettingsText_Double() {
/* 221 */     return Game.lang.get("DoubleBorder") + ": " + (Game.settingsManager.DOUBLE_BORDER ? Game.lang.get("On") : Game.lang.get("Off"));
/*     */   }
/*     */   
/*     */   public static final void updateSettings_Double() {
/* 225 */     Game.settingsManager.DOUBLE_BORDER = !Game.settingsManager.DOUBLE_BORDER;
/*     */     
/* 227 */     Game.addSimpleTask(new Game.SimpleTask("SettingsProvinceBorder_Double")
/*     */         {
/*     */           public void update() {
/* 230 */             ProvinceBorder.updateDrawCivBorder();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getSettingsText_Cities() {
/* 238 */     return Game.lang.get("Cities") + ": " + (Game.settingsManager.SETTINGS_CITIES ? Game.lang.get("On") : Game.lang.get("Off"));
/*     */   }
/*     */   
/*     */   public static final void updateSettings_Cities() {
/* 242 */     Game.settingsManager.SETTINGS_CITIES = !Game.settingsManager.SETTINGS_CITIES;
/*     */     
/* 244 */     Game.addSimpleTask(new Game.SimpleTask("updateCitiesInGame")
/*     */         {
/*     */           public void update() {
/* 247 */             Game.mapCities.updateCitiesInGame();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getSettingsText_Clouds() {
/* 255 */     return Game.lang.get("Clouds") + ": " + (Game.settingsManager.CLOUDS ? Game.lang.get("On") : Game.lang.get("Off"));
/*     */   }
/*     */   
/*     */   public static final void updateSettings_Clouds() {
/* 259 */     Game.settingsManager.CLOUDS = !Game.settingsManager.CLOUDS;
/*     */     
/* 261 */     Game.addSimpleTask(new Game.SimpleTask("updateCloudsInterface")
/*     */         {
/*     */           public void update() {
/* 264 */             Game.cloudsAnimation.updateCloudsInterface();
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getSettingsText_Ships() {
/* 272 */     return Game.lang.get("Ships") + ": " + ((Game.settingsManager.SHIPS_ON_MAP > 0) ? (Game.settingsManager.SHIPS_ON_MAP + "%") : Game.lang.get("Off"));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getSettingsText_FBO() {
/* 278 */     return "FBO, " + Game.lang.get("ProvinceNames") + ": " + (Game.settingsManager.FBO_PROVINCE_NAMES ? Game.lang.get("On") : Game.lang.get("Off"));
/*     */   }
/*     */   
/*     */   public static final void updateSettings_FBO() {
/* 282 */     Game.settingsManager.FBO_PROVINCE_NAMES = !Game.settingsManager.FBO_PROVINCE_NAMES;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getSettingsText_FBO_Provinces() {
/* 288 */     return "FBO, " + Game.lang.get("Provinces") + ": " + (Game.settingsManager.FBO_PROVINCES ? Game.lang.get("On") : Game.lang.get("Off"));
/*     */   }
/*     */   
/*     */   public static final void updateSettings_FBO_Provinces() {
/* 292 */     Game.settingsManager.FBO_PROVINCES = !Game.settingsManager.FBO_PROVINCES;
/*     */   }
/*     */   
/*     */   public static class ValuesProvinceBorder {
/*     */     public float SCALE_NONE_NONE;
/*     */     public float SCALE_NONE_POINTY;
/*     */     public float SCALE_POINTY_POINTY;
/*     */     public float SCALE_POINTY_SMOOTH;
/*     */     public boolean ENABLE_DOUBLE_BORDER;
/*     */     public float MIN_BORDER_WIDTH;
/*     */     public float MAX_BORDER_WIDTH;
/*     */     public float BORDER_WIDTH_DIVIDE;
/*     */     public float DRAW_BORDERS;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\setting\SettingsProvince.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */