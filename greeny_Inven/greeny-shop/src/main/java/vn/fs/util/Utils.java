package vn.fs.util;

import javax.servlet.http.HttpServletRequest;

/**
 * Utility class for common operations.
 * 
 * Provides methods to help with common tasks such as constructing base URLs.
 * 
 * Author: DongTHD
 */
public class Utils {

    /**
     * Constructs and returns the base URL of the given HTTP servlet request.
     * 
     * @param request The HttpServletRequest object from which to extract the base URL.
     * @return The base URL as a String.
     */
    public static String getBaseURL(HttpServletRequest request) {
        String scheme = request.getScheme();                 // http or https
        String serverName = request.getServerName();         // hostname.com
        int serverPort = request.getServerPort();            // 80, 443, etc.
        String contextPath = request.getContextPath();       // /mywebapp
        
        // Construct the URL
        StringBuffer url = new StringBuffer();
        url.append(scheme).append("://").append(serverName);
        
        // Only append the port if it is not the default port
        if ((serverPort != 80) && (serverPort != 443)) {
            url.append(":").append(serverPort);
        }
        
        // Append the context path
        url.append(contextPath);
        
        // Ensure URL ends with a slash if it doesn't already
        if (!url.toString().endsWith("/")) {
            url.append("/");
        }
        
        return url.toString();
    }
}
