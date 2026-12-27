package org.Main.WebServer.Http;

import org.Main.WebServer.config.HttpConfigurationException;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Set;

public class HttpRequest extends HttpMessage{
    private HttpMethod method;
    private String requestTarget;
    private String originalHttpVersion; // literal from the request

    private HashMap<String,String> headers = new HashMap<>();

    private HttpVersion bestCompatibleHttpVersion;

    HttpRequest(){}

    public HttpMethod getMethod(){
        return method;
    }

    public String getOriginalHttpVersion(){
        return originalHttpVersion;
    }


    void setMethod(String methodName) throws HttpParsingException {
        for(HttpMethod method : HttpMethod.values()){
            if(methodName.equals(method.name())){
                this.method = HttpMethod.valueOf(methodName);
                return;
            }

                throw new HttpParsingException(
                        HttpStatusCodes.SERVER_ERROR_501_NOT_IMPLEMENTED
                );

      }
    }

    public void setHttpVersion(String originalHttpVersion) throws BadHttpVersionException , HttpParsingException{
        this.originalHttpVersion = originalHttpVersion;
        this.bestCompatibleHttpVersion = HttpVersion.getCompatibleHttpVersion(originalHttpVersion);

        if(this.bestCompatibleHttpVersion == null){
            throw new HttpParsingException(HttpStatusCodes.SERVER_ERROR_505_HTTP_VERSION_NOT_SUPPORTED);
        }
    }

    public HttpVersion getBestCompatibleHttpVersion() {
        return bestCompatibleHttpVersion;
    }

    void addHeader(String headerName,String headerField){
        headers.put(headerName.toLowerCase(),headerField);
    }


    public Set<String> getHeaderNames() {
        return headers.keySet();
    }

    public String getHeader(String headerName){
        return headers.get(headerName).toLowerCase();
    }
}
