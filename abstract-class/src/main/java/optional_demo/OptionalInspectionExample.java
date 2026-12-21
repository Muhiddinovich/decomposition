package optional_demo;

import java.util.Optional;

public final class OptionalInspectionExample {
    boolean hasNoValue(Optional<String> value) {
	return value.isEmpty();
    }
}
