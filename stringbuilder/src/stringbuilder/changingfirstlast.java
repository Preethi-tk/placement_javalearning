package stringbuilder;
import java.util.Scanner;
import java.util.regex.*;
public class changingfirstlast {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
 String s=scan.nextLine();
 String result="";
 for(int i=0; i<s.length(); i++) {
	 char ch=s.charAt(i);
	 for(i=0; i<s.length();i++) {
		 char ch=s.charAt(i);
		 if(i==0 || i==s.length()-1) {
			result=result+Character.toUpperCase(ch); 
		 }else {
			 result=result+ch;
		 }
	 }
	System.out.println(result);
 }
		 
	}

}
