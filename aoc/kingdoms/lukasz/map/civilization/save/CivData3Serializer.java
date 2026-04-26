/*    */ package aoc.kingdoms.lukasz.map.civilization.save;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ public class CivData3Serializer
/*    */   implements Json.Serializer<CivData3>
/*    */ {
/*    */   public void write(Json json, CivData3 data, Class knownType) {
/* 10 */     json.writeObjectStart();
/*    */     
/* 12 */     if (data.a != 0) json.writeValue("a", Integer.valueOf(data.a)); 
/* 13 */     if (data.w != 0.0F) json.writeValue("w", Float.valueOf(data.w)); 
/* 14 */     if (data.e != 0.0F) json.writeValue("e", Float.valueOf(data.e)); 
/* 15 */     if (data.t != 0.0F) json.writeValue("t", Float.valueOf(data.t)); 
/* 16 */     if (data.c != 0.0F) json.writeValue("c", Float.valueOf(data.c));
/*    */     
/* 18 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public CivData3 read(Json json, JsonValue jsonData, Class type) {
/* 23 */     CivData3 out = new CivData3();
/*    */     
/* 25 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\save\CivData3Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */