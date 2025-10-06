package server.main;

import server.launch.*;

public class MainServer {

	public static void main(String[] args) {
		
		String index = args[0];
		
		if("1".equals(index)) { LauncherTcp.start(); }
		else if("2".equals(index)) { LauncherSsl.start(); }
		else if("3".equals(index)) { LauncherSsl.start(); }
		else if("4".equals(index)) { LauncherMutualSsl.start(); }
		else if("5".equals(index)) { LauncherMutualSsl.start(); }
		else if("6".equals(index)) { LauncherMutualSsl.start(); }
		else if("7".equals(index)) { LauncherMutualSsl.start(); }
		else if("8".equals(index)) { LauncherMultipleHosts.start(); }
		else { System.out.println("Wrong index!");	}
		
	}

}
