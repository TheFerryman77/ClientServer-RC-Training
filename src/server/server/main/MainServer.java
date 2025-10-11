package server.main;

import server.launch.*;

public class MainServer {

	public static void main(String[] args) {
		
		String index = args[0];
		
		if("1".equals(index)) { LauncherHttp.start(); }
		else if("2".equals(index)) { LauncherHttps.start(); }
		else if("3".equals(index)) { LauncherHttps.start(); }
		else if("4".equals(index)) { LauncherHttpMutualSsl.start(); }
		else if("5".equals(index)) { LauncherHttpMutualSsl.start(); }
		else if("6".equals(index)) { LauncherHttpMutualSsl.start(); }
		else if("7".equals(index)) { LauncherHttpMutualSsl.start(); }
		else if("8".equals(index)) { LauncherHttpMultipleHosts.start(); }
		else { System.out.println("Wrong index!");	}
		
	}

}
