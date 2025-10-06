package common.thread;

public abstract class BaseContiniousThread extends BaseThread {


	// ==========================================================================================

	@Override
	public void run() {
		
		this.setRunning(true);
		
		try {
			
			while(this.isRunning()) {
			
				this.onRun();
				
				Thread.sleep(10);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			this.onStop();
		}
	}


	// ==========================================================================================

}
