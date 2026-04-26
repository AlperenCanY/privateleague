/*    */ package aoc.kingdoms.lukasz.map.province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*    */ import com.badlogic.gdx.math.Matrix4;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ProvinceNameData
/*    */ {
/*    */   public float fX;
/*    */   public float fY;
/*    */   public float fX2;
/*    */   public float fY2;
/*    */   public float fCenterX;
/*    */   public float fCenterY;
/* 16 */   public List<Point_XY> drawPoints = new ArrayList<>();
/*    */ 
/*    */   
/* 19 */   public float drawAngleLow = 0.0F;
/*    */   
/* 21 */   public List<Matrix4> drawMatrix4 = new ArrayList<>();
/*    */   
/* 23 */   public float fontScale = 1.0F;
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceNameData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */