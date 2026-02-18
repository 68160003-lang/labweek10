package week10;

public class Employee3 {
    int id;
	Fullname3 name;
	double salary; 
	
    public void display() {
    	System.out.print(id + " ");
    	name.display();
    	System.out.println(" " + salary);
    }
}
