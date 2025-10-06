package server.server;

import java.io.IOException;
import java.net.Socket;
import java.util.Optional;

import common.client.Client;
import common.client.IClientController;
import common.thread.BaseContiniousThread;

public class ClientConnection extends BaseContiniousThread implements IClientConnection, IClientController  {

	
	// ==========================================================================================
	
	private final Client client;
	
	private Optional<IClientConnectionController> controller = Optional.ofNullable(null);

	private Optional<IClientConnectioDataHandler> clientDataHandler = Optional.ofNullable(null);

	
	// ==========================================================================================
	
	public ClientConnection(Socket clientSocket, IClientConnectionController controller) {
		this(clientSocket, controller, new ClientConnectioDataHandler());
	}
	
	
	public ClientConnection(Socket clientSocket, IClientConnectionController controller, IClientConnectioDataHandler clientDataHandler) {
		
		super();
		
		this.client = new Client(clientSocket);
		this.client.addClientController(this);
		
		this.controller = Optional.ofNullable(controller);
		this.clientDataHandler  = Optional.ofNullable(clientDataHandler);
	}
	

	// ==========================================================================================
	
	@Override
	public void onRun() {
		try {
			this.listen();
		} catch (IOException e) {
			e.printStackTrace();
			this.stop();
		}
	}

	
	// ------------------------------------------------------------------------------------------

	public void listen() throws IOException {
		
		Optional<String> request = this.receiveRequest();
		
		if (request.isPresent() && clientDataHandler.isPresent()) {
			
			String response = clientDataHandler.get().handleData(request.get());
			
			this.sendResponse(response);
		} else {
			/* TODO error handling */
			System.out.println("xxxxx"); 
		}
		
	}

	
	// ==========================================================================================

	public Optional<String> receiveRequest() throws IOException {
		return  this.client.receive();
	}

		
	// ------------------------------------------------------------------------------------------
		
	public void sendResponse(String response) throws IOException {
		this.client.send(response);
	}

	
	// ==========================================================================================

	@Override
	public void onStop() {
		if(!this.client.isStopped())
			this.client.stop();
		this.controller.get().onClientStop(this);
	}


	// ==========================================================================================

	@Override
	public void onClientStop(Client c) {
		this.stop();
	}


	@Override
	public void onRequestReceived(Client c) {
		System.out.println("Request received from: "+ c.toString());		
	}


	@Override
	public void onResponseSend(Client c) {
		 System.out.println("Response send to: "+ c.toString());
	}

	@Override
	public boolean isClosed() {
		return this.client.isClosed();
	}

	
	// ==========================================================================================

}
