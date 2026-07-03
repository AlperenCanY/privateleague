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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData2Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */