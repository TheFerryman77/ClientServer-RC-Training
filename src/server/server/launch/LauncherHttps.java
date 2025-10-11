package server.launch;

import java.util.Scanner;

import server.config.FileProperties;
import common.socket.ServerSocketFactory;
import server.config.SystemProperties;
import server.handler.HttpRequestHandler;
import server.server.ServerListener;

/**
 * Starts a https server
 */
public class LauncherHttps {

	public static void start() {

		SystemProperties.setSystemProperties();
		
		System.setProperty("javax.net.ssl.keyStore", "./keystore/ssl/server.jks");
		System.setProperty("javax.net.ssl.trustStore", "./keystore/ssl/server.jks");
		
		String ip = FileProperties.getInctance().getProperty("listener.ip");
		int port =FileProperties.getInctance().getPropertyAsInt("listener.port");
		
		ServerListener sl = null;
	
		
		try {
		
			sl = new ServerListener(ServerSocketFactory.createSslServerSocket(ip, port), HttpRequestHandler.class);
			sl.start();
			
			try (Scanner scanner = new Scanner(System.in)) {
			 	scanner.nextLine();
			}
			
		} catch(Exception e) {
			System.err.println(e);
		} finally {
			if(sl != null) sl.stop();
		}
	}

	
}
