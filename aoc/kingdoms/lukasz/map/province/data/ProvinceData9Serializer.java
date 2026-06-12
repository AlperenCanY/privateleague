/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class ProvinceData9Serializer
/*    */   implements Json.Serializer<ProvinceData9>
/*    */ {
/*    */   public void write(Json json, ProvinceData9 data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     if (data.s != -1) json.writeValue("s", Integer.valueOf(data.s)); 
/* 13 */     if (data.e != 0) json.writeValue("e", Integer.valueOf(data.e));
/*    */     
/* 15 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public ProvinceData9 read(Json json, JsonValue jsonData, Class type) {
/* 20 */     ProvinceData9 out = new ProvinceData9();
/*    */     
/* 22 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData9Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */