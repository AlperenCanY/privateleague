/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_AI;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGeneralsPool;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class GeneralManager {
/*     */   public Image noGeneral;
/*     */   
/*     */   public static int getRecruitGoldCost(int iCivID) {
/*  24 */     return (int)(GameValues.generals.RECRUIT_GENERAL_GOLD_COST * Math.max(0.0F, 1.0F + (Game.getCiv(iCivID)).civBonuses.GeneralCost + GameValues.civRank.CIV_RANK_GENERAL_COST[(Game.getCiv(iCivID)).iCivRankID]));
/*     */   }
/*     */   
/*     */   public static int getRecruitLegacyCost(int iCivID) {
/*  28 */     return (int)(GameValues.generals.RECRUIT_GENERAL_LEGACY_COST * Math.max(0.0F, 1.0F + (Game.getCiv(iCivID)).civBonuses.GeneralCost + GameValues.civRank.CIV_RANK_GENERAL_COST[(Game.getCiv(iCivID)).iCivRankID]));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean recruitGeneral_AI(int iCivID, int provinceID, int armyID) {
/*     */     try {
/*  35 */       if ((Game.getCiv(iCivID)).fGold < getRecruitGoldCost(iCivID)) {
/*  36 */         return false;
/*     */       }
/*     */       
/*  39 */       if ((Game.getCiv(iCivID)).fLegacy < getRecruitLegacyCost(iCivID)) {
/*  40 */         return false;
/*     */       }
/*     */       
/*  43 */       if ((Game.getProvince(provinceID).getArmy(armyID)).civID != iCivID) {
/*  44 */         return false;
/*     */       }
/*     */       
/*  47 */       if ((Game.getProvince(provinceID).getArmy(armyID)).armyGeneral != null) {
/*  48 */         return false;
/*     */       }
/*     */       
/*  51 */       ArmyGeneral armyGeneral = CivilizationGeneralsPool.getGeneral_Random(iCivID);
/*     */       
/*  53 */       Game.getProvince(provinceID).getArmy(armyID).setArmyGeneral(armyGeneral);
/*     */       
/*  55 */       M_General_Recruit_AI.generalRecruitList.add(new M_General_Recruit_AI.GeneralRecruit(iCivID, provinceID, (Game.getProvince(provinceID).getArmy(armyID)).key, armyGeneral));
/*     */       
/*  57 */       (Game.getCiv(iCivID)).fGold -= getRecruitGoldCost(iCivID);
/*  58 */       (Game.getCiv(iCivID)).fLegacy -= getRecruitLegacyCost(iCivID);
/*  59 */     } catch (Exception ex) {
/*  60 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  63 */     return true;
/*     */   }
/*     */   
/*     */   public static void recruitGeneral_AI_Multi(int iCivID, int provinceID, String key, ArmyGeneral armyGeneral) {
/*     */     try {
/*  68 */       int armyID = Game.getProvince(provinceID).getArmyKeyID(key);
/*     */       
/*  70 */       if (armyID < 0) {
/*  71 */         Game.ArmyPos armyPos = Game.findArmy_FullCheck(iCivID, key);
/*     */         
/*  73 */         if (armyPos != null) {
/*  74 */           provinceID = armyPos.iProvinceID;
/*  75 */           armyID = armyPos.iID;
/*     */         } 
/*     */       } 
/*     */       
/*  79 */       if (armyID >= 0) {
/*  80 */         Game.getProvince(provinceID).getArmy(armyID).setArmyGeneral(armyGeneral);
/*     */         
/*  82 */         (Game.getCiv(iCivID)).fGold -= getRecruitGoldCost(iCivID);
/*  83 */         (Game.getCiv(iCivID)).fLegacy -= getRecruitLegacyCost(iCivID);
/*     */       } 
/*  85 */     } catch (Exception ex) {
/*  86 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  95 */   public List<Integer> generalsImagesSize = new ArrayList<>();
/*     */   
/*  97 */   private ArrayList<List<String>> generalNames = new ArrayList<>();
/*  98 */   private ArrayList<List<String>> generalSurnames = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadGenerals() {
/* 103 */     this.noGeneral = new Image(ImageManager.loadTexture_RGB888("game/generals/generals/" + CFG.getRescouresPath_Short() + "noGeneral.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     int i;
/* 105 */     for (i = 0; i < RulersManager.iGroupsSize; i++) {
/* 106 */       int numOfGenerals = 0;
/*     */       
/*     */       try {
/* 109 */         FileHandle tempFileT = FileManager.loadFile("game/generals/generals/" + CFG.getRescouresPath_Short() + i + "/numOfGenerals.txt");
/* 110 */         numOfGenerals = Integer.parseInt(tempFileT.readString());
/* 111 */       } catch (GdxRuntimeException ex) {
/* 112 */         CFG.exceptionStack((Throwable)ex);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 120 */       this.generalsImagesSize.add(Integer.valueOf(numOfGenerals));
/*     */     } 
/*     */ 
/*     */     
/* 124 */     for (i = 0; i < RulersManager.iGroupsSize; i++) {
/* 125 */       FileHandle tempFileT = FileManager.loadFile("game/randomNames/names/" + (String)RulersManager.groups.get(i) + ".txt");
/* 126 */       String[] tNames = tempFileT.readString().split(";");
/*     */       
/* 128 */       List<String> tLNames = new ArrayList<>();
/*     */       
/* 130 */       for (int j = 0, jSize = tNames.length; j < jSize; j++) {
/* 131 */         tLNames.add(tNames[j]);
/*     */       }
/*     */       
/* 134 */       this.generalNames.add(tLNames);
/*     */       
/* 136 */       tNames = null;
/*     */     } 
/*     */ 
/*     */     
/* 140 */     for (i = 0; i < RulersManager.iGroupsSize; i++) {
/* 141 */       FileHandle tempFileT = FileManager.loadFile("game/randomNames/surnames/" + (String)RulersManager.groups.get(i) + ".txt");
/* 142 */       String[] tNames = tempFileT.readString().split(";");
/*     */       
/* 144 */       List<String> tLNames = new ArrayList<>();
/*     */       
/* 146 */       for (int j = 0, jSize = tNames.length; j < jSize; j++) {
/* 147 */         tLNames.add(tNames[j]);
/*     */       }
/*     */       
/* 150 */       this.generalSurnames.add(tLNames);
/*     */       
/* 152 */       tNames = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getGeneralsImgPath() {
/* 159 */     if (Game_Calendar.currentYear >= GameValues.generals.MODERN_WORLD_GENERALS_SINCE_YEAR) {
/* 160 */       return "generals3/";
/*     */     }
/*     */     
/* 163 */     if (!((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).ENABLE_NON_KINGS_IMG && !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FORCE_NON_KINGS_IMG) {
/* 164 */       return "generals/";
/*     */     }
/*     */     
/* 167 */     return "generals2/";
/*     */   }
/*     */   
/*     */   public static String getGeneralsImgPath(int iCivID) {
/* 171 */     if (Game_Calendar.currentYear >= GameValues.generals.MODERN_WORLD_GENERALS_SINCE_YEAR) {
/* 172 */       return "generals3/";
/*     */     }
/*     */     
/* 175 */     if (((Game.ideologiesManager.getIdeology(Game.getCiv(iCivID).getIdeologyID())).KingsImages || !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).ENABLE_NON_KINGS_IMG) && !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FORCE_NON_KINGS_IMG) {
/* 176 */       return "generals/";
/*     */     }
/*     */     
/* 179 */     return "generals2/";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getGeneralRandomName(int iCivID) {
/* 185 */     String sCivTAG = (Game.getCiv(iCivID)).realTag;
/*     */     
/* 187 */     if (FileManager.loadFile("game/randomNames/names/" + sCivTAG + ".txt").exists()) {
/* 188 */       FileHandle fileList = FileManager.loadFile("game/randomNames/names/" + sCivTAG + ".txt");
/*     */       
/* 190 */       String[] tSplit = fileList.readString().split(";");
/*     */       
/* 192 */       if (tSplit.length > 0) {
/* 193 */         return tSplit[Game.oR.nextInt(tSplit.length)];
/*     */       }
/*     */     } else {
/*     */       
/* 197 */       FileHandle fileList = FileManager.loadFile("game/rulersRandom/link/" + sCivTAG + ".txt");
/* 198 */       sCivTAG = fileList.readString();
/*     */       
/* 200 */       if (FileManager.loadFile("game/rulersRandom/link/" + sCivTAG + ".txt").exists() && FileManager.loadFile("game/randomNames/names/" + sCivTAG + ".txt").exists()) {
/* 201 */         FileHandle fileList2 = FileManager.loadFile("game/randomNames/names/" + sCivTAG + ".txt");
/*     */         
/* 203 */         String[] tSplit = fileList2.readString().split(";");
/*     */         
/* 205 */         if (tSplit.length > 0) {
/* 206 */           return tSplit[Game.oR.nextInt(tSplit.length)];
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 212 */       return ((List<String>)this.generalNames.get((Game.getCiv(iCivID)).iGroupID)).get(Game.oR.nextInt(((List)this.generalNames.get((Game.getCiv(iCivID)).iGroupID)).size()));
/* 213 */     } catch (Exception ex) {
/* 214 */       CFG.exceptionStack(ex);
/* 215 */       return ((List<String>)this.generalNames.get(0)).get(Game.oR.nextInt(((List)this.generalNames.get(0)).size()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getGeneralRandomSurname(int iCivID) {
/* 220 */     String sCivTAG = (Game.getCiv(iCivID)).realTag;
/*     */     
/* 222 */     if (FileManager.loadFile("game/randomNames/surnames/" + sCivTAG + ".txt").exists()) {
/* 223 */       FileHandle fileHandle = FileManager.loadFile("game/randomNames/surnames/" + sCivTAG + ".txt");
/*     */       
/* 225 */       String[] tSplit = fileHandle.readString().split(";");
/*     */       
/* 227 */       if (tSplit.length > 0) {
/* 228 */         return tSplit[Game.oR.nextInt(tSplit.length)];
/*     */       }
/*     */       
/* 231 */       return "";
/*     */     } 
/*     */ 
/*     */     
/* 235 */     FileHandle fileList = FileManager.loadFile("game/rulersRandom/link/" + sCivTAG + ".txt");
/* 236 */     sCivTAG = fileList.readString();
/*     */     
/* 238 */     if (FileManager.loadFile("game/rulersRandom/link/" + sCivTAG + ".txt").exists() && FileManager.loadFile("game/randomNames/surnames/" + sCivTAG + ".txt").exists()) {
/* 239 */       FileHandle fileList2 = FileManager.loadFile("game/randomNames/surnames/" + sCivTAG + ".txt");
/*     */       
/* 241 */       String[] tSplit = fileList2.readString().split(";");
/*     */       
/* 243 */       if (tSplit.length > 0) {
/* 244 */         return tSplit[Game.oR.nextInt(tSplit.length)];
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 250 */       return ((List<String>)this.generalSurnames.get((Game.getCiv(iCivID)).iGroupID)).get(Game.oR.nextInt(((List)this.generalSurnames.get((Game.getCiv(iCivID)).iGroupID)).size()));
/* 251 */     } catch (Exception ex) {
/* 252 */       CFG.exceptionStack(ex);
/* 253 */       return ((List<String>)this.generalSurnames.get(0)).get(Game.oR.nextInt(((List)this.generalSurnames.get(0)).size()));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\GeneralManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */