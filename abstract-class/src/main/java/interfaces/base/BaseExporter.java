package interfaces.base;

public abstract class BaseExporter implements Exporter {
	protected final void validate(String data) {
		if (data == null || data.isBlank()) {
			throw new IllegalArgumentException("Data must not be blank");
		}
	}
}
