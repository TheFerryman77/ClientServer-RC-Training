package server.launch;

import java.util.Scanner;

import server.config.FileProperties;
import common.socket.ServerSocketFactory;
import server.config.SystemProperties;
import server.server.ServerListener;

/**
 * Starts a https server with mutual ssl setup
 */
public class LauncherMutualSsl {

	public static void start() {

		
		SystemProperties.setSystemProperties();
		
		String ip = FileProperties.getInctance().getProperty("listener.ip");
		int port =FileProperties.getInctance().getPropertyAsInt("listener.port");
		
		ServerListener sl = null;
		
		try {
		
			sl = new ServerListener(ServerSocketFactory.createMutualSslServerSocket(ip, port));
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
