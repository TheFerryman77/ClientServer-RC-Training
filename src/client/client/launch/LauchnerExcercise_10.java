package client.launch;

import java.util.Optional;

import client.client.TcpClient;
import client.config.FileProperties;
import client.config.SystemProperties;
import common.socket.ClientSocketFactory;


/**
 * Starts a simple https client with mutual ssl setup and ssl certificate pinning (secure)
 */
public class LauchnerExcercise_10 {

	public static void start() {
		
		
		SystemProperties.setSystemPropertiesMutualSsl();
		
		String host = FileProperties.getInctance().getProperty("server.host");
		int port =FileProperties.getInctance().getPropertyAsInt("server.port");
		
		
		try {
			
			TcpClient c = new TcpClient(ClientSocketFactory.createSslSocket(host, port));
		
			System.out.println("========== Client started ==========");
				
			String request= "ping";	
			System.out.println(request);
			
			Optional<String> response = c.sendRequest(request);
				
			System.out.println("----------------------------");
				
			response.ifPresent(r -> { System.out.println(r); });
			
			
			System.out.println("----------------------------");
			System.out.println("----------------------------");
			
			
			System.out.println(request);
			
			response = c.sendRequest(request);
				
			System.out.println("----------------------------");
				
			response.ifPresent(r -> { System.out.println(r); });
			
			System.out.println("========== Client stopped ==========");
				
			c.stop();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
}
