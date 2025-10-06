package client.config;

public class SystemProperties {

	
	public static void setSystemProperties () {
		
		System.setProperty("jdk.net.hosts.file", "./etc/hosts");
		
		System.setProperty("app.property.file", "./properties/client.properties");
		
	}
	
	
	public static void setSystemPropertiesMutualSsl () {
		
		System.setProperty("javax.net.ssl.keyStore", "./keystore/mutual_ssl/client.jks");
		System.setProperty("javax.net.ssl.keyStorePassword", "changeit");
		System.setProperty("javax.net.ssl.keyStoreType", "JKS");
		
		System.setProperty("javax.net.ssl.trustStore", "./keystore/mutual_ssl/client.jks");
		System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
		System.setProperty("javax.net.ssl.trustStoreType", "JKS");
		
		setSystemProperties();
	}
	
	
	public static void setSystemPropertiesSsl () {
	
		System.setProperty("javax.net.ssl.keyStore", "./keystore/ssl/client.jks");
		System.setProperty("javax.net.ssl.keyStorePassword", "changeit");
		System.setProperty("javax.net.ssl.keyStoreType", "JKS");
		
		System.setProperty("javax.net.ssl.trustStore", "./keystore/ssl/client.jks");
		System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
		System.setProperty("javax.net.ssl.trustStoreType", "JKS");
	
		System.setProperty("javax.net.ssl.keyStore", "./keystore/ssl/client.jks");
		System.setProperty("javax.net.ssl.trustStore", "./keystore/ssl/client.jks");
		
		setSystemProperties();
	}
	
	
}
