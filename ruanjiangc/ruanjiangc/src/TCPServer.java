import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        // 定义服务器端口
        final int PORT = 8888;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("服务器启动，监听端口: " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("客户端连接: " + clientSocket.getInetAddress());

                // 获取输出流，向客户端发送数据
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                // 发送Hello消息
                out.println("Hello from Server!");
                System.out.println("已向客户端发送问候消息");

                // 关闭连接
                clientSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}