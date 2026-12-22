package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class gmail {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the gmail id:");
		String a=sc.nextLine();
		if(a.matches("[a-zA-Z0-9._%+-]+@gmail\\.com")) {
			System.out.println("VALID GMAIL ID");
		}else {
			System.out.println("INVALID GMAIL");
		}
		
		
	}

}
