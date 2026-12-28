package constructor;
public class StudentClasswithTwoObjects {
 static class Student {

    String name;
    int rollNumber;
    int marks;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Preethi";
        s1.rollNumber = 101;
        s1.marks = 95;

        Student s2 = new Student();
        s2.name = "Priya";
        s2.rollNumber = 102;
        s2.marks = 90;

        s1.display();
        s2.display();
    }
 }
}




