package optional_demo;

import java.util.Optional;

public final class MapExample {

    record User(String firstName, String lastName) {
	String fullName() {
	    return firstName + " " + lastName;
	}

    }

    Optional<String> findDisplayName(Optional<User> userOptional) {
	return userOptional.map(User::fullName);

    }

}
