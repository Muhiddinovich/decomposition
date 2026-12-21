package optional_demo;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public final class UserRepositoryContractExample {
    record User(long id, String name) {
    };

    private final List<User> users = List.of(new User(1, "Ana"), new User(2, "Leo"));

    private Optional<User> findById(long id) {
	if (id <= 0) {
	    throw new IllegalArgumentException("Argument must be positive");
	}
	return users.stream().filter(user -> user.id == id).findFirst(); // return Optional.empty() if there is no such
									 // id
    }

    User requireById(long id) {
	return findById(id).orElseThrow(() -> new NoSuchElementException("User " + id + " not found"));
    }

}
