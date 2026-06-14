package org.example.message;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class produce {
    //发送消息
    public static void main(String[] args) throws TimeoutException, IOException {
        //创建连接工厂
        ConnectionFactory factory = new ConnectionFactory();
        //连接服务
        factory.setHost("localhost");
        factory.setPort(5672);//默认5672服务端口 15672可视化端口
        factory.setVirtualHost("/");
        factory.setUsername("guest");
        factory.setPassword("guest");
        Connection connection = factory.newConnection();
        //创建通道
        Channel channel = connection.createChannel();
        //每一个通道有多个队列储存和传递信息
        //创建一个名称为hello world的队列
        channel.queueDeclare("1", true, false, false, null);
        //发送消息
        String body="hello ";
        //通过通道进行创建
        channel.basicPublish("**", "1", null, body.getBytes());
    }
}
