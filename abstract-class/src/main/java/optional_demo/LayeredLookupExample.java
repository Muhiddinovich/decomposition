package optional_demo;

import java.util.Map;

public final class LayeredLookupExample {
    record User(long id, String name) {
    };

    private final Map<Long, User> cache = Map.of();
    private final Map<Long, User> database = Map.of(1L, new User(1, "Ana"));
    
}
