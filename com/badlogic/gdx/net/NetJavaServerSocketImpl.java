/*    */ package com.badlogic.gdx.net;
/*    */ 
/*    */ import com.badlogic.gdx.Net;
/*    */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*    */ import java.net.InetSocketAddress;
/*    */ import java.net.ServerSocket;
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
/*    */ public class NetJavaServerSocketImpl
/*    */   implements ServerSocket
/*    */ {
/*    */   private Net.Protocol protocol;
/*    */   private ServerSocket server;
/*    */   
/*    */   public NetJavaServerSocketImpl(Net.Protocol protocol, int port, ServerSocketHints hints) {
/* 36 */     this(protocol, null, port, hints);
/*    */   }
/*    */   
/*    */   public NetJavaServerSocketImpl(Net.Protocol protocol, String hostname, int port, ServerSocketHints hints) {
/* 40 */     this.protocol = protocol;
/*    */     
/*    */     try {
/*    */       InetSocketAddress address;
/*    */       
/* 45 */       this.server = new ServerSocket();
/* 46 */       if (hints != null) {
/* 47 */         this.server.setPerformancePreferences(hints.performancePrefConnectionTime, hints.performancePrefLatency, hints.performancePrefBandwidth);
/*    */         
/* 49 */         this.server.setReuseAddress(hints.reuseAddress);
/* 50 */         this.server.setSoTimeout(hints.acceptTimeout);
/* 51 */         this.server.setReceiveBufferSize(hints.receiveBufferSize);
/*    */       } 
/*    */ 
/*    */ 
/*    */       
/* 56 */       if (hostname != null) {
/* 57 */         address = new InetSocketAddress(hostname, port);
/*    */       } else {
/* 59 */         address = new InetSocketAddress(port);
/*    */       } 
/*    */       
/* 62 */       if (hints != null) {
/* 63 */         this.server.bind(address, hints.backlog);
/*    */       } else {
/* 65 */         this.server.bind(address);
/*    */       } 
/* 67 */     } catch (Exception e) {
/* 68 */       throw new GdxRuntimeException("Cannot create a server socket at port " + port + ".", e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Net.Protocol getProtocol() {
/* 74 */     return this.protocol;
/*    */   }
/*    */ 
/*    */   
/*    */   public Socket accept(SocketHints hints) {
/*    */     try {
/* 80 */       return new NetJavaSocketImpl(this.server.accept(), hints);
/* 81 */     } catch (Exception e) {
/* 82 */       throw new GdxRuntimeException("Error accepting socket.", e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void dispose() {
/* 88 */     if (this.server != null)
/*    */       try {
/* 90 */         this.server.close();
/* 91 */         this.server = null;
/* 92 */       } catch (Exception e) {
/* 93 */         throw new GdxRuntimeException("Error closing server.", e);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\net\NetJavaServerSocketImpl.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */