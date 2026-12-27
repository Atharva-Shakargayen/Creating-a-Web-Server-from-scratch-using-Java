package org.Main.WebServer.Core.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLConnection;

public class WebRootHandler {
    private File webRoot;
    public WebRootHandler(String webRootHandlerPath) throws WebRootNotFoundException{
        webRoot = new File(webRootHandlerPath);
        if(!webRoot.exists() || !webRoot.isDirectory()){
             throw new WebRootNotFoundException("Webroot provided does not exist or is not a folder");
        }
    }

    private boolean CheckIfEndsWithSlash(String relativePath){
        return relativePath.endsWith("/");
    }

    /*
     * This method checks to see if the relative path provided exists inside webRoot
     * @param relativePath
     * @return true if the path exists inside webRoot, else false
     */

    private boolean checkIfProvidedRelativePathExists(String relativePath){
        File file = new File(webRoot,relativePath);

        if(!file.exists()){
            return false;
        }
        try {
            if(file.getCanonicalPath().startsWith(webRoot.getCanonicalPath())){
                return true;
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    public String getFileMimeType(String relativePath) throws FileNotFoundException{
        if(CheckIfEndsWithSlash(relativePath)){
            relativePath += "index.html";       // by default serve the index.html, if exists
        }
        if(!checkIfProvidedRelativePathExists(relativePath)){
            throw new FileNotFoundException("File not found "+ relativePath);
        }

        File file = new File(webRoot,relativePath);

        String mimeType = URLConnection.getFileNameMap().getContentTypeFor(file.getName());

        if(mimeType == null){
            return "application/octet-stream";
        }
        return mimeType;
    }

    /*
    Returns a byte array of the content of the file
    TODO - For large files a new strategy might be necessary
    @param relativePath the path to the file inside webRoot folder
    @return a byte array of the data
    @throws FileNotFoundException if file cannot be found
    @throws ReadFileException if there is problem reading the file
     */

    public byte[] getFileByteArrayData(String relativePath) throws FileNotFoundException,ReadFileException{
        if(CheckIfEndsWithSlash(relativePath)){
            relativePath += "index.html";       // by default serve the index.html, if exists
        }
        if(!checkIfProvidedRelativePathExists(relativePath)){
            throw new FileNotFoundException("File not found "+ relativePath);
        }

        File file = new File(webRoot,relativePath);
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bytes = new byte[(int) file.length()];

        try {
            fileInputStream.read(bytes);
            fileInputStream.close();
        } catch (IOException e) {
            throw new ReadFileException(e);
        }

        return bytes;

    }


}
