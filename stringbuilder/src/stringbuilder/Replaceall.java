package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class Replaceall {

	public static void main(String[] args) {
		String s = "hello";
		String result = s.replace("e", "&").replace("o", "$");

		System.out.println(result);

	}

}
