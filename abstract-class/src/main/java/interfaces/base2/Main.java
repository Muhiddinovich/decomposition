package interfaces.base2;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		NotificationService notificationService = new NotificationService(new EmailSender());
		notificationService.notifyUser("team@example.com");

		NotificationService notificationService2 = new NotificationService(new LoggingSender());
		notificationService2.notifyUser("logginTeam@company.com");

		List<MessageSender> senders = List.of(new EmailSender(), new LoggingSender(), new TelegramSender());
		for (MessageSender current : senders) {
			current.send("student@example.com", "New Lesson available");
		}
	}

}
