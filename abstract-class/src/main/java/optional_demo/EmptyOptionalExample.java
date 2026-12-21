package optional_demo;

import java.util.Optional;

final class EmptyOptionalExample {
    Optional<String> missingMiddleName() {
	return Optional.empty();
    }
}
