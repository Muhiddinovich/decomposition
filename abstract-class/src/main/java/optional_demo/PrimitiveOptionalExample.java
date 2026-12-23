package optional_demo;

import java.util.OptionalInt;
import java.util.stream.IntStream;

public final class PrimitiveOptionalExample {
    OptionalInt maximum(int[] values) {
	return IntStream.of(values).max();
    }

    int maximumOrZero(int[] values) {
	return maximum(values).orElse(0);
    }
}
