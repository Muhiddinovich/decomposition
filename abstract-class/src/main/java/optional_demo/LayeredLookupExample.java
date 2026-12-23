package optional_demo;

import java.util.Map;
import java.util.Optional;

public final class LayeredLookupExample {
    record User(long id, String name) {
    };

    private final Map<Long, User> cache = Map.of();
    private final Map<Long, User> database = Map.of(1L, new User(1, "Ana"));

    Optional<User> findInCache(long id) {
	return Optional.ofNullable(cache.get(id));
    }

    Optional<User> findInDatabase(long id) {
	return Optional.ofNullable(database.get(id));
    }

    Optional<User> find(long id) {
	return findInCache(id).or(() -> findInDatabase(id));
    }
}
