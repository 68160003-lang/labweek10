package week10;

public class Person4 {
	String firstname;
	String lastname;
	int age;
	
	public Person4(String fn, String ln) {
		firstname = fn;
		lastname = ln;
	}

	public Person4(String fn, String ln, int a) {
		this(fn,ln);
		age = a;
	}

	public void show() {
		System.out.println("Name : " + firstname + " " + lastname + " Age : " + age);
	}
}
