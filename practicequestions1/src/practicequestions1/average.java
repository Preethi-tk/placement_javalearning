//AVERAGE OF THREE NUMBERS
package practicequestions1;
import java.util.Scanner;
public class average {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the 1st number:");
	int a=scan.nextInt();
	System.out.print("Enter the 2rd number:");
	int b=scan.nextInt();
	System.out.print("Enter the 3rd number:");
	int c=scan.nextInt();
	int average=a+b+c;
System.out.println("The average is" +average/3);
	}

}
