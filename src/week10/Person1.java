package week10;

public class Person1 {
	String firstname;
	String lastname;
	int age;

	public Person1(String firstname, String lastname, int age) {
		this.firstname = firstname;
		this.lastname = lastname;
		this.age = age;
	}

	public void show() {
		System.out.println("Name : " + firstname + " " + lastname + " Age : " + age);
	}
}
