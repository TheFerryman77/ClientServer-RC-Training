package client.launch;

import java.util.Optional;

import client.client.TcpClient;
import client.config.FileProperties;
import client.config.SystemProperties;
import client.data.HttpRequest;
import common.socket.ClientSocketFactory;


/**
 * Starts a simple https client with mutual ssl setup and ssl certificate pinning (secure)
 */
public class LauchnerExcercise8 {

	public static void start() {
		
		
		SystemProperties.setSystemPropertiesMutualSsl();
		
		String[] hosts = new String [] {
			FileProperties.getInctance().getProperty("server1.host"),
			FileProperties.getInctance().getProperty("server2.host"),
			FileProperties.getInctance().getProperty("server2.host")
		};	
		
		
		int[] ports = new int[] {
			FileProperties.getInctance().getPropertyAsInt("server1.port"),
			FileProperties.getInctance().getPropertyAsInt("server2.port"),
			FileProperties.getInctance().getPropertyAsInt("server3.port")
		};
		
		
		try {
			
			for (int i=0; i < hosts.length; i++) {
			
				TcpClient c = new TcpClient(ClientSocketFactory.createSslSocket(hosts[i], ports[i]));
		
				String request = HttpRequest.createRequest(hosts[i]);
				
				System.out.println("========== Client["+ (i+1) +"] started ==========");
				
				System.out.println(request);
				Optional<String> response = c.sendRequest(request);
				
				System.out.println("----------------------------");
				
				response.ifPresent(r -> { System.out.println(r); });
				
				System.out.println("========== Client["+ (i+1) +"] stopped ==========");
				
				c.stop();
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
}
