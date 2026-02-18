package week10;

public class ShowInfo2 {

	public static void main(String[] args) {
		Person2 p1;
		Person2 p2;
		Person2 p3;

		p1 = new Person2("nid", "kubola", 25);
		p2 = new Person2("john", "peterson", 37);
		p3 = new Person2("bob", "smith", 18);

		p1.show();
		p2.show();
		p3.show();
	}
}