package client.launch;

import java.util.Optional;

import client.client.TcpClient;
import client.config.FileProperties;
import client.config.SystemProperties;
import client.data.HttpRequest;
import common.socket.ClientSocketFactory;


/**
 * Starts a simple https client with option to set a proxy
 */
public class LauchnerExcercise2 {

	public static void start() {
		
		
		SystemProperties.setSystemPropertiesSsl();
		
		String host = FileProperties.getInctance().getProperty("server.host");
		int port =FileProperties.getInctance().getPropertyAsInt("server.port");
	
		String request = HttpRequest.createRequest();
		
		// ----------------------------------------------------------------------
		String proxyHost = System.getProperty("app.http.proxyHost", "");
		String proxyPort = System.getProperty("app.http.proxyPort", "");
		boolean isProxySet = !proxyHost.isEmpty() && !proxyPort.isEmpty(); 
		// ----------------------------------------------------------------------
				
		
		try {
			
			// ----------------------------------------------------------------------
			TcpClient c = isProxySet ? 
					new TcpClient(ClientSocketFactory.createSslSocket_withProxy(proxyHost, Integer.parseInt(proxyPort), host, port)) :
					new TcpClient(ClientSocketFactory.createSslSocket(host, port));
				
			// ----------------------------------------------------------------------
			
			System.out.println("========== Client started ==========");
			
			System.out.println(request);
			Optional<String> response = c.sendRequest(request);
			
			System.out.println("----------------------------");
			
			response.ifPresent(r -> { System.out.println(r); });
			
			System.out.println("========== Client stopped ==========");
			
			c.stop();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
