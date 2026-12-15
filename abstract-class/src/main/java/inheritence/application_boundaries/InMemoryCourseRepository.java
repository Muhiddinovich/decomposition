package inheritence.application_boundaries;

import java.util.HashMap;
import java.util.Map;

public class InMemoryCourseRepository implements CourseRepository {
    private final Map<Long, CourseDetails> courses = new HashMap<>();

    @Override
    public CourseDetails findRequired(long id) {
	CourseDetails course = courses.get(id);
	if (course == null) {
	    throw new IllegalArgumentException("Unknown Course: " + id);
	}
	return course;
    }

    @Override
    public void save(CourseDetails course) {
	courses.put(course.id(), course);
    }

}
