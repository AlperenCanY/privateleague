/*    */ package aoc.kingdoms.lukasz.map.civilization.stats;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ 
/*    */ public class CivilizationEventsData3Serializer
/*    */   implements Json.Serializer<CivilizationEventsData3>
/*    */ {
/*    */   public void write(Json json, CivilizationEventsData3 object, Class knownType) {
/* 11 */     json.writeObjectStart();
/*    */     
/* 13 */     if (object.a != 0) {
/* 14 */       json.writeValue("a", Integer.valueOf(object.a));
/*    */     }
/* 16 */     if (object.p != 0) {
/* 17 */       json.writeValue("p", Integer.valueOf(object.p));
/*    */     }
/*    */     
/* 20 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public CivilizationEventsData3 read(Json json, JsonValue jsonData, Class type) {
/* 25 */     CivilizationEventsData3 data = new CivilizationEventsData3();
/*    */     
/* 27 */     data.a = jsonData.getInt("a", 0);
/* 28 */     data.p = jsonData.getInt("p", 0);
/*    */     
/* 30 */     return data;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\stats\CivilizationEventsData3Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */