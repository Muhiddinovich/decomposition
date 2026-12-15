package interfaces.base2;

public final class LoggingSender implements MessageSender {

	@Override
	public void send(String recipient, String message) {
		System.out.println("Record notification for " + recipient);
	}

}
