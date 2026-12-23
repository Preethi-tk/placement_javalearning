package stringbuilder;

import java.util.Scanner;

public class togglechar {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the string");
	    String s=scan.nextLine();
	    String result="";
	    for(int i=0;i<s.length(); i++) {
	    	char ch=s.charAt(i);
	    	if(Character.isUpperCase(ch)) {
	    		result=result+Character.toLowerCase(ch);
	    	}else if(Character.isLowerCase(ch)) {
	    		result=result+Character.toUpperCase(ch);
	    		
	    	}else {
	    		result=result+ch;
	    	}
	    }
	    	}

}
