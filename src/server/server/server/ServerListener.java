package server.server;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.List;

import common.thread.BaseContiniousThread;
import server.handler.IRequestHandler;

public class ServerListener extends BaseContiniousThread implements IServerListener, IClientConnectionController {
	
	// ==========================================================================================
	
	private ServerSocket serverSocket;
	
	private final List<IClientConnection> clientConnections = new ArrayList<IClientConnection>(); 

	private boolean started = false;
	
	private Class<? extends IRequestHandler> requestHandlerClass;

	// ==========================================================================================

	public ServerListener(ServerSocket serverSocket, Class<? extends IRequestHandler> requestHandlerClass) {
		super();
		this.serverSocket = serverSocket;
		this.requestHandlerClass = requestHandlerClass;
	}


	// ==========================================================================================

	@Override
	public void onRun() {
		
		if(this.started == false) {
			this.started = true;
			System.out.println("Server started: "+  this.serverSocket.getLocalSocketAddress());
		}
		
		this.listen();
	}
	

	// ------------------------------------------------------------------------------------------

	public void listen() {
		ClientConnection cc = null;
		
		try {
			
			while(isRunning()) {
				
				cc = new ClientConnection(serverSocket.accept(), this, this.requestHandlerClass.getDeclaredConstructor().newInstance());
				
				this.addClientConnection(cc);
				cc.start();
			}
			
		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException
			| InvocationTargetException | NoSuchMethodException | SecurityException e) {
				e.printStackTrace();
		} catch (IOException e) {
			// e.printStackTrace();
		}
	}

	
	// ==========================================================================================

	@Override
	public void onStop() {
		
		try {
			this.serverSocket.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		this.stopAllClientConnections();
		this.removeAllClientConnections();
		
		if(this.started == true) {
			this.started = false;
			System.out.println("Server stopped: "+  this.serverSocket.getLocalSocketAddress());
		}
	}


	// ==========================================================================================
	
	private void addClientConnection(IClientConnection cc){
		synchronized (this) {
			if(!clientConnections.contains(cc))
				this.clientConnections.add(cc);	
		}
	}
	

	// ------------------------------------------------------------------------------------------
	
	private  void removeClientConnection(IClientConnection cc){
		synchronized (this) {
			if(clientConnections.contains(cc))
				this.clientConnections.remove(cc);	
		}
	}
	
	
	// ------------------------------------------------------------------------------------------

	private void removeAllClientConnections() {
		synchronized (this) {
			this.clientConnections.clear();
		}
	}
	

	// ------------------------------------------------------------------------------------------
	
	private void stopAllClientConnections() {
		clientConnections.stream().filter(cc -> cc.isRunning()).forEach(cc -> { cc.stop(); });
	}
	

	// ==========================================================================================

	@Override
	public void onClientError(IClientConnection cc) {
		this.removeClientConnection(cc);
	}


	// ------------------------------------------------------------------------------------------

	@Override
	public void onClientStop(IClientConnection cc) {
		this.removeClientConnection(cc);
	}

	
	// ==========================================================================================


}
