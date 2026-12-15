package inheritence.basics;

public class Employee {
    private final String name;

    Employee(String name) {
	this.name = name;
    }

    String getName() {
	return name;
    }

    String describeRole() {
	return "Employee";
    }
}
