package stringbuilder;
import java.util.Scanner;
public class Removebracketsfromanalgebraicexpression {
	public static void main(String[] args) {
	String s="(a+b)+[c-d]+{e*f}" ;
  String result=s.replaceAll("[{}()\\[\\]]","");
  System.out.println(result);
	}

}
