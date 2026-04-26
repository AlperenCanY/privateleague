/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class ProvinceData4Serializer
/*    */   implements Json.Serializer<ProvinceData4>
/*    */ {
/*    */   public void write(Json json, ProvinceData4 data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     if (data.u) json.writeValue("u", Boolean.valueOf(data.u)); 
/* 13 */     if (data.s != 0.0F) json.writeValue("s", Float.valueOf(data.s));
/*    */     
/* 15 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvinceData4 read(Json json, JsonValue jsonData, Class type) {
/* 20 */     ProvinceData4 out = new ProvinceData4();
/*    */     
/* 22 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData4Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */