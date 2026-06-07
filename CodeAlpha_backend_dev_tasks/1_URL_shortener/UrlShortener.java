import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class UrlShortener {

    static Map<String, String> urlDB = new HashMap<>();

    public static void main(String[] args) throws Exception {
       HttpServer server = HttpServer.create(new InetSocketAddress(9090), 0);


        // Shorten URL
        server.createContext("/shorten", new ShortenHandler());

        // Redirect
        server.createContext("/", new RedirectHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server started at http://localhost:8080");
    }

    static class ShortenHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            String longUrl = query.split("=")[1];

            String code = UUID.randomUUID().toString().substring(0, 6);
            urlDB.put(code, longUrl);

            String response = "Short URL: http://localhost:8080/" + code;
            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    static class RedirectHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();

            if (path.equals("/")) return;

            String code = path.substring(1);
            String longUrl = urlDB.get(code);

            if (longUrl != null) {
                exchange.getResponseHeaders().add("Location", longUrl);
                exchange.sendResponseHeaders(302, -1);
            }
        }
    }
}
