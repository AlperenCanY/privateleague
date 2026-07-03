/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class ProvinceData8Serializer
/*    */   implements Json.Serializer<ProvinceData8>
/*    */ {
/*    */   public void write(Json json, ProvinceData8 data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     if (data.w) json.writeValue("w", Boolean.valueOf(data.w)); 
/* 13 */     if (data.r != 0.0F) json.writeValue("r", Float.valueOf(data.r));
/*    */     
/* 15 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvinceData8 read(Json json, JsonValue jsonData, Class type) {
/* 20 */     ProvinceData8 out = new ProvinceData8();
/*    */     
/* 22 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData8Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */