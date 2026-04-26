/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
/*    */ 
/*    */ import com.badlogic.gdx.scenes.scene2d.Event;
/*    */ 
/*    */ 
/*    */ public class CountdownEventAction<T extends Event>
/*    */   extends EventAction<T>
/*    */ {
/*    */   int count;
/*    */   int current;
/*    */   
/*    */   public CountdownEventAction(Class<? extends T> eventClass, int count) {
/* 13 */     super(eventClass);
/* 14 */     this.count = count;
/*    */   }
/*    */   
/*    */   public boolean handle(T event) {
/* 18 */     this.current++;
/* 19 */     return (this.current >= this.count);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\CountdownEventAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */