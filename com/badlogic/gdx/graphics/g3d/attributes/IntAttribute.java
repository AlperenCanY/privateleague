/*    */ package com.badlogic.gdx.graphics.g3d.attributes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g3d.Attribute;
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
/*    */ public class IntAttribute
/*    */   extends Attribute
/*    */ {
/*    */   public static final String CullFaceAlias = "cullface";
/* 23 */   public static final long CullFace = register("cullface");
/*    */   
/*    */   public int value;
/*    */ 
/*    */   
/*    */   public static IntAttribute createCullFace(int value) {
/* 29 */     return new IntAttribute(CullFace, value);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public IntAttribute(long type) {
/* 35 */     super(type);
/*    */   }
/*    */   
/*    */   public IntAttribute(long type, int value) {
/* 39 */     super(type);
/* 40 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public Attribute copy() {
/* 45 */     return new IntAttribute(this.type, this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 50 */     int result = super.hashCode();
/* 51 */     result = 983 * result + this.value;
/* 52 */     return result;
/*    */   }
/*    */ 
/*    */   
/*    */   public int compareTo(Attribute o) {
/* 57 */     if (this.type != o.type) return (int)(this.type - o.type); 
/* 58 */     return this.value - ((IntAttribute)o).value;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\attributes\IntAttribute.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */