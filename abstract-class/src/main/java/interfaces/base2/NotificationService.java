package interfaces.base2;

public final class NotificationService {
	private final MessageSender sender;

	public NotificationService(MessageSender sender) {
		this.sender = sender;
	}

	void notifyUser(String recipent) {
		sender.send(recipent, "Your report is ready");
	}
}
