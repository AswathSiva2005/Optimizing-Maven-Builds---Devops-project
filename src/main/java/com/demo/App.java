package com.demo;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {
    public static void main(String[] args) {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            server.createContext("/", new SuccessPageHandler());
            server.setExecutor(null);
            server.start();
            System.out.println("Frontend is running at http://localhost:8080");
        } catch (IOException e) {
            throw new RuntimeException("Could not start server", e);
        }
    }

    public static int add(int left, int right) {
        return left + right;
    }

    private static class SuccessPageHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = """
                    <!DOCTYPE html>
                    <html lang=\"en\">
                    <head>
                        <meta charset=\"UTF-8\" />
                        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />
                        <title>Success</title>
                        <style>
                            :root {
                                --bg: #f4f9ff;
                                --card: #ffffff;
                                --text: #12324a;
                                --ok: #1f9d55;
                            }
                            * { box-sizing: border-box; }
                            body {
                                margin: 0;
                                min-height: 100vh;
                                display: grid;
                                place-items: center;
                                background: radial-gradient(circle at top right, #d9ecff, var(--bg));
                                color: var(--text);
                                font-family: \"Segoe UI\", Tahoma, sans-serif;
                            }
                            .card {
                                background: var(--card);
                                padding: 2rem 2.5rem;
                                border-radius: 14px;
                                box-shadow: 0 12px 35px rgba(17, 64, 97, 0.15);
                                text-align: center;
                                max-width: 420px;
                                width: calc(100% - 2rem);
                            }
                            .status {
                                font-size: 2.2rem;
                                margin: 0 0 0.5rem;
                            }
                            h1 {
                                margin: 0;
                                color: var(--ok);
                                font-size: 1.8rem;
                            }
                            p {
                                margin: 0.75rem 0 0;
                                font-size: 1rem;
                            }
                        </style>
                    </head>
                    <body>
                        <main class=\"card\">
                            <div class=\"status\">✅</div>
                            <h1>ASWATH SIVA K M (23ITR010)</h1>
                            <h2>Successfully Implemented</h2>
                            <p>All unwanted dependencies are deleted</p>
                        </main>
                    </body>
                    </html>
                    """;

            byte[] response = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        }
    }
}
