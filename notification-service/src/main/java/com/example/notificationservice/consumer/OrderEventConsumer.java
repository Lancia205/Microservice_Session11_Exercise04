package com.example.notificationservice.consumer;

import com.example.notificationservice.event.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    @KafkaListener(topics = "medicine-stock-events")
    public void consumeOrderEvent(OrderEvent event) {

        System.out.println("==================================");
        System.out.println("NHẬN ĐƯỢC SỰ KIỆN ĐƠN HÀNG");
        System.out.println("Mã đơn hàng: " + event.getOrderId());
        System.out.println("Mã thuốc: " + event.getMedicineId());
        System.out.println("Số lượng: " + event.getQuantity());

        System.out.println(
                "Hóa đơn cho đơn hàng "
                        + event.getOrderId()
                        + " đã được gửi tới khách hàng"
        );

        System.out.println("==================================");
    }
}