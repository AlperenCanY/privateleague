/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncAlliance;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncDefensivePacts;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncGuarantee;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncNonAggression;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncTruces;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Advisors;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Generals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncArmies;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncBuildings;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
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
/*     */ class null
/*     */   extends Game.SimpleTask
/*     */ {
/*     */   null(String paramString) {
/*  66 */     super(paramString);
/*     */   } public void update() {
/*  68 */     M_SyncTechnologiesInitGame.serializeData();
/*     */     
/*  70 */     M_SyncProvincesCivs.serializeData();
/*     */     
/*  72 */     M_SyncProvinces.serializeProvinces();
/*  73 */     M_SyncProvincesCores.serializeData();
/*  74 */     M_SyncProvincesPopulation.serializeData();
/*  75 */     M_SyncBuildings.serializeData();
/*     */     
/*  77 */     M_SyncArmies.serializeArmies();
/*     */     
/*  79 */     M_GameState.serializeGameState();
/*     */ 
/*     */     
/*  82 */     M_SyncCivilizationsData.serializeCivilizations_All();
/*     */     
/*  84 */     M_GV_Advisors.serializeData();
/*  85 */     M_GV_Generals.serializeData();
/*     */     
/*  87 */     M_SyncGeneralsNotAssigned.serializeData();
/*     */     
/*  89 */     M_Ruler.serializeRulers();
/*     */     
/*  91 */     M_Advisor.serializeAdvisors_Synchronize();
/*     */     
/*  93 */     M_SyncRelations.serializeData_All();
/*  94 */     M_SyncTruces.serializeData_All();
/*  95 */     M_SyncRivals.serializeData_All();
/*  96 */     M_SyncAlliance.serializeData_All();
/*  97 */     M_SyncNonAggression.serializeData_All();
/*  98 */     M_SyncDefensivePacts.serializeData_All();
/*  99 */     M_SyncGuarantee.serializeData_All();
/* 100 */     M_SyncMilitaryAccess.serializeData_All();
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_StartGame$1.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */