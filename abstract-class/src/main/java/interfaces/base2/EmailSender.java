package interfaces.base2;

public final class EmailSender implements MessageSender {

	@Override
	public void send(String recipient, String message) {
		System.out.println("Email to " + recipient + ": " + message);
	}

}
