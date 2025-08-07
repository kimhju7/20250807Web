package nested;

public class A {
	B field = new B();
	void method() {
		B v1 = new B();
	}
	class B{}
}
