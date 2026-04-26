/*    */ package aoc.kingdoms.lukasz.map.civilization.stats;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ 
/*    */ public class CivilizationEventsDataSerializer
/*    */   implements Json.Serializer<CivilizationEventsData>
/*    */ {
/*    */   public void write(Json json, CivilizationEventsData object, Class knownType) {
/* 11 */     json.writeObjectStart();
/* 12 */     if (object.e != 0) {
/* 13 */       json.writeValue("e", Integer.valueOf(object.e));
/*    */     }
/* 15 */     if (object.g != 0) {
/* 16 */       json.writeValue("g", Integer.valueOf(object.g));
/*    */     }
/* 18 */     if (object.t != 0) {
/* 19 */       json.writeValue("t", Integer.valueOf(object.t));
/*    */     }
/* 21 */     if (object.m != 0) {
/* 22 */       json.writeValue("m", Integer.valueOf(object.m));
/*    */     }
/* 24 */     if (object.d != 0) {
/* 25 */       json.writeValue("d", Integer.valueOf(object.d));
/*    */     }
/* 27 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public CivilizationEventsData read(Json json, JsonValue jsonData, Class type) {
/* 32 */     CivilizationEventsData data = new CivilizationEventsData();
/* 33 */     data.e = jsonData.getInt("e", 0);
/* 34 */     data.g = jsonData.getInt("g", 0);
/* 35 */     data.t = jsonData.getInt("t", 0);
/* 36 */     data.m = jsonData.getInt("m", 0);
/* 37 */     data.d = jsonData.getInt("d", 0);
/* 38 */     return data;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\stats\CivilizationEventsDataSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */