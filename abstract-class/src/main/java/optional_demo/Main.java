package optional_demo;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
//	Optional<String> presentName = Optional.of("Marta");
//	Optional<String> missingName = Optional.empty();
//
//	System.out.println(presentName.isPresent());
//	System.out.println(missingName.isEmpty());
//	UserRepositoryContractExample example = new UserRepositoryContractExample();
//	try {
//	    example.requireById(11);
//	} catch (Exception e) {
//	    System.out.println(e);
//	}
//	RequiredValueExample example2 = new RequiredValueExample();
//	example2.normalizedUsername("AS:ASDB");
//	example2.unsafe(null);

//	LegacyDirectoryAdapter adapter = new LegacyDirectoryAdapter();
//	System.out.println(adapter.findEmail(10).orElse("Default name replacement"));

//	EagerFallbackExample eagerFallbackExample = new EagerFallbackExample();
//	System.out.println(eagerFallbackExample.resolve(Optional.of("")));

//	LazyFallbackExample example = new LazyFallbackExample();
//	System.out.println(example.resolve(Optional.of("fred")));

	OrElseExample example = new OrElseExample();
	System.out.println(example.dispayName(Optional.of("Hello"), "default"));

    }
}
