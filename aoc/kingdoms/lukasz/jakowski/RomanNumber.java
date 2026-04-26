/*    */ package aoc.kingdoms.lukasz.jakowski;
/*    */ 
/*    */ import java.util.TreeMap;
/*    */ 
/*    */ public class RomanNumber
/*    */ {
/*  7 */   private static final TreeMap<Integer, String> map = new TreeMap<>();
/*    */   
/*    */   static {
/* 10 */     map.put(Integer.valueOf(1000), "M");
/* 11 */     map.put(Integer.valueOf(900), "CM");
/* 12 */     map.put(Integer.valueOf(500), "D");
/* 13 */     map.put(Integer.valueOf(400), "CD");
/* 14 */     map.put(Integer.valueOf(100), "C");
/* 15 */     map.put(Integer.valueOf(90), "XC");
/* 16 */     map.put(Integer.valueOf(50), "L");
/* 17 */     map.put(Integer.valueOf(40), "XL");
/* 18 */     map.put(Integer.valueOf(10), "X");
/* 19 */     map.put(Integer.valueOf(9), "IX");
/* 20 */     map.put(Integer.valueOf(5), "V");
/* 21 */     map.put(Integer.valueOf(4), "IV");
/* 22 */     map.put(Integer.valueOf(1), "I");
/*    */   }
/*    */ 
/*    */   
/*    */   public static final String getRoman(int number) {
/*    */     try {
/* 28 */       int l = ((Integer)map.floorKey(Integer.valueOf(number))).intValue();
/* 29 */       if (number == l) {
/* 30 */         return map.get(Integer.valueOf(number));
/*    */       }
/* 32 */       return (String)map.get(Integer.valueOf(l)) + getRoman(number - l);
/* 33 */     } catch (Exception exception) {
/*    */ 
/*    */ 
/*    */       
/* 37 */       return "";
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\RomanNumber.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */