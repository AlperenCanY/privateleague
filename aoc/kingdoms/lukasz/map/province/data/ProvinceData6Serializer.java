/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class ProvinceData6Serializer
/*    */   implements Json.Serializer<ProvinceData6>
/*    */ {
/*    */   public void write(Json json, ProvinceData6 data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     json.writeValue("e", Float.valueOf(data.e));
/* 13 */     if (data.n != 0) json.writeValue("n", Integer.valueOf(data.n));
/*    */     
/* 15 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvinceData6 read(Json json, JsonValue jsonData, Class type) {
/* 20 */     ProvinceData6 out = new ProvinceData6();
/*    */     
/* 22 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData6Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */