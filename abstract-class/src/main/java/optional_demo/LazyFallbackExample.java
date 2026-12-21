package optional_demo;

import java.util.Optional;

public final class LazyFallbackExample {
    private String loadDefaultName() {
	System.out.println("Loading default");
	return "Guest";
    }

    String resolve(Optional<String> name) {
	return name.orElseGet(() -> loadDefaultName());
    }
}
