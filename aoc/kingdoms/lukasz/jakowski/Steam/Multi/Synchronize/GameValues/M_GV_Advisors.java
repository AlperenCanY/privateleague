/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_GV_Advisors
/*     */ {
/*     */   public static void serializeData() {
/*     */     try {
/*  16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  18 */       buffer.putInt(M_MessageType.SYNC_GV_ADVISORS.ordinal());
/*     */       
/*  20 */       buffer.putInt(GameValues.advisors.ADVISOR_MAX_LVL);
/*     */       
/*  22 */       buffer.putFloat(GameValues.advisors.ADVISOR_PROMOTE_COST_PER_LEVEL);
/*  23 */       buffer.putFloat(GameValues.advisors.ADVISOR_PROMOTE_COST_LEGACY_PER_LEVEL);
/*  24 */       buffer.putFloat(GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL);
/*     */       
/*  26 */       buffer.putInt(GameValues.advisors.ADVISOR_YEARS_OLD_MIN);
/*  27 */       buffer.putInt(GameValues.advisors.ADVISOR_YEARS_OLD_RANDOM);
/*     */       
/*  29 */       buffer.putFloat(GameValues.advisors.ADVISOR_TAX_EFFICIENCY_MIN);
/*  30 */       buffer.putFloat(GameValues.advisors.ADVISOR_TAX_EFFICIENCY_RANDOM);
/*     */       
/*  32 */       buffer.putFloat(GameValues.advisors.ADVISOR_PROVINCE_MAINTENANCE_MIN);
/*  33 */       buffer.putFloat(GameValues.advisors.ADVISOR_PROVINCE_MAINTENANCE_RANDOM);
/*     */       
/*  35 */       buffer.putFloat(GameValues.advisors.ADVISOR_GROWTH_RATE_MIN);
/*  36 */       buffer.putFloat(GameValues.advisors.ADVISOR_GROWTH_RATE_RANDOM);
/*     */       
/*  38 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONSTRUCTION_TIME_MIN);
/*  39 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONSTRUCTION_TIME_RANDOM);
/*     */       
/*  41 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCREASE_MANPOWER_COST_MIN);
/*  42 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCREASE_MANPOWER_COST_RANDOM);
/*     */       
/*  44 */       buffer.putFloat(GameValues.advisors.ADVISOR_RECRUITMENT_TIME_MIN);
/*  45 */       buffer.putFloat(GameValues.advisors.ADVISOR_RECRUITMENT_TIME_RANDOM);
/*     */       
/*  47 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONSTRUCTION_COST_MIN);
/*  48 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONSTRUCTION_COST_RANDOM);
/*     */       
/*  50 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_MIN);
/*  51 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_RANDOM);
/*     */       
/*  53 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCREASE_TAX_EFFICIENCY_COST_MIN);
/*  54 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCREASE_TAX_EFFICIENCY_COST_RANDOM);
/*     */       
/*  56 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCREASE_GROWTH_RATE_COST_MIN);
/*  57 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCREASE_GROWTH_RATE_COST_RANDOM);
/*     */       
/*  59 */       buffer.putFloat(GameValues.advisors.ADVISOR_DEVELOP_INFRASTRUCTURE_COST_MIN);
/*  60 */       buffer.putFloat(GameValues.advisors.ADVISOR_DEVELOP_INFRASTRUCTURE_COST_RANDOM);
/*     */       
/*  62 */       buffer.putFloat(GameValues.advisors.ADVISOR_INVEST_COST_MIN);
/*  63 */       buffer.putFloat(GameValues.advisors.ADVISOR_INVEST_COST_RANDOM);
/*     */       
/*  65 */       buffer.putFloat(GameValues.advisors.ADVISOR_PRODUCTION_EFFICIENCY_MIN);
/*  66 */       buffer.putFloat(GameValues.advisors.ADVISOR_PRODUCTION_EFFICIENCY_RANDOM);
/*     */       
/*  68 */       buffer.putFloat(GameValues.advisors.ADVISOR_LOAN_INTEREST_MIN);
/*  69 */       buffer.putFloat(GameValues.advisors.ADVISOR_LOAN_INTEREST_RANDOM);
/*     */       
/*  71 */       buffer.putFloat(GameValues.advisors.ADVISOR_CORE_COST_MIN);
/*  72 */       buffer.putFloat(GameValues.advisors.ADVISOR_CORE_COST_RANDOM);
/*     */       
/*  74 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCOME_PRODUCTION_MIN);
/*  75 */       buffer.putFloat(GameValues.advisors.ADVISOR_INCOME_PRODUCTION_RANDOM);
/*     */       
/*  77 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONVERT_RELIGION_COST_MIN);
/*  78 */       buffer.putFloat(GameValues.advisors.ADVISOR_CONVERT_RELIGION_COST_RANDOM);
/*     */       
/*  80 */       buffer.putFloat(GameValues.advisors.ADVISOR_RESEARCH_MIN);
/*  81 */       buffer.putFloat(GameValues.advisors.ADVISOR_RESEARCH_RANDOM);
/*  82 */       buffer.putFloat(GameValues.advisors.ADVISOR_RESEARCH_RANDOM2);
/*     */       
/*  84 */       buffer.putFloat(GameValues.advisors.ADVISOR_LEGACY_MIN);
/*  85 */       buffer.putFloat(GameValues.advisors.ADVISOR_LEGACY_RANDOM);
/*     */       
/*  87 */       buffer.putFloat(GameValues.advisors.ADVISOR_MAX_MANPOWER_MIN);
/*  88 */       buffer.putFloat(GameValues.advisors.ADVISOR_MAX_MANPOWER_RANDOM);
/*     */       
/*  90 */       buffer.putFloat(GameValues.advisors.ADVISOR_UNITS_ATTACK_MIN);
/*  91 */       buffer.putFloat(GameValues.advisors.ADVISOR_UNITS_ATTACK_RANDOM);
/*     */       
/*  93 */       buffer.putFloat(GameValues.advisors.ADVISOR_UNITS_DEFENSE_MIN);
/*  94 */       buffer.putFloat(GameValues.advisors.ADVISOR_UNITS_DEFENSE_RANDOM);
/*     */       
/*  96 */       buffer.putFloat(GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_MIN);
/*  97 */       buffer.putFloat(GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_RANDOM);
/*     */       
/*  99 */       buffer.putFloat(GameValues.advisors.ADVISOR_GENERAL_ATTACK_MIN);
/* 100 */       buffer.putFloat(GameValues.advisors.ADVISOR_GENERAL_ATTACK_RANDOM);
/*     */       
/* 102 */       buffer.putFloat(GameValues.advisors.ADVISOR_GENERAL_DEFENSE_MIN);
/* 103 */       buffer.putFloat(GameValues.advisors.ADVISOR_GENERAL_DEFENSE_RANDOM);
/*     */       
/* 105 */       buffer.putFloat(GameValues.advisors.ADVISOR_IMPROVE_RELATIONS_MIN);
/* 106 */       buffer.putFloat(GameValues.advisors.ADVISOR_IMPROVE_RELATIONS_RANDOM);
/*     */       
/* 108 */       buffer.putFloat(GameValues.advisors.ADVISOR_RECRUIT_ARMY_COST_MIN);
/* 109 */       buffer.putFloat(GameValues.advisors.ADVISOR_RECRUIT_ARMY_COST_RANDOM);
/*     */       
/* 111 */       buffer.putFloat(GameValues.advisors.ADVISOR_ARMY_MAINTENANCE_MIN);
/* 112 */       buffer.putFloat(GameValues.advisors.ADVISOR_ARMY_MAINTENANCE_RANDOM);
/*     */       
/* 114 */       buffer.putFloat(GameValues.advisors.ADVISOR_ARMY_MOVEMENT_SPEED_MIN);
/* 115 */       buffer.putFloat(GameValues.advisors.ADVISOR_ARMY_MOVEMENT_SPEED_RANDOM);
/*     */       
/* 117 */       buffer.putFloat(GameValues.advisors.ADVISOR_SIEGE_EFFECTIVENESS_MIN);
/* 118 */       buffer.putFloat(GameValues.advisors.ADVISOR_SIEGE_EFFECTIVENESS_RANDOM);
/*     */       
/* 120 */       buffer.flip();
/*     */       
/* 122 */       SteamMultiManager.sendDataToPlayers(buffer);
/* 123 */     } catch (Exception ex) {
/* 124 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readData(ByteBuffer buffer) {
/*     */     try {
/* 130 */       GameValues.advisors.ADVISOR_MAX_LVL = buffer.getInt();
/*     */       
/* 132 */       GameValues.advisors.ADVISOR_PROMOTE_COST_PER_LEVEL = buffer.getFloat();
/* 133 */       GameValues.advisors.ADVISOR_PROMOTE_COST_LEGACY_PER_LEVEL = buffer.getFloat();
/* 134 */       GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL = buffer.getFloat();
/*     */       
/* 136 */       GameValues.advisors.ADVISOR_YEARS_OLD_MIN = buffer.getInt();
/* 137 */       GameValues.advisors.ADVISOR_YEARS_OLD_RANDOM = buffer.getInt();
/*     */       
/* 139 */       GameValues.advisors.ADVISOR_TAX_EFFICIENCY_MIN = buffer.getFloat();
/* 140 */       GameValues.advisors.ADVISOR_TAX_EFFICIENCY_RANDOM = buffer.getFloat();
/*     */       
/* 142 */       GameValues.advisors.ADVISOR_PROVINCE_MAINTENANCE_MIN = buffer.getFloat();
/* 143 */       GameValues.advisors.ADVISOR_PROVINCE_MAINTENANCE_RANDOM = buffer.getFloat();
/*     */       
/* 145 */       GameValues.advisors.ADVISOR_GROWTH_RATE_MIN = buffer.getFloat();
/* 146 */       GameValues.advisors.ADVISOR_GROWTH_RATE_RANDOM = buffer.getFloat();
/*     */       
/* 148 */       GameValues.advisors.ADVISOR_CONSTRUCTION_TIME_MIN = buffer.getFloat();
/* 149 */       GameValues.advisors.ADVISOR_CONSTRUCTION_TIME_RANDOM = buffer.getFloat();
/*     */       
/* 151 */       GameValues.advisors.ADVISOR_INCREASE_MANPOWER_COST_MIN = buffer.getFloat();
/* 152 */       GameValues.advisors.ADVISOR_INCREASE_MANPOWER_COST_RANDOM = buffer.getFloat();
/*     */       
/* 154 */       GameValues.advisors.ADVISOR_RECRUITMENT_TIME_MIN = buffer.getFloat();
/* 155 */       GameValues.advisors.ADVISOR_RECRUITMENT_TIME_RANDOM = buffer.getFloat();
/*     */       
/* 157 */       GameValues.advisors.ADVISOR_CONSTRUCTION_COST_MIN = buffer.getFloat();
/* 158 */       GameValues.advisors.ADVISOR_CONSTRUCTION_COST_RANDOM = buffer.getFloat();
/*     */       
/* 160 */       GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_MIN = buffer.getFloat();
/* 161 */       GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_RANDOM = buffer.getFloat();
/*     */       
/* 163 */       GameValues.advisors.ADVISOR_INCREASE_TAX_EFFICIENCY_COST_MIN = buffer.getFloat();
/* 164 */       GameValues.advisors.ADVISOR_INCREASE_TAX_EFFICIENCY_COST_RANDOM = buffer.getFloat();
/*     */       
/* 166 */       GameValues.advisors.ADVISOR_INCREASE_GROWTH_RATE_COST_MIN = buffer.getFloat();
/* 167 */       GameValues.advisors.ADVISOR_INCREASE_GROWTH_RATE_COST_RANDOM = buffer.getFloat();
/*     */       
/* 169 */       GameValues.advisors.ADVISOR_DEVELOP_INFRASTRUCTURE_COST_MIN = buffer.getFloat();
/* 170 */       GameValues.advisors.ADVISOR_DEVELOP_INFRASTRUCTURE_COST_RANDOM = buffer.getFloat();
/*     */       
/* 172 */       GameValues.advisors.ADVISOR_INVEST_COST_MIN = buffer.getFloat();
/* 173 */       GameValues.advisors.ADVISOR_INVEST_COST_RANDOM = buffer.getFloat();
/*     */       
/* 175 */       GameValues.advisors.ADVISOR_PRODUCTION_EFFICIENCY_MIN = buffer.getFloat();
/* 176 */       GameValues.advisors.ADVISOR_PRODUCTION_EFFICIENCY_RANDOM = buffer.getFloat();
/*     */       
/* 178 */       GameValues.advisors.ADVISOR_LOAN_INTEREST_MIN = buffer.getFloat();
/* 179 */       GameValues.advisors.ADVISOR_LOAN_INTEREST_RANDOM = buffer.getFloat();
/*     */       
/* 181 */       GameValues.advisors.ADVISOR_CORE_COST_MIN = buffer.getFloat();
/* 182 */       GameValues.advisors.ADVISOR_CORE_COST_RANDOM = buffer.getFloat();
/*     */       
/* 184 */       GameValues.advisors.ADVISOR_INCOME_PRODUCTION_MIN = buffer.getFloat();
/* 185 */       GameValues.advisors.ADVISOR_INCOME_PRODUCTION_RANDOM = buffer.getFloat();
/*     */       
/* 187 */       GameValues.advisors.ADVISOR_CONVERT_RELIGION_COST_MIN = buffer.getFloat();
/* 188 */       GameValues.advisors.ADVISOR_CONVERT_RELIGION_COST_RANDOM = buffer.getFloat();
/*     */       
/* 190 */       GameValues.advisors.ADVISOR_RESEARCH_MIN = buffer.getFloat();
/* 191 */       GameValues.advisors.ADVISOR_RESEARCH_RANDOM = buffer.getFloat();
/* 192 */       GameValues.advisors.ADVISOR_RESEARCH_RANDOM2 = buffer.getFloat();
/*     */       
/* 194 */       GameValues.advisors.ADVISOR_LEGACY_MIN = buffer.getFloat();
/* 195 */       GameValues.advisors.ADVISOR_LEGACY_RANDOM = buffer.getFloat();
/*     */       
/* 197 */       GameValues.advisors.ADVISOR_MAX_MANPOWER_MIN = buffer.getFloat();
/* 198 */       GameValues.advisors.ADVISOR_MAX_MANPOWER_RANDOM = buffer.getFloat();
/*     */       
/* 200 */       GameValues.advisors.ADVISOR_UNITS_ATTACK_MIN = buffer.getFloat();
/* 201 */       GameValues.advisors.ADVISOR_UNITS_ATTACK_RANDOM = buffer.getFloat();
/*     */       
/* 203 */       GameValues.advisors.ADVISOR_UNITS_DEFENSE_MIN = buffer.getFloat();
/* 204 */       GameValues.advisors.ADVISOR_UNITS_DEFENSE_RANDOM = buffer.getFloat();
/*     */       
/* 206 */       GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_MIN = buffer.getFloat();
/* 207 */       GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_RANDOM = buffer.getFloat();
/*     */       
/* 209 */       GameValues.advisors.ADVISOR_GENERAL_ATTACK_MIN = buffer.getFloat();
/* 210 */       GameValues.advisors.ADVISOR_GENERAL_ATTACK_RANDOM = buffer.getFloat();
/*     */       
/* 212 */       GameValues.advisors.ADVISOR_GENERAL_DEFENSE_MIN = buffer.getFloat();
/* 213 */       GameValues.advisors.ADVISOR_GENERAL_DEFENSE_RANDOM = buffer.getFloat();
/*     */       
/* 215 */       GameValues.advisors.ADVISOR_IMPROVE_RELATIONS_MIN = buffer.getFloat();
/* 216 */       GameValues.advisors.ADVISOR_IMPROVE_RELATIONS_RANDOM = buffer.getFloat();
/*     */       
/* 218 */       GameValues.advisors.ADVISOR_RECRUIT_ARMY_COST_MIN = buffer.getFloat();
/* 219 */       GameValues.advisors.ADVISOR_RECRUIT_ARMY_COST_RANDOM = buffer.getFloat();
/*     */       
/* 221 */       GameValues.advisors.ADVISOR_ARMY_MAINTENANCE_MIN = buffer.getFloat();
/* 222 */       GameValues.advisors.ADVISOR_ARMY_MAINTENANCE_RANDOM = buffer.getFloat();
/*     */       
/* 224 */       GameValues.advisors.ADVISOR_ARMY_MOVEMENT_SPEED_MIN = buffer.getFloat();
/* 225 */       GameValues.advisors.ADVISOR_ARMY_MOVEMENT_SPEED_RANDOM = buffer.getFloat();
/*     */       
/* 227 */       GameValues.advisors.ADVISOR_SIEGE_EFFECTIVENESS_MIN = buffer.getFloat();
/* 228 */       GameValues.advisors.ADVISOR_SIEGE_EFFECTIVENESS_RANDOM = buffer.getFloat();
/* 229 */     } catch (Exception ex) {
/* 230 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\GameValues\M_GV_Advisors.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */