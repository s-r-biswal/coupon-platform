package controller;

import entity.Coupon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import repository.CouponRepository;
import service.CouponService;

@RestController
@RequestMapping("/coupon")
public class CouponController {

    @Autowired
    private CouponService couponService;

    public ResponseEntity<Coupon> generateCoupon(@RequestParam String userType){
        return ResponseEntity.ok(couponService.generateCoupon(userType));
    }


}
