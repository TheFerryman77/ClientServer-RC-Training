package client.main;

import client.launch.*;

public class MainClient2 {

	public static void main(String[] args) {
		
		System.setProperty("app.http.proxyHost", "127.0.0.1");
		System.setProperty("app.http.proxyPort", "8080"); 
		System.setProperty("app.https.proxyHost", "127.0.0.1"); 
		System.setProperty("app.https.proxyPort", "8080");

		
		LauchnerExcercise_02.start(); 
	}

}
