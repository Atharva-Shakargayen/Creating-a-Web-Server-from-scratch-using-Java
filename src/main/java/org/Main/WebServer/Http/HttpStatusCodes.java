package org.Main.WebServer.Http;

public enum HttpStatusCodes {
    /* ******* CLIENT ERRORS ******** */
     CLIENT_ERROR_400_BAD_REQUEST(400,"Bad Request"),
     CLIENT_ERROR_401_METHOD_NOT_ALLOWED(401,"Method not allowed"),
     CLIENT_ERROR_414_BAD_REQUEST(414,"URI too long"),

    /* ******* SERVER ERRORS ******** */
    SERVER_ERROR_500_INTERNAL_SERVER_ERROR(400,"Internal server error"),
    SERVER_ERROR_501_NOT_IMPLEMENTED(501,"Not Implemented"),
    SERVER_ERROR_505_HTTP_VERSION_NOT_SUPPORTED(505,"Http Version not supported" );



    public final int STATUS_CODE;
    public final String message;

    HttpStatusCodes(int STATUS_CODE, String message){
        this.STATUS_CODE = STATUS_CODE;
        this.message = message;
    }
}
