package service;

import entity.Coupon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import repository.CouponRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class CouponService {

    @Autowired
    private CouponRepository repo;

    public Coupon generateCoupon(String userType) {
        if(userType.equalsIgnoreCase("regular")){
            return createDynamicCoupon();
        }else {
            return repo.findFirstByUserTypeAnsdUsedFalse(userType).orElseThrow(() -> new RuntimeException("No coupons Available"));
        }
    }

    private Coupon createDynamicCoupon() {
        Coupon coupon = new Coupon();
        coupon.setCode(UUID.randomUUID().toString());
        coupon.setUsed(false);
        coupon.setCampaignId(UUID.randomUUID().toString());
        coupon.setUserType("regular");
        coupon.setExpiryDate(LocalDateTime.now().plusDays(7));
        return repo.save(coupon);
    }

}
