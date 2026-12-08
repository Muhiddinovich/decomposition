package builder_demo;

public class Demo {

    public static void main(String[] args) {
	Person person = new Person.Builder().age(18).name("fred").employed(true).build();
	System.out.println(person);
    }

}
