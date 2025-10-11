package server.handler;

import server.data.HttpResponse;

public class HttpRequestHandler implements IRequestHandler {

	@Override
	public String handleData(String data) {
		return HttpResponse.createResponse();
	}

}
