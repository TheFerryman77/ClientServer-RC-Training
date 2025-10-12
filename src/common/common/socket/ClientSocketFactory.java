package common.socket;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyStore;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

import common.ssl.SslPinningTrustManager;

public class ClientSocketFactory {

	
	// ==========================================================================================
	
	public static Socket createSocket(String host, int port) throws UnknownHostException, IOException {
		Socket s = new Socket(InetAddress.getByName(host), port); 
		return s;
	} 
	
	
	// ------------------------------------------------------------------------------------------
	
	public static Socket createSocket_withProxy(String proxy_host, int proxy_port, String host, int port) throws UnknownHostException, IOException {
		Socket s = new Socket(new Proxy(Type.HTTP, new InetSocketAddress(InetAddress.getByName(proxy_host), proxy_port)));
		s.connect(new InetSocketAddress(InetAddress.getByName(host), port));
		return s;
	} 

	
	// ==========================================================================================

	public static SSLSocket createSslSocket(String host, int port) throws UnknownHostException, IOException {
		SSLSocketFactory sslsocketfactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
		SSLSocket s = (SSLSocket) sslsocketfactory.createSocket(host, port);
		return s;
	} 
	

	// ------------------------------------------------------------------------------------------
	
	public static SSLSocket createSslSocket_withProxy(String proxy_host, int proxy_port, String host, int port) throws UnknownHostException, IOException {
		
		InetSocketAddress proxyAddress = new InetSocketAddress(InetAddress.getByName(proxy_host), proxy_port);
		InetSocketAddress hostAddress = new InetSocketAddress(InetAddress.getByName(host), port);
		
		Socket s = new Socket(new Proxy(Type.HTTP, proxyAddress));
		s.connect(hostAddress);
			
		SSLSocketFactory sslsocketfactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
		
		return (SSLSocket) sslsocketfactory.createSocket(s, hostAddress.getHostName(), hostAddress.getPort(), true);
	} 

	
	// ==========================================================================================

	
	public static SSLSocket createSslSocketPinned(String host, int port, String pinnedKey) throws Exception {
	    
	    KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        InputStream readStream = new FileInputStream(System.getProperty("javax.net.ssl.keyStore"));
        keyStore.load(readStream, System.getProperty("javax.net.ssl.keyStorePassword").toCharArray());
        
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, System.getProperty("javax.net.ssl.keyStorePassword").toCharArray());
        
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init(keyStore);
    
       	SslPinningTrustManager trustManager = new SslPinningTrustManager(tmf, pinnedKey);
	    SSLContext sslContext = SSLContext.getInstance("TLS");
	    
	    sslContext.init(keyManagerFactory.getKeyManagers(),	new javax.net.ssl.TrustManager[]{trustManager}, null);
	    
	    SSLSocketFactory sslsocketfactory = (SSLSocketFactory) sslContext.getSocketFactory();
		return (SSLSocket) sslsocketfactory.createSocket(host, port);
	}

	
	// ==========================================================================================

}
