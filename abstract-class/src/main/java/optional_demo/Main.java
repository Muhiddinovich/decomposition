package optional_demo;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
	Optional<String> presentName = Optional.of("Marta");
	Optional<String> missingName = Optional.empty();

	System.out.println(presentName.isPresent());
	System.out.println(missingName.isEmpty());
    }
}
