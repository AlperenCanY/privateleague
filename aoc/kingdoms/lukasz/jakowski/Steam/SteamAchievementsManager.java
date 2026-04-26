/*     */ package aoc.kingdoms.lukasz.jakowski.Steam;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ 
/*     */ 
/*     */ public class SteamAchievementsManager
/*     */ {
/*   8 */   public static String EVENT_RES = "EVENT_RES";
/*   9 */   public static String PROMOTE_ADVISOR = "PROMOTE_ADVISOR";
/*  10 */   public static String DROP_NUKE = "DROP_NUKE";
/*  11 */   public static String ALLIANCE = "ALLIANCE";
/*  12 */   public static String GOLDEN_SCIENCE = "GOLDEN_SCIENCE";
/*  13 */   public static String GOLDEN_MILITARY = "GOLDEN_MILITARY";
/*  14 */   public static String GOLDEN_PROSPERITY = "GOLDEN_PROSPERITY";
/*  15 */   public static String UNITE_HRE = "UNITE_HRE";
/*  16 */   public static String UNLOCK_LEGACY = "UNLOCK_LEGACY";
/*  17 */   public static String SPY = "SPY";
/*  18 */   public static String DECLARE_WAR = "DECLARE_WAR";
/*     */ 
/*     */ 
/*     */   
/*     */   public static void unlockAchievement(String key) {
/*     */     try {
/*  24 */       SteamManager.userStats.setAchievement(key);
/*  25 */       SteamManager.userStats.storeStats();
/*  26 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void unlockFormable(String tag) {
/*     */     try {
/*  33 */       String tagReal = Game.ideologiesManager.getRealTag(tag);
/*     */       
/*  35 */       if (tag.equals("adri3") || tagReal.equals("adri3")) {
/*  36 */         unlockAchievement("ADRIATIC_IMPERIUM");
/*     */       }
/*  38 */       else if (tag.equals("pol2") || tagReal.equals("pol2")) {
/*  39 */         unlockAchievement("COMMONWEALTH");
/*     */       }
/*  41 */       else if (tag.equals("afri") || tagReal.equals("afri")) {
/*  42 */         unlockAchievement("AFRICAN_UNION");
/*     */       }
/*  44 */       else if (tag.equals("alpi3") || tagReal.equals("alpi3")) {
/*  45 */         unlockAchievement("ALIPINE_IMPERIUM");
/*     */       }
/*  47 */       else if (tag.equals("anda3") || tagReal.equals("anda3")) {
/*  48 */         unlockAchievement("ANDALUCIA");
/*     */       }
/*  50 */       else if (tag.equals("arab") || tagReal.equals("arab")) {
/*  51 */         unlockAchievement("ARABIA");
/*     */       }
/*  53 */       else if (tag.equals("gatr3") || tagReal.equals("gatr3")) {
/*  54 */         unlockAchievement("AUSTRIAN_REICH");
/*     */       }
/*  56 */       else if (tag.equals("baby") || tagReal.equals("baby")) {
/*  57 */         unlockAchievement("BABYLON");
/*     */       }
/*  59 */       else if (tag.equals("gboh3") || tagReal.equals("gboh3")) {
/*  60 */         unlockAchievement("BOHEMIAN_EMPIRE");
/*     */       }
/*  62 */       else if (tag.equals("cary3") || tagReal.equals("cary3")) {
/*  63 */         unlockAchievement("CARPATHIAN_EMPIRE");
/*     */       }
/*  65 */       else if (tag.equals("carr") || tagReal.equals("carr")) {
/*  66 */         unlockAchievement("CARTHAGE");
/*     */       }
/*  68 */       else if (tag.equals("argg3") || tagReal.equals("argg3")) {
/*  69 */         unlockAchievement("CATALAN_IMPERIUM");
/*     */       }
/*  71 */       else if (tag.equals("cau3") || tagReal.equals("cau3")) {
/*  72 */         unlockAchievement("CAUCASIAN_EMPIRE");
/*     */       }
/*  74 */       else if (tag.equals("plai3") || tagReal.equals("plai3")) {
/*  75 */         unlockAchievement("CONFED_PLAINS");
/*     */       }
/*  77 */       else if (tag.equals("dalm2") || tagReal.equals("dalm2")) {
/*  78 */         unlockAchievement("DALMATIA");
/*     */       }
/*  80 */       else if (tag.equals("danu3") || tagReal.equals("danu3")) {
/*  81 */         unlockAchievement("DUNUBIAN");
/*     */       }
/*  83 */       else if (tag.equals("eagl3") || tagReal.equals("eagl3")) {
/*  84 */         unlockAchievement("EAGLE_UNION");
/*     */       }
/*  86 */       else if (tag.equals("evil3") || tagReal.equals("evil3")) {
/*  87 */         unlockAchievement("EVIL_SCOTLAND");
/*     */       }
/*  89 */       else if (tag.equals("east2") || tagReal.equals("east2")) {
/*  90 */         unlockAchievement("EASTERN_ROMAN");
/*     */       }
/*  92 */       else if (tag.equals("jauu3") || tagReal.equals("jauu3")) {
/*  93 */         unlockAchievement("EMPIRE_JAUNPUR");
/*     */       }
/*  95 */       else if (tag.equals("sarr3") || tagReal.equals("sarr3")) {
/*  96 */         unlockAchievement("SARDINES");
/*     */       }
/*  98 */       else if (tag.equals("eunn") || tagReal.equals("eunn")) {
/*  99 */         unlockAchievement("THE_EU");
/*     */       }
/* 101 */       else if (tag.equals("frc") || tagReal.equals("frc")) {
/* 102 */         unlockAchievement("FRANCONIA");
/*     */       }
/* 104 */       else if (tag.equals("gaja3") || tagReal.equals("gaja3")) {
/* 105 */         unlockAchievement("GAJAPATI");
/*     */       }
/* 107 */       else if (tag.equals("frak3") || tagReal.equals("frak3")) {
/* 108 */         unlockAchievement("GALLIAN");
/*     */       }
/* 110 */       else if (tag.equals("ger") || tagReal.equals("ger")) {
/* 111 */         unlockAchievement("GERMAN_EMPIRE");
/*     */       }
/* 113 */       else if (tag.equals("est") || tagReal.equals("est")) {
/* 114 */         unlockAchievement("ESTONIA");
/*     */       }
/* 116 */       else if (tag.equals("ghav") || tagReal.equals("ghav")) {
/* 117 */         unlockAchievement("GHAZNA");
/*     */       }
/* 119 */       else if (tag.equals("durr") || tagReal.equals("durr")) {
/* 120 */         unlockAchievement("DURRANI");
/*     */       }
/* 122 */       else if (tag.equals("cent") || tagReal.equals("cent")) {
/* 123 */         unlockAchievement("CENTRAL_AMERICA");
/*     */       }
/* 125 */       else if (tag.equals("nirr3") || tagReal.equals("nirr3")) {
/* 126 */         unlockAchievement("NIGER_EMPIRE");
/*     */       }
/* 128 */       else if (tag.equals("grc") || tagReal.equals("grc")) {
/* 129 */         unlockAchievement("GRAN_COLOMBIA");
/*     */       }
/* 131 */       else if (tag.equals("grea3") || tagReal.equals("grea3")) {
/* 132 */         unlockAchievement("GREATER_ASIA_CO");
/*     */       }
/* 134 */       else if (tag.equals("hans3") || tagReal.equals("hans3")) {
/* 135 */         unlockAchievement("HANSEATIC");
/*     */       }
/* 137 */       else if (tag.equals("iber") || tagReal.equals("iber")) {
/* 138 */         unlockAchievement("IBERIAN_UNION");
/*     */       }
/* 140 */       else if (tag.equals("lech3") || tagReal.equals("lech3")) {
/* 141 */         unlockAchievement("LICHITOW");
/*     */       }
/* 143 */       else if (tag.equals("inca") || tagReal.equals("inca")) {
/* 144 */         unlockAchievement("INCA_EMPIRE");
/*     */       }
/* 146 */       else if (tag.equals("indo3") || tagReal.equals("indo3")) {
/* 147 */         unlockAchievement("INDOCHINA_EMPIRE");
/*     */       }
/* 149 */       else if (tag.equals("ita") || tagReal.equals("ita")) {
/* 150 */         unlockAchievement("ITALY");
/*     */       }
/* 152 */       else if (tag.equals("jap") || tagReal.equals("jap")) {
/* 153 */         unlockAchievement("JAPAN");
/*     */       }
/* 155 */       else if (tag.equals("jur") || tagReal.equals("jur")) {
/* 156 */         unlockAchievement("JERUSALEM");
/*     */       }
/* 158 */       else if (tag.equals("keis3") || tagReal.equals("keis3")) {
/* 159 */         unlockAchievement("KAISERREICH");
/*     */       }
/* 161 */       else if (tag.equals("kek") || tagReal.equals("kek")) {
/* 162 */         unlockAchievement("KEKISTAN");
/*     */       }
/* 164 */       else if (tag.equals("gmag3") || tagReal.equals("gmag3")) {
/* 165 */         unlockAchievement("MAGHREB");
/*     */       }
/* 167 */       else if (tag.equals("int") || tagReal.equals("int")) {
/* 168 */         unlockAchievement("INTERMARIUM");
/*     */       }
/* 170 */       else if (tag.equals("ire") || tagReal.equals("ire")) {
/* 171 */         unlockAchievement("K_IRELAND");
/*     */       }
/* 173 */       else if (tag.equals("glat3") || tagReal.equals("glat3")) {
/* 174 */         unlockAchievement("LATIN_AMERICAN_UNION");
/*     */       }
/* 176 */       else if (tag.equals("rivi3") || tagReal.equals("rivi3")) {
/* 177 */         unlockAchievement("K_RIVIERA");
/*     */       }
/* 179 */       else if (tag.equals("sok") || tagReal.equals("sok")) {
/* 180 */         unlockAchievement("KOREAN_EMPIRE");
/*     */       }
/* 182 */       else if (tag.equals("lati") || tagReal.equals("lati")) {
/* 183 */         unlockAchievement("LATIN_EMPIRE");
/*     */       }
/* 185 */       else if (tag.equals("leva3") || tagReal.equals("leva3")) {
/* 186 */         unlockAchievement("LEVANT_EMPIRE");
/*     */       }
/* 188 */       else if (tag.equals("glux3") || tagReal.equals("glux3")) {
/* 189 */         unlockAchievement("LUXEMBOURG_EMPIRE");
/*     */       }
/* 191 */       else if (tag.equals("lot") || tagReal.equals("lot")) {
/* 192 */         unlockAchievement("LOTHARINGIA");
/*     */       }
/* 194 */       else if (tag.equals("mad") || tagReal.equals("mad")) {
/* 195 */         unlockAchievement("MADAGASCAR");
/*     */       }
/* 197 */       else if (tag.equals("magy3") || tagReal.equals("magy3")) {
/* 198 */         unlockAchievement("MAGYAR_EMPIRE");
/*     */       }
/* 200 */       else if (tag.equals("gmaj3") || tagReal.equals("gmaj3")) {
/* 201 */         unlockAchievement("MAJAPAHIT_E");
/*     */       }
/* 203 */       else if (tag.equals("mara") || tagReal.equals("mara")) {
/* 204 */         unlockAchievement("MARATHA_E");
/*     */       }
/* 206 */       else if (tag.equals("meko3") || tagReal.equals("meko3")) {
/* 207 */         unlockAchievement("MEKONG_EMPIRE");
/*     */       }
/* 209 */       else if (tag.equals("mex2") || tagReal.equals("mex2")) {
/* 210 */         unlockAchievement("MEXICAN_EMPIRE");
/*     */       }
/* 212 */       else if (tag.equals("mone3") || tagReal.equals("mone3")) {
/* 213 */         unlockAchievement("MONGOL_EMPIRE");
/*     */       }
/* 215 */       else if (tag.equals("nand3") || tagReal.equals("nand3")) {
/* 216 */         unlockAchievement("NANDA_EMPIRE");
/*     */       }
/* 218 */       else if (tag.equals("nors") || tagReal.equals("nors")) {
/* 219 */         unlockAchievement("NORTH_SEA_EMPIRE");
/*     */       }
/* 221 */       else if (tag.equals("pizz3") || tagReal.equals("pizz3")) {
/* 222 */         unlockAchievement("PIZZA_EMPIRE");
/*     */       }
/* 224 */       else if (tag.equals("occa") || tagReal.equals("occa")) {
/* 225 */         unlockAchievement("OCCITANIA");
/*     */       }
/* 227 */       else if (tag.equals("mya") || tagReal.equals("mya")) {
/* 228 */         unlockAchievement("PAGAN_EMPIRE");
/*     */       }
/* 230 */       else if (tag.equals("ira") || tagReal.equals("ira")) {
/* 231 */         unlockAchievement("PERSIAN_EMPIRE");
/*     */       }
/* 233 */       else if (tag.equals("red3") || tagReal.equals("red3")) {
/* 234 */         unlockAchievement("RED_SEA_EMPIRE");
/*     */       }
/* 236 */       else if (tag.equals("ratt") || tagReal.equals("ratt")) {
/* 237 */         unlockAchievement("RATTANAKOSIN");
/*     */       }
/* 239 */       else if (tag.equals("rash") || tagReal.equals("rash")) {
/* 240 */         unlockAchievement("RASHIDUN");
/*     */       }
/* 242 */       else if (tag.equals("mal") || tagReal.equals("mal")) {
/* 243 */         unlockAchievement("MALAYSIA");
/*     */       }
/* 245 */       else if (tag.equals("spqr") || tagReal.equals("spqr")) {
/* 246 */         unlockAchievement("ROME_E");
/*     */       }
/* 248 */       else if (tag.equals("cono3") || tagReal.equals("cono3")) {
/* 249 */         unlockAchievement("R_CONOSUR");
/*     */       }
/* 251 */       else if (tag.equals("rom") || tagReal.equals("rom")) {
/* 252 */         unlockAchievement("K_ROMANIA");
/*     */       }
/* 254 */       else if (tag.equals("rus2") || tagReal.equals("rus2")) {
/* 255 */         unlockAchievement("RUSSIAN_EMPIRE");
/*     */       }
/* 257 */       else if (tag.equals("gsca3") || tagReal.equals("gsca3")) {
/* 258 */         unlockAchievement("SCANDINAVIA");
/*     */       }
/* 260 */       else if (tag.equals("swab") || tagReal.equals("swab")) {
/* 261 */         unlockAchievement("SWABIA");
/*     */       }
/* 263 */       else if (tag.equals("swi") || tagReal.equals("swi")) {
/* 264 */         unlockAchievement("SWITZERLAND");
/*     */       }
/* 266 */       else if (tag.equals("uni") || tagReal.equals("uni")) {
/* 267 */         unlockAchievement("UNITED_KINGDOM");
/*     */       }
/* 269 */       else if (tag.equals("gbul3") || tagReal.equals("gbul3")) {
/* 270 */         unlockAchievement("TSAR_BULGARIA");
/*     */       }
/* 272 */       else if (tag.equals("uso") || tagReal.equals("uso")) {
/* 273 */         unlockAchievement("US_OCEANIA");
/*     */       }
/* 275 */       else if (tag.equals("somi3") || tagReal.equals("somi3")) {
/* 276 */         unlockAchievement("SOMALI_EMPIRE");
/*     */       }
/* 278 */       else if (tag.equals("gsg3") || tagReal.equals("gsg3")) {
/* 279 */         unlockAchievement("S_GERMAN_CONF");
/*     */       }
/*     */     
/* 282 */     } catch (Exception exception) {}
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\SteamAchievementsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */