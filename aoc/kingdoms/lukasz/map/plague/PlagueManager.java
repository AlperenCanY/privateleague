/*     */ package aoc.kingdoms.lukasz.map.plague;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlagueManager
/*     */ {
/*  21 */   public static List<Plague> activePlagues = new ArrayList<>();
/*     */   
/*  23 */   public static List<Data_Disease> lPlagues = new ArrayList<>();
/*  24 */   public static int iPlaguesSize = 0;
/*     */   
/*  26 */   public static List<Image> plagueImages = new ArrayList<>();
/*  27 */   public static List<Image> plagueImagesBig = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void runPlagues() {
/*     */     try {
/*     */       int i;
/*  34 */       for (i = activePlagues.size() - 1; i >= 0; i--) {
/*     */         try {
/*  36 */           ((Plague)activePlagues.get(i)).runDisease();
/*  37 */         } catch (Exception ex) {
/*  38 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  43 */       for (i = activePlagues.size() - 1; i >= 0; i--) {
/*     */         try {
/*  45 */           if (--((Plague)activePlagues.get(i)).iDurationTurnsLeft < 1 && ((Plague)activePlagues.get(i)).lProvinces_Active.size() == 0) {
/*     */ 
/*     */             
/*  48 */             for (int k = i + 1; k < activePlagues.size(); k++) {
/*  49 */               for (int o = 0; o < ((Plague)activePlagues.get(k)).lProvinces_Active.size(); o++) {
/*  50 */                 if ((Game.getProvince(((Integer)((Plague)activePlagues.get(k)).lProvinces_Active.get(o)).intValue())).provincePlague != null && 
/*  51 */                   (Game.getProvince(((Integer)((Plague)activePlagues.get(k)).lProvinces_Active.get(o)).intValue())).provincePlague.id == ((Plague)activePlagues.get(k)).getPlagueID_InGame())
/*     */                 {
/*  53 */                   (Game.getProvince(((Integer)((Plague)activePlagues.get(k)).lProvinces_Active.get(o)).intValue())).provincePlague.id--;
/*     */                 }
/*     */               } 
/*     */               
/*  57 */               ((Plague)activePlagues.get(k)).setPlagueID_InGame(((Plague)activePlagues.get(k)).getPlagueID_InGame() - 1);
/*     */             } 
/*     */             
/*  60 */             activePlagues.remove(i);
/*     */           } 
/*  62 */         } catch (Exception ex) {
/*  63 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */       
/*  67 */       for (i = activePlagues.size() - 1; i >= 0; i--) {
/*  68 */         ((Plague)activePlagues.get(i)).spreadDisease();
/*     */       }
/*  70 */     } catch (Exception ex) {
/*  71 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void startDisease() {
/*  78 */     int tRandScore = Game.oR.nextInt(GameValues.plagues.DISEASE_OUTBREAK_RANDOM);
/*     */     
/*  80 */     if (tRandScore < GameValues.plagues.DISEASE_OUTBREAK_RANDOM * Game.gameAges.getAge_DiseaseChance(Game_Calendar.CURRENT_AGEID)) {
/*  81 */       List<Integer> tempIDsToSpawn = new ArrayList<>();
/*     */       
/*  83 */       int tScoreTotal = 0;
/*     */       
/*  85 */       for (int i = 0; i < iPlaguesSize; i++) {
/*  86 */         if (Game_Calendar.currentYear >= ((Data_Disease)lPlagues.get(i)).BeginningYear && Game_Calendar.currentYear <= ((Data_Disease)lPlagues.get(i)).EndYear) {
/*  87 */           tempIDsToSpawn.add(Integer.valueOf(i));
/*     */           
/*  89 */           tScoreTotal = (int)(tScoreTotal + ((Data_Disease)lPlagues.get(i)).OUTBREAK_CHANCE * GameValues.plagues.DISEASE_OUTBREAK_MODIFY);
/*     */         } 
/*     */       } 
/*     */       
/*  93 */       if (tempIDsToSpawn.size() > 0) {
/*  94 */         int spawnID = 0;
/*     */         
/*  96 */         if (tScoreTotal > 0) {
/*  97 */           for (int j = tempIDsToSpawn.size() - 1, tCurrentScore = 0; j >= 0; j--) {
/*  98 */             tCurrentScore += (int)(((Data_Disease)lPlagues.get(((Integer)tempIDsToSpawn.get(j)).intValue())).OUTBREAK_CHANCE * GameValues.plagues.DISEASE_OUTBREAK_MODIFY);
/*     */             
/* 100 */             tRandScore = Game.oR.nextInt(tScoreTotal);
/*     */             
/* 102 */             if (tCurrentScore > tRandScore) {
/* 103 */               spawnID = j;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } else {
/* 109 */           spawnID = Game.oR.nextInt(tempIDsToSpawn.size());
/*     */         } 
/*     */         
/* 112 */         startDisease(((Integer)tempIDsToSpawn.get(spawnID)).intValue());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final void startDisease(int nID) {
/*     */     try {
/* 121 */       int nOutbreakProvinces = ((Data_Disease)lPlagues.get(nID)).OUTBREAK_PROVINCES;
/* 122 */       if (((Data_Disease)lPlagues.get(nID)).OUTBREAK_PROVINCES_EXTRA > 0) {
/* 123 */         nOutbreakProvinces += Game.oR.nextInt(((Data_Disease)lPlagues.get(nID)).OUTBREAK_PROVINCES_EXTRA);
/*     */       }
/*     */ 
/*     */       
/* 127 */       List<Integer> lPossibleProvinces = new ArrayList<>();
/*     */       
/* 129 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 130 */         if (Game.getProvince(i).getWasteland() < 0 && !Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCivID() > 0 && 
/* 131 */           (Game.getProvince(i)).provincePlague == null && Game_Calendar.TURN_ID - 
/* 132 */           (Game.getProvinceData10(i)).t > GameValues.plagues.PLAGUE_PAUSE_FOR_X_DAYS)
/*     */         {
/* 134 */           lPossibleProvinces.add(Integer.valueOf(i));
/*     */         }
/*     */       } 
/*     */       
/* 138 */       if (lPossibleProvinces.size() > 0) {
/* 139 */         List<Integer> lSpreadPropositions = new ArrayList<>();
/*     */         
/* 141 */         int nToCheck = 8 + (int)(10.0F * Math.min(((Data_Disease)lPlagues.get(nID)).DEATH_RATE_MIN, 1.0F));
/*     */         
/* 143 */         while (lPossibleProvinces.size() > 0 && nToCheck-- > 0) {
/* 144 */           int tRandID = Game.oR.nextInt(lPossibleProvinces.size());
/*     */           
/* 146 */           lSpreadPropositions.add(lPossibleProvinces.get(tRandID));
/* 147 */           lPossibleProvinces.remove(tRandID);
/*     */         } 
/*     */         
/* 150 */         lPossibleProvinces.clear();
/*     */         
/* 152 */         if (lSpreadPropositions.size() > 0) {
/* 153 */           List<Float> lSpreadPropositions_Score = new ArrayList<>();
/*     */           
/* 155 */           int tMaxPopulation = 0;
/* 156 */           float tMaxEconomy = 0.0F;
/* 157 */           float tMaxInfrastructure = 0.0F;
/* 158 */           float tMaxDevastation = 0.0F;
/*     */           int j;
/* 160 */           for (j = lSpreadPropositions.size() - 1; j >= 0; j--) {
/* 161 */             if (Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getPopulationTotal() > tMaxPopulation) {
/* 162 */               tMaxPopulation = Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getPopulationTotal();
/*     */             }
/*     */             
/* 165 */             if (Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getEconomyWithBonuses() > tMaxEconomy) {
/* 166 */               tMaxEconomy = Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getEconomyWithBonuses();
/*     */             }
/*     */             
/* 169 */             if (Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getInfrastructure() > tMaxInfrastructure) {
/* 170 */               tMaxInfrastructure = Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getInfrastructure();
/*     */             }
/*     */             
/* 173 */             if (Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getDevastation() > tMaxDevastation) {
/* 174 */               tMaxDevastation = Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getDevastation();
/*     */             }
/*     */           } 
/*     */           
/* 178 */           for (j = lSpreadPropositions.size() - 1; j >= 0; j--) {
/* 179 */             lSpreadPropositions_Score.add(
/* 180 */                 Float.valueOf(((Data_Disease)lPlagues.get(nID)).OUTBREAK_SCORE_POPULATION * Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getPopulationTotal() / tMaxPopulation + ((Data_Disease)lPlagues
/* 181 */                   .get(nID)).OUTBREAK_SCORE_ECONOMY * Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getEconomyWithBonuses() / tMaxEconomy + ((Data_Disease)lPlagues
/*     */                   
/* 183 */                   .get(nID)).OUTBREAK_SCORE_INFRASTRUCTURE - ((Data_Disease)lPlagues.get(nID)).OUTBREAK_SCORE_INFRASTRUCTURE * Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getInfrastructure() / tMaxInfrastructure + ((Data_Disease)lPlagues
/* 184 */                   .get(nID)).OUTBREAK_SCORE_DEVASTATION * Game.getProvince(((Integer)lSpreadPropositions.get(j)).intValue()).getDevastation() / tMaxDevastation));
/*     */           }
/*     */           
/* 187 */           int tBestID = 0;
/*     */           
/* 189 */           for (int k = lSpreadPropositions_Score.size() - 1; k > 0; k--) {
/* 190 */             if (((Float)lSpreadPropositions_Score.get(tBestID)).floatValue() < ((Float)lSpreadPropositions_Score.get(k)).floatValue()) {
/* 191 */               tBestID = k;
/*     */             }
/*     */           } 
/*     */           
/* 195 */           int nPlagueID_InGame = activePlagues.size();
/*     */           
/* 197 */           activePlagues.add(new Plague(((Integer)lSpreadPropositions.get(tBestID)).intValue(), ((Data_Disease)lPlagues.get(nID)).Name, ((Data_Disease)lPlagues.get(nID)).R / 255.0F, ((Data_Disease)lPlagues.get(nID)).G / 255.0F, ((Data_Disease)lPlagues.get(nID)).B / 255.0F, nPlagueID_InGame, ((Data_Disease)lPlagues
/*     */                 
/* 199 */                 .get(nID)).DEATH_RATE_MIN + Game.oR.nextInt((int)(((Data_Disease)lPlagues.get(nID)).DEATH_RATE_EXTRA * 100000.0F + 1.0F)) / 100000.0F, ((Data_Disease)lPlagues
/* 200 */                 .get(nID)).DURATION_TURNS_MIN + ((((Data_Disease)lPlagues.get(nID)).DURATION_TURNS_EXTRA > 0) ? Game.oR.nextInt(((Data_Disease)lPlagues.get(nID)).DURATION_TURNS_EXTRA) : 0), ((Data_Disease)lPlagues
/* 201 */                 .get(nID)).EXPANSION_MODIFIER + Game.oR.nextInt((int)(((Data_Disease)lPlagues.get(nID)).EXPANSION_MODIFIER_EXTRA * 100000.0F + 1.0F)) / 100000.0F, ((Data_Disease)lPlagues.get(nID)).ImageID, ((Data_Disease)lPlagues
/* 202 */                 .get(nID)).DEVASTATION));
/*     */ 
/*     */           
/* 205 */           lSpreadPropositions.clear();
/* 206 */           lSpreadPropositions_Score.clear();
/*     */           
/* 208 */           nOutbreakProvinces--;
/*     */           
/* 210 */           if (nOutbreakProvinces > 0) {
/* 211 */             ((Plague)activePlagues.get(nPlagueID_InGame)).spreadDisease(nOutbreakProvinces);
/*     */           }
/*     */         } 
/*     */       } 
/* 215 */     } catch (Exception ex) {
/* 216 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigDiseaseData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Disease;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Data_Disease
/*     */   {
/*     */     public String Name;
/*     */     
/*     */     public int BeginningYear;
/*     */     
/*     */     public int EndYear;
/*     */     
/*     */     public int ImageID;
/*     */     
/*     */     public float OUTBREAK_CHANCE;
/*     */     
/*     */     public int OUTBREAK_PROVINCES;
/*     */     
/*     */     public int OUTBREAK_PROVINCES_EXTRA;
/*     */     
/*     */     public int DURATION_TURNS_MIN;
/*     */     
/*     */     public int DURATION_TURNS_EXTRA;
/*     */     public float EXPANSION_MODIFIER;
/*     */     public float EXPANSION_MODIFIER_EXTRA;
/*     */     public float OUTBREAK_SCORE_POPULATION;
/*     */     public float OUTBREAK_SCORE_ECONOMY;
/*     */     public float OUTBREAK_SCORE_INFRASTRUCTURE;
/*     */     public float OUTBREAK_SCORE_DEVASTATION;
/*     */     public float DEATH_RATE_MIN;
/*     */     public float DEATH_RATE_EXTRA;
/*     */     public float DEVASTATION;
/*     */     public float R;
/*     */     public float G;
/*     */     public float B;
/*     */   }
/*     */   
/*     */   public static final void loadDiseases() {
/*     */     try {
/* 264 */       FileHandle fileList = FileManager.loadFile("game/diseases/Diseases.json");
/*     */       
/* 266 */       String fileContent = fileList.readString();
/* 267 */       Json json = new Json();
/*     */ 
/*     */       
/* 270 */       json.setElementType(ConfigDiseaseData.class, "Disease", Data_Disease.class);
/* 271 */       ConfigDiseaseData data = (ConfigDiseaseData)json.fromJson(ConfigDiseaseData.class, fileContent);
/*     */       
/* 273 */       for (Object e : data.Disease) {
/* 274 */         lPlagues.add((Data_Disease)e);
/*     */       }
/* 276 */     } catch (GdxRuntimeException ex) {
/* 277 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/* 280 */     iPlaguesSize = lPlagues.size();
/*     */     
/* 282 */     loadPlagueImages();
/*     */   }
/*     */   
/*     */   public static final void loadPlagueImages() {
/* 286 */     FileHandle tempFileT = FileManager.loadFile("game/diseases/images/numOfImages.txt");
/* 287 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */     
/* 289 */     for (int i = 0; i < numOfImages; i++) {
/* 290 */       if (FileManager.loadFile("game/diseases/images/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 291 */         plagueImages.add(new Image(ImageManager.loadTexture("game/diseases/images/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/* 292 */         plagueImagesBig.add(new Image(ImageManager.loadTexture("game/diseases/images/" + CFG.getRescouresPath_Short() + i + "b.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } else {
/*     */         
/* 295 */         plagueImages.add(new Image(ImageManager.loadTexture("game/diseases/images/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/* 296 */         plagueImagesBig.add(new Image(ImageManager.loadTexture("game/diseases/images/" + CFG.getRescouresPath_Short_H() + i + "b.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\plague\PlagueManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */