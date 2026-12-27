package org.Main.WebServer.Http;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class HttpHeadersParserTest {

    private HttpParser httpParser;
    private Method parseHeadersMethod;

    @BeforeAll
    public void beforeClass() throws NoSuchMethodException {
        httpParser = new HttpParser();
        Class<HttpParser> cls = HttpParser.class;
        parseHeadersMethod = cls.getDeclaredMethod("parseHeaders", InputStream.class,HttpRequest.class);
        parseHeadersMethod.setAccessible(true);
    }

    @Test
    public void testSimpleSingleHeaderMessageMethod() throws InvocationTargetException, IllegalAccessException {
        HttpRequest httpRequest = new HttpRequest();

        parseHeadersMethod.invoke(
                httpParser,
                generateSimpleSingleHeaderMessage(),
                httpRequest
        );

        assertEquals(1,httpRequest.getHeaderNames().size());
        assertEquals("localhost:8080",httpRequest.getHeader("host"));
    }

    @Test
    public void testMultipleHeadersMessageMethod() throws InvocationTargetException, IllegalAccessException {
        HttpRequest httpRequest = new HttpRequest();

        parseHeadersMethod.invoke(
                httpParser,
                generateMultipleHeadersMessage(),
                httpRequest
        );

        assertEquals(10,httpRequest.getHeaderNames().size());
        assertEquals("localhost:8080",httpRequest.getHeader("host"));
    }

    @Test
    public void testSpaceBeforeColonErrorMethod() throws InvocationTargetException, IllegalAccessException {
        HttpRequest httpRequest = new HttpRequest();

        try {
            parseHeadersMethod.invoke(
                    httpParser,
                    generateSpaceBeforeColonErrorHeaderMessage(),
                    httpRequest
            );
        } catch (IllegalAccessException | InvocationTargetException e) {
            if(e.getCause() instanceof HttpParsingException){
                assertEquals(HttpStatusCodes.CLIENT_ERROR_400_BAD_REQUEST,((HttpParsingException) e.getCause()).getErrorCode());
            }
        }


    }

    private InputStream generateSimpleSingleHeaderMessage() {
        String rawData = "Host: localhost:8080\r\n\r\n";
//                "Connection: keep-alive\r\n" +
//                "Upgrade-Insecure-Requests: 1\r\n" +
//                "User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.97 Safari/537.36\r\n" +
//                "Sec-Fetch-User: ?1\r\n" +
//                "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.9\r\n" +
//                "Sec-Fetch-Site: none\r\n" +
//                "Sec-Fetch-Mode: navigate\r\n" +
//                "Accept-Encoding: gzip, deflate, br\r\n" +
//                "Accept-Language: en-US,en;q=0.9,es;q=0.8,pt;q=0.7,de-DE;q=0.6,de;q=0.5,la;q=0.4\r\n" +
//                "\r\n";

        InputStream inputStream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );

        InputStreamReader reader = new InputStreamReader(inputStream,StandardCharsets.US_ASCII);
        return inputStream;
    }

    private InputStream generateMultipleHeadersMessage() {
        String rawData = """
                Host: localhost:8080\r
                Connection: keep-alive\r
                Upgrade-Insecure-Requests: 1\r
                User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.97 Safari/537.36\r
                Sec-Fetch-User: ?1\r
                Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.9\r
                Sec-Fetch-Site: none\r
                Sec-Fetch-Mode: navigate\r
                Accept-Encoding: gzip, deflate, br\r
                Accept-Language: en-US,en;q=0.9,es;q=0.8,pt;q=0.7,de-DE;q=0.6,de;q=0.5,la;q=0.4\r
                \r
                """;

        InputStream inputStream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );

        InputStreamReader reader = new InputStreamReader(inputStream,StandardCharsets.US_ASCII);
        return inputStream;
    }

    private InputStream generateSpaceBeforeColonErrorHeaderMessage() {
        String rawData = "Host : localhost:8080\r\n\r\n";


        InputStream inputStream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );

        InputStreamReader reader = new InputStreamReader(inputStream,StandardCharsets.US_ASCII);
        return inputStream;
    }






}
