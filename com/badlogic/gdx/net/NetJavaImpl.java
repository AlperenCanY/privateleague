/*     */ package com.badlogic.gdx.net;
/*     */ 
/*     */ import com.badlogic.gdx.Net;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URL;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.LinkedBlockingQueue;
/*     */ import java.util.concurrent.SynchronousQueue;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ import java.util.concurrent.ThreadPoolExecutor;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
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
/*     */ public class NetJavaImpl
/*     */ {
/*     */   private final ThreadPoolExecutor executorService;
/*     */   final ObjectMap<Net.HttpRequest, HttpURLConnection> connections;
/*     */   final ObjectMap<Net.HttpRequest, Net.HttpResponseListener> listeners;
/*     */   
/*     */   static class HttpClientResponse
/*     */     implements Net.HttpResponse
/*     */   {
/*     */     private final HttpURLConnection connection;
/*     */     private HttpStatus status;
/*     */     
/*     */     public HttpClientResponse(HttpURLConnection connection) throws IOException {
/*  53 */       this.connection = connection;
/*     */       try {
/*  55 */         this.status = new HttpStatus(connection.getResponseCode());
/*  56 */       } catch (IOException e) {
/*  57 */         this.status = new HttpStatus(-1);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public byte[] getResult() {
/*  63 */       InputStream input = getInputStream();
/*     */ 
/*     */       
/*  66 */       if (input == null) {
/*  67 */         return StreamUtils.EMPTY_BYTES;
/*     */       }
/*     */       
/*     */       try {
/*  71 */         return StreamUtils.copyStreamToByteArray(input, this.connection.getContentLength());
/*  72 */       } catch (IOException e) {
/*  73 */         return StreamUtils.EMPTY_BYTES;
/*     */       } finally {
/*  75 */         StreamUtils.closeQuietly(input);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public String getResultAsString() {
/*  81 */       InputStream input = getInputStream();
/*     */ 
/*     */       
/*  84 */       if (input == null) {
/*  85 */         return "";
/*     */       }
/*     */       
/*     */       try {
/*  89 */         return StreamUtils.copyStreamToString(input, this.connection.getContentLength(), "UTF8");
/*  90 */       } catch (IOException e) {
/*  91 */         return "";
/*     */       } finally {
/*  93 */         StreamUtils.closeQuietly(input);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public InputStream getResultAsStream() {
/*  99 */       return getInputStream();
/*     */     }
/*     */ 
/*     */     
/*     */     public HttpStatus getStatus() {
/* 104 */       return this.status;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getHeader(String name) {
/* 109 */       return this.connection.getHeaderField(name);
/*     */     }
/*     */ 
/*     */     
/*     */     public Map<String, List<String>> getHeaders() {
/* 114 */       return this.connection.getHeaderFields();
/*     */     }
/*     */     
/*     */     private InputStream getInputStream() {
/*     */       try {
/* 119 */         return this.connection.getInputStream();
/* 120 */       } catch (IOException e) {
/* 121 */         return this.connection.getErrorStream();
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NetJavaImpl() {
/* 131 */     this(2147483647);
/*     */   }
/*     */   
/*     */   public NetJavaImpl(int maxThreads) {
/* 135 */     boolean isCachedPool = (maxThreads == Integer.MAX_VALUE);
/* 136 */     this.executorService = new ThreadPoolExecutor(isCachedPool ? 0 : maxThreads, maxThreads, 60L, TimeUnit.SECONDS, isCachedPool ? new SynchronousQueue<>() : new LinkedBlockingQueue<>(), new ThreadFactory()
/*     */         {
/*     */ 
/*     */ 
/*     */           
/* 141 */           AtomicInteger threadID = new AtomicInteger();
/*     */           
/*     */           public Thread newThread(Runnable r) {
/* 144 */             Thread thread = new Thread(r, "NetThread" + this.threadID.getAndIncrement());
/* 145 */             thread.setDaemon(true);
/* 146 */             return thread;
/*     */           }
/*     */         });
/* 149 */     this.executorService.allowCoreThreadTimeOut(!isCachedPool);
/* 150 */     this.connections = new ObjectMap();
/* 151 */     this.listeners = new ObjectMap();
/*     */   }
/*     */   
/*     */   public void sendHttpRequest(final Net.HttpRequest httpRequest, final Net.HttpResponseListener httpResponseListener) {
/* 155 */     if (httpRequest.getUrl() == null) {
/* 156 */       httpResponseListener.failed((Throwable)new GdxRuntimeException("can't process a HTTP request without URL set"));
/*     */       return;
/*     */     } 
/*     */     try {
/*     */       URL url;
/* 161 */       String method = httpRequest.getMethod();
/*     */ 
/*     */       
/* 164 */       boolean doInput = !method.equalsIgnoreCase("HEAD");
/*     */ 
/*     */ 
/*     */       
/* 168 */       final boolean doingOutPut = (method.equalsIgnoreCase("POST") || method.equalsIgnoreCase("PUT") || method.equalsIgnoreCase("PATCH"));
/*     */       
/* 170 */       if (method.equalsIgnoreCase("GET") || method.equalsIgnoreCase("HEAD")) {
/* 171 */         String queryString = "";
/* 172 */         String value = httpRequest.getContent();
/* 173 */         if (value != null && !"".equals(value)) queryString = "?" + value; 
/* 174 */         url = new URL(httpRequest.getUrl() + queryString);
/*     */       } else {
/* 176 */         url = new URL(httpRequest.getUrl());
/*     */       } 
/*     */       
/* 179 */       final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
/* 180 */       connection.setDoOutput(doingOutPut);
/* 181 */       connection.setDoInput(doInput);
/* 182 */       connection.setRequestMethod(method);
/* 183 */       HttpURLConnection.setFollowRedirects(httpRequest.getFollowRedirects());
/*     */       
/* 185 */       putIntoConnectionsAndListeners(httpRequest, httpResponseListener, connection);
/*     */ 
/*     */       
/* 188 */       for (Map.Entry<String, String> header : (Iterable<Map.Entry<String, String>>)httpRequest.getHeaders().entrySet()) {
/* 189 */         connection.addRequestProperty(header.getKey(), header.getValue());
/*     */       }
/*     */       
/* 192 */       connection.setConnectTimeout(httpRequest.getTimeOut());
/* 193 */       connection.setReadTimeout(httpRequest.getTimeOut());
/*     */       
/* 195 */       this.executorService.submit(new Runnable()
/*     */           {
/*     */             public void run()
/*     */             {
/*     */               try {
/* 200 */                 if (doingOutPut) {
/*     */                   
/* 202 */                   String contentAsString = httpRequest.getContent();
/* 203 */                   if (contentAsString != null) {
/* 204 */                     OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), "UTF8");
/*     */                     try {
/* 206 */                       writer.write(contentAsString);
/*     */                     } finally {
/* 208 */                       StreamUtils.closeQuietly(writer);
/*     */                     } 
/*     */                   } else {
/* 211 */                     InputStream contentAsStream = httpRequest.getContentStream();
/* 212 */                     if (contentAsStream != null) {
/* 213 */                       OutputStream os = connection.getOutputStream();
/*     */                       try {
/* 215 */                         StreamUtils.copyStream(contentAsStream, os);
/*     */                       } finally {
/* 217 */                         StreamUtils.closeQuietly(os);
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */                 
/* 223 */                 connection.connect();
/*     */                 
/* 225 */                 NetJavaImpl.HttpClientResponse clientResponse = new NetJavaImpl.HttpClientResponse(connection);
/*     */                 try {
/* 227 */                   Net.HttpResponseListener listener = NetJavaImpl.this.getFromListeners(httpRequest);
/*     */                   
/* 229 */                   if (listener != null) {
/* 230 */                     listener.handleHttpResponse(clientResponse);
/*     */                   }
/* 232 */                   NetJavaImpl.this.removeFromConnectionsAndListeners(httpRequest);
/*     */                 } finally {
/* 234 */                   connection.disconnect();
/*     */                 } 
/* 236 */               } catch (Exception e) {
/* 237 */                 connection.disconnect();
/*     */                 try {
/* 239 */                   httpResponseListener.failed(e);
/*     */                 } finally {
/* 241 */                   NetJavaImpl.this.removeFromConnectionsAndListeners(httpRequest);
/*     */                 } 
/*     */               } 
/*     */             }
/*     */           });
/* 246 */     } catch (Exception e) {
/*     */       try {
/* 248 */         httpResponseListener.failed(e);
/*     */       } finally {
/* 250 */         removeFromConnectionsAndListeners(httpRequest);
/*     */       } 
/*     */       return;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void cancelHttpRequest(Net.HttpRequest httpRequest) {
/* 257 */     Net.HttpResponseListener httpResponseListener = getFromListeners(httpRequest);
/*     */     
/* 259 */     if (httpResponseListener != null) {
/* 260 */       httpResponseListener.cancelled();
/* 261 */       removeFromConnectionsAndListeners(httpRequest);
/*     */     } 
/*     */   }
/*     */   
/*     */   synchronized void removeFromConnectionsAndListeners(Net.HttpRequest httpRequest) {
/* 266 */     this.connections.remove(httpRequest);
/* 267 */     this.listeners.remove(httpRequest);
/*     */   }
/*     */ 
/*     */   
/*     */   synchronized void putIntoConnectionsAndListeners(Net.HttpRequest httpRequest, Net.HttpResponseListener httpResponseListener, HttpURLConnection connection) {
/* 272 */     this.connections.put(httpRequest, connection);
/* 273 */     this.listeners.put(httpRequest, httpResponseListener);
/*     */   }
/*     */   
/*     */   synchronized Net.HttpResponseListener getFromListeners(Net.HttpRequest httpRequest) {
/* 277 */     Net.HttpResponseListener httpResponseListener = (Net.HttpResponseListener)this.listeners.get(httpRequest);
/* 278 */     return httpResponseListener;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\net\NetJavaImpl.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */