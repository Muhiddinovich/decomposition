package inheritence.application_boundaries;

public interface CourseRepository {
    CourseDetails findRequired(long id);

    void save(CourseDetails course);
}
