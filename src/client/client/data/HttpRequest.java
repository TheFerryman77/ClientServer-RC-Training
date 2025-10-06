package client.data;

import java.text.SimpleDateFormat;
import java.util.Date;

import client.config.FileProperties;

public class HttpRequest {

	
	private static final SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss z");
	
	
	public static String createRequest() {
		return createRequest(FileProperties.getInctance().getProperty("server.host"));
	}
	
	
	public static String createRequest(String host) {
		
		String data = "abcdefghijklmnopqrstuvw0123456789";
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("GET / HTTP/1.1" +"\r\n");
		sb.append("Host: "+ host +"\r\n");
		sb.append("Content-Type: text/plain" +"\r\n");
		sb.append("Content-Length: "+ data.length() +"\r\n");
		sb.append("Date: "+ sdf.format(new Date()) +"\r\n");
		sb.append("\r\n");
		sb.append(data);
		
		return sb.toString();
	}
	
}
