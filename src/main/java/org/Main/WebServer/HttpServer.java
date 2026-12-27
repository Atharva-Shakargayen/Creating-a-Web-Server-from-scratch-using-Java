package org.Main.WebServer;

import org.Main.WebServer.Core.ServerListenerThread;
import org.Main.WebServer.config.Configuration;
import org.Main.WebServer.config.ConfigurationManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class HttpServer {

    private final static Logger logger = LoggerFactory.getLogger(HttpServer.class);

    public static void main(String[] args) {
        System.out.println("Server starting.........");
        logger.info("SERVER STARTING..............");

        logger.info("SERVER STARTING..............");
        ConfigurationManager.getInstance().loadConfigurationFile("src/main/java/org/Main/WebServer/http.json");
        Configuration conf = ConfigurationManager.getInstance().getCurrentConfiguration();
        logger.info("Using the port: " + conf.getPort());
        logger.info("Using the webroot: " + conf.getWebroot());

        logger.info("SERVER STARTING..............");
        logger.info("SERVER STARTING..............");
        try {
            ServerListenerThread serverListenerThread = new ServerListenerThread(conf.getPort(), conf.getWebroot());
            serverListenerThread.start();
        }catch(IOException e){
            e.printStackTrace();
            // TODO handle later

        }

    }
}
