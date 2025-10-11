package client.launch;

import java.util.Optional;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

import client.client.TcpClient;
import client.config.FileProperties;
import client.config.SystemProperties;
import client.data.HttpRequest;
import common.socket.ClientSocketFactory;

/**
 * Starts a simple https client with mutual ssl setup and hostname verifier
 */
public class LauchnerExcercise_05 {

	public static void start() {
		
		
		SystemProperties.setSystemPropertiesMutualSsl();
		
		String host = FileProperties.getInctance().getProperty("server.host");
		int port =FileProperties.getInctance().getPropertyAsInt("server.port");
	
		String request = HttpRequest.createRequest();
		
		try {
		
			// ----------------------------------------------------------------------
			SSLSocket socket = ClientSocketFactory.createSslSocket(host, port);
			SSLSession session = socket.getSession();
			
			HostnameVerifier hostnameVerifier = new HostnameVerifier() {
			    @Override
			    public boolean verify(String hostname, SSLSession session) {
			        return ("CN="+ host).equals(hostname); 
			    }
			};
			
			if(!hostnameVerifier.verify(session.getPeerPrincipal().getName(), session)) {
				throw new SSLHandshakeException("Expected server.mydomain.com, found " + session.getPeerPrincipal().getName());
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
