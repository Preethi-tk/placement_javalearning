// STRING IS IMMUTABLE(IT CANNOT CHNAGE THE ORIGINAL VALUE)
package string;

public class stringimmutable {

	public static void main(String[] args) {
		String s="hello";
		//s=s.concat("World");
		s.concat("World"); //it takes an new string 
		System.out.println(s);
	}

}
