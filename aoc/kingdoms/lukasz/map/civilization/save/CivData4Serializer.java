/*    */ package aoc.kingdoms.lukasz.map.civilization.save;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import com.badlogic.gdx.utils.JsonValue;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivData4Serializer
/*    */   implements Json.Serializer<CivData4>
/*    */ {
/*    */   public void write(Json json, CivData4 data, Class knownType) {
/* 12 */     json.writeObjectStart();
/*    */     
/* 14 */     if (data.c != 0) json.writeValue("c", Integer.valueOf(data.c)); 
/* 15 */     if (data.g != 0) json.writeValue("g", Integer.valueOf(data.g)); 
/* 16 */     if (data.m != 0) json.writeValue("m", Integer.valueOf(data.m)); 
/* 17 */     if (data.s != 0) json.writeValue("s", Integer.valueOf(data.s)); 
/* 18 */     if (data.n != 0) json.writeValue("n", Integer.valueOf(data.n)); 
/* 19 */     if (data.u != 0) json.writeValue("u", Integer.valueOf(data.u)); 
/* 20 */     if (data.b != 0) json.writeValue("b", Integer.valueOf(data.b)); 
/* 21 */     if (data.t != 1) json.writeValue("t", Integer.valueOf(data.t)); 
/* 22 */     if (data.r != 1) json.writeValue("r", Integer.valueOf(data.r)); 
/* 23 */     if (data.y != 1) json.writeValue("y", Integer.valueOf(data.y)); 
/* 24 */     if (data.e != -1) json.writeValue("e", Integer.valueOf(data.e)); 
/* 25 */     if (data.d != 0) json.writeValue("d", Integer.valueOf(data.d)); 
/* 26 */     if (data.v != 0) json.writeValue("v", Integer.valueOf(data.v));
/* 27 */     if (data.o != 0) json.writeValue("o", Integer.valueOf(data.o));
/*    */     
/* 29 */     json.writeObjectEnd();
/*    */   }
/*    */ 
/*    */   
/*    */   public CivData4 read(Json json, JsonValue jsonData, Class type) {
/* 33 */     CivData4 out = new CivData4();
/*    */     
/* 35 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\save\CivData4Serializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
