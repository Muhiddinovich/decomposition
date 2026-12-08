package inner;

public class Outer {
    class Inner {
	void sayHi() {
	    System.out.println("Hi inner method");
	}
    }

    public void sayHiOuter() {
	System.out.println("Hi from method of Outer");
	Inner inner = new Inner();
	inner.sayHi();
    }

    public static void staticMethod() {
	System.out.println("static method");
	Inner inner = new Outer().new Inner();
	inner.sayHi();
    }

    public static void staticMethod2() {
	Outer.Inner inner = new Outer().new Inner();
	inner.sayHi();
    }
}
