package common.util;

public class DataUtil {

	
	// ==========================================================================================

	public static boolean isBinary(byte[] data) {
	    
		boolean isBinary = false;
    
	    for (byte b : data) {
            isBinary = DataUtil.isBinary(b);
            if(isBinary) { 
            	break;
            }
        }

        return isBinary;
	} 
	

	// ------------------------------------------------------------------------------------------
	
	public static boolean isBinary(byte b) {
	      return (b < 32 || b > 126); 
    } 

	
	// ==========================================================================================
	
}
