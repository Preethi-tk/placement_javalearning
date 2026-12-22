package stringbuilder;
import java.util.regex.*;
public class regularexpression {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[0-9]+"); // storing 
		//+ ---- one or more digits
		//* (PRINT 0 or 1 )zero or more digits 
        Matcher m=p.matcher(s); //searching
        if(m.find()) {
        	System.out.println("Number found:" +m.group()); //Returns the matched value.
        }
	}

}
