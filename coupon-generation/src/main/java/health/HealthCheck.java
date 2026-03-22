package health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Controller;

@Controller
public class HealthCheck implements HealthIndicator {
    @Override
    public Health health() {
        return Health.up().withDetail("coupon-generation-service", "running").build();
    }
}
