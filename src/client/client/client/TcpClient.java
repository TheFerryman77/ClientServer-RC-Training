package client.client;

import java.net.Socket;
import java.util.Optional;

import common.client.Client;

public class TcpClient extends Client implements ITcpClient {


	// ==========================================================================================
	
	public TcpClient(Socket s) {
		super(s);
	}


	// ==========================================================================================

	public Optional<String> sendRequest(String request) throws Exception {

		this.send(request);
		
		return this.receive();
	}
	
	
	// ==========================================================================================

}
