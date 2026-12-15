package interfaces.base3;

public final class DocumentScanner implements Resettable, Scannable {

	@Override
	public byte[] scan() {
		return new byte[] { 1, 2, 3 };
	}

	@Override
	public void reset() {
		System.out.println("Scanner reset");
	}

}
