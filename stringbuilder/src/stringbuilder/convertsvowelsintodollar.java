package stringbuilder;
import java.util.regex.*;
public class convertsvowelsintodollar {

	public static void main(String[] args) {
		String s="preethitamilmani";
		String results=s.replaceAll("[aeiouAEIOU]","\\$");
System.out.println(results);
	}

}
