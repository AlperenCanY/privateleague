/*    */ package aoc.kingdoms.lukasz.map.civilization.stats;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ 
/*    */ public class CivilizationEventsData2Serializer
/*    */   implements Json.Serializer<CivilizationEventsData2>
/*    */ {
/*    */   public void write(Json json, CivilizationEventsData2 object, Class knownType) {
/* 11 */     json.writeObjectStart();
/* 12 */     if (object.b != 0) {
/* 13 */       json.writeValue("b", Integer.valueOf(object.b));
/*    */     }
/* 15 */     if (object.a != 0) {
/* 16 */       json.writeValue("a", Integer.valueOf(object.a));
/*    */     }
/* 18 */     if (object.e != 0) {
/* 19 */       json.writeValue("e", Integer.valueOf(object.e));
/*    */     }
/* 21 */     if (object.m != 0) {
/* 22 */       json.writeValue("m", Integer.valueOf(object.m));
/*    */     }
/* 24 */     if (object.c != 0) {
/* 25 */       json.writeValue("c", Integer.valueOf(object.c));
/*    */     }
/* 27 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public CivilizationEventsData2 read(Json json, JsonValue jsonData, Class type) {
/* 32 */     CivilizationEventsData2 data = new CivilizationEventsData2();
/* 33 */     data.b = jsonData.getInt("b", 0);
/* 34 */     data.a = jsonData.getInt("a", 0);
/* 35 */     data.e = jsonData.getInt("e", 0);
/* 36 */     data.m = jsonData.getInt("m", 0);
/* 37 */     data.c = jsonData.getInt("c", 0);
/* 38 */     return data;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\stats\CivilizationEventsData2Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */