package week10;

public class ShoeInfo1 {

	public static void main(String[] args) {
		Person1 p1;
		Person1 p2;
		Person1 p3;

		p1 = new Person1("nid", "kubola", 25);
		p2 = new Person1("john", "peterson", 37);
		p3 = new Person1("bob", "smith", 18);

		p1.show();
		p2.show();
		p3.show();
	}
}

