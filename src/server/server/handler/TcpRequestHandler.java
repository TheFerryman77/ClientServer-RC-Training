package server.handler;

public class TcpRequestHandler implements IRequestHandler {

	@Override
	public String handleData(String data) {
		return "pong";
	}

}
