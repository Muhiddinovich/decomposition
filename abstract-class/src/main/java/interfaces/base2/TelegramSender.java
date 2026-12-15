package interfaces.base2;

public final class TelegramSender implements MessageSender {

	@Override
	public void send(String recipient, String message) {
		System.out.println("Receiver: " + recipient + ": Message: " + message);
		System.out.println("Telegram sent!");
	}

}
