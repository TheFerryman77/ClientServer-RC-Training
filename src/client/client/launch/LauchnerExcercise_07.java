package client.launch;

import java.util.Optional;

import javax.net.ssl.SSLSocket;

import client.client.TcpClient;
import client.config.FileProperties;
import client.config.SystemProperties;
import client.data.HttpRequest;
import common.socket.ClientSocketFactory;


/**
 * Starts a simple https client with mutual ssl setup and ssl certificate pinning (secure)
 */
public class LauchnerExcercise_07 {

	public static void start() {
		
		
		SystemProperties.setSystemPropertiesMutualSsl();
		
		String host = FileProperties.getInctance().getProperty("server.host");
		int port =FileProperties.getInctance().getPropertyAsInt("server.port");
	
		
		String request = HttpRequest.createRequest();
		
		try {
		
			// ----------------------------------------------------------------------
			
			// X509Certificate serverCert = CertificateUtil.readCertFromFile(new File("./certs/server.cert"));
			// String pinnedKey = CertificateUtil.calcBase64Hash(serverCert);
			
			String pinnedKey = "SvuUCMV0Vy8GkoiVTB5rZ8xYgnD4Trj1vaUHaO2GEFs=";
			
			SSLSocket socket = ClientSocketFactory.createSslSocketPinned(host, port, pinnedKey);
			// ----------------------------------------------------------------------
			
			TcpClient c = new TcpClient(socket);
					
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
