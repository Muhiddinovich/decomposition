package inner;

public class Demo {

    public static void main(String[] args) {
	Outer outer = new Outer();
	outer.sayHiOuter();

	Outer.Inner inner = new Outer().new Inner();
	inner.sayHi();
    }

}
