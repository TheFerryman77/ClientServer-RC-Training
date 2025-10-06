package server.server;

public interface IClientConnectionController {

	
	public void onClientError(IClientConnection cc);
	
	public void onClientStop(IClientConnection cc);

}
