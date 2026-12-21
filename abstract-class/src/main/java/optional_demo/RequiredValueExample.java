package optional_demo;

import java.util.Optional;

public final class RequiredValueExample {
    Optional<String> normalizedUsername(String username) {
	String normalized = username.strip().toLowerCase();
	return Optional.of(normalized); // If the argument passed to Optional.of() is null, the method throws
					// NullPointerException. This fail-fast behavior is useful when null would
					// violate the method's assumptions.

    }

    String unsafe(String username) {
	return username.strip().toLowerCase();
    }
}
