package org.example.message;

import com.rabbitmq.client.*;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class Connsumer {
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
//        //每一个通道有多个队列储存和传递信息
//        //创建一个名称为hello world的队列
//        channel.queueDeclare("hello world", true, false, false, null);
//        //发送消息
//        String body="hello ";
//        //通过通道进行创建
//        channel.basicPublish("hello sky", "hello world", null, body.getBytes());
        //创建队列
        channel.queueDeclare("1",true,false,false,null);//如果没有hello world 队列就创建，有就调用
        //接受消息
        com.rabbitmq.client.Consumer consumer =new DefaultConsumer(channel){
            //在接受到消息后自动执行该方法

            @Override
            public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
            System.out.println("consumertag"+consumerTag);
            System.out.println("exchange"+envelope.getExchange());
            System.out.println("RoutingKey"+envelope.getRoutingKey());
            System.out.println("properties"+properties);
            System.out.println("body"+body);
            }
        };//绑定消息队列
        channel.basicConsume("hello world",true,consumer);
    }
}
