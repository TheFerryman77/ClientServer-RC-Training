package server.server;

import common.thread.IBaseThread;

public interface IClientConnection extends IBaseThread {

	public boolean isClosed(); 
}
