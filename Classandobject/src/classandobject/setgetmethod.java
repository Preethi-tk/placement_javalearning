package classandobject;
class Student2{
	private int age;
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {  //get ---> 
		return age;
	}
}
public class setgetmethod {

	public static void main(String[] args) {
		Student2 s=new Student2();
		s.setAge(21);
		System.out.println(s.getAge());

	}

}
