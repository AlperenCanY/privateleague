/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class ProvinceData2Serializer
/*    */   implements Json.Serializer<ProvinceData2>
/*    */ {
/*    */   public void write(Json json, ProvinceData2 data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     if (data.d != 0.0F) json.writeValue("d", Float.valueOf(data.d)); 
/* 13 */     if (data.l != 1.0F) json.writeValue("l", Float.valueOf(data.l));
/*    */     
/* 15 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvinceData2 read(Json json, JsonValue jsonData, Class type) {
/* 20 */     ProvinceData2 out = new ProvinceData2();
/*    */     
/* 22 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData2Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */