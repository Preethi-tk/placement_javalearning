//GET INPUT FOR VARIABLE NAME AND AGE
package javabascis;
import java.util.Scanner;
public class variable {
	public static void main(String[]args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter the name:");
		String name=scan.nextLine();
		System.out.print("Enter the age:");
		int age=scan.nextInt();
	}

}
