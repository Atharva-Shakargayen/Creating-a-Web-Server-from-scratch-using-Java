package org.Main.WebServer.Http;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HttpParser {
    private final static Logger logger = LoggerFactory.getLogger(HttpParser.class);
    // not making static : design decision
    public HttpRequest parseHttpRequest(InputStream inputStream) throws HttpParsingException{
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.US_ASCII);

        HttpRequest httpRequest = new HttpRequest();

        try{
            parseRequestLine(inputStream, httpRequest);
        }catch(IOException e){
            e.printStackTrace();
        }
        try {
            parseHeaders(inputStream,httpRequest);
        }catch(IOException e) {
            e.printStackTrace();
        }
        parseBody(inputStream,httpRequest);

        return httpRequest;
    }

    private static final int SP = 0x20;     // 32
    private static final int CR = 0x0D;     // 13
    private static final int LF = 0x0A;     // 10


    private void parseRequestLine(InputStream reader, HttpRequest httpRequest) throws IOException, HttpParsingException      {
        StringBuilder processingDataBuffer = new StringBuilder();

        boolean methodParsed = false;
        boolean requestTargetParsed = false;

        int _byte;
        while ((_byte = reader.read()) >= 0) {
            if (_byte == CR) {
                _byte = reader.read();
                if (_byte == LF) {
                    logger.debug("Request line to process: {}" , processingDataBuffer.toString());
                    if(!methodParsed || !requestTargetParsed){
                        throw new HttpParsingException(HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST);
                    }
                    try {
                        httpRequest.setHttpVersion(processingDataBuffer.toString());
                    } catch (BadHttpVersionException e) {
                        throw new HttpParsingException(HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST);
                    }
                    return;
                }
                else{
                    throw new HttpParsingException(HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST);
                }
            }


            if (_byte == SP) {
                // TODO process previous data
                if(!methodParsed) {
                    logger.debug("Request line METHOD to process: {}", processingDataBuffer.toString());
                    httpRequest.setMethod(processingDataBuffer.toString());
                    methodParsed = true;
                }
                else if(!requestTargetParsed){
                    logger.debug("Request line REQ TARGET to process: {}", processingDataBuffer.toString());
                    httpRequest.setRequestTarget(processingDataBuffer.toString());
                    requestTargetParsed = true;
                }
                else{
                    throw new HttpParsingException(HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST);
                }
                processingDataBuffer.delete(0,processingDataBuffer.length());

            } else {
                processingDataBuffer.append((char) _byte);
                if(!methodParsed){
                    if(processingDataBuffer.length() > HttpMethod.MAX_LENGTH){
                        throw new HttpParsingException(HttpStatusCodes.SERVER_ERROR_501_NOT_IMPLEMENTED);
                    }
                }
            }
        }
    }

    private void parseHeaders(InputStream reader, HttpRequest httpRequest)
            throws IOException, HttpParsingException {

        StringBuilder processingDataBuffer = new StringBuilder();

        int _byte;

        while ((_byte = reader.read()) >= 0) {

            if (_byte == CR) {

                _byte = reader.read();

                if (_byte == LF) {

                    // Empty buffer means end of headers
                    if (processingDataBuffer.isEmpty()) {
                        return;
                    }

                    processSingleHeaderField(
                            processingDataBuffer,
                            httpRequest
                    );

                    processingDataBuffer.setLength(0);

                } else {
                    throw new HttpParsingException(
                            HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST
                    );
                }

            } else {
                processingDataBuffer.append((char) _byte);
            }
        }
    }

    private void processSingleHeaderField(StringBuilder processingDataBuffer,HttpRequest httpRequest) throws HttpParsingException {
        String rawHeaderField = processingDataBuffer.toString();
        Pattern pattern = Pattern.compile(
                "^(?<fieldName>[!#$%&'*+\\-./^_`|~0-9A-Za-z]+):\\s*(?<fieldValue>.*?)\\s*$"
        );
        Matcher matcher = pattern.matcher(rawHeaderField);

        if(matcher.matches()){
            // we found proper header
            String fieldName = matcher.group("fieldName");
            String fieldValue = matcher.group("fieldValue");
            httpRequest.addHeader(fieldName,fieldValue);

        }
        else{
            throw new HttpParsingException(HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST);
        }
    }

    private void parseBody(InputStream reader, HttpRequest httpRequest) {
    }




}

