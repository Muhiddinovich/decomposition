package optional_demo;

import java.util.Optional;

public final class TwoBranchActionExample {
    void report(Optional<String> email) {
	email.ifPresentOrElse(value -> System.out.println("Email: " + value),
		() -> System.out.println("email is missing"));
    }
}

class Demo1 {
    public static void main(String[] args) {
	TwoBranchActionExample example = new TwoBranchActionExample();
	example.report(Optional.of("fred@gmail.com"));
	example.report(Optional.empty());

    }
}