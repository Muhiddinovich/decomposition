package optional_demo;

import java.util.List;
import java.util.Optional;

public final class StreamResultExample {

    Optional<String> findLongName(List<String> names) {
	return names.stream().filter(name -> name.length() >= 5).findFirst();
    }

    Optional<Integer> maximum(List<Integer> numbers) {
	return numbers.stream().max(Integer::compareTo);
    }
}
