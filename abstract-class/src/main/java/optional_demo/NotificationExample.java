package optional_demo;

import java.util.Optional;

public final class NotificationExample {
    void sendWelcomeEmail(String email) {
	System.out.println("Sending welcome email to " + email);
    }

    void notifyIfPossible(Optional<String> email) {
	email.ifPresent(this::sendWelcomeEmail);
	email.ifPresent(value -> sendWelcomeEmail(value));
    }
}

class Demo {
    public static void main(String[] args) {
	Optional<String> emailOptional = Optional.of("fred@gmail.com");
	NotificationExample example = new NotificationExample();
	example.notifyIfPossible(emailOptional);
    }
}