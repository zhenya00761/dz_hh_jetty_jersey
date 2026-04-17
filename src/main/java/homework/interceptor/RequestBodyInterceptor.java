package homework.interceptor;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Provider
public class RequestBodyInterceptor implements ReaderInterceptor {

  @Override
  public Object aroundReadFrom(ReaderInterceptorContext context)
      throws IOException, WebApplicationException {

    InputStream originalStream = context.getInputStream();
    byte[] bodyBytes = originalStream.readAllBytes();
    String bodyString = new String(bodyBytes, StandardCharsets.UTF_8);

    System.out.println("Request Logging Interceptor");
    System.out.println(bodyString);

    context.setInputStream(new ByteArrayInputStream(bodyBytes));
    return context.proceed();
  }
}