package inheritence.application_boundaries;

public final class Service {
    private final CourseRepository repository;

    public Service(CourseRepository repository) {
	this.repository = repository;
    }

    CourseDetails rename(long id, String newTitle) {
	CourseDetails current = repository.findRequired(id);
	CourseDetails updated = new CourseDetails(current.id(), newTitle);
	repository.save(updated);
	return updated;
    }

}
