/*    */ package aoc.kingdoms.lukasz.map.map.Waves;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WavesManager
/*    */ {
/* 11 */   public static List<WavesLine> wavesLines = new ArrayList<>();
/* 12 */   public static int wavesLinesSize = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void addWavesLine(WavesLine wavesLine) {
/* 17 */     wavesLines.add(wavesLine);
/* 18 */     wavesLinesSize = wavesLines.size();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Waves\WavesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */