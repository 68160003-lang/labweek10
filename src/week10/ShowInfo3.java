package week10;

public class ShowInfo3 {

	public static void main(String[] args) {
		Peroson3 p1;
		Peroson3 p2;
		Peroson3 p3;

		p1 = new Peroson3("nid", "kubola", 25);
		p2 = new Peroson3("john", "peterson", 37);
		p3 = new Peroson3("bob", "smith", 18);

		p1.show();
		p2.show();
		p3.show();
	}
}
