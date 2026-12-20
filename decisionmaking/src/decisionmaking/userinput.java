package decisionmaking;
import java.util.Scanner;
public class userinput {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the num 1:" );
	int num1=scan.nextInt();
	System.out.print("Enter the num 2:");
	int num2=scan.nextInt();
	if(num1==num2) {
		System.out.println("THE NUMBERS ARE EQUAL");
	}else {
		System.out.println("THE NUMBERS ARE NOT EQUAL");
	}
	
	}

}
