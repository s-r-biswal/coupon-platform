package service;

import entity.Coupon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.util.UUID;

@Service
public class CouponClient {

    @Autowired
    private RestTemplate restTemplate;

    public Coupon fallback(String userType, Throwable t) {
        Coupon c = new Coupon();
        c.setCode("FALLBACK-"+ UUID.randomUUID());
        return c;
    }
}
