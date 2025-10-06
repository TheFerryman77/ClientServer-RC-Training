package common.client;

public interface IClientController {
	
	public void onClientStop(Client c);

	public void onRequestReceived(Client c);
	
	public void onResponseSend(Client c);

	
}
