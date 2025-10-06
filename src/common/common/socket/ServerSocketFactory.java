package common.socket;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.UnknownHostException;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

public class ServerSocketFactory {

	
	// ==========================================================================================
	
	public static ServerSocket createServerSocket(String host, int port) throws UnknownHostException, IOException {
		return new ServerSocket(port, 50, InetAddress.getByName(host));
	}
	
	
	// ==========================================================================================
		
	public static SSLServerSocket createSslServerSocket(String host, int port) throws IOException {
		SSLServerSocketFactory factory = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
	    return (SSLServerSocket) factory.createServerSocket(port, 50, InetAddress.getByName(host));
	}

	
	// ==========================================================================================

	public static SSLServerSocket createMutualSslServerSocket(String host, int port) throws IOException {
		SSLServerSocketFactory factory = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
	    SSLServerSocket serverSocket = (SSLServerSocket) factory.createServerSocket(port, 50, InetAddress.getByName(host));
	    serverSocket.setNeedClientAuth(true);
	    return serverSocket;
	}
		
		
	// ==========================================================================================

}
