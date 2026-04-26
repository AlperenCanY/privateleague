/*     */ package com.badlogic.gdx.net;
/*     */ 
/*     */ import com.badlogic.gdx.Net;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.Socket;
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
/*     */ public class NetJavaSocketImpl
/*     */   implements Socket
/*     */ {
/*     */   private Socket socket;
/*     */   
/*     */   public NetJavaSocketImpl(Net.Protocol protocol, String host, int port, SocketHints hints) {
/*     */     try {
/*  38 */       this.socket = new Socket();
/*  39 */       applyHints(hints);
/*     */ 
/*     */       
/*  42 */       InetSocketAddress address = new InetSocketAddress(host, port);
/*  43 */       if (hints != null) {
/*  44 */         this.socket.connect(address, hints.connectTimeout);
/*     */       } else {
/*  46 */         this.socket.connect(address);
/*     */       } 
/*  48 */     } catch (Exception e) {
/*  49 */       throw new GdxRuntimeException("Error making a socket connection to " + host + ":" + port, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public NetJavaSocketImpl(Socket socket, SocketHints hints) {
/*  54 */     this.socket = socket;
/*  55 */     applyHints(hints);
/*     */   }
/*     */   
/*     */   private void applyHints(SocketHints hints) {
/*  59 */     if (hints != null) {
/*     */       try {
/*  61 */         this.socket.setPerformancePreferences(hints.performancePrefConnectionTime, hints.performancePrefLatency, hints.performancePrefBandwidth);
/*     */         
/*  63 */         this.socket.setTrafficClass(hints.trafficClass);
/*  64 */         this.socket.setTcpNoDelay(hints.tcpNoDelay);
/*  65 */         this.socket.setKeepAlive(hints.keepAlive);
/*  66 */         this.socket.setSendBufferSize(hints.sendBufferSize);
/*  67 */         this.socket.setReceiveBufferSize(hints.receiveBufferSize);
/*  68 */         this.socket.setSoLinger(hints.linger, hints.lingerDuration);
/*  69 */         this.socket.setSoTimeout(hints.socketTimeout);
/*  70 */       } catch (Exception e) {
/*  71 */         throw new GdxRuntimeException("Error setting socket hints.", e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isConnected() {
/*  78 */     if (this.socket != null) {
/*  79 */       return this.socket.isConnected();
/*     */     }
/*  81 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public InputStream getInputStream() {
/*     */     try {
/*  88 */       return this.socket.getInputStream();
/*  89 */     } catch (Exception e) {
/*  90 */       throw new GdxRuntimeException("Error getting input stream from socket.", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public OutputStream getOutputStream() {
/*     */     try {
/*  97 */       return this.socket.getOutputStream();
/*  98 */     } catch (Exception e) {
/*  99 */       throw new GdxRuntimeException("Error getting output stream from socket.", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRemoteAddress() {
/* 105 */     return this.socket.getRemoteSocketAddress().toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 110 */     if (this.socket != null)
/*     */       try {
/* 112 */         this.socket.close();
/* 113 */         this.socket = null;
/* 114 */       } catch (Exception e) {
/* 115 */         throw new GdxRuntimeException("Error closing socket.", e);
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\net\NetJavaSocketImpl.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */