package optional_demo;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class OptionalStreamExample {
    record User(long id, String name) {
    }

    private final Map<Long, User> users = Map.of(1l, new User(1, "Ana"), 3L, new User(3, "Marta"));

    Optional<User> findById(long id) {
	return Optional.ofNullable(users.get(id));
    }

    List<String> existingNames(List<Long> ids) {
	return ids.stream().map(this::findById).flatMap(Optional::stream).map(User::name).toList();
    }
}
