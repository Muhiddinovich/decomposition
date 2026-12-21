package optional_demo;

import java.util.Optional;

public final class EagerFallbackExample {
    private String loadingDefaultName() {
	System.out.println("Loading default");
	return "Guest";
    }

    String resolve(Optional<String> name) {
	return name.orElse(loadingDefaultName());
    }

}
