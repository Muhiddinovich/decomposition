package optional_demo;

import java.util.List;
import java.util.Optional;

public final class ReduceExample {
    Optional<Integer> sumWithoutIdentity(List<Integer> numbers) {
	return numbers.stream().reduce(Integer::sum);
    }

    int sumWithIdentity(List<Integer> numbers) {
	return numbers.stream().reduce(0, Integer::sum);
    }
}
