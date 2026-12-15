package inheritence.comparable;

import java.util.Objects;

record Course(String code, String title) implements Comparable<Course> {

    Course {
	Objects.requireNonNull(code);
	Objects.requireNonNull(title);
    }

    @Override
    public int compareTo(Course other) {
	int byCode = code.compareTo(other.code);
	return byCode != 0 ? byCode : title.compareTo(other.title);
    }
}