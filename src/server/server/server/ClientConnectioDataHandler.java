package server.server;

import server.data.HttpResponse;

public class ClientConnectioDataHandler implements IClientConnectioDataHandler {

	@Override
	public String handleData(String data) {
		return HttpResponse.createResponse();
	}

}
