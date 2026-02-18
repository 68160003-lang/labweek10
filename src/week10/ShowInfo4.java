package week10;

public class ShowInfo4 {

	public static void main(String[] args) {
		Person4 p1;
		Person4 p2;
		Person4 p3;

		p1 = new Person4("nid", "kubola", 25);
		p2 = new Person4("john", "peterson");
		p3 = new Person4("bob", "smith", 18);

		p1.show();
		p2.show();
		p3.show();
	}
}
