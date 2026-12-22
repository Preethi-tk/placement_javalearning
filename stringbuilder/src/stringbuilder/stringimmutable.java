//mutable, donot create any object but string can be modified
package stringbuilder;
import java.util.Scanner;
public class stringimmutable {

	public static void main(String[] args) {
	StringBuilder sb=new StringBuilder("Hello");
	sb.append("World");
	System.out.println(sb);
	}

}
