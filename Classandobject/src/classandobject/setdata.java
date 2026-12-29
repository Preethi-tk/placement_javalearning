package classandobject;
class Student1{
	private int rollNo;
	private String name;  // private ---> modifiers
	public void setdata(int r, String n) {  // void --> no  return type 
	// set --> value assign 
	rollNo=r;
	name=n;
}
	public void display() {
		System.out.println("roll No:" +rollNo);
		System.out.println("Name:" +name);
}
}

public class setdata {
	public static void main(String[] args) {
		Student1 s=new Student1();
	s.setdata(214, "Preethi");	
	s.display();
	}

}
