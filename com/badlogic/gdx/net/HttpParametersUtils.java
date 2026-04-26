/*    */ package com.badlogic.gdx.net;
/*    */ 
/*    */ import java.io.UnsupportedEncodingException;
/*    */ import java.net.URLEncoder;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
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
/*    */ public final class HttpParametersUtils
/*    */ {
/* 32 */   public static String defaultEncoding = "UTF-8";
/* 33 */   public static String nameValueSeparator = "=";
/* 34 */   public static String parameterSeparator = "&";
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String convertHttpParameters(Map<String, String> parameters) {
/* 40 */     Set<String> keySet = parameters.keySet();
/* 41 */     StringBuilder convertedParameters = new StringBuilder();
/* 42 */     for (String name : keySet) {
/* 43 */       convertedParameters.append(encode(name, defaultEncoding));
/* 44 */       convertedParameters.append(nameValueSeparator);
/* 45 */       convertedParameters.append(encode(parameters.get(name), defaultEncoding));
/* 46 */       convertedParameters.append(parameterSeparator);
/*    */     } 
/* 48 */     if (convertedParameters.length() > 0) convertedParameters.deleteCharAt(convertedParameters.length() - 1); 
/* 49 */     return convertedParameters.toString();
/*    */   }
/*    */   
/*    */   private static String encode(String content, String encoding) {
/*    */     try {
/* 54 */       return URLEncoder.encode(content, encoding);
/* 55 */     } catch (UnsupportedEncodingException e) {
/* 56 */       throw new IllegalArgumentException(e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\net\HttpParametersUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */