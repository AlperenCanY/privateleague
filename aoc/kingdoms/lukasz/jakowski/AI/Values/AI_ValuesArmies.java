/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Values;
/*     */ 
/*     */ public class AI_ValuesArmies
/*     */ {
/*   5 */   public float RECRUIT_ARMY_REGIMENTS_LIMIT_PREPARING_FOR_WAR = 1.25F;
/*   6 */   public float RECRUIT_ARMY_REGIMENTS_LIMIT_AT_WAR = 1.75F;
/*     */   
/*   8 */   public int RECRUIT_ARMY_MIN_NUM_OF_REGIMENTS = 3;
/*   9 */   public int RECRUIT_ARMY_SCORE_PER_REGIMENT = -50;
/*     */   
/*  11 */   public int RECRUIT_ARMY_EXPIRES_DAYS = 365;
/*     */ 
/*     */ 
/*     */   
/*  15 */   public float MILITARY_SPENDINGS_PERC_OF_MAX_INCOME = 0.33F;
/*  16 */   public float MILITARY_SPENDINGS_PERC_OF_MAX_INCOME_DISBAND = 0.39F;
/*     */   
/*  18 */   public float RECRUIT_ARMY_MIN_BALANCE_LEFT = 1.74F;
/*  19 */   public float RECRUIT_ARMY_MIN_BALANCE_LEFT_RESEARCH_COST_MODIFIER = 0.95F;
/*     */   
/*  21 */   public float RECRUIT_ARMY_UNIT_MAINTENANCE_COST_MODIFIER = 1.12F;
/*     */   
/*  23 */   public float DISBAND_ARMIES_IF_BALANCE_BELOW = 0.66F;
/*  24 */   public float DISBAND_ARMIES_IF_BALANCE_BELOW_PREPARING_FOR_WAR = -1.57F;
/*     */ 
/*     */ 
/*     */   
/*  28 */   public int RECRUIT_MERCENARIES_ACTION_LIMIT = 4;
/*  29 */   public int RECRUIT_MERCENARIES_MIN_REGIMENTS = 8;
/*     */   
/*  31 */   public float RECRUIT_MERCENARIES_IF_MANPOWER_BELOW_MODIFIER = 3.7F;
/*     */   
/*  33 */   public float RECRUIT_MERCENARIES_ENEMY_ARMIES_MODIFIER = 1.15F;
/*  34 */   public float RECRUIT_MERCENARIES_OWN_ARMIES_MODIFIER = 0.9F;
/*     */ 
/*     */ 
/*     */   
/*  38 */   public float SCORE_REORGANIZE_ARMY_CAPITAL = 10000.0F;
/*     */   
/*  40 */   public float SCORE_REORGANIZE_ARMY_PROVINCE_INCOME = 10.0F;
/*  41 */   public float SCORE_REORGANIZE_ARMY_ECONOMY = 1.25F;
/*  42 */   public float SCORE_REORGANIZE_ARMY_GROWTH_RATE = 1.0F;
/*     */   
/*  44 */   public float SCORE_REORGANIZE_ARMY_DISTANCE = -100.0F;
/*     */   
/*  46 */   public int REORGANIZE_MAX_NUMBER_OF_REGIMENTS_OVER_MAX = 2;
/*     */   
/*  48 */   public int REORGANIZE_MERGE_ALL_IN_PROVINCE_WITH_REGIMENTS_BELOW = 6;
/*     */ 
/*     */ 
/*     */   
/*  52 */   public float SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_PROVINCE_INCOME = 10.0F;
/*  53 */   public float SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_BORDERS_WITH_CIV = 17.5F;
/*     */   
/*  55 */   public float SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_DISTANCE = -100.0F;
/*     */   
/*  57 */   public float SCORE_REORGANIZE_ARMY_PREPARE_FOR_WAR_CAPITAL = 5.0F;
/*     */ 
/*     */ 
/*     */   
/*  61 */   public int AT_WAR_MERGE_ALL_ARMIES_WITH_REGIMENTS_BELOW = 7;
/*     */   
/*  63 */   public int AT_WAR_MOVE_ARMY_TO_DEFEND_CAPITAL_RANDOM = 32;
/*  64 */   public int AT_WAR_MOVE_ARMY_TO_DEFEND_CAPITAL_IF_NUM_OF_PROVINCES_BELOW = 4;
/*     */   
/*  66 */   public int AT_WAR_MOVE_ARMY_CHOOSE_BEST_PROVINCE_CHANCE = 8;
/*  67 */   public int AT_WAR_MOVE_ARMY_BEST_PROVINCES_LIMIT = 4;
/*     */   
/*  69 */   public int AT_WAR_MOVE_ARMY_CANT_REACH_RANDOM_PROVINCES_LIMIT = 8;
/*     */   
/*  71 */   public int AT_WAR_DEFEND_IF_NUM_OF_REGIMENTS_BELOW = 6;
/*     */   
/*  73 */   public float AT_WAR_DEFEND_IF_ARMY_MORALE_BELOW = 1.0F;
/*  74 */   public float AT_WAR_DEFEND_IF_ARMY_MANPOWER_BELOW = 0.73F;
/*  75 */   public int AT_WAR_DEFEND_IF_CIV_MANPOWER_OVER = 3300;
/*     */   
/*  77 */   public int AT_WAR_WAIT_IF_IN_RECRUITMENT_AND_REGIMENTS_BELOW = 8;
/*     */   
/*  79 */   public int AT_WAR_DEFEND_IN_ENEMY_TERRITORY_DO_NOTHING = 12;
/*  80 */   public int AT_WAR_DEFEND_IN_ENEMY_TERRITORY_MOVE_TO_CLOSEST_PROVINCE = 55;
/*  81 */   public int AT_WAR_DEFEND_IN_ENEMY_TERRITORY_MOVE_TO_CAPITAL = 95;
/*     */   
/*  83 */   public int AT_WAR_DEFEND_IN_OWN_TERRITORY_MOVE_TO_NEIGHBORING_PROVINCE = 43;
/*  84 */   public int AT_WAR_DEFEND_IN_OWN_TERRITORY_MOVE_TO_CAPITAL = 45;
/*     */   
/*  86 */   public int AT_WAR_NO_CONNECTIONS_DEFEND_CHANCE = 7;
/*     */   
/*  88 */   public int AT_WAR_NO_CONNECTION_DAYS = 365;
/*     */   
/*  90 */   public float AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_IF_PERC_OF_PROVINCES_THAT_ARE_OCCUPIED = 0.08F;
/*  91 */   public int AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_IF_WARSCORE_BELOW = -30;
/*  92 */   public int AT_WAR_MOVE_ARMY_TO_ENEMY_ARMIES_AT_ANY_COST_IF_WARSCORE_BELOW = -48;
/*     */ 
/*     */ 
/*     */   
/*  96 */   public float AT_WAR_MOVE_PROVINCE_SCORE_OCCUPIED_BY_REBELS = 5.0F;
/*  97 */   public float AT_WAR_MOVE_PROVINCE_SCORE_OCCUPIED_BY_ENEMY_CIV = 2.85F;
/*     */   
/*  99 */   public float AT_WAR_MOVE_PROVINCE_SCORE_UNDER_SIEGE_BY_REBELS = 10.0F;
/* 100 */   public float AT_WAR_MOVE_PROVINCE_SCORE_UNDER_SIEGE_BY_ENEMY_CIV = 3.75F;
/*     */   
/* 102 */   public float AT_WAR_MOVE_PROVINCE_SCORE_DEFAULT = 1.0F;
/*     */   
/* 104 */   public float AT_WAR_MOVE_PROVINCE_ALLIES_WAR_LEADER = 2.0F;
/* 105 */   public float AT_WAR_MOVE_PROVINCE_ALLIES_NOT_WAR_LEADER = 0.75F;
/*     */   
/* 107 */   public float AT_WAR_MOVE_PROVINCE_ALLIES_OCCUPIED_BY_REBELS = 0.5F;
/* 108 */   public float AT_WAR_MOVE_PROVINCE_ALLIES_OCCUPIED_BY_ENEMY_CIV = 0.45F;
/*     */   
/* 110 */   public float AT_WAR_MOVE_PROVINCE_ALLIES_UNDER_SIEGE = 0.5F;
/*     */   
/* 112 */   public float AT_WAR_MOVE_PROVINCE_ENEMY_WAR_LEADER_OCCUPIED = 0.95F;
/* 113 */   public float AT_WAR_MOVE_PROVINCE_ENEMY_WAR_LEADER_OCCUPIED_UNDER_SIEGE = 0.92F;
/*     */   
/* 115 */   public float AT_WAR_MOVE_ENEMY_ALLIES_PROVINCES = 0.5F;
/*     */   
/* 117 */   public float AT_WAR_MOVE_PROVINCE_DEFEND_OCCUPIED_BY_REBELS = 0.5F;
/* 118 */   public float AT_WAR_MOVE_PROVINCE_DEFEND_OCCUPIED_BY_ENEMY_CIV = 0.45F;
/*     */   
/* 120 */   public float AT_WAR_MOVE_PROVINCE_DEFEND_ENEMY_ARMY_IN_PROVINCE = 0.5F;
/*     */   
/* 122 */   public float AT_WAR_AFTER_MOVE_SCORE = 0.5F;
/* 123 */   public float AT_WAR_AFTER_MOVE_DEFEND_SCORE = 0.34F;
/*     */ 
/*     */ 
/*     */   
/* 127 */   public int CHANGE_BATTLE_TACTICS_CHANCE = 30;
/*     */ 
/*     */ 
/*     */   
/* 131 */   public int BATTLE_START_MIN_REGIMENTS = 4;
/* 132 */   public int BATTLE_START_MIN_REGIMENTS_RANDOM = 5;
/*     */   
/* 134 */   public int BATTLE_START_MIN_REGIMENTS_2 = 11;
/* 135 */   public int BATTLE_START_MIN_REGIMENTS_3 = 21;
/* 136 */   public int BATTLE_START_MIN_REGIMENTS_4 = 33;
/* 137 */   public int BATTLE_START_MIN_REGIMENTS_5 = 52;
/*     */   
/* 139 */   public int BATTLE_START_MOVE_ARMIES_RANDOM_CHANCE = 6;
/*     */   
/* 141 */   public float BATTLE_START_DONT_MOVE_IF_SIEGE_OVER = 0.9F;
/* 142 */   public int BATTLE_START_DONT_MOVE_IF_SIEGE_IN_PROGRESS = 12;
/*     */   
/* 144 */   public float BATTLE_START_DONT_MOVE_IF_MORALE_BELOW = 0.75F;
/* 145 */   public float BATTLE_START_DONT_MOVE_IF_ARMY_UNITS_BELOW_PERC = 0.68F;
/*     */   
/* 147 */   public int BATTLE_START_DONT_MOVE_IF_ARMY_IS_IN_MOVEMENT = 18;
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Values\AI_ValuesArmies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */