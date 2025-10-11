package client.launch;

import java.util.Optional;

import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

import client.client.TcpClient;
import client.config.FileProperties;
import client.config.SystemProperties;
import client.data.HttpRequest;
import common.socket.ClientSocketFactory;
import common.ssl.CertificateUtil;


/**
 * Starts a simple https client with mutual ssl setup and ssl certificate pinning (insecure)
 */
public class LauchnerExcercise_06 {

	public static void start() {
		
		
		SystemProperties.setSystemPropertiesMutualSsl();
		
		String host = FileProperties.getInctance().getProperty("server.host");
		int port =FileProperties.getInctance().getPropertyAsInt("server.port");
	
		
		String request = HttpRequest.createRequest();
		
		try {
		
			// ----------------------------------------------------------------------
			final String expFingerpring = "67:C8:DA:83:CB:08:D7:87:9B:0E:8A:27:CF:CE:F5:E9:46:E0:3F:F3:30:C5:94:3B:5E:7A:A8:78:74:D3:FE:73";
			
			SSLSocket socket = ClientSocketFactory.createSslSocket(host, port);
			

			String fingerprint = CertificateUtil.calcFingerprint(
					socket.getSession().getPeerCertificates()[0]);
			
			if(!expFingerpring.equals(fingerprint)) {
				throw new SSLPeerUnverifiedException("Fingerprint not machtching");
			}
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
