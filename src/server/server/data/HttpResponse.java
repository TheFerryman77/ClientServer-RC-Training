package server.data;

import java.text.SimpleDateFormat;
import java.util.Date;

public class HttpResponse {

	
	private static final SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss z");
	
	
	public static String createResponse() {
		
		String data = "abcdefghijklmnopqrstuvw0123456789";
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("HTTP/1.1 200 OK" +"\r\n");
		sb.append("Content-Type: text/plain" +"\r\n");
		sb.append("Content-Length: "+ data.length() +"\r\n");
		sb.append("Date: "+ sdf.format(new Date()) +"\r\n");
		sb.append("\r\n");
		sb.append(data);
		
		return sb.toString();
	}
	
	
}
