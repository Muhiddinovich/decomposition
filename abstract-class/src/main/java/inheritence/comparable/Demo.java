package inheritence.comparable;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class Demo {

    public static void main(String[] args) {
	List<Course> courses = new ArrayList<>(List.of(new Course("JAVA-101", "Java Basics"),
		new Course("JAVA-301", "Concurrency"), new Course("JAVA-201", "Collections")));

	Comparator<Course> byTitleComparator = Comparator.comparing(Course::title).reversed();
	courses.sort(byTitleComparator);
	System.out.println(courses.toString());
    }

}
