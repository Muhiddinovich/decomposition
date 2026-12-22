package optional_demo;

import java.util.Optional;

record Address(String city) {
};

public final class UserProfile {
    private final String name;
    private final Address address;

    public UserProfile(String name, Address address) {
	this.name = name;
	this.address = address;
    }

    String name() {
	return name;
    }

    Optional<Address> address() {
	return Optional.ofNullable(address);
    }
}

final class FlatMapExample {
    Optional<String> city(Optional<UserProfile> user) {
	return user.flatMap(UserProfile::address).map(Address::city);
    }
}
