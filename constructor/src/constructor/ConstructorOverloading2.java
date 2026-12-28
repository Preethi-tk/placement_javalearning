package constructor;

public class ConstructorOverloading2 {
	
		 static class Student {
		    String name;
		    int rollNo;
		    int marks;

		    // Constructor 1 - No parameters
		    Student() {
		        name = "Unknown";
		        rollNo = 0;
		        marks = 0;
		    }

		    // Constructor 2 - Two parameters
		    Student(String n, int r) {
		        name = n;
		        rollNo = r;
		        marks = 0;
		    }

		    // Constructor 3 - Three parameters
		    Student(String n, int r, int m) {
		        name = n;
		        rollNo = r;
		        marks = m;
		    }

		    void display() {
		        System.out.println("Name: " + name);
		        System.out.println("Roll No: " + rollNo);
		        System.out.println("Marks: " + marks);
		        System.out.println("----------------");
		    }

		    public static void main(String[] args) {
		        Student s1 = new Student();
		        Student s2 = new Student("Preethi", 101);
		        Student s3 = new Student("Priya", 102, 95);

		        s1.display();
		        s2.display();
		        s3.display();
		    }
		}
	}


