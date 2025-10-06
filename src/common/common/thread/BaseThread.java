package common.thread;

public abstract class BaseThread implements IBaseThread {


	// ==========================================================================================
	
	private boolean running = false; 
	
	// ==========================================================================================

	public BaseThread() {
		super();
	}
	
	
	// ==========================================================================================
	
	@Override
	public void start() {
		this.setRunning(true);
		new Thread(this).start();
	}
	
	
	// ------------------------------------------------------------------------------------------

	@Override
	public void stop() {
		this.setRunning(false);
		this.onStop();
	}

	
	// ==========================================================================================


	@Override
	public boolean isRunning() {
		return this.running;
	}

	
	// ------------------------------------------------------------------------------------------

	protected void setRunning(boolean running) {
		this.running = running;
	}


	// ==========================================================================================

	@Override
	public void run() {
		
		this.setRunning(true);
		
		this.onRun();
		
		this.stop();
		
	}

	
	// ==========================================================================================

	protected abstract void onStop();
	
	public abstract void onRun();

}
