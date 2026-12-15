package interfaces.base;

public final class ConsoleExporter extends BaseExporter {

	@Override
	public void export(String data) {
		validate(data);
		System.out.println(data);
	}

}
