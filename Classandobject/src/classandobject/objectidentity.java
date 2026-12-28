package classandobject;

class Student{
	int id;
	String name;
}
public class objectidentity {
	public static void main(String[] args) {
		Student s1=new Student();  
		Student s2=new Student();
		s1.id=101;
		s2.name="Preethi";
		s2.id=101;
		s2.name="Preethi";
		System.out.println(s1==s2);
	}

}
