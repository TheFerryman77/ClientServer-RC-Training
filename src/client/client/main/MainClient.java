package client.main;

import client.launch.*;

public class MainClient {

	public static void main(String[] args) {
		
		//String index = args[0];
		String index = "7";
		
		if("1".equals(index)) { LauchnerExcercise1.start(); }
		else if("2".equals(index)) { LauchnerExcercise2.start(); }
		else if("3".equals(index)) { LauchnerExcercise3.start(); }
		else if("4".equals(index)) { LauchnerExcercise4.start(); }
		else if("5".equals(index)) { LauchnerExcercise5.start(); }
		else if("6".equals(index)) { LauchnerExcercise6.start(); }
		else if("7".equals(index)) { LauchnerExcercise7.start(); }
		else if("7".equals(index)) { LauchnerExcercise8.start(); }
		else { System.out.println("Wrong index!");	}
		
		
	}

}
