package org.example;// SimpleWebServer.java

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SimpleWebServer {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", new HelloHandler());
        server.createContext("/hello", new HelloHandler());
        server.createContext("/users", new UserHandler()); // 新增用户接口
        server.setExecutor(null);
        server.start();
        System.out.println("Web 服务器已启动，访问 http://localhost:8080/ 或 http://localhost:8080/users");
    }

    // ================== HelloHandler ==================
    static class HelloHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            String response = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Java Web Server</title>
                    <style>
                        body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; }
                        h1 { color: #333; }
                    </style>
                </head>
                <body>
                    <h1>Hello from Java Web Server!</h1>
                    <p>当前时间: %s</p>
                    <p>请求路径: %s</p>
                </body>
                </html>
                """.formatted(java.time.LocalDateTime.now(), exchange.getRequestURI().getPath());

            exchange.sendResponseHeaders(200, response.getBytes().length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }

    // ================== UserHandler ==================
    static class UserHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response;
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "SELECT id, name, email FROM users";
                try (PreparedStatement stmt = conn.prepareStatement(sql);
                     ResultSet rs = stmt.executeQuery()) {

                    StringBuilder sb = new StringBuilder();
                    sb.append("[");
                    boolean first = true;
                    while (rs.next()) {
                        if (!first) sb.append(",");
                        sb.append(String.format(
                                "{\"id\":%d,\"name\":\"%s\",\"email\":\"%s\"}",
                                rs.getInt("id"),
                                escapeJson(rs.getString("name")),
                                escapeJson(rs.getString("email"))
                        ));
                        first = false;
                    }
                    sb.append("]");
                    response = sb.toString();
                    sendResponse(exchange, 200, response);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                sendResponse(exchange, 500, "{\"error\":\"Database error: " + e.getMessage() + "\"}");
            }
        }

        // 辅助方法：发送标准 JSON 响应
        private void sendResponse(HttpExchange exchange, int statusCode, String responseText) throws IOException {
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            byte[] bytes = responseText.getBytes();
            exchange.sendResponseHeaders(statusCode, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }

        // 简单 JSON 转义（防止注入/格式错误）
        private String escapeJson(String str) {
            if (str == null) return "";
            return str.replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
        }
    }
}