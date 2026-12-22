package stringbuilder;
import java.util.regex.*;
public class alphabetsearching {

	public static void main(String[] args) {
		String a="Preethitamilmani@45";
		Pattern p=Pattern.compile("[a-zA-Z]+");
	    Matcher m=p.matcher(a);
	    if(m.find()) {
	    	System.out.print( "The alphabets are:"  +m.group());
	    }
	}

}
