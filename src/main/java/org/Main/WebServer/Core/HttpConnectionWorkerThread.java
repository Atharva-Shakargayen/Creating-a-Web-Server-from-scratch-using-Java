package org.Main.WebServer.Core;

import org.Main.WebServer.config.HttpConfigurationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class HttpConnectionWorkerThread extends Thread {
    Socket socket;
    private final static Logger logger = LoggerFactory.getLogger(HttpConnectionWorkerThread.class);
    public HttpConnectionWorkerThread(Socket socket){
        this.socket = socket;
    }
    @Override
    public void run() {
        InputStream inputStream = null;
        OutputStream outputStream = null;

        try{
            inputStream = socket.getInputStream();
            outputStream = socket.getOutputStream();

//            int _byte;
//
//            while((_byte = inputStream.read()) >= 0){
//                System.out.print((char) _byte);
//            }

            //GET / HTTP/1.1
            //Host: localhost:8080
            //Connection: keep-alive
            //sec-ch-ua: "Not:A-Brand";v="8", "Chromium";v="156", "Google Chrome";v="156"
            //sec-ch-ua-mobile: ?0
            //sec-ch-ua-platform: "Windows"
            //Upgrade-Insecure-Requests: 1
            //User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/156.0.0.0 Safari/537.36
            //Sec-Purpose: prefetch;prerender
            //Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/jxl,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7
            //Sec-Fetch-Site: none
            //Sec-Fetch-Mode: navigate
            //Sec-Fetch-User: ?1
            //Sec-Fetch-Dest: document
            //Accept-Encoding: gzip, deflate, br, zstd
            //Accept-Language: en-IN,en-GB;q=0.9,en-US;q=0.8,en;q=0.7

            // TODO we would read

            String html = "<html><head><title>Simple Java HTTP Server</title></head><body><h1>This page was served using simple Java HTTP Server</h1></body></html>";

            final String CRLF = "\n\r"; // 13 , 10

            String response = "HTTP/1.1 200 OK" + CRLF + "Content-Length: " + html.getBytes().length + CRLF + CRLF + html + CRLF + CRLF; // Status of response : HTTP VERSION RESPONSE_CODE RESPONSE MESSAGE
            // TODO we will write

            outputStream.write(response.getBytes());

            logger.info("Connection processing finished.");
        }catch(IOException e){
            e.printStackTrace();
            logger.info("Problem with communication",e);
            // TODO will handle later
        }
        finally{
            if(inputStream != null){
                try{
                    inputStream.close();
                }catch(IOException e){
                    logger.info("Problem with communication",e);
                }
            }
            if(outputStream != null){
                try{
                    outputStream.close();
                }catch(IOException e){
                    logger.info("Problem with communication",e);
                }
            }
            if(socket != null){
                try{
                    socket.close();
                }catch(IOException e){
                    logger.info("Problem with communication",e);
                }
            }
        }

    }
}
