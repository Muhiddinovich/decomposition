package inheritence.basics;

public class Manager extends Employee {
    private final int teamSize;

    Manager(String name, int teamSize) {
	super(name);
	this.teamSize = teamSize;
    }

    int getTeamSize() {
	return teamSize;
    }

    @Override
    String describeRole() {
	return "Manager of " + teamSize + " people";
    }
}
