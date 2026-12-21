package optional_demo;

import java.util.Optional;

public final class OrElseExample {
    String dispayName(Optional<String> nameOptional, String usernamer) {
	return nameOptional.orElse(usernamer);
    }
}
