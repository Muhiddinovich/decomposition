package optional_demo;

import java.util.Optional;

public final class FilterExample {
    Optional<String> validCoupon(Optional<String> coupon) {
	return coupon.map(String::strip).filter(value -> !value.isEmpty()).filter(value -> value.startsWith("JAVA-"));
    }
}
