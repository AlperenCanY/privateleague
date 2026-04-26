/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CharactersManager
/*     */ {
/*     */   public static class ConfigCharactersData
/*     */   {
/*     */     public String Age_of_History;
/*     */     public ArrayList Rulers;
/*     */   }
/*     */   
/*     */   public static class Characters
/*     */   {
/*     */     public String Name;
/*     */     public String ImageID;
/*     */     public int BornDay;
/*     */     public int BornMonth;
/*     */     public int BornYear;
/*     */     public int Attack;
/*     */     public int Defense;
/*     */   }
/*     */   
/*     */   public static class ScenarioCharacters
/*     */   {
/*     */     public String CivTAG;
/*     */     public String Administrative;
/*     */     public String Economic;
/*     */     public String Innovation;
/*     */     public String Military;
/*     */     public String[] Generals;
/*     */   }
/*     */   
/*     */   public static final void loadGeneral(int iCivID, String fileName, int nAttack, int nDefense) {
/*     */     try {
/*  48 */       if (FileManager.loadFile("game/characters/" + fileName + ".json").exists()) {
/*  49 */         FileHandle fileList = FileManager.loadFile("game/characters/" + fileName + ".json");
/*     */         
/*  51 */         Json json = new Json();
/*  52 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */         
/*  54 */         for (JsonValue jValue : tempArrayData) {
/*     */           try {
/*  56 */             Characters tData = (Characters)json.readValue(Characters.class, jValue);
/*     */             
/*  58 */             if (tData != null && tData.ImageID != null && tData.ImageID.length() > 0) {
/*  59 */               int bornYear = tData.BornYear;
/*     */               
/*  61 */               if (Game_Calendar.currentYear - tData.BornYear < 10 || Game_Calendar.currentYear - tData.BornYear > 99) {
/*  62 */                 bornYear = Game_Calendar.currentYear - GameValues.generals.GENERAL_YEARS_OLD_MIN - Game.oR.nextInt(GameValues.generals.GENERAL_YEARS_OLD_RANDOM);
/*     */               }
/*     */               
/*  65 */               if (nAttack != -99) {
/*  66 */                 tData.Attack = nAttack;
/*     */               }
/*  68 */               if (nDefense != -99) {
/*  69 */                 tData.Defense = nDefense;
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  76 */               ArmyGeneral armyGeneral = new ArmyGeneral(CFG.checkName(tData.Name), 0, (tData.Attack >= 0) ? tData.Attack : (GameValues.generals.GENERAL_ATTACK_BASE_VALUE + Game.oR.nextInt(GameValues.generals.GENERAL_ATTACK_RANDOM) + Game.oR.nextInt(GameValues.generals.GENERAL_ATTACK_RANDOM2)), (tData.Defense >= 0) ? tData.Defense : (GameValues.generals.GENERAL_DEFENSE_BASE_VALUE + Game.oR.nextInt(GameValues.generals.GENERAL_DEFENSE_RANDOM) + Game.oR.nextInt(GameValues.generals.GENERAL_DEFENSE_RANDOM2)), bornYear, iCivID, tData.ImageID);
/*     */ 
/*     */ 
/*     */               
/*  80 */               armyGeneral.d = tData.BornDay;
/*  81 */               armyGeneral.m = tData.BornMonth;
/*     */               
/*  83 */               Game.getCiv(iCivID).addGeneral(armyGeneral);
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/*  88 */           } catch (Exception ex) {
/*  89 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       } 
/*  93 */     } catch (Exception ex) {
/*  94 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadAdvisor(int iCivID, String fileName, int iAdvisorType) {
/*     */     try {
/* 102 */       if (FileManager.loadFile("game/characters/" + fileName + ".json").exists()) {
/* 103 */         FileHandle fileList = FileManager.loadFile("game/characters/" + fileName + ".json");
/*     */         
/* 105 */         Json json = new Json();
/* 106 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */         
/* 108 */         for (JsonValue jValue : tempArrayData) {
/*     */           try {
/* 110 */             Characters tData = (Characters)json.readValue(Characters.class, jValue);
/*     */             
/* 112 */             if (tData != null && tData.ImageID != null && tData.ImageID.length() > 0) {
/* 113 */               int advIMG, bornYear = tData.BornYear;
/*     */               
/* 115 */               if (Game_Calendar.currentYear - tData.BornYear < 10 || Game_Calendar.currentYear - tData.BornYear > 99) {
/* 116 */                 bornYear = Game_Calendar.currentYear - GameValues.advisors.ADVISOR_YEARS_OLD_MIN - Game.oR.nextInt(Math.max(1, GameValues.advisors.ADVISOR_YEARS_OLD_RANDOM));
/*     */               }
/*     */ 
/*     */               
/* 120 */               if (iAdvisorType == 3) {
/* 121 */                 advIMG = Game.advisorManager.getRandomGeneralImage(iCivID);
/*     */               } else {
/*     */                 
/* 124 */                 advIMG = Game.advisorManager.getRandomImage(iCivID, iAdvisorType);
/*     */               } 
/*     */ 
/*     */               
/* 128 */               Advisor advisor = new Advisor(CFG.checkName(tData.Name), advIMG, bornYear, tData.ImageID);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 133 */               advisor = CivilizationAdvisorsPool.buildAdvisorBonuses(advisor, iAdvisorType);
/*     */               
/* 135 */               advisor.iDayOfBirth = tData.BornDay;
/* 136 */               advisor.iMonthOfBirth = tData.BornMonth;
/*     */               
/* 138 */               switch (iAdvisorType) {
/*     */                 case 0:
/* 140 */                   if ((Game.getCiv(iCivID)).advisorAdministration.sName != null) {
/* 141 */                     AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, -1);
/*     */                   }
/* 143 */                   (Game.getCiv(iCivID)).advisorAdministration = advisor;
/* 144 */                   AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, 1);
/*     */                   break;
/*     */                 case 1:
/* 147 */                   if ((Game.getCiv(iCivID)).advisorEconomy.sName != null) {
/* 148 */                     AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, -1);
/*     */                   }
/* 150 */                   (Game.getCiv(iCivID)).advisorEconomy = advisor;
/* 151 */                   AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, 1);
/*     */                   break;
/*     */                 case 2:
/* 154 */                   if ((Game.getCiv(iCivID)).advisorTechnology.sName != null) {
/* 155 */                     AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, -1);
/*     */                   }
/* 157 */                   (Game.getCiv(iCivID)).advisorTechnology = advisor;
/* 158 */                   AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, 1);
/*     */                   break;
/*     */               } 
/* 161 */               if ((Game.getCiv(iCivID)).advisorMilitary.sName != null) {
/* 162 */                 AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, -1);
/*     */               }
/* 164 */               (Game.getCiv(iCivID)).advisorMilitary = advisor;
/* 165 */               AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, 1);
/*     */ 
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/* 171 */           } catch (Exception ex) {
/* 172 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       } 
/* 176 */     } catch (Exception ex) {
/* 177 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\CharactersManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */