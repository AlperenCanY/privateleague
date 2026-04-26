/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class ProvinceDataSerializer
/*    */   implements Json.Serializer<ProvinceData>
/*    */ {
/*    */   public void write(Json json, ProvinceData data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     if (data.c != 0) json.writeValue("c", Integer.valueOf(data.c)); 
/* 13 */     if (data.o != 0) json.writeValue("o", Integer.valueOf(data.o)); 
/* 14 */     if (data.w != -1) json.writeValue("w", Integer.valueOf(data.w));
/*    */     
/* 16 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvinceData read(Json json, JsonValue jsonData, Class type) {
/* 21 */     ProvinceData out = new ProvinceData();
/*    */     
/* 23 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceDataSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */