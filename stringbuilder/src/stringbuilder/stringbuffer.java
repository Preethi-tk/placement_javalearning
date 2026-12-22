//storing text
//create panna object ah modify panathu
package stringbuilder;
import java.util.Scanner;
public class stringbuffer {
	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Java");
		sb.append("Programming");
		sb.insert(15, "Language");
		System.out.println(sb);
	}

}
