package server.launch;

import java.util.Scanner;

import server.config.FileProperties;
import common.socket.ServerSocketFactory;
import server.config.SystemProperties;
import server.handler.HttpRequestHandler;
import server.server.ServerListener;

/**
 * Starts a https server with mutual ssl setup
 */
public class LauncherHttpMultipleHosts {

	public static void start() {

		
		SystemProperties.setSystemProperties();
		
		String ip1 = FileProperties.getInctance().getProperty("listener1.ip");
		int port1 =FileProperties.getInctance().getPropertyAsInt("listener1.port");
		
		String ip2 = FileProperties.getInctance().getProperty("listener2.ip");
		int port2 =FileProperties.getInctance().getPropertyAsInt("listener2.port");
		
		String ip3 = FileProperties.getInctance().getProperty("listener3.ip");
		int port3 =FileProperties.getInctance().getPropertyAsInt("listener3.port");
		
		ServerListener sl1 = null;
		ServerListener sl2 = null;
		ServerListener sl3 = null;
						
		try {
		
			sl1 = new ServerListener(ServerSocketFactory.createMutualSslServerSocket(ip1, port1), HttpRequestHandler.class);
			sl1.start();
			
			sl2 = new ServerListener(ServerSocketFactory.createMutualSslServerSocket(ip2, port2), HttpRequestHandler.class);
			sl2.start();
			
			sl3 = new ServerListener(ServerSocketFactory.createMutualSslServerSocket(ip3, port3), HttpRequestHandler.class);
			sl3.start();
			
			
			
			try (Scanner scanner = new Scanner(System.in)) {
			 	scanner.nextLine();
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			if(sl1 != null) sl1.stop();
			if(sl2 != null) sl2.stop();
			if(sl3 != null) sl3.stop();
		}
	}

	
}
