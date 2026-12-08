package builder_demo;

public class Person {
    private String name;
    private int age;
    private boolean employed;

    private Person(Builder builder) {
	this.name = builder.name;
	this.age = builder.age;
	this.employed = builder.employed;
    }

    public static class Builder {
	private String name;
	private int age;
	private boolean employed;

	public Builder name(String name) {
	    this.name = name;
	    return this;
	}

	public Builder employed(boolean employed) {
	    this.employed = employed;
	    return this;
	}

	public Builder age(int age) {
	    this.age = age;
	    return this;
	}

	public Person build() {
	    return new Person(this);

	}
    }

    @Override
    public String toString() {
	StringBuilder builder2 = new StringBuilder();
	builder2.append("Person{name=");
	builder2.append(name);
	builder2.append(", age=");
	builder2.append(age);
	builder2.append(", employed=");
	builder2.append(employed);
	builder2.append("}");
	return builder2.toString();
    }

}
