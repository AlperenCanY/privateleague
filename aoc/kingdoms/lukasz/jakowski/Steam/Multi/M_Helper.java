/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_Helper
/*    */ {
/*    */   public static void writeStringToBuffer(ByteBuffer buffer, String str) {
/* 14 */     if (str == null) {
/* 15 */       buffer.putInt(-1);
/*    */     }
/* 17 */     else if (str.equals("") || str.length() == 0) {
/* 18 */       buffer.putInt(0);
/*    */     } else {
/*    */       
/* 21 */       byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 26 */       buffer.putInt(bytes.length);
/* 27 */       buffer.put(bytes);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static int calculateStringSize(String str) {
/* 32 */     if (str == null)
/* 33 */       return 4; 
/* 34 */     if (str.isEmpty()) {
/* 35 */       return 4;
/*    */     }
/* 37 */     byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
/* 38 */     return 4 + bytes.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public static String readStringFromBuffer(ByteBuffer buffer) {
/* 43 */     int length = buffer.getInt();
/*    */     
/* 45 */     if (length < 0) {
/* 46 */       return null;
/*    */     }
/* 48 */     if (length == 0) {
/* 49 */       return "";
/*    */     }
/*    */     
/* 52 */     byte[] strBytes = new byte[length];
/* 53 */     buffer.get(strBytes);
/* 54 */     return new String(strBytes, StandardCharsets.UTF_8);
/*    */   }
/*    */ 
/*    */   
/*    */   public static void writeListToBuffer(ByteBuffer buffer, List<Integer> list) {
/* 59 */     buffer.putInt(list.size());
/* 60 */     for (Integer value : list) {
/* 61 */       buffer.putInt(value.intValue());
/*    */     }
/*    */   }
/*    */   
/*    */   public static List<Integer> readListFromBuffer(ByteBuffer buffer) {
/* 66 */     int size = buffer.getInt();
/* 67 */     List<Integer> list = new ArrayList<>();
/* 68 */     for (int i = 0; i < size; i++) {
/* 69 */       list.add(Integer.valueOf(buffer.getInt()));
/*    */     }
/* 71 */     return list;
/*    */   }
/*    */   
/*    */   public static void putBoolean(ByteBuffer buffer, boolean value) {
/* 75 */     buffer.put((byte)(value ? 1 : 0));
/*    */   }
/*    */   
/*    */   public static boolean readBoolean(ByteBuffer buffer) {
/* 79 */     return (buffer.get() == 1);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_Helper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */