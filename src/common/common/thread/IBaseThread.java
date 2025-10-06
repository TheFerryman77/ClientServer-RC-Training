package common.thread;

public interface IBaseThread extends Runnable {

	public void start();
	
	public void stop();
		
	public boolean isRunning();
		
}
