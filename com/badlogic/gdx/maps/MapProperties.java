/*    */ package com.badlogic.gdx.maps;
/*    */ 
/*    */ import com.badlogic.gdx.utils.ObjectMap;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapProperties
/*    */ {
/* 31 */   private ObjectMap<String, Object> properties = new ObjectMap();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean containsKey(String key) {
/* 37 */     return this.properties.containsKey(key);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object get(String key) {
/* 43 */     return this.properties.get(key);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public <T> T get(String key, Class<T> clazz) {
/* 52 */     return (T)get(key);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public <T> T get(String key, T defaultValue, Class<T> clazz) {
/* 62 */     Object object = get(key);
/* 63 */     return (object == null) ? defaultValue : (T)object;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void put(String key, Object value) {
/* 69 */     this.properties.put(key, value);
/*    */   }
/*    */ 
/*    */   
/*    */   public void putAll(MapProperties properties) {
/* 74 */     this.properties.putAll(properties.properties);
/*    */   }
/*    */ 
/*    */   
/*    */   public void remove(String key) {
/* 79 */     this.properties.remove(key);
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 84 */     this.properties.clear();
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterator<String> getKeys() {
/* 89 */     return (Iterator<String>)this.properties.keys();
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterator<Object> getValues() {
/* 94 */     return (Iterator<Object>)this.properties.values();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\MapProperties.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */