/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Values;
/*     */ 
/*     */ public class AI_ValuesBuild
/*     */ {
/*   5 */   public float BUILD_SCORE_MIN = 10000.0F;
/*     */ 
/*     */   
/*     */   public boolean BUILD_INVEST_AT_WAR = false;
/*     */ 
/*     */   
/*     */   public boolean BUILD_PRIORITIZE_RESEARCH = true;
/*     */ 
/*     */   
/*  14 */   public float BUILD_PRIORITIZE_RESEARCH_PERC = 0.82F;
/*  15 */   public int BUILD_PRIORITIZE_RESEARCH_BUILD_LIMIT = 1;
/*  16 */   public int BUILD_PRIORITIZE_RESEARCH_BUILD_LIMIT_RANDOM = 2;
/*     */   
/*  18 */   public float MAX_RESEARCH_EXPENSES_PERC_OF_INCOME = 0.135F;
/*     */ 
/*     */ 
/*     */   
/*  22 */   public float BUILD_PRIORITIZE_ECONOMY_IF_INCOME_BELOW = 8.2F;
/*     */   
/*  24 */   public float UPGRADE_CAPITAL_BUILDINGS_IF_INCOME_OVER = 9.99F;
/*  25 */   public int UPGRADE_CAPITAL_BUILDINGS_LIMIT = 1;
/*     */ 
/*     */ 
/*     */   
/*  29 */   public float BUILD_MIN_BALANCE = 1.0F;
/*  30 */   public float BUILD_RESEARCH_MIN_BALANCE = 2.2F;
/*     */   
/*  32 */   public int BUILD_CHANGE_BUILDING_CHANCE = 25;
/*     */   
/*  34 */   public int BUILD_CHANGE_UPGRADE_CAPITAL_BUILDING_CHANCE = 40;
/*     */   
/*  36 */   public int BUILD_MAX_RESEARCH_UPGRADE_CAPITAL_CHANCE = 35;
/*     */   
/*  38 */   public int DONT_BUILD_LEGACY_BUILDING_IF_LEGACY_OVER = 500;
/*     */   
/*  40 */   public int CHOOSE_BUILD_TYPE_LIMIT = 3;
/*     */   
/*  42 */   public int[] BUILD_LIMIT = new int[] { 6, 5, 2, 4, 2, 3, 1, 1, 3, 6, 4, 2, 1, 2, 4 };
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
/*  59 */   public int[] BUILD_SCORE_CAPITAL = new int[] { 125, 100, 75, 25 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  65 */   public int BUILD_SCORE_CAPITAL_TOTAL = 275;
/*     */   
/*  67 */   public int BUILD_RESOURCE_PROVINCES = 28;
/*     */ 
/*     */ 
/*     */   
/*  71 */   public int BUILD_NO_BUILDINGS_NEXT_TYPE = 60;
/*  72 */   public int BUILD_NO_BUILDINGS_INVEST_ECONOMY = 80;
/*  73 */   public int BUILD_NO_BUILDINGS_TAX_EFFICIENCY = 90;
/*  74 */   public int BUILD_NO_BUILDINGS_PRODUCTION_BUILDING = 100;
/*     */ 
/*     */ 
/*     */   
/*  78 */   public int INVEST_IN_ECONOMY_RANDOM = 4;
/*  79 */   public int INCREASE_TAX_EFFICIENCY_RANDOM = 3;
/*  80 */   public int DEVELOP_INFRASTRUCTURE_RANDOM = 3;
/*  81 */   public int INCREASE_MANPOWER_RANDOM = 4;
/*  82 */   public int INCREASE_GROWTH_RATE_RANDOM = 4;
/*     */   
/*  84 */   public int INVEST_IN_ECONOMY_AFTER_INCREASE_TAXATION_IN_PROVINCE_CHANCE = 42;
/*     */   
/*  86 */   public int INVEST_IN_ECONOMY_SCORE_RANDOM = 15;
/*  87 */   public int INVEST_IN_ECONOMY_SCORE_GROWTH_RATE = 25;
/*  88 */   public int INVEST_IN_ECONOMY_SCORE_DISTANCE = 35;
/*  89 */   public int INVEST_IN_ECONOMY_SCORE_PAYOFF = 70;
/*     */   
/*  91 */   public int INVEST_IN_ECONOMY_MAX_VALUE_INCREASE_GROWTH_RATE_CHANCE = 71;
/*     */   
/*  93 */   public int INCREASE_TAX_EFFICIENCY_SCORE_RANDOM = 10;
/*  94 */   public int INCREASE_TAX_EFFICIENCY_SCORE_GROWTH_RATE = 20;
/*  95 */   public int INCREASE_TAX_EFFICIENCY_SCORE_DISTANCE = 30;
/*     */   
/*  97 */   public int DEVELOP_INFRASTRUCTURE_SCORE_RANDOM = 10;
/*  98 */   public int DEVELOP_INFRASTRUCTURE_SCORE_GROWTH_RATE = 20;
/*  99 */   public int DEVELOP_INFRASTRUCTURE_SCORE_DISTANCE = 30;
/*     */   
/* 101 */   public int INCREASE_MANPOWER_SCORE_RANDOM = 10;
/*     */   
/* 103 */   public int INCREASE_GROWTH_RATE_SCORE_RANDOM = 75;
/*     */ 
/*     */ 
/*     */   
/* 107 */   public int INVEST_IN_ECONOMY_MIN_LEFT_GOLD = 65;
/* 108 */   public int INCREASE_TAX_EFFICIENCY_MIN_LEFT_GOLD = 90;
/* 109 */   public int INCREASE_MANPOWER_MIN_LEFT_GOLD = 150;
/* 110 */   public int INCREASE_GROWTH_RATE_MIN_LEFT_GOLD = 150;
/* 111 */   public int DEVELOP_INFRASTRUCTURE_MIN_LEFT_GOLD = 75;
/*     */ 
/*     */ 
/*     */   
/* 115 */   public float BUILD_SCORE_SAME_CONTINENT_AS_CAPITAL = 10.0F;
/* 116 */   public float BUILD_SCORE_DISTANCE_FROM_CAPITAL = -250.0F;
/*     */   
/* 118 */   public float BUILD_SCORE_PER_PROVINCE_MAINTENANCE_REDUCTION = 0.5F;
/*     */   
/* 120 */   public float BUILD_SCORE_TERRAIN_CONSTRUCTION_COST = 50.0F;
/* 121 */   public float BUILD_SCORE_CONSTRUCTION_COST = 50.0F;
/*     */   
/* 123 */   public float BUILD_SCORE_PER_INFRASTRUCTURE = 25.0F;
/* 124 */   public float BUILD_SCORE_PER_GROWTH_RATE = 0.25F;
/*     */   
/* 126 */   public float BUILD_SCORE_PER_TAX_EFFICIENCY = 0.5F;
/* 127 */   public float BUILD_SCORE_PER_ECONOMY = 0.5F;
/* 128 */   public float BUILD_SCORE_PER_MANPOWER = 0.5F;
/*     */   
/* 130 */   public float BUILD_SCORE_PER_PRICE_OF_RESOURCE = 12.5F;
/*     */   
/* 132 */   public float BUILD_SCORE_PER_PROVINCE_VALUE = 10.0F;
/*     */   
/* 134 */   public float BUILD_SCORE_CONSTRUCTED_BUILDINGS_MODIFIER = 0.35F;
/*     */ 
/*     */ 
/*     */   
/* 138 */   public float BUILD_SCORE_NON_CORE = -750.0F;
/* 139 */   public float BUILD_SCORE_DIFFERENT_RELIGION = -750.0F;
/*     */ 
/*     */ 
/*     */   
/* 143 */   public float BUILD_SCORE_RESEARCH_PER_GROWTH_RATE = 0.25F;
/* 144 */   public float BUILD_SCORE_MANPOWER_PER_GROWTH_RATE = 1.0F;
/* 145 */   public float BUILD_SCORE_TAX_EFFICIENCY_PER_GROWTH_RATE = 1.5F;
/*     */ 
/*     */ 
/*     */   
/* 149 */   public int BUILD_WONDER_CHANCE = 17;
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Values\AI_ValuesBuild.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */