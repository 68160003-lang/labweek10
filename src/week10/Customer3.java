package week10;

public class Customer3 {
    int id;
    Fullname3 name;
    String tel;
    
    public void display() {
    	System.out.print(id + " ");
    	name.display();
    	System.out.println(" " + tel);
    }
}
