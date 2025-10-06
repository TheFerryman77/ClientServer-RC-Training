package server.config;

public class SystemProperties {

	public static void setSystemProperties () {
		
		System.setProperty("javax.net.ssl.keyStore", "./keystore/mutual_ssl/server.jks");
		System.setProperty("javax.net.ssl.keyStorePassword", "changeit");
		System.setProperty("javax.net.ssl.keyStoreType", "JKS");
		
		System.setProperty("javax.net.ssl.trustStore", "./keystore/mutual_ssl/server.jks");
		System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
		System.setProperty("javax.net.ssl.trustStoreType", "JKS");
		
		System.setProperty("jdk.net.hosts.file", "./etc/hosts");
		
		System.setProperty("app.property.file", "./properties/server.properties");
	
	}
}
