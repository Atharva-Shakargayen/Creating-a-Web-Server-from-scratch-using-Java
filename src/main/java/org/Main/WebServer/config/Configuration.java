package org.Main.WebServer.config;

/*
    here we map our http json (env) variables
 */

public class Configuration {

    private int port;
    private String webroot;

    public String getWebroot() {
        return webroot;
    }

    public void setWebroot(String webroot) {
        this.webroot = webroot;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

}
