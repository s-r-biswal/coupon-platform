package kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CouponConsumer {

    private Set<String> processed = ConcurrentHashMap.newKeySet();

    @KafkaListener(topics= "coupon.redeem", groupId = "coupon-group")
    public void consume(String couponCode){
        if(processed.contains(couponCode)){
            processed.add(couponCode);
        }
    }
}
