package optional_demo;

import java.util.Map;
import java.util.Optional;

public final class LegacyDirectoryAdapter {
    private final Map<Long, String> emails = Map.of(1l, "ana@example.com");

    Optional<String> findEmail(long userId) {
	String nullableEmail = emails.get(userId);
	return Optional.ofNullable(nullableEmail); // ofNullable(nonNullValue) creates present optional.
						   // ofNullabale(null) returns empty optional
    }
}
