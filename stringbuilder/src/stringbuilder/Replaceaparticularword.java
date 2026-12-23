// Replace a particular word with another word in a String

package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class Replaceaparticularword {

	public static void main(String[] args) {
	String s= "I Like Java";
	System.out.println(s);
	System.out.print("replace word");
	String result=s.replace("Java","Python");
	System.out.println(result);

	}

}
