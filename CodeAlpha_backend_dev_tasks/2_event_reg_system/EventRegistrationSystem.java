import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;

public class EventRegistrationSystem {

    static List<String> events = new ArrayList<>();
    static List<String> registrations = new ArrayList<>();

    public static void main(String[] args) throws Exception {

        // Sample events
        events.add("1 - Java Workshop");
        events.add("2 - Web Development Seminar");
        events.add("3 - AI Basics Session");

        HttpServer server = HttpServer.create(new InetSocketAddress(9091), 0);

        server.createContext("/events", new EventsHandler());
        server.createContext("/register", new RegisterHandler());
        server.createContext("/registrations", new ViewRegistrationsHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Event Registration Server started at http://localhost:9091");
    }

    // View Events
    static class EventsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Available Events:\n";
            for (String e : events) {
                response += e + "\n";
            }
            sendResponse(exchange, response);
        }
    }

    // Register User
    static class RegisterHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery(); // name=Ajay&event=1
            registrations.add(query);
            sendResponse(exchange, "Registration Successful!");
        }
    }

    // View Registrations
    static class ViewRegistrationsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Registrations:\n";
            for (String r : registrations) {
                response += r + "\n";
            }
            sendResponse(exchange, response);
        }
    }

    static void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
