package string;

public class commonaboutstring {

	public static void main(String[] args) {
		String s="hello";
		s=s.concat("World");
		System.out.println(s);
		String a="Java Programming";
		System.out.println(a.charAt(0));
		System.out.println(a.indexOf('g'));
		System.out.println(a.indexOf('z'));
		System.out.println(a.substring(0,7));
		System.out.println(a.substring(7));
	}

}
