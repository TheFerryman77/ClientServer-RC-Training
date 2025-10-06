package common.ssl;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;

public class CertificateUtil {

	
	public static String calcFingerprint(Certificate cert) throws NoSuchAlgorithmException, CertificateEncodingException {
		
		// Berechne den SHA-256 Fingerprint eines Zertifikats
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] der = cert.getEncoded();
        byte[] digest = md.digest(der);

        StringBuilder fingerprint = new StringBuilder();
        for (byte b : digest) {
            fingerprint.append(String.format("%02X:", b));
        }
        
        fingerprint.setLength(fingerprint.length() - 1);

        return fingerprint.toString();
	}

	
	public static String calcBase64Hash(Certificate cert) throws NoSuchAlgorithmException, CertificateEncodingException {
		
		MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
		byte[] publicKeyHash = sha256.digest(cert.getPublicKey().getEncoded());
		String publicKeyHashBase64 = Base64.getEncoder().encodeToString(publicKeyHash).trim();
		return publicKeyHashBase64;
	}

	
	public static X509Certificate readCertFromFile(File f) throws Exception {
		
		FileInputStream fis = new FileInputStream(f.getAbsolutePath());
		CertificateFactory cf = CertificateFactory.getInstance("X.509");
		X509Certificate cert = (X509Certificate) cf.generateCertificate(fis);
		fis.close();
		return cert;
	}

}
