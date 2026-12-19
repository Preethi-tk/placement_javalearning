//INPUT DETAILS
//name=preethi
//age=21
//grade=a
//income=50.5
//salary=25000.0
package javabascis;
import java.util.Scanner;
public class userinput {
	public static void main(String[]args) {
	Scanner scan=new Scanner(System.in);
	String name=scan.nextLine();
	System.out.println("Enter the name:" +name);
	int age=scan.nextInt();
	System.out.println("Enter the age:" +age);
	System.out.print("Enter the income:");
	float income=scan.nextFloat();
	System.out.println("Enter the salary:");
	double salary=scan.nextDouble();
	}
}
