package common.ssl;

import java.security.cert.X509Certificate;

import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;



/**
 * Instaed of trusting all certficates in the trust store, this class only trusts the pinned certificate fingerprint 
  */
public class SslPinningTrustManager implements X509TrustManager {
    
	private final String pinnedKey; 	// Base64-encoded SHA-256 public key
	private X509TrustManager origTrustManager;
	
	
    public SslPinningTrustManager(TrustManagerFactory tmf, String pinnedKey) throws Exception {
        
    	this.pinnedKey = pinnedKey;
        
    	for (TrustManager tm : tmf.getTrustManagers()) {
            if (tm instanceof X509TrustManager) {
                this.origTrustManager = (X509TrustManager) tm;
                break;
            }
        }
    }

    
    @Override
    public void checkServerTrusted(X509Certificate[] chain, String authType) {
    
    	if (chain == null || chain.length == 0) {
            throw new SecurityException("Certificate chain is invalid");
        }

        X509Certificate certificate = chain[0];
        
        try {
        
        	String publicKeyHashBase64 = CertificateUtil.calcBase64Hash(certificate);
        	
            if (!pinnedKey.equals(publicKeyHashBase64)) {
                throw new SecurityException("Public key pinning failed: key mismatch");
            }
        
        } catch (Exception e) {
            throw new SecurityException("Failed to verify public key", e);
        }
    }

    @Override
    public void checkClientTrusted(X509Certificate[] chain, String authType) {
        // Not needed for server pinning
    }

    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return this.origTrustManager.getAcceptedIssuers();
    }

}