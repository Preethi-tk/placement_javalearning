package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class validnumber {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter the mobile number:");
	String mobile=scan.nextLine();
	if(mobile.matches("[0-9]{10}")) {
		System.out.println("Valid mobile number");
	}else {
		System.out.println("Invaild");
	}

	}

}
