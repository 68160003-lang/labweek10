package week10;

public class Person5 {
	String firstname;
	String lastname;
	int age;
	
	public Person5(String fn, String ln) {
		firstname = fn;
		lastname = ln;
	}

	public Person5(String fn, String ln, int a) {
		this();
		age = a;
	}

	public void show() {
		System.out.println("Name : " + firstname + " " + lastname + " Age : " + age);
	}
}
