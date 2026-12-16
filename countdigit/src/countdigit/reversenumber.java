package countdigit;

public class reversenumber {

	public static void main(String[] args) {
		int n=123456;
		int rev=0;
		while(n>0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		System.out.println(rev);

	}

}
