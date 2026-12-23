// pangram ---> the quick run fox jumps over the lazy dog
// all the alphabets should contain in the sentence
package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class pangram {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the String sentence");
	String s=scan.nextLine();
	s.toLowerCase();
	boolean pangram=true;
	for(char ch='a' ; ch<='z'; ch++) {
		if(s.indexOf(ch)==1) {
		pangram=false;
		break;
		}
	}
	if(pangram) {
		System.out.println("Pangram");
	}else {
		System.out.println("Not Pangram");
	}
	}

}
