package client.main;

import client.launch.*;

public class MainClient {

	public static void main(String[] args) {
		
		//String index = args[0];
		String index = "7";
		
		if("1".equals(index)) { LauchnerExcercise_01.start(); }
		else if("2".equals(index)) { LauchnerExcercise_02.start(); }
		else if("3".equals(index)) { LauchnerExcercise_03.start(); }
		else if("4".equals(index)) { LauchnerExcercise_04.start(); }
		else if("5".equals(index)) { LauchnerExcercise_05.start(); }
		else if("6".equals(index)) { LauchnerExcercise_06.start(); }
		else if("7".equals(index)) { LauchnerExcercise_07.start(); }
		else if("7".equals(index)) { LauchnerExcercise_09.start(); }
		else { System.out.println("Wrong index!");	}
		
		
	}

}
