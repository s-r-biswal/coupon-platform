package kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CouponEventProducer {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void publishRedeemEvent(String couponCode) {
        kafkaTemplate.send("coupon.redeem", couponCode);
    }
}
