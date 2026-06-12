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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceDataSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */