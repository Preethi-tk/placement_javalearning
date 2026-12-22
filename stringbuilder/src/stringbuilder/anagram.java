//  Same letters + Different order = Anagram.
//example : ACT ------>CAT
package stringbuilder;
import java.util.*;
import java.util.regex.*;

public class anagram {

	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray(); //convert string into access character
        Arrays.sort(a);
        Arrays.sort(b);
        Arrays.equals(a,b);
        if(Arrays.equals(a,b)) {
	    System.out.println("Anagram");
}else {
	System.out.println("Not Anagram");
}
	}

}
