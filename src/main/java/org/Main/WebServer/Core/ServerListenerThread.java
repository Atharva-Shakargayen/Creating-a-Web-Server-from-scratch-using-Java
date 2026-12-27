package org.Main.WebServer.Core;

import org.Main.WebServer.config.HttpConfigurationException;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerListenerThread extends Thread{

    private int port;
    private String webroot;
    private ServerSocket serverSocket;

    private final static Logger logger = LoggerFactory.getLogger(ServerListenerThread.class);

    public ServerListenerThread(int port,String webroot) throws IOException {
        this.port = port;
        this.webroot = webroot;
        this.serverSocket = new ServerSocket(this.port);
    }

    @Override
    public void run() {
        try {
            while(serverSocket.isBound() && !serverSocket.isClosed()) {//            this.serverSocket = new ServerSocket(this.port);
                Socket socket = serverSocket.accept();
                logger.info(" *** Connection Accepted" + socket.getInetAddress() + " ***");

                HttpConnectionWorkerThread httpConnectionWorkerThread = new HttpConnectionWorkerThread(socket);
                httpConnectionWorkerThread.start();

            }
                // TODO cant keep closing server socket as we need to
        }catch(IOException e){
            throw new HttpConfigurationException("Error connecting..");
        }
        finally {
            try {
                if(serverSocket != null)
                serverSocket.close();
            }catch(IOException e){

            }
        }
    }
}
