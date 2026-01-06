package com.macro.mall.portal.component;
// IO异常（basicNack会抛出）
import java.io.IOException;
// Spring RabbitMQ 监听注解
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.macro.mall.portal.service.OmsPortalOrderService;
import com.rabbitmq.client.GetResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
// RabbitMQ Channel 类（com.rabbitmq.client包）
import com.rabbitmq.client.Channel;
// Spring AMQP 的 Header 注解
import org.springframework.messaging.handler.annotation.Header;
// AMQP 头信息常量
import org.springframework.amqp.support.AmqpHeaders;


import java.io.IOException;

/**
 * 取消延迟队列的接收者
 * Created by macro on 2018/9/14.
// */
//@Component
//public class AbolishOrderReceiver {
//    private static final Logger LOGGER = LoggerFactory.getLogger(AbolishOrderReceiver.class);
//    @Autowired
//    private OmsPortalOrderService portalOrderService;
//    @RabbitListener(queues = "mall.order.cancel.ttl") // 替换为你的延迟队列名称
//    public void consumeDelayQueue(String orderId,
//                                  Channel channel,
//                                  @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag,
//                                  @Header(value = "x-delay", required = false) Long delayTime) throws IOException {
//        // 1. 确认当前监听的是延迟队列（可选：通过Channel查询队列属性验证）
//        Map<String, Object> queueArgs = channel.queueDeclarePassive("order.delay.queue").getArguments();
//        // 死信队列方案：判断是否有x-message-ttl（消息过期时间）和x-dead-letter-exchange（死信交换机）
//        if (queueArgs.containsKey("x-message-ttl") && queueArgs.containsKey("x-dead-letter-exchange")) {
//            LOGGER.info("当前消费的是【订单取消延迟队列】，队列属性：{}", queueArgs);
//        }
//        // 延迟插件方案：判断消息头是否有x-delay（延迟时间）
//        if (delayTime != null) {
//            LOGGER.info("当前消费的是延迟消息，订单ID：{}，延迟时间：{}ms", orderId, delayTime);
//        }
//
//        // 2. 业务逻辑：支付成功则删除消息，未支付则等待过期
//        // （此处复用你之前的取消逻辑）
//        if (isOrderPaid(orderId)) { // 自定义方法：判断订单是否支付成功
//            channel.basicNack(deliveryTag, false, false); // 丢弃消息（取消延迟取消）
//            LOGGER.info("订单{}已支付，删除延迟队列消息", orderId);
//        } else {
//            channel.basicNack(deliveryTag, false, true); // 重新入队（继续延迟）
//        }
//    }
//    }

