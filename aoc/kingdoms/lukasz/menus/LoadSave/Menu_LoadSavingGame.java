/*     */ package aoc.kingdoms.lukasz.menus.LoadSave;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Menu_LoadSavingGame
/*     */   extends Menu
/*     */ {
/*  27 */   public int iStepID = 0;
/*  28 */   public int iNumOfSteps = 200;
/*     */   
/*  30 */   public static int SAVE_FILE_ID = 0;
/*     */   
/*  32 */   public static View goToMenu = View.IN_GAME;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String loadingName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Menu_LoadSavingGame() {
/*  44 */     this.loadingName = "";
/*  45 */     this.iStepID = 0;
/*  46 */     ArrayList arrayList = new ArrayList();
/*  47 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, arrayList, true);
/*  48 */     setLoadText(Game.lang.get("Saving") + " #1");
/*     */   } public void draw(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean, Status paramStatus) {
/*  50 */     loadAction();
/*  51 */     if (InitGame.background != null) {
/*  52 */       paramSpriteBatch.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  53 */       Images.pix.draw(paramSpriteBatch, paramInt1, paramInt2, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  55 */       paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, (this.iStepID / this.iNumOfSteps) * 0.25F));
/*  56 */       InitGame.background.draw(paramSpriteBatch, paramInt1 + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, paramInt2 + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/*  59 */       paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + (this.iStepID / this.iNumOfSteps) * 0.05F));
/*     */       
/*  61 */       paramSpriteBatch.setShader(Renderer.shaderAlpha);
/*     */       
/*  63 */       InitGame.background.getTexture().bind(1);
/*  64 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  66 */       Images.gradientXY.draw(paramSpriteBatch, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + paramInt1, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + paramInt2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/*  68 */       paramSpriteBatch.flush();
/*  69 */       paramSpriteBatch.setShader(Renderer.shaderDefault);
/*     */       
/*  71 */       paramSpriteBatch.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  74 */     paramSpriteBatch.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  75 */     ImageManager.getImage(Images.gradientVertical).draw(paramSpriteBatch, paramInt1, paramInt2, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  76 */     ImageManager.getImage(Images.gradientVertical).draw(paramSpriteBatch, paramInt1, CFG.GAME_HEIGHT - CFG.PADDING * 3 + paramInt2, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  77 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */     
/*  79 */     super.draw(paramSpriteBatch, paramInt1, paramInt2, paramBoolean, paramStatus);
/*     */     
/*  81 */     Renderer.drawLoading(paramSpriteBatch, paramInt1, paramInt2, 0.12F + 0.88F * this.iStepID / this.iNumOfSteps);
/*     */     
/*  83 */     Renderer.drawTextWithShadow(paramSpriteBatch, CFG.FONT_REGULAR_SMALL, this.loadingName, paramInt1 + CFG.PADDING * 4, paramInt2 + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */   }
/*     */   
/*     */   public void setLoadText(String paramString) {
/*  87 */     this.loadingName = paramString;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadAction() {
/*     */     try {
/*  94 */       setLoadText(Game.lang.get("Saving") + " #" + Game.lang.get("Saving"));
/*     */       
/*  96 */       switch (this.iStepID) {
/*     */         case 0:
/*  98 */           SAVE_FILE_ID = 0;
/*     */           
/* 100 */           SaveGameManager.Save_1();
/*     */           break;
/*     */         
/*     */         case 2:
/* 104 */           SaveGameManager.Save_Provinces_Data();
/*     */           break;
/*     */         
/*     */         case 5:
/* 108 */           SaveGameManager.Save_Provinces_Data2();
/*     */           break;
/*     */         
/*     */         case 9:
/* 112 */           SaveGameManager.Save_Provinces_Data3();
/*     */           break;
/*     */         
/*     */         case 12:
/* 116 */           SaveGameManager.Save_Provinces_Data4();
/*     */           break;
/*     */         
/*     */         case 16:
/* 120 */           SaveGameManager.Save_Provinces_Data5();
/*     */           break;
/*     */         
/*     */         case 20:
/* 124 */           SaveGameManager.Save_Provinces_Data6();
/*     */           break;
/*     */         
/*     */         case 24:
/* 128 */           SaveGameManager.Save_Provinces_Data7();
/*     */           break;
/*     */         
/*     */         case 28:
/* 132 */           SaveGameManager.Save_Provinces_Data8();
/*     */           break;
/*     */         
/*     */         case 32:
/* 136 */           SaveGameManager.Save_Provinces_Data9();
/*     */           break;
/*     */         
/*     */         case 35:
/* 140 */           SaveGameManager.Save_Provinces_Data_Population();
/*     */           break;
/*     */         
/*     */         case 40:
/* 144 */           SaveGameManager.Save_Provinces_Data_ConstructionBuilding();
/*     */           break;
/*     */         
/*     */         case 42:
/* 148 */           SAVE_FILE_ID = 0;
/*     */           break;
/*     */         
/*     */         case 43:
/* 152 */           if (SAVE_FILE_ID * GameValues.value.SAVE_PROVINCES_BUILDINGS_PER_FILE < Game.getProvincesSize()) {
/* 153 */             SaveGameManager.Save_Provinces_Data_Buildings(SAVE_FILE_ID++);
/*     */             return;
/*     */           } 
/*     */           break;
/*     */         
/*     */         case 44:
/* 159 */           SAVE_FILE_ID = 0;
/*     */           break;
/*     */         
/*     */         case 46:
/* 163 */           SaveGameManager.saveGuarantee();
/*     */           break;
/*     */         
/*     */         case 48:
/* 167 */           SaveGameManager.saveAlliances();
/*     */           break;
/*     */         
/*     */         case 50:
/* 171 */           SaveGameManager.saveRivals();
/*     */           break;
/*     */         
/*     */         case 53:
/* 175 */           SaveGameManager.saveRelationsImprove();
/*     */           break;
/*     */         
/*     */         case 55:
/* 179 */           SaveGameManager.saveRelationsDamage();
/*     */           break;
/*     */         
/*     */         case 57:
/* 183 */           SaveGameManager.saveDefensive();
/*     */           break;
/*     */         
/*     */         case 59:
/* 187 */           SaveGameManager.saveMilitaryAccess();
/*     */           break;
/*     */         
/*     */         case 61:
/* 191 */           SaveGameManager.saveNonAggression();
/*     */           break;
/*     */         
/*     */         case 63:
/* 195 */           SaveGameManager.saveTruces();
/*     */           break;
/*     */         
/*     */         case 65:
/* 199 */           SaveGameManager.saveRelations();
/*     */           break;
/*     */         
/*     */         case 69:
/* 203 */           SaveGameManager.saveRelations2();
/*     */           break;
/*     */         
/*     */         case 73:
/* 207 */           SaveGameManager.saveWars();
/*     */           break;
/*     */         
/*     */         case 76:
/* 211 */           SaveGameManager.Save_Provinces_Data_InvestDaysLeft();
/*     */           break;
/*     */         
/*     */         case 79:
/* 215 */           SaveGameManager.Save_Provinces_Data_InvestTax();
/*     */           break;
/*     */         
/*     */         case 82:
/* 219 */           SaveGameManager.Save_Provinces_Data_InvestManpower();
/*     */           break;
/*     */         
/*     */         case 85:
/* 223 */           SaveGameManager.Save_Provinces_Data_InvestGrowthRate();
/*     */           break;
/*     */         
/*     */         case 88:
/* 227 */           SaveGameManager.Save_Provinces_Data_Infrastructure();
/*     */           break;
/*     */         
/*     */         case 91:
/* 231 */           SaveGameManager.Save_Provinces_Data_CoreConstruction();
/*     */           break;
/*     */         
/*     */         case 93:
/* 235 */           SaveGameManager.Save_Provinces_Data_ReligionConversion();
/*     */           break;
/*     */         
/*     */         case 95:
/* 239 */           SaveGameManager.Save_Provinces_Data_WondersConstruction();
/*     */           break;
/*     */         
/*     */         case 97:
/* 243 */           SaveGameManager.Save_Civ_Data_UnlockedTechnologies();
/*     */           break;
/*     */         
/*     */         case 101:
/* 247 */           SaveGameManager.Save_Civ_Data_NukeProduction();
/*     */           break;
/*     */         
/*     */         case 103:
/* 251 */           SaveGameManager.Save_Civ_Data_ResearchProgress();
/*     */           break;
/*     */         
/*     */         case 106:
/* 255 */           SaveGameManager.Save_Civ_Data_UnlockedAdvantages();
/*     */           break;
/*     */         
/*     */         case 109:
/* 259 */           SaveGameManager.Save_Civ_Data_Laws();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 111:
/* 264 */           SaveGameManager.Save_Civ_Data_RecruitingArmy();
/*     */           break;
/*     */         
/*     */         case 112:
/* 268 */           SaveGameManager.Save_Civ_Data_RecruitArmyCreate();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 115:
/* 273 */           if (SAVE_FILE_ID * GameValues.value.SAVE_PROVINCES_ARMIES_PER_FILE < Game.getProvincesSize()) {
/* 274 */             SaveGameManager.Save_Provinces_Data_Armies_MoreFiles(SAVE_FILE_ID++);
/*     */             return;
/*     */           } 
/*     */           break;
/*     */ 
/*     */         
/*     */         case 121:
/* 281 */           SaveGameManager.Save_Map_Data_Plagues();
/*     */           break;
/*     */         
/*     */         case 123:
/* 285 */           SaveGameManager.Save_Provinces_Data10();
/*     */           break;
/*     */         
/*     */         case 125:
/* 289 */           SaveGameManager.Save_Provinces_Data_Plagues();
/*     */           break;
/*     */         
/*     */         case 127:
/* 293 */           SaveGameManager.Save_Civs_Data_Rulers();
/*     */           break;
/*     */         
/*     */         case 129:
/* 297 */           SaveGameManager.Save_Civs_Data_RulersBonuses();
/*     */           break;
/*     */         
/*     */         case 132:
/* 301 */           SaveGameManager.Save_Civs_Data_AdvisorsAdm();
/*     */           break;
/*     */         
/*     */         case 134:
/* 305 */           SaveGameManager.Save_Civs_Data_AdvisorsAdmBonuses();
/*     */           break;
/*     */         
/*     */         case 136:
/* 309 */           SaveGameManager.Save_Civs_Data_AdvisorsEconomy();
/*     */           break;
/*     */         
/*     */         case 138:
/* 313 */           SaveGameManager.Save_Civs_Data_AdvisorsEconomyBonuses();
/*     */           break;
/*     */         
/*     */         case 141:
/* 317 */           SaveGameManager.Save_Civs_Data_AdvisorsInnovation();
/*     */           break;
/*     */         
/*     */         case 143:
/* 321 */           SaveGameManager.Save_Civs_Data_AdvisorsInnovationBonuses();
/*     */           break;
/*     */         
/*     */         case 145:
/* 325 */           SaveGameManager.Save_Civs_Data_AdvisorsMilitary();
/*     */           break;
/*     */         
/*     */         case 147:
/* 329 */           SaveGameManager.Save_Civs_Data_AdvisorsMilitaryBonuses();
/*     */           break;
/*     */         
/*     */         case 149:
/* 333 */           SaveGameManager.Save_Civs_Data_GeneralsNotAssigned();
/*     */           break;
/*     */         
/*     */         case 152:
/* 337 */           SaveGameManager.Save_Civs_Data_TemporaryBonuses();
/*     */           break;
/*     */         
/*     */         case 155:
/* 341 */           SaveGameManager.Save_Civs_Data_EventsVariables();
/*     */           break;
/*     */         
/*     */         case 158:
/* 345 */           SaveGameManager.Save_Civs_Data_EventsVariables2();
/*     */           break;
/*     */         
/*     */         case 160:
/* 349 */           SaveGameManager.Save_Civs_Data_GoldenAges();
/*     */           break;
/*     */         
/*     */         case 162:
/* 353 */           SaveGameManager.Save_Civs_Data_Loans();
/*     */           break;
/*     */         
/*     */         case 164:
/* 357 */           SaveGameManager.Save_Civs_Data_Legacies();
/*     */           break;
/*     */         
/*     */         case 165:
/* 361 */           SaveGameManager.Save_Civs_Data_MoveUnits();
/*     */           break;
/*     */         
/*     */         case 168:
/* 365 */           SaveGameManager.Save_Civs_Data_EventsData();
/*     */           break;
/*     */         
/*     */         case 170:
/* 369 */           SaveGameManager.Save_Civs_Data_EventsData2();
/*     */           break;
/*     */         
/*     */         case 172:
/* 373 */           SaveGameManager.Save_Civs_Data_EventsData3();
/*     */           break;
/*     */         
/*     */         case 175:
/* 377 */           SaveGameManager.Save_Civs_Data();
/*     */           break;
/*     */         
/*     */         case 178:
/* 381 */           SaveGameManager.Save_Civs_Data2();
/*     */           break;
/*     */         
/*     */         case 181:
/* 385 */           SaveGameManager.Save_Civs_Data3();
/*     */           break;
/*     */         
/*     */         case 183:
/* 389 */           SaveGameManager.Save_Civs_Data4();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 186:
/* 394 */           SaveGameManager.Save_Player_Data();
/*     */           break;
/*     */         
/*     */         case 188:
/* 398 */           SaveGameManager.Save_Player_Stats();
/*     */           break;
/*     */         
/*     */         case 191:
/* 402 */           SaveGameManager.Save_Player_Stats2();
/*     */           break;
/*     */         
/*     */         case 193:
/* 406 */           SaveGameManager.Save_Player_Stats3();
/*     */           break;
/*     */         
/*     */         case 195:
/* 410 */           SaveGameManager.Save_Map_AlliancesSpecial();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 198:
/* 415 */           SaveGameManager.Save_Map_Data_Battles();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 202:
/* 420 */           SaveGameManager.Save_Rebels_Data_MoveUnits();
/*     */           break;
/*     */         
/*     */         case 205:
/* 424 */           SaveGameManager.Save_Rebels_Data();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 208:
/* 429 */           SaveGameManager.Save_Civs_Data_AI_Merge();
/*     */           break;
/*     */         
/*     */         case 211:
/* 433 */           SaveGameManager.Save_Civs_Data_AI_CreateNewArmy();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 213:
/* 438 */           SaveGameManager.Save_Civs_Data_AI_Diplomacy();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 215:
/* 443 */           SaveGameManager.Save_Civs_Data_AI_Budget();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 218:
/* 448 */           Game.stats.saveStats();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 221:
/* 453 */           SaveGameManager.Save_Provinces_Data_Vassals();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 223:
/* 458 */           if (SteamMultiManager.hasPendingHotJoinSnapshot()) {
/* 459 */             SteamMultiManager.finishPendingHotJoinSnapshot();
/*     */           }
/* 461 */           Game.menuManager.setViewIDWithoutAnimation(goToMenu);
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 470 */     } catch (Exception exception) {
/* 471 */       CFG.LOG(Game.lang.get("Saving") + ": " + Game.lang.get("Saving"));
/* 472 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 475 */     this.iStepID++;
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menus\LoadSave\Menu_LoadSavingGame.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */