// intialize an object -->constructor 
// create panna class la constructor ah call panuvaga 
// class name, object , constructor name should be same 
package constructor;
class Student{
	int id;
	String name;
	Student(){    // constructor and class name should be same
		id=101;
		name="Preethi";
		System.out.println("Constructor called");
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class example {

	public static void main(String[] args) {
	Student s1=new Student();
	s1.display();
	}

}
