/*    */ package com.badlogic.gdx.backends.lwjgl3;
/*    */ 
/*    */ import com.apple.eio.FileManager;
/*    */ import com.badlogic.gdx.Net;
/*    */ import com.badlogic.gdx.net.NetJavaImpl;
/*    */ import com.badlogic.gdx.net.NetJavaServerSocketImpl;
/*    */ import com.badlogic.gdx.net.NetJavaSocketImpl;
/*    */ import com.badlogic.gdx.net.ServerSocket;
/*    */ import com.badlogic.gdx.net.ServerSocketHints;
/*    */ import com.badlogic.gdx.net.Socket;
/*    */ import com.badlogic.gdx.net.SocketHints;
/*    */ import com.badlogic.gdx.utils.SharedLibraryLoader;
/*    */ import java.awt.Desktop;
/*    */ import java.io.IOException;
/*    */ import java.net.URI;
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
/*    */ public class Lwjgl3Net
/*    */   implements Net
/*    */ {
/*    */   NetJavaImpl netJavaImpl;
/*    */   
/*    */   public Lwjgl3Net(Lwjgl3ApplicationConfiguration configuration) {
/* 41 */     this.netJavaImpl = new NetJavaImpl(configuration.maxNetThreads);
/*    */   }
/*    */ 
/*    */   
/*    */   public void sendHttpRequest(Net.HttpRequest httpRequest, Net.HttpResponseListener httpResponseListener) {
/* 46 */     this.netJavaImpl.sendHttpRequest(httpRequest, httpResponseListener);
/*    */   }
/*    */ 
/*    */   
/*    */   public void cancelHttpRequest(Net.HttpRequest httpRequest) {
/* 51 */     this.netJavaImpl.cancelHttpRequest(httpRequest);
/*    */   }
/*    */ 
/*    */   
/*    */   public ServerSocket newServerSocket(Net.Protocol protocol, String ipAddress, int port, ServerSocketHints hints) {
/* 56 */     return (ServerSocket)new NetJavaServerSocketImpl(protocol, ipAddress, port, hints);
/*    */   }
/*    */ 
/*    */   
/*    */   public ServerSocket newServerSocket(Net.Protocol protocol, int port, ServerSocketHints hints) {
/* 61 */     return (ServerSocket)new NetJavaServerSocketImpl(protocol, port, hints);
/*    */   }
/*    */ 
/*    */   
/*    */   public Socket newClientSocket(Net.Protocol protocol, String host, int port, SocketHints hints) {
/* 66 */     return (Socket)new NetJavaSocketImpl(protocol, host, port, hints);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean openURI(String URI) {
/* 71 */     if (SharedLibraryLoader.isMac) {
/*    */       try {
/* 73 */         FileManager.openURL(URI);
/* 74 */         return true;
/* 75 */       } catch (IOException e) {
/* 76 */         return false;
/*    */       } 
/*    */     }
/*    */     try {
/* 80 */       Desktop.getDesktop().browse(new URI(URI));
/* 81 */       return true;
/* 82 */     } catch (Throwable t) {
/* 83 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Net.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */