package week10;

public class ShowInfo5 {

	public static void main(String[] args) {
		Person5 p1;
		Person5 p2;
		Person5 p3;

		p1 = new Person5("nid", "kubola", 25);
		p2 = new Person5("john", "peterson");
		p3 = new Person5("bob", "smith", 18);

		p1.show();
		p2.show();
		p3.show();
	}
}

