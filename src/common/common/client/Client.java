package common.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Client {

	// ==========================================================================================

	private Optional<Socket> socket = Optional.ofNullable(null);
		
	private Optional<BufferedReader> optReader = Optional.ofNullable(null);
	private Optional<PrintWriter> optWriter = Optional.ofNullable(null);

	private final List<IClientController> clientControllers = new ArrayList<IClientController>();
	
	
	// ==========================================================================================
	
	public Client(Socket socket) {
		super();
		this.init(socket);
	}

	
	// ==========================================================================================
	
	private void init(Socket socket) {
		
		this.socket = Optional.of(socket);
		
		try {
			
			this.optWriter = Optional.ofNullable(new PrintWriter(this.socket.get().getOutputStream(), true));
			this.optReader = Optional.ofNullable(new BufferedReader(new InputStreamReader(
					this.socket.get().getInputStream())));
			
		} catch (Exception e) {
			e.printStackTrace();
			this.stop();
		}
	}
	
	
	// ==========================================================================================

	public Optional<String> receive() throws IOException {
			
		StringBuilder request = new StringBuilder();
		Optional<String> optRet = Optional.ofNullable(null);
		
		if(this.socket.isPresent()) { // && !this.socket.get().isClosed()) {
			
			do {			
					
				int byteData = this.optReader.get().read();
					
				if(byteData == -1) {
					this.stop();
					break;
				}
					
				request.append((char) byteData);
				
				
				
			} while(this.optReader.get().ready());
			
			optRet = Optional.ofNullable(request.toString());
			
			if(!optRet.get().isEmpty())
				this.clientControllers.stream().forEach(c -> { c.onRequestReceived(this); }); 
		
		}
			
		return optRet;
	
	}

			
	// ------------------------------------------------------------------------------------------
			
	public void send(String data) throws IOException {
		if(!this.socket.get().isClosed() && this.optWriter.isPresent()) {
			this.optWriter.get().write(data);
			this.optWriter.get().flush();
			
			this.clientControllers.stream().forEach(c -> { c.onResponseSend(this); });
		}
	}

	
	// ==========================================================================================

	public void stop() {
		
		if(!this.isStopped()) {
			try { this.socket.get().close(); } 
			catch (IOException e) {	e.printStackTrace(); }
		}
				
		this.optReader.ifPresent(o -> {try {
			o.close();
		} catch (IOException e) {
			e.printStackTrace();
		}});
		
		
		this.optWriter.ifPresent(o -> {
			o.close();
		});
	
		this.clientControllers.stream().forEach(c -> { c.onClientStop(this); }); 
	}

	// ------------------------------------------------------------------------------------------
	
	
	public boolean isStopped() {
		return this.socket.get().isClosed();
	}
	
	
	// ==========================================================================================
	
	public void addClientController(IClientController c) {
		if(!this.clientControllers.contains(c)) {
			this.clientControllers.add(c);
		}
	}

	
	// ------------------------------------------------------------------------------------------
	
	public void removeClientController(IClientController c) {
		if(this.clientControllers.contains(c)) {
			this.clientControllers.remove(c);
		}
	}		
	
	
	// ==========================================================================================

	public String toString() {
		return this.socket.get().getRemoteSocketAddress().toString();
	}		
	

	// ==========================================================================================

	public boolean isClosed() {
		return this.socket.get().isClosed();
	}		

}
