/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopDate;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Game_Calendar
/*     */ {
/*  14 */   public static int TURN_ID = 1;
/*  15 */   public static int TURN_ID_HOST = 1;
/*  16 */   public static int HOUR = 0;
/*     */   
/*  18 */   public static int IMG_MANPOWER = 0;
/*  19 */   public static int IMG_MANPOWER_SPLIT = 0;
/*  20 */   public static int IMG_MANPOWER_DISBAND = 0;
/*  21 */   public static int IMG_MANPOWER_REORGANIZE = 0;
/*  22 */   public static int IMG_MANPOWER_MERGE = 0;
/*  23 */   public static int IMG_MANPOWER_UP = 0;
/*  24 */   public static int IMG_MANPOWER_TIME = 0;
/*     */   
/*  26 */   public static int IMG_TECHNOLOGY = 0;
/*  27 */   public static int IMG_ECONOMY = 0;
/*  28 */   public static int IMG_ECONOMY_UP = 0;
/*  29 */   public static int IMG_ECONOMY_DOWN = 0;
/*     */   
/*  31 */   public static int IMG_FORT_DEFENSE = 0;
/*     */ 
/*     */ 
/*     */   
/*  35 */   public static int CURRENT_AGEID = 0;
/*     */   
/*  37 */   public static int currentDay = 1;
/*  38 */   public static int currentMonth = 1;
/*  39 */   public static int currentYear = 2014;
/*     */   
/*  41 */   public static float GAME_SPEED = 1.0F;
/*  42 */   public static float GAME_SPEED_MIN = 0.5F;
/*  43 */   public static float GAME_SPEED_MAX = 2.0F;
/*     */   
/*  45 */   public static float UPDATE_NUM_OF_DAYS = 30.0F;
/*  46 */   public static int UPDATE_NUM_OF_DAYS_INT = 30;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean ENABLE_COLONIZATION_OF_WASTELAND = true;
/*     */ 
/*     */ 
/*     */   
/*  55 */   private static final int[] NUM_OF_DAYS_IN_MONTH = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int NUM_OF_DAYS = 365;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int NUM_OF_MONTHS = 12;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int getNumOfDaysInMonth(int nMonth) {
/*     */     try {
/*  75 */       return NUM_OF_DAYS_IN_MONTH[nMonth - 1];
/*  76 */     } catch (Exception ex) {
/*  77 */       return 28;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final String getCurrentDate() {
/*  82 */     return ((Game.HOURS_PER_TURN < 24) ? (((HOUR < 10) ? "0" : "") + HOUR + ":00, ") : "") + "" + currentDay + " " + getMonthName(currentMonth) + " " + Game.gameAges.getYear(currentYear);
/*     */   }
/*     */   
/*     */   public static final String getCurrentDate_Simple() {
/*  86 */     return ((Game.HOURS_PER_TURN < 24) ? (((HOUR < 10) ? "0" : "") + HOUR + ":00, ") : "") + "" + currentDay + " " + currentMonth + " " + Game.gameAges.getYear(currentYear);
/*     */   }
/*     */   
/*     */   public static final String getMonthName(int nMonth) {
/*  90 */     switch (nMonth) {
/*     */       case 1:
/*  92 */         return Game.lang.get("January");
/*     */       case 2:
/*  94 */         return Game.lang.get("February");
/*     */       case 3:
/*  96 */         return Game.lang.get("March");
/*     */       case 4:
/*  98 */         return Game.lang.get("April");
/*     */       case 5:
/* 100 */         return Game.lang.get("May");
/*     */       case 6:
/* 102 */         return Game.lang.get("June");
/*     */       case 7:
/* 104 */         return Game.lang.get("July");
/*     */       case 8:
/* 106 */         return Game.lang.get("August");
/*     */       case 9:
/* 108 */         return Game.lang.get("September");
/*     */       case 10:
/* 110 */         return Game.lang.get("October");
/*     */       case 11:
/* 112 */         return Game.lang.get("November");
/*     */       case 12:
/* 114 */         return Game.lang.get("December");
/*     */ 
/*     */       
/*     */       case 13:
/* 118 */         return Game.lang.get("January");
/*     */     } 
/*     */     
/* 121 */     return Game.lang.get("December");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateDateNextTurn() {
/* 128 */     nextDays(Game.gameAges.getAge_TurnDays(CURRENT_AGEID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String getNumOfDates_ByTurnID(int nTurnID) {
/* 134 */     if (nTurnID == TURN_ID) {
/* 135 */       return Game.lang.get("DaysX", 0);
/*     */     }
/* 137 */     if (nTurnID > TURN_ID) {
/* 138 */       List<Integer> list = new ArrayList<>();
/* 139 */       list.add(Integer.valueOf(currentDay));
/* 140 */       list.add(Integer.valueOf(currentMonth));
/* 141 */       list.add(Integer.valueOf(currentYear));
/* 142 */       list.add(Integer.valueOf(CURRENT_AGEID));
/*     */       
/* 144 */       list = forwardDays(list, nTurnID - TURN_ID);
/*     */       
/* 146 */       return "" + list.get(0) + " " + getMonthName(((Integer)list.get(1)).intValue()) + " " + Game.gameAges.getYear(((Integer)list.get(2)).intValue());
/*     */     } 
/*     */     
/* 149 */     List<Integer> tempDate = new ArrayList<>();
/* 150 */     tempDate.add(Integer.valueOf(currentDay));
/* 151 */     tempDate.add(Integer.valueOf(currentMonth));
/* 152 */     tempDate.add(Integer.valueOf(currentYear));
/* 153 */     tempDate.add(Integer.valueOf(CURRENT_AGEID));
/*     */     
/* 155 */     tempDate = backwardsDays(tempDate, TURN_ID - nTurnID);
/*     */ 
/*     */     
/* 158 */     List<Integer> tempDateOut = getNumOfDates_ByTurnID(tempDate);
/*     */     
/* 160 */     return "" + (
/* 161 */       (((Integer)tempDateOut.get(2)).intValue() > 0) ? (Game.lang.get("YearsX", ((Integer)tempDateOut.get(2)).intValue()) + ((((Integer)tempDateOut.get(1)).intValue() > 0 || ((Integer)tempDateOut.get(0)).intValue() > 0) ? " " : "")) : "") + (
/* 162 */       (((Integer)tempDateOut.get(1)).intValue() > 0) ? (Game.lang.get("MonthsX", ((Integer)tempDateOut.get(1)).intValue()) + ((((Integer)tempDateOut.get(0)).intValue() > 0) ? " " : "")) : "") + (
/* 163 */       (((Integer)tempDateOut.get(0)).intValue() > 0) ? Game.lang.get("DaysX", ((Integer)tempDateOut.get(0)).intValue()) : "");
/*     */   }
/*     */ 
/*     */   
/*     */   public static final String getNumOfDays_ByTurnsPlayed(int nTurnID) {
/* 168 */     List<Integer> tempDate = new ArrayList<>();
/* 169 */     tempDate.add(Integer.valueOf(currentDay));
/* 170 */     tempDate.add(Integer.valueOf(currentMonth));
/* 171 */     tempDate.add(Integer.valueOf(currentYear));
/* 172 */     tempDate.add(Integer.valueOf(CURRENT_AGEID));
/*     */     
/* 174 */     tempDate = backwardsDays(tempDate, nTurnID);
/*     */     
/* 176 */     List<Integer> tempDateOut = getNumOfDates_ByTurnID(tempDate);
/*     */     
/* 178 */     return "" + (
/* 179 */       (((Integer)tempDateOut.get(2)).intValue() > 0) ? (Game.lang.get("YearsX", ((Integer)tempDateOut.get(2)).intValue()) + ((((Integer)tempDateOut.get(1)).intValue() > 0 || ((Integer)tempDateOut.get(0)).intValue() > 0) ? " " : "")) : "") + (
/* 180 */       (((Integer)tempDateOut.get(1)).intValue() > 0) ? (Game.lang.get("MonthsX", ((Integer)tempDateOut.get(1)).intValue()) + ((((Integer)tempDateOut.get(0)).intValue() > 0) ? " " : "")) : "") + (
/* 181 */       (((Integer)tempDateOut.get(0)).intValue() > 0) ? Game.lang.get("DaysX", ((Integer)tempDateOut.get(0)).intValue()) : "");
/*     */   }
/*     */   
/*     */   public static final String getNumOfDays_ByTurnsPlayed_WithoutDays(int nTurnID) {
/* 185 */     List<Integer> tempDate = new ArrayList<>();
/* 186 */     tempDate.add(Integer.valueOf(currentDay));
/* 187 */     tempDate.add(Integer.valueOf(currentMonth));
/* 188 */     tempDate.add(Integer.valueOf(currentYear));
/* 189 */     tempDate.add(Integer.valueOf(CURRENT_AGEID));
/*     */     
/* 191 */     tempDate = backwardsDays(tempDate, nTurnID);
/*     */     
/* 193 */     List<Integer> tempDateOut = getNumOfDates_ByTurnID(tempDate);
/*     */     
/* 195 */     return "" + (
/* 196 */       (((Integer)tempDateOut.get(2)).intValue() > 0) ? (Game.lang.get("YearsX", ((Integer)tempDateOut.get(2)).intValue()) + ((((Integer)tempDateOut.get(1)).intValue() > 0 || ((Integer)tempDateOut.get(0)).intValue() > 0) ? " " : "")) : "") + (
/* 197 */       (((Integer)tempDateOut.get(1)).intValue() > 0) ? (Game.lang.get("MonthsX", ((Integer)tempDateOut.get(1)).intValue()) + ((((Integer)tempDateOut.get(0)).intValue() > 0) ? " " : "")) : "");
/*     */   }
/*     */ 
/*     */   
/*     */   private static List<Integer> getNumOfDates_ByTurnID(List<Integer> tempDate) {
/* 202 */     List<Integer> out = new ArrayList<>();
/* 203 */     out.add(Integer.valueOf(0));
/* 204 */     out.add(Integer.valueOf(0));
/* 205 */     out.add(Integer.valueOf(0));
/*     */     
/* 207 */     out.set(2, Integer.valueOf(Math.abs(currentYear - ((Integer)tempDate.get(2)).intValue())));
/*     */     
/* 209 */     tempDate.set(2, Integer.valueOf(currentYear));
/*     */     
/* 211 */     if (((Integer)tempDate.get(1)).intValue() == currentMonth) {
/* 212 */       if (((Integer)tempDate.get(0)).intValue() > currentDay) {
/* 213 */         out.set(1, Integer.valueOf(((Integer)out.get(1)).intValue() - 1));
/* 214 */         out.set(0, Integer.valueOf(currentDay + NUM_OF_DAYS_IN_MONTH[((Integer)tempDate.get(1)).intValue() - 1] - ((Integer)tempDate.get(0)).intValue()));
/*     */         
/* 216 */         if (((Integer)out.get(1)).intValue() < 0) {
/* 217 */           out.set(1, Integer.valueOf(11));
/* 218 */           out.set(2, Integer.valueOf(((Integer)out.get(2)).intValue() - 1));
/*     */           
/* 220 */           if (((Integer)out.get(2)).intValue() < 0) {
/* 221 */             out.set(2, Integer.valueOf(0));
/*     */           }
/*     */         } 
/*     */       } else {
/* 225 */         out.set(0, Integer.valueOf(currentDay - ((Integer)tempDate.get(0)).intValue()));
/*     */       }
/*     */     
/* 228 */     } else if (((Integer)tempDate.get(1)).intValue() < currentMonth) {
/* 229 */       out.set(1, Integer.valueOf(currentMonth - ((Integer)tempDate.get(1)).intValue()));
/*     */       
/* 231 */       if (((Integer)tempDate.get(0)).intValue() > currentDay) {
/* 232 */         out.set(1, Integer.valueOf(((Integer)out.get(1)).intValue() - 1));
/* 233 */         out.set(0, Integer.valueOf(currentDay + NUM_OF_DAYS_IN_MONTH[((Integer)tempDate.get(1)).intValue() - 1] - ((Integer)tempDate.get(0)).intValue()));
/*     */       } else {
/* 235 */         out.set(0, Integer.valueOf(currentDay - ((Integer)tempDate.get(0)).intValue()));
/*     */       } 
/*     */     } else {
/*     */       
/* 239 */       if (((Integer)out.get(2)).intValue() > 0) {
/* 240 */         out.set(2, Integer.valueOf(((Integer)out.get(2)).intValue() - 1));
/*     */       }
/*     */       
/* 243 */       out.set(1, Integer.valueOf(currentMonth + 12 - ((Integer)tempDate.get(1)).intValue()));
/*     */       
/* 245 */       if (((Integer)tempDate.get(0)).intValue() > currentDay) {
/* 246 */         out.set(1, Integer.valueOf(((Integer)out.get(1)).intValue() - 1));
/* 247 */         out.set(0, Integer.valueOf(currentDay + NUM_OF_DAYS_IN_MONTH[((Integer)tempDate.get(1)).intValue() - 1] - ((Integer)tempDate.get(0)).intValue()));
/*     */       } else {
/* 249 */         out.set(0, Integer.valueOf(currentDay - ((Integer)tempDate.get(0)).intValue()));
/*     */       } 
/*     */     } 
/*     */     
/* 253 */     return out;
/*     */   }
/*     */   
/*     */   public static final String getDate_ByTurnID(int nTurnID) {
/* 257 */     if (nTurnID == TURN_ID) {
/* 258 */       return getCurrentDate();
/*     */     }
/* 260 */     if (nTurnID > TURN_ID) {
/* 261 */       List<Integer> list = new ArrayList<>();
/* 262 */       list.add(Integer.valueOf(currentDay));
/* 263 */       list.add(Integer.valueOf(currentMonth));
/* 264 */       list.add(Integer.valueOf(currentYear));
/* 265 */       list.add(Integer.valueOf(CURRENT_AGEID));
/*     */       
/* 267 */       list = forwardDays(list, nTurnID - TURN_ID);
/*     */       
/* 269 */       return "" + list.get(0) + " " + getMonthName(((Integer)list.get(1)).intValue()) + " " + Game.gameAges.getYear(((Integer)list.get(2)).intValue());
/*     */     } 
/*     */     
/* 272 */     List<Integer> tempDate = new ArrayList<>();
/* 273 */     tempDate.add(Integer.valueOf(currentDay));
/* 274 */     tempDate.add(Integer.valueOf(currentMonth));
/* 275 */     tempDate.add(Integer.valueOf(currentYear));
/* 276 */     tempDate.add(Integer.valueOf(CURRENT_AGEID));
/*     */     
/* 278 */     tempDate = backwardsDays(tempDate, TURN_ID - nTurnID);
/*     */     
/* 280 */     return "" + tempDate.get(0) + " " + getMonthName(((Integer)tempDate.get(1)).intValue()) + " " + Game.gameAges.getYear(((Integer)tempDate.get(2)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public static final String getDate_ByTurnID_MessageShort(int nTurnID) {
/* 285 */     if (nTurnID == TURN_ID) {
/* 286 */       return "" + currentDay + " " + getMonthName(currentMonth).substring(0, Math.min(getMonthName(currentMonth).length(), 3));
/*     */     }
/* 288 */     if (nTurnID > TURN_ID) {
/* 289 */       List<Integer> list = new ArrayList<>();
/* 290 */       list.add(Integer.valueOf(currentDay));
/* 291 */       list.add(Integer.valueOf(currentMonth));
/* 292 */       list.add(Integer.valueOf(currentYear));
/* 293 */       list.add(Integer.valueOf(CURRENT_AGEID));
/*     */       
/* 295 */       list = forwardDays(list, nTurnID - TURN_ID);
/*     */       
/* 297 */       return "" + list.get(0) + " " + getMonthName(((Integer)list.get(1)).intValue()).substring(0, Math.min(getMonthName(((Integer)list.get(1)).intValue()).length(), 3));
/*     */     } 
/*     */     
/* 300 */     List<Integer> tempDate = new ArrayList<>();
/* 301 */     tempDate.add(Integer.valueOf(currentDay));
/* 302 */     tempDate.add(Integer.valueOf(currentMonth));
/* 303 */     tempDate.add(Integer.valueOf(currentYear));
/* 304 */     tempDate.add(Integer.valueOf(CURRENT_AGEID));
/*     */     
/* 306 */     tempDate = backwardsDays(tempDate, TURN_ID - nTurnID);
/*     */     
/* 308 */     return "" + tempDate.get(0) + " " + getMonthName(((Integer)tempDate.get(1)).intValue()).substring(0, Math.min(getMonthName(((Integer)tempDate.get(1)).intValue()).length(), 3));
/*     */   }
/*     */ 
/*     */   
/*     */   private static List<Integer> forwardDays(List<Integer> tempDate, int nTurns) {
/*     */     try {
/* 314 */       for (int i = 0; i < nTurns; i++) {
/* 315 */         tempDate.set(0, Integer.valueOf(((Integer)tempDate.get(0)).intValue() + Game.gameAges.getAge_TurnDays(((Integer)tempDate.get(3)).intValue())));
/*     */         
/* 317 */         while (((Integer)tempDate.get(0)).intValue() > NUM_OF_DAYS_IN_MONTH[((Integer)tempDate.get(1)).intValue() - 1]) {
/* 318 */           tempDate.set(0, Integer.valueOf(((Integer)tempDate.get(0)).intValue() - NUM_OF_DAYS_IN_MONTH[((Integer)tempDate.get(1)).intValue() - 1]));
/*     */           
/* 320 */           tempDate.set(1, Integer.valueOf(((Integer)tempDate.get(1)).intValue() + 1));
/* 321 */           if (((Integer)tempDate.get(1)).intValue() > 12) {
/* 322 */             tempDate.set(1, Integer.valueOf(1));
/* 323 */             tempDate.set(2, Integer.valueOf(((Integer)tempDate.get(2)).intValue() + 1));
/*     */             
/* 325 */             tempDate.set(3, Integer.valueOf(Game.gameAges.getAgeOfYear(((Integer)tempDate.get(2)).intValue())));
/*     */           } 
/*     */         } 
/*     */       } 
/* 329 */     } catch (Exception ex) {
/* 330 */       tempDate.set(1, Integer.valueOf(1));
/*     */     } 
/*     */     
/* 333 */     return tempDate;
/*     */   }
/*     */   
/*     */   private static List<Integer> backwardsDays(List<Integer> tempDate, int nTurns) {
/*     */     try {
/* 338 */       for (int i = 0; i < nTurns; i++) {
/* 339 */         int nMinDays = Game.gameAges.getAge_TurnDays(((Integer)tempDate.get(3)).intValue());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 346 */         while (nMinDays > 0) {
/* 347 */           if (nMinDays < ((Integer)tempDate.get(0)).intValue()) {
/* 348 */             tempDate.set(0, Integer.valueOf(((Integer)tempDate.get(0)).intValue() - nMinDays));
/*     */             
/*     */             break;
/*     */           } 
/*     */           
/* 353 */           tempDate.set(1, Integer.valueOf(((Integer)tempDate.get(1)).intValue() - 1));
/* 354 */           if (((Integer)tempDate.get(1)).intValue() < 1) {
/* 355 */             tempDate.set(1, Integer.valueOf(12));
/* 356 */             tempDate.set(2, Integer.valueOf(((Integer)tempDate.get(2)).intValue() - 1));
/*     */             
/* 358 */             tempDate.set(3, Integer.valueOf(Game.gameAges.getAgeOfYear(((Integer)tempDate.get(2)).intValue())));
/*     */           } 
/*     */           
/* 361 */           nMinDays -= ((Integer)tempDate.get(0)).intValue();
/* 362 */           tempDate.set(0, Integer.valueOf(NUM_OF_DAYS_IN_MONTH[((Integer)tempDate.get(1)).intValue() - 1]));
/*     */         }
/*     */       
/*     */       } 
/* 366 */     } catch (Exception ex) {
/* 367 */       tempDate.set(1, Integer.valueOf(1));
/*     */     } 
/*     */     
/* 370 */     return tempDate;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nextDays(int numOfDays) {
/*     */     try {
/* 377 */       currentDay += numOfDays;
/*     */       
/* 379 */       while (currentDay > NUM_OF_DAYS_IN_MONTH[currentMonth - 1]) {
/* 380 */         currentDay -= NUM_OF_DAYS_IN_MONTH[currentMonth - 1];
/*     */         
/* 382 */         if (++currentMonth > 12) {
/* 383 */           currentMonth = 1;
/* 384 */           currentYear++;
/*     */           
/* 386 */           updateAge();
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 391 */     } catch (Exception ex) {
/* 392 */       currentMonth = 1;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void minusMonth() {
/*     */     try {
/* 399 */       currentMonth--;
/*     */       
/* 401 */       if (currentMonth < 1) {
/* 402 */         currentMonth = 12;
/*     */       }
/*     */       
/* 405 */       if (currentDay > NUM_OF_DAYS_IN_MONTH[currentMonth - 1]) {
/* 406 */         currentDay = NUM_OF_DAYS_IN_MONTH[currentMonth - 1];
/*     */       }
/* 408 */     } catch (Exception ex) {
/* 409 */       currentMonth = 1;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void plusMonth() {
/*     */     try {
/* 415 */       currentMonth++;
/*     */       
/* 417 */       if (currentMonth > 12) {
/* 418 */         currentMonth = 1;
/*     */       }
/*     */       
/* 421 */       if (currentDay > NUM_OF_DAYS_IN_MONTH[currentMonth - 1]) {
/* 422 */         currentDay = NUM_OF_DAYS_IN_MONTH[currentMonth - 1];
/*     */       }
/* 424 */     } catch (Exception ex) {
/* 425 */       currentMonth = 1;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addYears(int numOfYears) {
/* 430 */     currentYear += numOfYears;
/*     */     
/* 432 */     updateAge();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateAge() {
/* 438 */     updateAge(true);
/*     */   }
/*     */   
/*     */   public static void updateAge(boolean sendMessages) {
/* 442 */     int nAgeID = Game.gameAges.getAgeOfYear(currentYear);
/*     */     
/* 444 */     boolean updateAge = (CURRENT_AGEID != nAgeID);
/* 445 */     CURRENT_AGEID = nAgeID;
/*     */     
/* 447 */     if (updateAge && Game.menuManager.getInGame()) {
/* 448 */       HOUR = 0;
/*     */       
/* 450 */       ButtonTopDate.updateMaxWidth();
/* 451 */       MapScenarios.updateUQ_UI();
/*     */       
/* 453 */       if (sendMessages) {
/* 454 */         InGame_Info.iCivID = Game.player.iCivID;
/* 455 */         InGame_Info.iCivID2 = Game.player.iCivID;
/*     */         
/* 457 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("WelcomeInTheNewAge"), ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(CURRENT_AGEID)).Name);
/* 458 */         InGame_Info.imgID = Images.infoCrown;
/*     */       } 
/*     */       
/* 461 */       Game.menuManager.updateInGameFlag();
/*     */     } 
/*     */     
/* 464 */     updateManpowerImg();
/*     */   }
/*     */   
/*     */   public static final void updateManpowerImg() {
/* 468 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(CURRENT_AGEID)).OVER_IMAGE_ID == 0) {
/* 469 */       IMG_MANPOWER = Images.manpower;
/* 470 */       IMG_MANPOWER_SPLIT = Images.splitArmy;
/* 471 */       IMG_MANPOWER_MERGE = Images.mergeArmy;
/* 472 */       IMG_MANPOWER_REORGANIZE = Images.reorganizeArmy;
/* 473 */       IMG_MANPOWER_DISBAND = Images.disbandArmy;
/* 474 */       IMG_MANPOWER_UP = Images.manpowerUp;
/* 475 */       IMG_MANPOWER_TIME = Images.manpowerTime;
/* 476 */       IMG_TECHNOLOGY = Images.technology;
/* 477 */       IMG_ECONOMY = Images.economy;
/* 478 */       IMG_ECONOMY_UP = Images.economyUp;
/* 479 */       IMG_ECONOMY_DOWN = Images.economyDown;
/* 480 */       IMG_FORT_DEFENSE = Images.fortDefense;
/* 481 */     } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(CURRENT_AGEID)).OVER_IMAGE_ID == 1) {
/* 482 */       IMG_MANPOWER = Images.manpower;
/* 483 */       IMG_MANPOWER_SPLIT = Images.splitArmy;
/* 484 */       IMG_MANPOWER_MERGE = Images.mergeArmy;
/* 485 */       IMG_MANPOWER_REORGANIZE = Images.reorganizeArmy;
/* 486 */       IMG_MANPOWER_DISBAND = Images.disbandArmy;
/* 487 */       IMG_MANPOWER_UP = Images.manpowerUp;
/* 488 */       IMG_MANPOWER_TIME = Images.manpowerTime;
/* 489 */       IMG_TECHNOLOGY = Images.technology;
/* 490 */       IMG_ECONOMY = Images.economy;
/* 491 */       IMG_ECONOMY_UP = Images.economyUp;
/* 492 */       IMG_ECONOMY_DOWN = Images.economyDown;
/* 493 */       IMG_FORT_DEFENSE = Images.fortDefense;
/* 494 */     } else if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(CURRENT_AGEID)).OVER_IMAGE_ID == 2) {
/* 495 */       IMG_MANPOWER = Images.manpower2;
/* 496 */       IMG_MANPOWER_SPLIT = Images.splitArmy2;
/* 497 */       IMG_MANPOWER_MERGE = Images.mergeArmy2;
/* 498 */       IMG_MANPOWER_REORGANIZE = Images.reorganizeArmy2;
/* 499 */       IMG_MANPOWER_DISBAND = Images.disbandArmy2;
/* 500 */       IMG_MANPOWER_UP = Images.manpower2Up;
/* 501 */       IMG_MANPOWER_TIME = Images.manpower2Time;
/* 502 */       IMG_TECHNOLOGY = Images.technology;
/* 503 */       IMG_ECONOMY = Images.economy;
/* 504 */       IMG_ECONOMY_UP = Images.economyUp;
/* 505 */       IMG_ECONOMY_DOWN = Images.economyDown;
/* 506 */       IMG_FORT_DEFENSE = Images.fortDefense_2;
/*     */     } else {
/* 508 */       IMG_MANPOWER = Images.manpower3;
/* 509 */       IMG_MANPOWER_SPLIT = Images.splitArmy3;
/* 510 */       IMG_MANPOWER_MERGE = Images.mergeArmy3;
/* 511 */       IMG_MANPOWER_REORGANIZE = Images.reorganizeArmy3;
/* 512 */       IMG_MANPOWER_DISBAND = Images.disbandArmy3;
/* 513 */       IMG_MANPOWER_UP = Images.manpower3Up;
/* 514 */       IMG_MANPOWER_TIME = Images.manpower3Time;
/* 515 */       IMG_TECHNOLOGY = Images.technology2;
/* 516 */       IMG_ECONOMY = Images.economy2;
/* 517 */       IMG_ECONOMY_UP = Images.economyUp2;
/* 518 */       IMG_ECONOMY_DOWN = Images.economyDown2;
/* 519 */       IMG_FORT_DEFENSE = Images.fortDefense_2;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Game_Calendar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */