import java.io.*;
import java.net.*;

public class TCPClient {
 public static void main(String[] args) {
 // 服务器地址和端口
 final String SERVER_HOST = "localhost";
 final int SERVER_PORT = 8888;

 try (
 Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
 BufferedReader in = new BufferedReader(
new InputStreamReader(socket.getInputStream()))
 ) {
System.out.println("已连接到服务器: " + SERVER_HOST + ":" + SERVER_PORT);

 // 读取服务器响应
 String response = in.readLine();
 System.out.println("服务器响应: " + response);

 } catch (UnknownHostException e) {
 System.err.println("找不到服务器: " + SERVER_HOST);
 } catch (IOException e) {
 System.err.println("IO异常: " + e.getMessage());
 }
 }
}