package optional_demo;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class NullableStreamExample {
    Optional<String> findNonNull(List<String> values) {
	return values.stream().filter(Objects::nonNull).findFirst();
    }

}
