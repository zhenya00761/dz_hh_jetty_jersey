package homework;

import homework.resource.CurrencyResource;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;

public class Main {
  public static void main(String[] args) throws Exception {
    Server server = new Server(8080);

    ResourceConfig config = new ResourceConfig();
    config.register(CurrencyResource.class);

    ServletContainer servlet = new ServletContainer(config);
    ServletHolder servletHolder = new ServletHolder(servlet);

    ServletContextHandler context = new ServletContextHandler();
    context.addServlet(servletHolder, "/*");

    server.setHandler(context);

    try {
      server.start();
      System.out.println("Server started on http://localhost:8080/");
      server.join();
    } finally {
      server.destroy();
    }
  }
}