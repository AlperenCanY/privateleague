/*    */ package aoc.kingdoms.lukasz.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class LeaderPortraitSafe
/*    */ {
/*    */   public static boolean ensureRuler(int paramInt) {
/*    */     try {
/* 14 */       if (paramInt < 0 || paramInt >= Game.getCivsSize() || Game.getCiv(paramInt) == null) {
/* 15 */         return false;
/*    */       }
/*    */       
/* 18 */       if ((Game.getCiv(paramInt)).ruler == null) {
/*    */         try {
/* 20 */           RulersManager.loadRuler(paramInt, Game.getCiv(paramInt).getCivTag(), true);
/* 21 */         } catch (Throwable throwable) {
/* 22 */           CFG.exceptionStack(throwable);
/*    */         } 
/*    */       }
/*    */       
/* 26 */       if ((Game.getCiv(paramInt)).ruler == null) {
/* 27 */         Ruler ruler = new Ruler();
/* 28 */         ruler.Name = getFallbackName(paramInt);
/* 29 */         ruler.ImageID = "0";
/* 30 */         ruler.kingImage = true;
/* 31 */         ruler.BornDay = 1;
/* 32 */         ruler.BornMonth = 1;
/* 33 */         ruler.BornYear = Game_Calendar.currentYear - 40;
/* 34 */         ruler.isRandom = true;
/* 35 */         ruler.rulerBonuses = new CivilizationBonuses();
/* 36 */         (Game.getCiv(paramInt)).ruler = ruler;
/*    */       } else {
/* 38 */         Ruler ruler = (Game.getCiv(paramInt)).ruler;
/* 39 */         if (ruler.Name == null || ruler.Name.length() == 0) {
/* 40 */           ruler.Name = getFallbackName(paramInt);
/*    */         }
/* 42 */         if (ruler.ImageID == null || ruler.ImageID.length() == 0) {
/* 43 */           ruler.ImageID = "0";
/*    */         }
/* 45 */         if (ruler.BornDay <= 0) {
/* 46 */           ruler.BornDay = 1;
/*    */         }
/* 48 */         if (ruler.BornMonth <= 0) {
/* 49 */           ruler.BornMonth = 1;
/*    */         }
/* 51 */         if (ruler.BornYear == 0) {
/* 52 */           ruler.BornYear = Game_Calendar.currentYear - 40;
/*    */         }
/* 54 */         if (ruler.rulerBonuses == null) {
/* 55 */           ruler.rulerBonuses = new CivilizationBonuses();
/*    */         }
/*    */       } 
/*    */       
/* 59 */       return ((Game.getCiv(paramInt)).ruler != null);
/* 60 */     } catch (Throwable throwable) {
/* 61 */       CFG.exceptionStack(throwable);
/* 62 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static String getRulerName(int paramInt) {
/*    */     try {
/* 68 */       if (ensureRuler(paramInt) && (Game.getCiv(paramInt)).ruler.Name != null) {
/* 69 */         return (Game.getCiv(paramInt)).ruler.Name;
/*    */       }
/* 71 */     } catch (Throwable throwable) {
/* 72 */       CFG.exceptionStack(throwable);
/*    */     } 
/* 74 */     return getFallbackName(paramInt);
/*    */   }
/*    */   
/*    */   private static String getFallbackName(int paramInt) {
/*    */     try {
/* 79 */       String str = Game.getCiv(paramInt).getCivName();
/* 80 */       if (str != null && str.length() > 0) {
/* 81 */         return str;
/*    */       }
/* 83 */     } catch (Throwable throwable) {
/* 84 */       CFG.exceptionStack(throwable);
/*    */     } 
/* 86 */     return "Leader";
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\LeaderPortraitSafe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */