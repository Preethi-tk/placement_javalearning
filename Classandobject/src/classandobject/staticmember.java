package classandobject;
class Student3{  //----> class
	int rollNo;
	String name;
	static String college="Kite";     //----> static = common(college) 
	Student3(int rollNo,String name){   //---->construstor
		this.rollNo=rollNo;
		this.name=name;
	}
	void display() {
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(college);
	}
}
public class staticmember {

	public static void main(String[] args) {
		Student3 s1=new Student3(213,"Pravinraja");
		Student3 s2=new Student3(214,"Preethi");
		Student3 s3=new Student3(215,"Preethy");
		s1.display();
		s2.display();
	}

}
