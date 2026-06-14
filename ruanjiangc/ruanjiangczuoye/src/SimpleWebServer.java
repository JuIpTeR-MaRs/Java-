import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;


public class SimpleWebServer {
 public static void main(String[] args) throws IOException {
 // 创建HTTP服务器，监听8080端口
 HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

 // 创建处理用户请求的上下文
 server.createContext("/users", new UserHandler());

 // 设置线程池（null表示使用默认实现）
 server.setExecutor(null);

 // 启动服务器
 server.start();
 System.out.println("Web服务器已启动，访问 http://localhost:8080/ 或 http://localhost:8080/hello");
 }


    // 业务逻辑静态类
    // 用户处理器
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
                    while (rs.next()) {
                        if (sb.length() > 1) sb.append(",");
                        sb.append(String.format(
                                "{\"id\":%d,\"name\":\"%s\",\"email\":\"%s\"}",
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("email")
                        ));
                    }
                    sb.append("]");
                    response = sb.toString();
                }
                sendResponse(exchange, 200, response);
            } catch (SQLException e) {
                e.printStackTrace();
                sendResponse(exchange, 500, "Database error: " + e.getMessage());
            }
        }
    }
}