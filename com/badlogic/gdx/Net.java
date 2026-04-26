/*     */ package com.badlogic.gdx;
/*     */ 
/*     */ import com.badlogic.gdx.net.HttpStatus;
/*     */ import com.badlogic.gdx.net.ServerSocket;
/*     */ import com.badlogic.gdx.net.ServerSocketHints;
/*     */ import com.badlogic.gdx.net.Socket;
/*     */ import com.badlogic.gdx.net.SocketHints;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pool;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Net
/*     */ {
/*     */   void sendHttpRequest(HttpRequest paramHttpRequest, @Null HttpResponseListener paramHttpResponseListener);
/*     */   
/*     */   void cancelHttpRequest(HttpRequest paramHttpRequest);
/*     */   
/*     */   ServerSocket newServerSocket(Protocol paramProtocol, String paramString, int paramInt, ServerSocketHints paramServerSocketHints);
/*     */   
/*     */   ServerSocket newServerSocket(Protocol paramProtocol, int paramInt, ServerSocketHints paramServerSocketHints);
/*     */   
/*     */   Socket newClientSocket(Protocol paramProtocol, String paramString, int paramInt, SocketHints paramSocketHints);
/*     */   
/*     */   boolean openURI(String paramString);
/*     */   
/*     */   public static interface HttpResponse
/*     */   {
/*     */     byte[] getResult();
/*     */     
/*     */     String getResultAsString();
/*     */     
/*     */     InputStream getResultAsStream();
/*     */     
/*     */     HttpStatus getStatus();
/*     */     
/*     */     String getHeader(String param1String);
/*     */     
/*     */     Map<String, List<String>> getHeaders();
/*     */   }
/*     */   
/*     */   public static interface HttpMethods
/*     */   {
/*     */     public static final String HEAD = "HEAD";
/*     */     public static final String GET = "GET";
/*     */     public static final String POST = "POST";
/*     */     public static final String PUT = "PUT";
/*     */     public static final String PATCH = "PATCH";
/*     */     public static final String DELETE = "DELETE";
/*     */   }
/*     */   
/*     */   public static class HttpRequest
/*     */     implements Pool.Poolable
/*     */   {
/*     */     private String httpMethod;
/*     */     private String url;
/*     */     private Map<String, String> headers;
/* 192 */     private int timeOut = 0;
/*     */     
/*     */     private String content;
/*     */     
/*     */     private InputStream contentStream;
/*     */     
/*     */     private long contentLength;
/*     */     private boolean followRedirects = true;
/*     */     private boolean includeCredentials = false;
/*     */     
/*     */     public HttpRequest() {
/* 203 */       this.headers = new HashMap<>();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public HttpRequest(String httpMethod) {
/* 209 */       this();
/* 210 */       this.httpMethod = httpMethod;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setUrl(String url) {
/* 216 */       this.url = url;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setHeader(String name, String value) {
/* 223 */       this.headers.put(name, value);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setContent(String content) {
/* 231 */       this.content = content;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setContent(InputStream contentStream, long contentLength) {
/* 237 */       this.contentStream = contentStream;
/* 238 */       this.contentLength = contentLength;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setTimeOut(int timeOut) {
/* 245 */       this.timeOut = timeOut;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setFollowRedirects(boolean followRedirects) throws IllegalArgumentException {
/* 253 */       if (followRedirects || Gdx.app.getType() != Application.ApplicationType.WebGL) {
/* 254 */         this.followRedirects = followRedirects;
/*     */       } else {
/* 256 */         throw new IllegalArgumentException("Following redirects can't be disabled using the GWT/WebGL backend!");
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setIncludeCredentials(boolean includeCredentials) {
/* 263 */       this.includeCredentials = includeCredentials;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setMethod(String httpMethod) {
/* 268 */       this.httpMethod = httpMethod;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int getTimeOut() {
/* 274 */       return this.timeOut;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getMethod() {
/* 279 */       return this.httpMethod;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getUrl() {
/* 284 */       return this.url;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getContent() {
/* 289 */       return this.content;
/*     */     }
/*     */ 
/*     */     
/*     */     public InputStream getContentStream() {
/* 294 */       return this.contentStream;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getContentLength() {
/* 299 */       return this.contentLength;
/*     */     }
/*     */ 
/*     */     
/*     */     public Map<String, String> getHeaders() {
/* 304 */       return this.headers;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean getFollowRedirects() {
/* 309 */       return this.followRedirects;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean getIncludeCredentials() {
/* 314 */       return this.includeCredentials;
/*     */     }
/*     */ 
/*     */     
/*     */     public void reset() {
/* 319 */       this.httpMethod = null;
/* 320 */       this.url = null;
/* 321 */       this.headers.clear();
/* 322 */       this.timeOut = 0;
/*     */       
/* 324 */       this.content = null;
/* 325 */       this.contentStream = null;
/* 326 */       this.contentLength = 0L;
/*     */       
/* 328 */       this.followRedirects = true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface HttpResponseListener
/*     */   {
/*     */     void handleHttpResponse(Net.HttpResponse param1HttpResponse);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void failed(Throwable param1Throwable);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void cancelled();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum Protocol
/*     */   {
/* 379 */     TCP;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\Net.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */