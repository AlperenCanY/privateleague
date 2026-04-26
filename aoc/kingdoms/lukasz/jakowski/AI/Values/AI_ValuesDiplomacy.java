/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Values;
/*     */ 
/*     */ public class AI_ValuesDiplomacy
/*     */ {
/*   5 */   public int AI_LIMIT_IMPROVING_RELATIONS = 2;
/*   6 */   public int AI_LIMIT_DECREASING_RELATIONS = 2;
/*     */   
/*   8 */   public int AI_CLEAR_IMPROVE_RELATIONS_CHANCE = 25;
/*   9 */   public int AI_CLEAR_DECREASE_RELATIONS_CHANCE = 25;
/*     */   
/*  11 */   public float AI_IMPROVE_RELATIONS_DISTANCE_SCORE = 0.5F;
/*  12 */   public int AI_IMPROVE_RELATIONS_DISTANCE_SCORE_RANDOM = 40;
/*  13 */   public float AI_IMPROVE_RELATIONS_DISTANCE_SCORE_EXTRA_DIFFERENT_RELIGION = 0.75F;
/*     */   
/*  15 */   public int AI_IMPROVE_RELATIONS_NEIGHBORS_OF_NEIGHBORS = 20;
/*  16 */   public int AI_IMPROVE_RELATIONS_BEST_CIVS_RANDOMLY = 40;
/*     */   
/*  18 */   public float AI_IMPROVE_RELATIONS_SECOND_SCORE = 0.05F;
/*  19 */   public int AI_IMPROVE_RELATIONS_SECOND_SCORE_RANDOM = 25;
/*     */   
/*  21 */   public float AI_IMPROVE_RELATIONS_WITH_VASSAL_IF_RELATIONS_BELOW = -5.0F;
/*     */   
/*  23 */   public int AI_IMPROVE_RELATIONS_SEND_GIFT_CHANCE = 5;
/*  24 */   public int AI_IMPROVE_RELATIONS_SEND_GIFT_CLICKS = 1;
/*  25 */   public int AI_IMPROVE_RELATIONS_SEND_GIFT_CLICKS_RANDOM = 2;
/*     */ 
/*     */   
/*     */   public boolean AI_DAMAGE_RELATIONS_PRIORITIZE_TRIBAL = true;
/*     */   
/*  30 */   public int AI_DAMAGE_RELATIONS_PRIORITIZE_TRIBAL_CHANCE = 80;
/*     */   
/*  32 */   public int AI_DAMAGE_RELATIONS_NUM_TO_CHOOSE_FROM = 10;
/*     */   
/*  34 */   public float AI_DAMAGE_RELATIONS_INCOME_MODIFIER = 2.0F;
/*  35 */   public float AI_DAMAGE_RELATIONS_MANPOWER_MODIFIER = 1.75F;
/*  36 */   public float AI_DAMAGE_RELATIONS_REGIMENTS_MODIFIER = 1.5F;
/*     */ 
/*     */ 
/*     */   
/*  40 */   public int AI_PREPARE_FOR_WAR_CHANCE = 45;
/*  41 */   public int AI_PREPARE_FOR_WAR_RANDOM_MAX = 1000;
/*     */   
/*  43 */   public float AI_PREPARE_FOR_WAR_ONLY_IF_MANPOWER_PERC_OVER = 0.68F;
/*  44 */   public float AI_PREPARE_FOR_WAR_ONLY_IF_CIV_STABILITY_IS_BELOW_100 = 0.134F;
/*  45 */   public float AI_PREPARE_FOR_WAR_ONLY_IF_AE_IS_BELOW = 42.5F;
/*     */   
/*  47 */   public float AI_PREPARE_FOR_WAR_ONLY_IF_GOLD_OVER = -25.0F;
/*     */   
/*     */   public boolean AI_PREPARE_FOR_WAR_PRIORITIZE_TRIBAL = true;
/*  50 */   public int AI_PREPARE_FOR_WAR_PRIORITIZE_NEIGBORS_TRIBAL_CHANCE = 74;
/*     */   
/*  52 */   public int AI_CONQUER_OWN_VASSALS_CHANCE = 68;
/*     */   
/*  54 */   public int AI_PREPARE_FOR_WAR_CLOSEST_CIV_CHANCE = 88;
/*  55 */   public int AI_PREPARE_FOR_WAR_CLOSEST_CIV_CIVS_LIMIT = 5;
/*     */   
/*  57 */   public int AI_PREPARE_FOR_WAR_AGAINST_OWN_VASSAL_CHANCE = 6;
/*     */   
/*  59 */   public float AI_PREPARE_FOR_WAR_DECREASE_RELATIONS_MODIFIER = 1.23F;
/*  60 */   public int AI_PREPARE_FOR_WAR_TURNS_MIN = 180;
/*  61 */   public int AI_PREPARE_FOR_WAR_TURNS_RANDOM = 180;
/*     */   
/*  63 */   public int AI_PREPARE_FOR_WAR_CHECK_LIMIT = 5;
/*     */   
/*  65 */   public int AI_PREPARE_FOR_WAR_DECLARE_WAR_IMMEDIATELY_IF_POSSIBLE_CHANCE = 28;
/*     */ 
/*     */ 
/*     */   
/*  69 */   public int AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_TOP_RANK_CIVS = 4;
/*  70 */   public int AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_TOP_RANK_CIVS_CHANCE = 19;
/*     */   
/*  72 */   public float AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_PRIORITIZE_CONTINENT_MODIFIER = 0.2F;
/*     */   
/*  74 */   public int AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_LIMIT = 10;
/*     */ 
/*     */ 
/*     */   
/*  78 */   public int AI_PREPARE_FOR_WAR_CIVS_LIMIT = 2;
/*     */ 
/*     */ 
/*     */   
/*  82 */   public int AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_RANDOM_NUMBER = 100;
/*     */   
/*  84 */   public int AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CLOSEST_CIV_ALL_PROVINCES_CHANCE = 78;
/*  85 */   public int AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CLOSEST_CIV_CAPITAL_CHANCE = 95;
/*     */   
/*  87 */   public int AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_PROVINCES_CHANCE = 96;
/*  88 */   public int AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_MANPOWER_MAX_CHANCE = 97;
/*  89 */   public int AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_REGIMENTS_CHANCE = 98;
/*     */ 
/*     */ 
/*     */   
/*  93 */   public int AI_PREPARE_FOR_WAR_SEND_INSULT_IF_RELATIONS_OVER = 25;
/*  94 */   public int AI_PREPARE_FOR_WAR_SEND_INSULT_IF_RELATIONS_OVER_RANDOM_CHANCE = 7;
/*  95 */   public int AI_PREPARE_FOR_WAR_SEND_INSULT_CHANCE = 13;
/*     */ 
/*     */   
/*     */   public boolean AI_CAN_DECLARE_WAR_IF_AT_WAR = false;
/*     */   
/* 100 */   public int AI_DECLARE_WARS_LIMIT_PER_UPDATE = 1;
/*     */   
/* 102 */   public float AI_DECLARE_WAR_ONLY_IF_MANPOWER_PERC_OVER = 0.52F;
/* 103 */   public float AI_DECLARE_WAR_ONLY_IF_GOLD_OVER = -100.0F;
/*     */   
/* 105 */   public float AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER = 0.85F;
/* 106 */   public float AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER_DEFENDERS = 0.9F;
/* 107 */   public float AI_DECLARE_WAR_DEFENDER_REGIMENTS_MODIFIER = 0.9F;
/* 108 */   public float AI_DECLARE_WAR_DEFENDER_REGIMENTS_LIMIT_MODIFIER = 0.72F;
/*     */ 
/*     */ 
/*     */   
/* 112 */   public int AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TURNS_MIN = 0;
/* 113 */   public int AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TURNS_RANDOM = 74;
/*     */   
/* 115 */   public int AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TRIBAL_TURNS_MIN = 900;
/* 116 */   public int AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TRIBAL_TURNS_RANDOM = 101;
/*     */ 
/*     */ 
/*     */   
/* 120 */   public float AI_DEMAND_MILITARY_ACCESS_COST_MODIFIER = 0.2F;
/*     */   
/* 122 */   public int AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW = 20;
/* 123 */   public int AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_RIVAL = 10;
/* 124 */   public int AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_DIFFERENT_RELIGION = 15;
/* 125 */   public int AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_DIFFERENT_GOVERNMENT = 10;
/*     */ 
/*     */ 
/*     */   
/* 129 */   public int AI_PLAYER_LOW_ARMY_REGIMENTS_BELOW = 12;
/* 130 */   public float AI_PLAYER_LOW_ARMY_REGIMENTS_BELOW_PERC_OF_MAX = 0.52F;
/*     */   
/* 132 */   public int AI_PLAYER_LOW_ARMY_REACT_AFTER_X_DAYS = 1278;
/* 133 */   public int AI_PLAYER_LOW_ARMY_REACT_CIVS_LIMIT = 9;
/*     */   
/* 135 */   public float AI_PLAYER_LOW_ARMY_REACT_PLAYERS_REGIMENTS_LIMIT_MODIFIER = 0.3F;
/*     */ 
/*     */ 
/*     */   
/* 139 */   public int AI_ALLIANCE_NEIGH_OF_NEIGH_OF_NEIGH_CHANCE = 14;
/*     */   
/* 141 */   public int AI_FIND_ALLY_EXPIRE = 2555;
/* 142 */   public int AI_FIND_PACT_EXPIRE = 2555;
/*     */   
/* 144 */   public float AI_ALLY_SCORE_DISTANCE = 25.0F;
/*     */   
/* 146 */   public float AI_ALLY_SCORE_RELATIONS = 5.0F;
/*     */   
/* 148 */   public float AI_ALLY_SCORE_RANK_SCORE = 10.0F;
/* 149 */   public float AI_ALLY_SCORE_HAVE_THE_SAME_RIVAL = 2.5F;
/*     */   
/* 151 */   public float AI_ALLY_SCORE_RELIGION_THE_SAME = 10.0F;
/* 152 */   public float AI_ALLY_SCORE_RELIGION_THE_SAME_GROUP = 5.0F;
/* 153 */   public float AI_ALLY_SCORE_RELIGION_DIFFERENT_GROUP = -12.5F;
/*     */   
/* 155 */   public float AI_ALLY_SCORE_GOVERNMENT_THE_SAME = 7.5F;
/* 156 */   public float AI_ALLY_SCORE_GOVERNMENT_THE_SAME_GROUP = 5.0F;
/* 157 */   public float AI_ALLY_SCORE_GOVERNMENT_DIFFERENT_GROUP = -15.0F;
/*     */ 
/*     */ 
/*     */   
/* 161 */   public int AI_SIGN_PACT_DEFENSIVE_NON_AGGRESSION_LIMIT = 1;
/* 162 */   public float AI_SIGN_PACT_MIN_RELATIONS = 28.0F;
/*     */   
/* 164 */   public int AI_SIGN_PACT_DEFENSIVE_CHANCE = 42;
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Values\AI_ValuesDiplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */