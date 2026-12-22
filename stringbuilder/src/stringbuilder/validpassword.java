//Password conditions
//1. Minimum 8 characters.
//2. At least one uppercase letter.
//3. At least one lowercase letter.
//4. At least one digit.
//5. At least one special character.

package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class validpassword {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the pasword:");
	String password = scan.nextLine();

    if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}")) {
    	//?=atleast one condition satisfies
    	//(?=.*[0-9]) ---- At least one number
    	 //.{8,} ------ Minimum 8 characters
        System.out.println("VALID PASSWORD");
    } else {
        System.out.println("INVALID PASSWORD");
    }
	}

}
