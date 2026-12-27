package org.Main.WebServer.Core.io;


import com.sun.jdi.event.MethodExitEvent;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class WebRootHandlerTest {

    WebRootHandler webRootHandler;

    private Method checkIfEndsWithSlash;

    private Method checkIfProvidedPathExists;

    @BeforeAll
    public void beforeClass() throws WebRootNotFoundException, NoSuchMethodException {
        webRootHandler = new WebRootHandler("WebRoot");
        Class<WebRootHandler> cls = WebRootHandler.class;
        checkIfEndsWithSlash = cls.getDeclaredMethod("CheckIfEndsWithSlash", String.class);
        checkIfEndsWithSlash.setAccessible(true);
        checkIfProvidedPathExists = cls.getDeclaredMethod("checkIfProvidedRelativePathExists", String.class);
        checkIfProvidedPathExists.setAccessible(true);
    }

    @Test
    void constructorGoodPath(){
        try {
            WebRootHandler webRootHandler = new WebRootHandler("C:\\Users\\asus\\IdeaProjects\\WeMakeWebServerFromScratch\\WebRoot");
        } catch (WebRootNotFoundException e) {
            fail();
        }
    }

    @Test
    void constructorBadPath(){
        try {
            WebRootHandler webRootHandler = new WebRootHandler("C:\\Users\\asus\\IdeaProjects\\WeMakeWebServerFromScratch\\WebRoot2");
            fail();
        } catch (WebRootNotFoundException e) {

        }
    }

    @Test
    void constructorGoodPath2(){
        try {
            WebRootHandler webRootHandler = new WebRootHandler("WebRoot");
        } catch (WebRootNotFoundException e) {
            fail();
        }
    }

    @Test
    void constructorBadPath2(){
        try {
            WebRootHandler webRootHandler = new WebRootHandler("WebRoot2");
            fail();
        } catch (WebRootNotFoundException e) {

        }
    }

    @Test
    void checkIfEndsWithSlashFalse(){
        try {
            boolean flag = (boolean) checkIfEndsWithSlash.invoke(webRootHandler,"index.html");
            assertFalse(flag);
        } catch (IllegalAccessException | InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void checkIfEndsWithSlashFalse2(){
        try {
            boolean flag = (boolean) checkIfEndsWithSlash.invoke(webRootHandler,"/index.html");
            assertFalse(flag);
        } catch (IllegalAccessException | InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void checkIfEndsWithSlashFalse3(){
        try {
            boolean flag = (boolean) checkIfEndsWithSlash.invoke(webRootHandler,"/private/index.html");
            assertFalse(flag);
        } catch (IllegalAccessException | InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void checkIfEndsWithSlashTrue(){
        try {
            boolean flag = (boolean) checkIfEndsWithSlash.invoke(webRootHandler,"/");
            assertTrue(flag);
        } catch (IllegalAccessException | InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void checkIfEndsWithSlashTrue2(){
        try {
            boolean flag = (boolean) checkIfEndsWithSlash.invoke(webRootHandler,"/private/");
            assertTrue(flag);
        } catch (IllegalAccessException | InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void testWebRootFilePathExists(){
        try {
            boolean result = (boolean) checkIfProvidedPathExists.invoke(webRootHandler,"/index.html");
            assertTrue(result);
        } catch (IllegalAccessException e) {
            fail();
        } catch (InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void testWebRootFilePathExistsGoodRelative(){
        try {
            boolean result = (boolean) checkIfProvidedPathExists.invoke(webRootHandler,"/./././index.html");
            assertTrue(result);
        } catch (IllegalAccessException e) {
            fail();
        } catch (InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void testWebRootFilePathDoesNotExist(){
        try {
            boolean result = (boolean) checkIfProvidedPathExists.invoke(webRootHandler,"indexNotExist.html");
            assertFalse(result);
        } catch (IllegalAccessException e) {
            fail();
        } catch (InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void testWebRootFilePathInvalid(){
        try {
            boolean result = (boolean) checkIfProvidedPathExists.invoke(webRootHandler,"/../LICENSE");
            assertFalse(result);
        } catch (IllegalAccessException e) {
            fail();
        } catch (InvocationTargetException e) {
            fail();
        }
    }

    @Test
    void testGetFileMimeTypeText(){
        try{
            String mimeType = webRootHandler.getFileMimeType("/");
            assertEquals("text/html",mimeType);
        }catch (FileNotFoundException e){
            fail(e);
        }
    }

    @Test
    void testGetFileMimeTypePng(){
        try{
            String mimeType = webRootHandler.getFileMimeType("/botLogo.png");
            assertEquals("image/png",mimeType);
        }catch (FileNotFoundException e){
            fail(e);
        }
    }

    @Test
    void testGetFileMimeTypeDefault(){
        try{
            String mimeType = webRootHandler.getFileMimeType("/Icon.ico");
            assertEquals("application/octet-stream",mimeType);
        }catch (FileNotFoundException e){
            fail(e);
        }
    }

    @Test
    void testGetFileByteArrayData(){
        try {
            assertTrue(webRootHandler.getFileByteArrayData("/").length > 0);
        } catch (FileNotFoundException | ReadFileException e) {
            fail();
        }
    }

    @Test
    void testGetFileByteArrayDataFileNotThere(){
        try {
            webRootHandler.getFileByteArrayData("/test.html");
            fail();
        } catch (FileNotFoundException e) {
            // pass
        } catch (ReadFileException e) {
            fail();
        }
    }









}
