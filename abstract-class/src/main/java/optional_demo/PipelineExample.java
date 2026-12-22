package optional_demo;

import java.util.Optional;

public final class PipelineExample {
    record User(String email) {
    };

    String requireNormalizedEmail(Optional<User> user) {
	return user.map(User::email).map(String::strip).filter(value -> !value.isEmpty()).map(String::toLowerCase)
		.orElseThrow(() -> new IllegalStateException());
    }
}
